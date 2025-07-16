package com.subei.subei_ui.IotUI.UtilsSwitch;

import android.os.CountDownTimer;
import android.util.Log;

import com.subei.subei_tools.common.SubeiConvert;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchStatus;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchStatusRun;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchFlag;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchType;
import com.subei.tools.SubeiTask.UtilSubeiTask;
import com.subei.subei_tools.common.SubeiReturnMessage;
import com.subei.bt.data.SubeiDeviceInfo;

public class SubeiSwitch {


    public static String TAG = "开关按纽";

    int SwitchNo;
    String SwitchName;
    int SwitchDelay = 10;
    int SwitchTime = 60;
    double SwitchQty = 60;

    private Callback _callback;
    private CallbackUI _callbackUI;
    private CallbackTask _callbackTask;

    ////////////////////////////////////

    boolean Switching = false;
    EnumSwitchFlag SwitchFlag = EnumSwitchFlag.Flag1;
    EnumSwitchType SwitchType = EnumSwitchType.Normal;
    EnumSwitchStatus SwitchStatus = EnumSwitchStatus.Status2Off;
    EnumSwitchStatusRun SwitchStatusRun = EnumSwitchStatusRun.Status1Free;

    //延时倒时计-用于电磁阀
    CountDownTimer SwitchTimerDelay = null;
    //计时倒时计-用于计时
    CountDownTimer SwitchTimer = null;
    //计时倒时计-用于计时
    CountDownTimer SwitchTimerQty = null;
    //动作倒时计-用于其它动作
    CountDownTimer SwitchTimerAction = null;

    ////////////////////////////////////

    public SubeiSwitch(String switchName, int switchNo, int switchDelay, EnumSwitchFlag switchFlag, EnumSwitchType switchType, Callback callback, CallbackUI callbackUI) {
        SwitchNo = switchNo;
        SwitchName = switchName;
        SwitchDelay = switchDelay;
        SwitchStatus = EnumSwitchStatus.Status2Off;
        SwitchFlag = switchFlag;
        SwitchType = switchType;
        _callback = callback;
        _callbackUI = callbackUI;
    }

    public void setCallbackTask(CallbackTask callbackTask) {
        _callbackTask = callbackTask;
    }

    ////////////////////////////////////

    //开
    public void doSwitchOn() {

        if (_callback != null) {
            SubeiReturnMessage ret = _callback.onStartInit();
            if (ret == null) ret = SubeiReturnMessage.GetInfoOk("");
            if (!ret.Status) {
                if (_callbackUI != null) {
                    _callbackUI.onErr(ret.Info);
                }
                if (_callbackTask != null) {
                    _callbackTask.onEndOk(ret);
                }
                return;
            }
        }

        TimerCancel();
        SwitchStart(true);

        new UtilSubeiTask(TAG + "-开" + SwitchName).doTask(new UtilSubeiTask.Task() {
            @Override
            public SubeiReturnMessage onTask() {
                //
                SubeiReturnMessage ret=null;
                //双继电器
                if (SwitchFlag == EnumSwitchFlag.Flag2) {
                    //ret = HouseInfo_PLC.getInstance().WriteRelayOn_Double(HouseInfo.getInstance().serialPortUtil_Plc, SwitchNo, SwitchNo + 1);
                }
                //单继电器
                else {
                    //ret = HouseInfo_PLC.getInstance().WriteRelay(HouseInfo.getInstance().serialPortUtil_Plc, SwitchNo, 1);
                }
                //
                if (SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest) {
                    ret = SubeiReturnMessage.GetInfoOk("测试");
                }
                return ret;
            }

            @Override
            public void onFinish(SubeiReturnMessage result) {
                SwitchStartOk(result);
                UpdateUI_SwitchOn(result);
            }
        });
    }

    //开-带控制计时
    public void doSwitchOnTime(int sec) {
        SwitchTime = sec;
        doSwitchOn();
    }

    //开-带控制数量
    public void doSwitchOnQty(double qty) {
        SwitchQty = qty;
        doSwitchOn();
    }

    //开-带控制数量
    public void doSwitchOnQtyFeed(int time, double qty) {
        SwitchTime = time;
        SwitchQty = qty;
        doSwitchOn();
    }

    //关
    public void doSwitchOff() {

        TimerCancel();

        SwitchEnd();

        new UtilSubeiTask(TAG + "-关" + SwitchName).doTask(new UtilSubeiTask.Task() {
            @Override
            public SubeiReturnMessage onTask() {
                SubeiReturnMessage ret=null;
                //双继电器
                if (SwitchFlag == EnumSwitchFlag.Flag2) {
                    //ret = HouseInfo_PLC.getInstance().WriteRelayOn_Double(HouseInfo.getInstance().serialPortUtil_Plc, SwitchNo + 1, SwitchNo);
                }
                //单继电器
                else {
                    //ret = HouseInfo_PLC.getInstance().WriteRelay(HouseInfo.getInstance().serialPortUtil_Plc, SwitchNo, 0);
                }
                //测试
                if (SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest) {
                    ret = SubeiReturnMessage.GetInfoOk("测试");
                }
                return ret;
            }

            @Override
            public void onFinish(SubeiReturnMessage result) {
                SwitchEndOk(result);
                UpdateUI_SwitchOff(result);
            }
        });

    }

    ///////////////////////////////////////////////////////////////////

    void QtyStart() {

        if (SwitchTimerQty != null) SwitchTimerQty.cancel();

        if (SwitchQty <= 0) {
            return;
        }

        if (SwitchType == EnumSwitchType.CountQty || SwitchType == EnumSwitchType.CountQtyFeed) {
            SwitchTimerQty = new CountDownTimer(24 * 60 * 60 * 1000, 1000) {
                @Override
                public void onTick(long millisUntilFinished) {

                    doCheckQtyRes checkQtyRes = _callback.onDoCheckQty(SwitchQty);
                    if (checkQtyRes == null) checkQtyRes = doCheckQtyRes.GetCheckQtyFinish(0, "");

                    if (_callbackTask != null) {
                        _callbackTask.onStep(checkQtyRes.qtyReal);
                    }

                    SubeiDeviceInfo.getInstance().deviceInfoDataAt.switchListOn.SwitchStep(SwitchNo + "", SwitchTime, SwitchQty, checkQtyRes.qtyReal);
                    SubeiDeviceInfo.getInstance().deviceInfoDataAt.switchListOn.SwitchStep(SwitchNo + "", SwitchTime, SwitchQty, checkQtyRes.qtyReal);
                    _callbackUI.onInfo(SwitchQty + "/" + SubeiConvert.toQty(checkQtyRes.qtyReal, 2));

                    if (checkQtyRes.Status) {
                        SwitchTimerQty.cancel();
                        doSwitchOff();
                    }
                }

                @Override
                public void onFinish() {

                }
            };
            SwitchTimerQty.start();
        }

    }

    //计时任务开始
    void TimerStart() {

        /////////////////////////////

        if (SwitchTimer != null) SwitchTimer.cancel();

        if (SwitchTime <= 0) {
            return;
        }

        if (SwitchType == EnumSwitchType.CountTime) {
            SwitchTimer = new CountDownTimer(SwitchTime * 60 * 1000, 1000) {
                @Override
                public void onTick(long millisUntilFinished) {

                    long sec = millisUntilFinished / 1000;
                    _callback.onDoStep(sec);
                    _callbackUI.onInfo(sec + "秒");
                    Log.d("按钮操作", "【" + SwitchName + "】---定时倒计时---" + sec + "秒");

                }

                @Override
                public void onFinish() {
                    doSwitchOff();
                }
            };
            SwitchTimer.start();
        }

    }

    //延时任务开始 双继电器-需要在延时10秒后断电
    void TimerStartDelayOn() {

        if (SwitchTimerDelay != null) {
            SwitchTimerDelay.cancel();
        }

        SwitchStatusRun = EnumSwitchStatusRun.StatusStart;

        //双继电器
        if (SwitchFlag == EnumSwitchFlag.Flag2) {

            Switching = true;

            SwitchTimerDelay = new CountDownTimer(10 * 1000, 1000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    long sec = millisUntilFinished / 1000;
                    _callbackUI.onInfo("延时" + sec + "秒");
                    Log.w("按钮操作", "【" + SwitchName + "】---延时倒计时---" + sec + "秒-----------这个延时断电-----&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                }

                @Override
                public void onFinish() {
                    //
                    _callbackUI.onInfo("-");
                    new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
                        @Override
                        public SubeiReturnMessage onTask() {
                            SubeiReturnMessage ret =null;// HouseInfo_PLC.getInstance().WriteRelay(HouseInfo.getInstance().serialPortUtil_Plc, SwitchNo, 0);
                            if (SwitchFlag == EnumSwitchFlag.Flag2) {
                                //HouseInfo_PLC.getInstance().WriteRelay(HouseInfo.getInstance().serialPortUtil_Plc, SwitchNo + 1, 0);
                            }
                            if (SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest) {
                                ret = SubeiReturnMessage.GetInfoOk("测试");
                            }
                            return ret;
                        }

                        @Override
                        public void onFinish(SubeiReturnMessage result) {
                            Switching = false;
                            if (_callback != null) {
                                int timeRelay = _callback.onStartOkFinish( SwitchTime, SwitchQty);
                                if (timeRelay > 0) {
                                    try {
                                        Thread.sleep(timeRelay * 1000);
                                    } catch (Exception ex) {
                                    }
                                }
                            }
                            //定时
                            if (SwitchType == EnumSwitchType.CountTime) {
                                TimerStart();
                            }
                            //定量
                            else if (SwitchType == EnumSwitchType.CountQty || SwitchType == EnumSwitchType.CountQtyFeed) {
                                QtyStart();
                            }
                        }
                    });
                }
            };
            SwitchTimerDelay.start();
        }
        //单继电器
        else {
            Switching = false;
            if (_callback != null) {
                int timeRelay = _callback.onStartOkFinish( SwitchTime, SwitchQty);
                if (timeRelay > 0) {
                    try {
                        Thread.sleep(timeRelay * 1000);
                    } catch (Exception ex) {
                    }
                }
            }
            //定时
            if (SwitchType == EnumSwitchType.CountTime) {
                TimerStart();
            }
            //定量
            else if (SwitchType == EnumSwitchType.CountQty || SwitchType == EnumSwitchType.CountQtyFeed) {
                QtyStart();
            }
        }

    }

    //延时任务开始 双继电器-需要在延时10秒后断电
    void TimerStartDelayOff() {

        if (SwitchTimerDelay != null) {
            SwitchTimerDelay.cancel();
        }

        SwitchStatusRun = EnumSwitchStatusRun.StatusEnd;

        //双继电器
        if (SwitchFlag == EnumSwitchFlag.Flag2) {

            Switching = true;

            SwitchTimerDelay = new CountDownTimer(10 * 1000, 1000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    long sec = millisUntilFinished / 1000;
                    _callbackUI.onInfo("延时" + sec + "秒");
                    Log.w("按钮操作", "【" + SwitchName + "】---延时倒计时---" + sec + "秒-----------这个延时断电-----&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                }

                @Override
                public void onFinish() {
                    //
                    _callbackUI.onInfo("-");
                    new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
                        @Override
                        public SubeiReturnMessage onTask() {
                            SubeiReturnMessage ret = null; //HouseInfo_PLC.getInstance().WriteRelay(HouseInfo.getInstance().serialPortUtil_Plc, SwitchNo, 0);
                            if (SwitchFlag == EnumSwitchFlag.Flag2) {
                                //HouseInfo_PLC.getInstance().WriteRelay(HouseInfo.getInstance().serialPortUtil_Plc, SwitchNo + 1, 0);
                            }
                            if (SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest) {
                                ret = SubeiReturnMessage.GetInfoOk("测试");
                            }
                            return ret;
                        }

                        @Override
                        public void onFinish(SubeiReturnMessage result) {
                            Switching = false;
                        }
                    });
                }
            };
            SwitchTimerDelay.start();
        }
        //单继电器
        else {
            Switching = false;
        }

    }

    //计时任务取消
    void TimerCancel() {
        if (SwitchTimerDelay != null) {
            SwitchTimerDelay.cancel();
        }
        if (SwitchTimer != null) {
            SwitchTimer.cancel();
        }
        if (SwitchTimerQty != null) {
            SwitchTimerQty.cancel();
        }
    }

    ///////////////////////////////////////////////////////////////////

    void UpdateUI_SwitchOn(SubeiReturnMessage result) {

        if (!SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest && !result.Status) {
            return;
        }

        //处理判断的开关状态
        SubeiDeviceInfo.getInstance().deviceInfoDataAt.SetSwitch(SwitchNo, SwitchName, SwitchType.getName(), true, SwitchTime, SwitchQty);

        //启动计时 2个计时 一个针对电磁阀的延时10秒断电的计时，

        //一个针对电磁阀的延时10秒断电的计时，
        TimerStartDelayOn();
        //一个是开阀指定时长结果的计时

    }

    void UpdateUI_SwitchOff(SubeiReturnMessage result) {

        if (!SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTest && result != null && !result.Status) {
            return;
        }

        SubeiDeviceInfo.getInstance().deviceInfoDataAt.SetSwitch(SwitchNo, SwitchName, SwitchType.getName(), false, SwitchTime, SwitchQty);

        //如电磁阀-延时10秒关闭
        TimerStartDelayOff();

    }

    ///////////////////////////////////////////////////////////////////

    private void SwitchStart(boolean status) {
        //
        SwitchStatusRun = EnumSwitchStatusRun.StatusStart;
        //
        if (_callbackUI != null) {
            _callbackUI.onInfo("...");
            _callbackUI.onStart();
        }
        if (_callback != null) {
            _callback.onStart();
        }
    }

    private void SwitchStartOk(SubeiReturnMessage result) {
        //
        SwitchStatusRun = EnumSwitchStatusRun.StatusStartOk;
        //
        if (_callbackUI != null) {
            _callbackUI.onStartOk(result);
        }
        if (_callback != null) {
            _callback.onStartOk(SwitchTime, SwitchQty);
        }
    }

    private void SwitchEnd() {

        if (_callback != null) {
            int timeDelay = _callback.onEndInit();
            if (timeDelay > 0) {
                try {
                    Thread.sleep(timeDelay * 1000);
                } catch (Exception ex) {
                }
            }
        }

        //
        SwitchStatusRun = EnumSwitchStatusRun.StatusEnd;
        //
        if (_callbackUI != null) {
            _callbackUI.onEnd();
        }
        if (_callback != null) {
            _callback.onEnd();
        }
    }

    private void SwitchEndOk(SubeiReturnMessage result) {
        //
        SwitchStatusRun = EnumSwitchStatusRun.StatusEndOk;
        //
        if (_callbackUI != null) {
            _callbackUI.onEndOk(result);
        }
        if (_callback != null) {
            _callback.onEndOk();
        }
        if (_callbackTask != null) {
            _callbackTask.onEndOk(SubeiReturnMessage.GetInfoOk(""));
        }
    }


}

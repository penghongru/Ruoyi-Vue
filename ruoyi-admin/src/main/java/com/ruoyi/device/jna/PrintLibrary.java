package com.ruoyi.device.jna;

import com.sun.jna.Library;
import com.sun.jna.Native;

public interface PrintLibrary extends Library {

    PrintLibrary INSTANCE = Native.load("dll/ThLPrinterDLL.dll", PrintLibrary.class);
//    PrintLibrary INSTANCE = Native.load("msvcrt", PrintLibrary.class);


    void printf(String format, Object... args);

    /**
     * 打开与主机通讯的打印机的串行端口或USB口。
     *
     * @param iPort 为主机与打印机通讯的端口，其值为：1～50，其中１～49为串口端口号，50对应USB端口 。
     * @param baud  设置主机与打印机通讯的波特率，其值为：2400～921600。默认值为 9600。
     * @return 如果打开串口或USB打印机成功，则打印机将返回 0，如果打开失败，则返回-1。
     */
    int GcOpenPrinter(int iPort, int baud);

    /**
     * 关闭与主机通讯的打印机的串行端口或USB口。
     *
     * @return 关闭打印机串口或USB端口成功，则打印机将返回 0。
     */
    int GcClosePrinter();

    /**
     * 允许／禁止字节状态返回回调函数。
     * @param iEnable 设置状态返回回调函数是否有效。参数 iEnable 的值为０或１。默认值为０，此时回调函数不发挥作用
     * @return 如果函数执行成功，则将返回 0。
     */
    int GcEnableCallBackFunc(int iEnable);

    /**
     * 执行切刀动作，发一次切一次。
     * @param nTime 参数 nTime 的取值范围为１。
     * @return 函数执行成功将返回０，如果发生任何错误打印机都将返回-１。
     */
    int GcCutPaper(byte nTime);

    /**
     * 当前纸张模式切换指令。
     * @param cMode 参数 cMode的取值范围为0-3。 0，连续纸；1，标签纸每张切 ；2.标签纸末尾切；3，黑标纸；该纸张模式切换，断电保存。
     * @return 函数执行成功将返回０，如果发生任何错误打印机都将返回-１。
     */
    int GcPaperModeSwitch(byte cMode);

    /**
     * 发送学习指令进行自动学习纸张并切换纸张模式。
     * @return 函数执行成功将返回０，如果发生任何错误打印机都将返回-１。
     */
    int GcLabelStudyMode();

    /**
     * 实时传输打印机状态。
     * @param iStatus 参数 iStatus返回打印状态内容
     * @return 返回打印机状态，如果返回0表示打印机工作正常，返回1，表示抬杆错误， 2，表示纸尽 3表示堵纸 4， 表示过温   5表示纸将尽 。
     */
    int GcRealtimeGetStatus(byte iStatus);

    /**
     * 送设置相应速度档位。
     * @param cSpeed 参数 cSpeed的取值范围为1-5。
     * @return 函数执行成功将返回０，如果发生任何错误打印机都将返回-１。
     */
    int GcSelectPrintSpeed(byte cSpeed);

    /**
     * 设置每档速度的浓度档位。
     * @param cLevel 参数 cLevel的取值范围为1-5。
     * @return 函数执行成功将返回０，如果发生任何错误打印机都将返回-１。
     */
    int GcSelectPrintDensity(byte cLevel);

    /**
     * 执行 n 点行走纸，没点行0.125mm。
     * @param nNum 参数 nNum的取值范围为0≤ nNum ≤ 255。
     * @return 函数执行成功将返回０，如果发生任何错误打印机都将返回-１。
     */
    int GcPrintFeedPaper(int nNum);

    /**
     * 设置对齐方式。
     * @param nNum 参数 nNum的取值范围为0-2   0 表示左对齐， 1中对齐， 2右对齐
     * @return 函数执行成功将返回０，如果发生任何错误打印机都将返回-１。
     */
    int GcSelectJustification(int nNum);

    int GcPrintRasterBitImage(String szBmpFile, int mode);

}

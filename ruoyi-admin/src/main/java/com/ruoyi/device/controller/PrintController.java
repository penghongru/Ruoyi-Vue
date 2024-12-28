package com.ruoyi.device.controller;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.device.domain.PrintImageBody;
import com.ruoyi.device.jna.PrintLibrary;
import com.ruoyi.device.service.PrintService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.print.PrintException;
import java.awt.print.PrinterException;
import java.io.IOException;

@Api(tags = "打印机控制")
@RequestMapping("/native/device/print")
@RestController
public class PrintController {

    @Resource
    private PrintService printService;


    public static void main(String[] args) throws IOException {
//        PrintLibrary.INSTANCE.printf("测试msvcrt");
//        PrintImageBody body = new PrintImageBody();
//        body.setPath("E:\\Download\\test1.bmp");
//        body.setMode(0);
//        File file = new File(body.getPath());
//        FileInputStream fis = new FileInputStream(file);
//        byte[] fileBytes = new byte[(int) file.length()];
//        fis.read(fileBytes);
//        fis.close();

        System.out.println(PrintLibrary.INSTANCE.GcPrintRasterBitImage("E:\\WorkSpace\\hazardous-waste\\RuoYi-Vue\\ruoyi-admin\\src\\main\\resources\\dll\\test1.bmp", 0));
    }

    @ApiOperation("打开与主机通讯的打印机的串行端口或USB口")
    @PostMapping("/open/{port}/{baud}")
    @ApiResponse(code = 200, message = "如果打开串口或USB打印机成功，则打印机将返回 0，如果打开失败，则返回-1。", response = AjaxResult.class)
    public AjaxResult printOpen(
            @PathVariable("port") @ApiParam(name = "为主机与打印机通讯的端口，其值为：1～50，其中１～49为串口端口号，50对应USB端口 。") int port,
            @PathVariable("baud") @ApiParam(name = "设置主机与打印机通讯的波特率，其值为：2400～921600。默认值为 9600。") int baud
    ) {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcOpenPrinter(port, baud));
    }

    @ApiOperation("关闭与主机通讯的打印机的串行端口或USB口")
    @PostMapping("/close")
    @ApiResponse(code = 200, message = "关闭打印机串口或USB端口成功，则打印机将返回 0。", response = AjaxResult.class)
    public AjaxResult printClose() {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcClosePrinter());
    }

    @ApiOperation("执行切刀动作，发一次切一次")
    @PostMapping("/paper/cut/{time}")
    @ApiResponse(code = 200, message = "函数执行成功将返回0，如果发生任何错误打印机都将返回-1。", response = AjaxResult.class)
    public AjaxResult cutPaper(
            @PathVariable("time")
            @ApiParam(name = "参数 time 的取值范围为1。")
            byte time) {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcCutPaper(time));
    }

    @ApiOperation("当前纸张模式切换指令")
    @PostMapping("/paper/mode/{mode}")
    @ApiResponse(code = 200, message = "函数执行成功将返回0，如果发生任何错误打印机都将返回-1", response = AjaxResult.class)
    public AjaxResult switchPaperMode(
            @PathVariable("mode")
            @ApiParam(name = "取值范围为0-3。 0，连续纸；1，标签纸每张切 ；2.标签纸末尾切；3，黑标纸；该纸张模式切换，断电保存。")
            byte mode) {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcPaperModeSwitch(mode));
    }

    @ApiOperation("发送学习指令进行自动学习纸张并切换纸张模式")
    @PostMapping("/label/mode/study")
    @ApiResponse(code = 200, message = "函数执行成功将返回0，如果发生任何错误打印机都将返回-1", response = AjaxResult.class)
    public AjaxResult labelModeStudy() {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcLabelStudyMode());
    }

    @ApiOperation("实时传输打印机状态")
    @PostMapping("/status/{status}")
    @ApiResponse(code = 200, message = "返回打印机状态，如果返回0表示打印机工作正常，返回1，表示抬杆错误， 2，表示纸尽 3表示堵纸 4， 表示过温   5表示纸将尽 ", response = AjaxResult.class)
    public AjaxResult realTimeStatus(
            @PathVariable("status")
            @ApiParam(name = "返回打印状态内容")
            byte status) {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcRealtimeGetStatus(status));
    }

    @ApiOperation("设置相应速度档位")
    @PostMapping("/speed/{speed}")
    @ApiResponse(code = 200, message = "返回打印机状态，如果返回0表示打印机工作正常，返回1，表示抬杆错误， 2，表示纸尽 3表示堵纸 4， 表示过温   5表示纸将尽 ", response = AjaxResult.class)
    public AjaxResult printSpeed(
            @PathVariable("speed")
            @ApiParam(name = "取值范围为1-5")
            byte speed) {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcSelectPrintSpeed(speed));
    }

    @ApiOperation("设置每档速度的浓度档位")
    @PostMapping("/density/{level}")
    @ApiResponse(code = 200, message = "返回打印机状态，如果返回0表示打印机工作正常，返回1，表示抬杆错误， 2，表示纸尽 3表示堵纸 4， 表示过温   5表示纸将尽 ", response = AjaxResult.class)
    public AjaxResult printDensity(
            @PathVariable("level")
            @ApiParam(name = "取值范围为1-5")
            byte level) {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcSelectPrintDensity(level));
    }

    @ApiOperation("执行 n 点行走纸，每点行0.125mm")
    @PostMapping("/feed/{num}")
    @ApiResponse(code = 200, message = "返回打印机状态，如果返回0表示打印机工作正常，返回1，表示抬杆错误， 2，表示纸尽 3表示堵纸 4， 表示过温   5表示纸将尽 ", response = AjaxResult.class)
    public AjaxResult printDensity(
            @PathVariable("num")
            @ApiParam(name = "取值范围为0≤ num ≤ 255")
            int num) {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcPrintFeedPaper(num));
    }

    @ApiOperation("设置对齐方式")
    @PostMapping("/justification/{num}")
    @ApiResponse(code = 200, message = "返回打印机状态，如果返回0表示打印机工作正常，返回1，表示抬杆错误， 2，表示纸尽 3表示堵纸 4， 表示过温   5表示纸将尽 ", response = AjaxResult.class)
    public AjaxResult printJustification(
            @PathVariable("num")
            @ApiParam(name = "取值范围为0-2   0 表示左对齐， 1中对齐， 2右对齐")
            int num) {
        return AjaxResult.success(PrintLibrary.INSTANCE.GcSelectJustification(num));
    }

    @ApiOperation("将真彩色位图转化为光栅位图打印")
    @PostMapping("/image/print")
    @ApiResponse(code = 200, message = "返回打印机状态，如果返回0表示打印机工作正常，返回1，表示抬杆错误， 2，表示纸尽 3表示堵纸 4， 表示过温   5表示纸将尽 ", response = AjaxResult.class)
    public AjaxResult printRasterBitImage(@RequestBody PrintImageBody body) throws IOException, PrintException {
        printService.print(body.getType(), body.getPath());
        return AjaxResult.success();
    }


}

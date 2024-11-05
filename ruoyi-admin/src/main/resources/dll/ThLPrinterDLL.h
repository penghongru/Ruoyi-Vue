
// The following ifdef block is the standard way of creating macros which make exporting 
// from a DLL simpler. All files within this DLL are compiled with the THLPRINTERDLL_EXPORTS
// symbol defined on the command line. this symbol should not be defined on any project
// that uses this DLL. This way any other project whose source files include this file see 
// THLPRINTERDLL_API functions as being imported from a DLL, wheras this DLL sees symbols
// defined with this macro as being exported.
/*#ifdef THLPRINTERDLL_EXPORTS
#define THLPRINTERDLL_API __declspec(dllexport)
#else
#define THLPRINTERDLL_API __declspec(dllimport)
#endif

// This class is exported from the ThLPrinterDLL.dll
class THLPRINTERDLL_API CThLPrinterDLL {
public:
	CThLPrinterDLL(void);
	// TODO: add your methods here.
};

extern THLPRINTERDLL_API int nThLPrinterDLL;

THLPRINTERDLL_API int fnThLPrinterDLL(void);*/

#ifndef ThLPrinterDLL
#define ThLPrinterDLL

//函数返回值
#define K_OK		0
#define K_FAILED	-1

//串口流控制
#define NONSHAKE	0
#define RTSCTS		1
#define XONOFF		2
#define DTRDSR		3

//串口波特率
#define B2400		1
#define B4800		2
#define B7200		3
#define B9600		4  //default
#define B19200		5
#define B38400		6
#define B57600		7
#define B115200 	8

//打印机状态
#define ERR_SUCESS     0
#define ERR_PAPEREND   1
#define ERR_LIFTUP     2
#define ERR_BLOCK      3
#define ERR_OVERHOT    4
#define ERR_PAPERNEND  5

//打印机纸张模式
#define ERR_CONTINUE        1
#define ERR_LABELEVERYCUT   2
#define ERR_LABELLASTCUT    3
#define ERR_STACK           4
//通信端口号

#define COM1		1
#define COM2		2
#define COM3		3
#define COM4		4
#define COM5		5
#define COM6		6
#define COM7		7
#define	COM8		8
#define COM9		9
#define COM10		10
#define LTP1		11
#define LTP2		12
typedef int (WINAPI *STATUS_PROC)(BYTE pParam);

#ifdef __cplusplus
extern "C"
{
#endif
//打开打印机端口。    @1
int WINAPI GcOpenPrinter(int iPort,int baud);

//关闭打印机端口。           @2
int WINAPI GcClosePrinter();

 //启用\取消字节状态返回回调函数。         @3            
int WINAPI GcEnableCallBackFunc(int iEnable=0);

//设置单字节状态返回回调函数 ,仅适用于串口打印机      @4
//(当打印机状态变化时,会上传一个状态字节)
int WINAPI GcSetCallBackFunc(STATUS_PROC pCallBackFunc);

//切刀指令 命令：ESC i                    @5
int WINAPI GcCutPaper(char nTime);

// 当前纸张模式切换指令。 命令：1B 01  @6
int WINAPI GcPaperModeSwitch(char cMode);

//  学习指令      命令: 1B 1B @7
int WINAPI GcLabelStudyMode();



//获取打印机状态,iStatus的值为：1～5    命令：DLE EOT     @8
int WINAPI GcRealtimeGetStatus(BYTE & iStatus);

//获取打印机纸张模式状态,1:连续纸 2:标签纸每张切 3:标签纸末尾切 4:黑标纸
int WINAPI GcRealtimeGetPaperMode();

// 速度档位指令。命令：1D 46 xx @9
int WINAPI GcSelectPrintSpeed(char cSpeed);

// 浓度档位指令。命令：1D 47 xx @10
int WINAPI GcSelectPrintDensity(char cLevel);
int WINAPI GcPrintSelf();

//每次开机重启后蜂鸣器默认是打开的 true:打开
int  WINAPI GcOpenBuzzer(bool On);
//打印并进纸n点行, n=0～255。命令：ESC J          @11
int WINAPI GcPrintFeedPaper(int nNum);

int WINAPI GcPrintRoolBackPaper(int nNum);

//选择对齐方式 //nNum=0 	左对齐。   命令：ESC  a       @12
//nNum=1  居中  //nNum=2 	右对齐
int WINAPI GcSelectJustification(int nNum);

//打印光栅位图 用m指定的模式打印NV位图n。  命令:GS v 0 m xL xH yL yH d1...dk @13
int WINAPI GcPrintRasterBitImage(char *szBmpFile, int mode);

//打印2色位图
int WINAPI GcPrintRaster2BitImage(char *szBmpFile, int mode);


//otsu
int WINAPI GcPrintOtsu2RasterBitImage(char *szBmpFile, int mode);

//bThresValue ： 1-254
int WINAPI GcPrintSetGrayThreshold(BYTE  bThresValue);

int WINAPI GcPrintFloyd2RasterBitImage(char *szBmpFile, int mode);
int WINAPI GcPrintFloyd3RasterBitImage(char *szBmpFile, int mode);
int WINAPI GcPrintBayer8RasterBitImage(char *szBmpFile, int mode);

BYTE WINAPI SetByte(BYTE byte, int Index);

#ifdef __cplusplus
}
#endif

#endif
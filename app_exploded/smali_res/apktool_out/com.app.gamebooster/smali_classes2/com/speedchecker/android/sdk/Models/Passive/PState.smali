.class public Lcom/speedchecker/android/sdk/Models/Passive/PState;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final SUB_PREFIX_STR:Ljava/lang/String; = "subId_"


# instance fields
.field public SNR:I

.field private volatile callStateChangedTimestamp:J

.field private volatile dataConnectionStateChangedTimestamp:J

.field public defaultSubscriptionId:I

.field private volatile generateNewStateTimestamp:J

.field public lCDMA_ECIO:I

.field public lCDMA_LEVEL:I

.field public lCDMA_dBm:I

.field public lCallState:I

.field public lCellBandwidths:[I

.field public lChNumber:I

.field public lDataConnection:I

.field public lDuplexMode:Ljava/lang/String;

.field public lEVDO_SNR:I

.field public lGSM_BER:I

.field public lGSM_BER_RAW:I

.field public lGSM_LEVEL:I

.field public lGSM_RSSI:I

.field public lGSM_RSSI_RAW:I

.field public lGSM_TIMING_ADVANCE:I

.field public lLTE_CQI:I

.field public lLTE_LEVEL:I

.field public lLTE_RSRP:I

.field public lLTE_RSRP_RAW:I

.field public lLTE_RSRQ:I

.field public lLTE_RSRQ_RAW:I

.field public lLTE_RSSI:I

.field public lLTE_RSSNR:I

.field public lLTE_TIMING_ADVANCE:I

.field public lNR_CSI_RSRP:I

.field public lNR_CSI_RSRQ:I

.field public lNR_CSI_SINR:I

.field public lNR_LEVEL:I

.field public lNR_SS_RSRP:I

.field public lNR_SS_RSRQ:I

.field public lNR_SS_SINR:I

.field public lServiceState:I

.field public volatile lServiceStateStr:Ljava/lang/String;

.field public lSignalStrength:Landroid/telephony/SignalStrength;

.field public volatile lSignalStrengthStr:Ljava/lang/String;

.field public lTDSCDMA_LEVEL:I

.field public lTDSCDMA_RSRP:I

.field public lWCDMA_ECNO:I

.field public lWCDMA_RSCP:I

.field public lWCDMA_RSCP_RAW:I

.field private lastListenerUpdateTime:J

.field final listenersLooperForPState:[Landroid/os/Looper;

.field private pStateListener:Landroid/telephony/PhoneStateListener;

.field private pStateListenerTimeoutThread:Ljava/lang/Thread;

.field private volatile serviceStateChangedTimestamp:J

.field private volatile signalStrengthsChangedTimestamp:J

.field public subscriptionId:I

.field public t5GMode:Ljava/lang/String;

.field public tActiveConnection:Ljava/lang/String;

.field public tCallState:I

.field public tCellID:I

.field public tCellInfoList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/telephony/CellInfo;",
            ">;"
        }
    .end annotation
.end field

.field public tChNumber:I

.field public tDataState:I

.field public tIsDataEnabled:Z

.field public tIsRoaming:Z

.field public tNetworkCountryIso:Ljava/lang/String;

.field public tNetworkOperator:Ljava/lang/String;

.field public tNetworkOperatorName:Ljava/lang/String;

.field public tNetworkType:I

.field public tPhoneTypeStr:Ljava/lang/String;

.field public tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

.field public tSimCountryIso:Ljava/lang/String;

.field public tSimOperator:Ljava/lang/String;

.field public tSimOperatorName:Ljava/lang/String;

.field private telephonyManager:Landroid/telephony/TelephonyManager;


# direct methods
.method public constructor <init>(Landroid/telephony/TelephonyManager;I)V
    .locals 3

    .line 66
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7fffffff

    .line 67
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    .line 68
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I

    .line 69
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceState:I

    const/4 v1, 0x0

    .line 70
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceStateStr:Ljava/lang/String;

    .line 71
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrengthStr:Ljava/lang/String;

    .line 72
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrength:Landroid/telephony/SignalStrength;

    const/4 v2, 0x0

    .line 73
    iput v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->SNR:I

    .line 74
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_RSRP:I

    .line 75
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_LEVEL:I

    .line 76
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    .line 77
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_ECNO:I

    .line 78
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    .line 79
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_LEVEL:I

    .line 80
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_TIMING_ADVANCE:I

    .line 81
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    .line 82
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    .line 83
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lEVDO_SNR:I

    .line 84
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_LEVEL:I

    .line 85
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    .line 86
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    .line 87
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSNR:I

    .line 88
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_CQI:I

    .line 89
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSI:I

    .line 90
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_LEVEL:I

    .line 91
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_TIMING_ADVANCE:I

    .line 92
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    .line 93
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_SINR:I

    .line 94
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRQ:I

    .line 95
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRP:I

    .line 96
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_SINR:I

    .line 97
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRQ:I

    .line 98
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRP:I

    .line 99
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_LEVEL:I

    .line 100
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP_RAW:I

    .line 101
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ_RAW:I

    .line 102
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER_RAW:I

    .line 103
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI_RAW:I

    .line 104
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP_RAW:I

    .line 105
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    .line 106
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    .line 107
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    .line 108
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    .line 109
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    .line 110
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    .line 111
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkCountryIso:Ljava/lang/String;

    .line 112
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimCountryIso:Ljava/lang/String;

    .line 113
    iput-boolean v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsDataEnabled:Z

    .line 114
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    .line 115
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    .line 116
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    .line 117
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    .line 118
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    .line 119
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    .line 120
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lChNumber:I

    .line 121
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCellBandwidths:[I

    .line 122
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    .line 123
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperatorName:Ljava/lang/String;

    .line 124
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListener:Landroid/telephony/PhoneStateListener;

    .line 125
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListenerTimeoutThread:Ljava/lang/Thread;

    const/4 v1, 0x1

    .line 126
    new-array v1, v1, [Landroid/os/Looper;

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->listenersLooperForPState:[Landroid/os/Looper;

    .line 127
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->defaultSubscriptionId:I

    .line 128
    iput-boolean v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsRoaming:Z

    .line 129
    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    .line 130
    iput p2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    .line 131
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object p1

    .line 132
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->defaultSubscriptionId:I

    return-void
.end method

.method public constructor <init>(Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7fffffff

    .line 2
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    .line 3
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I

    .line 4
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceState:I

    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceStateStr:Ljava/lang/String;

    .line 6
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrengthStr:Ljava/lang/String;

    .line 7
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrength:Landroid/telephony/SignalStrength;

    const/4 v2, 0x0

    .line 8
    iput v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->SNR:I

    .line 9
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_RSRP:I

    .line 10
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_LEVEL:I

    .line 11
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    .line 12
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_ECNO:I

    .line 13
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    .line 14
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_LEVEL:I

    .line 15
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_TIMING_ADVANCE:I

    .line 16
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    .line 17
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    .line 18
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lEVDO_SNR:I

    .line 19
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_LEVEL:I

    .line 20
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    .line 21
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    .line 22
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSNR:I

    .line 23
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_CQI:I

    .line 24
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSI:I

    .line 25
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_LEVEL:I

    .line 26
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_TIMING_ADVANCE:I

    .line 27
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    .line 28
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_SINR:I

    .line 29
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRQ:I

    .line 30
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRP:I

    .line 31
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_SINR:I

    .line 32
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRQ:I

    .line 33
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRP:I

    .line 34
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_LEVEL:I

    .line 35
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP_RAW:I

    .line 36
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ_RAW:I

    .line 37
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER_RAW:I

    .line 38
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI_RAW:I

    .line 39
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP_RAW:I

    .line 40
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    .line 41
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    .line 42
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    .line 43
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    .line 44
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    .line 45
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    .line 46
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkCountryIso:Ljava/lang/String;

    .line 47
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimCountryIso:Ljava/lang/String;

    .line 48
    iput-boolean v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsDataEnabled:Z

    .line 49
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    .line 50
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    .line 51
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    .line 52
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    .line 53
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    .line 54
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    .line 55
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lChNumber:I

    .line 56
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCellBandwidths:[I

    .line 57
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    .line 58
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperatorName:Ljava/lang/String;

    .line 59
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListener:Landroid/telephony/PhoneStateListener;

    .line 60
    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListenerTimeoutThread:Ljava/lang/Thread;

    const/4 v1, 0x1

    .line 61
    new-array v1, v1, [Landroid/os/Looper;

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->listenersLooperForPState:[Landroid/os/Looper;

    .line 62
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    .line 63
    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->defaultSubscriptionId:I

    .line 64
    iput-boolean v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsRoaming:Z

    .line 65
    invoke-virtual {p0, p1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->copy(Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    return-void
.end method

.method private _registerListenersForPState(Z)V
    .locals 2

    new-instance v0, LSj1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LSj1;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListener:Landroid/telephony/PhoneStateListener;

    if-eqz p1, :cond_0

    const/16 p1, 0x161

    goto :goto_0

    :cond_0
    const/16 p1, 0x141

    :goto_0
    :try_start_0
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    invoke-virtual {v1, v0, p1}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-direct {p0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->startPStateListenersTimeoutThread()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/speedchecker/android/sdk/Models/Passive/PState;Z)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->_registerListenersForPState(Z)V

    return-void
.end method

.method public static synthetic access$102(Lcom/speedchecker/android/sdk/Models/Passive/PState;J)J
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->serviceStateChangedTimestamp:J

    return-wide p1
.end method

.method public static synthetic access$202(Lcom/speedchecker/android/sdk/Models/Passive/PState;J)J
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->callStateChangedTimestamp:J

    return-wide p1
.end method

.method public static synthetic access$302(Lcom/speedchecker/android/sdk/Models/Passive/PState;J)J
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->dataConnectionStateChangedTimestamp:J

    return-wide p1
.end method

.method public static synthetic access$400(Lcom/speedchecker/android/sdk/Models/Passive/PState;)J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->signalStrengthsChangedTimestamp:J

    return-wide v0
.end method

.method public static synthetic access$402(Lcom/speedchecker/android/sdk/Models/Passive/PState;J)J
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->signalStrengthsChangedTimestamp:J

    return-wide p1
.end method

.method public static synthetic access$500(Lcom/speedchecker/android/sdk/Models/Passive/PState;)J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->generateNewStateTimestamp:J

    return-wide v0
.end method

.method public static synthetic access$600(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/TelephonyManager;
    .locals 0

    iget-object p0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    return-object p0
.end method

.method public static synthetic access$700(Lcom/speedchecker/android/sdk/Models/Passive/PState;)Landroid/telephony/PhoneStateListener;
    .locals 0

    iget-object p0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListener:Landroid/telephony/PhoneStateListener;

    return-object p0
.end method

.method public static synthetic access$702(Lcom/speedchecker/android/sdk/Models/Passive/PState;Landroid/telephony/PhoneStateListener;)Landroid/telephony/PhoneStateListener;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListener:Landroid/telephony/PhoneStateListener;

    return-object p1
.end method

.method public static getPStatePerSIMList(Landroid/content/Context;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Passive/PState;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lbz2;->x(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object p0

    :try_start_0
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->w()Ljava/util/HashSet;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {p0, v2}, Landroid/telephony/TelephonyManager;->createForSubscriptionId(I)Landroid/telephony/TelephonyManager;

    move-result-object v3

    new-instance v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-direct {v4, v3, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PState;-><init>(Landroid/telephony/TelephonyManager;I)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v1, "No READ_PHONE_STATE permission"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PState;-><init>(Landroid/telephony/TelephonyManager;I)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-object v0
.end method

.method public static isChanged(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/Passive/PState;Lcom/speedchecker/android/sdk/Models/Passive/PState;)Z
    .locals 6

    new-instance v0, Lcom/speedchecker/android/sdk/Models/CellularTech;

    iget v1, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-direct {v0, v1}, Lcom/speedchecker/android/sdk/Models/CellularTech;-><init>(I)V

    new-instance v1, Lcom/speedchecker/android/sdk/Models/CellularTech;

    iget v2, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-direct {v1, v2}, Lcom/speedchecker/android/sdk/Models/CellularTech;-><init>(I)V

    iget v2, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    iget v3, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    if-ne v2, v3, :cond_1

    invoke-virtual {v1, v0}, Lcom/speedchecker/android/sdk/Models/CellularTech;->isEqual(Lcom/speedchecker/android/sdk/Models/CellularTech;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget v2, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    iget v3, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    if-ne v2, v3, :cond_1

    iget-object v2, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    if-eqz v2, :cond_0

    iget-object v3, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    if-eqz v3, :cond_0

    invoke-virtual {v2, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iget v3, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    iget v4, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    const-string v5, "state"

    if-eq v3, v4, :cond_2

    const-string p1, "MHT_CID_CHANGED"

    invoke-virtual {v2, v5, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v1, v0}, Lcom/speedchecker/android/sdk/Models/CellularTech;->isEqual(Lcom/speedchecker/android/sdk/Models/CellularTech;)Z

    move-result v0

    if-nez v0, :cond_3

    const-string p1, "MHT_NT_CHANGED"

    invoke-virtual {v2, v5, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    iget v0, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    iget v1, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    if-eq v0, v1, :cond_4

    const-string p1, "MHT_CH_NUM_CHANGED"

    invoke-virtual {v2, v5, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    iget-object p2, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    if-eqz p2, :cond_5

    iget-object p1, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    if-eqz p1, :cond_5

    invoke-virtual {p2, p1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_5

    const-string p1, "MHT_AC_CHANGED"

    invoke-virtual {v2, v5, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    :goto_1
    invoke-static {p0, v2}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    const/4 p0, 0x1

    return p0
.end method

.method private registerListenersForPState(Z)V
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListener:Landroid/telephony/PhoneStateListener;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    if-nez v0, :cond_1

    const-string p1, "PState::registerListenersForPState: telephonyManager == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/speedchecker/android/sdk/Models/Passive/a;

    invoke-direct {v1, p0, p1}, Lcom/speedchecker/android/sdk/Models/Passive/a;-><init>(Lcom/speedchecker/android/sdk/Models/Passive/PState;Z)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "PState_Listener_"

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    const/16 v2, 0x64

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method private startPStateListenersTimeoutThread()V
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListenerTimeoutThread:Ljava/lang/Thread;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_0
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/speedchecker/android/sdk/Models/Passive/b;

    invoke-direct {v1, p0}, Lcom/speedchecker/android/sdk/Models/Passive/b;-><init>(Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListenerTimeoutThread:Ljava/lang/Thread;

    const-string v1, "PStateListenerTimeoutThread"

    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->pStateListenerTimeoutThread:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method


# virtual methods
.method public copy(Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 2

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperatorName:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperatorName:Ljava/lang/String;

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceState:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceState:I

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrengthStr:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrengthStr:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrength:Landroid/telephony/SignalStrength;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrength:Landroid/telephony/SignalStrength;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceStateStr:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceStateStr:Ljava/lang/String;

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_LEVEL:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_RSRP:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_RSRP:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_TIMING_ADVANCE:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_TIMING_ADVANCE:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_LEVEL:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lEVDO_SNR:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lEVDO_SNR:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_LEVEL:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSNR:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSNR:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_CQI:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_CQI:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_TIMING_ADVANCE:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_TIMING_ADVANCE:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_LEVEL:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSI:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSI:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_ECNO:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_ECNO:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_SINR:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_SINR:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRQ:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRQ:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRP:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRP:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_SINR:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_SINR:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRQ:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRQ:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRP:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRP:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_LEVEL:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP_RAW:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ_RAW:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER_RAW:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI_RAW:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP_RAW:I

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkCountryIso:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkCountryIso:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimCountryIso:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimCountryIso:Ljava/lang/String;

    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    :goto_0
    iget-boolean v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsDataEnabled:Z

    iput-boolean v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsDataEnabled:Z

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lChNumber:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lChNumber:I

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCellBandwidths:[I

    if-eqz v0, :cond_0

    array-length v1, v0

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCellBandwidths:[I

    :cond_0
    iget-object v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->copy(Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;)Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    iget v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->defaultSubscriptionId:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->defaultSubscriptionId:I

    iget-wide v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lastListenerUpdateTime:J

    iput-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lastListenerUpdateTime:J

    iget-boolean v0, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsRoaming:Z

    iput-boolean v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsRoaming:Z

    iget-object p1, p1, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    return-void
.end method

.method public detect5GMode(Ljava/lang/Integer;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 v0, 0x14

    if-ne p1, v0, :cond_0

    iget p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    const v0, 0x7fffffff

    if-eq p1, v0, :cond_0

    if-lez p1, :cond_0

    const-string p1, "SA"

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    return-void

    :cond_0
    const-string p1, "NSA"

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    return-void
.end method

.method public fillJson(Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->fillJson(Lorg/json/JSONObject;Z)Lorg/json/JSONObject;

    move-result-object p1

    return-object p1
.end method

.method public fillJson(Lorg/json/JSONObject;Z)Lorg/json/JSONObject;
    .locals 11

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :cond_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 3
    :try_start_0
    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v1}, LSw2;->R(I)Ljava/lang/String;

    move-result-object v1

    .line 4
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    const/4 v3, 0x0

    const/4 v4, 0x1

    const v5, 0x7fffffff

    if-eqz v2, :cond_8

    .line 5
    const-string v6, "Timestamp"

    iget-object v2, v2, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->timeStamp:Ljava/lang/Long;

    invoke-virtual {v0, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 6
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    iget-object v2, v2, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->bands:[I

    if-eqz v2, :cond_2

    array-length v2, v2

    if-lez v2, :cond_2

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    iget-object v6, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->bands:[I

    array-length v7, v6

    move v8, v3

    :goto_0
    if-ge v8, v7, :cond_1

    aget v9, v6, v8

    .line 9
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, "|"

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    .line 10
    :cond_1
    const-string v6, "Bands"

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    sub-int/2addr v2, v4

    invoke-virtual {v7, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    :cond_2
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMCC()I

    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    const-string v6, "MCC"

    if-eq v2, v5, :cond_3

    .line 12
    :try_start_1
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMCC()I

    move-result v2

    invoke-virtual {v0, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    goto :goto_1

    .line 13
    :cond_3
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMCCStr()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_4

    .line 14
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMCCStr()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 15
    :cond_4
    :goto_1
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMNC()I

    move-result v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    const-string v6, "MNC"

    if-eq v2, v5, :cond_5

    .line 16
    :try_start_2
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMNC()I

    move-result v2

    invoke-virtual {v0, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    goto :goto_2

    .line 17
    :cond_5
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMNCStr()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_6

    .line 18
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMNCStr()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 19
    :cond_6
    :goto_2
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLAC()I

    move-result v2

    if-eq v2, v5, :cond_7

    .line 20
    const-string v2, "LAC"

    iget-object v6, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLAC()I

    move-result v6

    invoke-virtual {v0, v2, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 21
    :cond_7
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getTAC()I

    move-result v2

    if-eq v2, v5, :cond_8

    .line 22
    const-string v2, "TAC"

    iget-object v6, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getTAC()I

    move-result v6

    invoke-virtual {v0, v2, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 23
    :cond_8
    iget v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    if-eq v2, v5, :cond_9

    .line 24
    const-string v6, "CellID"

    invoke-virtual {v0, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 25
    :cond_9
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_a

    .line 26
    const-string v2, "NetworkType"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 27
    :cond_a
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_b

    .line 28
    const-string v1, "5GMode"

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 29
    :cond_b
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_c

    .line 30
    const-string v1, "ActiveConnType"

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    :cond_c
    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    if-eq v1, v5, :cond_d

    .line 32
    const-string v2, "ChNumber"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 33
    :cond_d
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCellBandwidths:[I

    if-eqz v1, :cond_e

    array-length v2, v1

    if-lez v2, :cond_e

    .line 34
    const-string v2, "CellBandwidths"

    invoke-static {v1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 35
    :cond_e
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    if-eqz v1, :cond_f

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_f

    .line 36
    const-string v1, "NetworkOperator"

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 37
    :cond_f
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    if-eqz v1, :cond_10

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_10

    .line 38
    const-string v1, "NetworkOperatorName"

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 39
    :cond_10
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    if-eqz v1, :cond_11

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_11

    .line 40
    const-string v1, "SimOperator"

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 41
    :cond_11
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkCountryIso:Ljava/lang/String;

    if-eqz v1, :cond_12

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_12

    .line 42
    const-string v1, "NetworkCountryIso"

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkCountryIso:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 43
    :cond_12
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimCountryIso:Ljava/lang/String;

    if-eqz v1, :cond_13

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_13

    .line 44
    const-string v1, "SimCountryIso"

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimCountryIso:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 45
    :cond_13
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    if-eqz v1, :cond_14

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_14

    .line 46
    const-string v1, "PhoneType"

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 47
    :cond_14
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    if-eqz v1, :cond_15

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_15

    .line 48
    const-string v1, "DuplexMode"

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 49
    :cond_15
    const-string v1, "Roaming"

    iget-boolean v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsRoaming:Z

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    if-eqz p2, :cond_19

    .line 50
    :try_start_3
    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    .line 51
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getServingCellInfo(Ljava/util/List;)Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    move-result-object v1

    .line 52
    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNeighborCellInfoList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    if-eqz v1, :cond_16

    .line 53
    const-string v5, "Servers"

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    const-string v7, "0"

    invoke-virtual {v1, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getJsonObject(Z)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v6, v7, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {p2, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_16
    if-eqz v2, :cond_18

    .line 54
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_18

    .line 55
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 56
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 57
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_17

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    .line 58
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getJsonObject(Z)Lorg/json/JSONObject;

    move-result-object v5

    invoke-virtual {v1, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 59
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    add-int/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_3

    .line 60
    :cond_17
    const-string v2, "Neighbours"

    invoke-virtual {p2, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 61
    :cond_18
    const-string v1, "CellList"

    invoke-virtual {v0, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 62
    :catch_0
    :cond_19
    :try_start_4
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "subId_"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    :catch_1
    return-object p1
.end method

.method public generateNewState(Landroid/content/Context;)V
    .locals 10

    const/16 v0, 0x14

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x0

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperatorName:Ljava/lang/String;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimCountryIso:Ljava/lang/String;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkCountryIso:Ljava/lang/String;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    const v3, 0x7fffffff

    iput v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    iput v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    iput v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    iput v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    iput v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    const/4 v2, 0x0

    iput-boolean v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsRoaming:Z

    iput-boolean v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsDataEnabled:Z

    iget-object v4, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    const-string v5, "android.permission.READ_PHONE_STATE"

    invoke-virtual {p1, v5}, Landroid/content/Context;->checkCallingOrSelfPermission(Ljava/lang/String;)I

    move-result v5

    const/4 v6, 0x1

    if-nez v5, :cond_0

    move v5, v6

    goto :goto_0

    :cond_0
    move v5, v2

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iput-wide v7, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->generateNewStateTimestamp:J

    invoke-direct {p0, v5}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->registerListenersForPState(Z)V

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getDataState()I

    move-result v5

    iput v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    :try_start_0
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getCallState()I

    move-result v5

    iput v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->isDataEnabled()Z

    move-result v5

    iput-boolean v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsDataEnabled:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    iget-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    invoke-static {p1, v5}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getCellListSupportBGAndroid10(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/util/List;

    move-result-object v5

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_1

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    :cond_1
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_2

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_2

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    :cond_2
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_3

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    :cond_3
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getSimOperatorName()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_4

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getSimOperatorName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_4

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getSimOperatorName()Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperatorName:Ljava/lang/String;

    :cond_4
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkCountryIso()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_5

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkCountryIso()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_5

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkCountryIso()Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkCountryIso:Ljava/lang/String;

    :cond_5
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getSimCountryIso()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_6

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getSimCountryIso()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_6

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getSimCountryIso()Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimCountryIso:Ljava/lang/String;

    :cond_6
    invoke-static {p1, v4}, LSw2;->C(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Z

    move-result v5

    iput-boolean v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsRoaming:Z

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getPhoneType()I

    move-result v5

    const/4 v7, 0x3

    if-nez v5, :cond_7

    const-string v5, "NONE"

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    goto :goto_1

    :cond_7
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getPhoneType()I

    move-result v5

    if-ne v5, v6, :cond_8

    const-string v5, "GSM"

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    goto :goto_1

    :cond_8
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getPhoneType()I

    move-result v5

    const/4 v8, 0x2

    if-ne v5, v8, :cond_9

    const-string v5, "CDMA"

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    goto :goto_1

    :cond_9
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getPhoneType()I

    move-result v5

    if-ne v5, v7, :cond_a

    const-string v5, "SIP"

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    goto :goto_1

    :cond_a
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v8, "UNKNOWN_"

    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getPhoneType()I

    move-result v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    :goto_1
    iget-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getServingCellInfo(Ljava/util/List;)Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    move-result-object v5

    iput-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    if-eqz v5, :cond_b

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getCellId()J

    move-result-wide v8

    long-to-int v5, v8

    iput v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    iget-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getChannelNumber()I

    move-result v5

    iput v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    :cond_b
    iget-object v5, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    const-string v8, "WIFI"

    if-eqz v5, :cond_14

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getType()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_14

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getType()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    invoke-static {p1, v3}, LSw2;->L(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_c

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/16 v4, 0x12

    if-ne v3, v4, :cond_c

    iput v4, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    goto :goto_2

    :cond_c
    const-string v3, "Gsm"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_d

    iput v6, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    goto :goto_2

    :cond_d
    const-string v3, "Cdma"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_e

    const/4 v0, 0x4

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    goto :goto_2

    :cond_e
    const-string v3, "Tdscdma"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_f

    const/16 v0, 0x11

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    goto :goto_2

    :cond_f
    const-string v3, "Wcdma"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_10

    iput v7, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    goto :goto_2

    :cond_10
    const-string v3, "Lte"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_11

    const/16 v1, 0xd

    iput v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    invoke-static {p1, v1}, LSw2;->N(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_12

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->detect5GMode(Ljava/lang/Integer;)V

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    goto :goto_2

    :cond_11
    const-string v3, "Nr"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_12

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-virtual {p0, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->detect5GMode(Ljava/lang/Integer;)V

    :cond_12
    :goto_2
    invoke-static {p1}, LSw2;->I(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_13

    iput-object v8, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    goto/16 :goto_6

    :cond_13
    iget p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {p1}, LSw2;->R(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    goto :goto_6

    :cond_14
    :try_start_1
    invoke-virtual {v4}, Landroid/telephony/TelephonyManager;->getNetworkType()I

    move-result v4

    iput v4, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v4}, LSw2;->H(I)Z

    move-result v4

    if-eqz v4, :cond_15

    iget-object v4, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    invoke-static {p1, v4}, LSw2;->N(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_15

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    iput v4, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    iput v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    :cond_15
    :goto_3
    iget v4, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    if-eqz v4, :cond_16

    if-ne v4, v3, :cond_1a

    :cond_16
    iget-object v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    invoke-static {p1, v3}, LSw2;->L(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_18

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v4

    const/16 v5, 0x64

    if-eq v4, v5, :cond_17

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v4

    const/16 v5, 0x65

    if-eq v4, v5, :cond_17

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v4, v0, :cond_18

    :cond_17
    invoke-virtual {p0, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->detect5GMode(Ljava/lang/Integer;)V

    goto :goto_4

    :cond_18
    move-object v1, v3

    :goto_4
    if-nez v1, :cond_19

    goto :goto_5

    :cond_19
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    :goto_5
    iput v2, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    :cond_1a
    invoke-static {p1}, LSw2;->I(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_1b

    iput-object v8, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    goto :goto_6

    :cond_1b
    iget p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {p1}, LSw2;->R(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    :goto_6
    return-void
.end method

.method public getLac()Ljava/lang/Integer;
    .locals 2

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getSCellInfo()Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->getLAC()I

    move-result v0

    const v1, 0x7fffffff

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getSCellInfo()Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->getLAC()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getSCellInfo()Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->getTAC()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getSCellInfo()Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;
    .locals 6

    new-instance v0, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;-><init>()V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLAC()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setLAC(I)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getTAC()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setTAC(I)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getCellId()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setCellId(J)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMCC()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setMCC(I)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getMNC()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setMNC(I)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getChannelNumber()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setChannelNumber(I)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setType(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setGsmRSSI(I)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setWcdmaRSCP(I)V

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setLteRSRP(I)V

    goto :goto_0

    :cond_2
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrp()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_3

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrp()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setNrRSRP(I)V

    :cond_3
    :goto_0
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRssnr()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRssnr()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setLteRSSNR(I)V

    :cond_4
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteCqi()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_5

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteCqi()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setLteCQI(I)V

    :cond_5
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrq()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_6

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrq()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setLteRSRQ(I)V

    :cond_6
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrq()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_7

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrq()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setLteRSRQ(I)V

    :cond_7
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsSinr()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_8

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsSinr()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setNrSINR(I)V

    :cond_8
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setNetworkOperator(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setNetworkOperatorName(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setSimOperator(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperatorName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setSimOperatorName(Ljava/lang/String;)V

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object v1

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v2

    iget v3, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ne v3, v1, :cond_9

    move v1, v5

    goto :goto_1

    :cond_9
    move v1, v4

    :goto_1
    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setFromCallSim(Z)V

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v1, v2, :cond_a

    move v4, v5

    :cond_a
    invoke-virtual {v0, v4}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setFromDataSim(Z)V

    iget-boolean v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsRoaming:Z

    invoke-virtual {v0, v1}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->setRoaming(Z)V

    return-object v0
.end method

.method public getSignalLevel()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v0}, LSw2;->t(I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_0
    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v0}, LSw2;->A(I)Z

    move-result v0

    if-eqz v0, :cond_1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_1
    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getSignalQuality()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v0}, LSw2;->t(I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_0
    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v0}, LSw2;->A(I)Z

    move-result v0

    if-eqz v0, :cond_1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_ECNO:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_1
    iget v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getTelephonyManager()Landroid/telephony/TelephonyManager;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->telephonyManager:Landroid/telephony/TelephonyManager;

    return-object v0
.end method

.method public resetSignals()V
    .locals 1

    const v0, 0x7fffffff

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP_RAW:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRP:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRQ:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_SINR:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRP:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRQ:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_SINR:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_TIMING_ADVANCE:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSI:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_CQI:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSNR:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lEVDO_SNR:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_ECNO:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_TIMING_ADVANCE:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_LEVEL:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_RSRP:I

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PState{lCallState="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lDataConnection="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lServiceState="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceState:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lServiceStateStr=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceStateStr:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', lSignalStrengthStr=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrengthStr:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', lTDSCDMA_RSRP="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_RSRP:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lTDSCDMA_LEVEL="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_LEVEL:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lGSM_RSSI="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lGSM_BER="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lGSM_LEVEL="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_LEVEL:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lGSM_TIMING_ADVANCE="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_TIMING_ADVANCE:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lCDMA_dBm="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lCDMA_ECIO="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lEVDO_SNR="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lEVDO_SNR:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lCDMA_LEVEL="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_LEVEL:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lLTE_RSRP="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lLTE_RSRQ="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lLTE_RSSNR="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSNR:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lLTE_CQI="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_CQI:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lLTE_RSSI="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSI:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lLTE_LEVEL="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_LEVEL:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lLTE_TIMING_ADVANCE="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_TIMING_ADVANCE:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lWCDMA_RSCP="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lNR_SS_SINR="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_SINR:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lNR_SS_RSRQ="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRQ:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lNR_SS_RSRP="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRP:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lNR_CSI_SINR="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_SINR:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lNR_CSI_RSRQ="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRQ:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lNR_CSI_RSRP="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRP:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lNR_LEVEL="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_LEVEL:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lLTE_RSRP_RAW="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP_RAW:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lLTE_RSRQ_RAW="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ_RAW:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lGSM_BER_RAW="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER_RAW:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lGSM_RSSI_RAW="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI_RAW:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lWCDMA_RSCP_RAW="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP_RAW:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", t5GMode=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->t5GMode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', tActiveConnection=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', tPhoneTypeStr=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tPhoneTypeStr:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', tNetworkOperator=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperator:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', tNetworkOperatorName=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkOperatorName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', tSimOperator=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimOperator:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', tNetworkCountryIso=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkCountryIso:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', tSimCountryIso=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tSimCountryIso:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', tCellInfoList="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", tIsDataEnabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsDataEnabled:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", tDataState="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", tNetworkType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", tCallState="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", tCellID="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", tChNumber="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lDuplexMode=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDuplexMode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', lChNumber="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lChNumber:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", lCellBandwidths="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCellBandwidths:[I

    invoke-static {v1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", tServingCellInfo="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", subscriptionId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", defaultSubscriptionId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->defaultSubscriptionId:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", tIsRoaming="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tIsRoaming:Z

    const/16 v2, 0x7d

    invoke-static {v0, v1, v2}, LGD0;->n(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

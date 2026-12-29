.class public Lcom/speedchecker/android/sdk/Public/Model/ConnectionIssue;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final BLACK_SPOT:I = 0x8

.field public static final CALL_DROP:I = 0x1

.field public static final FIBER_SERVICES:I = 0xa

.field public static final INDOOR_COVERAGE:I = 0xb

.field public static final LOW_SPEED:I = 0xd

.field public static final NO_MOBILE_INTERNET:I = 0x5

.field public static final NO_SIGNAL:I = 0x3

.field public static final POOR_CALL_QUALITY:I = 0x2

.field public static final SERVICES_5G:I = 0x9

.field public static final SERVICE_DISCONNECTION:I = 0x7

.field public static final SLOW_INTERNET_SPEED:I = 0x6

.field public static final THRESHOLD:I = 0xc

.field public static final UNABLE_TO_MAKE_A_CALL:I = 0x4


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getString(I)Ljava/lang/String;
    .locals 0

    packed-switch p0, :pswitch_data_0

    const/4 p0, 0x0

    return-object p0

    :pswitch_0
    const-string p0, "LowSpeed"

    return-object p0

    :pswitch_1
    const-string p0, "Threshold"

    return-object p0

    :pswitch_2
    const-string p0, "IndoorCoverage"

    return-object p0

    :pswitch_3
    const-string p0, "FiberServices"

    return-object p0

    :pswitch_4
    const-string p0, "Services5G"

    return-object p0

    :pswitch_5
    const-string p0, "BlackSpot"

    return-object p0

    :pswitch_6
    const-string p0, "ServiceDisconnection"

    return-object p0

    :pswitch_7
    const-string p0, "SlowInternetSpeed"

    return-object p0

    :pswitch_8
    const-string p0, "NoMobileInternet"

    return-object p0

    :pswitch_9
    const-string p0, "UnableToMakeACall"

    return-object p0

    :pswitch_a
    const-string p0, "NoSignal"

    return-object p0

    :pswitch_b
    const-string p0, "PoorCallQuality"

    return-object p0

    :pswitch_c
    const-string p0, "CallDrop"

    return-object p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

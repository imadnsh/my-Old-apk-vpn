.class public Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final CONGESTED_WIFI:I = 0x7

.field public static final DEVICE_NOT_SUPPORTED:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final EMPTY_RESULT:I = 0x1

.field public static final EXCEPTION:I = 0x3

.field public static final NO_CONNECTION:I = 0x2

.field public static final SLOW_WIFI:I = 0x6

.field public static final UNSTABLE_WIFI:I = 0x5

.field public static final USER_STOPPED_TEST:I = 0x4


# instance fields
.field private errorID:I

.field private exceptionMessage:Ljava/lang/String;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->errorID:I

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->exceptionMessage:Ljava/lang/String;

    .line 5
    iput p1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->errorID:I

    return-void
.end method

.method public static getMessage(I)Ljava/lang/String;
    .locals 1

    if-eqz p0, :cond_6

    const/4 v0, 0x1

    if-eq p0, v0, :cond_5

    const/4 v0, 0x2

    if-eq p0, v0, :cond_4

    const/4 v0, 0x4

    if-eq p0, v0, :cond_3

    const/4 v0, 0x5

    if-eq p0, v0, :cond_2

    const/4 v0, 0x6

    if-eq p0, v0, :cond_1

    const/4 v0, 0x7

    if-eq p0, v0, :cond_0

    .line 5
    const-string p0, "Unknown error"

    return-object p0

    .line 6
    :cond_0
    const-string p0, "Measured wi-fi throughput indicates that there is some wi-fi congestion on the network"

    return-object p0

    .line 7
    :cond_1
    const-string p0, "Your wi-fi is slow at the moment"

    return-object p0

    .line 8
    :cond_2
    const-string p0, "Your wi-fi is unstable at the moment"

    return-object p0

    .line 9
    :cond_3
    const-string p0, "User stopped test"

    return-object p0

    .line 10
    :cond_4
    const-string p0, "No connection"

    return-object p0

    .line 11
    :cond_5
    const-string p0, "Test finished with empty result"

    return-object p0

    .line 12
    :cond_6
    const-string p0, "Your device does not support Wi-Fi test"

    return-object p0
.end method


# virtual methods
.method public getErrorID()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->errorID:I

    return v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->errorID:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->exceptionMessage:Ljava/lang/String;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->exceptionMessage:Ljava/lang/String;

    return-object v0

    .line 4
    :cond_0
    iget v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->errorID:I

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->getMessage(I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

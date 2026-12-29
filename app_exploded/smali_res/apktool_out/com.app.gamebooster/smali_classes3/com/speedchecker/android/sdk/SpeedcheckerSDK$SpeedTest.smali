.class public final Lcom/speedchecker/android/sdk/SpeedcheckerSDK$SpeedTest;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/speedchecker/android/sdk/SpeedcheckerSDK;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SpeedTest"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getBestServer(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/SpeedTestListener$GetBestServer;)V
    .locals 3

    if-eqz p1, :cond_1

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-boolean v0, v0, Lxw2;->b:Z

    if-nez v0, :cond_0

    const-string p0, "SpeedTest - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string p0, "SPEEDCHECKER_SDK_LOG"

    const-string p1, "04 - permission denied!"

    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    sget-object v0, Lsy2;->Y:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    new-instance v0, Liy2;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Liy2;-><init>(Landroid/os/Looper;Lcom/speedchecker/android/sdk/Public/SpeedTestListener$GetBestServer;)V

    new-instance p1, Ljava/lang/Thread;

    new-instance v1, Lhr2;

    const/16 v2, 0x13

    invoke-direct {v1, v2, p0, v0}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {p1, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    :cond_1
    return-void
.end method

.method public static interruptTest()V
    .locals 2

    sget-object v0, Lpx2;->b:Lsy2;

    if-eqz v0, :cond_0

    const-string v1, "!!! SpeedTest::stopTest()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, Lsy2;->d:Z

    :cond_0
    return-void
.end method

.method public static setOnSpeedTestListener(Lcom/speedchecker/android/sdk/Public/SpeedTestListener;)V
    .locals 1

    sput-object p0, Lpx2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    sget-object v0, Lpx2;->b:Lsy2;

    if-eqz v0, :cond_0

    iput-object p0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    :cond_0
    return-void
.end method

.method public static startTest(Landroid/content/Context;)V
    .locals 2

    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    new-instance v0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;-><init>()V

    const/4 v1, 0x0

    invoke-static {p0, v1, v0}, Lpx2;->a(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/Server;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V

    return-void
.end method

.method public static startTest(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/Server;)V
    .locals 1

    .line 5
    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-nez v0, :cond_0

    .line 6
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Lpx2;->a(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/Server;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V

    return-void

    .line 7
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Not supported in free version. Use startTest(context) method or purchase license key"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static startTest(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/Server;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V
    .locals 1

    .line 8
    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0, p1, p2}, Lpx2;->a(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/Server;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V

    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Not supported in free version. Use startTest(context) method or purchase license key"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static startTest(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V
    .locals 1

    .line 1
    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, p1}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK$SpeedTest;->startTest(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/Server;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V

    return-void

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Not supported in free version. Use startTest(context) method or purchase license key"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static startTest(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 11
    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-nez v0, :cond_0

    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const/4 v0, 0x0

    invoke-static {p0, p1, p2, v0}, Lpx2;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V

    return-void

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Not supported in free version. Use startTest(context) method or purchase license key"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static startTest(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V
    .locals 1

    .line 14
    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-nez v0, :cond_0

    .line 15
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0, p1, p2, p3}, Lpx2;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V

    return-void

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Not supported in free version. Use startTest(context) method or purchase license key"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.class public abstract Lpx2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

.field public static b:Lsy2;


# direct methods
.method public static a(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/Server;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V
    .locals 4

    :try_start_0
    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-boolean v0, v0, Lxw2;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v1, "SPEEDCHECKER_SDK_LOG"

    if-nez v0, :cond_0

    :try_start_1
    const-string p0, "SpeedTest - permission denied!"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string p0, "04 - permission denied!"

    invoke-static {v1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK;->hasRequiredPermissions(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    const-string p0, "SpeedTest - need full location permission!"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string p0, "04 - need full location permissions!"

    invoke-static {v1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v0

    sget-object v2, LLz2;->e:LLz2;

    const/4 v3, 0x0

    invoke-virtual {v0, p0, v2, v3}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    sget-object v0, Lpx2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    if-nez v0, :cond_2

    const-string p0, "Can\'t start Speedtest without SpeedTestListener. Please, override SpeedTestListener before."

    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_2
    sget-object v0, Lpx2;->b:Lsy2;

    if-eqz v0, :cond_3

    if-eqz v0, :cond_3

    const-string v1, "!!! SpeedTest::stopTest()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, Lsy2;->d:Z

    :cond_3
    new-instance v0, Lsy2;

    invoke-direct {v0, p1}, Lsy2;-><init>(Lcom/speedchecker/android/sdk/Public/Server;)V

    sput-object v0, Lpx2;->b:Lsy2;

    iput-object p2, v0, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    if-nez p2, :cond_4

    new-instance p1, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-direct {p1}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;-><init>()V

    iput-object p1, v0, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    :cond_4
    sget-object p1, Lpx2;->b:Lsy2;

    sget-object p2, Lpx2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    iput-object p2, p1, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-virtual {p1, p0}, Lsy2;->c(Landroid/content/Context;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V
    .locals 2

    new-instance v0, Lcom/speedchecker/android/sdk/Public/Server;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Public/Server;-><init>()V

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Public/Server;->Id:Ljava/lang/Integer;

    :try_start_0
    new-instance v1, Ljava/net/URL;

    invoke-direct {v1, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/net/URL;->getHost()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_0
    iput-object p1, v0, Lcom/speedchecker/android/sdk/Public/Server;->CustomDownloadURL:Ljava/lang/String;

    iput-object p2, v0, Lcom/speedchecker/android/sdk/Public/Server;->CustomUploadURL:Ljava/lang/String;

    invoke-static {p0, v0, p3}, Lpx2;->a(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/Server;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)V

    return-void
.end method

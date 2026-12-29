.class public abstract LNr2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Ljava/lang/ref/WeakReference;

.field public static b:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

.field public static c:Lrx2;


# direct methods
.method public static a(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Double;)V
    .locals 7

    :try_start_0
    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-boolean v0, v0, Lxw2;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v1, "SPEEDCHECKER_SDK_LOG"

    if-nez v0, :cond_0

    :try_start_1
    const-string p0, "WifiSpeedTest - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string p0, "05 - permission denied!"

    invoke-static {v1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v0

    sget-object v2, LLz2;->d:LLz2;

    const/4 v3, 0x0

    invoke-virtual {v0, p0, v2, v3}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    sget-object v0, LNr2;->b:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    if-eqz v0, :cond_6

    sget-object v0, LNr2;->c:Lrx2;

    if-eqz v0, :cond_1

    if-eqz v0, :cond_1

    const-string v1, "!!! WifiSpeedTest::stopTest()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, Lrx2;->d:Z

    :cond_1
    new-instance v0, Lrx2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const-wide/high16 v1, -0x4010000000000000L    # -1.0

    iput-wide v1, v0, Lrx2;->r:D

    const/16 v3, 0x2710

    iput v3, v0, Lrx2;->s:I

    const/high16 v3, -0x40800000    # -1.0f

    iput v3, v0, Lrx2;->t:F

    const/4 v3, 0x0

    iput-boolean v3, v0, Lrx2;->v:Z

    iput-boolean v3, v0, Lrx2;->w:Z

    iput-boolean v3, v0, Lrx2;->x:Z

    iput-boolean v3, v0, Lrx2;->d:Z

    sput-object v0, LNr2;->c:Lrx2;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/4 v3, 0x4

    if-ge p1, v3, :cond_2

    const/16 p1, 0xfa0

    goto :goto_0

    :cond_2
    mul-int/lit16 p1, p1, 0x3e8

    :goto_0
    iput p1, v0, Lrx2;->s:I

    :cond_3
    if-eqz p2, :cond_5

    sget-object p1, LNr2;->c:Lrx2;

    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v5, 0x0

    cmpg-double p2, v3, v5

    if-gtz p2, :cond_4

    goto :goto_1

    :cond_4
    move-wide v1, v3

    :goto_1
    iput-wide v1, p1, Lrx2;->r:D

    :cond_5
    sget-object p1, LNr2;->c:Lrx2;

    sget-object p2, LNr2;->b:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    iput-object p2, p1, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    invoke-virtual {p1, p0}, Lrx2;->c(Landroid/content/Context;)V

    return-void

    :cond_6
    const-string p0, "Can\'t start WifiSpeedtest without WifiSpeedTestListener. Please, override WifiSpeedTestListener before."

    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

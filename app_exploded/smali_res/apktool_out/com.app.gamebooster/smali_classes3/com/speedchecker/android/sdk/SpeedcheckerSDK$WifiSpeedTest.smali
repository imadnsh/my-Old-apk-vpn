.class public final Lcom/speedchecker/android/sdk/SpeedcheckerSDK$WifiSpeedTest;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/speedchecker/android/sdk/SpeedcheckerSDK;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "WifiSpeedTest"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static interruptTest()V
    .locals 2

    sget-object v0, LNr2;->c:Lrx2;

    if-eqz v0, :cond_0

    const-string v1, "!!! WifiSpeedTest::stopTest()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, Lrx2;->d:Z

    :cond_0
    return-void
.end method

.method public static setOnWifiSpeedTestListener(Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;)V
    .locals 1

    sput-object p0, LNr2;->b:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    sget-object v0, LNr2;->c:Lrx2;

    if-eqz v0, :cond_0

    iput-object p0, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    :cond_0
    return-void
.end method

.method public static startTest(Landroid/content/Context;)V
    .locals 1

    if-eqz p0, :cond_0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const/4 v0, 0x0

    invoke-static {p0, v0, v0}, LNr2;->a(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Double;)V

    :cond_0
    return-void
.end method

.method public static startTest(Landroid/content/Context;D)V
    .locals 1

    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const/16 v0, 0x3c

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-static {p0, v0, p1}, LNr2;->a(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Double;)V

    :cond_0
    return-void
.end method

.method public static startTest(Landroid/content/Context;I)V
    .locals 1

    if-eqz p0, :cond_0

    .line 2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, LNr2;->a(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Double;)V

    :cond_0
    return-void
.end method

.method public static startTest(Landroid/content/Context;ID)V
    .locals 0

    if-eqz p0, :cond_0

    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    invoke-static {p0, p1, p2}, LNr2;->a(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Double;)V

    :cond_0
    return-void
.end method

.class public abstract LFw2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lk62;

.field public static b:Ljava/lang/Thread;

.field public static c:Ljava/lang/Thread;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lk62;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lk62;-><init>(I)V

    sput-object v0, LFw2;->a:Lk62;

    const/4 v0, 0x0

    sput-object v0, LFw2;->b:Ljava/lang/Thread;

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;JIJLcom/speedchecker/android/sdk/Public/PayloadType;Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;)V
    .locals 10

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object p0

    iget-boolean p0, p0, Lxw2;->f:Z

    if-nez p0, :cond_1

    const-string p0, "BaseProbe::startVoIPTest: VoIPTest - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string p0, "SPEEDCHECKER_SDK_LOG"

    const-string p1, "08 - permission denied!"

    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    sget-object p0, LFw2;->b:Ljava/lang/Thread;

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object p0

    sget-object v0, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne p0, v0, :cond_3

    :cond_2
    move-object/from16 v9, p8

    goto :goto_0

    :cond_3
    const-string p0, "The VoIP task has already been launched. Please, wait until finish the previous job and try again."

    move-object/from16 v9, p8

    invoke-interface {v9, p0}, Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;->onFatalError(Ljava/lang/String;)V

    return-void

    :goto_0
    new-instance p0, Ljava/lang/Thread;

    new-instance v0, Ltw2;

    move-object v2, p1

    move-wide v3, p2

    move v5, p4

    move-wide v6, p5

    move-object/from16 v8, p7

    invoke-direct/range {v0 .. v9}, Ltw2;-><init>(Landroid/content/Context;Ljava/lang/String;JIJLcom/speedchecker/android/sdk/Public/PayloadType;Lcom/speedchecker/android/sdk/Public/IVoIPTestListener;)V

    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    sput-object p0, LFw2;->b:Ljava/lang/Thread;

    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static b(Landroid/content/Context;)V
    .locals 3

    const-string v0, "BaseProbe::initUPnP"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_0
    sget-object v0, Lsy2;->Z:LjA2;

    if-eqz v0, :cond_0

    iget-boolean v1, v0, LjA2;->g:Z

    if-nez v1, :cond_0

    const-string p0, "BaseProbe::initUPnP: !isInitFinished()"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, LjA2;->a()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    new-instance v0, LjA2;

    new-instance v1, Lf91;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-direct {v0, p0, v1}, LjA2;-><init>(Landroid/content/Context;LgA2;)V

    sput-object v0, Lsy2;->Z:LjA2;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    sget-object v0, LFw2;->a:Lk62;

    new-instance v1, Landroid/content/IntentFilter;

    const-string v2, "android.net.conn.CONNECTIVITY_CHANGE"

    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x2

    invoke-virtual {p0, v0, v1, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_0
    move-exception p0

    :try_start_2
    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :catch_1
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2
    :goto_0
    return-void
.end method

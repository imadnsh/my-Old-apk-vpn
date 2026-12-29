.class public final Lcom/speedchecker/android/sdk/SpeedcheckerSDK$Probe;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/speedchecker/android/sdk/SpeedcheckerSDK;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Probe"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static startBackupWorkerOnce(Landroid/content/Context;)V
    .locals 4

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sget-object v0, LFw2;->a:Lk62;

    const-string v0, "BackupWorker_ONE_TIME"

    :try_start_0
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const-string v2, "IS_FORCE_KEY"

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, LsJ;

    invoke-direct {v2, v1}, LsJ;-><init>(Ljava/util/HashMap;)V

    invoke-static {v2}, LsJ;->e(LsJ;)[B

    new-instance v1, Ldf1;

    const-class v3, Lcom/speedchecker/android/sdk/Workers/BackupWorker;

    invoke-direct {v1, v3}, LW91;-><init>(Ljava/lang/Class;)V

    iget-object v3, v1, LW91;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashSet;

    invoke-interface {v3, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1, v2}, LW91;->h(LsJ;)LW91;

    move-result-object v1

    check-cast v1, Ldf1;

    invoke-virtual {v1}, LW91;->b()Llv2;

    move-result-object v1

    check-cast v1, Lef1;

    invoke-static {p0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v2

    invoke-virtual {v2, v0}, LZu2;->c(Ljava/lang/String;)Lgz2;

    invoke-static {p0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p0

    const/4 v2, 0x1

    invoke-virtual {p0, v0, v2, v1}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    const-string p0, "SPEEDCHECKER_SDK_LOG"

    const-string v0, "SpeedcheckerSDK - 07 successfully initialized"

    invoke-static {p0, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static startConfigWorkerOnce(Landroid/content/Context;)V
    .locals 4

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sget-object v0, LFw2;->a:Lk62;

    const-string v0, "CONFIG_COMMAND_WORKER_ONE_TIME"

    :try_start_0
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const-string v2, "IS_FORCE_KEY"

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, LsJ;

    invoke-direct {v2, v1}, LsJ;-><init>(Ljava/util/HashMap;)V

    invoke-static {v2}, LsJ;->e(LsJ;)[B

    new-instance v1, Ldf1;

    const-class v3, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;

    invoke-direct {v1, v3}, LW91;-><init>(Ljava/lang/Class;)V

    invoke-virtual {v1, v2}, LW91;->h(LsJ;)LW91;

    move-result-object v1

    check-cast v1, Ldf1;

    iget-object v2, v1, LW91;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashSet;

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1}, LW91;->b()Llv2;

    move-result-object v1

    check-cast v1, Lef1;

    invoke-static {p0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v2

    invoke-virtual {v2, v0}, LZu2;->c(Ljava/lang/String;)Lgz2;

    invoke-static {p0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p0

    const/4 v2, 0x1

    invoke-virtual {p0, v0, v2, v1}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "### BASE:startJobManually() MAIN CRASH ### -> "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void
.end method

.method public static startForegroundMode(Landroid/content/Context;)V
    .locals 3

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sget-object v0, LFw2;->a:Lk62;

    invoke-static {}, Lty2;->a()Lty2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "ForegroundModeHelper::start()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v1, "ForegroundModeHelper::stop()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v1, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Thread;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    :cond_1
    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lfy2;

    invoke-direct {v2, p0}, Lfy2;-><init>(Landroid/content/Context;)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v1, v0, Lty2;->a:Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static startPassiveWorkerOnce(Landroid/content/Context;)V
    .locals 4

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sget-object v0, LFw2;->a:Lk62;

    const-string v0, "PASSIVE_WORKER_ONE_TIME"

    :try_start_0
    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v1

    iget-boolean v1, v1, Lxw2;->d:Z

    if-nez v1, :cond_1

    const-string p0, "BaseProbe::initPassiveWorker: PassiveWorker - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string p0, "SPEEDCHECKER_SDK_LOG"

    const-string v0, "06 - permission denied!"

    invoke-static {p0, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const-string v2, "IS_FORCE_KEY"

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, LsJ;

    invoke-direct {v2, v1}, LsJ;-><init>(Ljava/util/HashMap;)V

    invoke-static {v2}, LsJ;->e(LsJ;)[B

    new-instance v1, Ldf1;

    const-class v3, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;

    invoke-direct {v1, v3}, LW91;-><init>(Ljava/lang/Class;)V

    iget-object v3, v1, LW91;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashSet;

    invoke-interface {v3, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1, v2}, LW91;->h(LsJ;)LW91;

    move-result-object v1

    check-cast v1, Ldf1;

    invoke-virtual {v1}, LW91;->b()Llv2;

    move-result-object v1

    check-cast v1, Lef1;

    invoke-static {p0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v2

    invoke-virtual {v2, v0}, LZu2;->c(Ljava/lang/String;)Lgz2;

    invoke-static {p0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p0

    const/4 v2, 0x1

    invoke-virtual {p0, v0, v2, v1}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static stopForegroundMode()V
    .locals 2

    sget-object v0, LFw2;->a:Lk62;

    invoke-static {}, Lty2;->a()Lty2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "ForegroundModeHelper::stop()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Thread;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_0
    return-void
.end method

.class public final Lfy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfy2;->a:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lfy2;->a:Landroid/content/Context;

    const/4 v1, 0x0

    :try_start_0
    invoke-static {v0, v1}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v2

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getForegroundModeInterval()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v1

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getForegroundModeInterval()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    sput v1, Lty2;->b:I

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    const-string v1, "ForegroundModeHelper::start():: in progress..."

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v1, "PASSIVE_WORKER"

    invoke-static {v0, v1}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "PASSIVE_WORKER_ONE_TIME"

    invoke-static {v0, v1}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "ForegroundModeHelper::start():: start PM"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {v0}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK$Probe;->startPassiveWorkerOnce(Landroid/content/Context;)V

    :cond_1
    const-string v1, "CONFIG_COMMAND_WORKER"

    invoke-static {v0, v1}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    const-string v1, "CONFIG_COMMAND_WORKER_ONE_TIME"

    invoke-static {v0, v1}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    const-string v1, "ForegroundModeHelper::start():: start Config"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {v0}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK$Probe;->startConfigWorkerOnce(Landroid/content/Context;)V

    :cond_2
    const-string v1, "BackupWorker"

    invoke-static {v0, v1}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "BackupWorker_ONE_TIME"

    invoke-static {v0, v1}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "ForegroundModeHelper::start():: start Backup"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {v0}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK$Probe;->startBackupWorkerOnce(Landroid/content/Context;)V

    :cond_3
    sget v1, Lty2;->b:I

    int-to-long v1, v1

    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :goto_1
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const-string v0, "ForegroundModeHelper::start():: EXIT"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void
.end method

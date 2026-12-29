.class public Lcom/speedchecker/android/sdk/Workers/ConfigWorker;
.super Landroidx/work/Worker;
.source "SourceFile"


# static fields
.field public static d:I = 0x1


# instance fields
.field public a:Z

.field public b:Z

.field public c:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    const/4 p2, 0x0

    iput-boolean p2, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->a:Z

    iput-boolean p2, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->b:Z

    iput-boolean p2, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->c:Z

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->initWritableLogs(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    const-string v0, "LOCATION_KEY"

    const-string v1, "ConfigWorker::startPassiveWorker(): locationStr -> "

    const-string v2, "ConfigWorker::startPassiveWorker()"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "PASSIVE_WORKER"

    invoke-static {v2, v3}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "PASSIVE_WORKER_ONE_TIME"

    invoke-static {v2, v3}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_0

    :try_start_0
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v2

    invoke-virtual {v2, v0}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const-string v4, "IS_FORCE_KEY"

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LsJ;

    invoke-direct {v0, v1}, LsJ;-><init>(Ljava/util/HashMap;)V

    invoke-static {v0}, LsJ;->e(LsJ;)[B

    new-instance v1, Ldf1;

    const-class v2, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;

    invoke-direct {v1, v2}, LW91;-><init>(Ljava/lang/Class;)V

    iget-object v2, v1, LW91;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashSet;

    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1, v0}, LW91;->h(LsJ;)LW91;

    move-result-object v0

    check-cast v0, Ldf1;

    invoke-virtual {v0}, LW91;->b()Llv2;

    move-result-object v0

    check-cast v0, Lef1;

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v1

    invoke-virtual {v1, v3}, LZu2;->c(Ljava/lang/String;)Lgz2;

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v3, v2, v0}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    iput-boolean v2, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->c:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public final b(J)V
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ConfigWorker::sendMsgChangeServiceLivingTimeMs() -> "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "state"

    const-string v2, "PM_CLT"

    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "lt"

    invoke-virtual {v0, v1, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void
.end method

.method public final c()V
    .locals 8

    const-string v0, "ConfigWorker::finishPassiveService()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_0
    iget-boolean v0, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->c:Z

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-static {}, Lvy2;->b()Lvy2;

    move-result-object v0

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvy2;->a(Landroid/content/Context;)LTp;

    move-result-object v0

    iget-boolean v0, v0, LTp;->b:Z

    if-eqz v0, :cond_1

    const-string v0, "! ConfigWorker::finishPassiveService(): isAggressiveLocationRequest == true. PM collect not enough data. No need switch it off"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :catch_0
    move-exception v0

    goto/16 :goto_1

    :cond_1
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    const-wide/32 v1, 0x1d4c0

    if-nez v0, :cond_5

    const-string v0, "ConfigWorker::finishPassiveService(): Cellular active connection"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x0

    :try_start_1
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v3

    const-string v4, "LOCATION_KEY"

    invoke-virtual {v3, v4}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_2

    new-instance v4, LTi0;

    invoke-direct {v4}, LTi0;-><init>()V

    const-class v5, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v4, v3, v5}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->generateLocation()Landroid/location/Location;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    move-exception v3

    :try_start_2
    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2
    :goto_0
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v0}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v0

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    const-string v4, "SPROBE_USED_MB_MOBILE_CONNECTION_KEY"

    invoke-virtual {v3, v4}, LDz2;->e(Ljava/lang/String;)F

    move-result v5

    const/4 v6, 0x0

    cmpg-float v7, v5, v6

    if-gez v7, :cond_3

    invoke-virtual {v3, v4, v6}, LDz2;->n(Ljava/lang/String;F)V

    move v5, v6

    :cond_3
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getMaxMobileMB()J

    move-result-wide v3

    long-to-float v0, v3

    cmpl-float v0, v5, v0

    if-lez v0, :cond_4

    const-wide/32 v0, 0xea60

    invoke-virtual {p0, v0, v1}, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->b(J)V

    goto :goto_2

    :cond_4
    invoke-virtual {p0, v1, v2}, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->b(J)V

    goto :goto_2

    :cond_5
    const-string v0, "ConfigWorker::finishPassiveService(): Wifi active connection"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0, v1, v2}, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->b(J)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :goto_1
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method

.method public final doWork()LAP0;
    .locals 12

    const-string v0, "LATEST_CONFIG_WORK_TIMESTAMP"

    const-string v1, "STAT_CONFIG_START_COUNT"

    const-string v2, "! ConfigWorker::doWork: ConfigWorker finished a few minutes ago. -> "

    const/4 v3, 0x1

    const/4 v4, 0x0

    :try_start_0
    const-string v5, "ConfigWorker::Start()"

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v5, LV92;

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    const/4 v6, 0x1

    invoke-direct {v5, v6}, LV92;-><init>(I)V

    invoke-static {v5}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v5

    iget-boolean v5, v5, Lxw2;->a:Z

    if-nez v5, :cond_0

    const-string v0, "ConfigWorker::doWork():ProbeConfig - permission denied"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v0, "SPEEDCHECKER_SDK_LOG"

    const-string v1, "03 - permission denied!"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :catch_0
    move-exception v0

    goto/16 :goto_1

    :cond_0
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v5

    iget-boolean v5, v5, Lxw2;->i:Z

    if-eqz v5, :cond_1

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5}, LSw2;->I(Landroid/content/Context;)Z

    move-result v5

    if-nez v5, :cond_1

    const-string v0, "ConfigWorker::doWork():ProbeConfig - TestsWithWifiConnectionOnly"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_1
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v5

    invoke-virtual {v5}, LDz2;->z()Z

    move-result v5

    if-nez v5, :cond_2

    const-string v0, "ConfigWorker::doWork():BackgroundNetworkTesting:DISABLED"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_2
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v5

    invoke-virtual {v5}, LDz2;->B()Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    if-eqz v6, :cond_3

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v6

    if-eqz v6, :cond_3

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v6

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Lcom/speedchecker/android/sdk/Models/Config/General;->isConfigDisabled(Ljava/lang/String;)Z

    move-result v6

    goto :goto_0

    :cond_3
    move v6, v4

    :goto_0
    if-eqz v6, :cond_4

    const-string v0, "@ ConfigWorker::doWork() isConfigDisabled == TRUE"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_4
    if-eqz v5, :cond_5

    iget-object v5, v5, Lcom/speedchecker/android/sdk/Models/Config/Config;->minBatteryPercent:Ljava/lang/Integer;

    if-eqz v5, :cond_5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, LSw2;->T(Landroid/content/Context;)I

    move-result v6

    if-le v5, v6, :cond_5

    const-string v0, "ConfigWorker::doWork():ProbeConfig - Battery is below min level"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_5
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v5

    const-string v6, "IS_FORCE_KEY"

    invoke-virtual {v5, v6, v4}, LsJ;->b(Ljava/lang/String;Z)Z

    move-result v5

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v6

    const-wide/16 v7, 0x0

    invoke-virtual {v6, v0, v7, v8}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v6

    if-nez v5, :cond_6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    sub-long/2addr v8, v6

    const-wide/32 v10, 0x927c0

    cmp-long v5, v8, v10

    if-gez v5, :cond_6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    sub-long/2addr v1, v6

    long-to-double v1, v1

    const-wide v5, 0x408f400000000000L    # 1000.0

    div-double/2addr v1, v5

    const-wide/high16 v5, 0x404e000000000000L    # 60.0

    div-double/2addr v1, v5

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_6
    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v2

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    sget-object v6, LLz2;->h:LLz2;

    const/4 v7, 0x0

    invoke-virtual {v2, v5, v6, v7}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v7, "PREF:setLatestConfigWorkerTimestamp: %d"

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7, v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v2, v0, v5, v6}, LDz2;->p(Ljava/lang/String;J)V

    const-string v0, "***************************************"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v0, "ConfigWorker::onStartJob"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v2

    iget-object v2, v2, LDz2;->b:Landroid/content/Context;

    invoke-static {v2}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2, v1, v4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    add-int/2addr v2, v3

    invoke-virtual {v0, v1, v2}, LDz2;->o(Ljava/lang/String;I)V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->a()V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->e()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    iput-boolean v3, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->a:Z

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "### ConfigWorker MAIN CRASH ### -> "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    :goto_3
    const-wide/32 v5, 0x493e0

    :try_start_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    sub-long/2addr v7, v0

    cmp-long v2, v7, v5

    if-gez v2, :cond_7

    iget-boolean v2, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->a:Z

    if-nez v2, :cond_7

    iget-boolean v2, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->b:Z

    if-nez v2, :cond_7

    const-wide/16 v7, 0x1388

    invoke-static {v7, v8}, Ljava/lang/Thread;->sleep(J)V

    const-string v2, "ConfigWorker: working... "

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_7
    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->c()V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v7, "ConfigWorker: FINISHED! isSuccess: "

    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v7, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->b:Z

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v7, " | isError: "

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v7, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->a:Z

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v7, " | timeout: "

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    sub-long/2addr v7, v0

    cmp-long v0, v7, v5

    if-lez v0, :cond_8

    goto :goto_4

    :cond_8
    move v3, v4

    :goto_4
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-boolean v0, p0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->b:Z

    if-eqz v0, :cond_9

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    goto :goto_5

    :cond_9
    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    :goto_5
    return-object v0
.end method

.method public final e()V
    .locals 5

    new-instance v0, Lsx2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LO5;

    const/16 v2, 0xa

    invoke-direct {v1, p0, v2}, LO5;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, Lsx2;->e:LO5;

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v2

    const-string v3, "LOCATION_KEY"

    invoke-virtual {v2, v3}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_0

    new-instance v3, LTi0;

    invoke-direct {v3}, LTi0;-><init>()V

    const-class v4, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v3, v2, v4}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->generateLocation()Landroid/location/Location;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    new-instance v2, Liz2;

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v2, v3}, Liz2;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2, v1}, Liz2;->c(Landroid/location/Location;)V

    new-instance v2, Ljava/lang/Thread;

    new-instance v3, Lpf0;

    invoke-direct {v3, p0, v0, v1}, Lpf0;-><init>(Lcom/speedchecker/android/sdk/Workers/ConfigWorker;Lsx2;Landroid/location/Location;)V

    invoke-direct {v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final getForegroundInfoAsync()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 2

    new-instance v0, Lm;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, Lm;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, LyB2;->v(Lwt;)Lyt;

    move-result-object v0

    return-object v0
.end method

.method public final onStopped()V
    .locals 0

    invoke-super {p0}, LBP0;->onStopped()V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->c()V

    return-void
.end method

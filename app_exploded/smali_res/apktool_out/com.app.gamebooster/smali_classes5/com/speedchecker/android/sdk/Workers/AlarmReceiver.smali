.class public Lcom/speedchecker/android/sdk/Workers/AlarmReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public static a(Landroid/content/Context;)V
    .locals 9

    const-string v0, "AlarmReceiver::setAlarm(): wakeUpInterval: "

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v1

    iget-boolean v1, v1, Lxw2;->l:Z

    if-nez v1, :cond_0

    const-string p0, "AlarmReceiver::setAlarm: Alarm - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string p0, "SPEEDCHECKER_SDK_LOG"

    const-string v0, "09 - permission denied!"

    invoke-static {p0, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    const-string v1, "alarm"

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/AlarmManager;

    const/high16 v3, 0x4c000000    # 3.3554432E7f

    const-string v4, "com.speedchecker.android.action.ALARM"

    const-class v5, Lcom/speedchecker/android/sdk/Workers/AlarmReceiver;

    const/4 v6, 0x0

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    new-instance v7, Landroid/content/Intent;

    invoke-direct {v7, p0, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v7, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {p0, v6, v7, v3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v7

    invoke-virtual {v2, v7}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    :goto_0
    new-instance v2, Landroid/content/ComponentName;

    const-class v7, Lcom/speedchecker/android/sdk/BroadcastReceivers/BootReceiver;

    invoke-direct {v2, p0, v7}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v7

    const/4 v8, 0x1

    invoke-virtual {v7, v2, v8, v8}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/AlarmManager;

    :try_start_0
    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2, p0, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v2, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {p0, v6, v2, v3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v2

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3}, LDz2;->B()Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v4

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v4

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v4

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Lcom/speedchecker/android/sdk/Models/Config/General;->getPackageAlarmWakeupInterval(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Models/Config/AlarmWakeupIntervalPerApp;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v3

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v3

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0}, Lcom/speedchecker/android/sdk/Models/Config/General;->getPackageAlarmWakeupInterval(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Models/Config/AlarmWakeupIntervalPerApp;

    move-result-object p0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/AlarmWakeupIntervalPerApp;->getValue()Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/AlarmWakeupIntervalPerApp;->getValue()Ljava/lang/Long;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    const-wide/16 v7, 0x3e8

    mul-long/2addr v3, v7

    goto :goto_1

    :cond_2
    const-wide/32 v3, 0x1b7740

    :goto_1
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v7

    add-long/2addr v7, v3

    invoke-virtual {v1, v6, v7, v8, v2}, Landroid/app/AlarmManager;->set(IJLandroid/app/PendingIntent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_2
    const-string p0, "AlarmReceiver::setRepeating()"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 11

    const-string v0, "BackupWorker_ONE_TIME"

    const-string v1, "CONFIG_COMMAND_WORKER_ONE_TIME"

    const-string v2, "PASSIVE_WORKER_ONE_TIME"

    invoke-static {p1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3}, LDz2;->z()Z

    move-result v3

    if-nez v3, :cond_0

    return-void

    :cond_0
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->initWritableLogs(Landroid/content/Context;)V

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "AlarmReceiver:"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/content/Intent;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object p2

    sget-object v3, LLz2;->f:LLz2;

    const/4 v4, 0x0

    invoke-virtual {p2, p1, v3, v4}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    const/4 p2, 0x1

    const-wide/32 v3, 0x16e360

    const-wide/16 v5, 0x0

    :try_start_0
    invoke-static {p1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v8, "PREF:getLatestPassiveWorkerStartTimestamp"

    invoke-static {v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v8, "LATEST_START_PASSIVE_WORK_TIMESTAMP"

    invoke-virtual {v7, v8, v5, v6}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v7

    const-string v9, "PASSIVE_WORKER"

    invoke-static {p1, v9}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_1

    invoke-static {p1, v2}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    sub-long/2addr v9, v7

    cmp-long v7, v9, v3

    if-lez v7, :cond_1

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    const-string v8, "IS_FORCE_KEY"

    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v7, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v8, LsJ;

    invoke-direct {v8, v7}, LsJ;-><init>(Ljava/util/HashMap;)V

    invoke-static {v8}, LsJ;->e(LsJ;)[B

    new-instance v7, Ldf1;

    const-class v9, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;

    invoke-direct {v7, v9}, LW91;-><init>(Ljava/lang/Class;)V

    invoke-virtual {v7, v8}, LW91;->h(LsJ;)LW91;

    move-result-object v7

    check-cast v7, Ldf1;

    iget-object v8, v7, LW91;->d:Ljava/lang/Object;

    check-cast v8, Ljava/util/LinkedHashSet;

    invoke-interface {v8, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v7}, LW91;->b()Llv2;

    move-result-object v7

    check-cast v7, Lef1;

    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v8

    invoke-virtual {v8, v2}, LZu2;->c(Ljava/lang/String;)Lgz2;

    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v8

    invoke-virtual {v8, v2, p2, v7}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    const-string v2, "! AlarmReceiver::onReceive(): PassiveWorker STARTED by ALARM"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_1

    :catch_0
    move-exception v2

    goto :goto_0

    :cond_1
    const-string v2, "! AlarmReceiver::onReceive(): PassiveWorker SKIPPED by ALARM"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_1
    :try_start_1
    invoke-static {p1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v2

    const-string v7, "LATEST_CONFIG_WORK_TIMESTAMP"

    invoke-virtual {v2, v7, v5, v6}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v7

    const-string v2, "CONFIG_COMMAND_WORKER"

    invoke-static {p1, v2}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-static {p1, v1}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    sub-long/2addr v9, v7

    cmp-long v2, v9, v3

    if-lez v2, :cond_2

    sput p2, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->d:I

    new-instance v2, Ldf1;

    const-class v3, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;

    invoke-direct {v2, v3}, LW91;-><init>(Ljava/lang/Class;)V

    iget-object v3, v2, LW91;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashSet;

    invoke-interface {v3, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, LW91;->b()Llv2;

    move-result-object v2

    check-cast v2, Lef1;

    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v3

    invoke-virtual {v3, v1}, LZu2;->c(Ljava/lang/String;)Lgz2;

    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v3

    invoke-virtual {v3, v1, p2, v2}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    const-string v1, "! AlarmReceiver::onReceive(): ConfigWorker STARTED by ALARM"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_3

    :catch_1
    move-exception v1

    goto :goto_2

    :cond_2
    const-string v1, "! AlarmReceiver::onReceive(): ConfigWorker SKIPPED by ALARM"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :goto_2
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_3
    :try_start_2
    invoke-static {p1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "PREF:getLatestBackupWorkerTimestamp"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v2, "LATEST_BACKUP_WORK_TIMESTAMP"

    invoke-virtual {v1, v2, v5, v6}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v1

    const-string v3, "BackupWorker"

    invoke-static {p1, v3}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    const-wide/32 v4, 0x36ee80

    if-nez v3, :cond_3

    invoke-static {p1, v0}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_3

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sub-long/2addr v6, v1

    cmp-long v3, v6, v4

    if-lez v3, :cond_3

    invoke-static {p1}, LSw2;->I(Landroid/content/Context;)Z

    move-result v3

    if-eqz v3, :cond_3

    new-instance v1, Ldf1;

    const-class v2, Lcom/speedchecker/android/sdk/Workers/BackupWorker;

    invoke-direct {v1, v2}, LW91;-><init>(Ljava/lang/Class;)V

    iget-object v2, v1, LW91;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashSet;

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1}, LW91;->b()Llv2;

    move-result-object v1

    check-cast v1, Lef1;

    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v2

    invoke-virtual {v2, v0}, LZu2;->c(Ljava/lang/String;)Lgz2;

    invoke-static {p1}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v2

    invoke-virtual {v2, v0, p2, v1}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    const-string p2, "! AlarmReceiver::onReceive(): BackupWorker STARTED by ALARM"

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_5

    :catch_2
    move-exception p2

    goto :goto_4

    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sub-long/2addr v6, v1

    cmp-long p2, v6, v4

    if-gtz p2, :cond_4

    const-string p2, "! AlarmReceiver::onReceive(): BackupWorker SKIPPED by ALARM [BW_false_interval]"

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_5

    :cond_4
    invoke-static {p1}, LSw2;->I(Landroid/content/Context;)Z

    move-result p2

    if-nez p2, :cond_5

    const-string p2, "! AlarmReceiver::onReceive(): BackupWorker SKIPPED by ALARM [BW_wifi_not_connected1]"

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_5

    :goto_4
    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_5
    :goto_5
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Workers/AlarmReceiver;->a(Landroid/content/Context;)V

    return-void
.end method

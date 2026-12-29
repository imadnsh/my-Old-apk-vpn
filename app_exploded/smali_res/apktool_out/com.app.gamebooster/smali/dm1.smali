.class public final synthetic Ldm1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;


# direct methods
.method public synthetic constructor <init>(Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;I)V
    .locals 0

    iput p2, p0, Ldm1;->a:I

    iput-object p1, p0, Ldm1;->b:Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    iget v0, p0, Ldm1;->a:I

    const/4 v1, 0x3

    const/4 v2, 0x0

    const/4 v3, 0x0

    iget-object v4, p0, Ldm1;->b:Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;

    const/4 v5, 0x1

    packed-switch v0, :pswitch_data_0

    sget-boolean v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->p:Z

    :try_start_0
    iget-wide v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->a:J

    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LUr2;->a(Landroid/content/Context;)Landroid/location/Location;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->g:Lsr2;

    if-eqz v1, :cond_0

    invoke-virtual {v1, v0}, Lsr2;->n(Landroid/location/Location;)V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_0
    sget-boolean v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->D:Z

    if-eqz v0, :cond_1

    iget-object v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Landroid/os/Message;

    invoke-direct {v1}, Landroid/os/Message;-><init>()V

    iput v5, v1, Landroid/os/Message;->what:I

    iput v5, v1, Landroid/os/Message;->arg1:I

    iget-object v0, v0, Lux2;->a:LL6;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :catch_1
    :cond_1
    :goto_1
    return-void

    :pswitch_0
    sget-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->E:Ljava/util/ArrayList;

    :cond_2
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v0

    if-nez v0, :cond_6

    iget v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->n:I

    add-int/2addr v0, v5

    iput v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->n:I

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v7, "#### ObserverThread: PassiveMeasurementsService:: size: "

    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, " counter: "

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v7, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->n:I

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->b()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->c()V

    goto :goto_6

    :cond_3
    const-wide/32 v7, 0xea60

    :try_start_1
    invoke-static {v7, v8}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_6

    :try_start_2
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->b()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->c()V

    goto :goto_6

    :catch_2
    move-exception v0

    goto :goto_2

    :cond_4
    iget-boolean v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->h:Z

    if-nez v0, :cond_5

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->a()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_3

    :goto_2
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_5
    :goto_3
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v0

    sub-int/2addr v0, v5

    move v7, v0

    :goto_4
    if-ltz v7, :cond_2

    :try_start_3
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Messenger;

    iget v8, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->n:I

    invoke-static {v2, v1, v8, v3}, Landroid/os/Message;->obtain(Landroid/os/Handler;III)Landroid/os/Message;

    move-result-object v8

    invoke-virtual {v0, v8}, Landroid/os/Messenger;->send(Landroid/os/Message;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_5

    :catch_3
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto :goto_5

    :catch_4
    :try_start_4
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_5

    :catch_5
    :goto_5
    add-int/lit8 v7, v7, -0x1

    goto :goto_4

    :catch_6
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_6
    :goto_6
    return-void

    :pswitch_1
    sget-boolean v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->p:Z

    :try_start_5
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-boolean v0, v0, Lxw2;->d:Z

    if-nez v0, :cond_7

    const-string v0, "PassiveMeasurementsService::initPMS: PassiveWorker - permission denied"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d()V

    goto/16 :goto_f

    :catch_7
    move-exception v0

    goto/16 :goto_7

    :cond_7
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-boolean v0, v0, Lxw2;->i:Z

    if-eqz v0, :cond_8

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_8

    const-string v0, "PassiveMeasurementsService::initPMS: - TestsWithWifiConnectionOnly"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d()V

    goto/16 :goto_f

    :cond_8
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->z()Z

    move-result v0

    if-nez v0, :cond_9

    const-string v0, "PassiveMeasurementsService::initPMS: getSettingsBackgroundNetworkTesting == false"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d()V

    goto/16 :goto_f

    :cond_9
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LUr2;->j(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_a

    const-string v0, "@ PassiveMeasurementsService::initPMS() LocationPermission not allowed"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d()V

    goto/16 :goto_f

    :cond_a
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v2}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v0

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    if-eqz v6, :cond_13

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    if-eqz v6, :cond_13

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v6, v7}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getActiveLocationTime(Landroid/content/Context;)Ljava/lang/Long;

    move-result-object v6

    sput-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->C:Ljava/lang/Long;

    sget-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->A:Ljava/lang/Long;

    const-wide/16 v7, 0x3e8

    if-nez v6, :cond_b

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v11

    invoke-virtual {v6, v11}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getMaxWorkerSessionTime(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    int-to-long v11, v6

    mul-long/2addr v11, v7

    add-long/2addr v11, v9

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    sput-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->A:Ljava/lang/Long;

    :cond_b
    sget-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->B:Ljava/lang/Long;

    if-nez v6, :cond_c

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v11

    invoke-virtual {v6, v11}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getMaxWorkerSessionTimeInCharging(Landroid/content/Context;)I

    move-result v6

    int-to-long v11, v6

    mul-long/2addr v11, v7

    add-long/2addr v11, v9

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    sput-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->B:Ljava/lang/Long;

    :cond_c
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v9

    invoke-virtual {v6, v9}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getMaxValidLocationTime(Landroid/content/Context;)I

    move-result v6

    int-to-long v9, v6

    mul-long/2addr v9, v7

    iput-wide v9, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->a:J

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->isEnablePingModule:Ljava/lang/Boolean;

    if-eqz v6, :cond_d

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->isEnablePingModule:Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    sput-boolean v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->p:Z

    :cond_d
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->pingCount:Ljava/lang/Integer;

    if-eqz v6, :cond_e

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->pingCount:Ljava/lang/Integer;

    sput-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->v:Ljava/lang/Integer;

    :cond_e
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->pingHost:Ljava/lang/String;

    if-eqz v6, :cond_f

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->pingHost:Ljava/lang/String;

    sput-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->t:Ljava/lang/String;

    :cond_f
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->pingTimeout:Ljava/lang/Long;

    if-eqz v6, :cond_10

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->pingTimeout:Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    mul-long/2addr v9, v7

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    sput-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->u:Ljava/lang/Long;

    :cond_10
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->isEnableActiveIndoorOutdoorDetection:Ljava/lang/Boolean;

    if-eqz v6, :cond_11

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->isEnableActiveIndoorOutdoorDetection:Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    sput-boolean v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->q:Z

    :cond_11
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->MLUsageFrequency:Ljava/lang/Double;

    if-eqz v6, :cond_12

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    iget-object v6, v6, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->MLUsageFrequency:Ljava/lang/Double;

    sput-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->r:Ljava/lang/Double;

    :cond_12
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v6

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v6

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v6, v7}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getGridSize(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v6

    sput-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->w:Ljava/lang/Integer;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v0

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v0, v6}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getGridInterval(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v0

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->x:Ljava/lang/Integer;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_7

    goto :goto_8

    :goto_7
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_13
    :goto_8
    sget-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->A:Ljava/lang/Long;

    const-wide/32 v6, 0x83d60

    if-nez v0, :cond_14

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    add-long/2addr v8, v6

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->A:Ljava/lang/Long;

    :cond_14
    sget-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->B:Ljava/lang/Long;

    if-nez v0, :cond_15

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    add-long/2addr v8, v6

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->B:Ljava/lang/Long;

    :cond_15
    const-string v0, "state"

    const-string v6, "PMS_STARTED"

    invoke-static {v0, v6}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v0

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    sget-object v7, LLz2;->j:LLz2;

    invoke-virtual {v0, v6, v7, v2}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    new-instance v0, Llf;

    const/4 v6, 0x4

    invoke-direct {v0, v4, v6}, Llf;-><init>(Ljava/lang/Object;I)V

    iput-object v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->i:Llf;

    new-instance v0, Landroid/content/IntentFilter;

    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    const-string v7, "com.speedchecker.android.sdk.ACTIVE_TEST_IS_WORKING_ACTION"

    invoke-virtual {v0, v7}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v7, "com.speedchecker.android.sdk.ACTIVE_TEST_FINISHED_ACTION"

    invoke-virtual {v0, v7}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v7, "com.speedchecker.android.sdk.LOCATION_REQUIRED_ACTION"

    invoke-virtual {v0, v7}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    iget-object v7, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->i:Llf;

    invoke-virtual {v4, v7, v0, v6}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    new-instance v0, Lk62;

    invoke-direct {v0, v1}, Lk62;-><init>(I)V

    iput-object v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->j:Lk62;

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LUr2;->j(Landroid/content/Context;)Z

    move-result v0

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LUr2;->i(Landroid/content/Context;)Z

    move-result v1

    if-eqz v0, :cond_17

    if-nez v1, :cond_16

    goto :goto_9

    :cond_16
    move v6, v3

    goto :goto_a

    :cond_17
    :goto_9
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, LUr2;->a(Landroid/content/Context;)Landroid/location/Location;

    move-result-object v6

    if-eqz v6, :cond_16

    move v6, v5

    :goto_a
    if-nez v0, :cond_18

    const-string v7, "@ PassiveMeasurementsService: PMServ_disallowed_location_perm"

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_18
    if-nez v1, :cond_19

    const-string v7, "@ PassiveMeasurementsService: PMServ_location_not_enabled"

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_19
    if-eqz v6, :cond_1a

    const-string v7, "@ PassiveMeasurementsService: PMServ_db_location"

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_1a
    if-eqz v0, :cond_1b

    if-nez v1, :cond_1c

    :cond_1b
    if-nez v6, :cond_1c

    const-string v0, "@ PassiveMeasurementsService: PMServ_none_location"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_1c
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Ldm1;

    invoke-direct {v1, v4, v5}, Ldm1;-><init>(Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->c:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    sget-object v0, Lux2;->n:Lux2;

    if-nez v0, :cond_1d

    new-instance v0, Lux2;

    invoke-direct {v0}, Lux2;-><init>()V

    sput-object v0, Lux2;->n:Lux2;

    goto :goto_c

    :cond_1d
    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v1, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v0, v1, :cond_20

    sget-object v0, Lux2;->n:Lux2;

    iget-object v0, v0, Lux2;->b:Ljava/util/ArrayList;

    if-eqz v0, :cond_1f

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1f

    sget-object v0, Lux2;->n:Lux2;

    iget-object v0, v0, Lux2;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPw2;

    invoke-interface {v1}, LPw2;->c()V

    goto :goto_b

    :cond_1e
    sget-object v0, Lux2;->n:Lux2;

    iget-object v0, v0, Lux2;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    :cond_1f
    new-instance v0, Lux2;

    invoke-direct {v0}, Lux2;-><init>()V

    sput-object v0, Lux2;->n:Lux2;

    :cond_20
    :goto_c
    sget-object v0, Lux2;->n:Lux2;

    iput-object v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, v0, Lux2;->c:Landroid/content/Context;

    :try_start_6
    iget-object v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :goto_d
    iget-object v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    iget-object v0, v0, Lux2;->a:LL6;

    if-eqz v0, :cond_21

    goto :goto_e

    :cond_21
    const-wide/16 v0, 0xa

    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_8

    goto :goto_d

    :catch_8
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_e
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->a()V

    sget-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->C:Ljava/lang/Long;

    if-eqz v0, :cond_23

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v5, 0x0

    cmp-long v0, v0, v5

    if-lez v0, :cond_23

    :try_start_7
    iget-object v0, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->m:Ljava/util/Timer;

    if-eqz v0, :cond_22

    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    iput-object v2, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->m:Ljava/util/Timer;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_9

    :catch_9
    :cond_22
    new-instance v5, Ljava/util/Timer;

    invoke-direct {v5}, Ljava/util/Timer;-><init>()V

    iput-object v5, v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->m:Ljava/util/Timer;

    new-instance v6, Lem1;

    invoke-direct {v6, v4, v3}, Lem1;-><init>(Ljava/lang/Object;I)V

    sget-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->C:Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    const-wide/16 v7, 0x0

    invoke-virtual/range {v5 .. v10}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;JJ)V

    :cond_23
    :goto_f
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

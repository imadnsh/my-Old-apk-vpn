.class public Lcom/speedchecker/android/sdk/Workers/PassiveWorker;
.super Landroidx/work/Worker;
.source "SourceFile"


# static fields
.field public static g:I = 0x21c

.field public static h:I = 0x21c

.field public static i:F = 100.0f


# instance fields
.field public a:Landroid/os/Messenger;

.field public b:Z

.field public c:Landroid/os/Messenger;

.field public d:Lfm1;

.field public volatile e:Z

.field public f:Llf;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    const/4 p2, 0x0

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->a:Landroid/os/Messenger;

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->c:Landroid/os/Messenger;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->e:Z

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->f:Llf;

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->initWritableLogs(Landroid/content/Context;)V

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 7

    invoke-static {p1}, Lqs2;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-object v0, v0, Lxw2;->p:Ljava/lang/String;

    invoke-static {p0}, Lwx2;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    move-object v0, v1

    :cond_0
    const-string v1, "probeapilogger.speedcheckerapi.com"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v1

    iget-boolean v1, v1, Lxw2;->k:Z

    if-nez v1, :cond_1

    const-string p0, "PassiveWorker::SendToLogPM - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return v2

    :cond_1
    invoke-static {p0}, LSw2;->B(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_2

    const-string p0, "PassiveWorker::SendToLogPM - only wifi send allowed"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return v2

    :cond_2
    const-string v1, "SpeedTest::sendToLogPM: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_0
    const-string v1, "application/json; charset=utf-8"

    invoke-static {v1}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    move-result-object v1

    invoke-static {v1, p1}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    move-result-object p1

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    const-string v1, "key_auth_token"

    const-string v3, ""

    invoke-virtual {p0, v1, v3}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move v3, v2

    :goto_0
    const-string v4, "/logPM"

    if-ge v3, v1, :cond_4

    :try_start_1
    invoke-virtual {p0, v3}, Ljava/lang/String;->codePointAt(I)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Character;->isWhitespace(I)Z

    move-result v6

    if-nez v6, :cond_3

    invoke-static {}, LTw2;->a()LTw2;

    move-result-object v1

    iget-object v1, v1, LTw2;->a:LTx2;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0, p1, p0}, LTx2;->b(Ljava/lang/String;Lokhttp3/RequestBody;Ljava/lang/String;)Lretrofit2/Call;

    move-result-object p0

    invoke-interface {p0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object p0

    invoke-virtual {p0}, Lretrofit2/Response;->code()I

    move-result p0

    goto :goto_2

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_3
    invoke-static {v5}, Ljava/lang/Character;->charCount(I)I

    move-result v4

    add-int/2addr v3, v4

    goto :goto_0

    :cond_4
    invoke-static {}, LTw2;->a()LTw2;

    move-result-object p0

    iget-object p0, p0, LTw2;->a:LTx2;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, v0, p1}, LTx2;->d(Ljava/lang/String;Lokhttp3/RequestBody;)Lretrofit2/Call;

    move-result-object p0

    invoke-interface {p0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object p0

    invoke-virtual {p0}, Lretrofit2/Response;->code()I

    move-result p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :goto_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Error send LogPM: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move p0, v2

    :goto_2
    const/16 p1, 0xc8

    if-ne p0, p1, :cond_5

    const/4 v2, 0x1

    :cond_5
    return v2
.end method


# virtual methods
.method public final doWork()LAP0;
    .locals 19

    move-object/from16 v1, p0

    const-string v6, "LATEST_START_PASSIVE_WORK_TIMESTAMP"

    const-string v7, "PREF:setLatestPassiveWorkerStartTimestamp: %d"

    const-string v0, "IS_FORCE_KEY"

    const-string v2, "PassiveWorker::doWork() isPassiveDisabled -> "

    const-string v3, "! PassiveWorker::doWork() IS_FORCE_KEY -> "

    :try_start_0
    new-instance v4, Llf;

    const/4 v5, 0x5

    invoke-direct {v4, v1, v5}, Llf;-><init>(Ljava/lang/Object;I)V

    iput-object v4, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->f:Llf;

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    new-instance v4, LV92;

    const/4 v5, 0x1

    invoke-direct {v4, v5}, LV92;-><init>(I)V

    invoke-static {v4}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    invoke-static {v8}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v4

    iget-boolean v4, v4, Lxw2;->d:Z

    if-nez v4, :cond_0

    const-string v0, "PassiveWorker::doWork: PassiveWorker - permission denied"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :catch_0
    move-exception v0

    goto/16 :goto_7

    :cond_0
    invoke-static {v8}, LUr2;->j(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :cond_1

    const-string v0, "@ PassiveWorker::doWork() LocationPermission not allowed"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, LBP0;->getInputData()LsJ;

    move-result-object v3

    const/4 v9, 0x0

    invoke-virtual {v3, v0, v9}, LsJ;->b(Ljava/lang/String;Z)Z

    move-result v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v1}, LBP0;->getInputData()LsJ;

    move-result-object v3

    invoke-virtual {v3, v0, v9}, LsJ;->b(Ljava/lang/String;Z)Z

    move-result v0

    invoke-static {}, Lvy2;->b()Lvy2;

    move-result-object v3

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v3, v4}, Lvy2;->a(Landroid/content/Context;)LTp;

    move-result-object v3

    iget-boolean v3, v3, LTp;->b:Z

    if-nez v0, :cond_2

    if-nez v3, :cond_2

    const-string v0, "! PassiveWorker::doWork: we have enough data (expected samples)"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_2
    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const/4 v10, 0x0

    invoke-static {v0, v10}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v3

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v3

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;

    move-result-object v3

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Models/Config/General;->isPassiveDisabled(Ljava/lang/String;)Z

    move-result v3

    goto :goto_0

    :cond_3
    move v3, v9

    :goto_0
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-eqz v3, :cond_4

    const-string v0, "PassiveWorker::doWork() isPassiveDisabled == TRUE"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_4
    if-eqz v0, :cond_5

    iget-object v2, v0, Lcom/speedchecker/android/sdk/Models/Config/Config;->minBatteryPercent:Ljava/lang/Integer;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LSw2;->T(Landroid/content/Context;)I

    move-result v3

    if-le v2, v3, :cond_5

    const-string v0, "PassiveWorker::doWork(): Battery is below min level"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_5
    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v2

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    sget-object v4, LLz2;->i:LLz2;

    invoke-virtual {v2, v3, v4, v10}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    const-string v2, "PassiveWorker::doWork()"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {v8}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v7, v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v2, v6, v3, v4}, LDz2;->p(Ljava/lang/String;J)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_6

    :try_start_1
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v2

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v2

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v2

    invoke-virtual {v2, v8}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getMaxWorkerSessionTime(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    sput v2, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->g:I

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v2

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v2

    invoke-virtual {v2, v8}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getMaxWorkerSessionTimeInCharging(Landroid/content/Context;)I

    move-result v2

    sput v2, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->h:I

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v0

    iget-object v0, v0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxSendLimitMB:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-float v0, v0

    sput v0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->i:F
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_6
    :try_start_2
    sget v0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->g:I

    int-to-long v2, v0

    const-wide/16 v13, 0x3e8

    mul-long/2addr v2, v13

    add-long v15, v2, v11

    invoke-static {v8}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->y()Ljava/lang/String;

    move-result-object v2

    invoke-static {v8}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->t()Ljava/lang/String;

    move-result-object v4

    invoke-static {v8}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->w()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1}, LBP0;->getInputData()LsJ;

    move-result-object v0

    const-string v3, "LOCATION_KEY"

    invoke-virtual {v0, v3}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v0, Lfm1;

    invoke-direct/range {v0 .. v5}, Lfm1;-><init>(Lcom/speedchecker/android/sdk/Workers/PassiveWorker;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v0, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->d:Lfm1;

    new-instance v0, Landroid/content/Intent;

    const-string v2, "com.speedchecker.android.sdk.passive.START_SERVICE"

    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    const/16 v3, 0x80

    invoke-virtual {v2, v0, v3}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v3
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    const-string v4, "version"

    if-nez v3, :cond_8

    :try_start_3
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move-object v5, v10

    move-wide/from16 v17, v13

    move v13, v9

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroid/content/pm/ResolveInfo;

    iget-object v10, v14, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v10, v10, Landroid/content/pm/ServiceInfo;->metaData:Landroid/os/Bundle;

    if-eqz v10, :cond_7

    invoke-virtual {v10, v4}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_7

    iget-object v10, v14, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v10, v10, Landroid/content/pm/ServiceInfo;->metaData:Landroid/os/Bundle;

    invoke-virtual {v10, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v10

    if-le v10, v13, :cond_7

    iget-object v5, v14, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v5, v5, Landroid/content/pm/ServiceInfo;->metaData:Landroid/os/Bundle;

    invoke-virtual {v5, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v13

    move-object v5, v14

    :cond_7
    const/4 v10, 0x0

    goto :goto_1

    :cond_8
    move-wide/from16 v17, v13

    const/4 v5, 0x0

    :cond_9
    if-nez v5, :cond_a

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_a

    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Landroid/content/pm/ResolveInfo;

    :cond_a
    if-eqz v5, :cond_c

    new-instance v2, Landroid/content/ComponentName;

    iget-object v3, v5, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v10, v3, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    iget-object v3, v3, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-direct {v2, v10, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, Landroid/content/Intent;

    invoke-direct {v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    invoke-virtual {v3, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    iget-object v0, v5, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v0, v0, Landroid/content/pm/ServiceInfo;->metaData:Landroid/os/Bundle;

    if-eqz v0, :cond_b

    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_b

    iget-object v0, v5, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v0, v0, Landroid/content/pm/ServiceInfo;->metaData:Landroid/os/Bundle;

    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v0

    goto :goto_2

    :cond_b
    move v0, v9

    :goto_2
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "PassiveWorker::doWork(): Launch intent -> "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v5, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v4, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " | v."

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move-object v0, v3

    :cond_c
    iget-object v2, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->d:Lfm1;

    const/4 v3, 0x1

    invoke-virtual {v8, v0, v2, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-wide/32 v4, 0x493e0

    invoke-static {v0, v4, v5}, LSw2;->n(Landroid/content/Context;J)V

    iput-boolean v3, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->e:Z

    :goto_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    cmp-long v0, v2, v15

    if-gtz v0, :cond_f

    iget-boolean v0, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->e:Z

    if-eqz v0, :cond_f

    const-wide/16 v2, 0x2710

    invoke-static {v2, v3}, LSw2;->m(J)V

    invoke-static {v8}, LSw2;->Q(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "PassiveWorker::isCharging -> "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_d

    sget v0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->h:I

    :goto_4
    int-to-long v2, v0

    mul-long v2, v2, v17

    add-long/2addr v2, v11

    goto :goto_5

    :cond_d
    sget v0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->g:I

    goto :goto_4

    :goto_5
    iget-boolean v0, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->b:Z

    if-nez v0, :cond_e

    iput-boolean v9, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->e:Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    const/4 v4, 0x0

    goto :goto_6

    :cond_e
    const/4 v0, 0x4

    const/4 v4, 0x0

    :try_start_4
    invoke-static {v4, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;I)Landroid/os/Message;

    move-result-object v0

    iget-object v5, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->c:Landroid/os/Messenger;

    iput-object v5, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    iget-object v5, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->a:Landroid/os/Messenger;

    invoke-virtual {v5, v0}, Landroid/os/Messenger;->send(Landroid/os/Message;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_6

    :catch_2
    move-exception v0

    :try_start_5
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    iput-boolean v9, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->e:Z

    :goto_6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "PassiveWorker::Timeout: "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    invoke-virtual {v0, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v5, " | "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move-wide v15, v2

    goto :goto_3

    :cond_f
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v11

    long-to-float v0, v2

    const/high16 v2, 0x447a0000    # 1000.0f

    div-float/2addr v0, v2

    const/high16 v2, 0x42700000    # 60.0f

    div-float/2addr v0, v2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "PassiveWorker::EXIT! Execution time: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, " min."

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v2, "state"

    const-string v3, "PW_FINISHED"

    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    goto :goto_8

    :goto_7
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_8
    :try_start_6
    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iget-object v2, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->d:Lfm1;

    invoke-virtual {v0, v2}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    :catch_3
    :try_start_7
    iget-object v0, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->f:Llf;

    if-eqz v0, :cond_10

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iget-object v2, v1, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->f:Llf;

    invoke-virtual {v0, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_4

    :catch_4
    :cond_10
    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-static {v7, v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0, v6, v2, v3}, LDz2;->p(Ljava/lang/String;J)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0
.end method

.method public final getForegroundInfoAsync()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 2

    new-instance v0, LWX0;

    const/4 v1, 0x6

    invoke-direct {v0, p0, v1}, LWX0;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, LyB2;->v(Lwt;)Lyt;

    move-result-object v0

    return-object v0
.end method

.method public final onStopped()V
    .locals 3

    const-string v0, "PassiveWorker::onStopped()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->f:Llf;

    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-static {v0, v1, v2, v2}, Landroid/os/Message;->obtain(Landroid/os/Handler;III)Landroid/os/Message;

    move-result-object v0

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->c:Landroid/os/Messenger;

    iput-object v1, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    :try_start_1
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->a:Landroid/os/Messenger;

    invoke-virtual {v1, v0}, Landroid/os/Messenger;->send(Landroid/os/Message;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_1
    :try_start_2
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->d:Lfm1;

    invoke-virtual {v0, v1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_2
    iput-boolean v2, p0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->b:Z

    invoke-super {p0}, LBP0;->onStopped()V

    return-void
.end method

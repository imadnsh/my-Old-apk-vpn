.class public Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;
.super Landroid/app/Service;
.source "SourceFile"


# static fields
.field public static A:Ljava/lang/Long;

.field public static B:Ljava/lang/Long;

.field public static C:Ljava/lang/Long;

.field public static D:Z

.field public static final E:Ljava/util/ArrayList;

.field public static F:I

.field public static p:Z

.field public static q:Z

.field public static r:Ljava/lang/Double;

.field public static s:Ljava/lang/Double;

.field public static t:Ljava/lang/String;

.field public static u:Ljava/lang/Long;

.field public static v:Ljava/lang/Integer;

.field public static w:Ljava/lang/Integer;

.field public static x:Ljava/lang/Integer;

.field public static volatile y:Z

.field public static volatile z:Z


# instance fields
.field public a:J

.field public final b:Landroid/os/Messenger;

.field public c:Ljava/lang/Thread;

.field public d:Ljava/lang/Thread;

.field public e:Lux2;

.field public f:Ltx2;

.field public g:Lsr2;

.field public h:Z

.field public i:Llf;

.field public j:Lk62;

.field public k:Landroid/location/Location;

.field public l:Ljava/lang/Long;

.field public m:Ljava/util/Timer;

.field public n:I

.field public o:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->r:Ljava/lang/Double;

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->s:Ljava/lang/Double;

    const/4 v0, 0x0

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->t:Ljava/lang/String;

    const-wide/16 v1, 0x3c

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    sput-object v1, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->u:Ljava/lang/Long;

    const/16 v1, 0xa

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sput-object v1, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->v:Ljava/lang/Integer;

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->w:Ljava/lang/Integer;

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->x:Ljava/lang/Integer;

    const/4 v1, 0x0

    sput-boolean v1, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->y:Z

    sput-boolean v1, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->z:Z

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->A:Ljava/lang/Long;

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->B:Ljava/lang/Long;

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->C:Ljava/lang/Long;

    const/4 v0, 0x1

    sput-boolean v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->D:Z

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->E:Ljava/util/ArrayList;

    sput v1, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->F:I

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    const-wide/16 v0, 0x2710

    iput-wide v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->a:J

    new-instance v0, Landroid/os/Messenger;

    new-instance v1, LL6;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, LL6;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v1}, Landroid/os/Messenger;-><init>(Landroid/os/Handler;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->b:Landroid/os/Messenger;

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->c:Ljava/lang/Thread;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d:Ljava/lang/Thread;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->f:Ltx2;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->g:Lsr2;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->h:Z

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->i:Llf;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->j:Lk62;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->k:Landroid/location/Location;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->l:Ljava/lang/Long;

    iput v1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->n:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    const-string v0, "@ PassiveMeasurementsService: Start passive location updates"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "SC_PASSIVE"

    invoke-static {v0, v1}, LOr2;->a(Landroid/content/Context;Ljava/lang/String;)Ltx2;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->f:Ltx2;

    new-instance v1, Lsr2;

    const/16 v2, 0x17

    invoke-direct {v1, p0, v2}, Lsr2;-><init>(Ljava/lang/Object;I)V

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->g:Lsr2;

    const-wide/16 v2, 0x2710

    invoke-interface {v0, v2, v3, v1}, Ltx2;->a(JLNw2;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->h:Z

    return-void
.end method

.method public final b()Z
    .locals 7

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LSw2;->Q(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sget-object v1, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->B:Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    cmp-long v1, v3, v5

    if-lez v1, :cond_1

    :goto_0
    move v0, v2

    goto :goto_1

    :catch_0
    move-exception v1

    goto :goto_2

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sget-object v1, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->A:Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    cmp-long v1, v3, v5

    if-lez v1, :cond_1

    goto :goto_0

    :cond_1
    :goto_1
    invoke-static {}, Lvy2;->b()Lvy2;

    move-result-object v1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v1, v3}, Lvy2;->a(Landroid/content/Context;)LTp;

    move-result-object v1

    iget-boolean v1, v1, LTp;->c:Z

    if-eqz v1, :cond_2

    const-string v1, "!!! PassiveMeasurementsService::startCounterThread: reachMaxCollectionTime == true"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    sget-object v4, LLz2;->a:LLz2;

    const/4 v5, 0x0

    invoke-virtual {v1, v3, v4, v5}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v2

    :cond_2
    return v0

    :goto_2
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return v0
.end method

.method public final c()V
    .locals 3

    const-string v0, "!!! PassiveService timeout. KILL SERVICE!"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    if-eqz v0, :cond_0

    new-instance v1, Landroid/os/Message;

    invoke-direct {v1}, Landroid/os/Message;-><init>()V

    const/4 v2, 0x2

    iput v2, v1, Landroid/os/Message;->what:I

    iget-object v0, v0, Lux2;->a:LL6;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    const-wide/16 v0, 0xbb8

    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d()V

    return-void
.end method

.method public final d()V
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->m:Ljava/util/Timer;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/util/Timer;->cancel()V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->m:Ljava/util/Timer;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    :try_start_1
    const-string v1, "@@@ PassiveMeasurementsService::finishService()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->f:Ltx2;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ltx2;->a()V

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroid/os/HandlerThread;->quit()Z

    :cond_2
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->f:Ltx2;

    if-eqz v1, :cond_3

    invoke-interface {v1}, Ltx2;->a()V

    :cond_3
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->c:Ljava/lang/Thread;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->c:Ljava/lang/Thread;

    :cond_4
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d:Ljava/lang/Thread;

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d:Ljava/lang/Thread;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :cond_5
    :try_start_2
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->i:Llf;

    if-eqz v0, :cond_6

    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    :cond_6
    :try_start_3
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->j:Lk62;

    if-eqz v0, :cond_7

    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    :cond_7
    :try_start_4
    sget-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->E:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_2

    :goto_1
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_2
    :try_start_5
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->onDestroy()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_3

    :catch_4
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_3
    return-void
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->b:Landroid/os/Messenger;

    invoke-virtual {p1}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    move-result-object p1

    return-object p1
.end method

.method public final onCreate()V
    .locals 3

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->o:J

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LSw2;->T(Landroid/content/Context;)I

    move-result v0

    sput v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->F:I

    new-instance v0, LV92;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LV92;-><init>(I)V

    invoke-static {v0}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->initWritableLogs(Landroid/content/Context;)V

    invoke-static {}, LbA2;->A()LbA2;

    move-result-object v0

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "F_PM_TOTAL_ACTIVE_TIME"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "PassiveMeasurementsService : Start"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Ldm1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Ldm1;-><init>(Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final onDestroy()V
    .locals 10

    invoke-static {}, LbA2;->A()LbA2;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "F_PM_TOTAL_ACTIVE_TIME"

    monitor-enter v0

    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    if-eqz v1, :cond_3

    iget-object v5, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v5, Ljava/util/HashMap;

    invoke-virtual {v5, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    iget-object v5, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v5, Ljava/util/HashMap;

    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_0

    goto :goto_3

    :cond_0
    iget-object v5, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v5, Ljava/util/HashMap;

    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    invoke-virtual {v0, v1}, LbA2;->B(Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object v7

    invoke-virtual {v7, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v8, :cond_1

    :try_start_1
    invoke-virtual {v7, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v8
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_8

    :catch_0
    move-exception v8

    :try_start_2
    invoke-static {v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catch_1
    move-exception v1

    goto :goto_4

    :cond_1
    :goto_0
    const-wide/16 v8, 0x0

    :goto_1
    sub-long/2addr v3, v5

    add-long/2addr v3, v8

    :try_start_3
    invoke-virtual {v7, v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_2

    :catch_2
    move-exception v2

    :try_start_4
    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_2
    invoke-virtual {v7}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LbA2;->F(Landroid/content/Context;Ljava/lang/String;)V

    const-string v1, "F_PM_TOTAL_ACTIVE_TIME"

    iget-object v2, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_2
    :goto_3
    const-string v1, "@ TimerHelper::saveLap: map != key name"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit v0

    goto :goto_6

    :cond_3
    :try_start_5
    const-string v1, "@ TimerHelper::saveLap: context == null || name == null"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    monitor-exit v0

    goto :goto_6

    :goto_4
    :try_start_6
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_5
    monitor-exit v0

    :goto_6
    :try_start_7
    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, LLz2;->r:LLz2;

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3

    goto :goto_7

    :catch_3
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_7
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void

    :goto_8
    :try_start_8
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    throw v1
.end method

.method public final onLowMemory()V
    .locals 1

    invoke-super {p0}, Landroid/app/Service;->onLowMemory()V

    const-string v0, "@@@ PassiveMeasurementsService::onLowMemory()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d()V

    return-void
.end method

.method public final onTaskRemoved(Landroid/content/Intent;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/app/Service;->onTaskRemoved(Landroid/content/Intent;)V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d()V

    return-void
.end method

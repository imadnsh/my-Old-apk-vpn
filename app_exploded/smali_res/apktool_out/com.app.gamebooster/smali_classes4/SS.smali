.class public final LSS;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;
.implements LVl0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSS$a;,
        LSS$b;
    }
.end annotation


# static fields
.field public static final h:LSS$a;


# instance fields
.field public final a:LWl0;

.field public final b:LpD;

.field public final c:Lsm0;

.field public final d:LVn0;

.field public final e:LSS$c;

.field public f:Ljava/lang/Long;

.field public final g:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LSS$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LSS$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LSS;->h:LSS$a;

    return-void
.end method

.method public constructor <init>(LWl0;LpD;Lsm0;LVn0;)V
    .locals 1

    const-string v0, "applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "featureManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventRecorder"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSS;->a:LWl0;

    iput-object p2, p0, LSS;->b:LpD;

    iput-object p3, p0, LSS;->c:Lsm0;

    iput-object p4, p0, LSS;->d:LVn0;

    sget-object p1, LSS$c;->i:LSS$c;

    iput-object p1, p0, LSS;->e:LSS$c;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LSS;->g:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final a(LSS$b;Ljava/lang/String;)V
    .locals 10

    const-string v0, "gesture.result"

    invoke-virtual {p1}, LSS$b;->a()Ljava/lang/String;

    move-result-object p1

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object p1

    if-eqz p2, :cond_0

    const-string v0, "gesture.push_subscription_id"

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object p2, p0, LSS;->d:LVn0;

    sget-object v1, Lcd1;->DEVICE_GESTURE:Lcd1;

    check-cast p2, Ldd1;

    const-string v0, "dropped "

    const-string v2, "event"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v2, p2, Ldd1;->a:Lpm0;

    invoke-virtual {v1, v2}, Lcd1;->a(Lpm0;)Z

    move-result v2

    if-nez v2, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lcd1;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcd1;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ldd1;->b(Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_0

    :cond_1
    new-instance v2, LiS0;

    sget-object v3, LkS0;->INFO:LkS0;

    invoke-virtual {v1}, Lcd1;->c()Ljava/lang/String;

    move-result-object v4

    const-string v0, "event.name"

    invoke-virtual {v1}, Lcd1;->c()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p1, v6}, LfW0;->o0(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    const-wide/32 v8, 0xf4240

    mul-long/2addr v6, v8

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    const/16 v8, 0x8

    const/4 v9, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v2 .. v9}, LiS0;-><init>(LkS0;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iget-object p1, p2, Ldd1;->f:Lvo1;

    new-instance v0, Lhd1;

    invoke-direct {v0, p2, v1, v2}, Lhd1;-><init>(Ldd1;Lcd1;LiS0;)V

    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v0}, Lhd1;->invoke()Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit p1

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_2

    invoke-virtual {p2, v0}, Ldd1;->b(Ljava/lang/String;)V

    :cond_2
    return-void

    :catchall_1
    move-exception v0

    monitor-exit p1

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "failed to record "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lcd1;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ldd1;->d(Ljava/lang/String;)V

    return-void
.end method

.method public final b(Ljava/lang/String;LSS$b;Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, LSS;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v1, "clipboard"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Landroid/content/ClipboardManager;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Landroid/content/ClipboardManager;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_1

    const-string p1, "DeviceGestureDetector: clipboard service unavailable, nothing copied"

    invoke-static {p1, v2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_1
    :try_start_0
    const-string v1, "OneSignal subscription ID"

    invoke-static {v1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "DeviceGestureDetector: clipboard set, gesture result "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, LSS$b;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0, p2, p3}, LSS;->a(LSS$b;Ljava/lang/String;)V

    return-void

    :catch_0
    move-exception p1

    const-string p2, "DeviceGestureDetector: clipboard write failed, nothing copied"

    invoke-static {p2, p1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final g()V
    .locals 2

    iget-object v0, p0, LSS;->e:LSS$c;

    invoke-virtual {v0}, LSS$c;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    monitor-enter p0

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, LSS;->f:Ljava/lang/Long;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final p(Z)V
    .locals 10

    const-string v0, "cycle "

    const-string v1, "ignored a "

    if-eqz p1, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object p1, p0, LSS;->e:LSS$c;

    invoke-virtual {p1}, LSS$c;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, LSS;->f:Ljava/lang/Long;

    const/4 v4, 0x0

    iput-object v4, p0, LSS;->f:Ljava/lang/Long;

    const/4 v5, 0x0

    if-nez p1, :cond_1

    move-object p1, v4

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    sub-long v6, v2, v6

    const-wide/16 v8, 0xfa

    cmp-long v6, v6, v8

    if-gez v6, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    sub-long/2addr v2, v6

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p1, "ms background blip (rotation filter)"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_2
    iget-object v1, p0, LSS;->g:Ljava/util/ArrayList;

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v1, p0, LSS;->g:Ljava/util/ArrayList;

    new-instance v6, LTS;

    invoke-direct {v6, v2, v3}, LTS;-><init>(J)V

    invoke-static {v1, v6}, Lyz;->A0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LSS;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "/6 within the window (background "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    sub-long/2addr v2, v6

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p1, "ms)"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LSS;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x6

    if-lt v0, v1, :cond_3

    iget-object v0, p0, LSS;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v5, 0x1

    :cond_3
    :goto_0
    monitor-exit p0

    if-eqz p1, :cond_4

    const-string v0, "DeviceGestureDetector: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LPS0;->f(Ljava/lang/String;)V

    :cond_4
    if-eqz v5, :cond_a

    iget-object p1, p0, LSS;->b:LpD;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, LoD;

    invoke-virtual {p1}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LoD;->getConsentRequired()Ljava/lang/Boolean;

    move-result-object v1

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-virtual {p1}, LoD;->getConsentGiven()Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    const-string p1, "DeviceGestureDetector: gesture detected but privacy consent is not granted"

    invoke-static {p1, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_5
    iget-object p1, p0, LSS;->c:Lsm0;

    sget-object v1, LZ50;->SDK_DEVICE_GESTURE_DISABLED:LZ50;

    check-cast p1, Lo60;

    invoke-virtual {p1, v1}, Lo60;->a(LZ50;)Z

    move-result p1

    if-eqz p1, :cond_6

    const-string p1, "DeviceGestureDetector: gesture detected but disabled remotely"

    invoke-static {p1, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p1, LSS$b;->DISABLED:LSS$b;

    invoke-virtual {p0, p1, v4}, LSS;->a(LSS$b;Ljava/lang/String;)V

    return-void

    :cond_6
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_7

    goto :goto_1

    :cond_7
    sget-object p1, Ljm0;->a:Ljm0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Ljm0;->b(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_8

    goto :goto_1

    :cond_8
    sget-object p1, LSS;->h:LSS$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "os: "

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v1, LSS$b;->COPIED:LSS$b;

    invoke-virtual {p0, p1, v1, v0}, LSS;->b(Ljava/lang/String;LSS$b;Ljava/lang/String;)V

    return-void

    :cond_9
    :goto_1
    const-string p1, "os: no subscription ID yet"

    sget-object v0, LSS$b;->NO_ID:LSS$b;

    invoke-virtual {p0, p1, v0, v4}, LSS;->b(Ljava/lang/String;LSS$b;Ljava/lang/String;)V

    :cond_a
    :goto_2
    return-void

    :goto_3
    monitor-exit p0

    throw p1
.end method

.method public final start()V
    .locals 3

    sget-object v0, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    iget-object v1, p0, LSS;->a:LWl0;

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v2, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "com.onesignal.subscriptionIdCopyDisabled"

    invoke-static {v2, v0}, Lcom/onesignal/common/AndroidUtils;->b(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "DeviceGestureDetector: disabled by com.onesignal.subscriptionIdCopyDisabled in the manifest, not starting"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    invoke-virtual {v1, p0}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    return-void
.end method

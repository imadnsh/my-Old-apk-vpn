.class public final synthetic Lio/sentry/android/core/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/I1;
.implements Lio/sentry/android/core/E0;
.implements Lio/sentry/F1;
.implements Lio/sentry/instrumentation/file/a;
.implements Lio/sentry/D1;
.implements Lcom/applovin/impl/w2$a;
.implements Lcom/applovin/impl/v0$c;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Lio/sentry/android/core/g;->a:I

    iput-object p2, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    iget-object v0, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/L0;

    iget-object v1, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 3
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v2

    .line 4
    invoke-interface {v2}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v2

    .line 5
    invoke-virtual {v2}, Lio/sentry/U2;->getFeedbackOptions()Lio/sentry/o2;

    move-result-object v2

    .line 6
    iget-object v2, v2, Lio/sentry/o2;->i:Lio/sentry/n2;

    .line 7
    invoke-interface {v2}, Lio/sentry/n2;->e()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/Activity;

    if-eqz v1, :cond_1

    .line 9
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v2

    if-nez v2, :cond_1

    .line 10
    new-instance v2, Lio/sentry/android/core/J0;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v0, v1}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public a(Lcom/applovin/impl/n2;Lcom/applovin/impl/v2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/j7;

    iget-object v1, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/l;

    invoke-static {v0, v1, p1, p2}, Lcom/applovin/impl/j7;->a(Lcom/applovin/impl/j7;Lcom/applovin/impl/sdk/l;Lcom/applovin/impl/n2;Lcom/applovin/impl/v2;)V

    return-void
.end method

.method public a(Lcom/applovin/impl/v0$b;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/v0;

    iget-object v1, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/v0$c;

    invoke-static {v0, v1, p1}, Lcom/applovin/impl/v0;->e(Lcom/applovin/impl/v0;Lcom/applovin/impl/v0$c;Lcom/applovin/impl/v0$b;)V

    return-void
.end method

.method public b(LyQ;)V
    .locals 4

    iget-object v0, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/f0;

    iget-object v1, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/U2;

    iget-object p1, p1, LyQ;->f:Ljava/lang/Object;

    check-cast p1, Lio/sentry/c;

    iget-boolean v2, p1, Lio/sentry/c;->f:Z

    if-eqz v2, :cond_2

    invoke-interface {v0}, Lio/sentry/f0;->L()LyQ;

    move-result-object v2

    invoke-interface {v0}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object v0

    iget-object v2, v2, LyQ;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/protocol/w;

    invoke-virtual {v2}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v2

    const-string v3, "sentry-trace_id"

    invoke-virtual {p1, v3, v2}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, Lio/sentry/U2;->retrieveParsedDsn()Lio/sentry/C;

    move-result-object v2

    iget-object v2, v2, Lio/sentry/C;->b:Ljava/lang/String;

    const-string v3, "sentry-public_key"

    invoke-virtual {p1, v3, v2}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v2

    const-string v3, "sentry-release"

    invoke-virtual {p1, v3, v2}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object v2

    const-string v3, "sentry-environment"

    invoke-virtual {p1, v3, v2}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v2, v0}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v0}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v0

    const-string v2, "sentry-replay_id"

    invoke-virtual {p1, v2, v0}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v1}, Lio/sentry/U2;->getEffectiveOrgId()Ljava/lang/String;

    move-result-object v0

    const-string v1, "sentry-org_id"

    invoke-virtual {p1, v1, v0}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "sentry-transaction"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean v0, p1, Lio/sentry/c;->f:Z

    if-eqz v0, :cond_1

    iput-object v1, p1, Lio/sentry/c;->c:Ljava/lang/Double;

    :cond_1
    const-string v0, "sentry-sampled"

    invoke-virtual {p1, v0, v1}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    iput-boolean v0, p1, Lio/sentry/c;->f:Z

    :cond_2
    return-void
.end method

.method public call()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lio/sentry/android/core/g;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/instrumentation/file/e;

    iget-object v1, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    check-cast v1, [B

    iget-object v0, v0, Lio/sentry/instrumentation/file/e;->a:Ljava/io/FileOutputStream;

    invoke-virtual {v0, v1}, Ljava/io/FileOutputStream;->write([B)V

    array-length v0, v1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/instrumentation/file/d;

    iget-object v1, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v0, v0, Lio/sentry/instrumentation/file/d;->a:Ljava/io/FileInputStream;

    invoke-virtual {v0}, Ljava/io/FileInputStream;->read()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/instrumentation/file/d;

    iget-object v1, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    check-cast v1, [B

    iget-object v0, v0, Lio/sentry/instrumentation/file/d;->a:Ljava/io/FileInputStream;

    invoke-virtual {v0, v1}, Ljava/io/FileInputStream;->read([B)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(Lio/sentry/r0;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/gestures/g;

    iget-object v1, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/f0;

    iget-object v0, v0, Lio/sentry/android/core/internal/gestures/g;->e:Lio/sentry/r0;

    if-ne p1, v0, :cond_0

    invoke-interface {v1}, Lio/sentry/f0;->E()V

    :cond_0
    return-void
.end method

.method public h(Lio/sentry/f0;)V
    .locals 8

    iget v0, p0, Lio/sentry/android/core/g;->a:I

    iget-object v1, p0, Lio/sentry/android/core/g;->c:Ljava/lang/Object;

    iget-object v2, p0, Lio/sentry/android/core/g;->b:Ljava/lang/Object;

    sparse-switch v0, :sswitch_data_0

    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    check-cast v1, Ljava/lang/String;

    if-nez v2, :cond_0

    invoke-interface {p1, v1}, Lio/sentry/f0;->H(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableMap;->toHashMap()Ljava/util/HashMap;

    move-result-object v0

    invoke-interface {p1, v0, v1}, Lio/sentry/f0;->P(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    return-void

    :sswitch_0
    check-cast v2, Lcom/facebook/react/bridge/ReadableMap;

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    sget-object v0, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    const/4 v3, 0x0

    if-nez v2, :cond_1

    if-nez v1, :cond_1

    invoke-interface {p1, v3}, Lio/sentry/f0;->k(Lio/sentry/protocol/I;)V

    goto :goto_4

    :cond_1
    :try_start_0
    new-instance v4, Lio/sentry/util/i;

    if-eqz v2, :cond_2

    invoke-static {v2}, Lio/sentry/react/c;->c(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;

    move-result-object v2

    goto :goto_1

    :catch_0
    move-exception v1

    goto :goto_3

    :cond_2
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    :goto_1
    invoke-direct {v4, v2}, Lio/sentry/util/i;-><init>(Ljava/util/Map;)V

    invoke-static {v4, v0}, Lio/sentry/protocol/D;->b(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/I;

    move-result-object v2

    if-eqz v1, :cond_5

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v5

    :cond_3
    :goto_2
    invoke-interface {v5}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v5}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v1, v6}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_3

    invoke-virtual {v4, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_4
    invoke-static {v4}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v2, Lio/sentry/protocol/I;->g:Ljava/util/concurrent/ConcurrentHashMap;

    :cond_5
    invoke-interface {p1, v2}, Lio/sentry/f0;->k(Lio/sentry/protocol/I;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :goto_3
    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Failed to deserialize user from map."

    invoke-virtual {v0, v2, v4, v1}, Lio/sentry/react/b;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-interface {p1, v3}, Lio/sentry/f0;->k(Lio/sentry/protocol/I;)V

    :goto_4
    return-void

    :sswitch_1
    check-cast v2, Lio/sentry/android/core/internal/gestures/g;

    check-cast v1, Lio/sentry/r0;

    new-instance v0, LX5;

    const/16 v3, 0x16

    invoke-direct {v0, v2, p1, v1, v3}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {p1, v0}, Lio/sentry/f0;->U(Lio/sentry/F1;)V

    return-void

    :sswitch_2
    check-cast v2, Lio/sentry/android/core/ActivityLifecycleIntegration;

    check-cast v1, Lio/sentry/r0;

    sget v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->v:I

    new-instance v0, Lio/sentry/android/core/d;

    invoke-direct {v0, v2, p1, v1}, Lio/sentry/android/core/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p1, v0}, Lio/sentry/f0;->U(Lio/sentry/F1;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_2
        0x3 -> :sswitch_1
        0x8 -> :sswitch_0
    .end sparse-switch
.end method

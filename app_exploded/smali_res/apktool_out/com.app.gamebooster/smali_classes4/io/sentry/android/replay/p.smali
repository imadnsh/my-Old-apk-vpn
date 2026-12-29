.class public final Lio/sentry/android/replay/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/android/replay/ReplayIntegration;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/ReplayIntegration;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, Lio/sentry/android/replay/p;->a:I

    iput-object p1, p0, Lio/sentry/android/replay/p;->b:Lio/sentry/android/replay/ReplayIntegration;

    iput-object p2, p0, Lio/sentry/android/replay/p;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    iget v0, p0, Lio/sentry/android/replay/p;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/replay/p;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/transport/p;

    iget-object v1, p0, Lio/sentry/android/replay/p;->b:Lio/sentry/android/replay/ReplayIntegration;

    iget-object v2, v1, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/android/replay/m;

    iget-object v2, v2, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    instance-of v2, v2, Lio/sentry/android/replay/capture/m;

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    sget-object v2, Lio/sentry/p;->All:Lio/sentry/p;

    invoke-virtual {v0, v2}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v2

    if-nez v2, :cond_2

    sget-object v2, Lio/sentry/p;->Replay:Lio/sentry/p;

    invoke-virtual {v0, v2}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v1}, Lio/sentry/android/replay/ReplayIntegration;->M(Lio/sentry/android/replay/ReplayIntegration;)V

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {v1}, Lio/sentry/android/replay/ReplayIntegration;->j0()V

    :goto_1
    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/replay/p;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/S;

    iget-object v1, p0, Lio/sentry/android/replay/p;->b:Lio/sentry/android/replay/ReplayIntegration;

    iput-object v0, v1, Lio/sentry/android/replay/ReplayIntegration;->c:Lio/sentry/S;

    iget-object v2, v1, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/android/replay/m;

    iget-object v2, v2, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    instance-of v2, v2, Lio/sentry/android/replay/capture/m;

    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    sget-object v2, Lio/sentry/S;->DISCONNECTED:Lio/sentry/S;

    if-ne v0, v2, :cond_4

    invoke-virtual {v1}, Lio/sentry/android/replay/ReplayIntegration;->j0()V

    goto :goto_2

    :cond_4
    invoke-static {v1}, Lio/sentry/android/replay/ReplayIntegration;->M(Lio/sentry/android/replay/ReplayIntegration;)V

    :goto_2
    return-void

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/replay/p;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/m;

    iget-wide v3, v0, Lio/sentry/android/replay/m;->a:J

    iget-object v5, v0, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    iget-object v2, p0, Lio/sentry/android/replay/p;->b:Lio/sentry/android/replay/ReplayIntegration;

    iget-object v0, v2, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Lio/sentry/android/replay/m;

    iget-object v8, v7, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    invoke-virtual {v7, v3, v4, v5}, Lio/sentry/android/replay/m;->c(JLio/sentry/protocol/w;)Z

    move-result v1

    const/4 v9, 0x0

    const/4 v10, 0x0

    if-eqz v1, :cond_7

    if-nez v8, :cond_5

    goto :goto_3

    :cond_5
    new-instance v6, LYE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    iput-object v8, v6, LYE1;->a:Ljava/lang/Object;

    new-instance v1, Lio/sentry/android/replay/o;

    invoke-direct/range {v1 .. v6}, Lio/sentry/android/replay/o;-><init>(Lio/sentry/android/replay/ReplayIntegration;JLio/sentry/protocol/w;LYE1;)V

    invoke-interface {v8, v1, v9}, Lio/sentry/android/replay/capture/k;->c(Lkotlin/jvm/functions/Function1;Z)V

    invoke-interface {v8}, Lio/sentry/android/replay/capture/k;->e()Lio/sentry/android/replay/capture/k;

    move-result-object v1

    iput-object v1, v6, LYE1;->a:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/replay/capture/c;

    invoke-virtual {v1}, Lio/sentry/android/replay/capture/c;->h()Lio/sentry/protocol/w;

    move-result-object v1

    if-nez v1, :cond_6

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    :cond_6
    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v6, LYE1;->a:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/replay/capture/k;

    const/4 v3, 0x3

    invoke-static {v7, v10, v1, v2, v3}, Lio/sentry/android/replay/m;->a(Lio/sentry/android/replay/m;Lio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;I)Lio/sentry/android/replay/m;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    goto :goto_4

    :cond_7
    :goto_3
    iget-object v0, v2, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    if-eqz v0, :cond_8

    new-instance v0, Lcl2;

    const/16 v1, 0x19

    invoke-direct {v0, v5, v1}, Lcl2;-><init>(Ljava/lang/Object;I)V

    invoke-static {v10, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    :cond_8
    iget-object v0, v2, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v2, "Replay was stopped or restarted before capture could run, not capturing replay"

    new-array v3, v9, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_4
    return-void

    :cond_9
    const-string v0, "options"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

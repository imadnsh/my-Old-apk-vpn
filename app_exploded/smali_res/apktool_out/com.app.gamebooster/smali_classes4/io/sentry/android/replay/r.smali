.class public final Lio/sentry/android/replay/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/android/replay/ReplayIntegration;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/ReplayIntegration;I)V
    .locals 0

    iput p2, p0, Lio/sentry/android/replay/r;->a:I

    iput-object p1, p0, Lio/sentry/android/replay/r;->b:Lio/sentry/android/replay/ReplayIntegration;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Lio/sentry/android/replay/r;->a:I

    const/4 v1, 0x1

    iget-object v2, p0, Lio/sentry/android/replay/r;->b:Lio/sentry/android/replay/ReplayIntegration;

    packed-switch v0, :pswitch_data_0

    sget v0, Lio/sentry/android/replay/ReplayIntegration;->p:I

    invoke-virtual {v2, v1}, Lio/sentry/android/replay/ReplayIntegration;->m0(Z)V

    return-void

    :pswitch_0
    iget-object v0, v2, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    iget-object v0, v0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    instance-of v0, v0, Lio/sentry/android/replay/capture/m;

    if-eqz v0, :cond_2

    iget-object v0, v2, Lio/sentry/android/replay/ReplayIntegration;->c:Lio/sentry/S;

    sget-object v3, Lio/sentry/S;->DISCONNECTED:Lio/sentry/S;

    if-eq v0, v3, :cond_1

    iget-object v0, v2, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lio/sentry/M1;->f()Lio/sentry/transport/p;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v3, Lio/sentry/p;->All:Lio/sentry/p;

    invoke-virtual {v0, v3}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v0

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v2, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lio/sentry/M1;->f()Lio/sentry/transport/p;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v3, Lio/sentry/p;->Replay:Lio/sentry/p;

    invoke-virtual {v0, v3}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v0

    if-ne v0, v1, :cond_2

    :cond_1
    :goto_0
    invoke-virtual {v2}, Lio/sentry/android/replay/ReplayIntegration;->j0()V

    :cond_2
    return-void

    :pswitch_1
    sget v0, Lio/sentry/android/replay/ReplayIntegration;->p:I

    const/4 v0, 0x0

    invoke-virtual {v2, v0}, Lio/sentry/android/replay/ReplayIntegration;->m0(Z)V

    return-void

    :pswitch_2
    sget v0, Lio/sentry/android/replay/ReplayIntegration;->p:I

    invoke-virtual {v2}, Lio/sentry/android/replay/ReplayIntegration;->j0()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

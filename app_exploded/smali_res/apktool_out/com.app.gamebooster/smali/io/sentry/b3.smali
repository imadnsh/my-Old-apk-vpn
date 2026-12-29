.class public final synthetic Lio/sentry/b3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/d3;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/d3;I)V
    .locals 0

    iput p2, p0, Lio/sentry/b3;->a:I

    iput-object p1, p0, Lio/sentry/b3;->b:Lio/sentry/d3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Lio/sentry/b3;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/b3;->b:Lio/sentry/d3;

    invoke-virtual {v0}, Lio/sentry/d3;->getStatus()Lio/sentry/l3;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, Lio/sentry/l3;->DEADLINE_EXCEEDED:Lio/sentry/l3;

    :goto_0
    iget-object v2, v0, Lio/sentry/d3;->r:Lio/sentry/q3;

    iget-object v2, v2, Lio/sentry/q3;->g:Ljava/lang/Long;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    const/4 v2, 0x1

    goto :goto_1

    :cond_1
    move v2, v3

    :goto_1
    const/4 v4, 0x0

    invoke-virtual {v0, v1, v2, v4}, Lio/sentry/d3;->d(Lio/sentry/l3;ZLio/sentry/L;)V

    iget-object v0, v0, Lio/sentry/d3;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/b3;->b:Lio/sentry/d3;

    invoke-virtual {v0}, Lio/sentry/d3;->getStatus()Lio/sentry/l3;

    move-result-object v1

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    sget-object v1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    :goto_2
    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lio/sentry/d3;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    iget-object v0, v0, Lio/sentry/d3;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.class public final Lw22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lip0;
.implements Lnn0;
.implements LZo0;


# instance fields
.field public final a:LWl0;

.field public final b:Lbp0;

.field public final c:Ly22;

.field public final d:LF20;

.field public e:Lq22;


# direct methods
.method public constructor <init>(LWl0;Lbp0;Ly22;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_sessionService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw22;->a:LWl0;

    iput-object p2, p0, Lw22;->b:Lbp0;

    iput-object p3, p0, Lw22;->c:Ly22;

    new-instance p1, LF20;

    invoke-direct {p1}, LF20;-><init>()V

    iput-object p1, p0, Lw22;->d:LF20;

    new-instance p1, Lq22;

    new-instance p2, LRi2;

    invoke-direct {p2}, LRi2;-><init>()V

    sget-object v0, Ls00;->a:Ls00;

    invoke-direct {p1, v0, p2}, Lq22;-><init>(Ljava/util/List;LGo0;)V

    iput-object p1, p0, Lw22;->e:Lq22;

    invoke-virtual {p3}, Lc11;->f()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lx22;

    invoke-virtual {p0, p2}, Lw22;->b(Lx22;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lw22;->c:Ly22;

    iget-object p1, p1, Lc11;->c:LF20;

    invoke-virtual {p1, p0}, LF20;->i(Ljava/lang/Object;)V

    iget-object p1, p0, Lw22;->b:Lbp0;

    check-cast p1, LHR1;

    invoke-virtual {p1, p0}, LHR1;->i(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a(LL22;Ljava/lang/String;LK22;)V
    .locals 4

    sget-object v0, LL22;->PUSH:LL22;

    if-eq p1, v0, :cond_0

    sget-object v0, LRj1;->a:LRj1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LRj1;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p2

    :goto_0
    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "SubscriptionManager.addSubscription(type: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", address: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x29

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    new-instance v0, Lx22;

    invoke-direct {v0}, Lx22;-><init>()V

    sget-object v1, Ljm0;->a:Ljm0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljm0;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LQ01;->z(Ljava/lang/String;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lx22;->P(Z)V

    invoke-virtual {v0, p1}, Lx22;->T(LL22;)V

    const-string p1, "address"

    const/16 v1, 0xc

    invoke-static {v0, p1, p2, v1}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    if-nez p3, :cond_1

    sget-object p3, LK22;->SUBSCRIBED:LK22;

    :cond_1
    invoke-virtual {v0, p3}, Lx22;->S(LK22;)V

    iget-object p1, p0, Lw22;->c:Ly22;

    const-string p2, "NORMAL"

    invoke-virtual {p1, v0, p2}, Lc11;->a(LQ01;Ljava/lang/String;)V

    return-void
.end method

.method public final b(Lx22;)V
    .locals 6

    invoke-virtual {p1}, Lx22;->getType()LL22;

    move-result-object v0

    sget-object v1, Lr22;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    new-instance v0, LAv1;

    invoke-direct {v0, p1}, LAv1;-><init>(Lx22;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    new-instance v0, LvZ;

    invoke-direct {v0, p1}, LvZ;-><init>(Lx22;)V

    goto :goto_0

    :cond_2
    new-instance v0, LzW1;

    invoke-direct {v0, p1}, LzW1;-><init>(Lx22;)V

    :goto_0
    iget-object v1, p0, Lw22;->e:Lq22;

    iget-object v1, v1, Lq22;->a:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-static {v1}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {p1}, Lx22;->getType()LL22;

    move-result-object p1

    sget-object v2, LL22;->PUSH:LL22;

    if-ne p1, v2, :cond_4

    iget-object p1, p0, Lw22;->e:Lq22;

    invoke-virtual {p1}, Lq22;->a()LGo0;

    move-result-object p1

    const-string v2, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription"

    invoke-static {p1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LAv1;

    move-object v2, v0

    check-cast v2, LAv1;

    iget-object v2, v2, LAv1;->b:LF20;

    iget-object v3, p1, LAv1;->b:LF20;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "from"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v2, LF20;->a:Ljava/util/List;

    monitor-enter v4

    :try_start_0
    iget-object v3, v3, LF20;->a:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v2, v5}, LF20;->i(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_3
    monitor-exit v4

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_3

    :goto_2
    monitor-exit v4

    throw p1

    :cond_4
    :goto_3
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, Lq22;

    new-instance v2, LRi2;

    invoke-direct {v2}, LRi2;-><init>()V

    invoke-direct {p1, v1, v2}, Lq22;-><init>(Ljava/util/List;LGo0;)V

    iput-object p1, p0, Lw22;->e:Lq22;

    iget-object p1, p0, Lw22;->d:LF20;

    new-instance v1, Ls22;

    invoke-direct {v1, v0}, Ls22;-><init>(Lfp0;)V

    invoke-virtual {p1, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final c(LT01;Ljava/lang/String;)V
    .locals 4

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LT01;->a:LQ01;

    const-string v1, "tag"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lw22;->e:Lq22;

    iget-object p2, p2, Lq22;->a:Ljava/util/List;

    check-cast p2, Ljava/lang/Iterable;

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lfp0;

    const-string v3, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Li22;

    iget-object v2, v2, Li22;->a:Lx22;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    check-cast v1, Lfp0;

    if-nez v1, :cond_2

    const-string p1, "null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionModel"

    invoke-static {v0, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lx22;

    invoke-virtual {p0, v0}, Lw22;->b(Lx22;)V

    return-void

    :cond_2
    instance-of p2, v1, LAv1;

    if-eqz p2, :cond_3

    move-object p2, v1

    check-cast p2, LAv1;

    iget-object p2, p2, LAv1;->b:LF20;

    new-instance v0, Lt22;

    invoke-direct {v0, v1}, Lt22;-><init>(Lfp0;)V

    invoke-virtual {p2, v0}, LF20;->b(Lkotlin/jvm/functions/Function1;)V

    :cond_3
    new-instance p2, Lu22;

    invoke-direct {p2, v1, p1}, Lu22;-><init>(Lfp0;LT01;)V

    iget-object p1, p0, Lw22;->d:LF20;

    invoke-virtual {p1, p2}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final e(J)V
    .locals 0

    return-void
.end method

.method public final f()V
    .locals 0

    return-void
.end method

.method public final g(LQ01;Ljava/lang/String;)V
    .locals 1

    check-cast p1, Lx22;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lw22;->b(Lx22;)V

    return-void
.end method

.method public final h(LQ01;Ljava/lang/String;)V
    .locals 3

    check-cast p1, Lx22;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lx22;->getType()LL22;

    move-result-object p2

    sget-object v0, LL22;->PUSH:LL22;

    if-ne p2, v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object p2, p0, Lw22;->e:Lq22;

    iget-object p2, p2, Lq22;->a:Ljava/util/List;

    check-cast p2, Ljava/lang/Iterable;

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lfp0;

    check-cast v1, Li22;

    invoke-virtual {v1}, Li22;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    check-cast v0, Lfp0;

    if-eqz v0, :cond_3

    iget-object p1, p0, Lw22;->e:Lq22;

    iget-object p1, p1, Lq22;->a:Ljava/util/List;

    check-cast p1, Ljava/util/Collection;

    invoke-static {p1}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    new-instance p2, Lq22;

    new-instance v1, LRi2;

    invoke-direct {v1}, LRi2;-><init>()V

    invoke-direct {p2, p1, v1}, Lq22;-><init>(Ljava/util/List;LGo0;)V

    iput-object p2, p0, Lw22;->e:Lq22;

    new-instance p1, Lv22;

    invoke-direct {p1, v0}, Lv22;-><init>(Lfp0;)V

    iget-object p2, p0, Lw22;->d:LF20;

    invoke-virtual {p2, p1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :cond_3
    :goto_1
    return-void
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Lhp0;

    iget-object v0, p0, Lw22;->d:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method

.method public final k(Li22;)V
    .locals 3

    sget-object v0, LfS0;->DEBUG:LfS0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "SubscriptionManager.removeSubscription(subscription: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v2, 0x29

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    iget-object v0, p0, Lw22;->c:Ly22;

    invoke-virtual {p1}, Li22;->a()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, LIK1;->o0(Lmn0;Ljava/lang/String;)V

    return-void
.end method

.method public final q()V
    .locals 4

    iget-object v0, p0, Lw22;->e:Lq22;

    invoke-virtual {v0}, Lq22;->a()LGo0;

    move-result-object v0

    instance-of v1, v0, LRi2;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Li22;

    iget-object v0, v0, Li22;->a:Lx22;

    sget-object v1, Laf1;->a:Laf1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lx22;->R(Ljava/lang/String;)V

    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    const-string v2, "RELEASE"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lx22;->O(Ljava/lang/String;)V

    sget-object v1, LhT;->a:LhT;

    iget-object v2, p0, Lw22;->a:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v3, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, LhT;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Lx22;->N(Ljava/lang/String;)V

    :cond_1
    sget-object v1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    iget-object v2, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lcom/onesignal/common/AndroidUtils;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Lx22;->L(Ljava/lang/String;)V

    :cond_2
    :goto_0
    return-void
.end method

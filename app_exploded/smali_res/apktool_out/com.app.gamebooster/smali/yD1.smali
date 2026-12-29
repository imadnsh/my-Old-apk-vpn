.class public final LyD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQo0;


# instance fields
.field public final a:LLq0;

.field public final b:Lqt1;

.field public final c:Ly22;

.field public final d:LpD;


# direct methods
.method public constructor <init>(LLq0;Lqt1;Ly22;LpD;)V
    .locals 1

    const-string v0, "_identityModelStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_propertiesModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionsModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LyD1;->a:LLq0;

    iput-object p2, p0, LyD1;->b:Lqt1;

    iput-object p3, p0, LyD1;->c:Ly22;

    iput-object p4, p0, LyD1;->d:LpD;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 12

    const-string v0, "appId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onesignalId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v9, LKq0;

    invoke-direct {v9}, LKq0;-><init>()V

    iget-object v0, p0, LyD1;->a:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    const/4 v7, 0x0

    invoke-virtual {v9, v0, v7}, LQ01;->u(LQ01;Ljava/lang/String;)V

    new-instance v0, Lpt1;

    invoke-direct {v0}, Lpt1;-><init>()V

    iget-object v3, p0, LyD1;->b:Lqt1;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    invoke-virtual {v0, v3, v7}, LQ01;->u(LQ01;Ljava/lang/String;)V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    iget-object v10, p0, LyD1;->c:Ly22;

    invoke-virtual {v10}, Lc11;->f()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lx22;

    new-instance v4, Lx22;

    invoke-direct {v4}, Lx22;-><init>()V

    invoke-virtual {v4, v3, v7}, LQ01;->u(LQ01;Ljava/lang/String;)V

    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v9}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    return-object v7

    :cond_1
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, LoT0;

    invoke-virtual {v9}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v3

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, LoT0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lx22;

    invoke-virtual {v2}, LQ01;->getId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LyD1;->d:LpD;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LoD;

    invoke-virtual {v3}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_3
    move-object v1, v7

    :goto_1
    check-cast v1, Lx22;

    if-eqz v1, :cond_5

    invoke-virtual {v9}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v0}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v0

    check-cast v0, Lx22;

    const/4 v2, 0x0

    const-string v4, "remoteDisabledReason"

    if-eqz v0, :cond_4

    const-string v5, "HYDRATE"

    const/16 v6, 0x8

    invoke-static {v0, v4, v2, v5, v6}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    :cond_4
    const/16 v0, 0xc

    invoke-static {v1, v4, v2, v7, v0}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    sget-object v0, Lz22;->e:Lz22$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lz22$a;->a(Lx22;)Lkotlin/Pair;

    move-result-object v0

    iget-object v2, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, LK22;

    new-instance v0, LnH;

    invoke-virtual {v1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Lx22;->getType()LL22;

    move-result-object v5

    invoke-virtual {v1}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v7

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v8}, LnH;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL22;ZLjava/lang/String;LK22;)V

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    new-instance v0, LXF1;

    invoke-virtual {v9}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, p1, p2, v3}, LXF1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v11
.end method

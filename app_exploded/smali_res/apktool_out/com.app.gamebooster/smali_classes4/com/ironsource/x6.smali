.class public final Lcom/ironsource/x6;
.super Lcom/ironsource/A;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/mediationsdk/adunit/adapter/listener/InterstitialAdListener;
.implements Lcom/ironsource/mediationsdk/adunit/adapter/listener/RewardedVideoAdListener;
.implements Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdRewardListener;


# instance fields
.field private A:Lcom/ironsource/w5;


# direct methods
.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/B;Lcom/ironsource/H;)V
    .locals 9

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "instanceData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInstancePayload"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v7, 0x18

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v8}, Lcom/ironsource/A;-><init>(Lcom/ironsource/b1;Lcom/ironsource/B;Lcom/ironsource/H;Lcom/ironsource/Wf;Lcom/ironsource/E;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method private final L()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/ironsource/e7;

    invoke-direct {v0}, Lcom/ironsource/e7;-><init>()V

    const-string v1, "md"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/ironsource/e7;->a([Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    .line 3
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    sget-object v1, Ls00;->a:Ls00;

    if-nez v0, :cond_0

    return-object v1

    .line 4
    :cond_0
    const-string v2, "LevelPlay_Rewarded_Server_Params"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/util/List;

    if-eqz v2, :cond_1

    check-cast v0, Ljava/util/List;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    return-object v1

    .line 5
    :cond_2
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 7
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 8
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    return-object v1
.end method

.method public static synthetic L(Lcom/ironsource/x6;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/x6;->e(Lcom/ironsource/x6;)V

    return-void
.end method

.method public static synthetic M(Lcom/ironsource/x6;Landroid/app/Activity;LYE1;)LTi2;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ironsource/x6;->a(Lcom/ironsource/x6;Landroid/app/Activity;LYE1;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private final M()Lcom/ironsource/y6;
    .locals 2

    .line 2
    invoke-virtual {p0}, Lcom/ironsource/A;->s()Lcom/ironsource/E;

    move-result-object v0

    instance-of v1, v0, Lcom/ironsource/y6;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/ironsource/y6;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private final N()Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, LGV0;

    invoke-direct {v0}, LGV0;-><init>()V

    .line 3
    invoke-direct {p0}, Lcom/ironsource/x6;->L()Ljava/util/List;

    move-result-object v1

    .line 4
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 5
    const-string v3, "="

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x2

    invoke-static {v2, v3, v4}, Lx12;->X0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    move-result-object v3

    .line 6
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    if-ge v5, v4, :cond_0

    .line 7
    sget-object v3, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "\""

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\" is not a valid key=value format"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/ironsource/A;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    .line 8
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const/4 v4, 0x1

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 9
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "custom_"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v3}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 10
    :cond_1
    invoke-virtual {v0}, LGV0;->b()LGV0;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic N(Ljava/lang/Throwable;LYE1;Lcom/ironsource/x6;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ironsource/x6;->a(Ljava/lang/Throwable;LYE1;Lcom/ironsource/x6;)V

    return-void
.end method

.method private final O()V
    .locals 3
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/ironsource/A;->w()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v0

    const-string v1, "closed after failure"

    invoke-virtual {v0, v1}, Lcom/ironsource/Gg;->l(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/ironsource/A;->z()Z

    move-result v0

    if-nez v0, :cond_1

    const/16 v0, 0x3e8

    .line 5
    const-string v1, "ad closed before ad opened"

    invoke-virtual {p0, v0, v1}, Lcom/ironsource/A;->a(ILjava/lang/String;)V

    return-void

    .line 6
    :cond_1
    new-instance v0, Lcom/ironsource/w5;

    invoke-direct {v0}, Lcom/ironsource/w5;-><init>()V

    iput-object v0, p0, Lcom/ironsource/x6;->A:Lcom/ironsource/w5;

    .line 7
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {p0, v2, v1, v2}, Lcom/ironsource/A;->a(Lcom/ironsource/A;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object v0

    invoke-virtual {p0}, Lcom/ironsource/A;->k()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/N;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-direct {p0}, Lcom/ironsource/x6;->M()Lcom/ironsource/y6;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-interface {v0, p0}, Lcom/ironsource/y6;->b(Lcom/ironsource/x6;)V

    .line 10
    :cond_2
    invoke-virtual {p0}, Lcom/ironsource/x6;->c()V

    return-void
.end method

.method public static synthetic O(Lcom/ironsource/x6;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/x6;->d(Lcom/ironsource/x6;)V

    return-void
.end method

.method private final P()V
    .locals 3

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {p0, v1, v2, v1}, Lcom/ironsource/A;->a(Lcom/ironsource/A;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object v0

    invoke-virtual {p0}, Lcom/ironsource/A;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/N;->d(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic P(Lcom/ironsource/x6;LYE1;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/x6;->a(Lcom/ironsource/x6;LYE1;)V

    return-void
.end method

.method private final Q()V
    .locals 13
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/ironsource/A;->w()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v0

    const-string v1, "rewarded after failure"

    invoke-virtual {v0, v1}, Lcom/ironsource/Gg;->l(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/ironsource/x6;->N()Ljava/util/Map;

    move-result-object v11

    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 6
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {p0}, Lcom/ironsource/A;->p()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v6, v7, v1}, Lcom/ironsource/b1;->a(JLjava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 7
    iget-object v0, p0, Lcom/ironsource/x6;->A:Lcom/ironsource/w5;

    invoke-static {v0}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v9

    .line 8
    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/ironsource/Y7;->G()Lcom/ironsource/e8;

    move-result-object v0

    .line 10
    invoke-virtual {p0}, Lcom/ironsource/A;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/ironsource/A;->n()Lcom/ironsource/B;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/B;->j()Lcom/ironsource/F0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/ironsource/e8;->a(Ljava/lang/String;Ljava/lang/String;)Lcom/unity3d/mediation/rewarded/LevelPlayReward;

    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object v2

    .line 12
    invoke-virtual {p0}, Lcom/ironsource/A;->k()Ljava/lang/String;

    move-result-object v3

    .line 13
    invoke-virtual {v0}, Lcom/unity3d/mediation/rewarded/LevelPlayReward;->getName()Ljava/lang/String;

    move-result-object v4

    .line 14
    invoke-virtual {v0}, Lcom/unity3d/mediation/rewarded/LevelPlayReward;->getAmount()I

    move-result v5

    .line 15
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/b1;->j()Ljava/lang/String;

    move-result-object v12

    .line 16
    invoke-virtual/range {v2 .. v12}, Lcom/ironsource/N;->a(Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;JLjava/util/Map;Ljava/lang/String;)V

    .line 17
    invoke-direct {p0}, Lcom/ironsource/x6;->M()Lcom/ironsource/y6;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {v1, p0, v0}, Lcom/ironsource/y6;->a(Lcom/ironsource/x6;Lcom/unity3d/mediation/rewarded/LevelPlayReward;)V

    :cond_1
    return-void
.end method

.method public static synthetic Q(Lcom/ironsource/x6;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/x6;->c(Lcom/ironsource/x6;)V

    return-void
.end method

.method private final R()V
    .locals 3
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {p0, v1, v2, v1}, Lcom/ironsource/A;->a(Lcom/ironsource/A;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lcom/ironsource/x6;->M()Lcom/ironsource/y6;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, Lcom/ironsource/y6;->a(Lcom/ironsource/x6;)V

    :cond_0
    return-void
.end method

.method public static synthetic R(Lcom/ironsource/x6;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/x6;->g(Lcom/ironsource/x6;)V

    return-void
.end method

.method public static synthetic S(Lcom/ironsource/x6;)LTi2;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/x6;->a(Lcom/ironsource/x6;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private final S()V
    .locals 3

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {p0, v1, v2, v1}, Lcom/ironsource/A;->a(Lcom/ironsource/A;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object v0

    invoke-virtual {p0}, Lcom/ironsource/A;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/N;->i(Ljava/lang/String;)V

    return-void
.end method

.method private final T()V
    .locals 3

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {p0, v1, v2, v1}, Lcom/ironsource/A;->a(Lcom/ironsource/A;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object v0

    invoke-virtual {p0}, Lcom/ironsource/A;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/N;->k(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic T(Lcom/ironsource/x6;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/x6;->f(Lcom/ironsource/x6;)V

    return-void
.end method

.method public static synthetic U(Lcom/ironsource/x6;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/x6;->b(Lcom/ironsource/x6;)V

    return-void
.end method

.method public static synthetic V(Ljava/lang/Throwable;Lcom/ironsource/x6;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/x6;->a(Ljava/lang/Throwable;Lcom/ironsource/x6;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/x6;)LTi2;
    .locals 4

    .line 28
    :try_start_0
    invoke-virtual {p0}, Lcom/ironsource/A;->g()Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<*>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterAdFullScreenInterface;

    invoke-virtual {p0}, Lcom/ironsource/A;->n()Lcom/ironsource/B;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/B;->h()Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterAdFullScreenInterface;->destroyAd(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 29
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v1

    new-instance v2, LaB2;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v0, p0}, LaB2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    .line 30
    :goto_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final a(Lcom/ironsource/x6;Landroid/app/Activity;LYE1;)LTi2;
    .locals 3

    .line 7
    :try_start_0
    invoke-virtual {p0}, Lcom/ironsource/A;->g()Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object v0

    instance-of v0, v0, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterAdFullScreenInterface;

    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p0}, Lcom/ironsource/A;->g()Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterAdFullScreenInterface;

    .line 9
    invoke-virtual {p0}, Lcom/ironsource/A;->i()Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;

    move-result-object v1

    .line 10
    invoke-interface {v0, v1, p1, p0}, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterAdFullScreenInterface;->showAd(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;Landroid/app/Activity;Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 11
    :cond_0
    const-string p1, "showAd - adapter not instance of AdapterAdFullScreenInterface"

    iput-object p1, p2, LYE1;->a:Ljava/lang/Object;

    .line 12
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0, p1}, Lcom/ironsource/A;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 13
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object p1

    new-instance v0, LaB2;

    invoke-direct {v0, p0, p2}, LaB2;-><init>(Lcom/ironsource/x6;LYE1;)V

    invoke-virtual {p1, v0}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 14
    :goto_0
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    new-instance v1, LiA2;

    const/16 v2, 0x11

    invoke-direct {v1, p1, p2, p0, v2}, LiA2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    .line 15
    :goto_1
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final a(Lcom/ironsource/x6;LYE1;)V
    .locals 0

    .line 16
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object p0

    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/ironsource/Gg;->g(Ljava/lang/String;)V

    return-void
.end method

.method private static final a(Ljava/lang/Throwable;LYE1;Lcom/ironsource/x6;)V
    .locals 1

    .line 17
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 18
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    const-string v0, "showAd - exception = "

    .line 19
    invoke-static {v0, p0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 20
    iput-object p0, p1, LYE1;->a:Ljava/lang/Object;

    .line 21
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p2, p0}, Lcom/ironsource/A;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 22
    invoke-virtual {p2}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object p0

    iget-object v0, p1, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/ironsource/Gg;->g(Ljava/lang/String;)V

    .line 23
    invoke-virtual {p2}, Lcom/ironsource/A;->n()Lcom/ironsource/B;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/B;->i()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object p0

    invoke-static {p0}, Lcom/ironsource/I0;->h(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result p0

    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p2, p0, p1}, Lcom/ironsource/A;->a(ILjava/lang/String;)V

    return-void
.end method

.method private static final a(Ljava/lang/Throwable;Lcom/ironsource/x6;)V
    .locals 2

    .line 31
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 32
    invoke-virtual {p0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p0

    const-string v0, "destroyAd - exception = "

    .line 33
    invoke-static {v0, p0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 34
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1, p0}, Lcom/ironsource/A;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 35
    invoke-virtual {p1}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object p1

    invoke-virtual {p1, p0}, Lcom/ironsource/Gg;->g(Ljava/lang/String;)V

    return-void
.end method

.method private static final b(Lcom/ironsource/x6;)V
    .locals 0

    .line 13
    invoke-direct {p0}, Lcom/ironsource/x6;->O()V

    return-void
.end method

.method private static final c(Lcom/ironsource/x6;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Lcom/ironsource/x6;->P()V

    return-void
.end method

.method private static final d(Lcom/ironsource/x6;)V
    .locals 0

    invoke-direct {p0}, Lcom/ironsource/x6;->R()V

    return-void
.end method

.method private static final e(Lcom/ironsource/x6;)V
    .locals 0

    invoke-direct {p0}, Lcom/ironsource/x6;->Q()V

    return-void
.end method

.method private static final f(Lcom/ironsource/x6;)V
    .locals 0

    invoke-direct {p0}, Lcom/ironsource/x6;->S()V

    return-void
.end method

.method private static final g(Lcom/ironsource/x6;)V
    .locals 0

    invoke-direct {p0}, Lcom/ironsource/x6;->T()V

    return-void
.end method


# virtual methods
.method public D()V
    .locals 3

    invoke-virtual {p0}, Lcom/ironsource/A;->g()Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object v0

    instance-of v0, v0, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterAdFullScreenInterface;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/ironsource/A;->g()Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterAdFullScreenInterface;

    invoke-virtual {p0}, Lcom/ironsource/A;->n()Lcom/ironsource/B;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/B;->h()Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;

    move-result-object v1

    invoke-static {}, Lcom/ironsource/environment/ContextProvider;->getInstance()Lcom/ironsource/environment/ContextProvider;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/environment/ContextProvider;->getActiveContext()Landroid/content/Context;

    move-result-object v2

    invoke-interface {v0, v1, v2, p0}, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterAdFullScreenInterface;->loadAd(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;Landroid/content/Context;Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;)V

    return-void

    :cond_0
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "adapter not instance of AdapterAdFullScreenInterface"

    invoke-virtual {p0, v1}, Lcom/ironsource/A;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method public final a(Landroid/app/Activity;)V
    .locals 4
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/A;->k()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "placementName = "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/A;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 3
    new-instance v0, LYE1;

    .line 4
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 5
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object v1

    invoke-virtual {p0}, Lcom/ironsource/A;->k()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, p1, v2}, Lcom/ironsource/N;->a(Landroid/app/Activity;Ljava/lang/String;)V

    .line 6
    new-instance v1, Lrl;

    const/4 v2, 0x7

    invoke-direct {v1, p0, p1, v0, v2}, Lrl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p0, v1}, Lcom/ironsource/A;->a(Lte0;)V

    return-void
.end method

.method public a(Lcom/ironsource/J;)V
    .locals 1

    const-string v0, "adInstancePresenter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-interface {p1, p0}, Lcom/ironsource/J;->a(Lcom/ironsource/x6;)V

    return-void
.end method

.method public b(ILjava/lang/String;)V
    .locals 4

    const-string v0, "errorMessage"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    .line 2
    invoke-virtual {p0}, Lcom/ironsource/A;->n()Lcom/ironsource/B;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/B;->i()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-static {v1}, Lcom/ironsource/I0;->h(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v1

    .line 3
    const-string v2, "Ad failed while shown, adapter error "

    const-string v3, ": "

    .line 4
    invoke-static {p1, v2, v3, p2}, LxM;->c(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-direct {v0, v1, p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;-><init>(ILjava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lcom/ironsource/x6;->M()Lcom/ironsource/y6;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1, p0, v0}, Lcom/ironsource/y6;->a(Lcom/ironsource/x6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    :cond_0
    return-void
.end method

.method public c()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ironsource/A;->g()Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object v0

    instance-of v0, v0, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterAdFullScreenInterface;

    if-eqz v0, :cond_0

    .line 2
    new-instance v0, LKN1;

    const/16 v1, 0x11

    invoke-direct {v0, p0, v1}, LKN1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p0, v0}, Lcom/ironsource/A;->a(Lte0;)V

    return-void

    .line 3
    :cond_0
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 4
    const-string v1, "adapter not instance of AdapterAdFullScreenInterface"

    invoke-virtual {p0, v1}, Lcom/ironsource/A;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 5
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method public onAdClosed()V
    .locals 3

    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    new-instance v1, LZA2;

    const/4 v2, 0x5

    invoke-direct {v1, p0, v2}, LZA2;-><init>(Lcom/ironsource/x6;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdEnded()V
    .locals 3

    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    new-instance v1, LZA2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LZA2;-><init>(Lcom/ironsource/x6;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdOpened()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p0, v0}, Lcom/ironsource/x6;->onAdOpened(Ljava/util/Map;)V

    return-void
.end method

.method public onAdOpened(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "extraData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1}, Lcom/ironsource/A;->onAdOpened(Ljava/util/Map;)V

    .line 3
    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object p1

    new-instance v0, LZA2;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LZA2;-><init>(Lcom/ironsource/x6;I)V

    invoke-virtual {p1, v0}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdRewarded()V
    .locals 3

    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    new-instance v1, LZA2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, LZA2;-><init>(Lcom/ironsource/x6;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdStarted()V
    .locals 3

    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    new-instance v1, LZA2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LZA2;-><init>(Lcom/ironsource/x6;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdVisible()V
    .locals 3

    invoke-virtual {p0}, Lcom/ironsource/A;->f()Lcom/ironsource/b1;

    move-result-object v0

    new-instance v1, LZA2;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, LZA2;-><init>(Lcom/ironsource/x6;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

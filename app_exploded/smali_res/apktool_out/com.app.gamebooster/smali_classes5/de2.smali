.class public final Lde2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQz0;

.field public final b:Lde2;

.field public final c:Ljava/lang/String;

.field public final d:LOl1;

.field public final e:LOl1;

.field public final f:LMl1;

.field public final g:LMl1;

.field public final h:LOl1;

.field public final i:LlX1;

.field public final j:LlX1;

.field public final k:LOl1;


# direct methods
.method public constructor <init>(LQz0;Lde2;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lde2;->a:LQz0;

    iput-object p2, p0, Lde2;->b:Lde2;

    iput-object p3, p0, Lde2;->c:Ljava/lang/String;

    invoke-virtual {p0}, Lde2;->c()Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lde2;->d:LOl1;

    new-instance p1, LYd2;

    invoke-virtual {p0}, Lde2;->c()Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0}, Lde2;->c()Ljava/lang/Object;

    move-result-object p3

    invoke-direct {p1, p2, p3}, LYd2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lde2;->e:LOl1;

    new-instance p1, LMl1;

    const-wide/16 p2, 0x0

    invoke-direct {p1, p2, p3}, LMl1;-><init>(J)V

    iput-object p1, p0, Lde2;->f:LMl1;

    new-instance p1, LMl1;

    const-wide/high16 p2, -0x8000000000000000L

    invoke-direct {p1, p2, p3}, LMl1;-><init>(J)V

    iput-object p1, p0, Lde2;->g:LMl1;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, Lde2;->h:LOl1;

    new-instance p2, LlX1;

    invoke-direct {p2}, LlX1;-><init>()V

    iput-object p2, p0, Lde2;->i:LlX1;

    new-instance p2, LlX1;

    invoke-direct {p2}, LlX1;-><init>()V

    iput-object p2, p0, Lde2;->j:LlX1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lde2;->k:LOl1;

    new-instance p1, LRd2;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LRd2;-><init>(Lde2;I)V

    invoke-static {p1}, Lje0;->t(Lte0;)LrR;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LXB;I)V
    .locals 8

    check-cast p2, LfC;

    const v0, -0x59064cff

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, p3, 0x8

    if-nez v0, :cond_0

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, p3

    goto :goto_2

    :cond_2
    move v0, p3

    :goto_2
    and-int/lit8 v1, p3, 0x30

    const/16 v2, 0x20

    if-nez v1, :cond_4

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    move v1, v2

    goto :goto_3

    :cond_3
    const/16 v1, 0x10

    :goto_3
    or-int/2addr v0, v1

    :cond_4
    and-int/lit8 v1, v0, 0x13

    const/16 v3, 0x12

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eq v1, v3, :cond_5

    move v1, v4

    goto :goto_4

    :cond_5
    move v1, v5

    :goto_4
    and-int/lit8 v3, v0, 0x1

    invoke-virtual {p2, v3, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-virtual {p0}, Lde2;->g()Z

    move-result v1

    const v3, 0x18d14d41

    if-nez v1, :cond_e

    const v1, 0x1bc78ba1

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    invoke-virtual {p0, p1}, Lde2;->k(Ljava/lang/Object;)V

    and-int/lit8 v0, v0, 0x70

    if-ne v0, v2, :cond_6

    move v1, v4

    goto :goto_5

    :cond_6
    move v1, v5

    :goto_5
    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v7, LWB;->a:LZ81;

    if-nez v1, :cond_7

    if-ne v6, v7, :cond_8

    :cond_7
    new-instance v1, LRd2;

    const/4 v6, 0x0

    invoke-direct {v1, p0, v6}, LRd2;-><init>(Lde2;I)V

    invoke-static {v1}, Lje0;->t(Lte0;)LrR;

    move-result-object v6

    invoke-virtual {p2, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast v6, Ld02;

    invoke-interface {v6}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_d

    const v1, 0x1bcdc5d4

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v7, :cond_9

    invoke-static {p2}, LGz0;->H(LXB;)LSG;

    move-result-object v1

    invoke-virtual {p2, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v1, LSG;

    invoke-virtual {p2, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-ne v0, v2, :cond_a

    goto :goto_6

    :cond_a
    move v4, v5

    :goto_6
    or-int v0, v3, v4

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_b

    if-ne v2, v7, :cond_c

    :cond_b
    new-instance v2, LUN1;

    const/4 v0, 0x7

    invoke-direct {v2, v0, v1, p0}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p2, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, p0, v2, p2}, LGz0;->d(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    :goto_7
    invoke-virtual {p2, v5}, LfC;->p(Z)V

    goto :goto_8

    :cond_d
    invoke-virtual {p2, v3}, LfC;->Y(I)V

    goto :goto_7

    :goto_8
    invoke-virtual {p2, v5}, LfC;->p(Z)V

    goto :goto_9

    :cond_e
    invoke-virtual {p2, v3}, LfC;->Y(I)V

    goto :goto_8

    :cond_f
    invoke-virtual {p2}, LfC;->R()V

    :goto_9
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_10

    new-instance v0, Lyd;

    const/16 v1, 0xa

    invoke-direct {v0, p0, p1, p3, v1}, Lyd;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_10
    return-void
.end method

.method public final b()J
    .locals 8

    iget-object v0, p0, Lde2;->i:LlX1;

    invoke-virtual {v0}, LlX1;->size()I

    move-result v1

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v1, :cond_0

    invoke-virtual {v0, v5}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LZd2;

    iget-object v6, v6, LZd2;->j:LMl1;

    invoke-virtual {v6}, LMl1;->h()J

    move-result-wide v6

    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lde2;->j:LlX1;

    invoke-virtual {v0}, LlX1;->size()I

    move-result v1

    :goto_1
    if-ge v4, v1, :cond_1

    invoke-virtual {v0, v4}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lde2;

    invoke-virtual {v5}, Lde2;->b()J

    move-result-wide v5

    invoke-static {v2, v3, v5, v6}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_1
    return-wide v2
.end method

.method public final c()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lde2;->a:LQz0;

    iget-object v0, v0, LQz0;->b:Ljava/lang/Object;

    check-cast v0, LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final d()Z
    .locals 5

    iget-object v0, p0, Lde2;->i:LlX1;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_0

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LZd2;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lde2;->j:LlX1;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v1

    move v3, v2

    :goto_1
    if-ge v3, v1, :cond_2

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lde2;

    invoke-virtual {v4}, Lde2;->d()Z

    move-result v4

    if-eqz v4, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    return v2
.end method

.method public final e()J
    .locals 2

    iget-object v0, p0, Lde2;->b:Lde2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lde2;->e()J

    move-result-wide v0

    return-wide v0

    :cond_0
    iget-object v0, p0, Lde2;->f:LMl1;

    invoke-virtual {v0}, LMl1;->h()J

    move-result-wide v0

    return-wide v0
.end method

.method public final f()LXd2;
    .locals 1

    iget-object v0, p0, Lde2;->e:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXd2;

    return-object v0
.end method

.method public final g()Z
    .locals 1

    iget-object v0, p0, Lde2;->k:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final h(JZ)V
    .locals 11

    iget-object v0, p0, Lde2;->a:LQz0;

    iget-object v1, v0, LQz0;->a:Ljava/lang/Object;

    check-cast v1, LOl1;

    iget-object v2, p0, Lde2;->g:LMl1;

    invoke-virtual {v2}, LMl1;->h()J

    move-result-wide v3

    const-wide/high16 v5, -0x8000000000000000L

    cmp-long v3, v3, v5

    if-nez v3, :cond_0

    invoke-virtual {v2, p1, p2}, LMl1;->i(J)V

    iget-object v0, v0, LQz0;->a:Ljava/lang/Object;

    check-cast v0, LOl1;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_1
    :goto_0
    iget-object v0, p0, Lde2;->h:LOl1;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lde2;->i:LlX1;

    invoke-virtual {v0}, LlX1;->size()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    move v4, v2

    :goto_1
    if-ge v4, v1, :cond_5

    invoke-virtual {v0, v4}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LZd2;

    iget-object v6, v5, LZd2;->e:LOl1;

    iget-object v7, v5, LZd2;->e:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-nez v6, :cond_3

    if-eqz p3, :cond_2

    invoke-virtual {v5}, LZd2;->b()Lj62;

    move-result-object v6

    invoke-virtual {v6}, Lj62;->d()J

    move-result-wide v8

    goto :goto_2

    :cond_2
    move-wide v8, p1

    :goto_2
    invoke-virtual {v5}, LZd2;->b()Lj62;

    move-result-object v6

    invoke-virtual {v6, v8, v9}, Lj62;->f(J)Ljava/lang/Object;

    move-result-object v6

    iget-object v10, v5, LZd2;->h:LOl1;

    invoke-virtual {v10, v6}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v5}, LZd2;->b()Lj62;

    move-result-object v6

    invoke-virtual {v6, v8, v9}, Lj62;->b(J)Lpd;

    move-result-object v6

    iput-object v6, v5, LZd2;->i:Lpd;

    invoke-virtual {v5}, LZd2;->b()Lj62;

    move-result-object v5

    invoke-interface {v5, v8, v9}, LSc;->c(J)Z

    move-result v5

    if-eqz v5, :cond_3

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v7, v5}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_3
    invoke-virtual {v7}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-nez v5, :cond_4

    move v3, v2

    :cond_4
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_5
    iget-object v0, p0, Lde2;->j:LlX1;

    invoke-virtual {v0}, LlX1;->size()I

    move-result v1

    move v4, v2

    :goto_3
    if-ge v4, v1, :cond_8

    invoke-virtual {v0, v4}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lde2;

    iget-object v6, v5, Lde2;->d:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5}, Lde2;->c()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_6

    invoke-virtual {v5, p1, p2, p3}, Lde2;->h(JZ)V

    :cond_6
    iget-object v6, v5, Lde2;->d:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5}, Lde2;->c()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    move v3, v2

    :cond_7
    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_8
    if-eqz v3, :cond_9

    invoke-virtual {p0}, Lde2;->i()V

    :cond_9
    return-void
.end method

.method public final i()V
    .locals 4

    const-wide/high16 v0, -0x8000000000000000L

    iget-object v2, p0, Lde2;->g:LMl1;

    invoke-virtual {v2, v0, v1}, LMl1;->i(J)V

    iget-object v0, p0, Lde2;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lde2;->a:LQz0;

    iget-object v2, v1, LQz0;->b:Ljava/lang/Object;

    check-cast v2, LOl1;

    invoke-virtual {v2, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lde2;->b:Lde2;

    if-nez v0, :cond_0

    iget-object v0, p0, Lde2;->f:LMl1;

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v2, v3}, LMl1;->i(J)V

    :cond_0
    iget-object v0, v1, LQz0;->a:Ljava/lang/Object;

    check-cast v0, LOl1;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lde2;->j:LlX1;

    invoke-virtual {v0}, LlX1;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-virtual {v0, v2}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lde2;

    invoke-virtual {v3}, Lde2;->i()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final j(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 5

    const-wide/high16 v0, -0x8000000000000000L

    iget-object v2, p0, Lde2;->g:LMl1;

    invoke-virtual {v2, v0, v1}, LMl1;->i(J)V

    iget-object v0, p0, Lde2;->a:LQz0;

    iget-object v1, v0, LQz0;->a:Ljava/lang/Object;

    check-cast v1, LOl1;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lde2;->g()Z

    move-result v1

    iget-object v2, p0, Lde2;->d:LOl1;

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lde2;->c()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    :cond_0
    invoke-virtual {p0}, Lde2;->c()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v0, v0, LQz0;->b:Ljava/lang/Object;

    check-cast v0, LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {v2, p2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lde2;->k:LOl1;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    new-instance v0, LYd2;

    invoke-direct {v0, p1, p2}, LYd2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, Lde2;->e:LOl1;

    invoke-virtual {p1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_2
    iget-object p1, p0, Lde2;->j:LlX1;

    invoke-virtual {p1}, LlX1;->size()I

    move-result p2

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    if-ge v1, p2, :cond_4

    invoke-virtual {p1, v1}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lde2;

    const-string v3, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lde2;->g()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v2}, Lde2;->c()Ljava/lang/Object;

    move-result-object v3

    iget-object v4, v2, Lde2;->d:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lde2;->j(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    iget-object p1, p0, Lde2;->i:LlX1;

    invoke-virtual {p1}, LlX1;->size()I

    move-result p2

    :goto_1
    if-ge v0, p2, :cond_5

    invoke-virtual {p1, v0}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LZd2;

    invoke-virtual {v1}, LZd2;->d()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_5
    return-void
.end method

.method public final k(Ljava/lang/Object;)V
    .locals 4

    iget-object v0, p0, Lde2;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    new-instance v1, LYd2;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-direct {v1, v2, p1}, LYd2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v2, p0, Lde2;->e:LOl1;

    invoke-virtual {v2, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lde2;->c()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lde2;->a:LQz0;

    iget-object v2, v2, LQz0;->b:Ljava/lang/Object;

    check-cast v2, LOl1;

    invoke-virtual {v2, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_0
    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object p1, p0, Lde2;->g:LMl1;

    invoke-virtual {p1}, LMl1;->h()J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long p1, v0, v2

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lde2;->h:LOl1;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    :goto_0
    iget-object p1, p0, Lde2;->i:LlX1;

    invoke-virtual {p1}, LlX1;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_2

    invoke-virtual {p1, v1}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LZd2;

    const/high16 v3, -0x40000000    # -2.0f

    iget-object v2, v2, LZd2;->f:LKl1;

    invoke-virtual {v2, v3}, LKl1;->i(F)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lde2;->i:LlX1;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v1

    const-string v2, "Transition animation values: "

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_0

    invoke-virtual {v0, v3}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LZd2;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", "

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-object v2
.end method

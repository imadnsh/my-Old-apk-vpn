.class public abstract Lfe2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, LOM0;->c:LOM0;

    new-instance v1, Lh92;

    const/4 v2, 0x3

    invoke-direct {v1, v2}, Lh92;-><init>(I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lfe2;->a:Ljava/lang/Object;

    return-void
.end method

.method public static final a(Lde2;LZd2;Ljava/lang/Object;Ljava/lang/Object;Lf80;LXB;I)V
    .locals 7

    check-cast p5, LfC;

    const v0, 0x33ae021d

    invoke-virtual {p5, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p6, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p5, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p6

    goto :goto_1

    :cond_1
    move v0, p6

    :goto_1
    and-int/lit8 v1, p6, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p5, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p6, 0x180

    if-nez v1, :cond_6

    and-int/lit16 v1, p6, 0x200

    if-nez v1, :cond_4

    invoke-virtual {p5, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_3

    :cond_4
    invoke-virtual {p5, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    :goto_3
    if-eqz v1, :cond_5

    const/16 v1, 0x100

    goto :goto_4

    :cond_5
    const/16 v1, 0x80

    :goto_4
    or-int/2addr v0, v1

    :cond_6
    and-int/lit16 v1, p6, 0xc00

    if-nez v1, :cond_9

    and-int/lit16 v1, p6, 0x1000

    if-nez v1, :cond_7

    invoke-virtual {p5, p3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_5

    :cond_7
    invoke-virtual {p5, p3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    :goto_5
    if-eqz v1, :cond_8

    const/16 v1, 0x800

    goto :goto_6

    :cond_8
    const/16 v1, 0x400

    :goto_6
    or-int/2addr v0, v1

    :cond_9
    and-int/lit16 v1, p6, 0x6000

    if-nez v1, :cond_c

    const v1, 0x8000

    and-int/2addr v1, p6

    if-nez v1, :cond_a

    invoke-virtual {p5, p4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_7

    :cond_a
    invoke-virtual {p5, p4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    :goto_7
    if-eqz v1, :cond_b

    const/16 v1, 0x4000

    goto :goto_8

    :cond_b
    const/16 v1, 0x2000

    :goto_8
    or-int/2addr v0, v1

    :cond_c
    and-int/lit16 v1, v0, 0x2493

    const/16 v2, 0x2492

    const/4 v3, 0x1

    if-eq v1, v2, :cond_d

    move v1, v3

    goto :goto_9

    :cond_d
    const/4 v1, 0x0

    :goto_9
    and-int/2addr v0, v3

    invoke-virtual {p5, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-virtual {p0}, Lde2;->g()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-virtual {p1, p2, p3, p4}, LZd2;->f(Ljava/lang/Object;Ljava/lang/Object;Lf80;)V

    goto :goto_a

    :cond_e
    invoke-virtual {p1, p3, p4}, LZd2;->g(Ljava/lang/Object;Lf80;)V

    goto :goto_a

    :cond_f
    invoke-virtual {p5}, LfC;->R()V

    :goto_a
    invoke-virtual {p5}, LfC;->r()LND1;

    move-result-object p5

    if-eqz p5, :cond_10

    new-instance v0, LsB;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move v6, p6

    invoke-direct/range {v0 .. v6}, LsB;-><init>(Lde2;LZd2;Ljava/lang/Object;Ljava/lang/Object;Lf80;I)V

    iput-object v0, p5, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_10
    return-void
.end method

.method public static final b(Lde2;Lnf2;Ljava/lang/String;LXB;II)LVd2;
    .locals 1

    and-int/lit8 p4, p5, 0x2

    if-eqz p4, :cond_0

    const-string p2, "DeferredAnimation"

    :cond_0
    move-object p4, p3

    check-cast p4, LfC;

    invoke-virtual {p4, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p4

    check-cast p3, LfC;

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p5

    sget-object v0, LWB;->a:LZ81;

    if-nez p4, :cond_1

    if-ne p5, v0, :cond_2

    :cond_1
    new-instance p5, LVd2;

    invoke-direct {p5, p0, p1, p2}, LVd2;-><init>(Lde2;Lnf2;Ljava/lang/String;)V

    invoke-virtual {p3, p5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2
    check-cast p5, LVd2;

    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p3, p5}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    or-int/2addr p1, p2

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p1, :cond_3

    if-ne p2, v0, :cond_4

    :cond_3
    new-instance p2, LUN1;

    const/16 p1, 0x9

    invoke-direct {p2, p1, p0, p5}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p3, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast p2, Lkotlin/jvm/functions/Function1;

    invoke-static {p5, p2, p3}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-virtual {p0}, Lde2;->g()Z

    move-result p0

    if-eqz p0, :cond_5

    iget-object p0, p5, LVd2;->b:LOl1;

    invoke-virtual {p0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LUd2;

    if-eqz p0, :cond_5

    iget-object p1, p5, LVd2;->c:Lde2;

    iget-object p2, p0, LUd2;->a:LZd2;

    iget-object p3, p0, LUd2;->c:LEI0;

    invoke-virtual {p1}, Lde2;->f()LXd2;

    move-result-object p4

    invoke-interface {p4}, LXd2;->c()Ljava/lang/Object;

    move-result-object p4

    invoke-interface {p3, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    iget-object p4, p0, LUd2;->c:LEI0;

    invoke-virtual {p1}, Lde2;->f()LXd2;

    move-result-object v0

    invoke-interface {v0}, LXd2;->a()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    iget-object p0, p0, LUd2;->b:Lkotlin/jvm/functions/Function1;

    invoke-virtual {p1}, Lde2;->f()LXd2;

    move-result-object p1

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lf80;

    invoke-virtual {p2, p3, p4, p0}, LZd2;->f(Ljava/lang/Object;Ljava/lang/Object;Lf80;)V

    :cond_5
    return-object p5
.end method

.method public static final c(Lde2;Ljava/lang/Object;Ljava/lang/Object;Lf80;Lmf2;LXB;I)LZd2;
    .locals 8

    move-object p6, p5

    check-cast p6, LfC;

    invoke-virtual {p6, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p6

    move-object v5, p5

    check-cast v5, LfC;

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object p5

    sget-object v7, LWB;->a:LZ81;

    if-nez p6, :cond_0

    if-ne p5, v7, :cond_2

    :cond_0
    invoke-static {}, LeM;->J()LOW1;

    move-result-object p5

    if-eqz p5, :cond_1

    invoke-virtual {p5}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object p6

    goto :goto_0

    :cond_1
    const/4 p6, 0x0

    :goto_0
    invoke-static {p5}, LeM;->c0(LOW1;)LOW1;

    move-result-object v1

    :try_start_0
    new-instance v0, LZd2;

    move-object v2, p4

    check-cast v2, Lnf2;

    iget-object v2, v2, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lpd;

    invoke-virtual {v2}, Lpd;->d()V

    invoke-direct {v0, p0, p1, v2, p4}, LZd2;-><init>(Lde2;Ljava/lang/Object;Lpd;Lmf2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {p5, v1, p6}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v5, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object p5, v0

    :cond_2
    move-object v1, p5

    check-cast v1, LZd2;

    const/4 v6, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-static/range {v0 .. v6}, Lfe2;->a(Lde2;LZd2;Ljava/lang/Object;Ljava/lang/Object;Lf80;LXB;I)V

    invoke-virtual {v5, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {v5, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_3

    if-ne p1, v7, :cond_4

    :cond_3
    new-instance p1, LUN1;

    const/16 p0, 0xa

    invoke-direct {p1, p0, v0, v1}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v5, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast p1, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, p1, v5}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    return-object v1

    :catchall_0
    move-exception v0

    move-object p0, v0

    invoke-static {p5, v1, p6}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p0
.end method

.method public static final d(Ljava/lang/Object;Ljava/lang/String;LXB;I)Lde2;
    .locals 4

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-ne v0, v1, :cond_0

    new-instance v0, Lde2;

    new-instance v2, LQz0;

    invoke-direct {v2, p0}, LQz0;-><init>(Ljava/lang/Object;)V

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3, p1}, Lde2;-><init>(LQz0;Lde2;Ljava/lang/String;)V

    invoke-virtual {p2, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, Lde2;

    and-int/lit8 p1, p3, 0x8

    or-int/lit8 p1, p1, 0x30

    and-int/lit8 p3, p3, 0xe

    or-int/2addr p1, p3

    invoke-virtual {v0, p0, p2, p1}, Lde2;->a(Ljava/lang/Object;LXB;I)V

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_1

    new-instance p0, LiX1;

    const/16 p1, 0x8

    invoke-direct {p0, v0, p1}, LiX1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, p0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast p0, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, p0, p2}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    return-object v0
.end method

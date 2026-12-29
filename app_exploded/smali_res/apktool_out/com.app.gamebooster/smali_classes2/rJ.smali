.class public abstract LrJ;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lu80;

.field public static final b:Lu80;

.field public static final c:Lu80;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-wide v0, Li30;->g:J

    new-instance v2, Lu80;

    invoke-direct {v2, v0, v1}, Lu80;-><init>(J)V

    sput-object v2, LrJ;->a:Lu80;

    sget-wide v0, Li30;->e:J

    new-instance v2, Lu80;

    invoke-direct {v2, v0, v1}, Lu80;-><init>(J)V

    sput-object v2, LrJ;->b:Lu80;

    sget-wide v0, Li30;->k:J

    new-instance v2, Lu80;

    invoke-direct {v2, v0, v1}, Lu80;-><init>(J)V

    sput-object v2, LrJ;->c:Lu80;

    return-void
.end method

.method public static final a(LJs2;ZLandroid/graphics/Bitmap;LXB;I)V
    .locals 7

    check-cast p3, LfC;

    const v0, -0x77040806

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    invoke-virtual {p3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x100

    goto :goto_1

    :cond_1
    const/16 v1, 0x80

    :goto_1
    or-int/2addr v0, v1

    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eq v1, v2, :cond_2

    move v1, v3

    goto :goto_2

    :cond_2
    move v1, v4

    :goto_2
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p3, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_b

    new-instance v1, LAh0;

    if-eqz p0, :cond_3

    iget-object v2, p0, LJs2;->i:Ljava/util/Map;

    if-nez v2, :cond_4

    :cond_3
    sget-object v2, Lt00;->a:Lt00;

    :cond_4
    invoke-direct {v1, v2}, LAh0;-><init>(Ljava/util/Map;)V

    if-eqz p0, :cond_6

    iget-boolean v2, p0, LJs2;->b:Z

    if-eqz v2, :cond_6

    invoke-virtual {p0}, LJs2;->a()I

    move-result v2

    if-gtz v2, :cond_7

    iget-object v2, p0, LJs2;->g:Ljava/lang/String;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v5

    const-string v6, "getInstance(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v5}, LIs2;->a(Ljava/util/Calendar;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    iget v2, p0, LJs2;->f:I

    goto :goto_3

    :cond_5
    move v2, v4

    :goto_3
    if-gtz v2, :cond_7

    invoke-virtual {p0}, LJs2;->b()Z

    move-result v2

    if-eqz v2, :cond_6

    goto :goto_4

    :cond_6
    move v3, v4

    :cond_7
    :goto_4
    if-eqz p0, :cond_8

    iget-boolean v2, p0, LJs2;->a:Z

    if-nez v2, :cond_8

    const v0, 0x39de0c9b

    invoke-virtual {p3, v0}, LfC;->Y(I)V

    invoke-static {v1, p3, v4}, LHs2;->a(LAh0;LXB;I)V

    invoke-virtual {p3, v4}, LfC;->p(Z)V

    goto :goto_5

    :cond_8
    if-eqz v3, :cond_9

    if-eqz p1, :cond_9

    const v2, 0x39de14b4

    invoke-virtual {p3, v2}, LfC;->Y(I)V

    and-int/lit8 v0, v0, 0xe

    invoke-static {p0, v1, p3, v0}, LrJ;->e(LJs2;LAh0;LXB;I)V

    invoke-virtual {p3, v4}, LfC;->p(Z)V

    goto :goto_5

    :cond_9
    if-eqz v3, :cond_a

    const v2, 0x39de1abe

    invoke-virtual {p3, v2}, LfC;->Y(I)V

    and-int/lit16 v0, v0, 0x38e

    invoke-static {p0, v1, p2, p3, v0}, LrJ;->g(LJs2;LAh0;Landroid/graphics/Bitmap;LXB;I)V

    invoke-virtual {p3, v4}, LfC;->p(Z)V

    goto :goto_5

    :cond_a
    const v0, 0x39de214e

    invoke-virtual {p3, v0}, LfC;->Y(I)V

    invoke-static {v1, p3, v4}, LrJ;->d(LAh0;LXB;I)V

    invoke-virtual {p3, v4}, LfC;->p(Z)V

    goto :goto_5

    :cond_b
    invoke-virtual {p3}, LfC;->R()V

    :goto_5
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_c

    new-instance v0, LpJ;

    invoke-direct {v0, p0, p1, p2, p4}, LpJ;-><init>(LJs2;ZLandroid/graphics/Bitmap;I)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_c
    return-void
.end method

.method public static final b(LVL;LXB;I)V
    .locals 8

    move-object v3, p1

    check-cast v3, LfC;

    const p1, 0x487906f2

    invoke-virtual {v3, p1}, LfC;->a0(I)LfC;

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    invoke-virtual {v3, p1}, LfC;->d(I)Z

    move-result p1

    const/4 v0, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    or-int/2addr p1, p2

    and-int/lit8 v1, p1, 0x3

    const/4 v2, 0x1

    const/4 v7, 0x0

    if-eq v1, v0, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    move v1, v7

    :goto_1
    and-int/2addr p1, v2

    invoke-virtual {v3, p1, v1}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_5

    const/16 p1, 0x16

    int-to-float p1, p1

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_4

    if-eq v1, v2, :cond_3

    if-ne v1, v0, :cond_2

    const v0, 0xe536d7c

    invoke-virtual {v3, v0}, LfC;->Y(I)V

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object p1

    new-instance v0, LCa;

    const v1, 0x7f080296

    invoke-direct {v0, v1}, LCa;-><init>(I)V

    invoke-static {p1, v0}, LH02;->h(Lfh0;LCa;)Lfh0;

    move-result-object v0

    sget-object v2, LGa2;->b:LwB;

    const/16 v4, 0x180

    const/4 v5, 0x2

    const/4 v1, 0x0

    invoke-static/range {v0 .. v5}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    invoke-virtual {v3, v7}, LfC;->p(Z)V

    goto :goto_2

    :cond_2
    const p0, 0xe531f48

    invoke-virtual {v3, p0}, LfC;->Y(I)V

    invoke-virtual {v3, v7}, LfC;->p(Z)V

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_3
    const v0, 0xe535577

    invoke-virtual {v3, v0}, LfC;->Y(I)V

    new-instance v0, LCa;

    const v1, 0x7f0801b3

    invoke-direct {v0, v1}, LCa;-><init>(I)V

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v1

    const/16 v5, 0x30

    const/16 v6, 0x18

    const/4 v2, 0x0

    move-object v4, v3

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    move-object v3, v4

    invoke-virtual {v3, v7}, LfC;->p(Z)V

    goto :goto_2

    :cond_4
    const v1, 0xe53234e

    invoke-virtual {v3, v1}, LfC;->Y(I)V

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v1

    new-instance v2, LEl;

    sget-object v4, LrJ;->a:Lu80;

    invoke-direct {v2, v4}, LEl;-><init>(LIz;)V

    invoke-interface {v1, v2}, Lfh0;->b(Lfh0;)Lfh0;

    move-result-object v1

    int-to-float v0, v0

    div-float v0, p1, v0

    invoke-static {v1, v0}, Lbv2;->p(Lfh0;F)Lfh0;

    move-result-object v0

    new-instance v1, LjJ;

    invoke-direct {v1, p1}, LjJ;-><init>(F)V

    const p1, -0x5db3238

    invoke-static {p1, v1, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v4, 0x180

    const/4 v5, 0x0

    sget-object v1, Lo7;->f:Lo7;

    invoke-static/range {v0 .. v5}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    invoke-virtual {v3, v7}, LfC;->p(Z)V

    goto :goto_2

    :cond_5
    invoke-virtual {v3}, LfC;->R()V

    :goto_2
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_6

    new-instance v0, Lca;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p2, v1}, Lca;-><init>(Ljava/lang/Object;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final c(IZLjava/util/List;LXB;I)V
    .locals 6

    move-object v3, p3

    check-cast v3, LfC;

    const p3, -0x193ae781

    invoke-virtual {v3, p3}, LfC;->a0(I)LfC;

    invoke-virtual {v3, p0}, LfC;->d(I)Z

    move-result p3

    if-eqz p3, :cond_0

    const/4 p3, 0x4

    goto :goto_0

    :cond_0
    const/4 p3, 0x2

    :goto_0
    or-int/2addr p3, p4

    invoke-virtual {v3, p1}, LfC;->g(Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, 0x20

    goto :goto_1

    :cond_1
    const/16 v0, 0x10

    :goto_1
    or-int/2addr p3, v0

    invoke-virtual {v3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v0, 0x100

    goto :goto_2

    :cond_2
    const/16 v0, 0x80

    :goto_2
    or-int/2addr p3, v0

    and-int/lit16 v0, p3, 0x93

    const/16 v1, 0x92

    const/4 v2, 0x0

    const/4 v4, 0x1

    if-eq v0, v1, :cond_3

    move v0, v4

    goto :goto_3

    :cond_3
    move v0, v2

    :goto_3
    and-int/2addr p3, v4

    invoke-virtual {v3, p3, v0}, LfC;->O(IZ)Z

    move-result p3

    if-eqz p3, :cond_9

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object p3

    const/4 v0, 0x7

    invoke-virtual {p3, v0}, Ljava/util/Calendar;->get(I)I

    move-result p3

    add-int/lit8 p3, p3, 0x5

    rem-int/2addr p3, v0

    sub-int v1, p0, p1

    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-static {v2, v0}, Lfk0;->w0(II)LBx0;

    move-result-object v0

    new-instance v2, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v0, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Lzx0;->a()LAx0;

    move-result-object v0

    :goto_4
    iget-boolean v4, v0, LAx0;->c:Z

    if-eqz v4, :cond_8

    invoke-virtual {v0}, LAx0;->nextInt()I

    move-result v4

    if-ge v4, p3, :cond_5

    sub-int v5, p3, v1

    if-lt v4, v5, :cond_4

    sget-object v4, LVL;->a:LVL;

    goto :goto_5

    :cond_4
    sget-object v4, LVL;->c:LVL;

    goto :goto_5

    :cond_5
    if-ne v4, p3, :cond_7

    if-eqz p1, :cond_6

    sget-object v4, LVL;->a:LVL;

    goto :goto_5

    :cond_6
    sget-object v4, LVL;->b:LVL;

    goto :goto_5

    :cond_7
    sget-object v4, LVL;->c:LVL;

    :goto_5
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_8
    sget-object p3, Ldh0;->a:Ldh0;

    invoke-static {p3}, LsC2;->v(Lfh0;)Lfh0;

    move-result-object v0

    new-instance p3, LqF;

    const/4 v1, 0x1

    invoke-direct {p3, v1, p2, v2}, LqF;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const v1, 0x4114ae9b

    invoke-static {v1, p3, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v4, 0xc00

    const/4 v5, 0x6

    const/4 v1, 0x0

    invoke-static/range {v0 .. v5}, Ls81;->f(Lfh0;ILwB;LXB;II)V

    goto :goto_6

    :cond_9
    invoke-virtual {v3}, LfC;->R()V

    :goto_6
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_a

    new-instance v0, LoJ;

    invoke-direct {v0, p1, p0, p4, p2}, LoJ;-><init>(ZIILjava/util/List;)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public static final d(LAh0;LXB;I)V
    .locals 6

    move-object v3, p1

    check-cast v3, LfC;

    const p1, -0x3fb67c1e

    invoke-virtual {v3, p1}, LfC;->a0(I)LfC;

    invoke-virtual {v3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    or-int/2addr p1, p2

    and-int/lit8 v1, p1, 0x3

    const/4 v2, 0x1

    if-eq v1, v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    and-int/2addr p1, v2

    invoke-virtual {v3, p1, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_2

    sget-object p1, Ldh0;->a:Ldh0;

    invoke-static {p1}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object v0

    new-instance p1, LqJ;

    invoke-direct {p1, p0}, LqJ;-><init>(LAh0;)V

    const v1, 0x7c039c4

    invoke-static {v1, p1, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v4, 0x180

    const/4 v5, 0x0

    sget-object v1, Lo7;->f:Lo7;

    invoke-static/range {v0 .. v5}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, LfC;->R()V

    :goto_2
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_3

    new-instance v0, LqJ;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p2, v1}, LqJ;-><init>(LAh0;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_3
    return-void
.end method

.method public static final e(LJs2;LAh0;LXB;I)V
    .locals 7

    move-object v3, p2

    check-cast v3, LfC;

    const p2, -0x4e88c469

    invoke-virtual {v3, p2}, LfC;->a0(I)LfC;

    invoke-virtual {v3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p2, 0x4

    goto :goto_0

    :cond_0
    const/4 p2, 0x2

    :goto_0
    or-int/2addr p2, p3

    invoke-virtual {v3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_1

    const/16 v0, 0x20

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    or-int/2addr p2, v0

    and-int/lit8 v0, p2, 0x13

    const/16 v2, 0x12

    const/4 v4, 0x1

    if-eq v0, v2, :cond_2

    move v0, v4

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    and-int/2addr p2, v4

    invoke-virtual {v3, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-virtual {p0}, LJs2;->b()Z

    move-result p2

    if-eqz p2, :cond_3

    const p2, 0x7f0801af

    goto :goto_3

    :cond_3
    const p2, 0x7f0801b0

    :goto_3
    sget-object v0, Ldh0;->a:Ldh0;

    invoke-static {v0}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object v0

    int-to-float v1, v1

    const/16 v2, 0x1c

    int-to-float v2, v2

    new-instance v4, Lpk1;

    invoke-static {v1}, Lqh2;->r0(F)Llk1;

    move-result-object v5

    invoke-static {v1}, Lqh2;->r0(F)Llk1;

    move-result-object v6

    invoke-static {v1}, Lqh2;->r0(F)Llk1;

    move-result-object v1

    invoke-static {v2}, Lqh2;->r0(F)Llk1;

    move-result-object v2

    invoke-direct {v4, v5, v6, v1, v2}, Lpk1;-><init>(Llk1;Llk1;Llk1;Llk1;)V

    invoke-interface {v0, v4}, Lfh0;->b(Lfh0;)Lfh0;

    move-result-object v0

    new-instance v1, LlJ;

    invoke-direct {v1, p2, p1, p0}, LlJ;-><init>(ILAh0;LJs2;)V

    const p2, 0x4058c4fb

    invoke-static {p2, v1, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v4, 0xc00

    const/4 v5, 0x2

    const/4 v1, 0x1

    invoke-static/range {v0 .. v5}, Ls81;->f(Lfh0;ILwB;LXB;II)V

    goto :goto_4

    :cond_4
    invoke-virtual {v3}, LfC;->R()V

    :goto_4
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_5

    new-instance v0, Lhq;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p1, p3, v1}, Lhq;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method

.method public static final f(Landroid/graphics/Bitmap;LXB;I)V
    .locals 7

    move-object v4, p1

    check-cast v4, LfC;

    const p1, 0x59e119f3

    invoke-virtual {v4, p1}, LfC;->a0(I)LfC;

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    or-int/2addr p1, p2

    and-int/lit8 v1, p1, 0x3

    const/4 v2, 0x1

    if-eq v1, v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    and-int/2addr p1, v2

    invoke-virtual {v4, p1, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_3

    if-nez p0, :cond_2

    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_4

    new-instance v0, LnJ;

    const/4 v1, 0x0

    invoke-direct {v0, p2, v1, p0}, LnJ;-><init>(IILandroid/graphics/Bitmap;)V

    :goto_2
    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_2
    sget-object p1, LRC;->b:LD02;

    invoke-virtual {v4, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    new-instance v0, LBo;

    invoke-direct {v0, p0}, LBo;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, p1

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v2, p1

    new-instance p1, LXs2;

    new-instance v3, LJT;

    invoke-direct {v3, v1}, LJT;-><init>(F)V

    invoke-direct {p1, v3}, LXs2;-><init>(LNT;)V

    new-instance v1, LUj0;

    new-instance v3, LJT;

    invoke-direct {v3, v2}, LJT;-><init>(F)V

    invoke-direct {v1, v3}, LUj0;-><init>(LNT;)V

    invoke-interface {p1, v1}, Lfh0;->b(Lfh0;)Lfh0;

    move-result-object v1

    const/16 v5, 0x30

    const/16 v6, 0x18

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    goto :goto_3

    :cond_3
    invoke-virtual {v4}, LfC;->R()V

    :goto_3
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_4

    new-instance v0, LnJ;

    const/4 v1, 0x1

    invoke-direct {v0, p2, v1, p0}, LnJ;-><init>(IILandroid/graphics/Bitmap;)V

    goto :goto_2

    :cond_4
    return-void
.end method

.method public static final g(LJs2;LAh0;Landroid/graphics/Bitmap;LXB;I)V
    .locals 6

    move-object v3, p3

    check-cast v3, LfC;

    const p3, 0x15b23b66

    invoke-virtual {v3, p3}, LfC;->a0(I)LfC;

    invoke-virtual {v3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    const/4 p3, 0x4

    goto :goto_0

    :cond_0
    const/4 p3, 0x2

    :goto_0
    or-int/2addr p3, p4

    invoke-virtual {v3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, 0x20

    goto :goto_1

    :cond_1
    const/16 v0, 0x10

    :goto_1
    or-int/2addr p3, v0

    invoke-virtual {v3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v0, 0x100

    goto :goto_2

    :cond_2
    const/16 v0, 0x80

    :goto_2
    or-int/2addr p3, v0

    and-int/lit16 v0, p3, 0x93

    const/16 v1, 0x92

    const/4 v2, 0x1

    if-eq v0, v1, :cond_3

    move v0, v2

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    :goto_3
    and-int/2addr p3, v2

    invoke-virtual {v3, p3, v0}, LfC;->O(IZ)Z

    move-result p3

    if-eqz p3, :cond_5

    invoke-virtual {p0}, LJs2;->b()Z

    move-result p3

    if-eqz p3, :cond_4

    const p3, 0x7f0801af

    goto :goto_4

    :cond_4
    const p3, 0x7f0801b0

    :goto_4
    sget-object v0, Ldh0;->a:Ldh0;

    invoke-static {v0}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object v0

    new-instance v1, Lyd;

    const/4 v2, 0x5

    invoke-direct {v1, p1, p3, p2, v2}, Lyd;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    const p3, -0x695a3a3c

    invoke-static {p3, v1, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v4, 0x180

    const/4 v5, 0x0

    sget-object v1, Lo7;->f:Lo7;

    invoke-static/range {v0 .. v5}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_5

    :cond_5
    invoke-virtual {v3}, LfC;->R()V

    :goto_5
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_6

    new-instance v0, Lbb;

    const/4 v2, 0x2

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    move v1, p4

    invoke-direct/range {v0 .. v5}, Lbb;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final h(LJs2;)Ljava/lang/String;
    .locals 3

    if-eqz p0, :cond_0

    iget-boolean v0, p0, LJs2;->a:Z

    if-nez v0, :cond_0

    const-string p0, "error"

    return-object p0

    :cond_0
    if-eqz p0, :cond_3

    iget-boolean v0, p0, LJs2;->b:Z

    if-eqz v0, :cond_3

    invoke-virtual {p0}, LJs2;->a()I

    move-result v0

    if-gtz v0, :cond_2

    iget-object v0, p0, LJs2;->g:Ljava/lang/String;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v1

    const-string v2, "getInstance(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LIs2;->a(Ljava/util/Calendar;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget v0, p0, LJs2;->f:I

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-gtz v0, :cond_2

    invoke-virtual {p0}, LJs2;->b()Z

    move-result p0

    if-eqz p0, :cond_3

    :cond_2
    const/4 p0, 0x0

    return-object p0

    :cond_3
    const-string p0, "empty"

    return-object p0
.end method

.method public static final i(LKZ1;)Lfh0;
    .locals 3

    sget-object v0, Ldh0;->a:Ldh0;

    invoke-static {v0}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object v0

    new-instance v1, LCa;

    const v2, 0x7f080294

    invoke-direct {v1, v2}, LCa;-><init>(I)V

    invoke-static {v0, v1}, LH02;->h(Lfh0;LCa;)Lfh0;

    move-result-object v0

    const/16 v1, 0x16

    int-to-float v1, v1

    invoke-static {v0, v1}, Lbv2;->p(Lfh0;F)Lfh0;

    move-result-object v0

    invoke-static {v0, p0}, LLV1;->m(Lfh0;LKZ1;)Lfh0;

    move-result-object p0

    return-object p0
.end method

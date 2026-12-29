.class public final LX32;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lql;
.implements LcR;
.implements LyF;


# instance fields
.field public final synthetic a:LZ32;

.field public final b:Lnu;

.field public c:Lnu;

.field public d:LNp1;

.field public final e:Lp00;

.field public final synthetic f:LZ32;


# direct methods
.method public constructor <init>(LZ32;Lnu;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX32;->f:LZ32;

    iput-object p1, p0, LX32;->a:LZ32;

    iput-object p2, p0, LX32;->b:Lnu;

    sget-object p1, LNp1;->b:LNp1;

    iput-object p1, p0, LX32;->d:LNp1;

    sget-object p1, Lp00;->a:Lp00;

    iput-object p1, p0, LX32;->e:Lp00;

    return-void
.end method


# virtual methods
.method public final G(F)I
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-interface {v0, p1}, LcR;->G(F)I

    move-result p1

    return p1
.end method

.method public final I(J)F
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-interface {v0, p1, p2}, LcR;->I(J)F

    move-result p1

    return p1
.end method

.method public final X(I)F
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-interface {v0, p1}, LcR;->X(I)F

    move-result p1

    return p1
.end method

.method public final Y(F)F
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-virtual {v0}, LZ32;->getDensity()F

    move-result v0

    div-float/2addr p1, v0

    return p1
.end method

.method public final c(LNp1;Lkm;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    iput-object p1, p0, LX32;->d:LNp1;

    iput-object v0, p0, LX32;->c:Lnu;

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    return-object p1
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-virtual {v0}, LZ32;->d0()F

    move-result v0

    return v0
.end method

.method public final f0(F)F
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-virtual {v0}, LZ32;->getDensity()F

    move-result v0

    mul-float/2addr v0, p1

    return v0
.end method

.method public final getContext()LHG;
    .locals 1

    iget-object v0, p0, LX32;->e:Lp00;

    return-object v0
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-virtual {v0}, LZ32;->getDensity()F

    move-result v0

    return v0
.end method

.method public final h(F)J
    .locals 2

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-interface {v0, p1}, LcR;->h(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final i(J)J
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-interface {v0, p1, p2}, LcR;->i(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final k()J
    .locals 10

    iget-object v0, p0, LX32;->f:LZ32;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->B:LBn2;

    invoke-interface {v1}, LBn2;->d()J

    move-result-wide v1

    invoke-interface {v0, v1, v2}, LcR;->m0(J)J

    move-result-wide v1

    iget-wide v3, v0, LZ32;->k:J

    const/16 v0, 0x20

    shr-long v5, v1, v0

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    shr-long v6, v3, v0

    long-to-int v6, v6

    int-to-float v6, v6

    sub-float/2addr v5, v6

    const/4 v6, 0x0

    invoke-static {v6, v5}, Ljava/lang/Math;->max(FF)F

    move-result v5

    const/high16 v7, 0x40000000    # 2.0f

    div-float/2addr v5, v7

    const-wide v8, 0xffffffffL

    and-long/2addr v1, v8

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    and-long v2, v3, v8

    long-to-int v2, v2

    int-to-float v2, v2

    sub-float/2addr v1, v2

    invoke-static {v6, v1}, Ljava/lang/Math;->max(FF)F

    move-result v1

    div-float/2addr v1, v7

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v4, v1

    shl-long v0, v2, v0

    and-long v2, v4, v8

    or-long/2addr v0, v2

    return-wide v0
.end method

.method public final m()LBn2;
    .locals 1

    iget-object v0, p0, LX32;->f:LZ32;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->B:LBn2;

    return-object v0
.end method

.method public final m0(J)J
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-interface {v0, p1, p2}, LcR;->m0(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final n(J)F
    .locals 1

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-interface {v0, p1, p2}, LcR;->n(J)F

    move-result p1

    return p1
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LX32;->f:LZ32;

    iget-object v1, v0, LZ32;->h:LX31;

    monitor-enter v1

    :try_start_0
    iget-object v0, v0, LZ32;->g:LX31;

    invoke-virtual {v0, p0}, LX31;->k(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    iget-object v0, p0, LX32;->b:Lnu;

    invoke-virtual {v0, p1}, Lnu;->resumeWith(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final t(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p4, LU32;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LU32;

    iget v1, v0, LU32;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LU32;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LU32;

    invoke-direct {v0, p0, p4}, LU32;-><init>(LX32;LAF;)V

    :goto_0
    iget-object p4, v0, LU32;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LU32;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LU32;->f:LzZ1;

    :try_start_0
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    const-wide/16 v4, 0x0

    cmp-long p4, p1, v4

    if-gtz p4, :cond_3

    iget-object p4, p0, LX32;->c:Lnu;

    if-eqz p4, :cond_3

    new-instance v2, Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException;

    invoke-direct {v2, p1, p2}, Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException;-><init>(J)V

    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    invoke-virtual {p4, v2}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_3
    iget-object p4, p0, LX32;->f:LZ32;

    invoke-virtual {p4}, Lg11;->getCoroutineScope()LSG;

    move-result-object p4

    new-instance v2, LV32;

    const/4 v4, 0x0

    invoke-direct {v2, p1, p2, p0, v4}, LV32;-><init>(JLX32;LyF;)V

    const/4 p1, 0x3

    invoke-static {p4, v4, v4, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    :try_start_1
    iput-object p1, v0, LU32;->f:LzZ1;

    iput v3, v0, LU32;->i:I

    invoke-interface {p3, p0, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p4, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    sget-object p2, Landroidx/compose/ui/input/pointer/CancelTimeoutCancellationException;->a:Landroidx/compose/ui/input/pointer/CancelTimeoutCancellationException;

    invoke-interface {p1, p2}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    return-object p4

    :goto_2
    sget-object p3, Landroidx/compose/ui/input/pointer/CancelTimeoutCancellationException;->a:Landroidx/compose/ui/input/pointer/CancelTimeoutCancellationException;

    invoke-interface {p1, p3}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    throw p2
.end method

.method public final u(F)J
    .locals 2

    iget-object v0, p0, LX32;->a:LZ32;

    invoke-interface {v0, p1}, LcR;->u(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final v(JLkotlin/jvm/functions/Function2;Lkm;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p4, LW32;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LW32;

    iget v1, v0, LW32;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LW32;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LW32;

    invoke-direct {v0, p0, p4}, LW32;-><init>(LX32;Lkm;)V

    :goto_0
    iget-object p4, v0, LW32;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LW32;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    :try_start_0
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iput v3, v0, LW32;->h:I

    invoke-virtual {p0, p1, p2, p3, v0}, LX32;->t(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    return-object p1

    :catch_0
    const/4 p1, 0x0

    return-object p1
.end method

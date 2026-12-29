.class public final LZ32;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LYp1;
.implements LcR;
.implements LXp1;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:LP32;

.field public d:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

.field public e:LzZ1;

.field public f:LLp1;

.field public final g:LX31;

.field public final h:LX31;

.field public final i:LX31;

.field public j:LLp1;

.field public k:J


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, LZ32;->a:Ljava/lang/Object;

    iput-object p2, p0, LZ32;->b:Ljava/lang/Object;

    iput-object p3, p0, LZ32;->d:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    sget-object p1, LS32;->a:LLp1;

    iput-object p1, p0, LZ32;->f:LLp1;

    new-instance p1, LX31;

    const/16 p2, 0x10

    new-array p3, p2, [LX32;

    invoke-direct {p1, p3}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, LZ32;->g:LX31;

    iput-object p1, p0, LZ32;->h:LX31;

    new-instance p1, LX31;

    new-array p2, p2, [LX32;

    invoke-direct {p1, p2}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, LZ32;->i:LX31;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, LZ32;->k:J

    return-void
.end method


# virtual methods
.method public final V()V
    .locals 24

    move-object/from16 v0, p0

    iget-object v1, v0, LZ32;->j:LLp1;

    if-nez v1, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object v1, v1, LLp1;->a:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_3

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LUp1;

    iget-boolean v5, v5, LUp1;->d:Z

    if-eqz v5, :cond_2

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    move-object v4, v1

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    :goto_1
    if-ge v3, v4, :cond_1

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LUp1;

    iget-wide v7, v5, LUp1;->a:J

    iget-wide v11, v5, LUp1;->c:J

    iget-wide v9, v5, LUp1;->b:J

    iget v14, v5, LUp1;->e:F

    iget-boolean v6, v5, LUp1;->d:Z

    iget v5, v5, LUp1;->i:I

    move/from16 v19, v6

    new-instance v6, LUp1;

    const/4 v13, 0x0

    const-wide/16 v22, 0x0

    move-wide v15, v9

    move-wide/from16 v17, v11

    move/from16 v20, v19

    move/from16 v21, v5

    invoke-direct/range {v6 .. v23}, LUp1;-><init>(JJJZFJJZZIJ)V

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    new-instance v1, LLp1;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, LLp1;-><init>(Ljava/util/List;LiV1;)V

    iput-object v1, v0, LZ32;->f:LLp1;

    sget-object v2, LNp1;->a:LNp1;

    invoke-virtual {v0, v1, v2}, LZ32;->s0(LLp1;LNp1;)V

    sget-object v2, LNp1;->b:LNp1;

    invoke-virtual {v0, v1, v2}, LZ32;->s0(LLp1;LNp1;)V

    sget-object v2, LNp1;->c:LNp1;

    invoke-virtual {v0, v1, v2}, LZ32;->s0(LLp1;LNp1;)V

    iput-object v3, v0, LZ32;->j:LLp1;

    return-void

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    :goto_2
    return-void
.end method

.method public final d0()F
    .locals 1

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-interface {v0}, LcR;->d0()F

    move-result v0

    return v0
.end method

.method public final getDensity()F
    .locals 1

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    return v0
.end method

.method public final m(LLp1;LNp1;J)V
    .locals 3

    iput-wide p3, p0, LZ32;->k:J

    sget-object p3, LNp1;->a:LNp1;

    if-ne p2, p3, :cond_0

    iput-object p1, p0, LZ32;->f:LLp1;

    :cond_0
    iget-object p3, p0, LZ32;->e:LzZ1;

    const/4 p4, 0x0

    if-nez p3, :cond_1

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object p3

    sget-object v0, LVG;->d:LVG;

    new-instance v1, LY32;

    invoke-direct {v1, p0, p4}, LY32;-><init>(LZ32;LyF;)V

    const/4 v2, 0x1

    invoke-static {p3, p4, v0, v1, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p3

    iput-object p3, p0, LZ32;->e:LzZ1;

    :cond_1
    invoke-virtual {p0, p1, p2}, LZ32;->s0(LLp1;LNp1;)V

    iget-object p2, p1, LLp1;->a:Ljava/lang/Object;

    move-object p3, p2

    check-cast p3, Ljava/util/Collection;

    invoke-interface {p3}, Ljava/util/Collection;->size()I

    move-result p3

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p3, :cond_3

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUp1;

    invoke-static {v1}, LpY0;->i(LUp1;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    move-object p1, p4

    :goto_1
    iput-object p1, p0, LZ32;->j:LLp1;

    return-void
.end method

.method public final n0()V
    .locals 0

    invoke-virtual {p0}, LZ32;->t0()V

    return-void
.end method

.method public final onDensityChange()V
    .locals 0

    invoke-virtual {p0}, LZ32;->t0()V

    return-void
.end method

.method public final onDetach()V
    .locals 0

    invoke-virtual {p0}, LZ32;->t0()V

    invoke-super {p0}, Lg11;->onDetach()V

    return-void
.end method

.method public final r0(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;
    .locals 4

    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    new-instance p2, LX32;

    invoke-direct {p2, p0, v0}, LX32;-><init>(LZ32;Lnu;)V

    iget-object v1, p0, LZ32;->h:LX31;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, LZ32;->g:LX31;

    invoke-virtual {v2, p2}, LX31;->b(Ljava/lang/Object;)V

    new-instance v2, LaL1;

    invoke-static {p2, p2, p1}, Lbv2;->q(LyF;LyF;Lkotlin/jvm/functions/Function2;)LyF;

    move-result-object p1

    invoke-static {p1}, Lbv2;->y(LyF;)LyF;

    move-result-object p1

    sget-object v3, LTG;->a:LTG;

    invoke-direct {v2, p1, v3}, LaL1;-><init>(LyF;LTG;)V

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v2, p1}, LaL1;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    new-instance p1, LUc1;

    const/16 v1, 0x9

    invoke-direct {p1, p2, v1}, LUc1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p1}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final s0(LLp1;LNp1;)V
    .locals 6

    iget-object v0, p0, LZ32;->h:LX31;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LZ32;->i:LX31;

    iget-object v2, p0, LZ32;->g:LX31;

    iget v3, v1, LX31;->c:I

    invoke-virtual {v1, v3, v2}, LX31;->c(ILX31;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v0

    :try_start_1
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    const/4 v2, 0x2

    if-ne v0, v2, :cond_0

    goto :goto_1

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_1
    iget-object v0, p0, LZ32;->i:LX31;

    iget v3, v0, LX31;->c:I

    sub-int/2addr v3, v2

    iget-object v0, v0, LX31;->a:[Ljava/lang/Object;

    array-length v2, v0

    if-ge v3, v2, :cond_5

    :goto_0
    if-ltz v3, :cond_5

    aget-object v2, v0, v3

    check-cast v2, LX32;

    iget-object v4, v2, LX32;->d:LNp1;

    if-ne p2, v4, :cond_2

    iget-object v4, v2, LX32;->c:Lnu;

    if-eqz v4, :cond_2

    iput-object v1, v2, LX32;->c:Lnu;

    invoke-virtual {v4, p1}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_2
    add-int/lit8 v3, v3, -0x1

    goto :goto_0

    :cond_3
    :goto_1
    iget-object v0, p0, LZ32;->i:LX31;

    iget-object v2, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v3, 0x0

    :goto_2
    if-ge v3, v0, :cond_5

    aget-object v4, v2, v3

    check-cast v4, LX32;

    iget-object v5, v4, LX32;->d:LNp1;

    if-ne p2, v5, :cond_4

    iget-object v5, v4, LX32;->c:Lnu;

    if-eqz v5, :cond_4

    iput-object v1, v4, LX32;->c:Lnu;

    invoke-virtual {v5, p1}, Lnu;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_5
    iget-object p1, p0, LZ32;->i:LX31;

    invoke-virtual {p1}, LX31;->h()V

    return-void

    :goto_3
    iget-object p2, p0, LZ32;->i:LX31;

    invoke-virtual {p2}, LX31;->h()V

    throw p1

    :catchall_1
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final t0()V
    .locals 2

    iget-object v0, p0, LZ32;->e:LzZ1;

    if-eqz v0, :cond_0

    new-instance v1, Landroidx/compose/ui/input/pointer/PointerInputResetException;

    invoke-direct {v1}, Landroidx/compose/ui/input/pointer/PointerInputResetException;-><init>()V

    invoke-virtual {v0, v1}, LnB0;->u(Ljava/util/concurrent/CancellationException;)V

    const/4 v0, 0x0

    iput-object v0, p0, LZ32;->e:LzZ1;

    :cond_0
    return-void
.end method

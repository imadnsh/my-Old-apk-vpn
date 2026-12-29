.class public final LlX0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LmX0;


# direct methods
.method public synthetic constructor <init>(LmX0;I)V
    .locals 0

    iput p2, p0, LlX0;->i:I

    iput-object p1, p0, LlX0;->j:LmX0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    iget v0, p0, LlX0;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LlX0;->j:LmX0;

    iget-object v1, v0, LmX0;->f:LyJ0;

    invoke-virtual {v1}, LyJ0;->a()Lk91;

    move-result-object v2

    iget-object v2, v2, Lk91;->q:Lk91;

    if-eqz v2, :cond_0

    iget-object v2, v2, LYT0;->l:LZT0;

    if-nez v2, :cond_1

    :cond_0
    iget-object v2, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v2

    invoke-interface {v2}, LJj1;->getPlacementScope()Ldo1;

    move-result-object v2

    :cond_1
    iget-object v3, v0, LmX0;->F:Lkotlin/jvm/functions/Function1;

    if-nez v3, :cond_2

    invoke-virtual {v1}, LyJ0;->a()Lk91;

    move-result-object v1

    iget-wide v3, v0, LmX0;->G:J

    iget v0, v0, LmX0;->H:F

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v1}, Ldo1;->a(Ldo1;Leo1;)V

    iget-wide v5, v1, Leo1;->e:J

    invoke-static {v3, v4, v5, v6}, Lyx0;->c(JJ)J

    move-result-wide v2

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v3, v0, v4}, Leo1;->q0(JFLkotlin/jvm/functions/Function1;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, LyJ0;->a()Lk91;

    move-result-object v1

    iget-wide v4, v0, LmX0;->G:J

    iget v0, v0, LmX0;->H:F

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v1}, Ldo1;->a(Ldo1;Leo1;)V

    iget-wide v6, v1, Leo1;->e:J

    invoke-static {v4, v5, v6, v7}, Lyx0;->c(JJ)J

    move-result-wide v4

    invoke-virtual {v1, v4, v5, v0, v3}, Leo1;->q0(JFLkotlin/jvm/functions/Function1;)V

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LlX0;->j:LmX0;

    iget-object v1, v0, LmX0;->f:LyJ0;

    invoke-virtual {v1}, LyJ0;->a()Lk91;

    move-result-object v1

    iget-wide v2, v0, LmX0;->A:J

    invoke-interface {v1, v2, v3}, LiX0;->P(J)Leo1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LlX0;->j:LmX0;

    iget-object v1, v0, LmX0;->f:LyJ0;

    const/4 v2, 0x0

    iput v2, v1, LyJ0;->i:I

    iget-object v3, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v3

    iget-object v4, v3, LX31;->a:[Ljava/lang/Object;

    iget v3, v3, LX31;->c:I

    move v5, v2

    :goto_1
    const v6, 0x7fffffff

    if-ge v5, v3, :cond_4

    aget-object v7, v4, v5

    check-cast v7, Landroidx/compose/ui/node/LayoutNode;

    iget-object v7, v7, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v7, v7, LyJ0;->p:LmX0;

    iget v8, v7, LmX0;->i:I

    iput v8, v7, LmX0;->h:I

    iput v6, v7, LmX0;->i:I

    iput-boolean v2, v7, LmX0;->s:Z

    iget-object v6, v7, LmX0;->l:LtJ0;

    sget-object v8, LtJ0;->b:LtJ0;

    if-ne v6, v8, :cond_3

    sget-object v6, LtJ0;->c:LtJ0;

    iput-object v6, v7, LmX0;->l:LtJ0;

    :cond_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_4
    iget-object v3, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v3

    iget-object v4, v3, LX31;->a:[Ljava/lang/Object;

    iget v3, v3, LX31;->c:I

    move v5, v2

    :goto_2
    if-ge v5, v3, :cond_5

    aget-object v7, v4, v5

    check-cast v7, Landroidx/compose/ui/node/LayoutNode;

    iget-object v7, v7, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v7, v7, LyJ0;->p:LmX0;

    iget-object v7, v7, LmX0;->w:LvJ0;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_5
    invoke-virtual {v0}, LmX0;->J()LCw0;

    move-result-object v3

    iget-boolean v3, v3, LYT0;->k:Z

    if-eqz v3, :cond_6

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    move v5, v2

    :goto_3
    if-ge v5, v4, :cond_6

    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v7}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v7

    const/4 v8, 0x1

    iput-boolean v8, v7, LYT0;->k:Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_6
    invoke-virtual {v0}, LmX0;->J()LCw0;

    move-result-object v3

    invoke-virtual {v3}, Lk91;->C0()LoX0;

    move-result-object v3

    invoke-interface {v3}, LoX0;->b()V

    invoke-virtual {v0}, LmX0;->J()LCw0;

    move-result-object v0

    iget-boolean v0, v0, LYT0;->k:Z

    if-eqz v0, :cond_7

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    move v4, v2

    :goto_4
    if-ge v4, v3, :cond_7

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v5

    iput-boolean v2, v5, LYT0;->k:Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :cond_7
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v3, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    move v4, v2

    :goto_5
    if-ge v4, v0, :cond_b

    aget-object v5, v3, v4

    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    iget-object v7, v5, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v8, v7, LyJ0;->p:LmX0;

    iget v8, v8, LmX0;->h:I

    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->x()I

    move-result v9

    if-eq v8, v9, :cond_a

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->R()V

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->E()V

    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->x()I

    move-result v8

    if-ne v8, v6, :cond_a

    iget-boolean v8, v7, LyJ0;->c:Z

    if-nez v8, :cond_8

    invoke-static {v5}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v5

    if-eqz v5, :cond_9

    :cond_8
    iget-object v5, v7, LyJ0;->q:LeU0;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5, v2}, LeU0;->u0(Z)V

    :cond_9
    iget-object v5, v7, LyJ0;->p:LmX0;

    invoke-virtual {v5}, LmX0;->v0()V

    :cond_a
    add-int/lit8 v4, v4, 0x1

    goto :goto_5

    :cond_b
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    move v3, v2

    :goto_6
    if-ge v3, v0, :cond_c

    aget-object v4, v1, v3

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v4, v4, LyJ0;->p:LmX0;

    iget-object v4, v4, LmX0;->w:LvJ0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-boolean v2, v4, LvJ0;->c:Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_6

    :cond_c
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

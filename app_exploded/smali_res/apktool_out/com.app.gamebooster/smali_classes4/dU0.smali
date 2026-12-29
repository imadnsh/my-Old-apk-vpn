.class public final LdU0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LeU0;


# direct methods
.method public synthetic constructor <init>(LeU0;I)V
    .locals 0

    iput p2, p0, LdU0;->i:I

    iput-object p1, p0, LdU0;->j:LeU0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    iget v0, p0, LdU0;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LdU0;->j:LeU0;

    iget-object v1, v0, LeU0;->f:LyJ0;

    invoke-virtual {v1}, LyJ0;->a()Lk91;

    move-result-object v1

    invoke-virtual {v1}, Lk91;->S0()LaU0;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v2, v0, LeU0;->x:J

    invoke-interface {v1, v2, v3}, LiX0;->P(J)Leo1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LdU0;->j:LeU0;

    iget-object v1, v0, LeU0;->f:LyJ0;

    iget-object v2, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v2}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    iget-boolean v2, v1, LyJ0;->c:Z

    if-nez v2, :cond_0

    invoke-virtual {v1}, LyJ0;->a()Lk91;

    move-result-object v2

    iget-object v2, v2, Lk91;->q:Lk91;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lk91;->S0()LaU0;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object v3, v2, LYT0;->l:LZT0;

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LyJ0;->a()Lk91;

    move-result-object v2

    iget-object v2, v2, Lk91;->q:Lk91;

    if-eqz v2, :cond_1

    iget-object v3, v2, LYT0;->l:LZT0;

    :cond_1
    :goto_0
    if-nez v3, :cond_2

    iget-object v2, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v2

    invoke-interface {v2}, LJj1;->getPlacementScope()Ldo1;

    move-result-object v3

    :cond_2
    invoke-virtual {v1}, LyJ0;->a()Lk91;

    move-result-object v1

    invoke-virtual {v1}, Lk91;->S0()LaU0;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v4, v0, LeU0;->n:J

    invoke-static {v3, v1, v4, v5}, Ldo1;->o(Ldo1;Leo1;J)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LdU0;->j:LeU0;

    iget-object v1, v0, LeU0;->f:LyJ0;

    const/4 v2, 0x0

    iput v2, v1, LyJ0;->h:I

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

    iget-object v7, v7, LyJ0;->q:LeU0;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget v8, v7, LeU0;->i:I

    iput v8, v7, LeU0;->h:I

    iput v6, v7, LeU0;->i:I

    iget-object v6, v7, LeU0;->j:LtJ0;

    sget-object v8, LtJ0;->b:LtJ0;

    if-ne v6, v8, :cond_3

    sget-object v6, LtJ0;->c:LtJ0;

    iput-object v6, v7, LeU0;->j:LtJ0;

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

    iget-object v7, v7, LyJ0;->q:LeU0;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v7, v7, LeU0;->q:LvJ0;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_5
    invoke-virtual {v0}, LeU0;->J()LCw0;

    move-result-object v3

    iget-object v3, v3, LCw0;->S:LBw0;

    if-eqz v3, :cond_7

    iget-boolean v3, v3, LYT0;->k:Z

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    move v7, v2

    :goto_3
    if-ge v7, v5, :cond_7

    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v8

    invoke-virtual {v8}, Lk91;->S0()LaU0;

    move-result-object v8

    if-eqz v8, :cond_6

    iput-boolean v3, v8, LYT0;->k:Z

    :cond_6
    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_7
    invoke-virtual {v0}, LeU0;->J()LCw0;

    move-result-object v3

    iget-object v3, v3, LCw0;->S:LBw0;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, LaU0;->C0()LoX0;

    move-result-object v3

    invoke-interface {v3}, LoX0;->b()V

    invoke-virtual {v0}, LeU0;->J()LCw0;

    move-result-object v0

    iget-object v0, v0, LCw0;->S:LBw0;

    if-eqz v0, :cond_9

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    move v4, v2

    :goto_4
    if-ge v4, v3, :cond_9

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v5

    invoke-virtual {v5}, Lk91;->S0()LaU0;

    move-result-object v5

    if-eqz v5, :cond_8

    iput-boolean v2, v5, LYT0;->k:Z

    :cond_8
    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :cond_9
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v3, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    move v4, v2

    :goto_5
    if-ge v4, v0, :cond_b

    aget-object v5, v3, v4

    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    iget-object v5, v5, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v5, v5, LyJ0;->q:LeU0;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    iget v7, v5, LeU0;->h:I

    iget v8, v5, LeU0;->i:I

    if-eq v7, v8, :cond_a

    if-ne v8, v6, :cond_a

    const/4 v7, 0x1

    invoke-virtual {v5, v7}, LeU0;->u0(Z)V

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

    iget-object v4, v4, LyJ0;->q:LeU0;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v4, v4, LeU0;->q:LvJ0;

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

.class public final LGJ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW12;


# instance fields
.field public final a:Lq31;

.field public final synthetic b:LHJ0;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LHJ0;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGJ0;->b:LHJ0;

    iput-object p2, p0, LGJ0;->c:Ljava/lang/Object;

    sget-object p1, LFx0;->a:[I

    new-instance p1, Lq31;

    invoke-direct {p1}, Lq31;-><init>()V

    iput-object p1, p0, LGJ0;->a:Lq31;

    return-void
.end method


# virtual methods
.method public final a(I)J
    .locals 6

    iget-object v0, p0, LGJ0;->b:LHJ0;

    iget-object v0, v0, LHJ0;->j:LO31;

    iget-object v1, p0, LGJ0;->c:Ljava/lang/Object;

    invoke-virtual {v0, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ltz p1, :cond_0

    if-lt p1, v1, :cond_1

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Index ("

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ") is out of bound of [0, "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lsw0;->d(Ljava/lang/String;)V

    :cond_1
    iget-object v1, p0, LGJ0;->a:Lq31;

    invoke-virtual {v1, p1}, Lq31;->b(I)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->z()I

    move-result v1

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->p()I

    move-result p1

    int-to-long v0, v1

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    int-to-long v2, p1

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    return-wide v0

    :cond_2
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public final b(Lor1;)V
    .locals 2

    iget-object v0, p0, LGJ0;->b:LHJ0;

    iget-object v0, v0, LHJ0;->j:LO31;

    iget-object v1, p0, LGJ0;->c:Ljava/lang/Object;

    invoke-virtual {v0, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_0

    iget-object v0, v0, LqN;->g:Ljava/lang/Object;

    check-cast v0, Lg11;

    if-eqz v0, :cond_0

    const-string v1, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"

    invoke-static {v0, v1, p1}, LGz0;->d0(LJQ;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    :cond_0
    return-void
.end method

.method public final c(IJ)V
    .locals 5

    iget-object v0, p0, LGJ0;->b:LHJ0;

    iget-object v1, v0, LHJ0;->j:LO31;

    iget-object v2, p0, LGJ0;->c:Ljava/lang/Object;

    invoke-virtual {v1, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ltz p1, :cond_0

    if-lt p1, v2, :cond_1

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Index ("

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ") is out of bound of [0, "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v2, 0x29

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lsw0;->d(Ljava/lang/String;)V

    :cond_1
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v2

    if-eqz v2, :cond_2

    const-string v2, "Pre-measure called on node that is not placed"

    invoke-static {v2}, Lsw0;->a(Ljava/lang/String;)V

    :cond_2
    iget-object v0, v0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v2, 0x1

    iput-boolean v2, v0, Landroidx/compose/ui/node/LayoutNode;->r:Z

    invoke-static {v1}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v2

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    check-cast v2, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v2, v1, p2, p3}, Landroidx/compose/ui/platform/AndroidComposeView;->s(Landroidx/compose/ui/node/LayoutNode;J)V

    const/4 p2, 0x0

    iput-boolean p2, v0, Landroidx/compose/ui/node/LayoutNode;->r:Z

    iget-object p2, p0, LGJ0;->a:Lq31;

    invoke-virtual {p2, p1}, Lq31;->a(I)Z

    :cond_3
    return-void
.end method

.method public final d()I
    .locals 2

    iget-object v0, p0, LGJ0;->b:LHJ0;

    iget-object v0, v0, LHJ0;->j:LO31;

    iget-object v1, p0, LGJ0;->c:Ljava/lang/Object;

    invoke-virtual {v0, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final dispose()V
    .locals 8

    iget-object v0, p0, LGJ0;->b:LHJ0;

    iget-object v1, v0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, LHJ0;->h()V

    iget-object v2, v0, LHJ0;->j:LO31;

    iget-object v3, p0, LGJ0;->c:Ljava/lang/Object;

    invoke-virtual {v2, v3}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    iget v5, v0, LHJ0;->o:I

    if-lez v5, :cond_0

    goto :goto_0

    :cond_0
    const-string v5, "No pre-composed items to dispose"

    invoke-static {v5}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v5

    check-cast v5, LC31;

    iget-object v5, v5, LC31;->b:Ljava/lang/Object;

    check-cast v5, LX31;

    invoke-virtual {v5, v2}, LX31;->j(Ljava/lang/Object;)I

    move-result v5

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v6

    check-cast v6, LC31;

    iget-object v6, v6, LC31;->b:Ljava/lang/Object;

    check-cast v6, LX31;

    iget v6, v6, LX31;->c:I

    iget v7, v0, LHJ0;->o:I

    sub-int/2addr v6, v7

    if-lt v5, v6, :cond_1

    goto :goto_1

    :cond_1
    const-string v6, "Item is not in pre-composed item range"

    invoke-static {v6}, Lsw0;->b(Ljava/lang/String;)V

    :goto_1
    iget v6, v0, LHJ0;->n:I

    add-int/2addr v6, v4

    iput v6, v0, LHJ0;->n:I

    iget v6, v0, LHJ0;->o:I

    add-int/lit8 v6, v6, -0x1

    iput v6, v0, LHJ0;->o:I

    iget-object v6, v0, LHJ0;->f:LO31;

    invoke-virtual {v6, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LAJ0;

    if-eqz v2, :cond_2

    invoke-static {v2}, LHJ0;->c(LAJ0;)V

    :cond_2
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v2

    check-cast v2, LC31;

    iget-object v2, v2, LC31;->b:Ljava/lang/Object;

    check-cast v2, LX31;

    iget v2, v2, LX31;->c:I

    iget v6, v0, LHJ0;->o:I

    sub-int/2addr v2, v6

    iget v6, v0, LHJ0;->n:I

    sub-int/2addr v2, v6

    invoke-virtual {v0, v5, v2}, LHJ0;->j(II)V

    invoke-virtual {v0, v2}, LHJ0;->g(I)V

    :cond_3
    iget-object v0, v0, LHJ0;->m:LX31;

    invoke-virtual {v0, v3}, LX31;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v0, 0x6

    invoke-static {v1, v4, v0}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_4
    return-void
.end method

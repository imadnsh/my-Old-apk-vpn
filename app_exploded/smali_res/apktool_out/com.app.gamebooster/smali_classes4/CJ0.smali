.class public final LCJ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ12;


# instance fields
.field public a:LbJ0;

.field public b:F

.field public c:F

.field public final synthetic d:LHJ0;


# direct methods
.method public constructor <init>(LHJ0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCJ0;->d:LHJ0;

    sget-object p1, LbJ0;->b:LbJ0;

    iput-object p1, p0, LCJ0;->a:LbJ0;

    return-void
.end method


# virtual methods
.method public final d0()F
    .locals 1

    iget v0, p0, LCJ0;->c:F

    return v0
.end method

.method public final e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;
    .locals 10

    iget-object v0, p0, LCJ0;->d:LHJ0;

    invoke-virtual {v0}, LHJ0;->h()V

    iget-object v1, v0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, v1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v2, v2, LyJ0;->d:LrJ0;

    sget-object v3, LrJ0;->a:LrJ0;

    if-eq v2, v3, :cond_1

    sget-object v4, LrJ0;->c:LrJ0;

    if-eq v2, v4, :cond_1

    sget-object v4, LrJ0;->b:LrJ0;

    if-eq v2, v4, :cond_1

    sget-object v4, LrJ0;->d:LrJ0;

    if-ne v2, v4, :cond_0

    goto :goto_0

    :cond_0
    const-string v4, "subcompose can only be used inside the measure or layout blocks"

    invoke-static {v4}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    :goto_0
    iget-object v4, v0, LHJ0;->g:LO31;

    invoke-virtual {v4, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-nez v5, :cond_5

    iget-object v5, v0, LHJ0;->j:LO31;

    invoke-virtual {v5, p1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    if-eqz v5, :cond_3

    iget-object v8, v0, LHJ0;->f:LO31;

    invoke-virtual {v8, v5}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LAJ0;

    iget v8, v0, LHJ0;->o:I

    if-lez v8, :cond_2

    goto :goto_1

    :cond_2
    const-string v8, "Check failed."

    invoke-static {v8}, Lsw0;->b(Ljava/lang/String;)V

    :goto_1
    iget v8, v0, LHJ0;->o:I

    add-int/lit8 v8, v8, -0x1

    iput v8, v0, LHJ0;->o:I

    goto :goto_2

    :cond_3
    invoke-virtual {v0, p1}, LHJ0;->m(Ljava/lang/Object;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    if-nez v5, :cond_4

    iget v5, v0, LHJ0;->d:I

    new-instance v8, Landroidx/compose/ui/node/LayoutNode;

    const/4 v9, 0x2

    invoke-direct {v8, v9}, Landroidx/compose/ui/node/LayoutNode;-><init>(I)V

    iput-boolean v7, v1, Landroidx/compose/ui/node/LayoutNode;->r:Z

    invoke-virtual {v1, v5, v8}, Landroidx/compose/ui/node/LayoutNode;->D(ILandroidx/compose/ui/node/LayoutNode;)V

    iput-boolean v6, v1, Landroidx/compose/ui/node/LayoutNode;->r:Z

    move-object v5, v8

    :cond_4
    :goto_2
    invoke-virtual {v4, p1, v5}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_5
    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v4

    iget v8, v0, LHJ0;->d:I

    invoke-static {v8, v4}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v5, :cond_7

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v1

    check-cast v1, LC31;

    iget-object v1, v1, LC31;->b:Ljava/lang/Object;

    check-cast v1, LX31;

    invoke-virtual {v1, v5}, LX31;->j(Ljava/lang/Object;)I

    move-result v1

    iget v4, v0, LHJ0;->d:I

    if-lt v1, v4, :cond_6

    goto :goto_3

    :cond_6
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v8, "Key \""

    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v8, "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item."

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lsw0;->a(Ljava/lang/String;)V

    :goto_3
    iget v4, v0, LHJ0;->d:I

    if-eq v4, v1, :cond_7

    invoke-virtual {v0, v1, v4}, LHJ0;->j(II)V

    :cond_7
    iget v1, v0, LHJ0;->d:I

    add-int/2addr v1, v7

    iput v1, v0, LHJ0;->d:I

    invoke-virtual {v0, v5, p1, v6, p2}, LHJ0;->l(Landroidx/compose/ui/node/LayoutNode;Ljava/lang/Object;ZLkotlin/jvm/functions/Function2;)V

    if-eq v2, v3, :cond_9

    sget-object p1, LrJ0;->c:LrJ0;

    if-ne v2, p1, :cond_8

    goto :goto_4

    :cond_8
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->m()Ljava/util/List;

    move-result-object p1

    return-object p1

    :cond_9
    :goto_4
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->n()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final getDensity()F
    .locals 1

    iget v0, p0, LCJ0;->b:F

    return v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, LCJ0;->a:LbJ0;

    return-object v0
.end method

.method public final j0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LoX0;
    .locals 9

    const/high16 v0, -0x1000000

    and-int v1, p1, v0

    if-nez v1, :cond_0

    and-int/2addr v0, p2

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Size("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " x "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ") is out of range. Each dimension must be between 0 and 16777215."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    new-instance v1, LBJ0;

    iget-object v7, p0, LCJ0;->d:LHJ0;

    move-object v6, p0

    move v2, p1

    move v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v8, p5

    invoke-direct/range {v1 .. v8}, LBJ0;-><init>(IILjava/util/Map;Lkotlin/jvm/functions/Function1;LCJ0;LHJ0;Lkotlin/jvm/functions/Function1;)V

    return-object v1
.end method

.method public final z()Z
    .locals 2

    iget-object v0, p0, LCJ0;->d:LHJ0;

    iget-object v0, v0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->d:LrJ0;

    sget-object v1, LrJ0;->d:LrJ0;

    if-eq v0, v1, :cond_1

    sget-object v1, LrJ0;->b:LrJ0;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.class public final Lcom/horcrux/svg/j;
.super Lcom/horcrux/svg/RenderableView;
.source "SourceFile"


# instance fields
.field public a:LCK1;

.field public b:LCK1;

.field public c:LCK1;

.field public d:LCK1;


# virtual methods
.method public final getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;
    .locals 10

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iget-object p2, p0, Lcom/horcrux/svg/j;->a:LCK1;

    invoke-virtual {p0, p2}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v0

    iget-object p2, p0, Lcom/horcrux/svg/j;->b:LCK1;

    invoke-virtual {p0, p2}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v2

    iget-object p2, p0, Lcom/horcrux/svg/j;->c:LCK1;

    invoke-virtual {p0, p2}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v4

    iget-object p2, p0, Lcom/horcrux/svg/j;->d:LCK1;

    invoke-virtual {p0, p2}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v6

    double-to-float p2, v0

    double-to-float v8, v2

    invoke-virtual {p1, p2, v8}, Landroid/graphics/Path;->moveTo(FF)V

    double-to-float p2, v4

    double-to-float v8, v6

    invoke-virtual {p1, p2, v8}, Landroid/graphics/Path;->lineTo(FF)V

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v8, Lom1;

    new-instance v9, LHp1;

    invoke-direct {v9, v0, v1, v2, v3}, LHp1;-><init>(DD)V

    filled-new-array {v9}, [LHp1;

    move-result-object v0

    const/4 v1, 0x3

    invoke-direct {v8, v1, v0}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {p2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p2, p0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v0, Lom1;

    new-instance v1, LHp1;

    invoke-direct {v1, v4, v5, v6, v7}, LHp1;-><init>(DD)V

    filled-new-array {v1}, [LHp1;

    move-result-object v1

    const/4 v2, 0x4

    invoke-direct {v0, v2, v1}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object p1
.end method

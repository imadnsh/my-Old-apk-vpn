.class public final Landroidx/compose/ui/graphics/vector/VectorPainter;
.super Lhl1;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/vector/VectorPainter;",
        "Lhl1;",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final e:LOl1;

.field public final f:LOl1;

.field public final g:LWl2;

.field public final h:LOl1;

.field public i:F

.field public j:LDz;


# direct methods
.method public constructor <init>(LKi0;)V
    .locals 3

    invoke-direct {p0}, Lhl1;-><init>()V

    new-instance v0, LoV1;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, LoV1;-><init>(J)V

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->e:LOl1;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->f:LOl1;

    new-instance v0, LWl2;

    invoke-direct {v0, p1}, LWl2;-><init>(LKi0;)V

    new-instance p1, Lma;

    const/16 v1, 0x1d

    invoke-direct {p1, p0, v1}, Lma;-><init>(Ljava/lang/Object;I)V

    iput-object p1, v0, LWl2;->f:LEI0;

    iput-object v0, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->g:LWl2;

    sget-object p1, LY81;->g:LY81;

    new-instance v0, LOl1;

    sget-object v1, LTi2;->a:LTi2;

    invoke-direct {v0, v1, p1}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object v0, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->h:LOl1;

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->i:F

    return-void
.end method


# virtual methods
.method public final a(F)V
    .locals 0

    iput p1, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->i:F

    return-void
.end method

.method public final b(LDz;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->j:LDz;

    return-void
.end method

.method public final d()J
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->e:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoV1;

    iget-wide v0, v0, LoV1;->a:J

    return-wide v0
.end method

.method public final e(LIW;)V
    .locals 10

    iget-object v0, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->j:LDz;

    iget-object v1, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->g:LWl2;

    if-nez v0, :cond_0

    iget-object v0, v1, LWl2;->g:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDz;

    :cond_0
    iget-object v2, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->f:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, LIW;->getLayoutDirection()LbJ0;

    move-result-object v2

    sget-object v3, LbJ0;->b:LbJ0;

    if-ne v2, v3, :cond_1

    invoke-interface {p1}, LIW;->k0()J

    move-result-wide v2

    invoke-interface {p1}, LIW;->h0()LHS;

    move-result-object v4

    invoke-virtual {v4}, LHS;->G()J

    move-result-wide v5

    invoke-virtual {v4}, LHS;->B()Ltu;

    move-result-object v7

    invoke-interface {v7}, Ltu;->n()V

    :try_start_0
    iget-object v7, v4, LHS;->a:Ljava/lang/Object;

    check-cast v7, LQ71;

    const/high16 v8, -0x40800000    # -1.0f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual {v7, v8, v9, v2, v3}, LQ71;->y(FFJ)V

    iget v2, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->i:F

    invoke-virtual {v1, p1, v2, v0}, LWl2;->e(LIW;FLDz;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v4}, LHS;->B()Ltu;

    move-result-object p1

    invoke-interface {p1}, Ltu;->h()V

    invoke-virtual {v4, v5, v6}, LHS;->V(J)V

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-virtual {v4}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->h()V

    invoke-virtual {v4, v5, v6}, LHS;->V(J)V

    throw p1

    :cond_1
    iget v2, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->i:F

    invoke-virtual {v1, p1, v2, v0}, LWl2;->e(LIW;FLDz;)V

    :goto_0
    iget-object p1, p0, Landroidx/compose/ui/graphics/vector/VectorPainter;->h:LOl1;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    return-void
.end method

.class public final Lmm1;
.super Lsl2;
.source "SourceFile"


# instance fields
.field public b:LRq;

.field public c:F

.field public d:Ljava/util/List;

.field public e:F

.field public f:F

.field public g:LRq;

.field public h:I

.field public i:I

.field public j:F

.field public k:F

.field public l:F

.field public m:F

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:LF12;

.field public final r:Lia;

.field public s:Lia;

.field public t:Lia;

.field public final u:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lmm1;->c:F

    sget v1, Ljm2;->a:I

    sget-object v1, Ls00;->a:Ls00;

    iput-object v1, p0, Lmm1;->d:Ljava/util/List;

    iput v0, p0, Lmm1;->e:F

    const/4 v1, 0x0

    iput v1, p0, Lmm1;->h:I

    iput v1, p0, Lmm1;->i:I

    const/high16 v1, 0x40800000    # 4.0f

    iput v1, p0, Lmm1;->j:F

    iput v0, p0, Lmm1;->l:F

    const/4 v0, 0x1

    iput-boolean v0, p0, Lmm1;->n:Z

    iput-boolean v0, p0, Lmm1;->o:Z

    invoke-static {}, Lka;->a()Lia;

    move-result-object v0

    iput-object v0, p0, Lmm1;->r:Lia;

    iput-object v0, p0, Lmm1;->s:Lia;

    sget-object v0, LOM0;->c:LOM0;

    sget-object v1, Llm1;->j:Llm1;

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, Lmm1;->u:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LIW;)V
    .locals 13

    iget-boolean v0, p0, Lmm1;->n:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lmm1;->d:Ljava/util/List;

    iget-object v1, p0, Lmm1;->r:Lia;

    invoke-static {v0, v1}, LC90;->i0(Ljava/util/List;Lkm1;)V

    invoke-virtual {p0}, Lmm1;->e()V

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lmm1;->p:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lmm1;->e()V

    :cond_1
    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lmm1;->n:Z

    iput-boolean v0, p0, Lmm1;->p:Z

    iget-object v3, p0, Lmm1;->b:LRq;

    if-eqz v3, :cond_2

    iget-object v2, p0, Lmm1;->s:Lia;

    iget v4, p0, Lmm1;->c:F

    const/4 v5, 0x0

    const/16 v6, 0x38

    move-object v1, p1

    invoke-static/range {v1 .. v6}, LIW;->c0(LIW;Lkm1;LRq;FLJW;I)V

    goto :goto_1

    :cond_2
    move-object v1, p1

    :goto_1
    iget-object v9, p0, Lmm1;->g:LRq;

    if-eqz v9, :cond_5

    iget-object p1, p0, Lmm1;->q:LF12;

    iget-boolean v2, p0, Lmm1;->o:Z

    if-nez v2, :cond_4

    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    move-object v11, p1

    goto :goto_3

    :cond_4
    :goto_2
    new-instance v3, LF12;

    iget v4, p0, Lmm1;->f:F

    iget v5, p0, Lmm1;->j:F

    iget v6, p0, Lmm1;->h:I

    iget v7, p0, Lmm1;->i:I

    const/16 v8, 0x10

    invoke-direct/range {v3 .. v8}, LF12;-><init>(FFIII)V

    iput-object v3, p0, Lmm1;->q:LF12;

    iput-boolean v0, p0, Lmm1;->o:Z

    move-object v11, v3

    :goto_3
    iget-object v8, p0, Lmm1;->s:Lia;

    iget v10, p0, Lmm1;->e:F

    const/16 v12, 0x30

    move-object v7, v1

    invoke-static/range {v7 .. v12}, LIW;->c0(LIW;Lkm1;LRq;FLJW;I)V

    :cond_5
    return-void
.end method

.method public final e()V
    .locals 8

    iget v0, p0, Lmm1;->k:F

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    iget-object v2, p0, Lmm1;->r:Lia;

    const/high16 v3, 0x3f800000    # 1.0f

    if-nez v0, :cond_0

    iget v0, p0, Lmm1;->l:F

    cmpg-float v0, v0, v3

    if-nez v0, :cond_0

    iput-object v2, p0, Lmm1;->s:Lia;

    return-void

    :cond_0
    iget-object v0, p0, Lmm1;->s:Lia;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_1

    invoke-static {}, Lka;->a()Lia;

    move-result-object v0

    iput-object v0, p0, Lmm1;->s:Lia;

    goto :goto_2

    :cond_1
    iget-object v0, p0, Lmm1;->s:Lia;

    iget-object v0, v0, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->getFillType()Landroid/graphics/Path$FillType;

    move-result-object v0

    sget-object v5, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    const/4 v6, 0x1

    if-ne v0, v5, :cond_2

    move v0, v6

    goto :goto_0

    :cond_2
    move v0, v4

    :goto_0
    iget-object v7, p0, Lmm1;->s:Lia;

    iget-object v7, v7, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {v7}, Landroid/graphics/Path;->rewind()V

    iget-object v7, p0, Lmm1;->s:Lia;

    iget-object v7, v7, Lia;->a:Landroid/graphics/Path;

    if-ne v0, v6, :cond_3

    goto :goto_1

    :cond_3
    sget-object v5, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    :goto_1
    invoke-virtual {v7, v5}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    :goto_2
    iget-object v0, p0, Lmm1;->u:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lja;

    iget-object v5, v5, Lja;->a:Landroid/graphics/PathMeasure;

    if-eqz v2, :cond_4

    iget-object v2, v2, Lia;->a:Landroid/graphics/Path;

    goto :goto_3

    :cond_4
    const/4 v2, 0x0

    :goto_3
    invoke-virtual {v5, v2, v4}, Landroid/graphics/PathMeasure;->setPath(Landroid/graphics/Path;Z)V

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lja;

    iget-object v2, v2, Lja;->a:Landroid/graphics/PathMeasure;

    invoke-virtual {v2}, Landroid/graphics/PathMeasure;->getLength()F

    move-result v2

    iget v4, p0, Lmm1;->k:F

    iget v5, p0, Lmm1;->m:F

    add-float/2addr v4, v5

    rem-float/2addr v4, v3

    mul-float/2addr v4, v2

    iget v6, p0, Lmm1;->l:F

    add-float/2addr v6, v5

    rem-float/2addr v6, v3

    mul-float/2addr v6, v2

    cmpl-float v3, v4, v6

    if-lez v3, :cond_6

    iget-object v3, p0, Lmm1;->t:Lia;

    if-eqz v3, :cond_5

    goto :goto_4

    :cond_5
    invoke-static {}, Lka;->a()Lia;

    move-result-object v3

    iput-object v3, p0, Lmm1;->t:Lia;

    :goto_4
    invoke-virtual {v3}, Lia;->g()V

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lja;

    invoke-virtual {v5, v4, v2, v3}, Lja;->a(FFLia;)Z

    iget-object v2, p0, Lmm1;->s:Lia;

    invoke-static {v2, v3}, Lkm1;->b(Lia;Lkm1;)V

    invoke-virtual {v3}, Lia;->g()V

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lja;

    invoke-virtual {v0, v1, v6, v3}, Lja;->a(FFLia;)Z

    iget-object v0, p0, Lmm1;->s:Lia;

    invoke-static {v0, v3}, Lkm1;->b(Lia;Lkm1;)V

    return-void

    :cond_6
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lja;

    iget-object v1, p0, Lmm1;->s:Lia;

    invoke-virtual {v0, v4, v6, v1}, Lja;->a(FFLia;)Z

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lmm1;->r:Lia;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

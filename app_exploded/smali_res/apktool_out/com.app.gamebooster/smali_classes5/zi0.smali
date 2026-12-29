.class public final Lzi0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lti0;


# instance fields
.field public final b:Lwu;

.field public final c:Lvu;

.field public final d:Landroid/graphics/RenderNode;

.field public e:J

.field public f:Landroid/graphics/Paint;

.field public g:Landroid/graphics/Matrix;

.field public h:Z

.field public i:F

.field public j:I

.field public k:F

.field public l:F

.field public m:F

.field public n:F

.field public o:J

.field public p:J

.field public q:F

.field public r:F

.field public s:F

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:I


# direct methods
.method public constructor <init>()V
    .locals 4

    new-instance v0, Lwu;

    invoke-direct {v0}, Lwu;-><init>()V

    new-instance v1, Lvu;

    invoke-direct {v1}, Lvu;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lzi0;->b:Lwu;

    iput-object v1, p0, Lzi0;->c:Lvu;

    invoke-static {}, Lyi0;->c()Landroid/graphics/RenderNode;

    move-result-object v0

    iput-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lzi0;->e:J

    invoke-static {v0}, Lyi0;->x(Landroid/graphics/RenderNode;)V

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lzi0;->O(Landroid/graphics/RenderNode;I)V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lzi0;->i:F

    const/4 v2, 0x3

    iput v2, p0, Lzi0;->j:I

    iput v0, p0, Lzi0;->k:F

    iput v0, p0, Lzi0;->l:F

    sget-wide v2, Lzz;->b:J

    iput-wide v2, p0, Lzi0;->o:J

    iput-wide v2, p0, Lzi0;->p:J

    const/high16 v0, 0x41000000    # 8.0f

    iput v0, p0, Lzi0;->s:F

    iput v1, p0, Lzi0;->w:I

    return-void
.end method


# virtual methods
.method public final A(F)V
    .locals 1

    iput p1, p0, Lzi0;->r:F

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lyi0;->C(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final B(Landroid/graphics/Outline;J)V
    .locals 0

    iget-object p2, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {p2, p1}, LxD;->k(Landroid/graphics/RenderNode;Landroid/graphics/Outline;)V

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lzi0;->h:Z

    invoke-virtual {p0}, Lzi0;->N()V

    return-void
.end method

.method public final C(Ltu;)V
    .locals 1

    invoke-static {p1}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object p1

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {p1, v0}, LBB1;->s(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final D(F)V
    .locals 1

    iput p1, p0, Lzi0;->l:F

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, LxD;->i(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final E(J)V
    .locals 4

    const-wide v0, 0x7fffffff7fffffffL

    and-long/2addr v0, p1

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object p1, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {p1}, Lyi0;->v(Landroid/graphics/RenderNode;)V

    return-void

    :cond_0
    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    const/16 v1, 0x20

    shr-long v1, p1, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-static {v0, v1}, Lyi0;->w(Landroid/graphics/RenderNode;F)V

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    const-wide v1, 0xffffffffL

    and-long/2addr p1, v1

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-static {v0, p1}, Lyi0;->y(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final F(F)V
    .locals 1

    iput p1, p0, Lzi0;->i:F

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, LxD;->A(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final G()F
    .locals 1

    iget v0, p0, Lzi0;->m:F

    return v0
.end method

.method public final H()F
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final I()V
    .locals 1

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lyi0;->z(Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final J()F
    .locals 1

    iget v0, p0, Lzi0;->q:F

    return v0
.end method

.method public final K(I)V
    .locals 0

    iput p1, p0, Lzi0;->w:I

    invoke-virtual {p0}, Lzi0;->P()V

    return-void
.end method

.method public final L()F
    .locals 1

    iget v0, p0, Lzi0;->n:F

    return v0
.end method

.method public final M()F
    .locals 1

    iget v0, p0, Lzi0;->l:F

    return v0
.end method

.method public final N()V
    .locals 4

    iget-boolean v0, p0, Lzi0;->t:Z

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-boolean v3, p0, Lzi0;->h:Z

    if-nez v3, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    move v3, v1

    :goto_0
    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lzi0;->h:Z

    if-eqz v0, :cond_1

    move v1, v2

    :cond_1
    iget-boolean v0, p0, Lzi0;->u:Z

    if-eq v3, v0, :cond_2

    iput-boolean v3, p0, Lzi0;->u:Z

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, v3}, Lyi0;->n(Landroid/graphics/RenderNode;Z)V

    :cond_2
    iget-boolean v0, p0, Lzi0;->v:Z

    if-eq v1, v0, :cond_3

    iput-boolean v1, p0, Lzi0;->v:Z

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, v1}, LxD;->m(Landroid/graphics/RenderNode;Z)V

    :cond_3
    return-void
.end method

.method public final O(Landroid/graphics/RenderNode;I)V
    .locals 1

    const/4 v0, 0x1

    if-ne p2, v0, :cond_0

    iget-object p2, p0, Lzi0;->f:Landroid/graphics/Paint;

    invoke-static {p1, p2}, LxD;->l(Landroid/graphics/RenderNode;Landroid/graphics/Paint;)V

    invoke-static {p1}, Lyi0;->i(Landroid/graphics/RenderNode;)V

    return-void

    :cond_0
    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    iget-object p2, p0, Lzi0;->f:Landroid/graphics/Paint;

    invoke-static {p1, p2}, Lyi0;->m(Landroid/graphics/RenderNode;Landroid/graphics/Paint;)V

    invoke-static {p1}, Lyi0;->s(Landroid/graphics/RenderNode;)V

    return-void

    :cond_1
    iget-object p2, p0, Lzi0;->f:Landroid/graphics/Paint;

    invoke-static {p1, p2}, Lyi0;->m(Landroid/graphics/RenderNode;Landroid/graphics/Paint;)V

    invoke-static {p1}, Lyi0;->i(Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final P()V
    .locals 4

    iget v0, p0, Lzi0;->w:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget v2, p0, Lzi0;->j:I

    const/4 v3, 0x3

    if-ne v2, v3, :cond_1

    iget-object v1, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-virtual {p0, v1, v0}, Lzi0;->O(Landroid/graphics/RenderNode;I)V

    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-virtual {p0, v0, v1}, Lzi0;->O(Landroid/graphics/RenderNode;I)V

    return-void
.end method

.method public final a()F
    .locals 1

    iget v0, p0, Lzi0;->i:F

    return v0
.end method

.method public final b(F)V
    .locals 1

    iput p1, p0, Lzi0;->m:F

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lyi0;->D(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final c(I)V
    .locals 1

    iput p1, p0, Lzi0;->j:I

    iget-object v0, p0, Lzi0;->f:Landroid/graphics/Paint;

    if-nez v0, :cond_0

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lzi0;->f:Landroid/graphics/Paint;

    :cond_0
    invoke-static {p1}, Luh0;->T(I)Landroid/graphics/BlendMode;

    move-result-object p1

    invoke-static {v0, p1}, Lzt2;->j(Landroid/graphics/Paint;Landroid/graphics/BlendMode;)V

    invoke-virtual {p0}, Lzi0;->P()V

    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0}, LxD;->h(Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final e()I
    .locals 1

    iget v0, p0, Lzi0;->w:I

    return v0
.end method

.method public final f()LDz;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final g(IIJ)V
    .locals 4

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    const/16 v1, 0x20

    shr-long v1, p3, v1

    long-to-int v1, v1

    add-int/2addr v1, p1

    const-wide v2, 0xffffffffL

    and-long/2addr v2, p3

    long-to-int v2, v2

    add-int/2addr v2, p2

    invoke-static {v0, p1, p2, v1, v2}, Lyi0;->l(Landroid/graphics/RenderNode;IIII)V

    invoke-static {p3, p4}, LH02;->c0(J)J

    move-result-wide p1

    iput-wide p1, p0, Lzi0;->e:J

    return-void
.end method

.method public final h()F
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final i()Z
    .locals 1

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0}, LxD;->u(Landroid/graphics/RenderNode;)Z

    move-result v0

    return v0
.end method

.method public final j()F
    .locals 1

    iget v0, p0, Lzi0;->r:F

    return v0
.end method

.method public final k()J
    .locals 2

    iget-wide v0, p0, Lzi0;->o:J

    return-wide v0
.end method

.method public final l()V
    .locals 1

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lyi0;->B(Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final m()J
    .locals 2

    iget-wide v0, p0, Lzi0;->p:J

    return-wide v0
.end method

.method public final n(J)V
    .locals 1

    iput-wide p1, p0, Lzi0;->o:J

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {p1, p2}, LyB2;->a0(J)I

    move-result p1

    invoke-static {v0, p1}, Lyi0;->k(Landroid/graphics/RenderNode;I)V

    return-void
.end method

.method public final o()V
    .locals 2

    iget-object v0, p0, Lzi0;->f:Landroid/graphics/Paint;

    if-nez v0, :cond_0

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lzi0;->f:Landroid/graphics/Paint;

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    invoke-virtual {p0}, Lzi0;->P()V

    return-void
.end method

.method public final p(F)V
    .locals 1

    iput p1, p0, Lzi0;->k:F

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, LxD;->C(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final q()F
    .locals 1

    iget v0, p0, Lzi0;->s:F

    return v0
.end method

.method public final r(Z)V
    .locals 0

    iput-boolean p1, p0, Lzi0;->t:Z

    invoke-virtual {p0}, Lzi0;->N()V

    return-void
.end method

.method public final s(LcR;LbJ0;Lri0;Lt7;)V
    .locals 5

    iget-object v0, p0, Lzi0;->c:Lvu;

    iget-object v1, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v1}, LBB1;->c(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    move-result-object v1

    :try_start_0
    iget-object v2, p0, Lzi0;->b:Lwu;

    iget-object v3, v2, Lwu;->a:Ld8;

    iget-object v4, v3, Ld8;->a:Landroid/graphics/Canvas;

    iput-object v1, v3, Ld8;->a:Landroid/graphics/Canvas;

    iget-object v1, v0, Lvu;->b:LHS;

    invoke-virtual {v1, p1}, LHS;->T(LcR;)V

    invoke-virtual {v1, p2}, LHS;->U(LbJ0;)V

    iput-object p3, v1, LHS;->b:Ljava/lang/Object;

    iget-wide p1, p0, Lzi0;->e:J

    invoke-virtual {v1, p1, p2}, LHS;->V(J)V

    invoke-virtual {v1, v3}, LHS;->S(Ltu;)V

    invoke-virtual {p4, v0}, Lt7;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v2, Lwu;->a:Ld8;

    iput-object v4, p1, Ld8;->a:Landroid/graphics/Canvas;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {p1}, LBB1;->t(Landroid/graphics/RenderNode;)V

    return-void

    :catchall_0
    move-exception p1

    iget-object p2, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {p2}, LBB1;->t(Landroid/graphics/RenderNode;)V

    throw p1
.end method

.method public final t(J)V
    .locals 1

    iput-wide p1, p0, Lzi0;->p:J

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {p1, p2}, LyB2;->a0(J)I

    move-result p1

    invoke-static {v0, p1}, Lyi0;->u(Landroid/graphics/RenderNode;I)V

    return-void
.end method

.method public final u()Landroid/graphics/Matrix;
    .locals 2

    iget-object v0, p0, Lzi0;->g:Landroid/graphics/Matrix;

    if-nez v0, :cond_0

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lzi0;->g:Landroid/graphics/Matrix;

    :cond_0
    iget-object v1, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v1, v0}, LxD;->j(Landroid/graphics/RenderNode;Landroid/graphics/Matrix;)V

    return-object v0
.end method

.method public final v(F)V
    .locals 1

    iput p1, p0, Lzi0;->s:F

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lyi0;->A(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final w(F)V
    .locals 1

    iput p1, p0, Lzi0;->q:F

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lyi0;->t(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final x()I
    .locals 1

    iget v0, p0, Lzi0;->j:I

    return v0
.end method

.method public final y()F
    .locals 1

    iget v0, p0, Lzi0;->k:F

    return v0
.end method

.method public final z(F)V
    .locals 1

    iput p1, p0, Lzi0;->n:F

    iget-object v0, p0, Lzi0;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lyi0;->j(Landroid/graphics/RenderNode;F)V

    return-void
.end method

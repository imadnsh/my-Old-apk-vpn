.class public final Lui0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LFj1;


# instance fields
.field public a:Lri0;

.field public final b:Lqi0;

.field public final c:Landroidx/compose/ui/platform/AndroidComposeView;

.field public d:Lkotlin/jvm/functions/Function2;

.field public e:Lte0;

.field public f:J

.field public g:Z

.field public final h:[F

.field public i:[F

.field public j:Z

.field public k:LcR;

.field public l:LbJ0;

.field public final m:Lvu;

.field public n:I

.field public o:J

.field public p:Lvh1;

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:Z

.field public final u:Lt7;


# direct methods
.method public constructor <init>(Lri0;Lqi0;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lte0;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lui0;->a:Lri0;

    iput-object p2, p0, Lui0;->b:Lqi0;

    iput-object p3, p0, Lui0;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iput-object p4, p0, Lui0;->d:Lkotlin/jvm/functions/Function2;

    iput-object p5, p0, Lui0;->e:Lte0;

    const p1, 0x7fffffff

    int-to-long p1, p1

    const/16 p3, 0x20

    shl-long p3, p1, p3

    const-wide v0, 0xffffffffL

    and-long/2addr p1, v0

    or-long/2addr p1, p3

    iput-wide p1, p0, Lui0;->f:J

    invoke-static {}, LVW0;->a()[F

    move-result-object p1

    iput-object p1, p0, Lui0;->h:[F

    invoke-static {}, LGa2;->b()LdR;

    move-result-object p1

    iput-object p1, p0, Lui0;->k:LcR;

    sget-object p1, LbJ0;->a:LbJ0;

    iput-object p1, p0, Lui0;->l:LbJ0;

    new-instance p1, Lvu;

    invoke-direct {p1}, Lvu;-><init>()V

    iput-object p1, p0, Lui0;->m:Lvu;

    sget-wide p1, LGd2;->b:J

    iput-wide p1, p0, Lui0;->o:J

    const/4 p1, 0x1

    iput-boolean p1, p0, Lui0;->s:Z

    new-instance p1, Lt7;

    const/16 p2, 0x18

    invoke-direct {p1, p0, p2}, Lt7;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lui0;->u:Lt7;

    return-void
.end method


# virtual methods
.method public final a()[F
    .locals 5

    iget-object v0, p0, Lui0;->i:[F

    if-nez v0, :cond_0

    invoke-static {}, LVW0;->a()[F

    move-result-object v0

    iput-object v0, p0, Lui0;->i:[F

    :cond_0
    iget-boolean v1, p0, Lui0;->r:Z

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-nez v1, :cond_1

    aget v1, v0, v2

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_3

    return-object v3

    :cond_1
    iput-boolean v2, p0, Lui0;->r:Z

    invoke-virtual {p0}, Lui0;->b()[F

    move-result-object v1

    iget-boolean v4, p0, Lui0;->s:Z

    if-eqz v4, :cond_2

    return-object v1

    :cond_2
    invoke-static {v1, v0}, LyB2;->I([F[F)Z

    move-result v1

    if-eqz v1, :cond_4

    :cond_3
    return-object v0

    :cond_4
    const/high16 v1, 0x7fc00000    # Float.NaN

    aput v1, v0, v2

    return-object v3
.end method

.method public final b()[F
    .locals 24

    move-object/from16 v0, p0

    iget-boolean v1, v0, Lui0;->q:Z

    iget-object v2, v0, Lui0;->h:[F

    if-eqz v1, :cond_2

    iget-object v1, v0, Lui0;->a:Lri0;

    iget-wide v3, v1, Lri0;->v:J

    iget-object v1, v1, Lri0;->a:Lti0;

    const-wide v5, 0x7fffffff7fffffffL

    and-long/2addr v5, v3

    const-wide v7, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v5, v5, v7

    if-nez v5, :cond_0

    iget-wide v3, v0, Lui0;->f:J

    invoke-static {v3, v4}, LH02;->c0(J)J

    move-result-wide v3

    invoke-static {v3, v4}, LyB2;->u(J)J

    move-result-wide v3

    :cond_0
    const/16 v5, 0x20

    shr-long v5, v3, v5

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    const-wide v6, 0xffffffffL

    and-long/2addr v3, v6

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-interface {v1}, Lti0;->H()F

    move-result v4

    invoke-interface {v1}, Lti0;->G()F

    move-result v6

    invoke-interface {v1}, Lti0;->J()F

    move-result v7

    invoke-interface {v1}, Lti0;->h()F

    move-result v8

    invoke-interface {v1}, Lti0;->j()F

    move-result v9

    invoke-interface {v1}, Lti0;->y()F

    move-result v10

    invoke-interface {v1}, Lti0;->M()F

    move-result v1

    float-to-double v11, v7

    const-wide v13, 0x3f91df46a2529d39L    # 0.017453292519943295

    mul-double/2addr v11, v13

    move-wide v15, v13

    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    move-result-wide v13

    double-to-float v7, v13

    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    move-result-wide v11

    double-to-float v11, v11

    neg-float v12, v7

    mul-float v13, v6, v11

    const/4 v14, 0x0

    mul-float v17, v14, v7

    sub-float v13, v13, v17

    mul-float/2addr v6, v7

    mul-float v17, v14, v11

    add-float v17, v17, v6

    move v6, v14

    move-wide/from16 v18, v15

    float-to-double v14, v8

    mul-double v14, v14, v18

    move/from16 v16, v6

    move v8, v7

    invoke-static {v14, v15}, Ljava/lang/Math;->sin(D)D

    move-result-wide v6

    double-to-float v6, v6

    invoke-static {v14, v15}, Ljava/lang/Math;->cos(D)D

    move-result-wide v14

    double-to-float v7, v14

    neg-float v14, v6

    mul-float v15, v8, v6

    mul-float/2addr v8, v7

    mul-float v20, v11, v6

    mul-float v21, v11, v7

    mul-float v22, v4, v7

    mul-float v23, v17, v6

    add-float v23, v23, v22

    neg-float v4, v4

    mul-float/2addr v4, v6

    mul-float v17, v17, v7

    add-float v17, v17, v4

    move v6, v3

    float-to-double v3, v9

    mul-double v3, v3, v18

    move-wide/from16 v18, v3

    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    double-to-float v3, v3

    move v9, v6

    move v4, v7

    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->cos(D)D

    move-result-wide v6

    double-to-float v6, v6

    neg-float v7, v3

    mul-float v18, v7, v4

    mul-float v19, v6, v15

    add-float v19, v19, v18

    mul-float/2addr v4, v6

    mul-float/2addr v15, v3

    add-float/2addr v15, v4

    mul-float v4, v3, v11

    mul-float/2addr v11, v6

    mul-float/2addr v7, v14

    mul-float v18, v6, v8

    add-float v18, v18, v7

    mul-float/2addr v6, v14

    mul-float/2addr v3, v8

    add-float/2addr v3, v6

    mul-float/2addr v15, v10

    mul-float/2addr v4, v10

    mul-float/2addr v3, v10

    mul-float v19, v19, v1

    mul-float/2addr v11, v1

    mul-float v18, v18, v1

    const/high16 v1, 0x3f800000    # 1.0f

    mul-float v20, v20, v1

    mul-float/2addr v12, v1

    mul-float v21, v21, v1

    array-length v6, v2

    const/4 v7, 0x0

    const/16 v8, 0x10

    if-ge v6, v8, :cond_1

    goto :goto_0

    :cond_1
    aput v15, v2, v7

    const/4 v6, 0x1

    aput v4, v2, v6

    const/4 v6, 0x2

    aput v3, v2, v6

    const/4 v6, 0x3

    aput v16, v2, v6

    const/4 v6, 0x4

    aput v19, v2, v6

    const/4 v6, 0x5

    aput v11, v2, v6

    const/4 v6, 0x6

    aput v18, v2, v6

    const/4 v6, 0x7

    aput v16, v2, v6

    const/16 v6, 0x8

    aput v20, v2, v6

    const/16 v6, 0x9

    aput v12, v2, v6

    const/16 v6, 0xa

    aput v21, v2, v6

    const/16 v6, 0xb

    aput v16, v2, v6

    neg-float v6, v5

    mul-float/2addr v15, v6

    mul-float v8, v9, v19

    sub-float/2addr v15, v8

    add-float v15, v15, v23

    add-float/2addr v15, v5

    const/16 v5, 0xc

    aput v15, v2, v5

    mul-float/2addr v4, v6

    mul-float v5, v9, v11

    sub-float/2addr v4, v5

    add-float/2addr v4, v13

    add-float/2addr v4, v9

    const/16 v5, 0xd

    aput v4, v2, v5

    mul-float/2addr v6, v3

    mul-float v3, v9, v18

    sub-float/2addr v6, v3

    add-float v6, v6, v17

    const/16 v3, 0xe

    aput v6, v2, v3

    const/16 v3, 0xf

    aput v1, v2, v3

    :goto_0
    iput-boolean v7, v0, Lui0;->q:Z

    invoke-static {v2}, Lje0;->B([F)Z

    move-result v1

    iput-boolean v1, v0, Lui0;->s:Z

    :cond_2
    return-object v2
.end method

.method public final c(JZ)J
    .locals 1

    if-eqz p3, :cond_0

    invoke-virtual {p0}, Lui0;->a()[F

    move-result-object p3

    if-nez p3, :cond_1

    const-wide p1, 0x7f8000007f800000L    # 1.404448428688076E306

    return-wide p1

    :cond_0
    invoke-virtual {p0}, Lui0;->b()[F

    move-result-object p3

    :cond_1
    iget-boolean v0, p0, Lui0;->s:Z

    if-eqz v0, :cond_2

    return-wide p1

    :cond_2
    invoke-static {p1, p2, p3}, LVW0;->b(J[F)J

    move-result-wide p1

    return-wide p1
.end method

.method public final d(J)V
    .locals 7

    iget-object v0, p0, Lui0;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iget-boolean v1, v0, Landroidx/compose/ui/platform/AndroidComposeView;->l:Z

    if-eqz v1, :cond_0

    const/high16 v1, -0x3f800000    # -4.0f

    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->K(F)V

    :cond_0
    iget-object v1, p0, Lui0;->a:Lri0;

    iget-wide v2, v1, Lri0;->t:J

    invoke-static {v2, v3, p1, p2}, Lyx0;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_1

    iput-wide p1, v1, Lri0;->t:J

    iget-wide v2, v1, Lri0;->u:J

    iget-object v1, v1, Lri0;->a:Lti0;

    const/16 v4, 0x20

    shr-long v4, p1, v4

    long-to-int v4, v4

    const-wide v5, 0xffffffffL

    and-long/2addr p1, v5

    long-to-int p1, p1

    invoke-interface {v1, v4, p1, v2, v3}, Lti0;->g(IIJ)V

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-interface {p1, v0, v0}, Landroid/view/ViewParent;->onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V

    :cond_2
    return-void
.end method

.method public final e(J)V
    .locals 2

    iget-wide v0, p0, Lui0;->f:J

    invoke-static {p1, p2, v0, v1}, LGx0;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lui0;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iget-boolean v1, v0, Landroidx/compose/ui/platform/AndroidComposeView;->l:Z

    if-eqz v1, :cond_0

    const/high16 v1, -0x3f800000    # -4.0f

    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->K(F)V

    :cond_0
    iput-wide p1, p0, Lui0;->f:J

    iget-boolean p1, p0, Lui0;->j:Z

    if-nez p1, :cond_1

    iget-boolean p1, p0, Lui0;->g:Z

    if-nez p1, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    iget-boolean p1, p0, Lui0;->j:Z

    const/4 p2, 0x1

    if-eq p2, p1, :cond_1

    iput-boolean p2, p0, Lui0;->j:Z

    invoke-virtual {v0, p0, p2}, Landroidx/compose/ui/platform/AndroidComposeView;->u(LFj1;Z)V

    :cond_1
    return-void
.end method

.method public final f()V
    .locals 13

    iget-boolean v0, p0, Lui0;->j:Z

    if-eqz v0, :cond_2

    iget-wide v0, p0, Lui0;->o:J

    sget-wide v2, LGd2;->b:J

    invoke-static {v0, v1, v2, v3}, LGd2;->a(JJ)Z

    move-result v0

    const-wide v1, 0xffffffffL

    const/16 v3, 0x20

    if-nez v0, :cond_0

    iget-object v0, p0, Lui0;->a:Lri0;

    iget-wide v4, v0, Lri0;->u:J

    iget-wide v6, p0, Lui0;->f:J

    invoke-static {v4, v5, v6, v7}, LGx0;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lui0;->a:Lri0;

    iget-wide v4, p0, Lui0;->o:J

    invoke-static {v4, v5}, LGd2;->b(J)F

    move-result v4

    iget-wide v5, p0, Lui0;->f:J

    shr-long/2addr v5, v3

    long-to-int v5, v5

    int-to-float v5, v5

    mul-float/2addr v4, v5

    iget-wide v5, p0, Lui0;->o:J

    invoke-static {v5, v6}, LGd2;->c(J)F

    move-result v5

    iget-wide v6, p0, Lui0;->f:J

    and-long/2addr v6, v1

    long-to-int v6, v6

    int-to-float v6, v6

    mul-float/2addr v5, v6

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v6, v4

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v4, v4

    shl-long/2addr v6, v3

    and-long/2addr v4, v1

    or-long/2addr v4, v6

    iget-wide v6, v0, Lri0;->v:J

    invoke-static {v6, v7, v4, v5}, Lsd1;->b(JJ)Z

    move-result v6

    if-nez v6, :cond_0

    iput-wide v4, v0, Lri0;->v:J

    iget-object v0, v0, Lri0;->a:Lti0;

    invoke-interface {v0, v4, v5}, Lti0;->E(J)V

    :cond_0
    iget-object v0, p0, Lui0;->a:Lri0;

    iget-object v4, p0, Lui0;->k:LcR;

    iget-object v5, p0, Lui0;->l:LbJ0;

    iget-wide v6, p0, Lui0;->f:J

    iget-wide v8, v0, Lri0;->u:J

    iget-object v10, v0, Lri0;->a:Lti0;

    invoke-static {v8, v9, v6, v7}, LGx0;->a(JJ)Z

    move-result v8

    if-nez v8, :cond_1

    iput-wide v6, v0, Lri0;->u:J

    iget-wide v8, v0, Lri0;->t:J

    shr-long v11, v8, v3

    long-to-int v3, v11

    and-long/2addr v1, v8

    long-to-int v1, v1

    invoke-interface {v10, v3, v1, v6, v7}, Lti0;->g(IIJ)V

    iget-wide v1, v0, Lri0;->i:J

    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v1, v1, v6

    if-nez v1, :cond_1

    const/4 v1, 0x1

    iput-boolean v1, v0, Lri0;->g:Z

    invoke-virtual {v0}, Lri0;->a()V

    :cond_1
    iput-object v4, v0, Lri0;->b:LcR;

    iput-object v5, v0, Lri0;->c:LbJ0;

    iget-object v1, p0, Lui0;->u:Lt7;

    iput-object v1, v0, Lri0;->d:LEI0;

    iget-object v1, v0, Lri0;->e:Lt7;

    invoke-interface {v10, v4, v5, v0, v1}, Lti0;->s(LcR;LbJ0;Lri0;Lt7;)V

    iget-boolean v0, p0, Lui0;->j:Z

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lui0;->j:Z

    iget-object v1, p0, Lui0;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1, p0, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->u(LFj1;Z)V

    :cond_2
    return-void
.end method

.method public final invalidate()V
    .locals 3

    iget-boolean v0, p0, Lui0;->j:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lui0;->g:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lui0;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    iget-boolean v1, p0, Lui0;->j:Z

    const/4 v2, 0x1

    if-eq v2, v1, :cond_0

    iput-boolean v2, p0, Lui0;->j:Z

    invoke-virtual {v0, p0, v2}, Landroidx/compose/ui/platform/AndroidComposeView;->u(LFj1;Z)V

    :cond_0
    return-void
.end method

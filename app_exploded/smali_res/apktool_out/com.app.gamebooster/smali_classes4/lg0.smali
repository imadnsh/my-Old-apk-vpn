.class public final Llg0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final o:Landroid/graphics/PointF;

.field public static final p:[F

.field public static final q:Landroid/graphics/Matrix;

.field public static final r:[F

.field public static final s:Lza;


# instance fields
.field public final a:LPw1;

.field public final b:LMw1;

.field public final c:Landroid/view/ViewGroup;

.field public d:F

.field public final e:Ljava/util/ArrayList;

.field public final f:Ljava/util/ArrayList;

.field public final g:Ljava/util/ArrayDeque;

.field public final h:Ljava/util/ArrayList;

.field public final i:Landroid/util/SparseArray;

.field public final j:Ljava/util/HashSet;

.field public k:Z

.field public l:I

.field public m:Z

.field public n:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroid/graphics/PointF;

    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    sput-object v0, Llg0;->o:Landroid/graphics/PointF;

    const/4 v0, 0x2

    new-array v1, v0, [F

    sput-object v1, Llg0;->p:[F

    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    sput-object v1, Llg0;->q:Landroid/graphics/Matrix;

    new-array v0, v0, [F

    sput-object v0, Llg0;->r:[F

    new-instance v0, Lza;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, Lza;-><init>(I)V

    sput-object v0, Llg0;->s:Lza;

    return-void
.end method

.method public constructor <init>(LPw1;LMw1;Ltd1;Landroid/view/ViewGroup;)V
    .locals 0

    const-string p3, "handlerRegistry"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llg0;->a:LPw1;

    iput-object p2, p0, Llg0;->b:LMw1;

    iput-object p4, p0, Llg0;->c:Landroid/view/ViewGroup;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Llg0;->e:Ljava/util/ArrayList;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Llg0;->f:Ljava/util/ArrayList;

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Llg0;->g:Ljava/util/ArrayDeque;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Llg0;->h:Ljava/util/ArrayList;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Llg0;->i:Landroid/util/SparseArray;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Llg0;->j:Ljava/util/HashSet;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Llg0;->f:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljg0;

    iget-boolean v3, v2, Ljg0;->G:Z

    if-nez v3, :cond_0

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget v2, v2, Ljg0;->d:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v3, p0, Llg0;->j:Ljava/util/HashSet;

    invoke-virtual {v3, v2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final b()V
    .locals 7

    iget-object v0, p0, Llg0;->e:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->H0(Ljava/util/List;)LHI1;

    move-result-object v1

    invoke-virtual {v1}, LHI1;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    move-object v2, v1

    check-cast v2, LGI1;

    iget-object v2, v2, LGI1;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/ListIterator;

    invoke-interface {v2}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljg0;

    iget v3, v2, Ljg0;->f:I

    invoke-static {v3}, LwN;->k(I)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-boolean v3, v2, Ljg0;->G:Z

    if-nez v3, :cond_0

    const/4 v3, 0x0

    iput-object v3, v2, Ljg0;->e:Landroid/view/View;

    iput-object v3, v2, Ljg0;->z:Llg0;

    iget-object v5, v2, Ljg0;->a:[I

    const/4 v6, -0x1

    invoke-static {v5, v6}, Ljava/util/Arrays;->fill([II)V

    iput v4, v2, Ljg0;->b:I

    iput v4, v2, Ljg0;->n:I

    iget-object v5, v2, Ljg0;->o:[Lig0;

    array-length v6, v5

    invoke-static {v4, v6, v3, v5}, Lli;->q0(IILjava/lang/Object;[Ljava/lang/Object;)V

    iput v4, v2, Ljg0;->m:I

    invoke-virtual {v2}, Ljg0;->y()V

    iput-boolean v4, v2, Ljg0;->F:Z

    iput-boolean v4, v2, Ljg0;->G:Z

    const v3, 0x7fffffff

    iput v3, v2, Ljg0;->E:I

    goto :goto_0

    :cond_1
    new-instance v1, LEb;

    const/16 v2, 0x1b

    invoke-direct {v1, v2}, LEb;-><init>(I)V

    invoke-static {v0, v1}, Lyz;->A0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    iput-boolean v4, p0, Llg0;->m:Z

    return-void
.end method

.method public final c(Landroid/view/View;Ljava/util/List;[F)Z
    .locals 10

    invoke-virtual {p0, p1}, Llg0;->i(Landroid/view/View;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-static {p1}, Ltd1;->g(Landroid/view/View;)LPp1;

    move-result-object v0

    sget-object v2, LPp1;->a:LPp1;

    if-ne v0, v2, :cond_1

    goto/16 :goto_4

    :cond_1
    instance-of v2, p1, Landroid/view/ViewGroup;

    const/4 v3, 0x1

    if-eqz v2, :cond_4

    sget-object v2, LPp1;->c:LPp1;

    if-eq v0, v2, :cond_4

    move-object v2, p1

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    sub-int/2addr v4, v3

    move v5, v1

    :goto_0
    const/4 v6, -0x1

    if-ge v6, v4, :cond_5

    invoke-virtual {v2, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v7

    if-nez v7, :cond_3

    invoke-virtual {v6}, Landroid/view/View;->getAlpha()F

    move-result v7

    iget v8, p0, Llg0;->d:F

    cmpl-float v7, v7, v8

    if-ltz v7, :cond_3

    aget v7, p3, v1

    aget v8, p3, v3

    sget-object v9, Llg0;->o:Landroid/graphics/PointF;

    invoke-static {v7, v8, v2, v6, v9}, LwN;->n(FFLandroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/PointF;)V

    invoke-virtual {p0, v6}, Llg0;->f(Landroid/view/View;)Z

    move-result v7

    if-eqz v7, :cond_2

    iget v7, v9, Landroid/graphics/PointF;->x:F

    iget v8, v9, Landroid/graphics/PointF;->y:F

    invoke-static {v6, v7, v8}, LwN;->M(Landroid/view/View;FF)Z

    move-result v7

    if-nez v7, :cond_2

    goto :goto_1

    :cond_2
    aget v5, p3, v1

    aget v7, p3, v3

    iget v8, v9, Landroid/graphics/PointF;->x:F

    aput v8, p3, v1

    iget v8, v9, Landroid/graphics/PointF;->y:F

    aput v8, p3, v3

    invoke-virtual {p0, v6, p2, p3}, Llg0;->c(Landroid/view/View;Ljava/util/List;[F)Z

    move-result v6

    aput v5, p3, v1

    aput v7, p3, v3

    move v5, v6

    if-eqz v6, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    add-int/lit8 v4, v4, -0x1

    goto :goto_0

    :cond_4
    move v5, v1

    :cond_5
    :goto_2
    sget-object v2, LPp1;->b:LPp1;

    if-eq v0, v2, :cond_6

    aget v0, p3, v1

    aget p3, p3, v3

    invoke-static {p1, v0, p3}, LwN;->M(Landroid/view/View;FF)Z

    move-result p3

    if-eqz p3, :cond_6

    move p3, v3

    goto :goto_3

    :cond_6
    move p3, v1

    :goto_3
    if-nez v5, :cond_8

    if-eqz p3, :cond_7

    goto :goto_5

    :cond_7
    :goto_4
    return v1

    :cond_8
    :goto_5
    invoke-interface {p2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_9

    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_9
    return v3
.end method

.method public final d(Ljg0;Landroid/view/MotionEvent;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v3, v1, Ljg0;->e:Landroid/view/View;

    iget-object v4, v1, Ljg0;->a:[I

    if-nez v3, :cond_0

    goto/16 :goto_b

    :cond_0
    iget-object v5, v0, Llg0;->a:LPw1;

    if-ne v3, v5, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    :goto_0
    if-eqz v3, :cond_2

    if-eq v3, v5, :cond_2

    invoke-interface {v3}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    goto :goto_0

    :cond_2
    if-ne v3, v5, :cond_1b

    :goto_1
    iget-boolean v3, v1, Ljg0;->i:Z

    if-eqz v3, :cond_1a

    iget v3, v1, Ljg0;->f:I

    const/4 v5, 0x1

    if-eq v3, v5, :cond_1a

    const/4 v6, 0x3

    if-eq v3, v6, :cond_1a

    const/4 v7, 0x5

    if-ne v3, v7, :cond_3

    goto/16 :goto_a

    :cond_3
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    const/4 v8, -0x1

    const/4 v9, 0x2

    const/4 v10, 0x0

    if-ne v3, v9, :cond_5

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v3

    move v11, v10

    :goto_2
    if-ge v11, v3, :cond_1a

    invoke-virtual {v2, v11}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v12

    aget v12, v4, v12

    if-eq v12, v8, :cond_4

    goto :goto_3

    :cond_4
    add-int/lit8 v11, v11, 0x1

    goto :goto_2

    :cond_5
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v3

    aget v3, v4, v3

    if-eq v3, v8, :cond_1a

    :goto_3
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    iget-object v11, v1, Ljg0;->e:Landroid/view/View;

    invoke-static {v2}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object v12

    const-string v13, "obtain(...)"

    invoke-static {v12, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v11, v12}, Llg0;->j(Landroid/view/View;Landroid/view/MotionEvent;)V

    iget-boolean v11, v1, Ljg0;->p:Z

    if-eqz v11, :cond_6

    iget v11, v1, Ljg0;->f:I

    if-eqz v11, :cond_6

    invoke-virtual {v1, v12, v2}, Ljg0;->I(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V

    :cond_6
    iget-boolean v11, v1, Ljg0;->G:Z

    if-eqz v11, :cond_7

    if-eq v3, v9, :cond_19

    :cond_7
    iget v11, v1, Ljg0;->f:I

    if-nez v11, :cond_8

    move v13, v5

    goto :goto_4

    :cond_8
    move v13, v10

    :goto_4
    iget-boolean v14, v1, Ljg0;->i:Z

    const/4 v15, 0x6

    const/4 v8, 0x4

    if-eqz v14, :cond_14

    if-eq v11, v6, :cond_14

    if-eq v11, v5, :cond_14

    if-eq v11, v7, :cond_14

    iget v7, v1, Ljg0;->b:I

    if-ge v7, v5, :cond_9

    goto/16 :goto_8

    :cond_9
    :try_start_0
    invoke-virtual {v1, v12}, Ljg0;->b(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object v7

    invoke-virtual/range {p1 .. p2}, Ljg0;->b(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object v11

    filled-new-array {v7, v11}, [Landroid/view/MotionEvent;

    move-result-object v7
    :try_end_0
    .catch Lcom/swmansion/gesturehandler/core/GestureHandler$AdaptEventException; {:try_start_0 .. :try_end_0} :catch_0

    aget-object v11, v7, v10

    aget-object v7, v7, v5

    invoke-virtual {v11}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v14

    if-ne v14, v15, :cond_a

    invoke-virtual {v11}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v14

    sub-int/2addr v14, v5

    goto :goto_5

    :cond_a
    invoke-virtual {v11}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v14

    :goto_5
    iput v14, v1, Ljg0;->x:I

    invoke-virtual {v11}, Landroid/view/MotionEvent;->getX()F

    move-result v14

    iput v14, v1, Ljg0;->g:F

    invoke-virtual {v11}, Landroid/view/MotionEvent;->getY()F

    move-result v14

    iget-object v15, v1, Ljg0;->e:Landroid/view/View;

    iget v10, v1, Ljg0;->g:F

    invoke-virtual {v1, v15, v10, v14}, Ljg0;->r(Landroid/view/View;FF)Z

    move-result v10

    iput-boolean v10, v1, Ljg0;->h:Z

    iget-boolean v14, v1, Ljg0;->y:Z

    if-eqz v14, :cond_c

    if-nez v10, :cond_c

    iget v6, v1, Ljg0;->f:I

    if-ne v6, v8, :cond_b

    invoke-virtual {v1}, Ljg0;->e()V

    goto/16 :goto_8

    :cond_b
    if-ne v6, v9, :cond_14

    invoke-virtual {v1}, Ljg0;->m()V

    goto/16 :goto_8

    :cond_c
    invoke-static {v11, v5}, LyB2;->y(Landroid/view/MotionEvent;Z)F

    move-result v10

    iput v10, v1, Ljg0;->s:F

    invoke-static {v11, v5}, LyB2;->z(Landroid/view/MotionEvent;Z)F

    move-result v10

    iput v10, v1, Ljg0;->t:F

    invoke-virtual {v11}, Landroid/view/MotionEvent;->getRawX()F

    move-result v10

    invoke-virtual {v11}, Landroid/view/MotionEvent;->getX()F

    move-result v14

    sub-float/2addr v10, v14

    iput v10, v1, Ljg0;->v:F

    invoke-virtual {v11}, Landroid/view/MotionEvent;->getRawY()F

    move-result v10

    invoke-virtual {v11}, Landroid/view/MotionEvent;->getY()F

    move-result v14

    sub-float/2addr v10, v14

    iput v10, v1, Ljg0;->w:F

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getAction()I

    move-result v10

    if-eqz v10, :cond_d

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getAction()I

    move-result v10

    const/16 v14, 0x9

    if-eq v10, v14, :cond_d

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getAction()I

    move-result v10

    const/4 v14, 0x7

    if-ne v10, v14, :cond_11

    :cond_d
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v10

    invoke-virtual {v2, v10}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v10

    if-eq v10, v5, :cond_f

    if-eq v10, v9, :cond_e

    if-eq v10, v6, :cond_10

    move v9, v8

    goto :goto_6

    :cond_e
    move v9, v5

    goto :goto_6

    :cond_f
    const/4 v9, 0x0

    :cond_10
    :goto_6
    iput v9, v1, Ljg0;->C:I

    :cond_11
    invoke-static {v2}, Lf50;->a(Landroid/view/MotionEvent;)Z

    move-result v6

    if-eqz v6, :cond_12

    invoke-virtual {v1, v11, v7}, Ljg0;->w(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V

    goto :goto_7

    :cond_12
    invoke-virtual {v1, v11, v7}, Ljg0;->v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V

    :goto_7
    invoke-virtual {v11, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_13

    invoke-virtual {v11}, Landroid/view/MotionEvent;->recycle()V

    :cond_13
    invoke-static {v7, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_14

    invoke-virtual {v7}, Landroid/view/MotionEvent;->recycle()V

    goto :goto_8

    :catch_0
    invoke-virtual {v1}, Ljg0;->m()V

    :cond_14
    :goto_8
    iget v6, v1, Ljg0;->f:I

    if-ne v6, v8, :cond_16

    iget-boolean v6, v1, Ljg0;->F:Z

    if-eqz v6, :cond_16

    iget-boolean v6, v1, Ljg0;->H:Z

    if-eqz v6, :cond_15

    const/4 v6, 0x0

    iput-boolean v6, v1, Ljg0;->H:Z

    invoke-virtual {v1}, Ljg0;->B()V

    :cond_15
    invoke-virtual {v1, v12}, Ljg0;->g(Landroid/view/MotionEvent;)V

    :cond_16
    iget-boolean v6, v1, Ljg0;->p:Z

    if-eqz v6, :cond_17

    if-eqz v13, :cond_17

    invoke-virtual {v1, v12, v2}, Ljg0;->I(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V

    :cond_17
    if-eq v3, v5, :cond_18

    const/4 v2, 0x6

    if-eq v3, v2, :cond_18

    const/16 v2, 0xa

    if-eq v3, v2, :cond_18

    goto :goto_9

    :cond_18
    invoke-virtual {v12}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v2

    invoke-virtual {v12, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v2

    aget v3, v4, v2

    const/4 v5, -0x1

    if-eq v3, v5, :cond_19

    aput v5, v4, v2

    iget v2, v1, Ljg0;->b:I

    add-int/2addr v2, v5

    iput v2, v1, Ljg0;->b:I

    :cond_19
    :goto_9
    invoke-virtual {v12}, Landroid/view/MotionEvent;->recycle()V

    :cond_1a
    :goto_a
    return-void

    :cond_1b
    :goto_b
    invoke-virtual {v1}, Ljg0;->e()V

    return-void
.end method

.method public final e(Landroid/view/ViewGroup;[FILandroid/view/MotionEvent;)Z
    .locals 8

    invoke-virtual {p0, p1}, Llg0;->i(Landroid/view/View;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto :goto_3

    :cond_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v2, 0x1

    sub-int/2addr v0, v2

    :goto_0
    const/4 v3, -0x1

    if-ge v3, v0, :cond_4

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    move-result v4

    if-nez v4, :cond_3

    invoke-virtual {v3}, Landroid/view/View;->getAlpha()F

    move-result v4

    iget v5, p0, Llg0;->d:F

    cmpl-float v4, v4, v5

    if-ltz v4, :cond_3

    aget v4, p2, v1

    aget v5, p2, v2

    sget-object v6, Llg0;->o:Landroid/graphics/PointF;

    invoke-static {v4, v5, p1, v3, v6}, LwN;->n(FFLandroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/PointF;)V

    aget v4, p2, v1

    aget v5, p2, v2

    iget v7, v6, Landroid/graphics/PointF;->x:F

    aput v7, p2, v1

    iget v6, v6, Landroid/graphics/PointF;->y:F

    aput v6, p2, v2

    invoke-virtual {p0, v3}, Llg0;->f(Landroid/view/View;)Z

    move-result v6

    if-eqz v6, :cond_2

    aget v6, p2, v1

    aget v7, p2, v2

    invoke-static {v3, v6, v7}, LwN;->M(Landroid/view/View;FF)Z

    move-result v6

    if-eqz v6, :cond_1

    goto :goto_1

    :cond_1
    move v3, v1

    goto :goto_2

    :cond_2
    :goto_1
    invoke-virtual {p0, v3, p2, p3, p4}, Llg0;->l(Landroid/view/View;[FILandroid/view/MotionEvent;)Z

    move-result v3

    :goto_2
    aput v4, p2, v1

    aput v5, p2, v2

    if-eqz v3, :cond_3

    return v2

    :cond_3
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_4
    :goto_3
    return v1
.end method

.method public final f(Landroid/view/View;)Z
    .locals 4

    instance-of v0, p1, Landroid/view/ViewGroup;

    const/4 v1, 0x1

    if-eqz v0, :cond_5

    check-cast p1, Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getClipChildren()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    :goto_0
    move p1, v1

    goto :goto_1

    :cond_0
    instance-of v0, p1, LKB1;

    const-string v3, "visible"

    if-eqz v0, :cond_2

    check-cast p1, LKB1;

    invoke-virtual {p1}, LKB1;->getOverflow()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    move p1, v2

    goto :goto_1

    :cond_2
    instance-of v0, p1, LDz1;

    if-eqz v0, :cond_3

    check-cast p1, LDz1;

    invoke-virtual {p1}, LDz1;->getOverflow()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_3
    instance-of v0, p1, LTC1;

    if-eqz v0, :cond_1

    check-cast p1, LTC1;

    invoke-virtual {p1}, LTC1;->getOverflow()Ljava/lang/String;

    move-result-object p1

    const-string v0, "hidden"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    :goto_1
    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    return v2

    :cond_5
    :goto_2
    return v1
.end method

.method public final g(Ljg0;Landroid/view/View;)V
    .locals 4

    iget-object v0, p0, Llg0;->e:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    iput-boolean v0, p1, Ljg0;->F:Z

    iput-boolean v0, p1, Ljg0;->G:Z

    const v1, 0x7fffffff

    iput v1, p1, Ljg0;->E:I

    iget-object v1, p1, Ljg0;->c:[I

    iget-object v2, p1, Ljg0;->e:Landroid/view/View;

    if-nez v2, :cond_3

    iget-object v2, p1, Ljg0;->z:Llg0;

    if-nez v2, :cond_3

    iget-object v2, p1, Ljg0;->a:[I

    const/4 v3, -0x1

    invoke-static {v2, v3}, Ljava/util/Arrays;->fill([II)V

    iput v0, p1, Ljg0;->b:I

    iput v0, p1, Ljg0;->f:I

    iput-object p2, p1, Ljg0;->e:Landroid/view/View;

    iput-object p0, p1, Ljg0;->z:Llg0;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Ljg0;->n(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p2

    if-eqz p2, :cond_1

    const v2, 0x1020002

    invoke-virtual {p2, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p2

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_2

    invoke-virtual {p2, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    goto :goto_1

    :cond_2
    aput v0, v1, v0

    const/4 p2, 0x1

    aput v0, v1, p2

    :goto_1
    invoke-virtual {p1}, Ljg0;->x()V

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Already prepared or hasn\'t been reset"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final h(Landroid/view/View;[FILandroid/view/MotionEvent;)Z
    .locals 10

    iget-object v0, p0, Llg0;->b:LMw1;

    invoke-virtual {v0, p1}, LMw1;->e(Landroid/view/View;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_4

    monitor-enter v0

    :try_start_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const-string v4, "iterator(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move v4, v2

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljg0;

    iget-boolean v6, v5, Ljg0;->i:Z

    if-eqz v6, :cond_0

    aget v6, p2, v2

    aget v7, p2, v1

    invoke-virtual {v5, p1, v6, v7}, Ljg0;->r(Landroid/view/View;FF)Z

    move-result v6

    if-nez v6, :cond_1

    goto :goto_0

    :cond_1
    instance-of v6, v5, Lfl0;

    if-nez v6, :cond_2

    instance-of v6, v5, LNw1;

    if-nez v6, :cond_2

    invoke-static {p4}, Lf50;->a(Landroid/view/MotionEvent;)Z

    move-result v6

    if-eqz v6, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p0, v5, p1}, Llg0;->g(Ljg0;Landroid/view/View;)V

    invoke-virtual {v5, p3}, Ljg0;->H(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move v4, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_3
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0

    throw p1

    :cond_4
    move v4, v2

    :goto_2
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p4

    int-to-float p4, p4

    aget v0, p2, v2

    const/4 v3, 0x0

    cmpg-float v5, v3, v0

    if-gtz v5, :cond_d

    cmpg-float p4, v0, p4

    if-gtz p4, :cond_d

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p4

    int-to-float p4, p4

    aget v0, p2, v1

    cmpg-float v5, v3, v0

    if-gtz v5, :cond_d

    cmpg-float p4, v0, p4

    if-gtz p4, :cond_d

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p4

    instance-of v0, p4, Landroid/view/ViewGroup;

    if-eqz v0, :cond_5

    check-cast p4, Landroid/view/ViewGroup;

    goto :goto_3

    :cond_5
    const/4 p4, 0x0

    :goto_3
    if-nez p4, :cond_6

    goto/16 :goto_9

    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v0

    sget-object v5, Llg0;->p:[F

    aput v3, v5, v2

    aput v3, v5, v1

    invoke-virtual {v0, v5}, Landroid/graphics/Matrix;->mapPoints([F)V

    aget v0, v5, v2

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v6

    int-to-float v6, v6

    add-float/2addr v0, v6

    aget v5, v5, v1

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v6

    int-to-float v6, v6

    add-float/2addr v5, v6

    cmpg-float v6, v0, v3

    if-ltz v6, :cond_7

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v6

    int-to-float v6, v6

    add-float/2addr v0, v6

    invoke-virtual {p4}, Landroid/view/View;->getWidth()I

    move-result v6

    int-to-float v6, v6

    cmpl-float v0, v0, v6

    if-gtz v0, :cond_7

    cmpg-float v0, v5, v3

    if-ltz v0, :cond_7

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    add-float/2addr v5, v0

    invoke-virtual {p4}, Landroid/view/View;->getHeight()I

    move-result p4

    int-to-float p4, p4

    cmpl-float p4, v5, p4

    if-lez p4, :cond_d

    :cond_7
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p4

    move v0, v2

    :goto_4
    if-eqz p4, :cond_c

    instance-of v3, p4, Landroid/view/ViewGroup;

    if-eqz v3, :cond_b

    instance-of v3, p4, LPw1;

    if-eqz v3, :cond_8

    move-object v3, p4

    check-cast v3, LPw1;

    iget-boolean v3, v3, LPw1;->a:Z

    if-eqz v3, :cond_8

    goto :goto_8

    :cond_8
    move-object v3, p4

    check-cast v3, Landroid/view/ViewGroup;

    iget-object v5, p0, Llg0;->b:LMw1;

    move-object v6, p4

    check-cast v6, Landroid/view/View;

    invoke-virtual {v5, v6}, LMw1;->e(Landroid/view/View;)Ljava/util/ArrayList;

    move-result-object v5

    if-eqz v5, :cond_b

    monitor-enter v5

    :try_start_1
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    const-string v7, "iterator(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_9
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljg0;

    iget-boolean v8, v7, Ljg0;->i:Z

    if-eqz v8, :cond_9

    aget v8, p2, v2

    aget v9, p2, v1

    invoke-virtual {v7, p1, v8, v9}, Ljg0;->r(Landroid/view/View;FF)Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-virtual {p0, v7, v3}, Llg0;->g(Ljg0;Landroid/view/View;)V

    invoke-virtual {v7, p3}, Ljg0;->H(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move v0, v1

    goto :goto_5

    :catchall_1
    move-exception p1

    goto :goto_6

    :cond_a
    monitor-exit v5

    goto :goto_7

    :goto_6
    monitor-exit v5

    throw p1

    :cond_b
    :goto_7
    invoke-interface {p4}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object p4

    goto :goto_4

    :cond_c
    :goto_8
    if-eqz v0, :cond_d

    return v1

    :cond_d
    :goto_9
    return v4
.end method

.method public final i(Landroid/view/View;)Z
    .locals 1

    instance-of v0, p1, LPw1;

    if-eqz v0, :cond_0

    iget-object v0, p0, Llg0;->a:LPw1;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    check-cast p1, LPw1;

    iget-boolean p1, p1, LPw1;->a:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final j(Landroid/view/View;Landroid/view/MotionEvent;)V
    .locals 3

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Llg0;->a:LPw1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {p0, v0, p2}, Llg0;->j(Landroid/view/View;Landroid/view/MotionEvent;)V

    :cond_2
    if-eqz v0, :cond_3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    move-result v2

    int-to-float v2, v2

    add-float/2addr v1, v2

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v2

    int-to-float v2, v2

    sub-float/2addr v1, v2

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v0

    int-to-float v0, v0

    add-float/2addr v2, v0

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v0

    int-to-float v0, v0

    sub-float/2addr v2, v0

    invoke-virtual {p2, v1, v2}, Landroid/view/MotionEvent;->setLocation(FF)V

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Matrix;->isIdentity()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object p1

    sget-object v0, Llg0;->q:Landroid/graphics/Matrix;

    invoke-virtual {p1, v0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    invoke-virtual {p2, v0}, Landroid/view/MotionEvent;->transform(Landroid/graphics/Matrix;)V

    :cond_4
    :goto_1
    return-void
.end method

.method public final k(Landroid/view/View;Landroid/graphics/PointF;)V
    .locals 4

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Llg0;->a:LPw1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {p0, v0, p2}, Llg0;->k(Landroid/view/View;Landroid/graphics/PointF;)V

    :cond_2
    if-eqz v0, :cond_3

    iget v1, p2, Landroid/graphics/PointF;->x:F

    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    move-result v2

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v3

    sub-int/2addr v2, v3

    int-to-float v2, v2

    add-float/2addr v1, v2

    iput v1, p2, Landroid/graphics/PointF;->x:F

    iget v1, p2, Landroid/graphics/PointF;->y:F

    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v2

    sub-int/2addr v0, v2

    int-to-float v0, v0

    add-float/2addr v1, v0

    iput v1, p2, Landroid/graphics/PointF;->y:F

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Matrix;->isIdentity()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object p1

    sget-object v0, Llg0;->q:Landroid/graphics/Matrix;

    invoke-virtual {p1, v0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    iget p1, p2, Landroid/graphics/PointF;->x:F

    sget-object v1, Llg0;->r:[F

    const/4 v2, 0x0

    aput p1, v1, v2

    iget p1, p2, Landroid/graphics/PointF;->y:F

    const/4 v3, 0x1

    aput p1, v1, v3

    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapPoints([F)V

    aget p1, v1, v2

    iput p1, p2, Landroid/graphics/PointF;->x:F

    aget p1, v1, v3

    iput p1, p2, Landroid/graphics/PointF;->y:F

    :cond_4
    :goto_1
    return-void
.end method

.method public final l(Landroid/view/View;[FILandroid/view/MotionEvent;)Z
    .locals 4

    invoke-virtual {p0, p1}, Llg0;->i(Landroid/view/View;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-static {p1}, Ltd1;->g(Landroid/view/View;)LPp1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_a

    const/4 v2, 0x1

    if-eq v0, v2, :cond_7

    const/4 v3, 0x2

    if-eq v0, v3, :cond_4

    const/4 v3, 0x3

    if-ne v0, v3, :cond_3

    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    move-object v3, p1

    check-cast v3, Landroid/view/ViewGroup;

    invoke-virtual {p0, v3, p2, p3, p4}, Llg0;->e(Landroid/view/ViewGroup;[FILandroid/view/MotionEvent;)Z

    move-result v3

    goto :goto_0

    :cond_1
    move v3, v1

    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, Llg0;->h(Landroid/view/View;[FILandroid/view/MotionEvent;)Z

    move-result p3

    if-nez p3, :cond_6

    if-nez v3, :cond_6

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p3

    if-eqz p3, :cond_a

    :cond_2
    aget p3, p2, v1

    aget p2, p2, v2

    invoke-static {p1, p3, p2}, LwN;->M(Landroid/view/View;FF)Z

    move-result p1

    if-eqz p1, :cond_a

    goto :goto_1

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_4
    invoke-virtual {p0, p1, p2, p3, p4}, Llg0;->h(Landroid/view/View;[FILandroid/view/MotionEvent;)Z

    move-result p3

    if-nez p3, :cond_6

    instance-of p3, p1, Landroid/view/ViewGroup;

    if-eqz p3, :cond_5

    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p3

    if-eqz p3, :cond_a

    :cond_5
    aget p3, p2, v1

    aget p2, p2, v2

    invoke-static {p1, p3, p2}, LwN;->M(Landroid/view/View;FF)Z

    move-result p1

    if-eqz p1, :cond_a

    :cond_6
    :goto_1
    return v2

    :cond_7
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_9

    move-object v0, p1

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {p0, v0, p2, p3, p4}, Llg0;->e(Landroid/view/ViewGroup;[FILandroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {p0, p1, p2, p3, p4}, Llg0;->h(Landroid/view/View;[FILandroid/view/MotionEvent;)Z

    :cond_8
    return v0

    :cond_9
    instance-of v0, p1, Landroid/widget/EditText;

    if-eqz v0, :cond_a

    invoke-virtual {p0, p1, p2, p3, p4}, Llg0;->h(Landroid/view/View;[FILandroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :cond_a
    :goto_2
    return v1
.end method

.method public final m(Ljg0;)V
    .locals 8

    const/4 v0, 0x5

    iget-object v1, p0, Llg0;->e:Ljava/util/ArrayList;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljg0;

    invoke-static {p1, v3}, LwN;->m(Ljg0;Ljg0;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget v3, v3, Ljg0;->f:I

    if-ne v3, v0, :cond_1

    goto :goto_4

    :cond_2
    :goto_0
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_5

    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljg0;

    invoke-virtual {p1, v3}, Ljg0;->q(Ljg0;)Z

    move-result v4

    if-eqz v4, :cond_4

    iget-boolean v4, v3, Ljg0;->F:Z

    if-eqz v4, :cond_4

    if-eq p1, v3, :cond_4

    invoke-virtual {p1, v3}, Ljg0;->E(Ljg0;)Z

    move-result v4

    if-nez v4, :cond_4

    invoke-virtual {v3, p1}, Ljg0;->E(Ljg0;)Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_1

    :cond_5
    iget-object v4, p1, Ljg0;->e:Landroid/view/View;

    const/4 v5, 0x0

    if-eqz v4, :cond_6

    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    goto :goto_2

    :cond_6
    move-object v4, v5

    :goto_2
    instance-of v6, v4, Landroid/view/View;

    if-eqz v6, :cond_7

    check-cast v4, Landroid/view/View;

    goto :goto_3

    :cond_7
    move-object v4, v5

    :goto_3
    if-eqz v4, :cond_4

    iget-object v6, v3, Ljg0;->e:Landroid/view/View;

    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    :goto_4
    invoke-virtual {p1}, Ljg0;->e()V

    return-void

    :cond_8
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    instance-of v6, v4, Landroid/view/View;

    if-eqz v6, :cond_7

    check-cast v4, Landroid/view/View;

    goto :goto_3

    :cond_9
    :goto_5
    iget-object v2, p0, Llg0;->f:Ljava/util/ArrayList;

    const/4 v3, 0x1

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljg0;

    iget v6, v5, Ljg0;->f:I

    invoke-static {v6}, LwN;->k(I)Z

    move-result v6

    if-nez v6, :cond_b

    invoke-static {p1, v5}, LwN;->m(Ljg0;Ljg0;)Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    return-void

    :cond_c
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v0, p1, Ljg0;->d:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, Llg0;->j:Ljava/util/HashSet;

    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iput-boolean v3, p1, Ljg0;->G:Z

    iget v0, p0, Llg0;->n:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Llg0;->n:I

    iput v0, p1, Ljg0;->E:I

    return-void

    :cond_d
    :goto_6
    iget v4, p1, Ljg0;->f:I

    const/4 v5, 0x0

    iput-boolean v5, p1, Ljg0;->G:Z

    iput-boolean v3, p1, Ljg0;->F:Z

    iput-boolean v3, p1, Ljg0;->H:Z

    iget v6, p0, Llg0;->n:I

    add-int/lit8 v7, v6, 0x1

    iput v7, p0, Llg0;->n:I

    iput v6, p1, Ljg0;->E:I

    invoke-static {v1}, Ltz;->H0(Ljava/util/List;)LHI1;

    move-result-object v1

    invoke-virtual {v1}, LHI1;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_e
    :goto_7
    move-object v6, v1

    check-cast v6, LGI1;

    iget-object v6, v6, LGI1;->b:Ljava/lang/Object;

    check-cast v6, Ljava/util/ListIterator;

    invoke-interface {v6}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v7

    if-eqz v7, :cond_f

    invoke-interface {v6}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljg0;

    invoke-static {v6, p1}, LwN;->l(Ljg0;Ljg0;)Z

    move-result v7

    if-eqz v7, :cond_e

    invoke-virtual {v6}, Ljg0;->e()V

    goto :goto_7

    :cond_f
    invoke-static {v2}, Ltz;->H0(Ljava/util/List;)LHI1;

    move-result-object v1

    invoke-virtual {v1}, LHI1;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_10
    :goto_8
    move-object v2, v1

    check-cast v2, LGI1;

    iget-object v2, v2, LGI1;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/ListIterator;

    invoke-interface {v2}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v6

    if-eqz v6, :cond_11

    invoke-interface {v2}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljg0;

    invoke-static {v2, p1}, LwN;->l(Ljg0;Ljg0;)Z

    move-result v6

    if-eqz v6, :cond_10

    iput-boolean v5, v2, Ljg0;->G:Z

    goto :goto_8

    :cond_11
    invoke-virtual {p0}, Llg0;->a()V

    if-eq v4, v3, :cond_12

    const/4 v1, 0x3

    if-eq v4, v1, :cond_12

    const/4 v1, 0x2

    const/4 v2, 0x4

    invoke-virtual {p1, v2, v1}, Ljg0;->h(II)V

    if-eq v4, v2, :cond_12

    invoke-virtual {p1, v0, v2}, Ljg0;->h(II)V

    if-eq v4, v0, :cond_12

    invoke-virtual {p1, v5, v0}, Ljg0;->h(II)V

    :cond_12
    iput-boolean v5, p1, Ljg0;->G:Z

    return-void
.end method

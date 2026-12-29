.class public Landroidx/constraintlayout/widget/ConstraintLayout;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# static fields
.field public static p:LDT1;


# instance fields
.field public final a:Landroid/util/SparseArray;

.field public final b:Ljava/util/ArrayList;

.field public final c:LnE;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:Z

.field public i:I

.field public j:LiE;

.field public k:Lgz2;

.field public l:I

.field public m:Ljava/util/HashMap;

.field public final n:Landroid/util/SparseArray;

.field public final o:LZD;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 4
    new-instance p1, LnE;

    invoke-direct {p1}, LnE;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:LnE;

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 6
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    const v0, 0x7fffffff

    .line 7
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 8
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    const/16 v0, 0x101

    .line 10
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:LiE;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Lgz2;

    const/4 v0, -0x1

    .line 13
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    .line 14
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Ljava/util/HashMap;

    .line 15
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Landroid/util/SparseArray;

    .line 16
    new-instance v0, LZD;

    invoke-direct {v0, p0, p0}, LZD;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->o:LZD;

    .line 17
    invoke-virtual {p0, p2, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->f(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 18
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 19
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 20
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 21
    new-instance p1, LnE;

    invoke-direct {p1}, LnE;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:LnE;

    const/4 p1, 0x0

    .line 22
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 23
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    const p1, 0x7fffffff

    .line 24
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 25
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    const/4 p1, 0x1

    .line 26
    iput-boolean p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    const/16 p1, 0x101

    .line 27
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    const/4 p1, 0x0

    .line 28
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:LiE;

    .line 29
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Lgz2;

    const/4 p1, -0x1

    .line 30
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    .line 31
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Ljava/util/HashMap;

    .line 32
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Landroid/util/SparseArray;

    .line 33
    new-instance p1, LZD;

    invoke-direct {p1, p0, p0}, LZD;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->o:LZD;

    .line 34
    invoke-virtual {p0, p2, p3}, Landroidx/constraintlayout/widget/ConstraintLayout;->f(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static a()LYD;
    .locals 8

    new-instance v0, LYD;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    const/4 v1, -0x1

    iput v1, v0, LYD;->a:I

    iput v1, v0, LYD;->b:I

    const/high16 v2, -0x40800000    # -1.0f

    iput v2, v0, LYD;->c:F

    const/4 v3, 0x1

    iput-boolean v3, v0, LYD;->d:Z

    iput v1, v0, LYD;->e:I

    iput v1, v0, LYD;->f:I

    iput v1, v0, LYD;->g:I

    iput v1, v0, LYD;->h:I

    iput v1, v0, LYD;->i:I

    iput v1, v0, LYD;->j:I

    iput v1, v0, LYD;->k:I

    iput v1, v0, LYD;->l:I

    iput v1, v0, LYD;->m:I

    iput v1, v0, LYD;->n:I

    iput v1, v0, LYD;->o:I

    iput v1, v0, LYD;->p:I

    const/4 v4, 0x0

    iput v4, v0, LYD;->q:I

    const/4 v5, 0x0

    iput v5, v0, LYD;->r:F

    iput v1, v0, LYD;->s:I

    iput v1, v0, LYD;->t:I

    iput v1, v0, LYD;->u:I

    iput v1, v0, LYD;->v:I

    const/high16 v5, -0x80000000

    iput v5, v0, LYD;->w:I

    iput v5, v0, LYD;->x:I

    iput v5, v0, LYD;->y:I

    iput v5, v0, LYD;->z:I

    iput v5, v0, LYD;->A:I

    iput v5, v0, LYD;->B:I

    iput v5, v0, LYD;->C:I

    iput v4, v0, LYD;->D:I

    const/high16 v6, 0x3f000000    # 0.5f

    iput v6, v0, LYD;->E:F

    iput v6, v0, LYD;->F:F

    const/4 v7, 0x0

    iput-object v7, v0, LYD;->G:Ljava/lang/String;

    iput v2, v0, LYD;->H:F

    iput v2, v0, LYD;->I:F

    iput v4, v0, LYD;->J:I

    iput v4, v0, LYD;->K:I

    iput v4, v0, LYD;->L:I

    iput v4, v0, LYD;->M:I

    iput v4, v0, LYD;->N:I

    iput v4, v0, LYD;->O:I

    iput v4, v0, LYD;->P:I

    iput v4, v0, LYD;->Q:I

    const/high16 v2, 0x3f800000    # 1.0f

    iput v2, v0, LYD;->R:F

    iput v2, v0, LYD;->S:F

    iput v1, v0, LYD;->T:I

    iput v1, v0, LYD;->U:I

    iput v1, v0, LYD;->V:I

    iput-boolean v4, v0, LYD;->W:Z

    iput-boolean v4, v0, LYD;->X:Z

    iput-object v7, v0, LYD;->Y:Ljava/lang/String;

    iput v4, v0, LYD;->Z:I

    iput-boolean v3, v0, LYD;->a0:Z

    iput-boolean v3, v0, LYD;->b0:Z

    iput-boolean v4, v0, LYD;->c0:Z

    iput-boolean v4, v0, LYD;->d0:Z

    iput-boolean v4, v0, LYD;->e0:Z

    iput v1, v0, LYD;->f0:I

    iput v1, v0, LYD;->g0:I

    iput v1, v0, LYD;->h0:I

    iput v1, v0, LYD;->i0:I

    iput v5, v0, LYD;->j0:I

    iput v5, v0, LYD;->k0:I

    iput v6, v0, LYD;->l0:F

    new-instance v1, LmE;

    invoke-direct {v1}, LmE;-><init>()V

    iput-object v1, v0, LYD;->p0:LmE;

    return-object v0
.end method

.method private getPaddingWidth()I
    .locals 4

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/2addr v2, v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    move-result v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    move-result v3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v1

    add-int/2addr v1, v0

    if-lez v1, :cond_0

    return v1

    :cond_0
    return v2
.end method

.method public static getSharedValues()LDT1;
    .locals 2

    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:LDT1;

    if-nez v0, :cond_0

    new-instance v0, LDT1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Landroid/util/SparseIntArray;

    invoke-direct {v1}, Landroid/util/SparseIntArray;-><init>()V

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:LDT1;

    :cond_0
    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:LDT1;

    return-object v0
.end method


# virtual methods
.method public final checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    instance-of p1, p1, LYD;

    return p1
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 17

    move-object/from16 v0, p0

    const/4 v1, 0x0

    iget-object v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-lez v3, :cond_0

    move v4, v1

    :goto_0
    if-ge v4, v3, :cond_0

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LWD;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    move v5, v1

    :goto_1
    if-ge v5, v4, :cond_3

    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v7

    const/16 v8, 0x8

    if-ne v7, v8, :cond_1

    goto/16 :goto_2

    :cond_1
    invoke-virtual {v6}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_2

    instance-of v7, v6, Ljava/lang/String;

    if-eqz v7, :cond_2

    check-cast v6, Ljava/lang/String;

    const-string v7, ","

    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v6

    array-length v7, v6

    const/4 v8, 0x4

    if-ne v7, v8, :cond_2

    aget-object v7, v6, v1

    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v7

    const/4 v8, 0x1

    aget-object v8, v6, v8

    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v8

    const/4 v9, 0x2

    aget-object v9, v6, v9

    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v9

    const/4 v10, 0x3

    aget-object v6, v6, v10

    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v6

    int-to-float v7, v7

    const/high16 v10, 0x44870000    # 1080.0f

    div-float/2addr v7, v10

    mul-float/2addr v7, v2

    float-to-int v7, v7

    int-to-float v8, v8

    const/high16 v11, 0x44f00000    # 1920.0f

    div-float/2addr v8, v11

    mul-float/2addr v8, v3

    float-to-int v8, v8

    int-to-float v9, v9

    div-float/2addr v9, v10

    mul-float/2addr v9, v2

    float-to-int v9, v9

    int-to-float v6, v6

    div-float/2addr v6, v11

    mul-float/2addr v6, v3

    float-to-int v6, v6

    new-instance v15, Landroid/graphics/Paint;

    invoke-direct {v15}, Landroid/graphics/Paint;-><init>()V

    const/high16 v10, -0x10000

    invoke-virtual {v15, v10}, Landroid/graphics/Paint;->setColor(I)V

    int-to-float v11, v7

    int-to-float v12, v8

    add-int/2addr v7, v9

    int-to-float v13, v7

    move v14, v12

    move-object/from16 v10, p1

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move v7, v11

    add-int/2addr v8, v6

    int-to-float v14, v8

    move v11, v13

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move v6, v12

    move v12, v14

    move v13, v7

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move v7, v11

    move v11, v13

    move v14, v6

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move/from16 v16, v14

    move v14, v12

    move/from16 v12, v16

    const v6, -0xff0100

    invoke-virtual {v15, v6}, Landroid/graphics/Paint;->setColor(I)V

    move v13, v7

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move/from16 v16, v14

    move v14, v12

    move/from16 v12, v16

    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    :cond_2
    :goto_2
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_1

    :cond_3
    return-void
.end method

.method public final e(Landroid/view/View;)LmE;
    .locals 1

    if-ne p1, p0, :cond_0

    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:LnE;

    return-object p1

    :cond_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, LYD;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, LYD;

    iget-object p1, p1, LYD;->p0:LmE;

    return-object p1

    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, LYD;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, LYD;

    iget-object p1, p1, LYD;->p0:LmE;

    return-object p1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final f(Landroid/util/AttributeSet;I)V
    .locals 7

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:LnE;

    iput-object p0, v0, LmE;->f0:Landroid/view/View;

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->o:LZD;

    iput-object v1, v0, LnE;->u0:LZD;

    iget-object v2, v0, LnE;->s0:LjR;

    iput-object v1, v2, LjR;->f:LZD;

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    invoke-virtual {v1, v2, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    const/4 v1, 0x0

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:LiE;

    if-eqz p1, :cond_8

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    sget-object v3, LUv1;->b:[I

    const/4 v4, 0x0

    invoke-virtual {v2, p1, v3, p2, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    move v2, v4

    :goto_0
    if-ge v2, p2, :cond_7

    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v3

    const/16 v5, 0x10

    if-ne v3, v5, :cond_0

    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v3

    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    goto :goto_2

    :cond_0
    const/16 v5, 0x11

    if-ne v3, v5, :cond_1

    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v3

    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    goto :goto_2

    :cond_1
    const/16 v5, 0xe

    if-ne v3, v5, :cond_2

    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v3

    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    goto :goto_2

    :cond_2
    const/16 v5, 0xf

    if-ne v3, v5, :cond_3

    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v3

    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    goto :goto_2

    :cond_3
    const/16 v5, 0x71

    if-ne v3, v5, :cond_4

    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    goto :goto_2

    :cond_4
    const/16 v5, 0x38

    if-ne v3, v5, :cond_5

    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    if-eqz v3, :cond_6

    :try_start_0
    invoke-virtual {p0, v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->j(I)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Lgz2;

    goto :goto_2

    :cond_5
    const/16 v5, 0x22

    if-ne v3, v5, :cond_6

    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    :try_start_1
    new-instance v5, LiE;

    invoke-direct {v5}, LiE;-><init>()V

    iput-object v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:LiE;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v5, v3, v6}, LiE;->e(ILandroid/content/Context;)V
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:LiE;

    :goto_1
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    :cond_6
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_8
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    iput p1, v0, LnE;->D0:I

    const/16 p1, 0x200

    invoke-virtual {v0, p1}, LnE;->W(I)Z

    move-result p1

    sput-boolean p1, LGO0;->q:Z

    return-void
.end method

.method public final forceLayout()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    invoke-super {p0}, Landroid/view/View;->forceLayout()V

    return-void
.end method

.method public final bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    invoke-static {}, Landroidx/constraintlayout/widget/ConstraintLayout;->a()LYD;

    move-result-object v0

    return-object v0
.end method

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 12

    .line 1
    new-instance v0, LYD;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 2
    invoke-direct {v0, v1, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v2, -0x1

    .line 3
    iput v2, v0, LYD;->a:I

    .line 4
    iput v2, v0, LYD;->b:I

    const/high16 v3, -0x40800000    # -1.0f

    .line 5
    iput v3, v0, LYD;->c:F

    const/4 v4, 0x1

    .line 6
    iput-boolean v4, v0, LYD;->d:Z

    .line 7
    iput v2, v0, LYD;->e:I

    .line 8
    iput v2, v0, LYD;->f:I

    .line 9
    iput v2, v0, LYD;->g:I

    .line 10
    iput v2, v0, LYD;->h:I

    .line 11
    iput v2, v0, LYD;->i:I

    .line 12
    iput v2, v0, LYD;->j:I

    .line 13
    iput v2, v0, LYD;->k:I

    .line 14
    iput v2, v0, LYD;->l:I

    .line 15
    iput v2, v0, LYD;->m:I

    .line 16
    iput v2, v0, LYD;->n:I

    .line 17
    iput v2, v0, LYD;->o:I

    .line 18
    iput v2, v0, LYD;->p:I

    const/4 v5, 0x0

    .line 19
    iput v5, v0, LYD;->q:I

    const/4 v6, 0x0

    .line 20
    iput v6, v0, LYD;->r:F

    .line 21
    iput v2, v0, LYD;->s:I

    .line 22
    iput v2, v0, LYD;->t:I

    .line 23
    iput v2, v0, LYD;->u:I

    .line 24
    iput v2, v0, LYD;->v:I

    const/high16 v7, -0x80000000

    .line 25
    iput v7, v0, LYD;->w:I

    .line 26
    iput v7, v0, LYD;->x:I

    .line 27
    iput v7, v0, LYD;->y:I

    .line 28
    iput v7, v0, LYD;->z:I

    .line 29
    iput v7, v0, LYD;->A:I

    .line 30
    iput v7, v0, LYD;->B:I

    .line 31
    iput v7, v0, LYD;->C:I

    .line 32
    iput v5, v0, LYD;->D:I

    const/high16 v8, 0x3f000000    # 0.5f

    .line 33
    iput v8, v0, LYD;->E:F

    .line 34
    iput v8, v0, LYD;->F:F

    const/4 v9, 0x0

    .line 35
    iput-object v9, v0, LYD;->G:Ljava/lang/String;

    .line 36
    iput v3, v0, LYD;->H:F

    .line 37
    iput v3, v0, LYD;->I:F

    .line 38
    iput v5, v0, LYD;->J:I

    .line 39
    iput v5, v0, LYD;->K:I

    .line 40
    iput v5, v0, LYD;->L:I

    .line 41
    iput v5, v0, LYD;->M:I

    .line 42
    iput v5, v0, LYD;->N:I

    .line 43
    iput v5, v0, LYD;->O:I

    .line 44
    iput v5, v0, LYD;->P:I

    .line 45
    iput v5, v0, LYD;->Q:I

    const/high16 v3, 0x3f800000    # 1.0f

    .line 46
    iput v3, v0, LYD;->R:F

    .line 47
    iput v3, v0, LYD;->S:F

    .line 48
    iput v2, v0, LYD;->T:I

    .line 49
    iput v2, v0, LYD;->U:I

    .line 50
    iput v2, v0, LYD;->V:I

    .line 51
    iput-boolean v5, v0, LYD;->W:Z

    .line 52
    iput-boolean v5, v0, LYD;->X:Z

    .line 53
    iput-object v9, v0, LYD;->Y:Ljava/lang/String;

    .line 54
    iput v5, v0, LYD;->Z:I

    .line 55
    iput-boolean v4, v0, LYD;->a0:Z

    .line 56
    iput-boolean v4, v0, LYD;->b0:Z

    .line 57
    iput-boolean v5, v0, LYD;->c0:Z

    .line 58
    iput-boolean v5, v0, LYD;->d0:Z

    .line 59
    iput-boolean v5, v0, LYD;->e0:Z

    .line 60
    iput v2, v0, LYD;->f0:I

    .line 61
    iput v2, v0, LYD;->g0:I

    .line 62
    iput v2, v0, LYD;->h0:I

    .line 63
    iput v2, v0, LYD;->i0:I

    .line 64
    iput v7, v0, LYD;->j0:I

    .line 65
    iput v7, v0, LYD;->k0:I

    .line 66
    iput v8, v0, LYD;->l0:F

    .line 67
    new-instance v3, LmE;

    invoke-direct {v3}, LmE;-><init>()V

    iput-object v3, v0, LYD;->p0:LmE;

    .line 68
    sget-object v3, LUv1;->b:[I

    invoke-virtual {v1, p1, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 69
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v1

    move v3, v5

    :goto_0
    if-ge v3, v1, :cond_1

    .line 70
    invoke-virtual {p1, v3}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v7

    .line 71
    sget-object v8, LXD;->a:Landroid/util/SparseIntArray;

    invoke-virtual {v8, v7}, Landroid/util/SparseIntArray;->get(I)I

    move-result v8

    .line 72
    const-string v9, "ConstraintLayout"

    const/4 v10, 0x2

    const/4 v11, -0x2

    packed-switch v8, :pswitch_data_0

    packed-switch v8, :pswitch_data_1

    packed-switch v8, :pswitch_data_2

    goto/16 :goto_1

    .line 73
    :pswitch_0
    iget-boolean v8, v0, LYD;->d:Z

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v7

    iput-boolean v7, v0, LYD;->d:Z

    goto/16 :goto_1

    .line 74
    :pswitch_1
    iget v8, v0, LYD;->Z:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->Z:I

    goto/16 :goto_1

    .line 75
    :pswitch_2
    invoke-static {v0, p1, v7, v4}, LiE;->g(Ljava/lang/Object;Landroid/content/res/TypedArray;II)V

    goto/16 :goto_1

    .line 76
    :pswitch_3
    invoke-static {v0, p1, v7, v5}, LiE;->g(Ljava/lang/Object;Landroid/content/res/TypedArray;II)V

    goto/16 :goto_1

    .line 77
    :pswitch_4
    iget v8, v0, LYD;->C:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, LYD;->C:I

    goto/16 :goto_1

    .line 78
    :pswitch_5
    iget v8, v0, LYD;->D:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, LYD;->D:I

    goto/16 :goto_1

    .line 79
    :pswitch_6
    iget v8, v0, LYD;->o:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->o:I

    if-ne v8, v2, :cond_0

    .line 80
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->o:I

    goto/16 :goto_1

    .line 81
    :pswitch_7
    iget v8, v0, LYD;->n:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->n:I

    if-ne v8, v2, :cond_0

    .line 82
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->n:I

    goto/16 :goto_1

    .line 83
    :pswitch_8
    invoke-virtual {p1, v7}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v0, LYD;->Y:Ljava/lang/String;

    goto/16 :goto_1

    .line 84
    :pswitch_9
    iget v8, v0, LYD;->U:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v7

    iput v7, v0, LYD;->U:I

    goto/16 :goto_1

    .line 85
    :pswitch_a
    iget v8, v0, LYD;->T:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v7

    iput v7, v0, LYD;->T:I

    goto/16 :goto_1

    .line 86
    :pswitch_b
    invoke-virtual {p1, v7, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->K:I

    goto/16 :goto_1

    .line 87
    :pswitch_c
    invoke-virtual {p1, v7, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->J:I

    goto/16 :goto_1

    .line 88
    :pswitch_d
    iget v8, v0, LYD;->I:F

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v7

    iput v7, v0, LYD;->I:F

    goto/16 :goto_1

    .line 89
    :pswitch_e
    iget v8, v0, LYD;->H:F

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v7

    iput v7, v0, LYD;->H:F

    goto/16 :goto_1

    .line 90
    :pswitch_f
    invoke-virtual {p1, v7}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v7

    invoke-static {v0, v7}, LiE;->h(LYD;Ljava/lang/String;)V

    goto/16 :goto_1

    .line 91
    :pswitch_10
    iget v8, v0, LYD;->S:F

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v7

    invoke-static {v6, v7}, Ljava/lang/Math;->max(FF)F

    move-result v7

    iput v7, v0, LYD;->S:F

    .line 92
    iput v10, v0, LYD;->M:I

    goto/16 :goto_1

    .line 93
    :pswitch_11
    :try_start_0
    iget v8, v0, LYD;->Q:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v8

    iput v8, v0, LYD;->Q:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_1

    .line 94
    :catch_0
    iget v8, v0, LYD;->Q:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    if-ne v7, v11, :cond_0

    .line 95
    iput v11, v0, LYD;->Q:I

    goto/16 :goto_1

    .line 96
    :pswitch_12
    :try_start_1
    iget v8, v0, LYD;->O:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v8

    iput v8, v0, LYD;->O:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_1

    .line 97
    :catch_1
    iget v8, v0, LYD;->O:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    if-ne v7, v11, :cond_0

    .line 98
    iput v11, v0, LYD;->O:I

    goto/16 :goto_1

    .line 99
    :pswitch_13
    iget v8, v0, LYD;->R:F

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v7

    invoke-static {v6, v7}, Ljava/lang/Math;->max(FF)F

    move-result v7

    iput v7, v0, LYD;->R:F

    .line 100
    iput v10, v0, LYD;->L:I

    goto/16 :goto_1

    .line 101
    :pswitch_14
    :try_start_2
    iget v8, v0, LYD;->P:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v8

    iput v8, v0, LYD;->P:I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto/16 :goto_1

    .line 102
    :catch_2
    iget v8, v0, LYD;->P:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    if-ne v7, v11, :cond_0

    .line 103
    iput v11, v0, LYD;->P:I

    goto/16 :goto_1

    .line 104
    :pswitch_15
    :try_start_3
    iget v8, v0, LYD;->N:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v8

    iput v8, v0, LYD;->N:I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto/16 :goto_1

    .line 105
    :catch_3
    iget v8, v0, LYD;->N:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    if-ne v7, v11, :cond_0

    .line 106
    iput v11, v0, LYD;->N:I

    goto/16 :goto_1

    .line 107
    :pswitch_16
    invoke-virtual {p1, v7, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->M:I

    if-ne v7, v4, :cond_0

    .line 108
    const-string v7, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead."

    invoke-static {v9, v7}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_1

    .line 109
    :pswitch_17
    invoke-virtual {p1, v7, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->L:I

    if-ne v7, v4, :cond_0

    .line 110
    const-string v7, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead."

    invoke-static {v9, v7}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_1

    .line 111
    :pswitch_18
    iget v8, v0, LYD;->F:F

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v7

    iput v7, v0, LYD;->F:F

    goto/16 :goto_1

    .line 112
    :pswitch_19
    iget v8, v0, LYD;->E:F

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v7

    iput v7, v0, LYD;->E:F

    goto/16 :goto_1

    .line 113
    :pswitch_1a
    iget-boolean v8, v0, LYD;->X:Z

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v7

    iput-boolean v7, v0, LYD;->X:Z

    goto/16 :goto_1

    .line 114
    :pswitch_1b
    iget-boolean v8, v0, LYD;->W:Z

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v7

    iput-boolean v7, v0, LYD;->W:Z

    goto/16 :goto_1

    .line 115
    :pswitch_1c
    iget v8, v0, LYD;->B:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, LYD;->B:I

    goto/16 :goto_1

    .line 116
    :pswitch_1d
    iget v8, v0, LYD;->A:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, LYD;->A:I

    goto/16 :goto_1

    .line 117
    :pswitch_1e
    iget v8, v0, LYD;->z:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, LYD;->z:I

    goto/16 :goto_1

    .line 118
    :pswitch_1f
    iget v8, v0, LYD;->y:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, LYD;->y:I

    goto/16 :goto_1

    .line 119
    :pswitch_20
    iget v8, v0, LYD;->x:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, LYD;->x:I

    goto/16 :goto_1

    .line 120
    :pswitch_21
    iget v8, v0, LYD;->w:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, LYD;->w:I

    goto/16 :goto_1

    .line 121
    :pswitch_22
    iget v8, v0, LYD;->v:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->v:I

    if-ne v8, v2, :cond_0

    .line 122
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->v:I

    goto/16 :goto_1

    .line 123
    :pswitch_23
    iget v8, v0, LYD;->u:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->u:I

    if-ne v8, v2, :cond_0

    .line 124
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->u:I

    goto/16 :goto_1

    .line 125
    :pswitch_24
    iget v8, v0, LYD;->t:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->t:I

    if-ne v8, v2, :cond_0

    .line 126
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->t:I

    goto/16 :goto_1

    .line 127
    :pswitch_25
    iget v8, v0, LYD;->s:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->s:I

    if-ne v8, v2, :cond_0

    .line 128
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->s:I

    goto/16 :goto_1

    .line 129
    :pswitch_26
    iget v8, v0, LYD;->m:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->m:I

    if-ne v8, v2, :cond_0

    .line 130
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->m:I

    goto/16 :goto_1

    .line 131
    :pswitch_27
    iget v8, v0, LYD;->l:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->l:I

    if-ne v8, v2, :cond_0

    .line 132
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->l:I

    goto/16 :goto_1

    .line 133
    :pswitch_28
    iget v8, v0, LYD;->k:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->k:I

    if-ne v8, v2, :cond_0

    .line 134
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->k:I

    goto/16 :goto_1

    .line 135
    :pswitch_29
    iget v8, v0, LYD;->j:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->j:I

    if-ne v8, v2, :cond_0

    .line 136
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->j:I

    goto/16 :goto_1

    .line 137
    :pswitch_2a
    iget v8, v0, LYD;->i:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->i:I

    if-ne v8, v2, :cond_0

    .line 138
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->i:I

    goto/16 :goto_1

    .line 139
    :pswitch_2b
    iget v8, v0, LYD;->h:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->h:I

    if-ne v8, v2, :cond_0

    .line 140
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->h:I

    goto/16 :goto_1

    .line 141
    :pswitch_2c
    iget v8, v0, LYD;->g:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->g:I

    if-ne v8, v2, :cond_0

    .line 142
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->g:I

    goto/16 :goto_1

    .line 143
    :pswitch_2d
    iget v8, v0, LYD;->f:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->f:I

    if-ne v8, v2, :cond_0

    .line 144
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->f:I

    goto :goto_1

    .line 145
    :pswitch_2e
    iget v8, v0, LYD;->e:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->e:I

    if-ne v8, v2, :cond_0

    .line 146
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->e:I

    goto :goto_1

    .line 147
    :pswitch_2f
    iget v8, v0, LYD;->c:F

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v7

    iput v7, v0, LYD;->c:F

    goto :goto_1

    .line 148
    :pswitch_30
    iget v8, v0, LYD;->b:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v7

    iput v7, v0, LYD;->b:I

    goto :goto_1

    .line 149
    :pswitch_31
    iget v8, v0, LYD;->a:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v7

    iput v7, v0, LYD;->a:I

    goto :goto_1

    .line 150
    :pswitch_32
    iget v8, v0, LYD;->r:F

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v7

    const/high16 v8, 0x43b40000    # 360.0f

    rem-float/2addr v7, v8

    iput v7, v0, LYD;->r:F

    cmpg-float v9, v7, v6

    if-gez v9, :cond_0

    sub-float v7, v8, v7

    rem-float/2addr v7, v8

    .line 151
    iput v7, v0, LYD;->r:F

    goto :goto_1

    .line 152
    :pswitch_33
    iget v8, v0, LYD;->q:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, LYD;->q:I

    goto :goto_1

    .line 153
    :pswitch_34
    iget v8, v0, LYD;->p:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    iput v8, v0, LYD;->p:I

    if-ne v8, v2, :cond_0

    .line 154
    invoke-virtual {p1, v7, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->p:I

    goto :goto_1

    .line 155
    :pswitch_35
    iget v8, v0, LYD;->V:I

    invoke-virtual {p1, v7, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LYD;->V:I

    :cond_0
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    .line 156
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 157
    invoke-virtual {v0}, LYD;->a()V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x2c
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x40
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 8

    .line 158
    new-instance v0, LYD;

    .line 159
    invoke-direct {v0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v1, -0x1

    .line 160
    iput v1, v0, LYD;->a:I

    .line 161
    iput v1, v0, LYD;->b:I

    const/high16 v2, -0x40800000    # -1.0f

    .line 162
    iput v2, v0, LYD;->c:F

    const/4 v3, 0x1

    .line 163
    iput-boolean v3, v0, LYD;->d:Z

    .line 164
    iput v1, v0, LYD;->e:I

    .line 165
    iput v1, v0, LYD;->f:I

    .line 166
    iput v1, v0, LYD;->g:I

    .line 167
    iput v1, v0, LYD;->h:I

    .line 168
    iput v1, v0, LYD;->i:I

    .line 169
    iput v1, v0, LYD;->j:I

    .line 170
    iput v1, v0, LYD;->k:I

    .line 171
    iput v1, v0, LYD;->l:I

    .line 172
    iput v1, v0, LYD;->m:I

    .line 173
    iput v1, v0, LYD;->n:I

    .line 174
    iput v1, v0, LYD;->o:I

    .line 175
    iput v1, v0, LYD;->p:I

    const/4 v4, 0x0

    .line 176
    iput v4, v0, LYD;->q:I

    const/4 v5, 0x0

    .line 177
    iput v5, v0, LYD;->r:F

    .line 178
    iput v1, v0, LYD;->s:I

    .line 179
    iput v1, v0, LYD;->t:I

    .line 180
    iput v1, v0, LYD;->u:I

    .line 181
    iput v1, v0, LYD;->v:I

    const/high16 v5, -0x80000000

    .line 182
    iput v5, v0, LYD;->w:I

    .line 183
    iput v5, v0, LYD;->x:I

    .line 184
    iput v5, v0, LYD;->y:I

    .line 185
    iput v5, v0, LYD;->z:I

    .line 186
    iput v5, v0, LYD;->A:I

    .line 187
    iput v5, v0, LYD;->B:I

    .line 188
    iput v5, v0, LYD;->C:I

    .line 189
    iput v4, v0, LYD;->D:I

    const/high16 v6, 0x3f000000    # 0.5f

    .line 190
    iput v6, v0, LYD;->E:F

    .line 191
    iput v6, v0, LYD;->F:F

    const/4 v7, 0x0

    .line 192
    iput-object v7, v0, LYD;->G:Ljava/lang/String;

    .line 193
    iput v2, v0, LYD;->H:F

    .line 194
    iput v2, v0, LYD;->I:F

    .line 195
    iput v4, v0, LYD;->J:I

    .line 196
    iput v4, v0, LYD;->K:I

    .line 197
    iput v4, v0, LYD;->L:I

    .line 198
    iput v4, v0, LYD;->M:I

    .line 199
    iput v4, v0, LYD;->N:I

    .line 200
    iput v4, v0, LYD;->O:I

    .line 201
    iput v4, v0, LYD;->P:I

    .line 202
    iput v4, v0, LYD;->Q:I

    const/high16 v2, 0x3f800000    # 1.0f

    .line 203
    iput v2, v0, LYD;->R:F

    .line 204
    iput v2, v0, LYD;->S:F

    .line 205
    iput v1, v0, LYD;->T:I

    .line 206
    iput v1, v0, LYD;->U:I

    .line 207
    iput v1, v0, LYD;->V:I

    .line 208
    iput-boolean v4, v0, LYD;->W:Z

    .line 209
    iput-boolean v4, v0, LYD;->X:Z

    .line 210
    iput-object v7, v0, LYD;->Y:Ljava/lang/String;

    .line 211
    iput v4, v0, LYD;->Z:I

    .line 212
    iput-boolean v3, v0, LYD;->a0:Z

    .line 213
    iput-boolean v3, v0, LYD;->b0:Z

    .line 214
    iput-boolean v4, v0, LYD;->c0:Z

    .line 215
    iput-boolean v4, v0, LYD;->d0:Z

    .line 216
    iput-boolean v4, v0, LYD;->e0:Z

    .line 217
    iput v1, v0, LYD;->f0:I

    .line 218
    iput v1, v0, LYD;->g0:I

    .line 219
    iput v1, v0, LYD;->h0:I

    .line 220
    iput v1, v0, LYD;->i0:I

    .line 221
    iput v5, v0, LYD;->j0:I

    .line 222
    iput v5, v0, LYD;->k0:I

    .line 223
    iput v6, v0, LYD;->l0:F

    .line 224
    new-instance v1, LmE;

    invoke-direct {v1}, LmE;-><init>()V

    iput-object v1, v0, LYD;->p0:LmE;

    .line 225
    instance-of v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v1, :cond_0

    .line 226
    move-object v1, p1

    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 227
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 228
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 229
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 230
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 231
    invoke-virtual {v1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 232
    invoke-virtual {v1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 233
    :cond_0
    instance-of v1, p1, LYD;

    if-nez v1, :cond_1

    return-object v0

    .line 234
    :cond_1
    check-cast p1, LYD;

    .line 235
    iget v1, p1, LYD;->a:I

    iput v1, v0, LYD;->a:I

    .line 236
    iget v1, p1, LYD;->b:I

    iput v1, v0, LYD;->b:I

    .line 237
    iget v1, p1, LYD;->c:F

    iput v1, v0, LYD;->c:F

    .line 238
    iget-boolean v1, p1, LYD;->d:Z

    iput-boolean v1, v0, LYD;->d:Z

    .line 239
    iget v1, p1, LYD;->e:I

    iput v1, v0, LYD;->e:I

    .line 240
    iget v1, p1, LYD;->f:I

    iput v1, v0, LYD;->f:I

    .line 241
    iget v1, p1, LYD;->g:I

    iput v1, v0, LYD;->g:I

    .line 242
    iget v1, p1, LYD;->h:I

    iput v1, v0, LYD;->h:I

    .line 243
    iget v1, p1, LYD;->i:I

    iput v1, v0, LYD;->i:I

    .line 244
    iget v1, p1, LYD;->j:I

    iput v1, v0, LYD;->j:I

    .line 245
    iget v1, p1, LYD;->k:I

    iput v1, v0, LYD;->k:I

    .line 246
    iget v1, p1, LYD;->l:I

    iput v1, v0, LYD;->l:I

    .line 247
    iget v1, p1, LYD;->m:I

    iput v1, v0, LYD;->m:I

    .line 248
    iget v1, p1, LYD;->n:I

    iput v1, v0, LYD;->n:I

    .line 249
    iget v1, p1, LYD;->o:I

    iput v1, v0, LYD;->o:I

    .line 250
    iget v1, p1, LYD;->p:I

    iput v1, v0, LYD;->p:I

    .line 251
    iget v1, p1, LYD;->q:I

    iput v1, v0, LYD;->q:I

    .line 252
    iget v1, p1, LYD;->r:F

    iput v1, v0, LYD;->r:F

    .line 253
    iget v1, p1, LYD;->s:I

    iput v1, v0, LYD;->s:I

    .line 254
    iget v1, p1, LYD;->t:I

    iput v1, v0, LYD;->t:I

    .line 255
    iget v1, p1, LYD;->u:I

    iput v1, v0, LYD;->u:I

    .line 256
    iget v1, p1, LYD;->v:I

    iput v1, v0, LYD;->v:I

    .line 257
    iget v1, p1, LYD;->w:I

    iput v1, v0, LYD;->w:I

    .line 258
    iget v1, p1, LYD;->x:I

    iput v1, v0, LYD;->x:I

    .line 259
    iget v1, p1, LYD;->y:I

    iput v1, v0, LYD;->y:I

    .line 260
    iget v1, p1, LYD;->z:I

    iput v1, v0, LYD;->z:I

    .line 261
    iget v1, p1, LYD;->A:I

    iput v1, v0, LYD;->A:I

    .line 262
    iget v1, p1, LYD;->B:I

    iput v1, v0, LYD;->B:I

    .line 263
    iget v1, p1, LYD;->C:I

    iput v1, v0, LYD;->C:I

    .line 264
    iget v1, p1, LYD;->D:I

    iput v1, v0, LYD;->D:I

    .line 265
    iget v1, p1, LYD;->E:F

    iput v1, v0, LYD;->E:F

    .line 266
    iget v1, p1, LYD;->F:F

    iput v1, v0, LYD;->F:F

    .line 267
    iget-object v1, p1, LYD;->G:Ljava/lang/String;

    iput-object v1, v0, LYD;->G:Ljava/lang/String;

    .line 268
    iget v1, p1, LYD;->H:F

    iput v1, v0, LYD;->H:F

    .line 269
    iget v1, p1, LYD;->I:F

    iput v1, v0, LYD;->I:F

    .line 270
    iget v1, p1, LYD;->J:I

    iput v1, v0, LYD;->J:I

    .line 271
    iget v1, p1, LYD;->K:I

    iput v1, v0, LYD;->K:I

    .line 272
    iget-boolean v1, p1, LYD;->W:Z

    iput-boolean v1, v0, LYD;->W:Z

    .line 273
    iget-boolean v1, p1, LYD;->X:Z

    iput-boolean v1, v0, LYD;->X:Z

    .line 274
    iget v1, p1, LYD;->L:I

    iput v1, v0, LYD;->L:I

    .line 275
    iget v1, p1, LYD;->M:I

    iput v1, v0, LYD;->M:I

    .line 276
    iget v1, p1, LYD;->N:I

    iput v1, v0, LYD;->N:I

    .line 277
    iget v1, p1, LYD;->P:I

    iput v1, v0, LYD;->P:I

    .line 278
    iget v1, p1, LYD;->O:I

    iput v1, v0, LYD;->O:I

    .line 279
    iget v1, p1, LYD;->Q:I

    iput v1, v0, LYD;->Q:I

    .line 280
    iget v1, p1, LYD;->R:F

    iput v1, v0, LYD;->R:F

    .line 281
    iget v1, p1, LYD;->S:F

    iput v1, v0, LYD;->S:F

    .line 282
    iget v1, p1, LYD;->T:I

    iput v1, v0, LYD;->T:I

    .line 283
    iget v1, p1, LYD;->U:I

    iput v1, v0, LYD;->U:I

    .line 284
    iget v1, p1, LYD;->V:I

    iput v1, v0, LYD;->V:I

    .line 285
    iget-boolean v1, p1, LYD;->a0:Z

    iput-boolean v1, v0, LYD;->a0:Z

    .line 286
    iget-boolean v1, p1, LYD;->b0:Z

    iput-boolean v1, v0, LYD;->b0:Z

    .line 287
    iget-boolean v1, p1, LYD;->c0:Z

    iput-boolean v1, v0, LYD;->c0:Z

    .line 288
    iget-boolean v1, p1, LYD;->d0:Z

    iput-boolean v1, v0, LYD;->d0:Z

    .line 289
    iget v1, p1, LYD;->f0:I

    iput v1, v0, LYD;->f0:I

    .line 290
    iget v1, p1, LYD;->g0:I

    iput v1, v0, LYD;->g0:I

    .line 291
    iget v1, p1, LYD;->h0:I

    iput v1, v0, LYD;->h0:I

    .line 292
    iget v1, p1, LYD;->i0:I

    iput v1, v0, LYD;->i0:I

    .line 293
    iget v1, p1, LYD;->j0:I

    iput v1, v0, LYD;->j0:I

    .line 294
    iget v1, p1, LYD;->k0:I

    iput v1, v0, LYD;->k0:I

    .line 295
    iget v1, p1, LYD;->l0:F

    iput v1, v0, LYD;->l0:F

    .line 296
    iget-object v1, p1, LYD;->Y:Ljava/lang/String;

    iput-object v1, v0, LYD;->Y:Ljava/lang/String;

    .line 297
    iget v1, p1, LYD;->Z:I

    iput v1, v0, LYD;->Z:I

    .line 298
    iget-object p1, p1, LYD;->p0:LmE;

    iput-object p1, v0, LYD;->p0:LmE;

    return-object v0
.end method

.method public getMaxHeight()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    return v0
.end method

.method public getMaxWidth()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    return v0
.end method

.method public getMinHeight()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    return v0
.end method

.method public getMinWidth()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    return v0
.end method

.method public getOptimizationLevel()I
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:LnE;

    iget v0, v0, LnE;->D0:I

    return v0
.end method

.method public getSceneString()Ljava/lang/String;
    .locals 9

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:LnE;

    iget-object v2, v1, LmE;->j:Ljava/lang/String;

    const/4 v3, -0x1

    if-nez v2, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    if-eq v2, v3, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, LmE;->j:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const-string v2, "parent"

    iput-object v2, v1, LmE;->j:Ljava/lang/String;

    :cond_1
    :goto_0
    iget-object v2, v1, LmE;->h0:Ljava/lang/String;

    const-string v4, " setDebugName "

    const-string v5, "ConstraintLayout"

    if-nez v2, :cond_2

    iget-object v2, v1, LmE;->j:Ljava/lang/String;

    iput-object v2, v1, LmE;->h0:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v6, v1, LmE;->h0:Ljava/lang/String;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v5, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    iget-object v2, v1, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LmE;

    iget-object v7, v6, LmE;->f0:Landroid/view/View;

    if-eqz v7, :cond_3

    iget-object v8, v6, LmE;->j:Ljava/lang/String;

    if-nez v8, :cond_4

    invoke-virtual {v7}, Landroid/view/View;->getId()I

    move-result v7

    if-eq v7, v3, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v6, LmE;->j:Ljava/lang/String;

    :cond_4
    iget-object v7, v6, LmE;->h0:Ljava/lang/String;

    if-nez v7, :cond_3

    iget-object v7, v6, LmE;->j:Ljava/lang/String;

    iput-object v7, v6, LmE;->h0:Ljava/lang/String;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v6, v6, LmE;->h0:Ljava/lang/String;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_5
    invoke-virtual {v1, v0}, LnE;->n(Ljava/lang/StringBuilder;)V

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final j(I)V
    .locals 12

    new-instance v0, Lgz2;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/16 v2, 0x9

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3}, Lgz2;-><init>(IC)V

    new-instance v2, Landroid/util/SparseArray;

    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    iput-object v2, v0, Lgz2;->b:Ljava/lang/Object;

    new-instance v2, Landroid/util/SparseArray;

    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    iput-object v2, v0, Lgz2;->c:Ljava/lang/Object;

    const-string v2, "Error parsing resource: "

    const-string v3, "ConstraintLayoutStates"

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4, p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v4

    :try_start_0
    invoke-interface {v4}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v5

    const/4 v6, 0x0

    :goto_0
    const/4 v7, 0x1

    if-eq v5, v7, :cond_6

    const/4 v8, 0x2

    if-eq v5, v8, :cond_0

    goto/16 :goto_3

    :cond_0
    invoke-interface {v4}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v9

    const/4 v10, 0x4

    const/4 v11, 0x3

    sparse-switch v9, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v7, "Variant"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    move v7, v11

    goto :goto_2

    :catch_0
    move-exception v1

    goto :goto_4

    :catch_1
    move-exception v1

    goto/16 :goto_5

    :sswitch_1
    const-string v7, "layoutDescription"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/4 v7, 0x0

    goto :goto_2

    :sswitch_2
    const-string v9, "StateSet"

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_2

    :sswitch_3
    const-string v7, "State"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    move v7, v8

    goto :goto_2

    :sswitch_4
    const-string v7, "ConstraintSet"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    move v7, v10

    goto :goto_2

    :cond_1
    :goto_1
    const/4 v7, -0x1

    :goto_2
    if-eq v7, v8, :cond_4

    if-eq v7, v11, :cond_3

    if-eq v7, v10, :cond_2

    goto :goto_3

    :cond_2
    invoke-virtual {v0, v1, v4}, Lgz2;->r(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    goto :goto_3

    :cond_3
    new-instance v5, LaE;

    invoke-direct {v5, v1, v4}, LaE;-><init>(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    if-eqz v6, :cond_5

    iget-object v7, v6, LAd1;->c:Ljava/lang/Object;

    check-cast v7, Ljava/util/ArrayList;

    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_4
    new-instance v5, LAd1;

    invoke-direct {v5, v1, v4}, LAd1;-><init>(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    iget-object v6, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v6, Landroid/util/SparseArray;

    iget v7, v5, LAd1;->a:I

    invoke-virtual {v6, v7, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move-object v6, v5

    :cond_5
    :goto_3
    invoke-interface {v4}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v5
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :goto_4
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1, v1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_6

    :goto_5
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1, v1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_6
    :goto_6
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Lgz2;

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x50764adb -> :sswitch_4
        0x4c7d471 -> :sswitch_3
        0x526c4e31 -> :sswitch_2
        0x62ce7272 -> :sswitch_1
        0x7155a865 -> :sswitch_0
    .end sparse-switch
.end method

.method public final k(LnE;III)V
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    invoke-static/range {p3 .. p3}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v3

    invoke-static/range {p3 .. p3}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v4

    invoke-static/range {p4 .. p4}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v5

    invoke-static/range {p4 .. p4}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v6

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v7

    const/4 v8, 0x0

    invoke-static {v8, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v9

    invoke-static {v8, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    add-int v10, v7, v9

    invoke-direct {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->getPaddingWidth()I

    move-result v11

    iget-object v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->o:LZD;

    iput v7, v12, LZD;->b:I

    iput v9, v12, LZD;->c:I

    iput v11, v12, LZD;->d:I

    iput v10, v12, LZD;->e:I

    move/from16 v9, p3

    iput v9, v12, LZD;->f:I

    move/from16 v9, p4

    iput v9, v12, LZD;->g:I

    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    move-result v9

    invoke-static {v8, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    invoke-virtual {v0}, Landroid/view/View;->getPaddingEnd()I

    move-result v13

    invoke-static {v8, v13}, Ljava/lang/Math;->max(II)I

    move-result v13

    const/4 v14, 0x1

    if-gtz v9, :cond_1

    if-lez v13, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v9

    invoke-static {v8, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    goto :goto_1

    :cond_1
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v15

    invoke-virtual {v15}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v15

    iget v15, v15, Landroid/content/pm/ApplicationInfo;->flags:I

    const/high16 v16, 0x400000

    and-int v15, v15, v16

    if-eqz v15, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v15

    if-ne v14, v15, :cond_2

    move v9, v13

    :cond_2
    :goto_1
    sub-int/2addr v4, v11

    sub-int/2addr v6, v10

    iget v10, v12, LZD;->e:I

    iget v11, v12, LZD;->d:I

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v12

    const/high16 v15, 0x40000000    # 2.0f

    const/high16 v13, -0x80000000

    if-eq v3, v13, :cond_6

    if-eqz v3, :cond_4

    if-eq v3, v15, :cond_3

    move/from16 v17, v8

    goto :goto_4

    :cond_3
    iget v14, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    sub-int/2addr v14, v11

    invoke-static {v14, v4}, Ljava/lang/Math;->min(II)I

    move-result v14

    move/from16 v17, v14

    const/4 v14, 0x1

    goto :goto_4

    :cond_4
    if-nez v12, :cond_5

    iget v14, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    invoke-static {v8, v14}, Ljava/lang/Math;->max(II)I

    move-result v14

    :goto_2
    move/from16 v17, v14

    :goto_3
    const/4 v14, 0x2

    goto :goto_4

    :cond_5
    move/from16 v17, v8

    goto :goto_3

    :cond_6
    if-nez v12, :cond_7

    iget v14, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    invoke-static {v8, v14}, Ljava/lang/Math;->max(II)I

    move-result v14

    goto :goto_2

    :cond_7
    move/from16 v17, v4

    goto :goto_3

    :goto_4
    if-eq v5, v13, :cond_b

    if-eqz v5, :cond_9

    if-eq v5, v15, :cond_8

    move v13, v8

    :goto_5
    const/4 v12, 0x1

    goto :goto_8

    :cond_8
    iget v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    sub-int/2addr v12, v10

    invoke-static {v12, v6}, Ljava/lang/Math;->min(II)I

    move-result v12

    move v13, v12

    goto :goto_5

    :cond_9
    if-nez v12, :cond_a

    iget v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    invoke-static {v8, v12}, Ljava/lang/Math;->max(II)I

    move-result v12

    :goto_6
    move v13, v12

    :goto_7
    const/4 v12, 0x2

    goto :goto_8

    :cond_a
    move v13, v8

    goto :goto_7

    :cond_b
    if-nez v12, :cond_c

    iget v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    invoke-static {v8, v12}, Ljava/lang/Math;->max(II)I

    move-result v12

    goto :goto_6

    :cond_c
    move v13, v6

    goto :goto_7

    :goto_8
    invoke-virtual {v1}, LmE;->q()I

    move-result v15

    iget-object v8, v1, LmE;->C:[I

    move-object/from16 v19, v8

    iget-object v8, v1, LnE;->s0:LjR;

    move/from16 v20, v10

    move/from16 v10, v17

    if-ne v10, v15, :cond_d

    invoke-virtual {v1}, LmE;->k()I

    move-result v15

    if-eq v13, v15, :cond_e

    :cond_d
    const/4 v15, 0x1

    goto :goto_a

    :cond_e
    const/16 p4, 0x1

    :goto_9
    const/4 v15, 0x0

    goto :goto_b

    :goto_a
    iput-boolean v15, v8, LjR;->c:Z

    move/from16 p4, v15

    goto :goto_9

    :goto_b
    iput v15, v1, LmE;->Y:I

    iput v15, v1, LmE;->Z:I

    move/from16 v18, v15

    iget v15, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    sub-int/2addr v15, v11

    aput v15, v19, v18

    iget v15, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    sub-int v15, v15, v20

    aput v15, v19, p4

    move/from16 v15, v18

    iput v15, v1, LmE;->b0:I

    iput v15, v1, LmE;->c0:I

    invoke-virtual {v1, v14}, LmE;->M(I)V

    invoke-virtual {v1, v10}, LmE;->O(I)V

    invoke-virtual {v1, v12}, LmE;->N(I)V

    invoke-virtual {v1, v13}, LmE;->L(I)V

    iget v10, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    sub-int/2addr v10, v11

    if-gez v10, :cond_f

    iput v15, v1, LmE;->b0:I

    goto :goto_c

    :cond_f
    iput v10, v1, LmE;->b0:I

    :goto_c
    iget v10, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    sub-int v10, v10, v20

    if-gez v10, :cond_10

    iput v15, v1, LmE;->c0:I

    goto :goto_d

    :cond_10
    iput v10, v1, LmE;->c0:I

    :goto_d
    iput v9, v1, LnE;->x0:I

    iput v7, v1, LnE;->y0:I

    iget-object v7, v1, LnE;->r0:LHS;

    iget-object v9, v7, LHS;->c:Ljava/lang/Object;

    check-cast v9, LnE;

    iget-object v10, v7, LHS;->a:Ljava/lang/Object;

    check-cast v10, Ljava/util/ArrayList;

    iget-object v11, v1, LnE;->u0:LZD;

    iget-object v12, v1, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    move-result v12

    invoke-virtual {v1}, LmE;->q()I

    move-result v13

    invoke-virtual {v1}, LmE;->k()I

    move-result v14

    const/16 v15, 0x80

    invoke-static {v2, v15}, LIK1;->X(II)Z

    move-result v15

    const/16 v0, 0x40

    if-nez v15, :cond_12

    invoke-static {v2, v0}, LIK1;->X(II)Z

    move-result v2

    if-eqz v2, :cond_11

    goto :goto_e

    :cond_11
    const/4 v2, 0x0

    goto :goto_f

    :cond_12
    :goto_e
    const/4 v2, 0x1

    :goto_f
    const/16 v17, 0x0

    if-eqz v2, :cond_1b

    const/4 v0, 0x0

    :goto_10
    if-ge v0, v12, :cond_1b

    move/from16 v21, v2

    iget-object v2, v1, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LmE;

    move/from16 v22, v0

    iget-object v0, v2, LmE;->p0:[I

    move-object/from16 v23, v0

    const/16 v18, 0x0

    aget v0, v23, v18

    move/from16 v24, v12

    const/4 v12, 0x3

    if-ne v0, v12, :cond_13

    const/16 v26, 0x1

    :goto_11
    const/16 v25, 0x1

    goto :goto_12

    :cond_13
    const/16 v26, 0x0

    goto :goto_11

    :goto_12
    aget v0, v23, v25

    if-ne v0, v12, :cond_14

    const/4 v0, 0x1

    goto :goto_13

    :cond_14
    const/4 v0, 0x0

    :goto_13
    if-eqz v26, :cond_15

    if-eqz v0, :cond_15

    iget v0, v2, LmE;->W:F

    cmpl-float v0, v0, v17

    if-lez v0, :cond_15

    const/4 v0, 0x1

    goto :goto_14

    :cond_15
    const/4 v0, 0x0

    :goto_14
    invoke-virtual {v2}, LmE;->x()Z

    move-result v12

    if-eqz v12, :cond_17

    if-eqz v0, :cond_17

    :cond_16
    :goto_15
    const/high16 v0, 0x40000000    # 2.0f

    const/16 v21, 0x0

    goto :goto_16

    :cond_17
    invoke-virtual {v2}, LmE;->y()Z

    move-result v12

    if-eqz v12, :cond_18

    if-eqz v0, :cond_18

    goto :goto_15

    :cond_18
    instance-of v0, v2, Lz90;

    if-eqz v0, :cond_19

    goto :goto_15

    :cond_19
    invoke-virtual {v2}, LmE;->x()Z

    move-result v0

    if-nez v0, :cond_16

    invoke-virtual {v2}, LmE;->y()Z

    move-result v0

    if-eqz v0, :cond_1a

    goto :goto_15

    :cond_1a
    add-int/lit8 v0, v22, 0x1

    move/from16 v2, v21

    move/from16 v12, v24

    goto :goto_10

    :cond_1b
    move/from16 v21, v2

    move/from16 v24, v12

    const/high16 v0, 0x40000000    # 2.0f

    :goto_16
    if-ne v3, v0, :cond_1c

    if-eq v5, v0, :cond_1d

    :cond_1c
    if-eqz v15, :cond_1e

    :cond_1d
    const/4 v0, 0x1

    goto :goto_17

    :cond_1e
    const/4 v0, 0x0

    :goto_17
    and-int v0, v21, v0

    if-eqz v0, :cond_3e

    const/16 v18, 0x0

    aget v12, v19, v18

    invoke-static {v12, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    const/4 v12, 0x1

    aget v2, v19, v12

    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    move-result v2

    const/high16 v6, 0x40000000    # 2.0f

    if-ne v3, v6, :cond_20

    invoke-virtual {v1}, LmE;->q()I

    move-result v6

    if-eq v6, v4, :cond_1f

    invoke-virtual {v1, v4}, LmE;->O(I)V

    iget-object v4, v1, LnE;->s0:LjR;

    iput-boolean v12, v4, LjR;->b:Z

    :cond_1f
    const/high16 v6, 0x40000000    # 2.0f

    :cond_20
    if-ne v5, v6, :cond_21

    invoke-virtual {v1}, LmE;->k()I

    move-result v4

    if-eq v4, v2, :cond_21

    invoke-virtual {v1, v2}, LmE;->L(I)V

    iget-object v2, v1, LnE;->s0:LjR;

    iput-boolean v12, v2, LjR;->b:Z

    :cond_21
    if-ne v3, v6, :cond_37

    if-ne v5, v6, :cond_37

    iget-object v2, v8, LjR;->e:Ljava/util/ArrayList;

    iget-object v4, v8, LjR;->a:LnE;

    iget-boolean v6, v8, LjR;->b:Z

    if-nez v6, :cond_23

    iget-boolean v6, v8, LjR;->c:Z

    if-eqz v6, :cond_22

    goto :goto_18

    :cond_22
    move/from16 v19, v0

    const/4 v0, 0x0

    goto :goto_1a

    :cond_23
    :goto_18
    iget-object v6, v4, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_19
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_24

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LmE;

    invoke-virtual {v12}, LmE;->h()V

    move/from16 v19, v0

    const/4 v0, 0x0

    iput-boolean v0, v12, LmE;->a:Z

    iget-object v0, v12, LmE;->d:Ldl0;

    invoke-virtual {v0}, Ldl0;->n()V

    iget-object v0, v12, LmE;->e:LKm2;

    invoke-virtual {v0}, LKm2;->m()V

    move/from16 v0, v19

    goto :goto_19

    :cond_24
    move/from16 v19, v0

    invoke-virtual {v4}, LmE;->h()V

    const/4 v0, 0x0

    iput-boolean v0, v4, LmE;->a:Z

    iget-object v6, v4, LmE;->d:Ldl0;

    invoke-virtual {v6}, Ldl0;->n()V

    iget-object v6, v4, LmE;->e:LKm2;

    invoke-virtual {v6}, LKm2;->m()V

    iput-boolean v0, v8, LjR;->c:Z

    :goto_1a
    iget-object v6, v8, LjR;->d:LnE;

    invoke-virtual {v8, v6}, LjR;->b(LnE;)V

    iput v0, v4, LmE;->Y:I

    iget-object v6, v4, LmE;->p0:[I

    iput v0, v4, LmE;->Z:I

    invoke-virtual {v4, v0}, LmE;->j(I)I

    move-result v12

    move-object/from16 v22, v2

    const/4 v0, 0x1

    invoke-virtual {v4, v0}, LmE;->j(I)I

    move-result v2

    iget-boolean v0, v8, LjR;->b:Z

    if-eqz v0, :cond_25

    invoke-virtual {v8}, LjR;->c()V

    :cond_25
    invoke-virtual {v4}, LmE;->r()I

    move-result v0

    move-object/from16 v23, v6

    invoke-virtual {v4}, LmE;->s()I

    move-result v6

    move-object/from16 v25, v11

    iget-object v11, v4, LmE;->d:Ldl0;

    iget-object v11, v11, LWs2;->h:LkR;

    invoke-virtual {v11, v0}, LkR;->d(I)V

    iget-object v11, v4, LmE;->e:LKm2;

    iget-object v11, v11, LWs2;->h:LkR;

    invoke-virtual {v11, v6}, LkR;->d(I)V

    invoke-virtual {v8}, LjR;->g()V

    const/4 v11, 0x2

    if-eq v12, v11, :cond_28

    if-ne v2, v11, :cond_26

    goto :goto_1c

    :cond_26
    move/from16 v26, v0

    :cond_27
    const/4 v11, 0x1

    :goto_1b
    const/16 v18, 0x0

    goto :goto_1e

    :cond_28
    :goto_1c
    if-eqz v15, :cond_2a

    invoke-virtual/range {v22 .. v22}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_29
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v26

    if-eqz v26, :cond_2a

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v26

    check-cast v26, LWs2;

    invoke-virtual/range {v26 .. v26}, LWs2;->k()Z

    move-result v26

    if-nez v26, :cond_29

    const/4 v15, 0x0

    :cond_2a
    if-eqz v15, :cond_2b

    const/4 v11, 0x2

    if-ne v12, v11, :cond_2b

    const/4 v11, 0x1

    invoke-virtual {v4, v11}, LmE;->M(I)V

    move/from16 v26, v0

    const/4 v11, 0x0

    invoke-virtual {v8, v4, v11}, LjR;->d(LnE;I)I

    move-result v0

    invoke-virtual {v4, v0}, LmE;->O(I)V

    iget-object v0, v4, LmE;->d:Ldl0;

    iget-object v0, v0, LWs2;->e:LOT;

    invoke-virtual {v4}, LmE;->q()I

    move-result v11

    invoke-virtual {v0, v11}, LOT;->d(I)V

    goto :goto_1d

    :cond_2b
    move/from16 v26, v0

    :goto_1d
    if-eqz v15, :cond_27

    const/4 v11, 0x2

    if-ne v2, v11, :cond_27

    const/4 v11, 0x1

    invoke-virtual {v4, v11}, LmE;->N(I)V

    invoke-virtual {v8, v4, v11}, LjR;->d(LnE;I)I

    move-result v0

    invoke-virtual {v4, v0}, LmE;->L(I)V

    iget-object v0, v4, LmE;->e:LKm2;

    iget-object v0, v0, LWs2;->e:LOT;

    invoke-virtual {v4}, LmE;->k()I

    move-result v15

    invoke-virtual {v0, v15}, LOT;->d(I)V

    goto :goto_1b

    :goto_1e
    aget v0, v23, v18

    if-eq v0, v11, :cond_2d

    const/4 v11, 0x4

    if-ne v0, v11, :cond_2c

    goto :goto_1f

    :cond_2c
    const/4 v0, 0x0

    goto :goto_20

    :cond_2d
    :goto_1f
    invoke-virtual {v4}, LmE;->q()I

    move-result v0

    add-int v0, v0, v26

    iget-object v11, v4, LmE;->d:Ldl0;

    iget-object v11, v11, LWs2;->i:LkR;

    invoke-virtual {v11, v0}, LkR;->d(I)V

    iget-object v11, v4, LmE;->d:Ldl0;

    iget-object v11, v11, LWs2;->e:LOT;

    sub-int v0, v0, v26

    invoke-virtual {v11, v0}, LOT;->d(I)V

    invoke-virtual {v8}, LjR;->g()V

    const/4 v11, 0x1

    aget v0, v23, v11

    if-eq v0, v11, :cond_2e

    const/4 v11, 0x4

    if-ne v0, v11, :cond_2f

    :cond_2e
    invoke-virtual {v4}, LmE;->k()I

    move-result v0

    add-int/2addr v0, v6

    iget-object v11, v4, LmE;->e:LKm2;

    iget-object v11, v11, LWs2;->i:LkR;

    invoke-virtual {v11, v0}, LkR;->d(I)V

    iget-object v11, v4, LmE;->e:LKm2;

    iget-object v11, v11, LWs2;->e:LOT;

    sub-int/2addr v0, v6

    invoke-virtual {v11, v0}, LOT;->d(I)V

    :cond_2f
    invoke-virtual {v8}, LjR;->g()V

    const/4 v0, 0x1

    :goto_20
    invoke-virtual/range {v22 .. v22}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_21
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_31

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LWs2;

    iget-object v11, v8, LWs2;->b:LmE;

    if-ne v11, v4, :cond_30

    iget-boolean v11, v8, LWs2;->g:Z

    if-nez v11, :cond_30

    goto :goto_21

    :cond_30
    invoke-virtual {v8}, LWs2;->e()V

    goto :goto_21

    :cond_31
    invoke-virtual/range {v22 .. v22}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_32
    :goto_22
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_36

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LWs2;

    if-nez v0, :cond_33

    iget-object v11, v8, LWs2;->b:LmE;

    if-ne v11, v4, :cond_33

    goto :goto_22

    :cond_33
    iget-object v11, v8, LWs2;->h:LkR;

    iget-boolean v11, v11, LkR;->j:Z

    if-nez v11, :cond_34

    :goto_23
    const/4 v0, 0x0

    goto :goto_24

    :cond_34
    iget-object v11, v8, LWs2;->i:LkR;

    iget-boolean v11, v11, LkR;->j:Z

    if-nez v11, :cond_35

    instance-of v11, v8, LXi0;

    if-nez v11, :cond_35

    goto :goto_23

    :cond_35
    iget-object v11, v8, LWs2;->e:LOT;

    iget-boolean v11, v11, LkR;->j:Z

    if-nez v11, :cond_32

    instance-of v11, v8, Lgv;

    if-nez v11, :cond_32

    instance-of v8, v8, LXi0;

    if-nez v8, :cond_32

    goto :goto_23

    :cond_36
    const/4 v0, 0x1

    :goto_24
    invoke-virtual {v4, v12}, LmE;->M(I)V

    invoke-virtual {v4, v2}, LmE;->N(I)V

    move v2, v0

    const/4 v0, 0x2

    const/high16 v6, 0x40000000    # 2.0f

    goto/16 :goto_28

    :cond_37
    move/from16 v19, v0

    move-object/from16 v25, v11

    iget-object v0, v8, LjR;->a:LnE;

    iget-boolean v2, v8, LjR;->b:Z

    if-eqz v2, :cond_39

    iget-object v2, v0, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_25
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_38

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LmE;

    invoke-virtual {v4}, LmE;->h()V

    const/4 v11, 0x0

    iput-boolean v11, v4, LmE;->a:Z

    iget-object v6, v4, LmE;->d:Ldl0;

    iget-object v12, v6, LWs2;->e:LOT;

    iput-boolean v11, v12, LkR;->j:Z

    iput-boolean v11, v6, LWs2;->g:Z

    invoke-virtual {v6}, Ldl0;->n()V

    iget-object v4, v4, LmE;->e:LKm2;

    iget-object v6, v4, LWs2;->e:LOT;

    iput-boolean v11, v6, LkR;->j:Z

    iput-boolean v11, v4, LWs2;->g:Z

    invoke-virtual {v4}, LKm2;->m()V

    goto :goto_25

    :cond_38
    const/4 v11, 0x0

    invoke-virtual {v0}, LmE;->h()V

    iput-boolean v11, v0, LmE;->a:Z

    iget-object v2, v0, LmE;->d:Ldl0;

    iget-object v4, v2, LWs2;->e:LOT;

    iput-boolean v11, v4, LkR;->j:Z

    iput-boolean v11, v2, LWs2;->g:Z

    invoke-virtual {v2}, Ldl0;->n()V

    iget-object v2, v0, LmE;->e:LKm2;

    iget-object v4, v2, LWs2;->e:LOT;

    iput-boolean v11, v4, LkR;->j:Z

    iput-boolean v11, v2, LWs2;->g:Z

    invoke-virtual {v2}, LKm2;->m()V

    invoke-virtual {v8}, LjR;->c()V

    goto :goto_26

    :cond_39
    const/4 v11, 0x0

    :goto_26
    iget-object v2, v8, LjR;->d:LnE;

    invoke-virtual {v8, v2}, LjR;->b(LnE;)V

    iput v11, v0, LmE;->Y:I

    iput v11, v0, LmE;->Z:I

    iget-object v2, v0, LmE;->d:Ldl0;

    iget-object v2, v2, LWs2;->h:LkR;

    invoke-virtual {v2, v11}, LkR;->d(I)V

    iget-object v0, v0, LmE;->e:LKm2;

    iget-object v0, v0, LWs2;->h:LkR;

    invoke-virtual {v0, v11}, LkR;->d(I)V

    const/high16 v6, 0x40000000    # 2.0f

    if-ne v3, v6, :cond_3a

    invoke-virtual {v1, v11, v15}, LnE;->T(IZ)Z

    move-result v0

    move v2, v0

    const/4 v0, 0x1

    goto :goto_27

    :cond_3a
    const/4 v0, 0x0

    const/4 v2, 0x1

    :goto_27
    if-ne v5, v6, :cond_3b

    const/4 v11, 0x1

    invoke-virtual {v1, v11, v15}, LnE;->T(IZ)Z

    move-result v4

    and-int/2addr v2, v4

    add-int/lit8 v0, v0, 0x1

    :cond_3b
    :goto_28
    if-eqz v2, :cond_3f

    if-ne v3, v6, :cond_3c

    const/4 v3, 0x1

    goto :goto_29

    :cond_3c
    const/4 v3, 0x0

    :goto_29
    if-ne v5, v6, :cond_3d

    const/4 v4, 0x1

    goto :goto_2a

    :cond_3d
    const/4 v4, 0x0

    :goto_2a
    invoke-virtual {v1, v3, v4}, LnE;->P(ZZ)V

    goto :goto_2b

    :cond_3e
    move/from16 v19, v0

    move-object/from16 v25, v11

    const/4 v0, 0x0

    const/4 v2, 0x0

    :cond_3f
    :goto_2b
    if-eqz v2, :cond_41

    const/4 v11, 0x2

    if-eq v0, v11, :cond_40

    goto :goto_2c

    :cond_40
    return-void

    :cond_41
    :goto_2c
    iget v0, v1, LnE;->D0:I

    if-lez v24, :cond_4f

    iget-object v2, v1, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/16 v3, 0x40

    invoke-virtual {v1, v3}, LnE;->W(I)Z

    move-result v3

    iget-object v4, v1, LnE;->u0:LZD;

    const/4 v15, 0x0

    :goto_2d
    if-ge v15, v2, :cond_4d

    iget-object v5, v1, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v5, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LmE;

    instance-of v6, v5, LWi0;

    if-eqz v6, :cond_42

    :goto_2e
    move/from16 v16, v2

    const/4 v12, 0x3

    goto/16 :goto_31

    :cond_42
    instance-of v6, v5, Lcm;

    if-eqz v6, :cond_43

    goto :goto_2e

    :cond_43
    iget-boolean v6, v5, LmE;->F:Z

    if-eqz v6, :cond_44

    goto :goto_2e

    :cond_44
    if-eqz v3, :cond_45

    iget-object v6, v5, LmE;->d:Ldl0;

    if-eqz v6, :cond_45

    iget-object v8, v5, LmE;->e:LKm2;

    if-eqz v8, :cond_45

    iget-object v6, v6, LWs2;->e:LOT;

    iget-boolean v6, v6, LkR;->j:Z

    if-eqz v6, :cond_45

    iget-object v6, v8, LWs2;->e:LOT;

    iget-boolean v6, v6, LkR;->j:Z

    if-eqz v6, :cond_45

    goto :goto_2e

    :cond_45
    const/4 v11, 0x0

    invoke-virtual {v5, v11}, LmE;->j(I)I

    move-result v6

    const/4 v11, 0x1

    invoke-virtual {v5, v11}, LmE;->j(I)I

    move-result v8

    const/4 v12, 0x3

    move/from16 v16, v2

    if-ne v6, v12, :cond_46

    iget v2, v5, LmE;->r:I

    if-eq v2, v11, :cond_46

    if-ne v8, v12, :cond_46

    iget v2, v5, LmE;->s:I

    if-eq v2, v11, :cond_46

    move v2, v11

    goto :goto_2f

    :cond_46
    const/4 v2, 0x0

    :goto_2f
    if-nez v2, :cond_4a

    invoke-virtual {v1, v11}, LnE;->W(I)Z

    move-result v12

    if-eqz v12, :cond_4a

    instance-of v11, v5, Lz90;

    if-nez v11, :cond_4a

    const/4 v12, 0x3

    if-ne v6, v12, :cond_47

    iget v11, v5, LmE;->r:I

    if-nez v11, :cond_47

    if-eq v8, v12, :cond_47

    invoke-virtual {v5}, LmE;->x()Z

    move-result v11

    if-nez v11, :cond_47

    const/4 v2, 0x1

    :cond_47
    if-ne v8, v12, :cond_48

    iget v11, v5, LmE;->s:I

    if-nez v11, :cond_48

    if-eq v6, v12, :cond_48

    invoke-virtual {v5}, LmE;->x()Z

    move-result v11

    if-nez v11, :cond_48

    const/4 v2, 0x1

    :cond_48
    if-eq v6, v12, :cond_49

    if-ne v8, v12, :cond_4b

    :cond_49
    iget v6, v5, LmE;->W:F

    cmpl-float v6, v6, v17

    if-lez v6, :cond_4b

    const/4 v2, 0x1

    goto :goto_30

    :cond_4a
    const/4 v12, 0x3

    :cond_4b
    :goto_30
    if-eqz v2, :cond_4c

    goto :goto_31

    :cond_4c
    const/4 v11, 0x0

    invoke-virtual {v7, v11, v4, v5}, LHS;->K(ILZD;LmE;)Z

    :goto_31
    add-int/lit8 v15, v15, 0x1

    move/from16 v2, v16

    goto/16 :goto_2d

    :cond_4d
    iget-object v2, v4, LZD;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v3

    iget-object v4, v2, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    const/4 v15, 0x0

    :goto_32
    if-ge v15, v3, :cond_4e

    invoke-virtual {v2, v15}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    add-int/lit8 v15, v15, 0x1

    goto :goto_32

    :cond_4e
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lez v2, :cond_4f

    const/4 v15, 0x0

    :goto_33
    if-ge v15, v2, :cond_4f

    invoke-virtual {v4, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LWD;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v15, v15, 0x1

    goto :goto_33

    :cond_4f
    invoke-virtual {v7, v1}, LHS;->Z(LnE;)V

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v11, 0x0

    if-lez v24, :cond_50

    invoke-virtual {v7, v1, v11, v13, v14}, LHS;->W(LnE;III)V

    :cond_50
    if-lez v2, :cond_66

    iget-object v3, v1, LmE;->p0:[I

    aget v4, v3, v11

    const/4 v5, 0x2

    if-ne v4, v5, :cond_51

    const/4 v15, 0x1

    :goto_34
    const/4 v12, 0x1

    goto :goto_35

    :cond_51
    move v15, v11

    goto :goto_34

    :goto_35
    aget v3, v3, v12

    if-ne v3, v5, :cond_52

    const/4 v3, 0x1

    goto :goto_36

    :cond_52
    move v3, v11

    :goto_36
    invoke-virtual {v1}, LmE;->q()I

    move-result v4

    iget v5, v9, LmE;->b0:I

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-virtual {v1}, LmE;->k()I

    move-result v5

    iget v6, v9, LmE;->c0:I

    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    move-result v5

    move v6, v11

    move v8, v6

    :goto_37
    if-ge v6, v2, :cond_58

    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LmE;

    instance-of v11, v12, Lz90;

    if-nez v11, :cond_53

    move/from16 v16, v3

    move/from16 v17, v6

    move-object/from16 v3, v25

    goto/16 :goto_38

    :cond_53
    invoke-virtual {v12}, LmE;->q()I

    move-result v11

    invoke-virtual {v12}, LmE;->k()I

    move-result v9

    move/from16 v16, v3

    move/from16 v17, v6

    move-object/from16 v3, v25

    const/4 v6, 0x1

    invoke-virtual {v7, v6, v3, v12}, LHS;->K(ILZD;LmE;)Z

    move-result v20

    or-int v6, v8, v20

    invoke-virtual {v12}, LmE;->q()I

    move-result v8

    move/from16 v20, v6

    invoke-virtual {v12}, LmE;->k()I

    move-result v6

    if-eq v8, v11, :cond_55

    invoke-virtual {v12, v8}, LmE;->O(I)V

    if-eqz v15, :cond_54

    invoke-virtual {v12}, LmE;->r()I

    move-result v8

    iget v11, v12, LmE;->U:I

    add-int/2addr v8, v11

    if-le v8, v4, :cond_54

    invoke-virtual {v12}, LmE;->r()I

    move-result v8

    iget v11, v12, LmE;->U:I

    add-int/2addr v8, v11

    const/4 v11, 0x4

    invoke-virtual {v12, v11}, LmE;->i(I)LRD;

    move-result-object v20

    invoke-virtual/range {v20 .. v20}, LRD;->e()I

    move-result v11

    add-int/2addr v11, v8

    invoke-static {v4, v11}, Ljava/lang/Math;->max(II)I

    move-result v4

    :cond_54
    const/16 v20, 0x1

    :cond_55
    if-eq v6, v9, :cond_57

    invoke-virtual {v12, v6}, LmE;->L(I)V

    if-eqz v16, :cond_56

    invoke-virtual {v12}, LmE;->s()I

    move-result v6

    iget v8, v12, LmE;->V:I

    add-int/2addr v6, v8

    if-le v6, v5, :cond_56

    invoke-virtual {v12}, LmE;->s()I

    move-result v6

    iget v8, v12, LmE;->V:I

    add-int/2addr v6, v8

    const/4 v8, 0x5

    invoke-virtual {v12, v8}, LmE;->i(I)LRD;

    move-result-object v8

    invoke-virtual {v8}, LRD;->e()I

    move-result v8

    add-int/2addr v8, v6

    invoke-static {v5, v8}, Ljava/lang/Math;->max(II)I

    move-result v5

    :cond_56
    const/16 v20, 0x1

    :cond_57
    check-cast v12, Lz90;

    iget-boolean v6, v12, Lz90;->y0:Z

    or-int v6, v20, v6

    move v8, v6

    :goto_38
    add-int/lit8 v6, v17, 0x1

    move-object/from16 v25, v3

    move/from16 v3, v16

    const/4 v11, 0x0

    goto/16 :goto_37

    :cond_58
    move/from16 v16, v3

    const/4 v6, 0x0

    :goto_39
    move-object/from16 v3, v25

    const/4 v11, 0x2

    if-ge v6, v11, :cond_66

    move v9, v8

    const/4 v8, 0x0

    :goto_3a
    if-ge v8, v2, :cond_65

    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LmE;

    instance-of v11, v12, LWj0;

    if-eqz v11, :cond_5a

    instance-of v11, v12, Lz90;

    if-eqz v11, :cond_59

    goto :goto_3c

    :cond_59
    :goto_3b
    move/from16 v17, v2

    goto :goto_3d

    :cond_5a
    :goto_3c
    instance-of v11, v12, LWi0;

    if-eqz v11, :cond_5b

    goto :goto_3b

    :cond_5b
    iget v11, v12, LmE;->g0:I

    move/from16 v17, v2

    const/16 v2, 0x8

    if-ne v11, v2, :cond_5c

    goto :goto_3d

    :cond_5c
    if-eqz v19, :cond_5d

    iget-object v2, v12, LmE;->d:Ldl0;

    iget-object v2, v2, LWs2;->e:LOT;

    iget-boolean v2, v2, LkR;->j:Z

    if-eqz v2, :cond_5d

    iget-object v2, v12, LmE;->e:LKm2;

    iget-object v2, v2, LWs2;->e:LOT;

    iget-boolean v2, v2, LkR;->j:Z

    if-eqz v2, :cond_5d

    goto :goto_3d

    :cond_5d
    instance-of v2, v12, Lz90;

    if-eqz v2, :cond_5e

    :goto_3d
    move-object/from16 v25, v3

    move/from16 v23, v6

    move/from16 v20, v8

    const/4 v3, 0x4

    const/4 v6, 0x5

    goto/16 :goto_42

    :cond_5e
    invoke-virtual {v12}, LmE;->q()I

    move-result v2

    invoke-virtual {v12}, LmE;->k()I

    move-result v11

    move/from16 v20, v8

    iget v8, v12, LmE;->a0:I

    move/from16 v22, v9

    const/4 v9, 0x1

    if-ne v6, v9, :cond_5f

    const/4 v9, 0x2

    :cond_5f
    invoke-virtual {v7, v9, v3, v12}, LHS;->K(ILZD;LmE;)Z

    move-result v9

    or-int v9, v22, v9

    move-object/from16 v25, v3

    invoke-virtual {v12}, LmE;->q()I

    move-result v3

    move/from16 v23, v6

    invoke-virtual {v12}, LmE;->k()I

    move-result v6

    if-eq v3, v2, :cond_61

    invoke-virtual {v12, v3}, LmE;->O(I)V

    if-eqz v15, :cond_60

    invoke-virtual {v12}, LmE;->r()I

    move-result v2

    iget v3, v12, LmE;->U:I

    add-int/2addr v2, v3

    if-le v2, v4, :cond_60

    invoke-virtual {v12}, LmE;->r()I

    move-result v2

    iget v3, v12, LmE;->U:I

    add-int/2addr v2, v3

    const/4 v3, 0x4

    invoke-virtual {v12, v3}, LmE;->i(I)LRD;

    move-result-object v9

    invoke-virtual {v9}, LRD;->e()I

    move-result v9

    add-int/2addr v9, v2

    invoke-static {v4, v9}, Ljava/lang/Math;->max(II)I

    move-result v4

    goto :goto_3e

    :cond_60
    const/4 v3, 0x4

    :goto_3e
    const/4 v9, 0x1

    goto :goto_3f

    :cond_61
    const/4 v3, 0x4

    :goto_3f
    if-eq v6, v11, :cond_63

    invoke-virtual {v12, v6}, LmE;->L(I)V

    if-eqz v16, :cond_62

    invoke-virtual {v12}, LmE;->s()I

    move-result v2

    iget v6, v12, LmE;->V:I

    add-int/2addr v2, v6

    if-le v2, v5, :cond_62

    invoke-virtual {v12}, LmE;->s()I

    move-result v2

    iget v6, v12, LmE;->V:I

    add-int/2addr v2, v6

    const/4 v6, 0x5

    invoke-virtual {v12, v6}, LmE;->i(I)LRD;

    move-result-object v9

    invoke-virtual {v9}, LRD;->e()I

    move-result v9

    add-int/2addr v9, v2

    invoke-static {v5, v9}, Ljava/lang/Math;->max(II)I

    move-result v5

    goto :goto_40

    :cond_62
    const/4 v6, 0x5

    :goto_40
    const/4 v9, 0x1

    goto :goto_41

    :cond_63
    const/4 v6, 0x5

    :goto_41
    iget-boolean v2, v12, LmE;->E:Z

    if-eqz v2, :cond_64

    iget v2, v12, LmE;->a0:I

    if-eq v8, v2, :cond_64

    const/4 v9, 0x1

    :cond_64
    :goto_42
    add-int/lit8 v8, v20, 0x1

    move/from16 v2, v17

    move/from16 v6, v23

    move-object/from16 v3, v25

    const/4 v11, 0x2

    goto/16 :goto_3a

    :cond_65
    move/from16 v17, v2

    move-object/from16 v25, v3

    move/from16 v23, v6

    move/from16 v22, v9

    const/4 v3, 0x4

    const/4 v6, 0x5

    if-eqz v22, :cond_66

    add-int/lit8 v2, v23, 0x1

    invoke-virtual {v7, v1, v2, v13, v14}, LHS;->W(LnE;III)V

    move v6, v2

    move/from16 v2, v17

    const/4 v8, 0x0

    goto/16 :goto_39

    :cond_66
    iput v0, v1, LnE;->D0:I

    const/16 v0, 0x200

    invoke-virtual {v1, v0}, LnE;->W(I)Z

    move-result v0

    sput-boolean v0, LGO0;->q:Z

    return-void
.end method

.method public final l(LmE;LYD;Landroid/util/SparseArray;II)V
    .locals 2

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    invoke-virtual {v0, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {p3, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LmE;

    if-eqz p3, :cond_1

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p4

    instance-of p4, p4, LYD;

    if-eqz p4, :cond_1

    const/4 p4, 0x1

    iput-boolean p4, p2, LYD;->c0:Z

    const/4 v1, 0x6

    if-ne p5, v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, LYD;

    iput-boolean p4, v0, LYD;->c0:Z

    iget-object v0, v0, LYD;->p0:LmE;

    iput-boolean p4, v0, LmE;->E:Z

    :cond_0
    invoke-virtual {p1, v1}, LmE;->i(I)LRD;

    move-result-object v0

    invoke-virtual {p3, p5}, LmE;->i(I)LRD;

    move-result-object p3

    iget p5, p2, LYD;->D:I

    iget p2, p2, LYD;->C:I

    invoke-virtual {v0, p3, p5, p2, p4}, LRD;->b(LRD;IIZ)Z

    iput-boolean p4, p1, LmE;->E:Z

    const/4 p2, 0x3

    invoke-virtual {p1, p2}, LmE;->i(I)LRD;

    move-result-object p2

    invoke-virtual {p2}, LRD;->j()V

    const/4 p2, 0x5

    invoke-virtual {p1, p2}, LmE;->i(I)LRD;

    move-result-object p1

    invoke-virtual {p1}, LRD;->j()V

    :cond_1
    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 4

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p2

    const/4 p3, 0x0

    move p4, p3

    :goto_0
    if-ge p4, p1, :cond_1

    invoke-virtual {p0, p4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p5

    invoke-virtual {p5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, LYD;

    iget-object v1, v0, LYD;->p0:LmE;

    invoke-virtual {p5}, Landroid/view/View;->getVisibility()I

    move-result v2

    const/16 v3, 0x8

    if-ne v2, v3, :cond_0

    iget-boolean v2, v0, LYD;->d0:Z

    if-nez v2, :cond_0

    iget-boolean v0, v0, LYD;->e0:Z

    if-nez v0, :cond_0

    if-nez p2, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, LmE;->r()I

    move-result v0

    invoke-virtual {v1}, LmE;->s()I

    move-result v2

    invoke-virtual {v1}, LmE;->q()I

    move-result v3

    add-int/2addr v3, v0

    invoke-virtual {v1}, LmE;->k()I

    move-result v1

    add-int/2addr v1, v2

    invoke-virtual {p5, v0, v2, v3, v1}, Landroid/view/View;->layout(IIII)V

    :goto_1
    add-int/lit8 p4, p4, 0x1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_2

    :goto_2
    if-ge p3, p2, :cond_2

    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, LWD;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 p3, p3, 0x1

    goto :goto_2

    :cond_2
    return-void
.end method

.method public onMeasure(II)V
    .locals 34

    move-object/from16 v0, p0

    move/from16 v6, p1

    move/from16 v7, p2

    iget-boolean v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    iput-boolean v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-nez v1, :cond_1

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    move v2, v9

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->isLayoutRequested()Z

    move-result v3

    if-eqz v3, :cond_0

    iput-boolean v8, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    iget v1, v1, Landroid/content/pm/ApplicationInfo;->flags:I

    const/high16 v2, 0x400000

    and-int/2addr v1, v2

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v1

    if-ne v8, v1, :cond_2

    move v1, v8

    goto :goto_2

    :cond_2
    move v1, v9

    :goto_2
    iget-object v10, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:LnE;

    iput-boolean v1, v10, LnE;->v0:Z

    iget-boolean v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    if-eqz v1, :cond_50

    iput-boolean v9, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    move v2, v9

    :goto_3
    if-ge v2, v1, :cond_4

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->isLayoutRequested()Z

    move-result v3

    if-eqz v3, :cond_3

    move v11, v8

    goto :goto_4

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_4
    move v11, v9

    :goto_4
    if-eqz v11, :cond_4f

    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    move-result v12

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v13

    move v1, v9

    :goto_5
    if-ge v1, v13, :cond_6

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)LmE;

    move-result-object v2

    if-nez v2, :cond_5

    goto :goto_6

    :cond_5
    invoke-virtual {v2}, LmE;->C()V

    :goto_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_5

    :cond_6
    const/4 v1, 0x0

    const/4 v14, -0x1

    if-eqz v12, :cond_f

    move v2, v9

    :goto_7
    if-ge v2, v13, :cond_f

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v4, :cond_9

    iget-object v15, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Ljava/util/HashMap;

    if-nez v15, :cond_7

    new-instance v15, Ljava/util/HashMap;

    invoke-direct {v15}, Ljava/util/HashMap;-><init>()V

    iput-object v15, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Ljava/util/HashMap;

    :cond_7
    const-string v15, "/"

    invoke-virtual {v4, v15}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v15

    if-eq v15, v14, :cond_8

    add-int/lit8 v15, v15, 0x1

    invoke-virtual {v4, v15}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v15
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_8
    move/from16 v16, v8

    goto :goto_9

    :catch_0
    move/from16 v16, v8

    goto :goto_d

    :cond_8
    move-object v15, v4

    goto :goto_8

    :goto_9
    :try_start_1
    iget-object v8, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Ljava/util/HashMap;

    invoke-virtual {v8, v15, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    :cond_9
    move/from16 v16, v8

    :goto_a
    const/16 v5, 0x2f

    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-eq v5, v14, :cond_a

    add-int/lit8 v5, v5, 0x1

    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    :cond_a
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v3

    if-nez v3, :cond_b

    :goto_b
    move-object v3, v10

    goto :goto_c

    :cond_b
    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    invoke-virtual {v5, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/View;

    if-nez v5, :cond_c

    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    if-eqz v5, :cond_c

    if-eq v5, v0, :cond_c

    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    if-ne v3, v0, :cond_c

    invoke-virtual {v0, v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->onViewAdded(Landroid/view/View;)V

    :cond_c
    if-ne v5, v0, :cond_d

    goto :goto_b

    :cond_d
    if-nez v5, :cond_e

    move-object v3, v1

    goto :goto_c

    :cond_e
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    check-cast v3, LYD;

    iget-object v3, v3, LYD;->p0:LmE;

    :goto_c
    iput-object v4, v3, LmE;->h0:Ljava/lang/String;
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :goto_d
    add-int/lit8 v2, v2, 0x1

    move/from16 v8, v16

    goto/16 :goto_7

    :cond_f
    move/from16 v16, v8

    iget v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    if-eq v2, v14, :cond_10

    move v2, v9

    :goto_e
    if-ge v2, v13, :cond_10

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    add-int/lit8 v2, v2, 0x1

    goto :goto_e

    :cond_10
    iget-object v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:LiE;

    if-eqz v2, :cond_11

    invoke-virtual {v2, v0}, LiE;->a(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    :cond_11
    iget-object v2, v10, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iget-object v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-lez v3, :cond_19

    move v4, v9

    :goto_f
    if-ge v4, v3, :cond_19

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LWD;

    iget-object v15, v5, LWD;->g:Ljava/util/HashMap;

    invoke-virtual {v5}, Landroid/view/View;->isInEditMode()Z

    move-result v17

    if-eqz v17, :cond_12

    const/16 v17, 0x2

    iget-object v8, v5, LWD;->e:Ljava/lang/String;

    invoke-virtual {v5, v8}, LWD;->setIds(Ljava/lang/String;)V

    goto :goto_10

    :cond_12
    const/16 v17, 0x2

    :goto_10
    iget-object v8, v5, LWD;->d:LWj0;

    if-nez v8, :cond_13

    move-object/from16 v20, v2

    move/from16 v21, v3

    goto/16 :goto_14

    :cond_13
    iput v9, v8, LWj0;->r0:I

    iget-object v8, v8, LWj0;->q0:[LmE;

    invoke-static {v8, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    move v8, v9

    :goto_11
    iget v1, v5, LWD;->b:I

    if-ge v8, v1, :cond_18

    iget-object v1, v5, LWD;->a:[I

    aget v1, v1, v8

    iget-object v14, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    invoke-virtual {v14, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroid/view/View;

    if-nez v14, :cond_14

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v15, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v5, v0, v1}, LWD;->f(Landroidx/constraintlayout/widget/ConstraintLayout;Ljava/lang/String;)I

    move-result v9

    if-eqz v9, :cond_14

    iget-object v14, v5, LWD;->a:[I

    aput v9, v14, v8

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v15, v14, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    invoke-virtual {v1, v9}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v14, v1

    check-cast v14, Landroid/view/View;

    :cond_14
    if-eqz v14, :cond_17

    iget-object v1, v5, LWD;->d:LWj0;

    invoke-virtual {v0, v14}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)LmE;

    move-result-object v9

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eq v9, v1, :cond_17

    if-nez v9, :cond_15

    goto :goto_12

    :cond_15
    iget v14, v1, LWj0;->r0:I

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v20, v2

    iget-object v2, v1, LWj0;->q0:[LmE;

    move/from16 v21, v3

    array-length v3, v2

    if-le v14, v3, :cond_16

    array-length v3, v2

    mul-int/lit8 v3, v3, 0x2

    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [LmE;

    iput-object v2, v1, LWj0;->q0:[LmE;

    :cond_16
    iget-object v2, v1, LWj0;->q0:[LmE;

    iget v3, v1, LWj0;->r0:I

    aput-object v9, v2, v3

    add-int/lit8 v3, v3, 0x1

    iput v3, v1, LWj0;->r0:I

    goto :goto_13

    :cond_17
    :goto_12
    move-object/from16 v20, v2

    move/from16 v21, v3

    :goto_13
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v2, v20

    move/from16 v3, v21

    const/4 v9, 0x0

    const/4 v14, -0x1

    goto :goto_11

    :cond_18
    move-object/from16 v20, v2

    move/from16 v21, v3

    iget-object v1, v5, LWD;->d:LWj0;

    invoke-virtual {v1}, LWj0;->S()V

    :goto_14
    add-int/lit8 v4, v4, 0x1

    move-object/from16 v2, v20

    move/from16 v3, v21

    const/4 v1, 0x0

    const/4 v9, 0x0

    const/4 v14, -0x1

    goto/16 :goto_f

    :cond_19
    const/16 v17, 0x2

    const/4 v1, 0x0

    :goto_15
    if-ge v1, v13, :cond_1a

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    add-int/lit8 v1, v1, 0x1

    goto :goto_15

    :cond_1a
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v2

    invoke-virtual {v1, v2, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    const/4 v2, 0x0

    :goto_16
    if-ge v2, v13, :cond_1b

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)LmE;

    move-result-object v4

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v3

    invoke-virtual {v1, v3, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_16

    :cond_1b
    const/4 v8, 0x0

    :goto_17
    if-ge v8, v13, :cond_4f

    invoke-virtual {v0, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)LmE;

    move-result-object v2

    if-nez v2, :cond_1d

    :cond_1c
    :goto_18
    move/from16 v18, v8

    move/from16 v26, v11

    move/from16 v29, v12

    move/from16 v3, v17

    const/4 v12, -0x1

    goto/16 :goto_2e

    :cond_1d
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    check-cast v3, LYD;

    iget-object v4, v10, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v2, LmE;->T:LmE;

    if-eqz v4, :cond_1e

    check-cast v4, LnE;

    iget-object v4, v4, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v2}, LmE;->C()V

    :cond_1e
    iput-object v10, v2, LmE;->T:LmE;

    invoke-virtual {v3}, LYD;->a()V

    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    move-result v4

    iput v4, v2, LmE;->g0:I

    iput-object v1, v2, LmE;->f0:Landroid/view/View;

    instance-of v4, v1, LWD;

    if-eqz v4, :cond_1f

    check-cast v1, LWD;

    iget-boolean v4, v10, LnE;->v0:Z

    invoke-virtual {v1, v2, v4}, LWD;->h(LmE;Z)V

    :cond_1f
    iget-boolean v1, v3, LYD;->d0:Z

    if-eqz v1, :cond_23

    check-cast v2, LWi0;

    iget v1, v3, LYD;->m0:I

    iget v4, v3, LYD;->n0:I

    iget v3, v3, LYD;->o0:F

    const/high16 v5, -0x40800000    # -1.0f

    cmpl-float v9, v3, v5

    if-eqz v9, :cond_20

    if-lez v9, :cond_1c

    iput v3, v2, LWi0;->q0:F

    const/4 v3, -0x1

    iput v3, v2, LWi0;->r0:I

    iput v3, v2, LWi0;->s0:I

    goto :goto_19

    :cond_20
    const/4 v3, -0x1

    if-eq v1, v3, :cond_22

    if-le v1, v3, :cond_21

    iput v5, v2, LWi0;->q0:F

    iput v1, v2, LWi0;->r0:I

    iput v3, v2, LWi0;->s0:I

    :cond_21
    :goto_19
    move/from16 v18, v8

    move/from16 v26, v11

    move/from16 v29, v12

    move v12, v3

    move/from16 v3, v17

    goto/16 :goto_2e

    :cond_22
    if-eq v4, v3, :cond_21

    if-le v4, v3, :cond_21

    iput v5, v2, LWi0;->q0:F

    iput v3, v2, LWi0;->r0:I

    iput v4, v2, LWi0;->s0:I

    goto :goto_18

    :cond_23
    iget v1, v3, LYD;->f0:I

    iget v4, v3, LYD;->g0:I

    iget v5, v3, LYD;->h0:I

    iget v9, v3, LYD;->i0:I

    iget v14, v3, LYD;->j0:I

    iget v15, v3, LYD;->k0:I

    move/from16 v18, v8

    iget v8, v3, LYD;->l0:F

    move-object/from16 v20, v2

    iget v2, v3, LYD;->p:I

    move/from16 v26, v11

    iget-object v11, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Landroid/util/SparseArray;

    const/16 v27, 0x4

    const/16 v28, 0x2

    move/from16 v29, v12

    const/16 v30, 0x5

    const/16 v31, 0x3

    const/4 v12, -0x1

    const/16 v32, 0x0

    if-eq v2, v12, :cond_25

    invoke-virtual {v11, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v25, v1

    check-cast v25, LmE;

    if-eqz v25, :cond_24

    iget v1, v3, LYD;->r:F

    iget v2, v3, LYD;->q:I

    const/16 v21, 0x7

    const/16 v24, 0x0

    move/from16 v22, v21

    move/from16 v23, v2

    invoke-virtual/range {v20 .. v25}, LmE;->v(IIIILmE;)V

    move-object/from16 v2, v20

    iput v1, v2, LmE;->D:F

    goto :goto_1a

    :cond_24
    move-object/from16 v2, v20

    :goto_1a
    move-object v1, v2

    move-object v2, v3

    move/from16 v9, v27

    move/from16 v14, v28

    move/from16 v5, v30

    move/from16 v15, v31

    goto/16 :goto_24

    :cond_25
    move-object/from16 v2, v20

    if-eq v1, v12, :cond_28

    invoke-virtual {v11, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v25, v1

    check-cast v25, LmE;

    if-eqz v25, :cond_26

    iget v1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    move/from16 v22, v28

    move/from16 v23, v1

    move-object/from16 v20, v2

    move/from16 v24, v14

    move/from16 v21, v28

    invoke-virtual/range {v20 .. v25}, LmE;->v(IIIILmE;)V

    goto :goto_1b

    :cond_26
    move-object/from16 v20, v2

    move/from16 v21, v28

    :cond_27
    :goto_1b
    move/from16 v22, v21

    move/from16 v21, v27

    goto :goto_1c

    :cond_28
    move-object/from16 v20, v2

    move/from16 v24, v14

    move/from16 v21, v28

    if-eq v4, v12, :cond_27

    invoke-virtual {v11, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v25, v1

    check-cast v25, LmE;

    if-eqz v25, :cond_27

    iget v1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    move/from16 v23, v1

    move/from16 v22, v27

    invoke-virtual/range {v20 .. v25}, LmE;->v(IIIILmE;)V

    move/from16 v33, v22

    move/from16 v22, v21

    move/from16 v21, v33

    :goto_1c
    if-eq v5, v12, :cond_2b

    invoke-virtual {v11, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v25, v1

    check-cast v25, LmE;

    if-eqz v25, :cond_29

    iget v1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    move/from16 v23, v1

    move/from16 v24, v15

    invoke-virtual/range {v20 .. v25}, LmE;->v(IIIILmE;)V

    :cond_29
    move/from16 v14, v22

    :cond_2a
    :goto_1d
    move/from16 v9, v21

    goto :goto_1e

    :cond_2b
    move/from16 v24, v15

    move/from16 v14, v22

    if-eq v9, v12, :cond_2a

    invoke-virtual {v11, v9}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v25, v1

    check-cast v25, LmE;

    if-eqz v25, :cond_2a

    iget v1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    move/from16 v22, v21

    move/from16 v23, v1

    invoke-virtual/range {v20 .. v25}, LmE;->v(IIIILmE;)V

    goto :goto_1d

    :goto_1e
    iget v1, v3, LYD;->i:I

    if-eq v1, v12, :cond_2d

    invoke-virtual {v11, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v25, v1

    check-cast v25, LmE;

    if-eqz v25, :cond_2c

    iget v1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v2, v3, LYD;->x:I

    move/from16 v22, v31

    move/from16 v23, v1

    move/from16 v24, v2

    move/from16 v21, v31

    invoke-virtual/range {v20 .. v25}, LmE;->v(IIIILmE;)V

    goto :goto_1f

    :cond_2c
    move/from16 v21, v31

    :goto_1f
    move/from16 v5, v21

    move/from16 v21, v30

    const/4 v12, -0x1

    goto :goto_20

    :cond_2d
    move/from16 v21, v31

    iget v1, v3, LYD;->j:I

    const/4 v12, -0x1

    if-eq v1, v12, :cond_2e

    invoke-virtual {v11, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v25, v1

    check-cast v25, LmE;

    if-eqz v25, :cond_2e

    iget v1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v2, v3, LYD;->x:I

    move/from16 v23, v1

    move/from16 v24, v2

    move/from16 v22, v30

    invoke-virtual/range {v20 .. v25}, LmE;->v(IIIILmE;)V

    move/from16 v5, v21

    move/from16 v21, v22

    goto :goto_20

    :cond_2e
    move/from16 v5, v21

    move/from16 v21, v30

    :goto_20
    iget v1, v3, LYD;->k:I

    if-eq v1, v12, :cond_30

    invoke-virtual {v11, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v25, v1

    check-cast v25, LmE;

    if-eqz v25, :cond_2f

    iget v1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v2, v3, LYD;->z:I

    move/from16 v23, v1

    move/from16 v24, v2

    move/from16 v22, v5

    invoke-virtual/range {v20 .. v25}, LmE;->v(IIIILmE;)V

    move/from16 v15, v22

    goto :goto_21

    :cond_2f
    move v15, v5

    goto :goto_21

    :cond_30
    move v15, v5

    iget v1, v3, LYD;->l:I

    if-eq v1, v12, :cond_31

    invoke-virtual {v11, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v25, v1

    check-cast v25, LmE;

    if-eqz v25, :cond_31

    iget v1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v2, v3, LYD;->z:I

    move/from16 v22, v21

    move/from16 v23, v1

    move/from16 v24, v2

    invoke-virtual/range {v20 .. v25}, LmE;->v(IIIILmE;)V

    :cond_31
    :goto_21
    iget v4, v3, LYD;->m:I

    const/4 v12, -0x1

    if-eq v4, v12, :cond_32

    const/4 v5, 0x6

    move-object v2, v3

    move-object v3, v11

    move-object/from16 v1, v20

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(LmE;LYD;Landroid/util/SparseArray;II)V

    move-object/from16 v0, p0

    :goto_22
    move/from16 v5, v21

    goto :goto_23

    :cond_32
    move-object v2, v3

    move-object v3, v11

    iget v4, v2, LYD;->n:I

    if-eq v4, v12, :cond_33

    move-object/from16 v0, p0

    move v5, v15

    move-object/from16 v1, v20

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(LmE;LYD;Landroid/util/SparseArray;II)V

    goto :goto_22

    :cond_33
    iget v4, v2, LYD;->o:I

    move-object/from16 v0, p0

    move-object/from16 v1, v20

    move/from16 v5, v21

    if-eq v4, v12, :cond_34

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(LmE;LYD;Landroid/util/SparseArray;II)V

    :cond_34
    :goto_23
    cmpl-float v3, v8, v32

    if-ltz v3, :cond_35

    iput v8, v1, LmE;->d0:F

    :cond_35
    iget v3, v2, LYD;->F:F

    cmpl-float v4, v3, v32

    if-ltz v4, :cond_36

    iput v3, v1, LmE;->e0:F

    :cond_36
    :goto_24
    if-eqz v29, :cond_38

    iget v3, v2, LYD;->T:I

    const/4 v12, -0x1

    if-ne v3, v12, :cond_37

    iget v4, v2, LYD;->U:I

    if-eq v4, v12, :cond_38

    :cond_37
    iget v4, v2, LYD;->U:I

    iput v3, v1, LmE;->Y:I

    iput v4, v1, LmE;->Z:I

    :cond_38
    iget-boolean v3, v2, LYD;->a0:Z

    const/4 v4, 0x3

    const/4 v8, -0x2

    const/4 v11, 0x4

    if-nez v3, :cond_3b

    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    const/4 v12, -0x1

    if-ne v3, v12, :cond_3a

    iget-boolean v3, v2, LYD;->W:Z

    if-eqz v3, :cond_39

    invoke-virtual {v1, v4}, LmE;->M(I)V

    goto :goto_25

    :cond_39
    invoke-virtual {v1, v11}, LmE;->M(I)V

    :goto_25
    invoke-virtual {v1, v14}, LmE;->i(I)LRD;

    move-result-object v3

    iget v12, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iput v12, v3, LRD;->g:I

    invoke-virtual {v1, v9}, LmE;->i(I)LRD;

    move-result-object v3

    iget v9, v2, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iput v9, v3, LRD;->g:I

    goto :goto_26

    :cond_3a
    invoke-virtual {v1, v4}, LmE;->M(I)V

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, LmE;->O(I)V

    goto :goto_26

    :cond_3b
    move/from16 v3, v16

    invoke-virtual {v1, v3}, LmE;->M(I)V

    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    invoke-virtual {v1, v3}, LmE;->O(I)V

    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    if-ne v3, v8, :cond_3c

    move/from16 v3, v17

    invoke-virtual {v1, v3}, LmE;->M(I)V

    :cond_3c
    :goto_26
    iget-boolean v3, v2, LYD;->b0:Z

    if-nez v3, :cond_3f

    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    const/4 v12, -0x1

    if-ne v3, v12, :cond_3e

    iget-boolean v3, v2, LYD;->X:Z

    if-eqz v3, :cond_3d

    invoke-virtual {v1, v4}, LmE;->N(I)V

    goto :goto_27

    :cond_3d
    invoke-virtual {v1, v11}, LmE;->N(I)V

    :goto_27
    invoke-virtual {v1, v15}, LmE;->i(I)LRD;

    move-result-object v3

    iget v8, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iput v8, v3, LRD;->g:I

    invoke-virtual {v1, v5}, LmE;->i(I)LRD;

    move-result-object v3

    iget v5, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iput v5, v3, LRD;->g:I

    goto :goto_28

    :cond_3e
    invoke-virtual {v1, v4}, LmE;->N(I)V

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, LmE;->L(I)V

    goto :goto_28

    :cond_3f
    const/4 v3, 0x1

    const/4 v12, -0x1

    invoke-virtual {v1, v3}, LmE;->N(I)V

    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    invoke-virtual {v1, v3}, LmE;->L(I)V

    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    if-ne v3, v8, :cond_40

    const/4 v3, 0x2

    invoke-virtual {v1, v3}, LmE;->N(I)V

    :cond_40
    :goto_28
    iget-object v3, v2, LYD;->G:Ljava/lang/String;

    if-eqz v3, :cond_41

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_42

    :cond_41
    move/from16 v3, v32

    goto/16 :goto_2c

    :cond_42
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    const/16 v8, 0x2c

    invoke-virtual {v3, v8}, Ljava/lang/String;->indexOf(I)I

    move-result v8

    if-lez v8, :cond_45

    add-int/lit8 v9, v5, -0x1

    if-ge v8, v9, :cond_45

    const/4 v9, 0x0

    invoke-virtual {v3, v9, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v11

    const-string v9, "W"

    invoke-virtual {v11, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_43

    const/4 v9, 0x0

    goto :goto_29

    :cond_43
    const-string v9, "H"

    invoke-virtual {v11, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_44

    const/4 v9, 0x1

    goto :goto_29

    :cond_44
    move v9, v12

    :goto_29
    add-int/lit8 v8, v8, 0x1

    goto :goto_2a

    :cond_45
    move v9, v12

    const/4 v8, 0x0

    :goto_2a
    const/16 v11, 0x3a

    invoke-virtual {v3, v11}, Ljava/lang/String;->indexOf(I)I

    move-result v11

    if-ltz v11, :cond_47

    add-int/lit8 v5, v5, -0x1

    if-ge v11, v5, :cond_47

    invoke-virtual {v3, v8, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    add-int/lit8 v11, v11, 0x1

    invoke-virtual {v3, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_48

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_48

    :try_start_2
    invoke-static {v5}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v5

    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v3

    cmpl-float v8, v5, v32

    if-lez v8, :cond_48

    cmpl-float v8, v3, v32

    if-lez v8, :cond_48

    const/4 v8, 0x1

    if-ne v9, v8, :cond_46

    div-float/2addr v3, v5

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    goto :goto_2b

    :cond_46
    div-float/2addr v5, v3

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v3
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2b

    :cond_47
    invoke-virtual {v3, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_48

    :try_start_3
    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v3
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_2b

    :catch_2
    :cond_48
    move/from16 v3, v32

    :goto_2b
    cmpl-float v5, v3, v32

    if-lez v5, :cond_49

    iput v3, v1, LmE;->W:F

    iput v9, v1, LmE;->X:I

    goto :goto_2d

    :goto_2c
    iput v3, v1, LmE;->W:F

    :cond_49
    :goto_2d
    iget v3, v2, LYD;->H:F

    iget-object v5, v1, LmE;->k0:[F

    const/16 v19, 0x0

    aput v3, v5, v19

    iget v3, v2, LYD;->I:F

    const/16 v16, 0x1

    aput v3, v5, v16

    iget v3, v2, LYD;->J:I

    iput v3, v1, LmE;->i0:I

    iget v3, v2, LYD;->K:I

    iput v3, v1, LmE;->j0:I

    iget v3, v2, LYD;->Z:I

    if-ltz v3, :cond_4a

    if-gt v3, v4, :cond_4a

    iput v3, v1, LmE;->q:I

    :cond_4a
    iget v3, v2, LYD;->L:I

    iget v4, v2, LYD;->N:I

    iget v5, v2, LYD;->P:I

    iget v8, v2, LYD;->R:F

    iput v3, v1, LmE;->r:I

    iput v4, v1, LmE;->u:I

    const v4, 0x7fffffff

    if-ne v5, v4, :cond_4b

    const/4 v5, 0x0

    :cond_4b
    iput v5, v1, LmE;->v:I

    iput v8, v1, LmE;->w:F

    const/16 v32, 0x0

    cmpl-float v5, v8, v32

    const/high16 v9, 0x3f800000    # 1.0f

    if-lez v5, :cond_4c

    cmpg-float v5, v8, v9

    if-gez v5, :cond_4c

    if-nez v3, :cond_4c

    const/4 v3, 0x2

    iput v3, v1, LmE;->r:I

    :cond_4c
    iget v3, v2, LYD;->M:I

    iget v5, v2, LYD;->O:I

    iget v8, v2, LYD;->Q:I

    iget v2, v2, LYD;->S:F

    iput v3, v1, LmE;->s:I

    iput v5, v1, LmE;->x:I

    if-ne v8, v4, :cond_4d

    const/4 v8, 0x0

    :cond_4d
    iput v8, v1, LmE;->y:I

    iput v2, v1, LmE;->z:F

    const/16 v32, 0x0

    cmpl-float v4, v2, v32

    if-lez v4, :cond_4e

    cmpg-float v2, v2, v9

    if-gez v2, :cond_4e

    if-nez v3, :cond_4e

    const/4 v3, 0x2

    iput v3, v1, LmE;->s:I

    goto :goto_2e

    :cond_4e
    const/4 v3, 0x2

    :goto_2e
    add-int/lit8 v8, v18, 0x1

    move/from16 v17, v3

    move/from16 v11, v26

    move/from16 v12, v29

    goto/16 :goto_17

    :cond_4f
    move/from16 v26, v11

    if-eqz v26, :cond_50

    iget-object v1, v10, LnE;->r0:LHS;

    invoke-virtual {v1, v10}, LHS;->Z(LnE;)V

    :cond_50
    iget-object v1, v10, LnE;->w0:LGO0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    invoke-virtual {v0, v10, v1, v6, v7}, Landroidx/constraintlayout/widget/ConstraintLayout;->k(LnE;III)V

    invoke-virtual {v10}, LmE;->q()I

    move-result v1

    invoke-virtual {v10}, LmE;->k()I

    move-result v2

    iget-boolean v3, v10, LnE;->E0:Z

    iget-boolean v4, v10, LnE;->F0:Z

    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->o:LZD;

    iget v8, v5, LZD;->e:I

    iget v5, v5, LZD;->d:I

    add-int/2addr v1, v5

    add-int/2addr v2, v8

    const/4 v9, 0x0

    invoke-static {v1, v6, v9}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result v1

    invoke-static {v2, v7, v9}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result v2

    const v5, 0xffffff

    and-int/2addr v1, v5

    and-int/2addr v2, v5

    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    invoke-static {v5, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    invoke-static {v5, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    const/high16 v5, 0x1000000

    if-eqz v3, :cond_51

    or-int/2addr v1, v5

    :cond_51
    if-eqz v4, :cond_52

    or-int/2addr v2, v5

    :cond_52
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public final onViewAdded(Landroid/view/View;)V
    .locals 4

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewAdded(Landroid/view/View;)V

    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)LmE;

    move-result-object v0

    instance-of v1, p1, Landroidx/constraintlayout/widget/Guideline;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    instance-of v0, v0, LWi0;

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, LYD;

    new-instance v1, LWi0;

    invoke-direct {v1}, LWi0;-><init>()V

    iput-object v1, v0, LYD;->p0:LmE;

    iput-boolean v2, v0, LYD;->d0:Z

    iget v0, v0, LYD;->V:I

    invoke-virtual {v1, v0}, LWi0;->S(I)V

    :cond_0
    instance-of v0, p1, LWD;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, LWD;

    invoke-virtual {v0}, LWD;->i()V

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, LYD;

    iput-boolean v2, v1, LYD;->e0:Z

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    return-void
.end method

.method public onViewRemoved(Landroid/view/View;)V
    .locals 2

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewRemoved(Landroid/view/View;)V

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->remove(I)V

    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)LmE;

    move-result-object v0

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:LnE;

    iget-object v1, v1, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0}, LmE;->C()V

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    return-void
.end method

.method public final requestLayout()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    invoke-super {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setConstraintSet(LiE;)V
    .locals 0

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:LiE;

    return-void
.end method

.method public setId(I)V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->remove(I)V

    invoke-super {p0, p1}, Landroid/view/View;->setId(I)V

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p1

    invoke-virtual {v1, p1, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void
.end method

.method public setMaxHeight(I)V
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setMaxWidth(I)V
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setMinHeight(I)V
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setMinWidth(I)V
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setOnConstraintsChanged(LrE;)V
    .locals 0

    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Lgz2;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_0
    return-void
.end method

.method public setOptimizationLevel(I)V
    .locals 1

    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:LnE;

    iput p1, v0, LnE;->D0:I

    const/16 p1, 0x200

    invoke-virtual {v0, p1}, LnE;->W(I)Z

    move-result p1

    sput-boolean p1, LGO0;->q:Z

    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

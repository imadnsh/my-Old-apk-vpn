.class public final LSz0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final l:[I


# instance fields
.field public a:Ljava/util/HashMap;

.field public b:Ljava/util/HashMap;

.field public final c:Ljava/util/HashMap;

.field public final d:Ljava/util/HashSet;

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public volatile i:J

.field public j:Z

.field public final k:Landroid/view/ViewGroup;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    filled-new-array {v0, v0}, [I

    move-result-object v0

    sput-object v0, LSz0;->l:[I

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LSz0;->d:Ljava/util/HashSet;

    const/4 v0, -0x1

    iput v0, p0, LSz0;->e:I

    iput v0, p0, LSz0;->f:I

    const/4 v0, 0x0

    iput v0, p0, LSz0;->g:I

    iput v0, p0, LSz0;->h:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LSz0;->i:J

    const/4 v0, 0x1

    iput-boolean v0, p0, LSz0;->j:Z

    iput-object p1, p0, LSz0;->k:Landroid/view/ViewGroup;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LSz0;->c:Ljava/util/HashMap;

    return-void
.end method

.method public static a(Ljava/lang/String;LJp1;Landroid/view/MotionEvent;Ljava/util/ArrayList;Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 1

    invoke-virtual {p3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIc2;

    iget v0, v0, LIc2;->a:I

    invoke-static {p0, v0, p1, p2}, LKp1;->c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;

    move-result-object v0

    invoke-interface {p4, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static b(Ljava/util/List;LMp1;LMp1;Z)Ljava/util/ArrayList;
    .locals 5

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    if-eqz p3, :cond_0

    goto :goto_2

    :cond_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p3

    const/4 v1, 0x1

    sub-int/2addr p3, v1

    const/4 v2, 0x0

    :goto_0
    if-ltz p3, :cond_3

    invoke-interface {p0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LIc2;

    iget-object v3, v3, LIc2;->b:Landroid/view/View;

    if-nez v2, :cond_1

    invoke-static {v3, p2}, Lfk0;->V(Landroid/view/View;LMp1;)Z

    move-result v4

    if-nez v4, :cond_1

    invoke-static {v3, p1}, Lfk0;->V(Landroid/view/View;LMp1;)Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    if-nez v2, :cond_2

    invoke-static {v3, p2}, Lfk0;->V(Landroid/view/View;LMp1;)Z

    move-result v3

    if-eqz v3, :cond_2

    move v2, v1

    :cond_2
    :goto_1
    add-int/lit8 p3, p3, -0x1

    goto :goto_0

    :cond_3
    :goto_2
    return-object v0
.end method

.method public static e(Ljava/util/List;LMp1;LMp1;)Z
    .locals 2

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIc2;

    iget-object v1, v0, LIc2;->b:Landroid/view/View;

    invoke-static {v1, p1}, Lfk0;->V(Landroid/view/View;LMp1;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v0, v0, LIc2;->b:Landroid/view/View;

    invoke-static {v0, p2}, Lfk0;->V(Landroid/view/View;LMp1;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    const/4 p0, 0x1

    return p0

    :cond_2
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final c(ILJp1;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 18

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    iget v5, v2, LJp1;->b:I

    iget-object v6, v2, LJp1;->f:Ljava/util/HashMap;

    const/4 v7, -0x1

    if-eq v1, v7, :cond_0

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    goto :goto_0

    :cond_0
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    iget-object v9, v0, LSz0;->a:Ljava/util/HashMap;

    if-eqz v9, :cond_1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1

    iget-object v9, v0, LSz0;->a:Ljava/util/HashMap;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/List;

    goto :goto_1

    :cond_1
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    :goto_1
    const/4 v10, 0x0

    move v11, v10

    move v12, v11

    move v13, v12

    :goto_2
    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v14

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v15

    invoke-static {v14, v15}, Ljava/lang/Math;->min(II)I

    move-result v14

    const/4 v15, 0x1

    if-ge v11, v14, :cond_4

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v14

    sub-int/2addr v14, v15

    sub-int/2addr v14, v11

    invoke-interface {v8, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LIc2;

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v16

    add-int/lit8 v16, v16, -0x1

    move/from16 v17, v15

    sub-int v15, v16, v11

    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    invoke-virtual {v14, v15}, LIc2;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_5

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v14

    add-int/lit8 v14, v14, -0x1

    sub-int/2addr v14, v11

    invoke-interface {v8, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LIc2;

    iget-object v14, v14, LIc2;->b:Landroid/view/View;

    if-nez v12, :cond_2

    sget-object v15, LMp1;->h:LMp1;

    invoke-static {v14, v15}, Lfk0;->V(Landroid/view/View;LMp1;)Z

    move-result v15

    if-eqz v15, :cond_2

    move/from16 v12, v17

    :cond_2
    if-nez v13, :cond_3

    sget-object v15, LMp1;->j:LMp1;

    invoke-static {v14, v15}, Lfk0;->V(Landroid/view/View;LMp1;)Z

    move-result v14

    if-eqz v14, :cond_3

    move/from16 v13, v17

    :cond_3
    add-int/lit8 v11, v11, 0x1

    goto :goto_2

    :cond_4
    move/from16 v17, v15

    :cond_5
    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v14

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v15

    invoke-static {v14, v15}, Ljava/lang/Math;->max(II)I

    move-result v14

    if-ge v11, v14, :cond_9

    iget v14, v0, LSz0;->g:I

    add-int/lit8 v14, v14, 0x1

    const v15, 0x7fffffff

    rem-int/2addr v14, v15

    iput v14, v0, LSz0;->g:I

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v14

    if-lez v14, :cond_7

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LIc2;

    iget v14, v14, LIc2;->a:I

    sget-object v15, LMp1;->o:LMp1;

    sget-object v7, LMp1;->p:LMp1;

    invoke-static {v9, v15, v7}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v7

    if-eqz v7, :cond_6

    const-string v7, "topPointerOut"

    invoke-static {v7, v14, v2, v3}, LKp1;->c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;

    move-result-object v7

    invoke-interface {v4, v7}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_6
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v7

    sub-int/2addr v7, v11

    invoke-interface {v9, v10, v7}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v7

    sget-object v9, LMp1;->i:LMp1;

    sget-object v14, LMp1;->j:LMp1;

    invoke-static {v7, v9, v14, v13}, LSz0;->b(Ljava/util/List;LMp1;LMp1;Z)Ljava/util/ArrayList;

    move-result-object v7

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v9

    if-lez v9, :cond_7

    const-string v9, "topPointerLeave"

    invoke-static {v9, v2, v3, v7, v4}, LSz0;->a(Ljava/lang/String;LJp1;Landroid/view/MotionEvent;Ljava/util/ArrayList;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    :cond_7
    sget-object v7, LMp1;->q:LMp1;

    sget-object v9, LMp1;->r:LMp1;

    invoke-static {v8, v7, v9}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v7

    if-eqz v7, :cond_8

    const-string v7, "topPointerOver"

    invoke-static {v7, v1, v2, v3}, LKp1;->c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;

    move-result-object v7

    invoke-interface {v4, v7}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_8
    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v7

    sub-int/2addr v7, v11

    invoke-interface {v8, v10, v7}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v7

    sget-object v8, LMp1;->g:LMp1;

    sget-object v9, LMp1;->h:LMp1;

    invoke-static {v7, v8, v9, v12}, LSz0;->b(Ljava/util/List;LMp1;LMp1;Z)Ljava/util/ArrayList;

    move-result-object v7

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-lez v8, :cond_9

    invoke-static {v7}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    const-string v8, "topPointerEnter"

    invoke-static {v8, v2, v3, v7, v4}, LSz0;->a(Ljava/lang/String;LJp1;Landroid/view/MotionEvent;Ljava/util/ArrayList;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    :cond_9
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, v6}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    const/4 v3, -0x1

    if-ne v1, v3, :cond_a

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    iput-object v2, v0, LSz0;->a:Ljava/util/HashMap;

    return-void
.end method

.method public final d(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V
    .locals 29

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    sget-object v3, LSz0;->l:[I

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v4

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v5

    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v8

    const/4 v5, 0x0

    if-nez v4, :cond_0

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v6

    iput-wide v6, v0, LSz0;->i:J

    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v6

    iput v6, v0, LSz0;->f:I

    goto :goto_0

    :cond_0
    const/4 v6, 0x7

    if-ne v4, v6, :cond_1

    iget-object v6, v0, LSz0;->d:Ljava/util/HashSet;

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_0
    iget-object v6, v0, LSz0;->k:Landroid/view/ViewGroup;

    new-instance v11, Ljava/util/HashMap;

    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    new-instance v12, Ljava/util/HashMap;

    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    new-instance v13, Ljava/util/HashMap;

    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    new-instance v14, Ljava/util/HashMap;

    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    move v7, v5

    :goto_1
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v9

    const/4 v10, 0x2

    move/from16 v16, v5

    if-ge v7, v9, :cond_8

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getX(I)F

    move-result v9

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getY(I)F

    move-result v17

    const/16 v18, 0x1

    new-array v5, v10, [F

    aput v9, v5, v16

    aput v17, v5, v18

    aget v9, v5, v16

    aget v17, v5, v18

    sget-object v19, LJc2;->a:[F

    const-string v15, "viewGroup"

    invoke-static {v6, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    new-array v15, v10, [F

    aput v9, v15, v16

    aput v17, v15, v18

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v6, v9, v15}, LJc2;->c(Landroid/view/View;Ljava/util/List;[F)Landroid/view/View;

    move-result-object v17

    if-eqz v17, :cond_6

    move-object/from16 v10, v17

    move-object/from16 v17, v6

    move-object v6, v10

    move/from16 v10, v16

    :goto_2
    if-eqz v6, :cond_3

    invoke-virtual {v6}, Landroid/view/View;->getId()I

    move-result v21

    if-gtz v21, :cond_3

    invoke-virtual {v6}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v6

    move/from16 v21, v8

    instance-of v8, v6, Landroid/view/View;

    if-eqz v8, :cond_2

    check-cast v6, Landroid/view/View;

    goto :goto_3

    :cond_2
    const/4 v6, 0x0

    :goto_3
    add-int/lit8 v10, v10, 0x1

    move/from16 v8, v21

    goto :goto_2

    :cond_3
    move/from16 v21, v8

    if-lez v10, :cond_4

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-gt v10, v8, :cond_4

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v8

    invoke-virtual {v9, v10, v8}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    :cond_4
    if-eqz v6, :cond_7

    aget v8, v15, v16

    aget v10, v15, v18

    instance-of v2, v6, Lcz1;

    if-eqz v2, :cond_5

    move-object v2, v6

    check-cast v2, Lcz1;

    invoke-interface {v2, v8, v10}, Lcz1;->reactTagForTouch(FF)I

    move-result v2

    goto :goto_4

    :cond_5
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    move-result v2

    :goto_4
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    move-result v6

    if-eq v2, v6, :cond_7

    new-instance v6, LIc2;

    const/4 v8, 0x0

    invoke-direct {v6, v2, v8}, LIc2;-><init>(ILandroid/view/View;)V

    move/from16 v2, v16

    invoke-virtual {v9, v2, v6}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    goto :goto_5

    :cond_6
    move-object/from16 v17, v6

    move/from16 v21, v8

    :cond_7
    :goto_5
    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v11, v6, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v12, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v13, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v6, v0, LSz0;->k:Landroid/view/ViewGroup;

    invoke-virtual {v6, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    const/16 v16, 0x0

    aget v6, v5, v16

    aget v8, v3, v16

    int-to-float v8, v8

    add-float/2addr v6, v8

    aget v5, v5, v18

    aget v8, v3, v18

    int-to-float v8, v8

    add-float/2addr v5, v8

    const/4 v9, 0x2

    new-array v8, v9, [F

    aput v6, v8, v16

    aput v5, v8, v18

    invoke-virtual {v14, v2, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v6, v17

    move/from16 v8, v21

    const/4 v5, 0x0

    goto/16 :goto_1

    :cond_8
    move-object/from16 v17, v6

    move/from16 v21, v8

    move v9, v10

    const/4 v8, 0x0

    const/16 v18, 0x1

    invoke-static/range {v17 .. v17}, LLV1;->F(Landroid/view/View;)I

    move-result v10

    new-instance v6, LJp1;

    iget v7, v0, LSz0;->f:I

    move/from16 v20, v9

    iget v9, v0, LSz0;->h:I

    iget-object v15, v0, LSz0;->d:Ljava/util/HashSet;

    move-object/from16 v19, v8

    move/from16 v2, v20

    move/from16 v8, v21

    invoke-direct/range {v6 .. v15}, LJp1;-><init>(IIIILjava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashSet;)V

    if-eqz p3, :cond_9

    const/16 v5, 0xa

    if-ne v4, v5, :cond_9

    move/from16 v5, v18

    goto :goto_6

    :cond_9
    const/4 v5, 0x0

    :goto_6
    if-eqz v5, :cond_c

    iget-object v7, v0, LSz0;->a:Ljava/util/HashMap;

    if-eqz v7, :cond_a

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object v15, v7

    check-cast v15, Ljava/util/List;

    goto :goto_7

    :cond_a
    move-object/from16 v15, v19

    :goto_7
    if-eqz v15, :cond_23

    invoke-interface {v15}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_b

    goto/16 :goto_13

    :cond_b
    move/from16 v7, v18

    invoke-static {v7, v15}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LIc2;

    iget v7, v8, LIc2;->a:I

    iget-object v8, v8, LIc2;->b:Landroid/view/View;

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v12, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_8
    move-object/from16 v9, p2

    goto :goto_9

    :cond_c
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v12, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    if-eqz v7, :cond_23

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_d

    goto/16 :goto_13

    :cond_d
    const/4 v8, 0x0

    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LIc2;

    iget v8, v7, LIc2;->a:I

    iget-object v7, v7, LIc2;->b:Landroid/view/View;

    move v9, v8

    move-object v8, v7

    move v7, v9

    goto :goto_8

    :goto_9
    invoke-virtual {v0, v7, v6, v1, v9}, LSz0;->c(ILJp1;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    const/4 v15, -0x1

    packed-switch v4, :pswitch_data_0

    :pswitch_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Motion Event was ignored. Action="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " Target="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "ReactNative"

    invoke-static {v2, v1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_1
    if-eqz v5, :cond_22

    invoke-virtual {v0, v7, v6, v1, v9}, LSz0;->g(ILJp1;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    goto/16 :goto_12

    :pswitch_2
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v13, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [F

    iget-object v4, v0, LSz0;->b:Ljava/util/HashMap;

    if-eqz v4, :cond_e

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_e

    iget-object v2, v0, LSz0;->b:Ljava/util/HashMap;

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [F

    const/16 v16, 0x0

    const/16 v18, 0x1

    goto :goto_a

    :cond_e
    new-array v2, v2, [F

    const/4 v4, 0x0

    const/16 v16, 0x0

    aput v4, v2, v16

    const/16 v18, 0x1

    aput v4, v2, v18

    :goto_a
    aget v4, v2, v16

    aget v5, v3, v16

    sub-float/2addr v4, v5

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    const v5, 0x3dcccccd    # 0.1f

    cmpl-float v4, v4, v5

    if-gtz v4, :cond_f

    aget v2, v2, v18

    aget v3, v3, v18

    sub-float/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpl-float v2, v2, v5

    if-lez v2, :cond_23

    :cond_f
    invoke-virtual {v0, v7, v6, v1, v9}, LSz0;->g(ILJp1;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    goto/16 :goto_12

    :pswitch_3
    iget v4, v0, LSz0;->e:I

    if-ne v4, v15, :cond_10

    const/4 v4, 0x1

    goto :goto_b

    :cond_10
    const/4 v4, 0x0

    :goto_b
    const-string v5, "Expected to not have already sent a cancel for this gesture"

    invoke-static {v4, v5}, LR81;->l(ZLjava/lang/String;)V

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v12, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_15

    if-eqz v8, :cond_15

    sget-object v5, LMp1;->a:LMp1;

    sget-object v7, LMp1;->b:LMp1;

    invoke-static {v4, v5, v7}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v5

    if-eqz v5, :cond_14

    const/4 v5, 0x0

    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LIc2;

    iget v4, v4, LIc2;->a:I

    new-instance v7, Landroid/graphics/Rect;

    const p3, 0x7fffffff

    const/4 v10, 0x1

    invoke-direct {v7, v5, v5, v10, v10}, Landroid/graphics/Rect;-><init>(IIII)V

    move/from16 v16, v5

    iget-object v5, v0, LSz0;->k:Landroid/view/ViewGroup;

    invoke-virtual {v5, v8, v7}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    iget v5, v7, Landroid/graphics/Rect;->top:I

    iget v7, v7, Landroid/graphics/Rect;->left:I

    filled-new-array {v5, v7}, [I

    move-result-object v5

    aget v7, v5, v16

    int-to-float v7, v7

    aget v5, v5, v10

    int-to-float v5, v5

    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8, v11}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    new-instance v11, Ljava/util/HashMap;

    invoke-direct {v11, v13}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    new-instance v13, Ljava/util/HashMap;

    invoke-direct {v13, v14}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    new-array v14, v2, [F

    aput v7, v14, v16

    aput v5, v14, v10

    invoke-virtual {v8}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_11

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    invoke-interface {v7, v14}, Ljava/util/Map$Entry;->setValue(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_c

    :cond_11
    new-array v5, v2, [F

    fill-array-data v5, :array_0

    invoke-virtual {v11}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_12

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/Map$Entry;

    invoke-interface {v10, v5}, Ljava/util/Map$Entry;->setValue(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_d

    :cond_12
    iget-object v5, v0, LSz0;->k:Landroid/view/ViewGroup;

    invoke-virtual {v5, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    const/16 v16, 0x0

    aget v5, v14, v16

    aget v7, v3, v16

    int-to-float v7, v7

    add-float/2addr v5, v7

    const/16 v18, 0x1

    aget v7, v14, v18

    aget v3, v3, v18

    int-to-float v3, v3

    add-float/2addr v7, v3

    new-array v2, v2, [F

    aput v5, v2, v16

    aput v7, v2, v18

    invoke-virtual {v13}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_13

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5, v2}, Ljava/util/Map$Entry;->setValue(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_e

    :cond_13
    new-instance v19, LJp1;

    iget v2, v6, LJp1;->a:I

    iget v3, v6, LJp1;->b:I

    iget v5, v6, LJp1;->c:I

    iget v7, v6, LJp1;->d:I

    new-instance v10, Ljava/util/HashMap;

    invoke-direct {v10, v12}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    new-instance v12, Ljava/util/HashSet;

    iget-object v14, v6, LJp1;->i:Ljava/util/HashSet;

    invoke-direct {v12, v14}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    move/from16 v20, v2

    move/from16 v21, v3

    move/from16 v22, v5

    move/from16 v23, v7

    move-object/from16 v24, v8

    move-object/from16 v25, v10

    move-object/from16 v26, v11

    move-object/from16 v28, v12

    move-object/from16 v27, v13

    invoke-direct/range {v19 .. v28}, LJp1;-><init>(IIIILjava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashSet;)V

    move-object/from16 v2, v19

    invoke-static {v9}, LR81;->m(Ljava/lang/Object;)V

    const-string v3, "topPointerCancel"

    invoke-static {v3, v4, v2, v1}, LKp1;->c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;

    move-result-object v2

    invoke-interface {v9, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    goto :goto_f

    :cond_14
    const p3, 0x7fffffff

    :goto_f
    iget v2, v0, LSz0;->g:I

    const/16 v18, 0x1

    add-int/lit8 v2, v2, 0x1

    rem-int v2, v2, p3

    iput v2, v0, LSz0;->g:I

    iput v15, v0, LSz0;->f:I

    :cond_15
    invoke-virtual {v0, v15, v6, v1, v9}, LSz0;->c(ILJp1;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    goto/16 :goto_12

    :pswitch_4
    invoke-virtual {v0, v7, v6, v1, v9}, LSz0;->g(ILJp1;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    goto/16 :goto_12

    :pswitch_5
    const p3, 0x7fffffff

    iget v2, v0, LSz0;->g:I

    const/16 v18, 0x1

    add-int/lit8 v2, v2, 0x1

    rem-int v2, v2, p3

    iput v2, v0, LSz0;->g:I

    iget-object v2, v0, LSz0;->d:Ljava/util/HashSet;

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v12, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    sget-object v4, LMp1;->m:LMp1;

    sget-object v5, LMp1;->n:LMp1;

    invoke-static {v3, v4, v5}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v4

    if-eqz v4, :cond_16

    const-string v4, "topPointerUp"

    invoke-static {v4, v7, v6, v1}, LKp1;->c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;

    move-result-object v4

    invoke-interface {v9, v4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_16
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_18

    sget-object v4, LMp1;->o:LMp1;

    sget-object v5, LMp1;->p:LMp1;

    invoke-static {v3, v4, v5}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v4

    if-eqz v4, :cond_17

    const-string v4, "topPointerOut"

    invoke-static {v4, v7, v6, v1}, LKp1;->c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;

    move-result-object v4

    invoke-interface {v9, v4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_17
    sget-object v4, LMp1;->i:LMp1;

    sget-object v5, LMp1;->j:LMp1;

    const/4 v8, 0x0

    invoke-static {v3, v4, v5, v8}, LSz0;->b(Ljava/util/List;LMp1;LMp1;Z)Ljava/util/ArrayList;

    move-result-object v4

    const-string v5, "topPointerLeave"

    invoke-static {v5, v6, v1, v4, v9}, LSz0;->a(Ljava/lang/String;LJp1;Landroid/view/MotionEvent;Ljava/util/ArrayList;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    :cond_18
    iget-object v4, v0, LSz0;->c:Ljava/util/HashMap;

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    if-eqz v4, :cond_1d

    sget-object v5, LMp1;->c:LMp1;

    sget-object v7, LMp1;->d:LMp1;

    invoke-static {v3, v5, v7}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v5

    if-eqz v5, :cond_1d

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_19

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    goto :goto_11

    :cond_19
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_1a

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    goto :goto_11

    :cond_1a
    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5, v4}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1b
    :goto_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LIc2;

    invoke-virtual {v5, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1b

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_1c
    move-object v3, v4

    :goto_11
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_1d

    const/4 v8, 0x0

    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LIc2;

    const-string v4, "topClick"

    iget v3, v3, LIc2;->a:I

    invoke-static {v4, v3, v6, v1}, LKp1;->c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;

    move-result-object v3

    invoke-interface {v9, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_1d
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    const/4 v10, 0x1

    if-ne v3, v10, :cond_1e

    iput v15, v0, LSz0;->f:I

    :cond_1e
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    goto :goto_12

    :pswitch_6
    const p3, 0x7fffffff

    const/4 v10, 0x1

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v12, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    iget v3, v0, LSz0;->g:I

    add-int/2addr v3, v10

    rem-int v3, v3, p3

    iput v3, v0, LSz0;->g:I

    iget-object v3, v0, LSz0;->d:Ljava/util/HashSet;

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_20

    sget-object v3, LMp1;->q:LMp1;

    sget-object v4, LMp1;->r:LMp1;

    invoke-static {v2, v3, v4}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v3

    if-eqz v3, :cond_1f

    const-string v3, "topPointerOver"

    invoke-static {v3, v7, v6, v1}, LKp1;->c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;

    move-result-object v3

    invoke-interface {v9, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_1f
    sget-object v3, LMp1;->g:LMp1;

    sget-object v4, LMp1;->h:LMp1;

    const/4 v8, 0x0

    invoke-static {v2, v3, v4, v8}, LSz0;->b(Ljava/util/List;LMp1;LMp1;Z)Ljava/util/ArrayList;

    move-result-object v3

    invoke-static {v3}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    const-string v4, "topPointerEnter"

    invoke-static {v4, v6, v1, v3, v9}, LSz0;->a(Ljava/lang/String;LJp1;Landroid/view/MotionEvent;Ljava/util/ArrayList;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    :cond_20
    sget-object v3, LMp1;->c:LMp1;

    sget-object v4, LMp1;->d:LMp1;

    invoke-static {v2, v3, v4}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v3

    if-eqz v3, :cond_21

    iget-object v3, v0, LSz0;->c:Ljava/util/HashMap;

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_21
    sget-object v3, LMp1;->e:LMp1;

    sget-object v4, LMp1;->f:LMp1;

    invoke-static {v2, v3, v4}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v2

    if-eqz v2, :cond_22

    const-string v2, "topPointerDown"

    invoke-static {v2, v7, v6, v1}, LKp1;->c(Ljava/lang/String;ILJp1;Landroid/view/MotionEvent;)LKp1;

    move-result-object v2

    invoke-interface {v9, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_22
    :goto_12
    new-instance v2, Ljava/util/HashMap;

    iget-object v3, v6, LJp1;->g:Ljava/util/HashMap;

    invoke-direct {v2, v3}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v2, v0, LSz0;->b:Ljava/util/HashMap;

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v1

    iput v1, v0, LSz0;->h:I

    iget-object v1, v0, LSz0;->b:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    iget-object v2, v0, LSz0;->d:Ljava/util/HashSet;

    invoke-interface {v2, v1}, Ljava/util/Set;->retainAll(Ljava/util/Collection;)Z

    :cond_23
    :goto_13
    :pswitch_7
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_2
        :pswitch_0
        :pswitch_7
        :pswitch_1
    .end packed-switch

    :array_0
    .array-data 4
        0x0
        0x0
    .end array-data
.end method

.method public final f(Landroid/view/View;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 5

    iget v0, p0, LSz0;->e:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p2}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object v0

    const/4 v1, 0x2

    new-array v1, v1, [I

    iget-object v2, p0, LSz0;->k:Landroid/view/ViewGroup;

    invoke-virtual {v2, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v2

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result p2

    const/4 v3, 0x0

    aget v4, v1, v3

    int-to-float v4, v4

    sub-float/2addr v2, v4

    const/4 v4, 0x1

    aget v1, v1, v4

    int-to-float v1, v1

    sub-float/2addr p2, v1

    invoke-virtual {v0, v2, p2}, Landroid/view/MotionEvent;->setLocation(FF)V

    const/4 p2, 0x3

    invoke-virtual {v0, p2}, Landroid/view/MotionEvent;->setAction(I)V

    invoke-virtual {p0, v0, p3, v3}, LSz0;->handleMotionEvent(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    iput p1, p0, LSz0;->e:I

    :cond_1
    :goto_0
    return-void
.end method

.method public final g(ILJp1;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 5

    iget v0, p2, LJp1;->b:I

    iget-object v1, p2, LJp1;->f:Ljava/util/HashMap;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    sget-object v1, LMp1;->k:LMp1;

    sget-object v2, LMp1;->l:LMp1;

    invoke-static {v0, v1, v2}, LSz0;->e(Ljava/util/List;LMp1;LMp1;)Z

    move-result v0

    if-eqz v0, :cond_1

    const v0, 0xffff

    iget v1, p0, LSz0;->g:I

    and-int/2addr v0, v1

    int-to-short v0, v0

    sget-object v1, LKp1;->g:Luq1;

    invoke-virtual {v1}, Luq1;->b()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKp1;

    if-nez v1, :cond_0

    new-instance v1, LKp1;

    invoke-direct {v1}, LKp1;-><init>()V

    :cond_0
    invoke-static {p3}, LR81;->m(Ljava/lang/Object;)V

    iget v2, p2, LJp1;->d:I

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v3

    invoke-virtual {v1, v2, p1, v3, v4}, Ld20;->init(IIJ)V

    const-string p1, "topPointerMove"

    iput-object p1, v1, LKp1;->b:Ljava/lang/String;

    invoke-static {p3}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object p1

    iput-object p1, v1, LKp1;->a:Landroid/view/MotionEvent;

    iput-short v0, v1, LKp1;->c:S

    iput-object p2, v1, LKp1;->e:LJp1;

    invoke-interface {p4, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_1
    return-void
.end method

.method public handleMotionEvent(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V
    .locals 2

    iget v0, p0, LSz0;->e:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return-void

    :cond_0
    if-eqz p3, :cond_1

    iget-boolean v0, p0, LSz0;->j:Z

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/16 v1, 0xa

    if-ne v0, v1, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, LSz0;->j:Z

    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v0

    new-instance v1, LRz0;

    invoke-direct {v1, p0, p1, p2, p3}, LRz0;-><init>(LSz0;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    invoke-virtual {v0, v1}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    return-void

    :cond_1
    invoke-virtual {p0, p1, p2, p3}, LSz0;->d(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    return-void
.end method

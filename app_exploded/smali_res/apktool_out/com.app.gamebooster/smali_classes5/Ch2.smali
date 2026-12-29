.class public LCh2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public final c:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final d:LuS1;

.field public final e:Lao2;

.field public final f:Lei2;

.field public final g:LO61;

.field public final h:[I

.field public i:J

.field public volatile j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lao2;Lei2;Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LCh2;->a:Ljava/lang/Object;

    .line 4
    new-instance v0, LuS1;

    invoke-direct {v0}, LuS1;-><init>()V

    iput-object v0, p0, LCh2;->d:LuS1;

    const/4 v1, 0x4

    .line 5
    new-array v1, v1, [I

    iput-object v1, p0, LCh2;->h:[I

    const-wide/16 v1, 0x0

    .line 6
    iput-wide v1, p0, LCh2;->i:J

    const/4 v1, 0x1

    .line 7
    iput-boolean v1, p0, LCh2;->j:Z

    .line 8
    iput-object p1, p0, LCh2;->c:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 9
    iput-object p2, p0, LCh2;->e:Lao2;

    .line 10
    iput-object p3, p0, LCh2;->f:Lei2;

    .line 11
    new-instance p1, LO61;

    invoke-direct {p1, p3, v0}, LO61;-><init>(Lei2;LuS1;)V

    iput-object p1, p0, LCh2;->g:LO61;

    .line 12
    iput-object p4, p0, LCh2;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lao2;Lf20;I)V
    .locals 2

    .line 1
    new-instance v0, Lei2;

    new-instance v1, LN61;

    invoke-direct {v1, p2}, LN61;-><init>(Lao2;)V

    invoke-direct {v0, p1, v1, p4}, Lei2;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LN61;I)V

    invoke-direct {p0, p1, p2, v0, p3}, LCh2;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lao2;Lei2;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    return-void
.end method


# virtual methods
.method public final a(LeC1;FFLjava/util/ArrayList;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p4

    move-object/from16 v2, p1

    check-cast v2, LfC1;

    iget-boolean v3, v2, LfC1;->f:Z

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-nez v3, :cond_1

    invoke-virtual {v2}, LfC1;->r()Z

    move-result v3

    if-nez v3, :cond_1

    iget-object v3, v2, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v3, :cond_0

    iget-wide v6, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v6, v7}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeIsDirtyJNI(J)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    move v3, v5

    goto :goto_1

    :cond_1
    :goto_0
    move v3, v4

    :goto_1
    iget-object v6, v2, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-nez v3, :cond_2

    return-void

    :cond_2
    invoke-virtual {v2}, LfC1;->r()Z

    move-result v3

    if-nez v3, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->e()F

    move-result v3

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->f()F

    move-result v7

    add-float v8, p2, v3

    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    move-result v9

    add-float v10, p3, v7

    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    move-result v11

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->d()F

    move-result v12

    add-float/2addr v12, v8

    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    move-result v8

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->b()F

    move-result v12

    add-float/2addr v12, v10

    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    move-result v10

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    sub-int/2addr v8, v9

    sub-int/2addr v10, v11

    iget v9, v2, LfC1;->n:I

    if-ne v3, v9, :cond_4

    iget v3, v2, LfC1;->o:I

    if-ne v7, v3, :cond_4

    iget v3, v2, LfC1;->p:I

    if-ne v8, v3, :cond_4

    iget v3, v2, LfC1;->q:I

    if-eq v10, v3, :cond_5

    :cond_4
    iget-boolean v3, v2, LfC1;->e:Z

    if-eqz v3, :cond_5

    iget v3, v2, LfC1;->a:I

    iget-object v7, v0, LCh2;->d:LuS1;

    iget-object v8, v7, LuS1;->c:LK71;

    invoke-virtual {v8}, LK71;->p()V

    iget-object v7, v7, LuS1;->b:Landroid/util/SparseBooleanArray;

    invoke-virtual {v7, v3}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v3

    if-nez v3, :cond_5

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    :goto_2
    invoke-interface {v2}, LeC1;->d()Ljava/util/ArrayList;

    move-result-object v3

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LeC1;

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->e()F

    move-result v8

    add-float v8, v8, p2

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->f()F

    move-result v9

    add-float v9, v9, p3

    invoke-virtual {v0, v7, v8, v9, v1}, LCh2;->a(LeC1;FFLjava/util/ArrayList;)V

    goto :goto_3

    :cond_6
    iget-boolean v1, v2, LfC1;->f:Z

    iget-object v8, v0, LCh2;->f:Lei2;

    if-eqz v1, :cond_7

    invoke-virtual {v2, v8}, LfC1;->u(Lei2;)V

    :cond_7
    invoke-virtual {v2}, LfC1;->r()Z

    move-result v1

    iget-object v3, v0, LCh2;->g:LO61;

    if-eqz v1, :cond_b

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->e()F

    move-result v1

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->f()F

    move-result v7

    add-float v9, p2, v1

    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    move-result v10

    add-float v11, p3, v7

    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    move-result v12

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->d()F

    move-result v13

    add-float/2addr v13, v9

    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    move-result v9

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->b()F

    move-result v13

    add-float/2addr v13, v11

    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    move-result v11

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    sub-int v13, v9, v10

    sub-int v14, v11, v12

    iget v9, v2, LfC1;->n:I

    if-ne v1, v9, :cond_9

    iget v9, v2, LfC1;->o:I

    if-ne v7, v9, :cond_9

    iget v9, v2, LfC1;->p:I

    if-ne v13, v9, :cond_9

    iget v9, v2, LfC1;->q:I

    if-eq v14, v9, :cond_8

    goto :goto_4

    :cond_8
    move v4, v5

    :cond_9
    :goto_4
    iput v1, v2, LfC1;->n:I

    iput v7, v2, LfC1;->o:I

    iput v13, v2, LfC1;->p:I

    iput v14, v2, LfC1;->q:I

    if-eqz v4, :cond_b

    if-eqz v3, :cond_a

    invoke-virtual {v3, v2}, LO61;->d(LeC1;)V

    goto :goto_5

    :cond_a
    iget-object v4, v2, LfC1;->h:LfC1;

    iget v9, v4, LfC1;->a:I

    iget v10, v2, LfC1;->a:I

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->a()LZv2;

    move-result-object v15

    iget-object v4, v8, Lei2;->h:Ljava/util/ArrayList;

    move v12, v7

    new-instance v7, Lbi2;

    move v11, v1

    invoke-direct/range {v7 .. v15}, Lbi2;-><init>(Lei2;IIIIIILZv2;)V

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_b
    :goto_5
    iput-boolean v5, v2, LfC1;->f:Z

    invoke-virtual {v2}, LfC1;->r()Z

    move-result v1

    if-eqz v1, :cond_c

    iget-object v1, v2, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v1, :cond_c

    invoke-virtual {v1}, Lcom/facebook/yoga/YogaNodeJNIBase;->h()V

    :cond_c
    iget-object v1, v3, LO61;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {v1}, Landroid/util/SparseBooleanArray;->clear()V

    return-void
.end method

.method public final b(LeC1;)V
    .locals 3

    check-cast p1, LfC1;

    iget-object v0, p1, LfC1;->b:Ljava/lang/String;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    iget-object v1, p0, LCh2;->e:Lao2;

    invoke-virtual {v1, v0}, Lao2;->a(Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;

    move-result-object v0

    instance-of v1, v0, Lrp0;

    if-eqz v1, :cond_1

    check-cast v0, Lrp0;

    invoke-interface {v0}, Lrp0;->needsCustomLayoutForChildren()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Lcom/facebook/react/uimanager/IllegalViewOperationException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Trying to measure a view using measureLayout/measureLayoutRelativeToParent relative to an ancestor that requires custom layout for it\'s children ("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, LfC1;->b:Ljava/lang/String;

    invoke-static {p1}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "). Use measure instead."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/facebook/react/uimanager/IllegalViewOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Lcom/facebook/react/uimanager/IllegalViewOperationException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Trying to use view "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, LfC1;->b:Ljava/lang/String;

    invoke-static {p1}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " as a parent, but its Manager doesn\'t extends ViewGroupManager"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/facebook/react/uimanager/IllegalViewOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c(LeC1;)V
    .locals 6

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    move-object v1, p1

    check-cast v1, LfC1;

    iget v1, v1, LfC1;->a:I

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "rootTag"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v0, ""

    const-string v1, "cssRoot.calculateLayout"

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lje0;->i(Ljava/lang/String;)V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    :try_start_0
    move-object v2, p1

    check-cast v2, LfC1;

    iget-object v2, v2, LfC1;->v:Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    move-object v3, p1

    check-cast v3, LfC1;

    iget-object v3, v3, LfC1;->w:Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {v2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v4

    const/high16 v5, 0x7fc00000    # Float.NaN

    if-nez v4, :cond_0

    move v2, v5

    goto :goto_0

    :cond_0
    invoke-static {v2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v2

    int-to-float v2, v2

    :goto_0
    invoke-static {v3}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v4

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v3}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v3

    int-to-float v5, v3

    :goto_1
    check-cast p1, LfC1;

    invoke-virtual {p1, v2, v5}, LfC1;->j(FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    iput-wide v2, p0, LCh2;->i:J

    return-void

    :catchall_0
    move-exception p1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    iput-wide v2, p0, LCh2;->i:J

    throw p1
.end method

.method public final d(ILjava/lang/String;)Z
    .locals 2

    iget-object v0, p0, LCh2;->d:LuS1;

    invoke-virtual {v0, p1}, LuS1;->a(I)LeC1;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unable to execute operation "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " on view with tag: "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ", since the view does not exist"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "ReactNative"

    invoke-static {p2, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method public final e(I)V
    .locals 7

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "batchId"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v0, ""

    const-string v1, "UIImplementation.dispatchViewUpdates"

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lje0;->i(Ljava/lang/String;)V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    :try_start_0
    invoke-virtual {p0}, LCh2;->k()V

    iget-object v0, p0, LCh2;->g:LO61;

    iget-object v0, v0, LO61;->c:Landroid/util/SparseBooleanArray;

    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->clear()V

    iget-object v1, p0, LCh2;->f:Lei2;

    iget-wide v5, p0, LCh2;->i:J

    move v2, p1

    invoke-virtual/range {v1 .. v6}, Lei2;->a(IJJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public final f()V
    .locals 2

    iget-object v0, p0, LCh2;->f:Lei2;

    iget-object v1, v0, Lei2;->h:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, v0, Lei2;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, -0x1

    invoke-virtual {p0, v0}, LCh2;->e(I)V

    :cond_0
    return-void
.end method

.method public final g(LeC1;LiC1;)V
    .locals 4

    invoke-interface {p1}, LeC1;->e()Z

    move-result v0

    if-nez v0, :cond_1

    check-cast p1, LfC1;

    iget-object v0, p1, LfC1;->d:LS92;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    iget-object v1, p0, LCh2;->g:LO61;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p1, LfC1;->b:Ljava/lang/String;

    invoke-static {v2}, LR81;->m(Ljava/lang/Object;)V

    const-string v3, "RCTView"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {p2}, LO61;->f(LiC1;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-virtual {p1, v2}, LfC1;->A(Z)V

    invoke-virtual {p1}, LfC1;->n()LZ51;

    move-result-object v2

    sget-object v3, LZ51;->c:LZ51;

    if-eq v2, v3, :cond_1

    iget-object v1, v1, LO61;->a:Lei2;

    iget v2, p1, LfC1;->a:I

    iget-object p1, p1, LfC1;->b:Ljava/lang/String;

    invoke-static {p1}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v1, v0, v2, p1, p2}, Lei2;->b(LS92;ILjava/lang/String;LiC1;)V

    :cond_1
    return-void
.end method

.method public final h(II[I)V
    .locals 6

    iget-object v0, p0, LCh2;->d:LuS1;

    invoke-virtual {v0, p1}, LuS1;->a(I)LeC1;

    move-result-object v1

    invoke-virtual {v0, p2}, LuS1;->a(I)LeC1;

    move-result-object v0

    const-string v2, "Tag "

    if-eqz v1, :cond_5

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    if-eq v1, v0, :cond_2

    move-object v3, v1

    check-cast v3, LfC1;

    iget-object v3, v3, LfC1;->h:LfC1;

    :goto_0
    if-eq v3, v0, :cond_2

    if-eqz v3, :cond_1

    iget-object v3, v3, LfC1;->h:LfC1;

    goto :goto_0

    :cond_1
    new-instance p3, Lcom/facebook/react/uimanager/IllegalViewOperationException;

    const-string v0, " is not an ancestor of tag "

    invoke-static {p2, v2, p1, v0}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Lcom/facebook/react/uimanager/IllegalViewOperationException;-><init>(Ljava/lang/String;)V

    throw p3

    :cond_2
    const/4 p1, 0x0

    if-eq v1, v0, :cond_4

    invoke-interface {v1}, LeC1;->e()Z

    move-result p2

    if-nez p2, :cond_4

    move-object p2, v1

    check-cast p2, LfC1;

    iget-object v2, p2, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {v2}, Lcom/facebook/yoga/YogaNodeJNIBase;->e()F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-virtual {v2}, Lcom/facebook/yoga/YogaNodeJNIBase;->f()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    iget-object p2, p2, LfC1;->h:LfC1;

    :goto_1
    if-eq p2, v0, :cond_3

    invoke-static {p2}, LR81;->m(Ljava/lang/Object;)V

    iget-object v4, p2, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {p0, p2}, LCh2;->b(LeC1;)V

    invoke-virtual {v4}, Lcom/facebook/yoga/YogaNodeJNIBase;->e()F

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    add-int/2addr v3, v5

    invoke-virtual {v4}, Lcom/facebook/yoga/YogaNodeJNIBase;->f()F

    move-result v4

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    add-int/2addr v2, v4

    iget-object p2, p2, LfC1;->h:LfC1;

    goto :goto_1

    :cond_3
    invoke-virtual {p0, v0}, LCh2;->b(LeC1;)V

    goto :goto_2

    :cond_4
    move v2, p1

    move v3, v2

    :goto_2
    aput v3, p3, p1

    const/4 p1, 0x1

    aput v2, p3, p1

    check-cast v1, LfC1;

    iget p1, v1, LfC1;->p:I

    const/4 p2, 0x2

    aput p1, p3, p2

    const/4 p1, 0x3

    iget p2, v1, LfC1;->q:I

    aput p2, p3, p1

    return-void

    :cond_5
    :goto_3
    new-instance p3, Lcom/facebook/react/uimanager/IllegalViewOperationException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    move p1, p2

    :goto_4
    const-string p2, " does not exist"

    invoke-static {p1, p2, v0}, LLz;->g(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Lcom/facebook/react/uimanager/IllegalViewOperationException;-><init>(Ljava/lang/String;)V

    throw p3
.end method

.method public final i(LeC1;)V
    .locals 2

    check-cast p1, LfC1;

    iget-boolean v0, p1, LfC1;->f:Z

    if-nez v0, :cond_1

    invoke-virtual {p1}, LfC1;->r()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v0, :cond_0

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeIsDirtyJNI(J)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    const/4 v0, 0x0

    :goto_1
    invoke-virtual {p1}, LfC1;->m()I

    move-result v1

    if-ge v0, v1, :cond_2

    invoke-virtual {p1, v0}, LfC1;->l(I)LfC1;

    move-result-object v1

    invoke-virtual {p0, v1}, LCh2;->i(LeC1;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    iget-object v0, p0, LCh2;->g:LO61;

    invoke-interface {p1, v0}, LeC1;->f(LO61;)V

    return-void
.end method

.method public final j(LeC1;)V
    .locals 6

    sget v0, LO61;->d:I

    check-cast p1, LfC1;

    iget-object v0, p1, LfC1;->m:Ljava/util/ArrayList;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_0

    iget-object v2, p1, LfC1;->m:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LfC1;

    iput-object v1, v2, LfC1;->l:LfC1;

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    iget-object v0, p1, LfC1;->m:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    :cond_1
    iget v0, p1, LfC1;->a:I

    iget-object v2, p0, LCh2;->d:LuS1;

    iget-object v3, v2, LuS1;->c:LK71;

    invoke-virtual {v3}, LK71;->p()V

    iget-object v3, v2, LuS1;->b:Landroid/util/SparseBooleanArray;

    invoke-virtual {v3, v0}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v3

    if-nez v3, :cond_7

    iget-object v2, v2, LuS1;->a:Landroid/util/SparseArray;

    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->remove(I)V

    invoke-virtual {p1}, LfC1;->m()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_1
    if-ltz v0, :cond_2

    invoke-virtual {p1, v0}, LfC1;->l(I)LfC1;

    move-result-object v2

    invoke-virtual {p0, v2}, LCh2;->j(LeC1;)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_2
    iget-object v0, p1, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {p1}, LfC1;->m()I

    move-result v2

    if-nez v2, :cond_3

    return-void

    :cond_3
    invoke-virtual {p1}, LfC1;->m()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    const/4 v3, 0x0

    :goto_2
    if-ltz v2, :cond_6

    if-eqz v0, :cond_4

    invoke-virtual {p1}, LfC1;->s()Z

    move-result v4

    if-nez v4, :cond_4

    invoke-virtual {v0, v2}, Lcom/facebook/yoga/YogaNodeJNIBase;->i(I)V

    :cond_4
    invoke-virtual {p1, v2}, LfC1;->l(I)LfC1;

    move-result-object v4

    iput-object v1, v4, LfC1;->h:LfC1;

    invoke-virtual {v4}, LfC1;->q()I

    move-result v5

    add-int/2addr v3, v5

    iget-object v4, v4, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Lcom/facebook/yoga/YogaNodeJNIBase;->j()V

    sget-object v5, Ldw2;->a:Ljava/lang/Object;

    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LJx;

    invoke-virtual {v5, v4}, LJx;->a(Ljava/lang/Object;)Z

    :cond_5
    add-int/lit8 v2, v2, -0x1

    goto :goto_2

    :cond_6
    iget-object v0, p1, LfC1;->g:Ljava/util/ArrayList;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {p1}, LfC1;->t()V

    iget v0, p1, LfC1;->k:I

    sub-int/2addr v0, v3

    iput v0, p1, LfC1;->k:I

    neg-int v0, v3

    invoke-virtual {p1, v0}, LfC1;->E(I)V

    return-void

    :cond_7
    new-instance p1, Lcom/facebook/react/uimanager/IllegalViewOperationException;

    const-string v1, "Trying to remove root node "

    const-string v2, " without using removeRootNode!"

    invoke-static {v0, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lcom/facebook/react/uimanager/IllegalViewOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final k()V
    .locals 14

    const-string v0, ""

    const-string v1, ": "

    const-string v2, "rootTag"

    iget-object v3, p0, LCh2;->d:LuS1;

    const-string v4, "UIImplementation.updateViewHierarchy"

    invoke-static {v4}, Lth0;->h(Ljava/lang/String;)V

    const/4 v4, 0x0

    :goto_0
    :try_start_0
    iget-object v5, v3, LuS1;->c:LK71;

    iget-object v6, v3, LuS1;->b:Landroid/util/SparseBooleanArray;

    invoke-virtual {v5}, LK71;->p()V

    invoke-virtual {v6}, Landroid/util/SparseBooleanArray;->size()I

    move-result v5

    if-ge v4, v5, :cond_3

    iget-object v5, v3, LuS1;->c:LK71;

    invoke-virtual {v5}, LK71;->p()V

    invoke-virtual {v6, v4}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    move-result v5

    invoke-virtual {v3, v5}, LuS1;->a(I)LeC1;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LfC1;

    iget-object v6, v6, LfC1;->v:Ljava/lang/Integer;

    if-eqz v6, :cond_2

    move-object v6, v5

    check-cast v6, LfC1;

    iget-object v6, v6, LfC1;->w:Ljava/lang/Integer;

    if-eqz v6, :cond_2

    const-string v6, "UIImplementation.notifyOnBeforeLayoutRecursive"

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    move-object v8, v5

    check-cast v8, LfC1;

    iget v8, v8, LfC1;->a:I

    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lje0;->i(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {p0, v5}, LCh2;->i(LeC1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    invoke-virtual {p0, v5}, LCh2;->c(LeC1;)V

    const-string v6, "UIImplementation.applyUpdatesRecursive"

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    move-object v8, v5

    check-cast v8, LfC1;

    iget v8, v8, LfC1;->a:I

    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lje0;->i(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    const/4 v7, 0x0

    invoke-virtual {p0, v5, v7, v7, v6}, LCh2;->a(LeC1;FFLjava/util/ArrayList;)V

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LeC1;

    iget-object v7, p0, LCh2;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-object v8, v6

    check-cast v8, LfC1;

    iget v8, v8, LfC1;->a:I

    move-object v9, v6

    check-cast v9, LfC1;

    iget v9, v9, LfC1;->n:I

    move-object v10, v6

    check-cast v10, LfC1;

    iget v10, v10, LfC1;->o:I

    move-object v11, v6

    check-cast v11, LfC1;

    iget v11, v11, LfC1;->p:I

    check-cast v6, LfC1;

    iget v6, v6, LfC1;->q:I

    sget-object v12, Lde1;->e:Luq1;

    invoke-virtual {v12}, Luq1;->b()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lde1;

    if-nez v12, :cond_0

    new-instance v12, Lde1;

    invoke-direct {v12}, Ld20;-><init>()V

    :cond_0
    const/4 v13, -0x1

    invoke-virtual {v12, v13, v8}, Ld20;->init(II)V

    iput v9, v12, Lde1;->a:I

    iput v10, v12, Lde1;->b:I

    iput v11, v12, Lde1;->c:I

    iput v6, v12, Lde1;->d:I

    invoke-interface {v7, v12}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    :try_start_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_4

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :catchall_2
    move-exception v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :cond_2
    :goto_3
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_0

    :cond_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.class public final LWz0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/view/ViewGroup;

.field public b:I

.field public final c:[F

.field public d:Z

.field public e:J

.field public final f:LzX1;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 2

    const-string v0, "viewGroup"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWz0;->a:Landroid/view/ViewGroup;

    const/4 p1, -0x1

    iput p1, p0, LWz0;->b:I

    const/4 p1, 0x2

    new-array p1, p1, [F

    iput-object p1, p0, LWz0;->c:[F

    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, p0, LWz0;->e:J

    new-instance p1, LzX1;

    const/4 v0, 0x3

    invoke-direct {p1, v0}, LzX1;-><init>(I)V

    iput-object p1, p0, LWz0;->f:LzX1;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 11

    iget v0, p0, LWz0;->b:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    const-string p1, "ReactNative"

    const-string p2, "Can\'t cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?"

    invoke-static {p1, p2}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-boolean v0, p0, LWz0;->d:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    const-string v2, "Expected to not have already sent a cancel for this gesture"

    invoke-static {v0, v2}, LR81;->l(ZLjava/lang/String;)V

    invoke-static {p2}, LR81;->m(Ljava/lang/Object;)V

    sget-object v0, LFc2;->f:Luq1;

    iget-object v0, p0, LWz0;->a:Landroid/view/ViewGroup;

    invoke-static {v0}, LLV1;->F(Landroid/view/View;)I

    move-result v2

    iget v3, p0, LWz0;->b:I

    sget-object v4, LGc2;->f:LGc2;

    iget-wide v6, p0, LWz0;->e:J

    const/4 v0, 0x0

    iget-object v5, p0, LWz0;->c:[F

    aget v8, v5, v0

    aget v9, v5, v1

    iget-object v10, p0, LWz0;->f:LzX1;

    move-object v5, p1

    invoke-static/range {v2 .. v10}, Lrh0;->G(IILGc2;Landroid/view/MotionEvent;JFFLzX1;)LFc2;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void
.end method

.method public final b(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    const-string v3, "ev"

    move-object/from16 v7, p1

    invoke-static {v7, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "eventDispatcher"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, Landroid/view/MotionEvent;->getAction()I

    move-result v3

    and-int/lit16 v3, v3, 0xff

    const/4 v13, 0x2

    const-string v4, "ReactNative"

    iget-object v5, v0, LWz0;->c:[F

    const/4 v14, -0x1

    const/4 v6, 0x0

    const/4 v15, 0x1

    iget-object v8, v0, LWz0;->a:Landroid/view/ViewGroup;

    if-nez v3, :cond_3

    iget v3, v0, LWz0;->b:I

    if-eq v3, v14, :cond_0

    const-string v3, "Got DOWN touch before receiving UP or CANCEL from last gesture"

    invoke-static {v4, v3}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iput-boolean v6, v0, LWz0;->d:Z

    invoke-virtual {v7}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v3

    iput-wide v3, v0, LWz0;->e:J

    invoke-virtual {v7}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    invoke-virtual {v7}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    invoke-static {v3, v4, v8, v5}, LJc2;->a(FFLandroid/view/ViewGroup;[F)I

    move-result v3

    iput v3, v0, LWz0;->b:I

    invoke-static {v8}, LLV1;->F(Landroid/view/View;)I

    move-result v3

    iget v4, v0, LWz0;->b:I

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v2, v13, v15}, LLV1;->H(Lcom/facebook/react/bridge/ReactContext;IZ)Lcom/facebook/react/bridge/UIManager;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/UIManager;->markActiveTouchForTag(II)V

    :cond_2
    :goto_0
    sget-object v2, LFc2;->f:Luq1;

    invoke-static {v8}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    move-object v9, v5

    iget v5, v0, LWz0;->b:I

    move v10, v6

    sget-object v6, LGc2;->c:LGc2;

    move-object v11, v9

    iget-wide v8, v0, LWz0;->e:J

    aget v10, v11, v10

    aget v11, v11, v15

    iget-object v12, v0, LWz0;->f:LzX1;

    invoke-static/range {v4 .. v12}, Lrh0;->G(IILGc2;Landroid/view/MotionEvent;JFFLzX1;)LFc2;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void

    :cond_3
    move-object v11, v5

    move v10, v6

    iget-boolean v5, v0, LWz0;->d:Z

    if-eqz v5, :cond_4

    return-void

    :cond_4
    iget v5, v0, LWz0;->b:I

    if-ne v5, v14, :cond_5

    const-string v1, "Unexpected state: received touch event but didn\'t get starting ACTION_DOWN for this gesture before"

    invoke-static {v4, v1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_5
    const-wide/high16 v6, -0x8000000000000000L

    if-ne v3, v15, :cond_8

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    invoke-static {v3, v4, v8, v11}, LJc2;->a(FFLandroid/view/ViewGroup;[F)I

    invoke-static {v8}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    sget-object v3, LFc2;->f:Luq1;

    iget v5, v0, LWz0;->b:I

    move-wide v7, v6

    sget-object v6, LGc2;->d:LGc2;

    move-wide/from16 v16, v7

    iget-wide v8, v0, LWz0;->e:J

    aget v10, v11, v10

    aget v11, v11, v15

    iget-object v12, v0, LWz0;->f:LzX1;

    move-object/from16 v7, p1

    invoke-static/range {v4 .. v12}, Lrh0;->G(IILGc2;Landroid/view/MotionEvent;JFFLzX1;)LFc2;

    move-result-object v3

    invoke-interface {v1, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    iget v1, v0, LWz0;->b:I

    if-nez v2, :cond_6

    goto :goto_1

    :cond_6
    invoke-static {v2, v13, v15}, LLV1;->H(Lcom/facebook/react/bridge/ReactContext;IZ)Lcom/facebook/react/bridge/UIManager;

    move-result-object v2

    if-eqz v2, :cond_7

    invoke-interface {v2, v4, v1}, Lcom/facebook/react/bridge/UIManager;->sweepActiveTouchForTag(II)V

    :cond_7
    :goto_1
    iput v14, v0, LWz0;->b:I

    const-wide/high16 v6, -0x8000000000000000L

    iput-wide v6, v0, LWz0;->e:J

    return-void

    :cond_8
    if-ne v3, v13, :cond_9

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    invoke-static {v2, v3, v8, v11}, LJc2;->a(FFLandroid/view/ViewGroup;[F)I

    sget-object v2, LFc2;->f:Luq1;

    invoke-static {v8}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    iget v5, v0, LWz0;->b:I

    sget-object v6, LGc2;->e:LGc2;

    iget-wide v8, v0, LWz0;->e:J

    aget v10, v11, v10

    aget v11, v11, v15

    iget-object v12, v0, LWz0;->f:LzX1;

    move-object/from16 v7, p1

    invoke-static/range {v4 .. v12}, Lrh0;->G(IILGc2;Landroid/view/MotionEvent;JFFLzX1;)LFc2;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void

    :cond_9
    const/4 v9, 0x5

    if-ne v3, v9, :cond_a

    sget-object v2, LFc2;->f:Luq1;

    invoke-static {v8}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    iget v5, v0, LWz0;->b:I

    sget-object v6, LGc2;->c:LGc2;

    iget-wide v8, v0, LWz0;->e:J

    aget v10, v11, v10

    aget v11, v11, v15

    iget-object v12, v0, LWz0;->f:LzX1;

    move-object/from16 v7, p1

    invoke-static/range {v4 .. v12}, Lrh0;->G(IILGc2;Landroid/view/MotionEvent;JFFLzX1;)LFc2;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void

    :cond_a
    const/4 v9, 0x6

    if-ne v3, v9, :cond_b

    sget-object v2, LFc2;->f:Luq1;

    invoke-static {v8}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    iget v5, v0, LWz0;->b:I

    sget-object v6, LGc2;->d:LGc2;

    iget-wide v8, v0, LWz0;->e:J

    aget v10, v11, v10

    aget v11, v11, v15

    iget-object v12, v0, LWz0;->f:LzX1;

    move-object/from16 v7, p1

    invoke-static/range {v4 .. v12}, Lrh0;->G(IILGc2;Landroid/view/MotionEvent;JFFLzX1;)LFc2;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void

    :cond_b
    const/4 v9, 0x3

    if-ne v3, v9, :cond_f

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v9

    iget-object v3, v0, LWz0;->f:LzX1;

    iget-object v3, v3, LzX1;->a:Ljava/lang/Object;

    check-cast v3, Landroid/util/SparseIntArray;

    long-to-int v5, v9

    invoke-virtual {v3, v5, v14}, Landroid/util/SparseIntArray;->get(II)I

    move-result v3

    if-eq v3, v14, :cond_c

    invoke-virtual/range {p0 .. p2}, LWz0;->a(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    goto :goto_2

    :cond_c
    const-string v1, "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN"

    invoke-static {v4, v1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    invoke-static {v8}, LLV1;->F(Landroid/view/View;)I

    move-result v1

    iget v3, v0, LWz0;->b:I

    if-nez v2, :cond_d

    goto :goto_3

    :cond_d
    invoke-static {v2, v13, v15}, LLV1;->H(Lcom/facebook/react/bridge/ReactContext;IZ)Lcom/facebook/react/bridge/UIManager;

    move-result-object v2

    if-eqz v2, :cond_e

    invoke-interface {v2, v1, v3}, Lcom/facebook/react/bridge/UIManager;->sweepActiveTouchForTag(II)V

    :cond_e
    :goto_3
    iput v14, v0, LWz0;->b:I

    iput-wide v6, v0, LWz0;->e:J

    return-void

    :cond_f
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Warning : touch event was ignored. Action="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " Target="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final c(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 1

    const-string v0, "androidEvent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventDispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LWz0;->d:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, LWz0;->a(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LWz0;->d:Z

    const/4 p1, -0x1

    iput p1, p0, LWz0;->b:I

    return-void
.end method

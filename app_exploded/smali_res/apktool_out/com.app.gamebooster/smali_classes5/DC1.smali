.class public final synthetic LDC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Law2;


# instance fields
.field public final synthetic a:LEC1;


# direct methods
.method public synthetic constructor <init>(LEC1;)V
    .locals 0

    iput-object p1, p0, LDC1;->a:LEC1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public g(Lcom/facebook/yoga/YogaNodeJNIBase;FLbw2;FLbw2;)J
    .locals 18

    move/from16 v0, p2

    move-object/from16 v1, p3

    move-object/from16 v2, p0

    move-object/from16 v3, p5

    iget-object v4, v2, LDC1;->a:LEC1;

    iget-object v5, v4, LEC1;->a0:Landroid/text/SpannableStringBuilder;

    iget-object v6, v4, LUy1;->A:LU62;

    if-eqz v5, :cond_f

    invoke-virtual {v4, v5, v0, v1}, LEC1;->K(Landroid/text/SpannableStringBuilder;FLbw2;)Landroid/text/Layout;

    move-result-object v7

    iget-boolean v8, v4, LUy1;->S:Z

    const/4 v9, 0x0

    const/4 v10, -0x1

    const/4 v11, 0x1

    if-eqz v8, :cond_3

    invoke-virtual {v6}, LU62;->a()I

    move-result v8

    invoke-virtual {v6}, LU62;->a()I

    move-result v6

    iget v12, v4, LUy1;->T:F

    int-to-float v8, v8

    mul-float/2addr v12, v8

    const/high16 v13, 0x40800000    # 4.0f

    invoke-static {v13}, Lth0;->X(F)F

    move-result v13

    invoke-static {v12, v13}, Ljava/lang/Math;->max(FF)F

    move-result v12

    float-to-int v12, v12

    :goto_0
    if-le v6, v12, :cond_3

    iget v13, v4, LUy1;->H:I

    if-eq v13, v10, :cond_0

    invoke-virtual {v7}, Landroid/text/Layout;->getLineCount()I

    move-result v13

    iget v14, v4, LUy1;->H:I

    if-gt v13, v14, :cond_1

    :cond_0
    sget-object v13, Lbw2;->a:Lbw2;

    if-eq v3, v13, :cond_3

    invoke-virtual {v7}, Landroid/text/Layout;->getHeight()I

    move-result v13

    int-to-float v13, v13

    cmpl-float v13, v13, p4

    if-lez v13, :cond_3

    :cond_1
    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v7}, Lth0;->X(F)F

    move-result v7

    float-to-int v7, v7

    invoke-static {v11, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    sub-int/2addr v6, v7

    int-to-float v7, v6

    div-float/2addr v7, v8

    invoke-virtual {v5}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v13

    const-class v14, Lqy1;

    invoke-virtual {v5, v9, v13, v14}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v13

    check-cast v13, [Lqy1;

    invoke-static {v13}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v13

    :goto_1
    invoke-virtual {v13}, Li1;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_2

    invoke-virtual {v13}, Li1;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lqy1;

    new-instance v15, Lqy1;

    invoke-virtual {v14}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    move-result v9

    int-to-float v9, v9

    mul-float/2addr v9, v7

    move/from16 v16, v11

    float-to-double v10, v9

    move v9, v6

    move/from16 v17, v7

    int-to-double v6, v12

    invoke-static {v10, v11, v6, v7}, Ljava/lang/Math;->max(DD)D

    move-result-wide v6

    double-to-int v6, v6

    invoke-direct {v15, v6}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    invoke-virtual {v5, v14}, Landroid/text/SpannableStringBuilder;->getSpanStart(Ljava/lang/Object;)I

    move-result v6

    invoke-virtual {v5, v14}, Landroid/text/SpannableStringBuilder;->getSpanEnd(Ljava/lang/Object;)I

    move-result v7

    invoke-virtual {v5, v14}, Landroid/text/SpannableStringBuilder;->getSpanFlags(Ljava/lang/Object;)I

    move-result v10

    invoke-virtual {v5, v15, v6, v7, v10}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    invoke-virtual {v5, v14}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    move v6, v9

    move/from16 v11, v16

    move/from16 v7, v17

    const/4 v9, 0x0

    const/4 v10, -0x1

    goto :goto_1

    :cond_2
    move v9, v6

    move/from16 v16, v11

    invoke-virtual {v4, v5, v0, v1}, LEC1;->K(Landroid/text/SpannableStringBuilder;FLbw2;)Landroid/text/Layout;

    move-result-object v7

    const/4 v9, 0x0

    const/4 v10, -0x1

    goto :goto_0

    :cond_3
    move/from16 v16, v11

    iget-boolean v6, v4, LEC1;->b0:Z

    if-eqz v6, :cond_5

    iget-object v6, v4, LfC1;->d:LS92;

    invoke-static {v6}, LR81;->m(Ljava/lang/Object;)V

    invoke-static {v5, v7, v6}, LQF0;->z(Ljava/lang/CharSequence;Landroid/text/Layout;Landroid/content/Context;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v8

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v9

    const-string v10, "lines"

    invoke-interface {v9, v10, v8}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    iget-object v8, v6, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v8}, Lcom/facebook/react/bridge/ReactContext;->hasActiveCatalystInstance()Z

    move-result v8

    if-eqz v8, :cond_4

    const-class v8, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    invoke-virtual {v6, v8}, LS92;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v6

    check-cast v6, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    iget v8, v4, LfC1;->a:I

    const-string v10, "topTextLayout"

    invoke-interface {v6, v8, v10, v9}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    goto :goto_2

    :cond_4
    new-instance v6, Lcom/facebook/react/bridge/ReactNoCrashSoftException;

    const-string v8, "Cannot get RCTEventEmitter, no CatalystInstance"

    invoke-direct {v6, v8}, Lcom/facebook/react/bridge/ReactNoCrashSoftException;-><init>(Ljava/lang/String;)V

    const-string v8, "ReactTextShadowNode"

    invoke-static {v8, v6}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_5
    :goto_2
    iget v4, v4, LUy1;->H:I

    const/4 v6, -0x1

    if-ne v4, v6, :cond_6

    invoke-virtual {v7}, Landroid/text/Layout;->getLineCount()I

    move-result v4

    goto :goto_3

    :cond_6
    int-to-double v8, v4

    invoke-virtual {v7}, Landroid/text/Layout;->getLineCount()I

    move-result v4

    int-to-double v10, v4

    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->min(DD)D

    move-result-wide v8

    double-to-int v4, v8

    :goto_3
    sget-object v6, Lbw2;->c:Lbw2;

    sget-object v8, Lbw2;->b:Lbw2;

    if-ne v1, v8, :cond_7

    goto :goto_6

    :cond_7
    const/4 v9, 0x0

    move v10, v9

    const/4 v9, 0x0

    :goto_4
    if-ge v9, v4, :cond_a

    invoke-virtual {v5}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v11

    if-lez v11, :cond_8

    invoke-virtual {v7, v9}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v11

    add-int/lit8 v11, v11, -0x1

    invoke-virtual {v5, v11}, Landroid/text/SpannableStringBuilder;->charAt(I)C

    move-result v11

    const/16 v12, 0xa

    if-ne v11, v12, :cond_8

    invoke-virtual {v7, v9}, Landroid/text/Layout;->getLineMax(I)F

    move-result v11

    goto :goto_5

    :cond_8
    invoke-virtual {v7, v9}, Landroid/text/Layout;->getLineWidth(I)F

    move-result v11

    :goto_5
    cmpl-float v12, v11, v10

    if-lez v12, :cond_9

    move v10, v11

    :cond_9
    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    :cond_a
    if-ne v1, v6, :cond_b

    cmpl-float v1, v10, v0

    if-lez v1, :cond_b

    :goto_6
    move v10, v0

    :cond_b
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-le v0, v1, :cond_c

    float-to-double v0, v10

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-float v10, v0

    :cond_c
    if-eq v3, v8, :cond_d

    add-int/lit8 v4, v4, -0x1

    invoke-virtual {v7, v4}, Landroid/text/Layout;->getLineBottom(I)I

    move-result v0

    int-to-float v0, v0

    if-ne v3, v6, :cond_e

    cmpl-float v1, v0, p4

    if-lez v1, :cond_e

    :cond_d
    move/from16 v0, p4

    :cond_e
    invoke-static {v10, v0}, Lhp2;->b(FF)J

    move-result-wide v0

    return-wide v0

    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Spannable element has not been prepared in onBeforeLayout"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

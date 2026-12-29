.class public final synthetic LIG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    const/16 p1, 0xb

    iput p1, p0, LIG;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IB)V
    .locals 0

    .line 2
    iput p1, p0, LIG;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    iget v1, v0, LIG;->a:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v2, p2

    check-cast v2, Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v4, :cond_0

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lvd;

    sget-object v7, LPL1;->c:LPH1;

    invoke-static {v6, v7, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    return-object v3

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LUm;

    iget v1, v1, LUm;->a:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v2, p2

    check-cast v2, LKO0;

    iget-object v3, v2, LKO0;->a:Ljava/lang/String;

    iget-object v2, v2, LKO0;->b:Ll92;

    sget-object v4, LPL1;->j:LPH1;

    invoke-static {v2, v4, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v1

    filled-new-array {v3, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, Loc0;

    iget v1, v1, Loc0;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v2, p2

    check-cast v2, LF82;

    iget-wide v3, v2, LF82;->a:J

    new-instance v5, LM92;

    invoke-direct {v5, v3, v4}, LM92;-><init>(J)V

    sget-object v3, LPL1;->x:LOL1;

    invoke-static {v5, v3, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v4

    iget-wide v5, v2, LF82;->b:J

    new-instance v2, LM92;

    invoke-direct {v2, v5, v6}, LM92;-><init>(J)V

    invoke-static {v2, v3, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v1

    filled-new-array {v4, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_4
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LE82;

    iget v2, v1, LE82;->a:F

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    iget v1, v1, LE82;->b:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    filled-new-array {v2, v1}, [Ljava/lang/Float;

    move-result-object v1

    invoke-static {v1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_5
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, Lv72;

    iget v1, v1, Lv72;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_6
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v2, p2

    check-cast v2, Lwd;

    iget-object v3, v2, Lwd;->b:Ljava/lang/String;

    iget-object v2, v2, Lwd;->a:Ljava/util/List;

    sget-object v4, LPL1;->b:LPH1;

    invoke-static {v2, v4, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v1

    filled-new-array {v3, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_7
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    return-object p2

    :pswitch_8
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LrL1;

    iget-object v2, v1, LrL1;->a:Ljava/util/Map;

    iget-object v1, v1, LrL1;->b:LO31;

    iget-object v3, v1, LO31;->b:[Ljava/lang/Object;

    iget-object v4, v1, LO31;->c:[Ljava/lang/Object;

    iget-object v1, v1, LO31;->a:[J

    array-length v5, v1

    add-int/lit8 v5, v5, -0x2

    if-ltz v5, :cond_5

    const/4 v6, 0x0

    move v7, v6

    :goto_1
    aget-wide v8, v1, v7

    not-long v10, v8

    const/4 v12, 0x7

    shl-long/2addr v10, v12

    and-long/2addr v10, v8

    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v10, v12

    cmp-long v10, v10, v12

    if-eqz v10, :cond_4

    sub-int v10, v7, v5

    not-int v10, v10

    ushr-int/lit8 v10, v10, 0x1f

    const/16 v11, 0x8

    rsub-int/lit8 v10, v10, 0x8

    move v12, v6

    :goto_2
    if-ge v12, v10, :cond_3

    const-wide/16 v13, 0xff

    and-long/2addr v13, v8

    const-wide/16 v15, 0x80

    cmp-long v13, v13, v15

    if-gez v13, :cond_2

    shl-int/lit8 v13, v7, 0x3

    add-int/2addr v13, v12

    aget-object v14, v3, v13

    aget-object v13, v4, v13

    check-cast v13, LtL1;

    invoke-interface {v13}, LtL1;->d()Ljava/util/Map;

    move-result-object v13

    invoke-interface {v13}, Ljava/util/Map;->isEmpty()Z

    move-result v15

    if-eqz v15, :cond_1

    invoke-interface {v2, v14}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_1
    invoke-interface {v2, v14, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    :goto_3
    shr-long/2addr v8, v11

    add-int/lit8 v12, v12, 0x1

    goto :goto_2

    :cond_3
    if-ne v10, v11, :cond_5

    :cond_4
    if-eq v7, v5, :cond_5

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_5
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_6

    const/4 v2, 0x0

    :cond_6
    return-object v2

    :pswitch_9
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    move-object/from16 v2, p2

    check-cast v2, LFG;

    add-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_a
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v2, p2

    check-cast v2, LV31;

    instance-of v3, v2, LZW1;

    if-eqz v3, :cond_8

    check-cast v2, LZW1;

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LB82;->d:LPH1;

    iget-object v4, v4, LPH1;->a:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/functions/Function2;

    invoke-interface {v4, v1, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-interface {v2}, LZW1;->c()LbX1;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, LOl1;

    invoke-direct {v3, v1, v2}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    goto :goto_4

    :cond_7
    const/4 v3, 0x0

    :goto_4
    return-object v3

    :cond_8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_b
    move-object/from16 v1, p1

    check-cast v1, Landroid/view/View;

    move-object/from16 v2, p2

    check-cast v2, LQt2;

    const-string v3, "view"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "windowInsets"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, LQt2;->a:LMt2;

    const/16 v3, 0x287

    invoke-virtual {v2, v3}, LMt2;->g(I)LSw0;

    move-result-object v2

    const-string v3, "getInsets(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    const-string v3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"

    invoke-static {v1, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/widget/FrameLayout$LayoutParams;

    iget v3, v2, LSw0;->a:I

    iget v4, v2, LSw0;->b:I

    iget v5, v2, LSw0;->c:I

    iget v2, v2, LSw0;->d:I

    invoke-virtual {v1, v3, v4, v5, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    sget-object v1, LQt2;->b:LQt2;

    return-object v1

    :pswitch_c
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LCM0;

    invoke-virtual {v1}, LCM0;->d()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_9

    const/4 v1, 0x0

    :cond_9
    return-object v1

    :pswitch_d
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LxM0;

    iget-object v2, v1, LxM0;->e:LzK0;

    iget-object v2, v2, LzK0;->b:LLl1;

    invoke-virtual {v2}, LLl1;->h()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v1, v1, LxM0;->e:LzK0;

    iget-object v1, v1, LzK0;->c:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v2, v1}, [Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_e
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LHK0;

    iget-object v2, v1, LHK0;->d:LzK0;

    iget-object v2, v2, LzK0;->b:LLl1;

    invoke-virtual {v2}, LLl1;->h()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v1, v1, LHK0;->d:LzK0;

    iget-object v1, v1, LzK0;->c:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v2, v1}, [Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_f
    move-object/from16 v1, p1

    check-cast v1, LBK0;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x1

    int-to-long v1, v1

    new-instance v3, LGi0;

    invoke-direct {v3, v1, v2}, LGi0;-><init>(J)V

    return-object v3

    :pswitch_10
    move-object/from16 v1, p1

    check-cast v1, LHA0;

    move-object/from16 v2, p2

    check-cast v2, LHA0;

    iget-wide v3, v1, LHA0;->b:J

    iget-wide v1, v2, LHA0;->b:J

    sub-long/2addr v3, v1

    invoke-static {v3, v4}, Ljava/lang/Long;->signum(J)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_11
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x1

    invoke-static {v2}, LCg2;->r0(I)I

    move-result v2

    invoke-static {v1, v2}, Lr40;->a(LXB;I)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_12
    move-object/from16 v1, p1

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/facebook/react/bridge/DynamicFromMap;->h(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    return-object v1

    :pswitch_13
    move-object/from16 v1, p1

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/facebook/react/bridge/DynamicFromMap;->a(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_14
    move-object/from16 v1, p1

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/facebook/react/bridge/DynamicFromMap;->e(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v1

    return-object v1

    :pswitch_15
    move-object/from16 v1, p1

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/facebook/react/bridge/DynamicFromMap;->d(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v1

    return-object v1

    :pswitch_16
    move-object/from16 v1, p1

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/facebook/react/bridge/DynamicFromMap;->f(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    return-object v1

    :pswitch_17
    move-object/from16 v1, p1

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/facebook/react/bridge/DynamicFromMap;->c(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_18
    move-object/from16 v1, p1

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/facebook/react/bridge/DynamicFromMap;->g(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_19
    move-object/from16 v1, p1

    check-cast v1, Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/facebook/react/bridge/DynamicFromMap;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    return-object v1

    :pswitch_1a
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LpP;

    iget-object v2, v1, LXk1;->d:LjG0;

    iget-object v2, v2, LjG0;->c:Ljava/lang/Object;

    check-cast v2, LLl1;

    invoke-virtual {v2}, LLl1;->h()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v3, v1, LXk1;->d:LjG0;

    iget-object v3, v3, LjG0;->d:Ljava/lang/Object;

    check-cast v3, LKl1;

    invoke-virtual {v3}, LKl1;->h()F

    move-result v3

    const/high16 v4, -0x41000000    # -0.5f

    const/high16 v5, 0x3f000000    # 0.5f

    invoke-static {v3, v4, v5}, Lfk0;->q(FFF)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v1}, LpP;->m()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v2, v3, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_1b
    move-object/from16 v1, p1

    check-cast v1, LHG;

    move-object/from16 v2, p2

    check-cast v2, LFG;

    invoke-interface {v1, v2}, LHG;->plus(LHG;)LHG;

    move-result-object v1

    return-object v1

    :pswitch_1c
    move-object/from16 v1, p1

    check-cast v1, LHG;

    move-object/from16 v2, p2

    check-cast v2, LFG;

    invoke-interface {v1, v2}, LHG;->plus(LHG;)LHG;

    move-result-object v1

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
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
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

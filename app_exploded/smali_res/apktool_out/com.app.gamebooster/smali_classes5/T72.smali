.class public final synthetic LT72;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LT72;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget v2, v0, LT72;->a:I

    const/4 v3, 0x1

    const-string v4, "it"

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x20

    const-wide v9, 0xffffffffL

    packed-switch v2, :pswitch_data_0

    check-cast v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    if-nez v2, :cond_0

    move-object v2, v3

    :cond_0
    const-string v4, "programmatic"

    invoke-virtual {v1, v4, v2, v3}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v5

    :cond_1
    const-string v1, "webView"

    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6

    :pswitch_0
    check-cast v1, Lld;

    iget v1, v1, Lld;->a:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    return-object v1

    :pswitch_1
    check-cast v1, Lod;

    new-instance v2, LiE1;

    iget v3, v1, Lod;->a:F

    iget v4, v1, Lod;->b:F

    iget v5, v1, Lod;->c:F

    iget v1, v1, Lod;->d:F

    invoke-direct {v2, v3, v4, v5, v1}, LiE1;-><init>(FFFF)V

    return-object v2

    :pswitch_2
    check-cast v1, LiE1;

    new-instance v2, Lod;

    iget v3, v1, LiE1;->a:F

    iget v4, v1, LiE1;->b:F

    iget v5, v1, LiE1;->c:F

    iget v1, v1, LiE1;->d:F

    invoke-direct {v2, v3, v4, v5, v1}, Lod;-><init>(FFFF)V

    return-object v2

    :pswitch_3
    check-cast v1, Lmd;

    iget v2, v1, Lmd;->a:F

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    if-gez v2, :cond_2

    move v2, v7

    :cond_2
    iget v1, v1, Lmd;->b:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    if-gez v1, :cond_3

    goto :goto_0

    :cond_3
    move v7, v1

    :goto_0
    int-to-long v1, v2

    shl-long/2addr v1, v8

    int-to-long v3, v7

    and-long/2addr v3, v9

    or-long/2addr v1, v3

    new-instance v3, LGx0;

    invoke-direct {v3, v1, v2}, LGx0;-><init>(J)V

    return-object v3

    :pswitch_4
    check-cast v1, LGx0;

    new-instance v2, Lmd;

    iget-wide v3, v1, LGx0;->a:J

    shr-long v5, v3, v8

    long-to-int v1, v5

    int-to-float v1, v1

    and-long/2addr v3, v9

    long-to-int v3, v3

    int-to-float v3, v3

    invoke-direct {v2, v1, v3}, Lmd;-><init>(FF)V

    return-object v2

    :pswitch_5
    check-cast v1, Lmd;

    iget v2, v1, Lmd;->a:F

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    iget v1, v1, Lmd;->b:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    int-to-long v2, v2

    shl-long/2addr v2, v8

    int-to-long v4, v1

    and-long/2addr v4, v9

    or-long v1, v2, v4

    new-instance v3, Lyx0;

    invoke-direct {v3, v1, v2}, Lyx0;-><init>(J)V

    return-object v3

    :pswitch_6
    check-cast v1, Lyx0;

    new-instance v2, Lmd;

    iget-wide v3, v1, Lyx0;->a:J

    shr-long v5, v3, v8

    long-to-int v1, v5

    int-to-float v1, v1

    and-long/2addr v3, v9

    long-to-int v3, v3

    int-to-float v3, v3

    invoke-direct {v2, v1, v3}, Lmd;-><init>(FF)V

    return-object v2

    :pswitch_7
    check-cast v1, Lmd;

    iget v2, v1, Lmd;->a:F

    iget v1, v1, Lmd;->b:F

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v4, v1

    shl-long v1, v2, v8

    and-long v3, v4, v9

    or-long/2addr v1, v3

    new-instance v3, Lsd1;

    invoke-direct {v3, v1, v2}, Lsd1;-><init>(J)V

    return-object v3

    :pswitch_8
    check-cast v1, Lsd1;

    new-instance v2, Lmd;

    iget-wide v3, v1, Lsd1;->a:J

    shr-long/2addr v3, v8

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    iget-wide v4, v1, Lsd1;->a:J

    and-long/2addr v4, v9

    long-to-int v1, v4

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-direct {v2, v3, v1}, Lmd;-><init>(FF)V

    return-object v2

    :pswitch_9
    check-cast v1, Lmd;

    iget v2, v1, Lmd;->a:F

    iget v1, v1, Lmd;->b:F

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v4, v1

    shl-long v1, v2, v8

    and-long v3, v4, v9

    or-long/2addr v1, v3

    new-instance v3, LoV1;

    invoke-direct {v3, v1, v2}, LoV1;-><init>(J)V

    return-object v3

    :pswitch_a
    check-cast v1, LoV1;

    new-instance v2, Lmd;

    iget-wide v3, v1, LoV1;->a:J

    shr-long/2addr v3, v8

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    iget-wide v4, v1, LoV1;->a:J

    and-long/2addr v4, v9

    long-to-int v1, v4

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-direct {v2, v3, v1}, Lmd;-><init>(FF)V

    return-object v2

    :pswitch_b
    check-cast v1, Lmd;

    iget v2, v1, Lmd;->a:F

    iget v1, v1, Lmd;->b:F

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v4, v1

    shl-long v1, v2, v8

    and-long v3, v4, v9

    or-long/2addr v1, v3

    new-instance v3, LIV;

    invoke-direct {v3, v1, v2}, LIV;-><init>(J)V

    return-object v3

    :pswitch_c
    check-cast v1, LIV;

    new-instance v2, Lmd;

    iget-wide v3, v1, LIV;->a:J

    shr-long/2addr v3, v8

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    iget-wide v4, v1, LIV;->a:J

    and-long/2addr v4, v9

    long-to-int v1, v4

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-direct {v2, v3, v1}, Lmd;-><init>(FF)V

    return-object v2

    :pswitch_d
    check-cast v1, Lld;

    iget v1, v1, Lld;->a:F

    new-instance v2, LGV;

    invoke-direct {v2, v1}, LGV;-><init>(F)V

    return-object v2

    :pswitch_e
    check-cast v1, LGV;

    new-instance v2, Lld;

    iget v1, v1, LGV;->a:F

    invoke-direct {v2, v1}, Lld;-><init>(F)V

    return-object v2

    :pswitch_f
    check-cast v1, Lld;

    iget v1, v1, Lld;->a:F

    float-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_10
    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, Lld;

    int-to-float v1, v1

    invoke-direct {v2, v1}, Lld;-><init>(F)V

    return-object v2

    :pswitch_11
    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    new-instance v2, Lld;

    invoke-direct {v2, v1}, Lld;-><init>(F)V

    return-object v2

    :pswitch_12
    check-cast v1, Landroidx/datastore/core/CorruptionException;

    invoke-static {v1}, Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataStoreProvider;->b(Landroidx/datastore/core/CorruptionException;)Lcom/unity3d/ads/datastore/UniversalRequestStoreOuterClass$UniversalRequestStore;

    move-result-object v1

    return-object v1

    :pswitch_13
    check-cast v1, Lcom/ironsource/b1;

    invoke-static {v1}, Lcom/ironsource/Ud;->b(Lcom/ironsource/b1;)Lcom/ironsource/b1;

    move-result-object v1

    return-object v1

    :pswitch_14
    check-cast v1, Lexpo/modules/kotlin/jni/JavaScriptTypedArray;

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1

    :pswitch_15
    check-cast v1, Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    return-object v5

    :pswitch_16
    check-cast v1, LYP1;

    sget-object v2, LUP1;->A:LXP1;

    invoke-interface {v1, v2, v5}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-object v5

    :pswitch_17
    check-cast v1, Lvd;

    iget-object v2, v1, Lvd;->a:Ljava/lang/Object;

    instance-of v3, v2, LLO0;

    if-eqz v3, :cond_7

    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LLO0;

    invoke-virtual {v2}, LLO0;->b()Ll92;

    move-result-object v2

    if-eqz v2, :cond_7

    iget-object v4, v2, Ll92;->a:LPX1;

    if-nez v4, :cond_4

    iget-object v4, v2, Ll92;->b:LPX1;

    if-nez v4, :cond_4

    iget-object v4, v2, Ll92;->c:LPX1;

    if-nez v4, :cond_4

    iget-object v2, v2, Ll92;->d:LPX1;

    if-nez v2, :cond_4

    goto :goto_1

    :cond_4
    new-instance v2, Lvd;

    iget-object v4, v1, Lvd;->a:Ljava/lang/Object;

    invoke-static {v4, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, LLO0;

    invoke-virtual {v4}, LLO0;->b()Ll92;

    move-result-object v3

    if-eqz v3, :cond_5

    iget-object v3, v3, Ll92;->a:LPX1;

    if-nez v3, :cond_6

    :cond_5
    new-instance v4, LPX1;

    const/16 v22, 0x0

    const v23, 0xffff

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    invoke-direct/range {v4 .. v23}, LPX1;-><init>(JJLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;I)V

    move-object v3, v4

    :cond_6
    iget v4, v1, Lvd;->b:I

    iget v5, v1, Lvd;->c:I

    invoke-direct {v2, v3, v4, v5}, Lvd;-><init>(Ljava/lang/Object;II)V

    filled-new-array {v1, v2}, [Lvd;

    move-result-object v1

    invoke-static {v1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    goto :goto_2

    :cond_7
    :goto_1
    filled-new-array {v1}, [Lvd;

    move-result-object v1

    invoke-static {v1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    :goto_2
    return-object v1

    :pswitch_18
    const-string v2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v2, LB82;

    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    sget-object v5, LPL1;->a:LPH1;

    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v4, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_9

    :cond_8
    move-object v4, v6

    goto :goto_3

    :cond_9
    if-eqz v4, :cond_8

    iget-object v5, v5, LPH1;->b:Ljava/lang/Object;

    check-cast v5, Lkotlin/jvm/functions/Function1;

    invoke-interface {v5, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lwd;

    :goto_3
    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget v3, Lv92;->c:I

    sget-object v3, LPL1;->p:LPH1;

    invoke-static {v1, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    :cond_a
    move-object v1, v6

    goto :goto_4

    :cond_b
    if-eqz v1, :cond_a

    iget-object v3, v3, LPH1;->b:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv92;

    :goto_4
    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v7, v1, Lv92;->a:J

    invoke-direct {v2, v4, v7, v8, v6}, LB82;-><init>(Lwd;JLv92;)V

    return-object v2

    :pswitch_19
    check-cast v1, Ljava/util/List;

    new-instance v2, Le82;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "null cannot be cast to non-null type kotlin.Boolean"

    invoke-static {v3, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_c

    sget-object v3, LFg1;->a:LFg1;

    goto :goto_5

    :cond_c
    sget-object v3, LFg1;->b:LFg1;

    :goto_5
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    const-string v4, "null cannot be cast to non-null type kotlin.Float"

    invoke-static {v1, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    invoke-direct {v2, v3, v1}, Le82;-><init>(LFg1;F)V

    return-object v2

    :pswitch_1a
    check-cast v1, LW72;

    invoke-virtual {v1}, LW72;->b()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_d

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    new-instance v6, LUQ;

    iget-wide v3, v1, LW72;->f:J

    sget v1, Lv92;->c:I

    and-long/2addr v3, v9

    long-to-int v1, v3

    sub-int/2addr v2, v1

    invoke-direct {v6, v7, v2}, LUQ;-><init>(II)V

    :cond_d
    return-object v6

    :pswitch_1b
    check-cast v1, LW72;

    invoke-virtual {v1}, LW72;->c()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_e

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    new-instance v6, LUQ;

    iget-wide v3, v1, LW72;->f:J

    sget v1, Lv92;->c:I

    and-long/2addr v3, v9

    long-to-int v1, v3

    sub-int/2addr v1, v2

    invoke-direct {v6, v1, v7}, LUQ;-><init>(II)V

    :cond_e
    return-object v6

    :pswitch_1c
    check-cast v1, LW72;

    invoke-virtual {v1}, LW72;->d()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_f

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    new-instance v6, LUQ;

    iget-wide v3, v1, LW72;->f:J

    sget v1, Lv92;->c:I

    and-long/2addr v3, v9

    long-to-int v1, v3

    sub-int/2addr v2, v1

    invoke-direct {v6, v7, v2}, LUQ;-><init>(II)V

    :cond_f
    return-object v6

    nop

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

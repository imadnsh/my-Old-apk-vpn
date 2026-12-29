.class public final synthetic LiX1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LiX1;LV;)V
    .locals 0

    .line 1
    const/4 p2, 0x5

    iput p2, p0, LiX1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LiX1;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LiX1;->a:I

    iput-object p1, p0, LiX1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LiX1;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/sdk/controller/v;

    check-cast p1, Lcom/ironsource/P8;

    invoke-static {v0, p1}, Lcom/ironsource/sdk/controller/v;->d(Lcom/ironsource/sdk/controller/v;Lcom/ironsource/P8;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    check-cast p1, Lkotlin/Pair;

    invoke-static {v0, p1}, Lcom/ironsource/k9;->d(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;Lkotlin/Pair;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, p1}, Lcom/ironsource/k4;->b(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_2
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    check-cast p1, LMd1;

    sget v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->o:I

    const-string v1, ""

    const-string v2, "webView"

    const-string v4, "$this$addCallback"

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz p1, :cond_5

    iget-boolean p1, p1, Ljs2;->n:Z

    if-eqz p1, :cond_2

    iget-object p1, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/webkit/WebView;->canGoBack()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/webkit/WebView;->goBack()V

    goto :goto_0

    :cond_0
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_1
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_2
    const-string p1, "backPressed"

    iget-object v4, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_3

    move-object v2, v1

    :cond_3
    invoke-virtual {v0, p1, v2, v1}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_4
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_5
    const-string p1, "options"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :pswitch_3
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/We;

    check-cast p1, Lcom/ironsource/Je;

    invoke-static {v0, p1}, Lcom/ironsource/We;->c(Lcom/ironsource/We;Lcom/ironsource/Je;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_4
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, p1}, Lcom/unity3d/services/core/di/UnityAdsModule;->b(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Ljava/lang/Throwable;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_5
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, LLg2;

    check-cast p1, LGF0;

    const-string v1, "it"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p1, LGF0;->a:LIF0;

    iget-object p1, p1, LGF0;->b:LzF0;

    if-nez v0, :cond_6

    const-string p1, "*"

    goto :goto_3

    :cond_6
    instance-of v1, p1, LLg2;

    if-eqz v1, :cond_7

    move-object v3, p1

    check-cast v3, LLg2;

    :cond_7
    if-eqz v3, :cond_9

    invoke-virtual {v3, v2}, LLg2;->a(Z)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_8

    goto :goto_1

    :cond_8
    move-object p1, v1

    goto :goto_2

    :cond_9
    :goto_1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_2
    sget-object v1, LKg2;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    if-eq v0, v2, :cond_c

    const/4 v1, 0x2

    if-eq v0, v1, :cond_b

    const/4 v1, 0x3

    if-ne v0, v1, :cond_a

    const-string v0, "out "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_3

    :cond_a
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_b
    const-string v0, "in "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_c
    :goto_3
    return-object p1

    :pswitch_6
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, LVe2;

    check-cast p1, Lrx;

    const-string v1, "$this$buildClassSerialDescriptor"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "first"

    iget-object v2, v0, LVe2;->a:LyF0;

    invoke-interface {v2}, LyF0;->getDescriptor()LAQ1;

    move-result-object v2

    invoke-static {p1, v1, v2}, Lrx;->a(Lrx;Ljava/lang/String;LAQ1;)V

    const-string v1, "second"

    iget-object v2, v0, LVe2;->b:LyF0;

    invoke-interface {v2}, LyF0;->getDescriptor()LAQ1;

    move-result-object v2

    invoke-static {p1, v1, v2}, Lrx;->a(Lrx;Ljava/lang/String;LAQ1;)V

    const-string v1, "third"

    iget-object v0, v0, LVe2;->c:LyF0;

    invoke-interface {v0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    invoke-static {p1, v1, v0}, Lrx;->a(Lrx;Ljava/lang/String;LAQ1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_7
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Lde2;

    check-cast p1, LPU;

    new-instance p1, LL8;

    const/16 v1, 0xa

    invoke-direct {p1, v0, v1}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :pswitch_8
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, LYP1;

    check-cast p1, Ly9;

    iget-object p1, p1, Ly9;->a:Landroid/view/autofill/AutofillValue;

    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->isToggle()Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-virtual {p1}, Landroid/view/autofill/AutofillValue;->getToggleValue()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    :cond_d
    if-eqz v3, :cond_f

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_e

    sget-object p1, Lkc2;->a:Lkc2;

    goto :goto_4

    :cond_e
    sget-object p1, Lkc2;->b:Lkc2;

    :goto_4
    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LUP1;->J:LXP1;

    sget-object v3, LWP1;->a:[LqF0;

    const/16 v4, 0x19

    aget-object v3, v3, v4

    invoke-interface {v0, v1, p1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    move v1, v2

    :cond_f
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_9
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Le82;

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v1, v0, Le82;->a:LKl1;

    invoke-virtual {v1}, LKl1;->h()F

    move-result v2

    add-float/2addr v2, p1

    iget-object v0, v0, Le82;->b:LKl1;

    invoke-virtual {v0}, LKl1;->h()F

    move-result v3

    cmpl-float v3, v2, v3

    if-lez v3, :cond_10

    invoke-virtual {v0}, LKl1;->h()F

    move-result p1

    invoke-virtual {v1}, LKl1;->h()F

    move-result v0

    sub-float/2addr p1, v0

    goto :goto_5

    :cond_10
    const/4 v0, 0x0

    cmpg-float v0, v2, v0

    if-gez v0, :cond_11

    invoke-virtual {v1}, LKl1;->h()F

    move-result p1

    neg-float p1, p1

    :cond_11
    :goto_5
    invoke-virtual {v1}, LKl1;->h()F

    move-result v0

    add-float/2addr v0, p1

    invoke-virtual {v1, v0}, LKl1;->i(F)V

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_a
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, LiX1;

    check-cast p1, Lze2;

    instance-of v1, p1, Lh6;

    if-eqz v1, :cond_12

    check-cast p1, Lh6;

    iget-object p1, p1, Lh6;->a:Lk0;

    invoke-virtual {v0, p1}, LiX1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_12
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_b
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, LZ62;

    check-cast p1, Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_c
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/drawable/Drawable;

    check-cast p1, LIW;

    invoke-interface {p1}, LIW;->h0()LHS;

    move-result-object v2

    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object v2

    invoke-interface {p1}, LIW;->b()J

    move-result-wide v3

    const/16 v5, 0x20

    shr-long/2addr v3, v5

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    float-to-int v3, v3

    invoke-interface {p1}, LIW;->b()J

    move-result-wide v4

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    long-to-int p1, v4

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    float-to-int p1, p1

    invoke-virtual {v0, v1, v1, v3, p1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-static {v2}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_d
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function2;

    sget-object v1, Lsh0;->b:Lnf2;

    check-cast p1, Lhd;

    iget-object v2, p1, Lhd;->e:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    iget-object v1, v1, Lnf2;->b:Lkotlin/jvm/functions/Function1;

    iget-object p1, p1, Lhd;->f:Lpd;

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, v2, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_e
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, LnX1;

    iget-object v1, v0, LnX1;->g:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v0, v0, LnX1;->i:LmX1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v0, LmX1;->b:Ljava/lang/Object;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget v3, v0, LmX1;->d:I

    iget-object v4, v0, LmX1;->c:LA31;

    if-nez v4, :cond_13

    new-instance v4, LA31;

    invoke-direct {v4}, LA31;-><init>()V

    iput-object v4, v0, LmX1;->c:LA31;

    iget-object v5, v0, LmX1;->f:LO31;

    invoke-virtual {v5, v2, v4}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_13
    invoke-virtual {v0, p1, v3, v2, v4}, LmX1;->b(Ljava/lang/Object;ILjava/lang/Object;LA31;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1

    :pswitch_f
    iget-object v0, p0, LiX1;->b:Ljava/lang/Object;

    check-cast v0, LP31;

    instance-of v1, p1, Lq02;

    if-eqz v1, :cond_14

    move-object v1, p1

    check-cast v1, Lq02;

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Lq02;->g(I)V

    :cond_14
    invoke-virtual {v0, p1}, LP31;->a(Ljava/lang/Object;)Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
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

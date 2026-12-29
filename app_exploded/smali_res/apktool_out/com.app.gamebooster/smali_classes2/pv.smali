.class public final synthetic Lpv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lpv;->a:I

    iput-object p1, p0, Lpv;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    iget v0, p0, Lpv;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/y1;

    invoke-static {v0, p1}, Lcom/applovin/impl/y1;->b(Lcom/applovin/impl/y1;Landroid/view/View;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/p1;

    invoke-static {v0, p1}, Lcom/applovin/impl/p1;->a(Lcom/applovin/impl/p1;Landroid/view/View;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/ui/view/m;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/ui/view/m;->a(Lcom/vungle/ads/internal/ui/view/m;Landroid/view/View;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/r1;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/ui/view/k;->a(Lcom/vungle/ads/internal/r1;Landroid/view/View;)V

    return-void

    :pswitch_3
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, Lio/sentry/android/core/L0;

    invoke-virtual {p1}, Landroid/app/Dialog;->cancel()V

    return-void

    :pswitch_4
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/f1;

    invoke-static {v0, p1}, Lcom/applovin/impl/f1;->f(Lcom/applovin/impl/f1;Landroid/view/View;)V

    return-void

    :pswitch_5
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    iget-object v0, p1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    move-result-object v0

    const-string v1, ""

    if-nez v0, :cond_0

    move-object v0, v1

    :cond_0
    const-string v2, "userClosed"

    invoke-virtual {p1, v2, v0, v1}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    const-string p1, "webView"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :pswitch_6
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, LvO1;

    invoke-static {p1}, LvO1;->l(LvO1;)V

    return-void

    :pswitch_7
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, LcN1;

    invoke-static {p1}, LcN1;->a(LcN1;)V

    return-void

    :pswitch_8
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, LTC1;

    invoke-static {v0, p1}, Lcom/facebook/react/views/view/ReactViewManager;->a(LTC1;Landroid/view/View;)V

    return-void

    :pswitch_9
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lsp1;

    invoke-virtual {v0}, Lsp1;->g()V

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    const v2, 0x7f0a0183

    if-ne v1, v2, :cond_2

    iget-object p1, v0, Lsp1;->q:Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v1, 0x7f0a0182

    if-ne p1, v1, :cond_3

    iget-object p1, v0, Lsp1;->r:Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    :cond_3
    :goto_0
    return-void

    :pswitch_a
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, Lip1;

    iget-object p1, p1, Lip1;->k:Lnp1;

    iget-object v0, p1, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz v0, :cond_4

    const/16 v1, 0x1d

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p1, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-interface {v0}, Landroidx/media3/common/Player;->getTrackSelectionParameters()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object v0

    iget-object v1, p1, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-virtual {v0}, Landroidx/media3/common/TrackSelectionParameters;->buildUpon()Landroidx/media3/common/TrackSelectionParameters$Builder;

    move-result-object v0

    const/4 v2, 0x3

    invoke-virtual {v0, v2}, Landroidx/media3/common/TrackSelectionParameters$Builder;->clearOverridesOfType(I)Landroidx/media3/common/TrackSelectionParameters$Builder;

    move-result-object v0

    const/4 v2, -0x3

    invoke-virtual {v0, v2}, Landroidx/media3/common/TrackSelectionParameters$Builder;->setIgnoredTextSelectionFlags(I)Landroidx/media3/common/TrackSelectionParameters$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/TrackSelectionParameters$Builder;->build()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object v0

    invoke-interface {v1, v0}, Landroidx/media3/common/Player;->setTrackSelectionParameters(Landroidx/media3/common/TrackSelectionParameters;)V

    iget-object p1, p1, Lnp1;->k:Landroid/widget/PopupWindow;

    invoke-virtual {p1}, Landroid/widget/PopupWindow;->dismiss()V

    :cond_4
    return-void

    :pswitch_b
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, Lfp1;

    iget-object v0, p1, Lfp1;->e:Lnp1;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/q;->getBindingAdapterPosition()I

    move-result p1

    iget-object v1, v0, Lnp1;->z:Landroid/view/View;

    if-nez p1, :cond_5

    iget-object p1, v0, Lnp1;->g:Ldp1;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, p1, v1}, Lnp1;->e(Landroidx/recyclerview/widget/j;Landroid/view/View;)V

    goto :goto_1

    :cond_5
    const/4 v2, 0x1

    if-ne p1, v2, :cond_6

    iget-object p1, v0, Lnp1;->i:LZo1;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, p1, v1}, Lnp1;->e(Landroidx/recyclerview/widget/j;Landroid/view/View;)V

    goto :goto_1

    :cond_6
    iget-object p1, v0, Lnp1;->k:Landroid/widget/PopupWindow;

    invoke-virtual {p1}, Landroid/widget/PopupWindow;->dismiss()V

    :goto_1
    return-void

    :pswitch_c
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, LZo1;

    iget-object p1, p1, LZo1;->k:Lnp1;

    iget-object v0, p1, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz v0, :cond_8

    const/16 v1, 0x1d

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_2

    :cond_7
    iget-object v0, p1, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-interface {v0}, Landroidx/media3/common/Player;->getTrackSelectionParameters()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object v0

    iget-object v1, p1, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/Player;

    invoke-virtual {v0}, Landroidx/media3/common/TrackSelectionParameters;->buildUpon()Landroidx/media3/common/TrackSelectionParameters$Builder;

    move-result-object v0

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Landroidx/media3/common/TrackSelectionParameters$Builder;->clearOverridesOfType(I)Landroidx/media3/common/TrackSelectionParameters$Builder;

    move-result-object v0

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Landroidx/media3/common/TrackSelectionParameters$Builder;->setTrackTypeDisabled(IZ)Landroidx/media3/common/TrackSelectionParameters$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/TrackSelectionParameters$Builder;->build()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object v0

    invoke-interface {v1, v0}, Landroidx/media3/common/Player;->setTrackSelectionParameters(Landroidx/media3/common/TrackSelectionParameters;)V

    iget-object v0, p1, Lnp1;->f:Lgp1;

    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f1300f2

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, Lgp1;->j:[Ljava/lang/String;

    aput-object v1, v0, v2

    iget-object p1, p1, Lnp1;->k:Landroid/widget/PopupWindow;

    invoke-virtual {p1}, Landroid/widget/PopupWindow;->dismiss()V

    :cond_8
    :goto_2
    return-void

    :pswitch_d
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, Lnp1;

    invoke-static {p1}, Lnp1;->a(Lnp1;)V

    return-void

    :pswitch_e
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, LAS;

    invoke-interface {p1}, LAS;->onResume()V

    return-void

    :pswitch_f
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, Lhm1;

    iget-object v0, p1, Lhm1;->f:Landroid/widget/EditText;

    if-nez v0, :cond_9

    goto :goto_4

    :cond_9
    invoke-virtual {v0}, Landroid/widget/TextView;->getSelectionEnd()I

    move-result v0

    iget-object v1, p1, Lhm1;->f:Landroid/widget/EditText;

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    move-result-object v1

    instance-of v1, v1, Landroid/text/method/PasswordTransformationMethod;

    if-eqz v1, :cond_a

    iget-object v1, p1, Lhm1;->f:Landroid/widget/EditText;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    goto :goto_3

    :cond_a
    iget-object v1, p1, Lhm1;->f:Landroid/widget/EditText;

    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    :goto_3
    if-ltz v0, :cond_b

    iget-object v1, p1, Lhm1;->f:Landroid/widget/EditText;

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setSelection(I)V

    :cond_b
    invoke-virtual {p1}, LR00;->q()V

    :goto_4
    return-void

    :pswitch_10
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/NativeAd;

    invoke-static {v0, p1}, Lcom/vungle/ads/NativeAd;->a(Lcom/vungle/ads/NativeAd;Landroid/view/View;)V

    return-void

    :pswitch_11
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/nativeAds/MaxNativeAd;

    invoke-static {v0, p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAdView;->b(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Landroid/view/View;)V

    return-void

    :pswitch_12
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, LNW0;

    invoke-virtual {p1}, LNW0;->i()V

    const/4 p1, 0x0

    throw p1

    :pswitch_13
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lte0;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Lte0;Landroid/view/View;)V

    return-void

    :pswitch_14
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;Landroid/view/View;)V

    return-void

    :pswitch_15
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, LQX;

    invoke-virtual {p1}, LQX;->u()V

    return-void

    :pswitch_16
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, LDM1;

    invoke-virtual {p1}, LDM1;->getSheetClosesOnTouchOutside()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-virtual {p1}, LDM1;->getFragment()Landroidx/fragment/app/o;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LaN1;

    invoke-virtual {p1}, LaN1;->p()V

    :cond_c
    return-void

    :pswitch_17
    iget-object v0, p0, Lpv;->b:Ljava/lang/Object;

    check-cast v0, LwI;

    iget-object v1, v0, LwI;->l0:Landroid/view/View$OnClickListener;

    if-eqz v1, :cond_d

    invoke-interface {v1, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    :cond_d
    iget-object p1, v0, LwI;->m0:Lpu;

    invoke-virtual {p1}, Lpu;->c()V

    return-void

    :pswitch_18
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, LIx;

    iget-object v0, p1, LIx;->i:Landroid/widget/EditText;

    if-nez v0, :cond_e

    goto :goto_5

    :cond_e
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-interface {v0}, Landroid/text/Editable;->clear()V

    :cond_f
    invoke-virtual {p1}, LR00;->q()V

    :goto_5
    return-void

    :pswitch_19
    iget-object p1, p0, Lpv;->b:Ljava/lang/Object;

    check-cast p1, Landroid/app/AlertDialog;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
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

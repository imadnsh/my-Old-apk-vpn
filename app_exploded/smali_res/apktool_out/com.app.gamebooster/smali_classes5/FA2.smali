.class public final synthetic LFA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, LFA2;->a:I

    iput-object p2, p0, LFA2;->b:Ljava/lang/Object;

    iput-object p3, p0, LFA2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LFA2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/x4;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/x4$b;

    invoke-static {v0, v1}, Lcom/applovin/impl/x4;->d(Lcom/applovin/impl/x4;Lcom/applovin/impl/x4$b;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinAd;

    invoke-static {v0, v1}, Lcom/applovin/impl/x2;->A(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;Lcom/applovin/sdk/AppLovinAd;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/sdk/AppLovinAdDisplayListener;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/applovin/impl/x2;->n(Lcom/applovin/sdk/AppLovinAdDisplayListener;Ljava/lang/String;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdEventListener;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAd;

    invoke-static {v0, v1}, Lcom/applovin/impl/x2;->o(Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdEventListener;Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAd;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/sdk/AppLovinPostbackListener;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/applovin/impl/x2;->B(Lcom/applovin/sdk/AppLovinPostbackListener;Ljava/lang/String;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdLoadListener;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/AppLovinError;

    invoke-static {v0, v1}, Lcom/applovin/impl/x2;->e(Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdLoadListener;Lcom/applovin/impl/sdk/AppLovinError;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/sdk/AppLovinAdClickListener;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinAd;

    invoke-static {v0, v1}, Lcom/applovin/impl/x2;->c(Lcom/applovin/sdk/AppLovinAdClickListener;Lcom/applovin/sdk/AppLovinAd;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/ui/view/n;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/ui/x;->a(Lcom/vungle/ads/internal/ui/view/n;Ljava/lang/String;)V

    return-void

    :pswitch_7
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/v0;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    invoke-static {v0, v1}, Lcom/applovin/impl/v0;->c(Lcom/applovin/impl/v0;Landroid/app/Activity;)V

    return-void

    :pswitch_8
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/sdk/controller/v;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/ironsource/sdk/controller/v;->c(Lcom/ironsource/sdk/controller/v;Ljava/lang/String;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, LKI1;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/ue;

    invoke-static {v0, v1}, Lcom/ironsource/ue;->b(LKI1;Lcom/ironsource/ue;)V

    return-void

    :pswitch_a
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/ue;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-static {v0, v1}, Lcom/ironsource/ue;->c(Lcom/ironsource/ue;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    :pswitch_b
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/tg;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/ironsource/tg;->g(Lcom/ironsource/tg;Ljava/lang/String;)V

    return-void

    :pswitch_c
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ironsourceads/banner/BannerAdView;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/t3;

    invoke-static {v0, v1}, Lcom/ironsource/t3;->c(Lcom/unity3d/ironsourceads/banner/BannerAdView;Lcom/ironsource/t3;)V

    return-void

    :pswitch_d
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/t3;

    invoke-static {v0, v1}, Lcom/ironsource/t3;->b(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/t3;)V

    return-void

    :pswitch_e
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/se;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-static {v0, v1}, Lcom/ironsource/se;->c(Lcom/ironsource/se;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    :pswitch_f
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/se;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/da;

    invoke-static {v0, v1}, Lcom/ironsource/se;->b(Lcom/ironsource/se;Lcom/ironsource/da;)V

    return-void

    :pswitch_10
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/webkit/WebView;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/applovin/impl/s8;->c(Landroid/webkit/WebView;Ljava/lang/String;)V

    return-void

    :pswitch_11
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/rc;

    invoke-static {v0, v1}, Lcom/ironsource/rc;->L(Ljava/lang/Throwable;Lcom/ironsource/rc;)V

    return-void

    :pswitch_12
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/r3;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-static {v0, v1}, Lcom/ironsource/r3;->b(Lcom/ironsource/r3;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    :pswitch_13
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/r2;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/ad/b;

    invoke-static {v0, v1}, Lcom/applovin/impl/r2;->b(Lcom/applovin/impl/r2;Lcom/applovin/impl/sdk/ad/b;)V

    return-void

    :pswitch_14
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/r2;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinAd;

    invoke-static {v0, v1}, Lcom/applovin/impl/r2;->e(Lcom/applovin/impl/r2;Lcom/applovin/sdk/AppLovinAd;)V

    return-void

    :pswitch_15
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/r2;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/applovin/impl/r2;->a(Lcom/applovin/impl/r2;Landroid/content/Context;)V

    return-void

    :pswitch_16
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/qe;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-static {v0, v1}, Lcom/ironsource/qe;->j(Lcom/ironsource/qe;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    :pswitch_17
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/q8;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Landroid/webkit/WebView;

    invoke-static {v0, v1}, Lcom/applovin/impl/q8;->e(Lcom/applovin/impl/q8;Landroid/webkit/WebView;)V

    return-void

    :pswitch_18
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/q8;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/applovin/impl/q8;->f(Lcom/applovin/impl/q8;Ljava/lang/String;)V

    return-void

    :pswitch_19
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/q5;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinAdLoadListener;

    invoke-static {v0, v1}, Lcom/applovin/impl/q5;->e(Lcom/applovin/impl/q5;Lcom/applovin/sdk/AppLovinAdLoadListener;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/q3;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/applovin/impl/q3;->b(Lcom/applovin/impl/q3;Landroid/content/Context;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/p9;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, LrN0;

    invoke-static {v0, v1}, Lcom/ironsource/p9;->b(Lcom/ironsource/p9;LrN0;)V

    return-void

    :pswitch_1c
    iget-object v0, p0, LFA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/p5;

    iget-object v1, p0, LFA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/o3;

    invoke-static {v0, v1}, Lcom/applovin/impl/p5;->e(Lcom/applovin/impl/p5;Lcom/applovin/impl/o3;)V

    return-void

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

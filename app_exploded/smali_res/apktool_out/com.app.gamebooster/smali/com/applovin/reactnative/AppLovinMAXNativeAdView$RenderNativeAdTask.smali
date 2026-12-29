.class Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/applovin/reactnative/AppLovinMAXNativeAdView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RenderNativeAdTask"
.end annotation


# instance fields
.field private final nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;


# direct methods
.method public constructor <init>(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    return-void
.end method

.method public static synthetic a(Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;)V
    .locals 0

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->lambda$run$0()V

    return-void
.end method

.method private synthetic lambda$run$0()V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->p(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->p(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-static {v0, v1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->x(Landroid/view/View;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    const-string v0, "AppLovin|SafeDK: Execution> Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->run()V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    const-string v0, "com.applovin"

    const-string v0, "com.applovin"

    invoke-static {p0}, Lcom/safedk/android/analytics/brandsafety/creatives/CreativeInfoManager;->onMaxNativeAdViewRendered(Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->safedk_AppLovinMAXNativeAdView$RenderNativeAdTask_run_bf1e77d8481765928571d804eb08c930()V

    return-void
.end method

.method public safedk_AppLovinMAXNativeAdView$RenderNativeAdTask_run_bf1e77d8481765928571d804eb08c930()V
    .locals 4

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->l(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->l(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    move-result-object v0

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->n(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->q(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Lcom/applovin/mediation/MaxAd;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->a(Ljava/util/List;Landroid/view/ViewGroup;Lcom/applovin/mediation/MaxAd;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->l(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    move-result-object v0

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->q(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Lcom/applovin/mediation/MaxAd;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->b(Lcom/applovin/mediation/MaxAd;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->p(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->p(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->nativeAdView:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->s(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lcom/applovin/reactnative/b;

    invoke-direct {v1, p0}, Lcom/applovin/reactnative/b;-><init>(Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;)V

    const-wide/16 v2, 0x1f4

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    :goto_0
    return-void
.end method

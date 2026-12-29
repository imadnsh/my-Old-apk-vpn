.class Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;
.super Lcom/applovin/mediation/nativeAds/MaxNativeAdListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/applovin/reactnative/AppLovinMAXNativeAdView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "NativeAdListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;


# direct methods
.method private constructor <init>(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-direct {p0}, Lcom/applovin/mediation/nativeAds/MaxNativeAdListener;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;-><init>(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method


# virtual methods
.method public onNativeAdClicked(Lcom/applovin/mediation/MaxAd;)V
    .locals 4

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->t(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)I

    move-result v1

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    const-string v3, "onAdClickedEvent"

    invoke-virtual {v0, v1, v2, v3, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeViewEvent(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onNativeAdLoadFailed(Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->o(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Failed to load native ad for Ad Unit ID "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with error: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdLoadFailedInfo(Ljava/lang/String;Lcom/applovin/mediation/MaxError;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object p2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->t(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)I

    move-result v0

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    const-string v2, "onAdLoadFailedEvent"

    invoke-virtual {p2, v0, v1, v2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeViewEvent(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onNativeAdLoaded(Lcom/applovin/mediation/nativeAds/MaxNativeAdView;Lcom/applovin/mediation/MaxAd;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Native ad loaded: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->o(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    const-string p1, "Native ad is of template type, failing ad load..."

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object p1

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->m(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdLoadFailedInfo(Ljava/lang/String;Lcom/applovin/mediation/MaxError;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->r(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object p2

    const-class v0, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    invoke-virtual {p2, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p2

    check-cast p2, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    const-string v1, "onAdLoadFailedEvent"

    invoke-interface {p2, v0, v1, p1}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_0
    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->v(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->u(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/applovin/mediation/MaxAd;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-interface {p2}, Lcom/applovin/mediation/MaxAd;->getNativeAd()Lcom/applovin/mediation/nativeAds/MaxNativeAd;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->w(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/applovin/mediation/nativeAds/MaxNativeAd;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;->this$0:Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->o(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void
.end method

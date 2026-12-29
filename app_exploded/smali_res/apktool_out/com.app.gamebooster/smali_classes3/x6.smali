.class public final Lx6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmB1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lx6;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final createNativeModules(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 5

    iget v0, p0, Lx6;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;

    invoke-direct {v1, p1}, Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-direct {v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0

    :pswitch_1
    sget-object v0, La61;->h:Landroid/content/Context;

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "ReactNativeFirebaseApp"

    const-string v2, "received application context."

    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    sput-object v0, La61;->h:Landroid/content/Context;

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lio/invertase/firebase/app/NativeRNFBTurboApp;

    invoke-direct {v1, p1}, Lio/invertase/firebase/app/NativeRNFBTurboApp;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lio/invertase/firebase/utils/NativeRNFBTurboUtils;

    invoke-direct {v1, p1}, Lio/invertase/firebase/utils/NativeRNFBTurboUtils;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0

    :pswitch_2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lio/invertase/firebase/analytics/NativeRNFBTurboAnalytics;

    invoke-direct {v1, p1}, Lio/invertase/firebase/analytics/NativeRNFBTurboAnalytics;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0

    :pswitch_3
    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :pswitch_4
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p1

    :pswitch_5
    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :pswitch_6
    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :pswitch_7
    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/oblador/keychain/KeychainModule;

    invoke-direct {v0, p1}, Lcom/oblador/keychain/KeychainModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_8
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sget-object v1, LwN;->g:LjU;

    if-eqz v1, :cond_1

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v1, v1, LTs;->e:Ljava/lang/Object;

    check-cast v1, LsM1;

    const-class v2, LF51;

    sget-object v3, LIF1;->a:LJF1;

    const/4 v4, 0x0

    invoke-static {v3, v2, v1, v4, v4}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF51;

    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "BridgeModule"

    invoke-virtual {v1, v2, v3}, LF51;->a(Ljava/io/File;Ljava/lang/String;)V

    new-instance v1, Lcom/app/gamebooster/BridgeModule;

    invoke-direct {v1, p1}, Lcom/app/gamebooster/BridgeModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "KoinApplication has not been started"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lcom/adjust/nativemodule/Adjust;

    invoke-direct {v1, p1}, Lcom/adjust/nativemodule/Adjust;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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

.method public final createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 2

    iget v0, p0, Lx6;->a:I

    const-string v1, "reactContext"

    packed-switch v0, :pswitch_data_0

    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p1

    :pswitch_0
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p1

    :pswitch_1
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p1

    :pswitch_2
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p1

    :pswitch_3
    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, Lcom/sbaiahmed1/reactnativeblur/ReactNativeBlurViewManager;

    invoke-direct {v0}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeBlurViewManager;-><init>()V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lcom/sbaiahmed1/reactnativeblur/ReactNativeProgressiveBlurViewManager;

    invoke-direct {v0}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeProgressiveBlurViewManager;-><init>()V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lcom/sbaiahmed1/reactnativeblur/ReactNativeBlurSwitchManager;

    invoke-direct {v0}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeBlurSwitchManager;-><init>()V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;

    invoke-direct {v0}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;-><init>()V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object p1

    :pswitch_4
    new-instance p1, Lorg/reactnative/maskedview/RNCMaskedViewManager;

    invoke-direct {p1}, Lorg/reactnative/maskedview/RNCMaskedViewManager;-><init>()V

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/facebook/react/uimanager/ViewManager;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_5
    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lcom/reactnativepagerview/PagerViewViewManager;

    invoke-direct {p1}, Lcom/reactnativepagerview/PagerViewViewManager;-><init>()V

    invoke-static {p1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_6
    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;

    invoke-direct {p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;-><init>()V

    invoke-static {p1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_7
    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :pswitch_8
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p1

    :pswitch_9
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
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

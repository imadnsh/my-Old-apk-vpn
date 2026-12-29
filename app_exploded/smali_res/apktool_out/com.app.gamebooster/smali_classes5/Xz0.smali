.class public final LXz0;
.super Lkf2;
.source "SourceFile"


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LXz0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public createNativeModules(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 2

    iget v0, p0, LXz0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, LHm;->createNativeModules(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lfr/greweb/reactnativeviewshot/RNViewShotModule;

    invoke-direct {v1, p1}, Lfr/greweb/reactnativeviewshot/RNViewShotModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0

    :pswitch_1
    new-instance v0, Lcom/shopify/reactnative/skia/RNSkiaModule;

    invoke-direct {v0, p1}, Lcom/shopify/reactnative/skia/RNSkiaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    const/4 p1, 0x1

    new-array p1, p1, [Lcom/facebook/react/bridge/NativeModule;

    const/4 v1, 0x0

    aput-object v0, p1, v1

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 4

    iget v0, p0, LXz0;->a:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    invoke-super {p0, p1}, LHm;->createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_1
    new-instance v0, Lio/sentry/react/RNSentryOnDrawReporterManager;

    invoke-direct {v0, p1}, Lio/sentry/react/RNSentryOnDrawReporterManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    new-instance p1, Lio/sentry/react/replay/RNSentryReplayMaskManager;

    invoke-direct {p1}, Lio/sentry/react/replay/RNSentryReplayMaskManager;-><init>()V

    new-instance v1, Lio/sentry/react/replay/RNSentryReplayUnmaskManager;

    invoke-direct {v1}, Lio/sentry/react/replay/RNSentryReplayUnmaskManager;-><init>()V

    filled-new-array {v0, p1, v1}, [Ljava/lang/Object;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, p1, v2

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_2
    new-instance p1, Lcom/shopify/reactnative/skia/SkiaPictureViewManager;

    invoke-direct {p1}, Lcom/shopify/reactnative/skia/SkiaPictureViewManager;-><init>()V

    new-instance v0, Lcom/shopify/reactnative/skia/WebGPUViewManager;

    invoke-direct {v0}, Lcom/shopify/reactnative/skia/WebGPUViewManager;-><init>()V

    const/4 v3, 0x2

    new-array v3, v3, [Lcom/facebook/react/uimanager/ViewManager;

    aput-object p1, v3, v2

    aput-object v0, v3, v1

    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_3
    new-instance p1, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;

    invoke-direct {p1}, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;-><init>()V

    new-array v0, v1, [Lcom/facebook/react/uimanager/ViewManager;

    aput-object p1, v0, v2

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_4
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, Lcom/reactnativecommunity/webview/RNCWebViewManager;

    invoke-direct {v0}, Lcom/reactnativecommunity/webview/RNCWebViewManager;-><init>()V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public final getModule(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;
    .locals 2

    iget v0, p0, LXz0;->a:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_0

    const-string v0, "RNSentry"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v1, Lio/sentry/react/RNSentryModule;

    invoke-direct {v1, p2}, Lio/sentry/react/RNSentryModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_0

    :cond_0
    const-string p2, "RNSentryReplayMask"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    new-instance v1, Lio/sentry/react/replay/RNSentryReplayMaskManager;

    invoke-direct {v1}, Lio/sentry/react/replay/RNSentryReplayMaskManager;-><init>()V

    goto :goto_0

    :cond_1
    const-string p2, "RNSentryReplayUnmask"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    new-instance v1, Lio/sentry/react/replay/RNSentryReplayUnmaskManager;

    invoke-direct {v1}, Lio/sentry/react/replay/RNSentryReplayUnmaskManager;-><init>()V

    :cond_2
    :goto_0
    return-object v1

    :pswitch_0
    const-string v0, "RNViewShot"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance v1, Lfr/greweb/reactnativeviewshot/RNViewShotModule;

    invoke-direct {v1, p2}, Lfr/greweb/reactnativeviewshot/RNViewShotModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    :cond_3
    return-object v1

    :pswitch_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "RNSkiaModule"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_1

    :cond_4
    new-instance v1, Lcom/shopify/reactnative/skia/RNSkiaModule;

    invoke-direct {v1, p2}, Lcom/shopify/reactnative/skia/RNSkiaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    :goto_1
    return-object v1

    :pswitch_2
    const-string v0, "RNShare"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance v1, Lcl/json/RNShare;

    invoke-direct {v1, p2}, Lcl/json/RNShare;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    :cond_5
    return-object v1

    :pswitch_3
    const-string v0, "RNGoogleSignin"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    new-instance v1, Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    invoke-direct {v1, p2}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    :cond_6
    return-object v1

    :pswitch_4
    const-string v0, "RNCWebViewModule"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_7

    new-instance v1, Lcom/reactnativecommunity/webview/RNCWebViewModule;

    invoke-direct {v1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    :cond_7
    return-object v1

    :pswitch_5
    const-string v0, "JailMonkey"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    new-instance v1, Lcom/gantix/JailMonkey/JailMonkeyModule;

    invoke-direct {v1, p2}, Lcom/gantix/JailMonkey/JailMonkeyModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    :cond_8
    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getReactModuleInfoProvider()LyA1;
    .locals 2

    iget v0, p0, LXz0;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lio/sentry/react/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0

    :pswitch_0
    new-instance v0, LCg;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0

    :pswitch_1
    new-instance v0, Lgw1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lgw1;-><init>(I)V

    return-object v0

    :pswitch_2
    new-instance v0, LCg;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0

    :pswitch_3
    new-instance v0, LCg;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0

    :pswitch_4
    new-instance v0, LCg;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0

    :pswitch_5
    new-instance v0, LCg;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

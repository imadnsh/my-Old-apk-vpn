.class public final LbZ;
.super LHm;
.source "SourceFile"


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LbZ;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget v2, v0, LbZ;->a:I

    const/4 v3, 0x6

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x0

    const/4 v8, 0x2

    const-string v9, "reactContext"

    const/4 v10, 0x1

    packed-switch v2, :pswitch_data_0

    :pswitch_0
    invoke-super/range {p0 .. p1}, LHm;->createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_1
    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/th3rdwave/safeareacontext/SafeAreaProviderManager;

    invoke-direct {v1}, Lcom/th3rdwave/safeareacontext/SafeAreaProviderManager;-><init>()V

    new-instance v2, Lcom/th3rdwave/safeareacontext/SafeAreaViewManager;

    invoke-direct {v2}, Lcom/th3rdwave/safeareacontext/SafeAreaViewManager;-><init>()V

    new-array v3, v8, [Lcom/facebook/react/uimanager/ViewManager;

    aput-object v1, v3, v7

    aput-object v2, v3, v10

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_2
    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    sget-object v9, LLs;->c:LLs;

    iput-object v9, v2, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->g:LLs;

    new-instance v9, Ljava/lang/ref/WeakReference;

    invoke-direct {v9, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v9, v2, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->h:Ljava/lang/ref/WeakReference;

    :try_start_0
    const-string v9, "react_codegen_rnscreens"

    invoke-static {v9}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v9, "ScreenDummyLayoutHelper"

    const-string v11, "[RNScreens] Failed to load react_codegen_rnscreens library."

    invoke-static {v9, v11}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    new-instance v9, Ljava/lang/ref/WeakReference;

    invoke-direct {v9, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v9, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->k:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->hasCurrentActivity()Z

    move-result v9

    if-eqz v9, :cond_0

    invoke-virtual {v2, v1}, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->b(Lcom/facebook/react/bridge/ReactApplicationContext;)Z

    move-result v9

    if-nez v9, :cond_1

    :cond_0
    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    :cond_1
    sget-object v2, LYw0;->a:LYw0;

    sget-boolean v9, LYw0;->e:Z

    if-eqz v9, :cond_2

    const-string v9, "[RNScreens]"

    const-string v11, "InsetObserverProxy registers on new context while it has not been invalidated on the old one. Please report this as issue at https://github.com/software-mansion/react-native-screens/issues"

    invoke-static {v9, v11}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    sput-boolean v10, LYw0;->e:Z

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    new-instance v1, Lcom/swmansion/rnscreens/ScreenContainerViewManager;

    invoke-direct {v1}, Lcom/swmansion/rnscreens/ScreenContainerViewManager;-><init>()V

    new-instance v2, Lcom/swmansion/rnscreens/ScreenViewManager;

    invoke-direct {v2}, Lcom/swmansion/rnscreens/ScreenViewManager;-><init>()V

    new-instance v9, Lcom/swmansion/rnscreens/ModalScreenViewManager;

    invoke-direct {v9}, Lcom/swmansion/rnscreens/ModalScreenViewManager;-><init>()V

    new-instance v11, Lcom/swmansion/rnscreens/ScreenStackViewManager;

    invoke-direct {v11}, Lcom/swmansion/rnscreens/ScreenStackViewManager;-><init>()V

    new-instance v12, Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;

    invoke-direct {v12}, Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;-><init>()V

    new-instance v13, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;

    invoke-direct {v13}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;-><init>()V

    new-instance v14, Lcom/swmansion/rnscreens/SearchBarManager;

    invoke-direct {v14}, Lcom/swmansion/rnscreens/SearchBarManager;-><init>()V

    new-instance v15, Lcom/swmansion/rnscreens/ScreenFooterManager;

    invoke-direct {v15}, Lcom/swmansion/rnscreens/ScreenFooterManager;-><init>()V

    new-instance v16, Lcom/swmansion/rnscreens/ScreenContentWrapperManager;

    invoke-direct/range {v16 .. v16}, Lcom/swmansion/rnscreens/ScreenContentWrapperManager;-><init>()V

    new-instance v17, Lcom/swmansion/rnscreens/gamma/tabs/TabsHostViewManager;

    invoke-direct/range {v17 .. v17}, Lcom/swmansion/rnscreens/gamma/tabs/TabsHostViewManager;-><init>()V

    new-instance v18, Lcom/swmansion/rnscreens/gamma/tabs/TabsScreenViewManager;

    invoke-direct/range {v18 .. v18}, Lcom/swmansion/rnscreens/gamma/tabs/TabsScreenViewManager;-><init>()V

    new-instance v19, Lcom/swmansion/rnscreens/safearea/SafeAreaViewManager;

    invoke-direct/range {v19 .. v19}, Lcom/swmansion/rnscreens/safearea/SafeAreaViewManager;-><init>()V

    new-instance v20, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;

    invoke-direct/range {v20 .. v20}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;-><init>()V

    new-instance v21, Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenViewManager;

    invoke-direct/range {v21 .. v21}, Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenViewManager;-><init>()V

    const/16 v22, 0x5

    const/16 v4, 0xe

    new-array v4, v4, [Lcom/facebook/react/uimanager/ViewManager;

    aput-object v1, v4, v7

    aput-object v2, v4, v10

    aput-object v9, v4, v8

    aput-object v11, v4, v6

    aput-object v12, v4, v5

    aput-object v13, v4, v22

    aput-object v14, v4, v3

    const/4 v1, 0x7

    aput-object v15, v4, v1

    const/16 v1, 0x8

    aput-object v16, v4, v1

    const/16 v1, 0x9

    aput-object v17, v4, v1

    const/16 v1, 0xa

    aput-object v18, v4, v1

    const/16 v1, 0xb

    aput-object v19, v4, v1

    const/16 v1, 0xc

    aput-object v20, v4, v1

    const/16 v1, 0xd

    aput-object v21, v4, v1

    invoke-static {v4}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_3
    const/16 v22, 0x5

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/reactnativekeyboardcontroller/KeyboardControllerViewManager;

    invoke-direct {v1}, Lcom/reactnativekeyboardcontroller/KeyboardControllerViewManager;-><init>()V

    new-instance v2, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;

    invoke-direct {v2}, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;-><init>()V

    new-instance v4, Lcom/reactnativekeyboardcontroller/OverKeyboardViewManager;

    invoke-direct {v4}, Lcom/reactnativekeyboardcontroller/OverKeyboardViewManager;-><init>()V

    new-instance v9, Lcom/reactnativekeyboardcontroller/KeyboardBackgroundViewManager;

    invoke-direct {v9}, Lcom/reactnativekeyboardcontroller/KeyboardBackgroundViewManager;-><init>()V

    new-instance v11, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;

    invoke-direct {v11}, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;-><init>()V

    new-instance v12, Lcom/reactnativekeyboardcontroller/KeyboardToolbarGroupViewManager;

    invoke-direct {v12}, Lcom/reactnativekeyboardcontroller/KeyboardToolbarGroupViewManager;-><init>()V

    new-array v3, v3, [Lcom/facebook/react/uimanager/ViewManager;

    aput-object v1, v3, v7

    aput-object v2, v3, v10

    aput-object v4, v3, v8

    aput-object v9, v3, v6

    aput-object v11, v3, v5

    aput-object v12, v3, v22

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final getModule(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;
    .locals 1

    iget v0, p0, LbZ;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reactContext"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "RNCSafeAreaContext"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Lcom/th3rdwave/safeareacontext/SafeAreaContextModule;

    invoke-direct {p1, p2}, Lcom/th3rdwave/safeareacontext/SafeAreaContextModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1

    :pswitch_0
    const-string v0, "s"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reactApplicationContext"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "RNSModule"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Lcom/swmansion/rnscreens/ScreensModule;

    invoke-direct {p1, p2}, Lcom/swmansion/rnscreens/ScreensModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return-object p1

    :pswitch_1
    const-string v0, "RNCConfigModule"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    new-instance p1, Lcom/lugg/RNCConfig/RNCConfigModule;

    invoke-direct {p1, p2}, Lcom/lugg/RNCConfig/RNCConfigModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_2

    :cond_2
    const/4 p1, 0x0

    :goto_2
    return-object p1

    :pswitch_2
    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reactContext"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "NitroModules"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, Lcom/margelo/nitro/NitroModules;

    invoke-direct {p1, p2}, Lcom/margelo/nitro/NitroModules;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_3

    :cond_3
    const/4 p1, 0x0

    :goto_3
    return-object p1

    :pswitch_3
    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reactContext"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "KeyboardController"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance p1, Lcom/reactnativekeyboardcontroller/KeyboardControllerModule;

    invoke-direct {p1, p2}, Lcom/reactnativekeyboardcontroller/KeyboardControllerModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_4

    :cond_4
    const-string v0, "StatusBarManager"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, Lcom/reactnativekeyboardcontroller/StatusBarManagerCompatModule;

    invoke-direct {p1, p2}, Lcom/reactnativekeyboardcontroller/StatusBarManagerCompatModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_4

    :cond_5
    const/4 p1, 0x0

    :goto_4
    return-object p1

    :pswitch_4
    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reactContext"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "RNEdgeToEdge"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    new-instance p1, Lcom/zoontek/rnedgetoedge/EdgeToEdgeModule;

    invoke-direct {p1, p2}, Lcom/zoontek/rnedgetoedge/EdgeToEdgeModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_5

    :cond_6
    const/4 p1, 0x0

    :goto_5
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getReactModuleInfoProvider()LyA1;
    .locals 11

    iget v0, p0, LbZ;->a:I

    packed-switch v0, :pswitch_data_0

    const-class v0, Lcom/th3rdwave/safeareacontext/SafeAreaContextModule;

    filled-new-array {v0}, [Ljava/lang/Class;

    move-result-object v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const/4 v2, 0x0

    aget-object v0, v0, v2

    const-class v2, LxA1;

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v2

    check-cast v2, LxA1;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v2}, LxA1;->name()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lcom/facebook/react/module/model/ReactModuleInfo;

    invoke-interface {v2}, LxA1;->name()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v2}, LxA1;->needsEagerInit()Z

    move-result v8

    invoke-interface {v2}, LxA1;->isCxxModule()Z

    move-result v9

    const/4 v10, 0x1

    const/4 v7, 0x1

    invoke-direct/range {v4 .. v10}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    new-instance v0, LXF;

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, LXF;-><init>(ILjava/util/HashMap;)V

    return-object v0

    :pswitch_0
    new-instance v0, LCg;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0

    :pswitch_1
    new-instance v0, Lgw1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lgw1;-><init>(I)V

    return-object v0

    :pswitch_2
    new-instance v0, LCg;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0

    :pswitch_3
    new-instance v0, LCg;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0

    :pswitch_4
    new-instance v0, LCg;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LCg;-><init>(I)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

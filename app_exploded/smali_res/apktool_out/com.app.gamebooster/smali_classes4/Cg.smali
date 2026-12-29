.class public final synthetic LCg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyA1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LCg;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 31

    move-object/from16 v0, p0

    iget v1, v0, LCg;->a:I

    packed-switch v1, :pswitch_data_0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v3, "RNViewShot"

    const-string v4, "RNViewShot"

    const/4 v5, 0x0

    const/4 v8, 0x1

    invoke-direct/range {v2 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    const-string v3, "RNViewShot"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_0
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v7, 0x0

    const/4 v8, 0x1

    const-string v3, "RNShare"

    const-string v4, "RNShare"

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v2 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    const-string v3, "RNShare"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_1
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v3, "RNSModule"

    const-string v4, "RNSModule"

    const/4 v5, 0x0

    const/4 v8, 0x1

    invoke-direct/range {v2 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    const-string v3, "RNSModule"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_2
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v3, "RNGoogleSignin"

    const-string v4, "RNGoogleSignin"

    const/4 v5, 0x0

    const/4 v8, 0x1

    invoke-direct/range {v2 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    const-string v3, "RNGoogleSignin"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_3
    const-class v1, LxA1;

    const-class v2, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    invoke-virtual {v2, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v1, LxA1;

    new-instance v3, Lcom/facebook/react/module/model/ReactModuleInfo;

    invoke-interface {v1}, LxA1;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v1}, LxA1;->canOverrideExistingModule()Z

    move-result v6

    invoke-interface {v1}, LxA1;->needsEagerInit()Z

    move-result v7

    invoke-interface {v1}, LxA1;->isCxxModule()Z

    move-result v8

    const/4 v9, 0x1

    invoke-direct/range {v3 .. v9}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "RNGestureHandlerModule"

    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v1

    return-object v1

    :pswitch_4
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v7, 0x0

    const/4 v8, 0x1

    const-string v3, "RNCWebViewModule"

    const-string v4, "RNCWebViewModule"

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v2 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    const-string v3, "RNCWebViewModule"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_5
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v3, "NitroModules"

    const-string v4, "NitroModules"

    const/4 v5, 0x0

    const/4 v8, 0x1

    invoke-direct/range {v2 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    const-string v3, "NitroModules"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_6
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    return-object v1

    :pswitch_7
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v3, "KeyboardController"

    const-string v4, "KeyboardController"

    const/4 v5, 0x0

    const/4 v8, 0x1

    invoke-direct/range {v2 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    const-string v3, "KeyboardController"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move v14, v8

    new-instance v8, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-string v9, "StatusBarManager"

    const-string v10, "StatusBarManager"

    const/4 v11, 0x1

    invoke-direct/range {v8 .. v14}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    const-string v2, "StatusBarManager"

    invoke-virtual {v1, v2, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_8
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v3, "JailMonkey"

    const-string v4, "JailMonkey"

    const/4 v5, 0x0

    const/4 v8, 0x1

    invoke-direct/range {v2 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    const-string v3, "JailMonkey"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_9
    new-instance v4, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v9, 0x0

    const/4 v10, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-string v5, "NativeAndroidOverlay"

    const-string v6, "NativeAndroidOverlay"

    invoke-direct/range {v4 .. v10}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v5, Lkotlin/Pair;

    const-string v1, "NativeAndroidOverlay"

    invoke-direct {v5, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v11, 0x0

    const/4 v12, 0x1

    const/4 v10, 0x0

    const-string v7, "NativeApkUpdater"

    const-string v8, "NativeApkUpdater"

    invoke-direct/range {v6 .. v12}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "NativeApkUpdater"

    invoke-direct {v1, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v12, 0x0

    const/4 v13, 0x1

    const-string v8, "NativeAuth"

    const-string v9, "NativeAuth"

    invoke-direct/range {v7 .. v13}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v2, Lkotlin/Pair;

    const-string v3, "NativeAuth"

    invoke-direct {v2, v3, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v13, 0x0

    const/4 v14, 0x1

    const-string v9, "NativeappNetwork"

    const-string v10, "NativeappNetwork"

    invoke-direct/range {v8 .. v14}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v3, Lkotlin/Pair;

    const-string v4, "NativeappNetwork"

    invoke-direct {v3, v4, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v9, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v14, 0x0

    const/4 v15, 0x1

    const-string v10, "NativeappDeviceInfo"

    const-string v11, "NativeappDeviceInfo"

    invoke-direct/range {v9 .. v15}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v4, Lkotlin/Pair;

    const-string v6, "NativeappDeviceInfo"

    invoke-direct {v4, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v10, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v15, 0x0

    const/16 v16, 0x1

    const-string v11, "NativeEventDispatch"

    const-string v12, "NativeEventDispatch"

    invoke-direct/range {v10 .. v16}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v6, Lkotlin/Pair;

    const-string v7, "NativeEventDispatch"

    invoke-direct {v6, v7, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v11, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v16, 0x0

    const/16 v17, 0x1

    const-string v12, "NativeIcmpPing"

    const-string v13, "NativeIcmpPing"

    invoke-direct/range {v11 .. v17}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v7, Lkotlin/Pair;

    const-string v8, "NativeIcmpPing"

    invoke-direct {v7, v8, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v12, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v17, 0x0

    const/16 v18, 0x1

    const-string v13, "NativeLogging"

    const-string v14, "NativeLogging"

    invoke-direct/range {v12 .. v18}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v8, Lkotlin/Pair;

    const-string v9, "NativeLogging"

    invoke-direct {v8, v9, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v18, 0x0

    const/16 v19, 0x1

    const-string v14, "NativeMgmNotifications"

    const-string v15, "NativeMgmNotifications"

    invoke-direct/range {v13 .. v19}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v9, Lkotlin/Pair;

    const-string v10, "NativeMgmNotifications"

    invoke-direct {v9, v10, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v19, 0x0

    const/16 v20, 0x1

    const-string v15, "NativeOptimization"

    const-string v16, "NativeOptimization"

    invoke-direct/range {v14 .. v20}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v10, Lkotlin/Pair;

    const-string v11, "NativeOptimization"

    invoke-direct {v10, v11, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v20, 0x0

    const/16 v21, 0x1

    const-string v16, "NativeLocalNotifications"

    const-string v17, "NativeLocalNotifications"

    invoke-direct/range {v15 .. v21}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v11, Lkotlin/Pair;

    const-string v12, "NativeLocalNotifications"

    invoke-direct {v11, v12, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v16, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v21, 0x0

    const/16 v22, 0x1

    const-string v17, "NativeRamCleaner"

    const-string v18, "NativeRamCleaner"

    invoke-direct/range {v16 .. v22}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    move-object/from16 v12, v16

    new-instance v13, Lkotlin/Pair;

    const-string v14, "NativeRamCleaner"

    invoke-direct {v13, v14, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v21, 0x1

    const/16 v18, 0x0

    const-string v16, "NativePlatform"

    const-string v17, "NativePlatform"

    invoke-direct/range {v15 .. v21}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v12, Lkotlin/Pair;

    const-string v14, "NativePlatform"

    invoke-direct {v12, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v16, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v21, 0x0

    const-string v17, "NativeSession"

    const-string v18, "NativeSession"

    invoke-direct/range {v16 .. v22}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    move-object/from16 v14, v16

    new-instance v15, Lkotlin/Pair;

    const-string v0, "NativeSession"

    invoke-direct {v15, v0, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v16, Lcom/facebook/react/module/model/ReactModuleInfo;

    const-string v17, "NativeSpeedTest"

    const-string v18, "NativeSpeedTest"

    invoke-direct/range {v16 .. v22}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    move-object/from16 v0, v16

    new-instance v14, Lkotlin/Pair;

    move-object/from16 v16, v1

    const-string v1, "NativeSpeedTest"

    invoke-direct {v14, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v17, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v22, 0x0

    const/16 v23, 0x1

    const-string v18, "NativeUser"

    const-string v19, "NativeUser"

    invoke-direct/range {v17 .. v23}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    move-object/from16 v0, v17

    new-instance v1, Lkotlin/Pair;

    move-object/from16 v17, v2

    const-string v2, "NativeUser"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v18, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v23, 0x0

    const/16 v24, 0x1

    const-string v19, "NativeVpn"

    const-string v20, "NativeVpn"

    invoke-direct/range {v18 .. v24}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    move-object/from16 v0, v18

    new-instance v2, Lkotlin/Pair;

    move-object/from16 v20, v1

    const-string v1, "NativeVpn"

    invoke-direct {v2, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v21, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v26, 0x0

    const/16 v27, 0x1

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-string v22, "NativeConnectionStats"

    const-string v23, "NativeConnectionStats"

    invoke-direct/range {v21 .. v27}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    move-object/from16 v0, v21

    new-instance v1, Lkotlin/Pair;

    move-object/from16 v21, v2

    const-string v2, "NativeConnectionStats"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v22, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v27, 0x0

    const/16 v28, 0x1

    const-string v23, "NativeDnsOptimizer"

    const-string v24, "NativeDnsOptimizer"

    invoke-direct/range {v22 .. v28}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    move-object/from16 v0, v22

    new-instance v2, Lkotlin/Pair;

    move-object/from16 v22, v1

    const-string v1, "NativeDnsOptimizer"

    invoke-direct {v2, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v23, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v28, 0x0

    const/16 v29, 0x1

    const-string v24, "NativeWidget"

    const-string v25, "NativeWidget"

    invoke-direct/range {v23 .. v29}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    move-object/from16 v0, v23

    new-instance v1, Lkotlin/Pair;

    move-object/from16 v23, v2

    const-string v2, "NativeWidget"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v24, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/16 v29, 0x0

    const/16 v30, 0x1

    const-string v25, "NativeWebView"

    const-string v26, "NativeWebView"

    invoke-direct/range {v24 .. v30}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    move-object/from16 v0, v24

    new-instance v2, Lkotlin/Pair;

    move-object/from16 v24, v1

    const-string v1, "NativeWebView"

    invoke-direct {v2, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v25, v2

    move-object/from16 v19, v14

    move-object/from16 v18, v15

    move-object v14, v10

    move-object v15, v11

    move-object v10, v6

    move-object v11, v7

    move-object/from16 v6, v16

    move-object/from16 v7, v17

    move-object/from16 v17, v12

    move-object/from16 v16, v13

    move-object v12, v8

    move-object v13, v9

    move-object v8, v3

    move-object v9, v4

    filled-new-array/range {v5 .. v25}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_a
    new-instance v1, Lcom/facebook/react/module/model/ReactModuleInfo;

    const/4 v5, 0x1

    const/4 v6, 0x0

    const-string v2, "RNEdgeToEdge"

    const-string v3, "RNEdgeToEdge"

    const/4 v4, 0x0

    const/4 v7, 0x1

    invoke-direct/range {v1 .. v7}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZ)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "RNEdgeToEdge"

    invoke-direct {v0, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_b
    sget-object v0, Lt00;->a:Lt00;

    return-object v0

    :pswitch_c
    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXPackage;->b()Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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

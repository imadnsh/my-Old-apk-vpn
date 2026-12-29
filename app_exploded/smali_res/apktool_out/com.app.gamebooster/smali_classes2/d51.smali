.class public final Ld51;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final APP_SHEET_BUG_CHECK_ENABLED_FIELD_NUMBER:I = 0x4

.field public static final BOLD_SDK_NEXT_SESSION_ENABLED_FIELD_NUMBER:I = 0x3

.field public static final COLLECT_ACCELEROMETER_FIELD_NUMBER:I = 0x16

.field public static final COLLECT_GOOGLE_APP_ID_FIELD_NUMBER:I = 0x12

.field public static final COLLECT_ILR_DATA_FIELD_NUMBER:I = 0x8

.field public static final COLLECT_LIFECYCLE_EVENTS_FIELD_NUMBER:I = 0xf

.field private static final DEFAULT_INSTANCE:Ld51;

.field public static final DISABLE_CUSTOM_SCHEME_FIELD_NUMBER:I = 0xa

.field public static final DISABLE_GRID_COLLECTION_FIELD_NUMBER:I = 0x9

.field public static final ENABLE_COHERENCE_LIBRARY_FIELD_NUMBER:I = 0x13

.field public static final ENABLE_DATA_LIBRARY_REQUEST_ATTRIBUTES_FIELD_NUMBER:I = 0x21

.field public static final ENABLE_DATA_LIBRARY_TOKEN_ATTRIBUTES_FIELD_NUMBER:I = 0x1f

.field public static final ENABLE_DATA_LIBRARY_WASM_DATA_FIELD_NUMBER:I = 0x20

.field public static final ENABLE_LOAD_SUCCESS_OPERATIVE_EVENT_FIELD_NUMBER:I = 0x24

.field public static final ENABLE_SKADNETWORK_ID_COMPRESSION_FIELD_NUMBER:I = 0x26

.field public static final ENABLE_WEB_VIEW_PROBE_FIELD_NUMBER:I = 0x22

.field public static final ENABLE_WORKMANAGER_FALLBACK_FIELD_NUMBER:I = 0x23

.field public static final ENSURE_CACHE_FOLDER_EXISTENCES_FIELD_NUMBER:I = 0xd

.field public static final FULLSCREEN_NAV_BAR_MODE_FIELD_NUMBER:I = 0x14

.field public static final MEASURE_BRIDGE_PERFORMANCE_FIELD_NUMBER:I = 0x18

.field public static final NATIVE_START_MODE_FIELD_NUMBER:I = 0x10

.field public static final OPENGL_GPU_ENABLED_FIELD_NUMBER:I = 0x1

.field public static final OPPORTUNITY_ID_PLACEMENT_VALIDATION_FIELD_NUMBER:I = 0x2

.field public static final PARALLEL_NATIVE_ASSET_CACHING_FIELD_NUMBER:I = 0x25

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PRE_SHOW_WEBVIEW_STRATEGY_FIELD_NUMBER:I = 0x19

.field public static final RECOVER_FULLSCREEN_DISPLAY_ENABLED_FIELD_NUMBER:I = 0x1d

.field public static final RECOVER_FULLSCREEN_DISPLAY_MAX_BACKGROUND_AGE_MS_FIELD_NUMBER:I = 0x1e

.field public static final RECOVER_TERMINATED_WEBVIEWS_FIELD_NUMBER:I = 0x5

.field public static final RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER:I = 0x1c

.field public static final SHOULD_ALLOW_FETCH_TO_ACCESS_CACHE_FIELD_NUMBER:I = 0x17

.field public static final SHOULD_HANDLE_WEBVIEW_CACHING_FIELD_NUMBER:I = 0x6

.field public static final SHOULD_INIT_ADQ_WITH_GAME_ID_FIELD_NUMBER:I = 0x15

.field public static final SHOULD_SEND_IAP_HISTORY_FIELD_NUMBER:I = 0x7

.field public static final USE_CURRENT_ACTIVITY_FOR_SHOW_FIELD_NUMBER:I = 0x1b

.field public static final USE_FILES_DIR_FIELD_NUMBER:I = 0xb

.field public static final USE_OPTIMISTIC_WEBVIEW_CACHE_FIELD_NUMBER:I = 0x11

.field public static final USE_TRY_CATCH_IN_DOWNLOAD_QUEUE_FIELD_NUMBER:I = 0xc

.field public static final WEBVIEW_LESS_LOAD_PARALLEL_ACTIVITY_LAUNCH_FIELD_NUMBER:I = 0xe

.field public static final WEBVIEW_POOL_SIZE_FIELD_NUMBER:I = 0x1a


# instance fields
.field private appSheetBugCheckEnabled_:Z

.field private boldSdkNextSessionEnabled_:Z

.field private collectAccelerometer_:Z

.field private collectGoogleAppId_:Z

.field private collectIlrData_:Z

.field private collectLifecycleEvents_:Z

.field private disableCustomScheme_:Z

.field private disableGridCollection_:Z

.field private enableCoherenceLibrary_:Z

.field private enableDataLibraryRequestAttributes_:Z

.field private enableDataLibraryTokenAttributes_:Z

.field private enableDataLibraryWasmData_:Z

.field private enableLoadSuccessOperativeEvent_:Z

.field private enableSkadnetworkIdCompression_:Z

.field private enableWebViewProbe_:Z

.field private enableWorkmanagerFallback_:Z

.field private ensureCacheFolderExistences_:Z

.field private fullscreenNavBarMode_:I

.field private measureBridgePerformance_:Z

.field private nativeStartMode_:I

.field private openglGpuEnabled_:Z

.field private opportunityIdPlacementValidation_:Z

.field private parallelNativeAssetCaching_:Z

.field private preShowWebviewStrategy_:I

.field private recoverFullscreenDisplayEnabled_:Z

.field private recoverFullscreenDisplayMaxBackgroundAgeMs_:I

.field private recoverTerminatedWebviews_:Z

.field private retryShowWithCurrentActivity_:Z

.field private shouldAllowFetchToAccessCache_:Z

.field private shouldHandleWebviewCaching_:Z

.field private shouldInitAdqWithGameId_:Z

.field private shouldSendIapHistory_:Z

.field private useCurrentActivityForShow_:Z

.field private useFilesDir_:Z

.field private useOptimisticWebviewCache_:Z

.field private useTryCatchInDownloadQueue_:Z

.field private webviewLessLoadParallelActivityLaunch_:Z

.field private webviewPoolSize_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld51;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, Ld51;->DEFAULT_INSTANCE:Ld51;

    const-class v1, Ld51;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static H()Lc51;
    .locals 1

    sget-object v0, Ld51;->DEFAULT_INSTANCE:Ld51;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lc51;

    return-object v0
.end method

.method public static e(Ld51;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld51;->boldSdkNextSessionEnabled_:Z

    return-void
.end method

.method public static j()Ld51;
    .locals 1

    sget-object v0, Ld51;->DEFAULT_INSTANCE:Ld51;

    return-object v0
.end method


# virtual methods
.method public final A()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->shouldHandleWebviewCaching_:Z

    return v0
.end method

.method public final B()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->shouldInitAdqWithGameId_:Z

    return v0
.end method

.method public final C()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->shouldSendIapHistory_:Z

    return v0
.end method

.method public final D()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->useCurrentActivityForShow_:Z

    return v0
.end method

.method public final E()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->useFilesDir_:Z

    return v0
.end method

.method public final F()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->useOptimisticWebviewCache_:Z

    return v0
.end method

.method public final G()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->useTryCatchInDownloadQueue_:Z

    return v0
.end method

.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 40

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, Ld51;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, Ld51;

    monitor-enter v1

    :try_start_0
    sget-object v0, Ld51;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ld51;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    return-object v0

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    return-object v0

    :pswitch_1
    sget-object v0, Ld51;->DEFAULT_INSTANCE:Ld51;

    return-object v0

    :pswitch_2
    new-instance v0, Lc51;

    sget-object v1, Ld51;->DEFAULT_INSTANCE:Ld51;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, Ld51;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "openglGpuEnabled_"

    const-string v3, "opportunityIdPlacementValidation_"

    const-string v4, "boldSdkNextSessionEnabled_"

    const-string v5, "appSheetBugCheckEnabled_"

    const-string v6, "recoverTerminatedWebviews_"

    const-string v7, "shouldHandleWebviewCaching_"

    const-string v8, "shouldSendIapHistory_"

    const-string v9, "collectIlrData_"

    const-string v10, "disableGridCollection_"

    const-string v11, "disableCustomScheme_"

    const-string v12, "useFilesDir_"

    const-string v13, "useTryCatchInDownloadQueue_"

    const-string v14, "ensureCacheFolderExistences_"

    const-string v15, "webviewLessLoadParallelActivityLaunch_"

    const-string v16, "collectLifecycleEvents_"

    const-string v17, "nativeStartMode_"

    const-string v18, "useOptimisticWebviewCache_"

    const-string v19, "collectGoogleAppId_"

    const-string v20, "enableCoherenceLibrary_"

    const-string v21, "fullscreenNavBarMode_"

    const-string v22, "shouldInitAdqWithGameId_"

    const-string v23, "collectAccelerometer_"

    const-string v24, "shouldAllowFetchToAccessCache_"

    const-string v25, "measureBridgePerformance_"

    const-string v26, "preShowWebviewStrategy_"

    const-string v27, "webviewPoolSize_"

    const-string v28, "useCurrentActivityForShow_"

    const-string v29, "retryShowWithCurrentActivity_"

    const-string v30, "recoverFullscreenDisplayEnabled_"

    const-string v31, "recoverFullscreenDisplayMaxBackgroundAgeMs_"

    const-string v32, "enableDataLibraryTokenAttributes_"

    const-string v33, "enableDataLibraryWasmData_"

    const-string v34, "enableDataLibraryRequestAttributes_"

    const-string v35, "enableWebViewProbe_"

    const-string v36, "enableWorkmanagerFallback_"

    const-string v37, "enableLoadSuccessOperativeEvent_"

    const-string v38, "parallelNativeAssetCaching_"

    const-string v39, "enableSkadnetworkIdCompression_"

    filled-new-array/range {v2 .. v39}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000&\u0000\u0000\u0001&&\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007\u0005\u0007\u0006\u0007\u0007\u0007\u0008\u0007\t\u0007\n\u0007\u000b\u0007\u000c\u0007\r\u0007\u000e\u0007\u000f\u0007\u0010\u000c\u0011\u0007\u0012\u0007\u0013\u0007\u0014\u000c\u0015\u0007\u0016\u0007\u0017\u0007\u0018\u0007\u0019\u000c\u001a\u0004\u001b\u0007\u001c\u0007\u001d\u0007\u001e\u000b\u001f\u0007 \u0007!\u0007\"\u0007#\u0007$\u0007%\u0007&\u0007"

    sget-object v2, Ld51;->DEFAULT_INSTANCE:Ld51;

    invoke-static {v2, v1, v0}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_5
    const/4 v0, 0x0

    return-object v0

    :pswitch_6
    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final f()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->collectAccelerometer_:Z

    return v0
.end method

.method public final g()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->collectGoogleAppId_:Z

    return v0
.end method

.method public final h()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->collectIlrData_:Z

    return v0
.end method

.method public final i()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->collectLifecycleEvents_:Z

    return v0
.end method

.method public final k()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->disableCustomScheme_:Z

    return v0
.end method

.method public final l()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->enableCoherenceLibrary_:Z

    return v0
.end method

.method public final m()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->enableDataLibraryRequestAttributes_:Z

    return v0
.end method

.method public final n()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->enableDataLibraryTokenAttributes_:Z

    return v0
.end method

.method public final o()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->enableDataLibraryWasmData_:Z

    return v0
.end method

.method public final p()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->enableLoadSuccessOperativeEvent_:Z

    return v0
.end method

.method public final q()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->enableWebViewProbe_:Z

    return v0
.end method

.method public final r()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->enableWorkmanagerFallback_:Z

    return v0
.end method

.method public final s()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->ensureCacheFolderExistences_:Z

    return v0
.end method

.method public final t()Li51;
    .locals 2

    iget v0, p0, Ld51;->nativeStartMode_:I

    if-eqz v0, :cond_4

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    sget-object v0, Li51;->f:Li51;

    goto :goto_0

    :cond_1
    sget-object v0, Li51;->e:Li51;

    goto :goto_0

    :cond_2
    sget-object v0, Li51;->d:Li51;

    goto :goto_0

    :cond_3
    sget-object v0, Li51;->c:Li51;

    goto :goto_0

    :cond_4
    sget-object v0, Li51;->b:Li51;

    :goto_0
    if-nez v0, :cond_5

    sget-object v0, Li51;->g:Li51;

    :cond_5
    return-object v0
.end method

.method public final u()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->openglGpuEnabled_:Z

    return v0
.end method

.method public final v()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->opportunityIdPlacementValidation_:Z

    return v0
.end method

.method public final w()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->recoverFullscreenDisplayEnabled_:Z

    return v0
.end method

.method public final x()I
    .locals 1

    iget v0, p0, Ld51;->recoverFullscreenDisplayMaxBackgroundAgeMs_:I

    return v0
.end method

.method public final y()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->recoverTerminatedWebviews_:Z

    return v0
.end method

.method public final z()Z
    .locals 1

    iget-boolean v0, p0, Ld51;->retryShowWithCurrentActivity_:Z

    return v0
.end method

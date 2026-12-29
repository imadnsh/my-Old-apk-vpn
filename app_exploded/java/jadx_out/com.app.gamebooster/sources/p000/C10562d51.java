package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: d51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10562d51 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int APP_SHEET_BUG_CHECK_ENABLED_FIELD_NUMBER = 4;
    public static final int BOLD_SDK_NEXT_SESSION_ENABLED_FIELD_NUMBER = 3;
    public static final int COLLECT_ACCELEROMETER_FIELD_NUMBER = 22;
    public static final int COLLECT_GOOGLE_APP_ID_FIELD_NUMBER = 18;
    public static final int COLLECT_ILR_DATA_FIELD_NUMBER = 8;
    public static final int COLLECT_LIFECYCLE_EVENTS_FIELD_NUMBER = 15;
    private static final C10562d51 DEFAULT_INSTANCE;
    public static final int DISABLE_CUSTOM_SCHEME_FIELD_NUMBER = 10;
    public static final int DISABLE_GRID_COLLECTION_FIELD_NUMBER = 9;
    public static final int ENABLE_COHERENCE_LIBRARY_FIELD_NUMBER = 19;
    public static final int ENABLE_DATA_LIBRARY_REQUEST_ATTRIBUTES_FIELD_NUMBER = 33;
    public static final int ENABLE_DATA_LIBRARY_TOKEN_ATTRIBUTES_FIELD_NUMBER = 31;
    public static final int ENABLE_DATA_LIBRARY_WASM_DATA_FIELD_NUMBER = 32;
    public static final int ENABLE_LOAD_SUCCESS_OPERATIVE_EVENT_FIELD_NUMBER = 36;
    public static final int ENABLE_SKADNETWORK_ID_COMPRESSION_FIELD_NUMBER = 38;
    public static final int ENABLE_WEB_VIEW_PROBE_FIELD_NUMBER = 34;
    public static final int ENABLE_WORKMANAGER_FALLBACK_FIELD_NUMBER = 35;
    public static final int ENSURE_CACHE_FOLDER_EXISTENCES_FIELD_NUMBER = 13;
    public static final int FULLSCREEN_NAV_BAR_MODE_FIELD_NUMBER = 20;
    public static final int MEASURE_BRIDGE_PERFORMANCE_FIELD_NUMBER = 24;
    public static final int NATIVE_START_MODE_FIELD_NUMBER = 16;
    public static final int OPENGL_GPU_ENABLED_FIELD_NUMBER = 1;
    public static final int OPPORTUNITY_ID_PLACEMENT_VALIDATION_FIELD_NUMBER = 2;
    public static final int PARALLEL_NATIVE_ASSET_CACHING_FIELD_NUMBER = 37;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PRE_SHOW_WEBVIEW_STRATEGY_FIELD_NUMBER = 25;
    public static final int RECOVER_FULLSCREEN_DISPLAY_ENABLED_FIELD_NUMBER = 29;
    public static final int RECOVER_FULLSCREEN_DISPLAY_MAX_BACKGROUND_AGE_MS_FIELD_NUMBER = 30;
    public static final int RECOVER_TERMINATED_WEBVIEWS_FIELD_NUMBER = 5;
    public static final int RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER = 28;
    public static final int SHOULD_ALLOW_FETCH_TO_ACCESS_CACHE_FIELD_NUMBER = 23;
    public static final int SHOULD_HANDLE_WEBVIEW_CACHING_FIELD_NUMBER = 6;
    public static final int SHOULD_INIT_ADQ_WITH_GAME_ID_FIELD_NUMBER = 21;
    public static final int SHOULD_SEND_IAP_HISTORY_FIELD_NUMBER = 7;
    public static final int USE_CURRENT_ACTIVITY_FOR_SHOW_FIELD_NUMBER = 27;
    public static final int USE_FILES_DIR_FIELD_NUMBER = 11;
    public static final int USE_OPTIMISTIC_WEBVIEW_CACHE_FIELD_NUMBER = 17;
    public static final int USE_TRY_CATCH_IN_DOWNLOAD_QUEUE_FIELD_NUMBER = 12;
    public static final int WEBVIEW_LESS_LOAD_PARALLEL_ACTIVITY_LAUNCH_FIELD_NUMBER = 14;
    public static final int WEBVIEW_POOL_SIZE_FIELD_NUMBER = 26;
    private boolean appSheetBugCheckEnabled_;
    private boolean boldSdkNextSessionEnabled_;
    private boolean collectAccelerometer_;
    private boolean collectGoogleAppId_;
    private boolean collectIlrData_;
    private boolean collectLifecycleEvents_;
    private boolean disableCustomScheme_;
    private boolean disableGridCollection_;
    private boolean enableCoherenceLibrary_;
    private boolean enableDataLibraryRequestAttributes_;
    private boolean enableDataLibraryTokenAttributes_;
    private boolean enableDataLibraryWasmData_;
    private boolean enableLoadSuccessOperativeEvent_;
    private boolean enableSkadnetworkIdCompression_;
    private boolean enableWebViewProbe_;
    private boolean enableWorkmanagerFallback_;
    private boolean ensureCacheFolderExistences_;
    private int fullscreenNavBarMode_;
    private boolean measureBridgePerformance_;
    private int nativeStartMode_;
    private boolean openglGpuEnabled_;
    private boolean opportunityIdPlacementValidation_;
    private boolean parallelNativeAssetCaching_;
    private int preShowWebviewStrategy_;
    private boolean recoverFullscreenDisplayEnabled_;
    private int recoverFullscreenDisplayMaxBackgroundAgeMs_;
    private boolean recoverTerminatedWebviews_;
    private boolean retryShowWithCurrentActivity_;
    private boolean shouldAllowFetchToAccessCache_;
    private boolean shouldHandleWebviewCaching_;
    private boolean shouldInitAdqWithGameId_;
    private boolean shouldSendIapHistory_;
    private boolean useCurrentActivityForShow_;
    private boolean useFilesDir_;
    private boolean useOptimisticWebviewCache_;
    private boolean useTryCatchInDownloadQueue_;
    private boolean webviewLessLoadParallelActivityLaunch_;
    private int webviewPoolSize_;

    static {
        C10562d51 c10562d51 = new C10562d51();
        DEFAULT_INSTANCE = c10562d51;
        AbstractC3086e.registerDefaultInstance(C10562d51.class, c10562d51);
    }

    /* renamed from: H */
    public static C10398c51 m28693H() {
        return (C10398c51) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: e */
    public static void m28694e(C10562d51 c10562d51) {
        c10562d51.boldSdkNextSessionEnabled_ = true;
    }

    /* renamed from: j */
    public static C10562d51 m28695j() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A */
    public final boolean m28696A() {
        return this.shouldHandleWebviewCaching_;
    }

    /* renamed from: B */
    public final boolean m28697B() {
        return this.shouldInitAdqWithGameId_;
    }

    /* renamed from: C */
    public final boolean m28698C() {
        return this.shouldSendIapHistory_;
    }

    /* renamed from: D */
    public final boolean m28699D() {
        return this.useCurrentActivityForShow_;
    }

    /* renamed from: E */
    public final boolean m28700E() {
        return this.useFilesDir_;
    }

    /* renamed from: F */
    public final boolean m28701F() {
        return this.useOptimisticWebviewCache_;
    }

    /* renamed from: G */
    public final boolean m28702G() {
        return this.useTryCatchInDownloadQueue_;
    }

    @Override // com.google.protobuf.AbstractC3086e
    public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
        InterfaceC9865Wl1 interfaceC9865Wl1;
        switch (enumC9690Tf0.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000&\u0000\u0000\u0001&&\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007\u0005\u0007\u0006\u0007\u0007\u0007\b\u0007\t\u0007\n\u0007\u000b\u0007\f\u0007\r\u0007\u000e\u0007\u000f\u0007\u0010\f\u0011\u0007\u0012\u0007\u0013\u0007\u0014\f\u0015\u0007\u0016\u0007\u0017\u0007\u0018\u0007\u0019\f\u001a\u0004\u001b\u0007\u001c\u0007\u001d\u0007\u001e\u000b\u001f\u0007 \u0007!\u0007\"\u0007#\u0007$\u0007%\u0007&\u0007", new Object[]{"openglGpuEnabled_", "opportunityIdPlacementValidation_", "boldSdkNextSessionEnabled_", "appSheetBugCheckEnabled_", "recoverTerminatedWebviews_", "shouldHandleWebviewCaching_", "shouldSendIapHistory_", "collectIlrData_", "disableGridCollection_", "disableCustomScheme_", "useFilesDir_", "useTryCatchInDownloadQueue_", "ensureCacheFolderExistences_", "webviewLessLoadParallelActivityLaunch_", "collectLifecycleEvents_", "nativeStartMode_", "useOptimisticWebviewCache_", "collectGoogleAppId_", "enableCoherenceLibrary_", "fullscreenNavBarMode_", "shouldInitAdqWithGameId_", "collectAccelerometer_", "shouldAllowFetchToAccessCache_", "measureBridgePerformance_", "preShowWebviewStrategy_", "webviewPoolSize_", "useCurrentActivityForShow_", "retryShowWithCurrentActivity_", "recoverFullscreenDisplayEnabled_", "recoverFullscreenDisplayMaxBackgroundAgeMs_", "enableDataLibraryTokenAttributes_", "enableDataLibraryWasmData_", "enableDataLibraryRequestAttributes_", "enableWebViewProbe_", "enableWorkmanagerFallback_", "enableLoadSuccessOperativeEvent_", "parallelNativeAssetCaching_", "enableSkadnetworkIdCompression_"});
            case 3:
                return new C10562d51();
            case 4:
                return new C10398c51(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C10562d51.class) {
                    try {
                        interfaceC9865Wl1 = PARSER;
                        if (interfaceC9865Wl1 == null) {
                            interfaceC9865Wl1 = new C9258Lf0();
                            PARSER = interfaceC9865Wl1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC9865Wl1;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: f */
    public final boolean m28703f() {
        return this.collectAccelerometer_;
    }

    /* renamed from: g */
    public final boolean m28704g() {
        return this.collectGoogleAppId_;
    }

    /* renamed from: h */
    public final boolean m28705h() {
        return this.collectIlrData_;
    }

    /* renamed from: i */
    public final boolean m28706i() {
        return this.collectLifecycleEvents_;
    }

    /* renamed from: k */
    public final boolean m28707k() {
        return this.disableCustomScheme_;
    }

    /* renamed from: l */
    public final boolean m28708l() {
        return this.enableCoherenceLibrary_;
    }

    /* renamed from: m */
    public final boolean m28709m() {
        return this.enableDataLibraryRequestAttributes_;
    }

    /* renamed from: n */
    public final boolean m28710n() {
        return this.enableDataLibraryTokenAttributes_;
    }

    /* renamed from: o */
    public final boolean m28711o() {
        return this.enableDataLibraryWasmData_;
    }

    /* renamed from: p */
    public final boolean m28712p() {
        return this.enableLoadSuccessOperativeEvent_;
    }

    /* renamed from: q */
    public final boolean m28713q() {
        return this.enableWebViewProbe_;
    }

    /* renamed from: r */
    public final boolean m28714r() {
        return this.enableWorkmanagerFallback_;
    }

    /* renamed from: s */
    public final boolean m28715s() {
        return this.ensureCacheFolderExistences_;
    }

    /* renamed from: t */
    public final EnumC11377i51 m28716t() {
        int i = this.nativeStartMode_;
        EnumC11377i51 enumC11377i51 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : EnumC11377i51.NATIVE_START_MODE_ON_DISPLAY : EnumC11377i51.NATIVE_START_MODE_ON_SHOW : EnumC11377i51.NATIVE_START_MODE_DRY_RUN_ON_DISPLAY : EnumC11377i51.NATIVE_START_MODE_DRY_RUN_ON_SHOW : EnumC11377i51.NATIVE_START_MODE_UNSPECIFIED;
        return enumC11377i51 == null ? EnumC11377i51.UNRECOGNIZED : enumC11377i51;
    }

    /* renamed from: u */
    public final boolean m28717u() {
        return this.openglGpuEnabled_;
    }

    /* renamed from: v */
    public final boolean m28718v() {
        return this.opportunityIdPlacementValidation_;
    }

    /* renamed from: w */
    public final boolean m28719w() {
        return this.recoverFullscreenDisplayEnabled_;
    }

    /* renamed from: x */
    public final int m28720x() {
        return this.recoverFullscreenDisplayMaxBackgroundAgeMs_;
    }

    /* renamed from: y */
    public final boolean m28721y() {
        return this.recoverTerminatedWebviews_;
    }

    /* renamed from: z */
    public final boolean m28722z() {
        return this.retryShowWithCurrentActivity_;
    }
}

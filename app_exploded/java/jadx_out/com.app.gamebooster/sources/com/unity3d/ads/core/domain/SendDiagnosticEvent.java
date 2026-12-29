package com.unity3d.ads.core.domain;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.C8065rs;
import p000.EnumC7472jT;
import p000.EnumC7960qT;
import p000.InterfaceC0481HG;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J\u0084\u0001\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH¦\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0084\u0001\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00142\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH¦\u0002¢\u0006\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "", "", "event", "", "value", "", "tags", "", "intTags", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "tokenNumber", "Lus;", "errorToken", "Lcom/unity3d/ads/MediationInfo;", "mediationInfo", "LTi2;", "invoke", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;)V", "LqT;", "(LqT;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;)V", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface SendDiagnosticEvent {
    public static final String AD_PLAYER_RECOVERY_FAILURE_TIME = "native_ad_player_recovery_failure_time";
    public static final String AD_PLAYER_RECOVERY_SUCCESS_TIME = "native_ad_player_recovery_success_time";
    public static final String AD_REFRESH_OUTCOME = "native_ad_refresh_outcome";
    public static final String APP_ACTIVE = "app_active";
    public static final String ASSET_CACHE_FAILURE_TIME = "native_asset_cache_failure_time";
    public static final String ASSET_CACHE_SUCCESS_TIME = "native_asset_cache_success_time";
    public static final String ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT = "attempt_insert_null_diagnostic_event";
    public static final String AVAILABLE = "available";
    public static final String AWAITED_INIT = "awaited_init";
    public static final String BANNER_DESTROYED = "native_banner_destroyed";
    public static final String BRIDGE_SEND_EVENT_FAILED = "bridge_send_event_failed";
    public static final String CACHE_SOURCE = "cache_source";
    public static final String COHERENCE_EXECUTE_WASM_TIME = "native_coherence_execute_wasm_time";
    public static final String COHERENCE_GET_COMMON_ATTRIBUTES_TIME = "native_coherence_get_common_attributes_time";
    public static final String COHERENCE_INIT_TIME = "native_coherence_init_time";
    public static final String COHERENCE_WARM_WASM_TIME = "native_coherence_warm_wasm_time";
    public static final String COMPLETE_STATE = "complete_state";
    public static final String COROUTINE_NAME = "coroutine_name";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String DEFERRED_WEBVIEW_BUILD_FAILURE_TIME = "native_deferred_webview_build_failure_time";
    public static final String DEFERRED_WEBVIEW_BUILD_SUCCESS_TIME = "native_deferred_webview_build_success_time";
    public static final String GAME_ID = "game_id";
    public static final String IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";
    public static final String INIT_DI_RESOLUTION_TIME = "native_init_di_resolution_time";
    public static final String INIT_GAME_ID_CHANGED = "native_initialize_game_id_changed";
    public static final String INIT_GAME_ID_SAME = "native_initialize_game_id_same";
    public static final String INIT_MISSED_NATIVE_PARSING = "native_initialize_missed_native_parsing";
    public static final String INIT_PAYLOAD_BUILD_TIME = "native_init_payload_build_time";
    public static final String INIT_TEST_MODE_CHANGED = "native_initialize_test_mode_changed";
    public static final String INIT_TEST_MODE_SAME = "native_initialize_test_mode_same";
    public static final String INIT_TOTAL_TIME = "native_init_total_time";
    public static final String INSTALL_REFERRAL_FETCH_COMPLETED = "install_referral_fetch_completed";
    public static final String INSTALL_REFERRAL_FETCH_FAILED = "install_referral_fetch_failed";
    public static final String INSTALL_REFERRAL_FETCH_TIMED_OUT = "install_referral_fetch_timed_out";
    public static final String IS_RETRY = "is_retry";
    public static final String KOTLIN_VERSION = "kotlin_version";
    public static final String LOAD_CONFIG_FAILURE_TIME = "native_load_config_failure_time";
    public static final String LOAD_CONFIG_SUCCESS_TIME = "native_load_config_success_time";
    public static final String MEDIATION_ADAPTER_VERSION = "mediation_adapter_version";
    public static final String MEDIATION_PROVIDER = "mediation_provider";
    public static final String MEDIATION_VERSION = "mediation_version";
    public static final String MODULES_INIT_ENABLED = "modules_init_enabled";
    public static final String MODULE_COUNT = "module_count";
    public static final String MODULE_NAME = "module_name";
    public static final String NETWORK_CLIENT = "network_client";
    public static final String NETWORK_FAILURE = "native_network_failure_time";
    public static final String NETWORK_PARSE = "native_network_parse_failure";
    public static final String NEW_API = "new_api";
    public static final String NULL_DIAGNOSTIC_EVENT = "null_diagnostic_event";
    public static final String OM_ACTIVATE_FAILURE = "om_activate_failure_time";
    public static final String OM_ACTIVATE_STARTED = "om_activate_started";
    public static final String OM_ACTIVATE_SUCCESS = "om_activate_success_time";
    public static final String OM_IMPRESSION_OCCURRED_FAILURE = "om_impression_occurred_failure";
    public static final String OM_IMPRESSION_OCCURRED_SUCCESS = "om_impression_occurred_success";
    public static final String OM_SESSION_FINISH_FAILURE = "om_session_finish_failure";
    public static final String OM_SESSION_FINISH_SUCCESS = "om_session_finish_success";
    public static final String OM_SESSION_START_FAILURE = "om_session_start_failure";
    public static final String OM_SESSION_START_SUCCESS = "om_session_start_success";
    public static final String OPERATION = "operation";
    public static final String PREVIOUS_GAME_ID = "previous_game_id";
    public static final String PREVIOUS_TEST_MODE = "previous_test_mode";
    public static final String PROTOCOL = "protocol";
    public static final String REASON = "reason";
    public static final String REASON_AD_MARKUP_PARSE = "invalid_admarkup";
    public static final String REASON_AD_OBJECT_EXPIRED = "ad_object_expired";
    public static final String REASON_AD_OBJECT_NOT_FOUND = "ad_object_not_found";
    public static final String REASON_AD_PLAYER_RECOVERY_FAILED = "ad_player_recovery_failed";
    public static final String REASON_AD_PLAYER_SCOPE = "ad_player_scope_not_active";
    public static final String REASON_AD_VIEWER = "adviewer";
    public static final String REASON_ALREADY_SHOWING = "already_showing";
    public static final String REASON_ASSET_CACHE = "asset_cache";
    public static final String REASON_BACKGROUND_AGE_EXCEEDED = "background_age_exceeded";
    public static final String REASON_CODE = "reason_code";
    public static final String REASON_CONFIRM_TIMEOUT = "confirm_timeout";
    public static final String REASON_CONTEXT_NULL = "context_null";
    public static final String REASON_DEBUG = "reason_debug";
    public static final String REASON_FAILED = "failed";
    public static final String REASON_FOREGROUND_TIMEOUT = "foreground_timeout";
    public static final String REASON_GATEWAY = "gateway";
    public static final String REASON_HOST_MISMATCH = "host_mismatch";
    public static final String REASON_INVALID_ENTRY_POINT = "invalid_url";
    public static final String REASON_INVALID_GAME_ID = "invalid_game_id";
    public static final String REASON_LISTENER_NULL = "listener_null";
    public static final String REASON_NETWORK = "network";
    public static final String REASON_NOT_INITIALIZED = "not_initialized";
    public static final String REASON_NO_CONFIG = "no_config";
    public static final String REASON_NO_FILL = "no_fill";
    public static final String REASON_NO_WEBVIEW_ENTRY_POINT = "no_webview_entry_point";
    public static final String REASON_OM_ALREADY_ACTIVE = "om_already_active";
    public static final String REASON_OM_CREATIVE_TYPE_INVALID = "om_creative_type_invalid";
    public static final String REASON_OM_CREATIVE_TYPE_NULL = "om_creative_type_null";
    public static final String REASON_OM_NOT_ACTIVE = "om_not_active";
    public static final String REASON_OM_SESSION_ALREADY_EXISTS = "om_session_already_exists";
    public static final String REASON_OM_SESSION_NOT_FOUND = "om_session_not_found";
    public static final String REASON_OPPORTUNITY_ID = "no_opportunity_id";
    public static final String REASON_OPPORTUNITY_USED = "opportunity_id_used";
    public static final String REASON_PLACEMENT_NOT_LOADED = "placement_not_loaded";
    public static final String REASON_PLACEMENT_NULL = "placement_null";
    public static final String REASON_PLACEMENT_VALIDATION = "placement_validation";
    public static final String REASON_PROTOBUF_PARSING = "protobuf_parsing";
    public static final String REASON_TASK_REMOVED = "task_removed";
    public static final String REASON_TIMEOUT = "timeout";
    public static final String REASON_TIMEOUT_INITIALIZATION = "timeout_initialization";
    public static final String REASON_UNCAUGHT_EXCEPTION = "uncaught_exception";
    public static final String REASON_UNKNOWN = "unknown";
    public static final String REASON_WEBVIEW_ASSETS_CACHE = "webview_assets_cache";
    public static final String REASON_WEBVIEW_RENDER_PROCESS_GONE = "webview_render_process_gone";
    public static final String RECOVER = "recover";
    public static final String RETRIES = "retries";
    public static final String SAME_SESSION = "same_session";
    public static final String SHOW_ACTIVITY_MISMATCH = "native_show_activity_mismatch";
    public static final String SHOW_ACTIVITY_NOT_AVAILABLE = "native_show_activity_not_available";
    public static final String SHOW_AD_VIEWER_FULLSCREEN = "native_show_ad_viewer_fullscreen";
    public static final String SHOW_CANCEL_TIMEOUT = "native_show_cancel_timeout";
    public static final String SHOW_CURRENT_ACTIVITY_NULL = "native_show_current_activity_null";
    public static final String SHOW_DISPLAY_EXTERNAL_DESTROY = "native_show_display_external_destroy";
    public static final String SHOW_DISPLAY_RECOVERY_ATTEMPT = "native_show_display_recovery_attempt";
    public static final String SHOW_DISPLAY_RECOVERY_FAILURE = "native_show_display_recovery_failure";
    public static final String SHOW_DISPLAY_RECOVERY_SUCCESS = "native_show_display_recovery_success";
    public static final String SHOW_IS_FILE_CACHED_FAILURE = "native_show_is_file_cached_failure_time";
    public static final String SHOW_IS_FILE_CACHED_SUCCESS = "native_show_is_file_cached_success_time";
    public static final String SHOW_START_ACTIVITY_RETRIED_WITH_CURRENT_ACTIVITY = "native_show_start_activity_retried_with_current_activity";
    public static final String SIZE_KB = "size_kb";
    public static final String SOURCE = "source";
    public static final String SOURCE_GET_TOKEN_API = "get_token";
    public static final String SOURCE_INIT_API = "init";
    public static final String SOURCE_LOAD_API = "load";
    public static final String SOURCE_PUBLIC_API = "api";
    public static final String SOURCE_SHOW_API = "show";
    public static final String STATE = "state";
    public static final String STATIC_DEVICE_INFO_BUILD_TIME = "native_static_device_info_build_time";
    public static final String SYNC = "sync";
    public static final String SYSTEM_CRONET_ENGINE_ERROR = "native_cronet_engine_error";
    public static final String SYSTEM_CRONET_FAILURE = "native_cronet_failure_time";
    public static final String SYSTEM_CRONET_FALLBACK_AVAILABLE = "native_cronet_fallback_available";
    public static final String SYSTEM_CRONET_INSTALL_ERROR = "native_cronet_install_error";
    public static final String SYSTEM_CRONET_SUCCESS = "native_cronet_success_time";
    public static final String SYSTEM_CRONET_TIMEOUT = "native_cronet_timeout";
    public static final String TEST_MODE = "test_mode";
    public static final String TIMEOUT_SOURCE = "timeout_source";
    public static final String TOKEN_TYPE = "token_type";
    public static final String TOKEN_WAIT = "token_wait";
    public static final String URL = "url";
    public static final String WARM_NON_INIT_SIGNALS_FAILURE_TIME = "native_warm_non_init_signals_failure_time";
    public static final String WARM_NON_INIT_SIGNALS_SUCCESS_TIME = "native_warm_non_init_signals_success_time";
    public static final String WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL = "webview_could_not_handle_intercepted_url";
    public static final String WEBVIEW_ERROR = "webview_error";
    public static final String WEBVIEW_ERROR_CODE = "webview_error_code";
    public static final String WEBVIEW_INVOCATION = "webview_invocation";
    public static final String WEBVIEW_INVOCATION_ERROR = "native_webview_invocation_error";
    public static final String WEBVIEW_LESS = "webviewless";
    public static final String WEBVIEW_PROBE_FAILURE = "native_webview_probe_failure";
    public static final String WEBVIEW_PROBE_TIME = "native_webview_probe_time";
    public static final String WEBVIEW_URL = "webview_url";
    public static final String WORKMANAGER_FALLBACK = "native_workmanager_fallback";

    @Metadata(m32049d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0003\b\u009f\u0001\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002¬\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0012R\u0014\u0010\u001f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0012R\u0014\u0010 \u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0012R\u0014\u0010!\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0012R\u0014\u0010\"\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0012R\u0014\u0010#\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0012R\u0014\u0010$\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0012R\u0014\u0010%\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0012R\u0014\u0010&\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0012R\u0014\u0010'\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0012R\u0014\u0010(\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0012R\u0014\u0010)\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u0012R\u0014\u0010*\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0012R\u0014\u0010+\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0012R\u0014\u0010,\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0012R\u0014\u0010-\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0012R\u0014\u0010.\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u0012R\u0014\u0010/\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u0012R\u0014\u00100\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u0012R\u0014\u00101\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0012R\u0014\u00102\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u0012R\u0014\u00103\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u0012R\u0014\u00104\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\u0012R\u0014\u00105\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\u0012R\u0014\u00106\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\u0012R\u0014\u00107\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\u0012R\u0014\u00108\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\u0012R\u0014\u00109\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\u0012R\u0014\u0010:\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\u0012R\u0014\u0010;\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010\u0012R\u0014\u0010<\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010\u0012R\u0014\u0010=\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010\u0012R\u0014\u0010>\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\u0012R\u0014\u0010?\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010\u0012R\u0014\u0010@\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010\u0012R\u0014\u0010A\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010\u0012R\u0014\u0010B\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010\u0012R\u0014\u0010C\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010\u0012R\u0014\u0010D\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\u0012R\u0014\u0010E\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010\u0012R\u0014\u0010F\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010\u0012R\u0014\u0010G\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010\u0012R\u0014\u0010H\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010\u0012R\u0014\u0010I\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010\u0012R\u0014\u0010J\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010\u0012R\u0014\u0010K\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u0010\u0012R\u0014\u0010L\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010\u0012R\u0014\u0010M\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u0010\u0012R\u0014\u0010N\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010\u0012R\u0014\u0010O\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u0010\u0012R\u0014\u0010P\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010\u0012R\u0014\u0010Q\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010\u0012R\u0014\u0010R\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010\u0012R\u0014\u0010S\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010\u0012R\u0014\u0010T\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010\u0012R\u0014\u0010U\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u0010\u0012R\u0014\u0010V\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u0010\u0012R\u0014\u0010W\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bW\u0010\u0012R\u0014\u0010X\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bX\u0010\u0012R\u0014\u0010Y\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bY\u0010\u0012R\u0014\u0010Z\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bZ\u0010\u0012R\u0014\u0010[\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b[\u0010\u0012R\u0014\u0010\\\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\\\u0010\u0012R\u0014\u0010]\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b]\u0010\u0012R\u0014\u0010^\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b^\u0010\u0012R\u0014\u0010_\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b_\u0010\u0012R\u0014\u0010`\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b`\u0010\u0012R\u0014\u0010a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\ba\u0010\u0012R\u0014\u0010b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bb\u0010\u0012R\u0014\u0010c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bc\u0010\u0012R\u0014\u0010d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bd\u0010\u0012R\u0014\u0010e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\be\u0010\u0012R\u0014\u0010f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bf\u0010\u0012R\u0014\u0010g\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bg\u0010\u0012R\u0014\u0010h\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bh\u0010\u0012R\u0014\u0010i\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bi\u0010\u0012R\u0014\u0010j\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bj\u0010\u0012R\u0014\u0010k\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bk\u0010\u0012R\u0014\u0010l\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bl\u0010\u0012R\u0014\u0010m\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bm\u0010\u0012R\u0014\u0010n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bn\u0010\u0012R\u0014\u0010o\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bo\u0010\u0012R\u0014\u0010p\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bp\u0010\u0012R\u0014\u0010q\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bq\u0010\u0012R\u0014\u0010r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\br\u0010\u0012R\u0014\u0010s\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bs\u0010\u0012R\u0014\u0010t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bt\u0010\u0012R\u0014\u0010u\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bu\u0010\u0012R\u0014\u0010v\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bv\u0010\u0012R\u0014\u0010w\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bw\u0010\u0012R\u0014\u0010x\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bx\u0010\u0012R\u0014\u0010y\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\by\u0010\u0012R\u0014\u0010z\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bz\u0010\u0012R\u0014\u0010{\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b{\u0010\u0012R\u0014\u0010|\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b|\u0010\u0012R\u0014\u0010}\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b}\u0010\u0012R\u0014\u0010~\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b~\u0010\u0012R\u0014\u0010\u007f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u007f\u0010\u0012R\u0016\u0010\u0080\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u0012R\u0016\u0010\u0081\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0012R\u0016\u0010\u0082\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u0012R\u0016\u0010\u0083\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0012R\u0016\u0010\u0084\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\u0012R\u0016\u0010\u0085\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0012R\u0016\u0010\u0086\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\u0012R\u0016\u0010\u0087\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\u0012R\u0016\u0010\u0088\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\u0012R\u0016\u0010\u0089\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\u0012R\u0016\u0010\u008a\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010\u0012R\u0016\u0010\u008b\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u0012R\u0016\u0010\u008c\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\u0012R\u0016\u0010\u008d\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\u0012R\u0016\u0010\u008e\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010\u0012R\u0016\u0010\u008f\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\u0012R\u0016\u0010\u0090\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010\u0012R\u0016\u0010\u0091\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\u0012R\u0016\u0010\u0092\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010\u0012R\u0016\u0010\u0093\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010\u0012R\u0016\u0010\u0094\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010\u0012R\u0016\u0010\u0095\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010\u0012R\u0016\u0010\u0096\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010\u0012R\u0016\u0010\u0097\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010\u0012R\u0016\u0010\u0098\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010\u0012R\u0016\u0010\u0099\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010\u0012R\u0016\u0010\u009a\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010\u0012R\u0016\u0010\u009b\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010\u0012R\u0016\u0010\u009c\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010\u0012R\u0016\u0010\u009d\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010\u0012R\u0016\u0010\u009e\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010\u0012R\u0016\u0010\u009f\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010\u0012R\u0016\u0010 \u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b \u0001\u0010\u0012R\u0016\u0010¡\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¡\u0001\u0010\u0012R\u0016\u0010¢\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¢\u0001\u0010\u0012R\u0016\u0010£\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b£\u0001\u0010\u0012R\u0016\u0010¤\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¤\u0001\u0010\u0012R\u0016\u0010¥\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¥\u0001\u0010\u0012R\u0016\u0010¦\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¦\u0001\u0010\u0012R\u0016\u0010§\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b§\u0001\u0010\u0012R\u0016\u0010¨\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¨\u0001\u0010\u0012R\u0016\u0010©\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b©\u0001\u0010\u0012R\u0016\u0010ª\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bª\u0001\u0010\u0012R\u0016\u0010«\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b«\u0001\u0010\u0012¨\u0006\u00ad\u0001"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;", "", "<init>", "()V", "Lus;", "opportunityId", "", "placement", "", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "LjT;", "adType", "Lcom/unity3d/ads/core/data/model/AdObject;", "getTmpAdObjectForEventSending", "(Lus;Ljava/lang/String;ZLcom/unity3d/ads/UnityAdsLoadOptions;LjT;)Lcom/unity3d/ads/core/data/model/AdObject;", "INIT_MISSED_NATIVE_PARSING", "Ljava/lang/String;", "INIT_GAME_ID_CHANGED", "INIT_GAME_ID_SAME", "INIT_TEST_MODE_CHANGED", "INIT_TEST_MODE_SAME", "INIT_DI_RESOLUTION_TIME", "INIT_PAYLOAD_BUILD_TIME", "INIT_TOTAL_TIME", "STATIC_DEVICE_INFO_BUILD_TIME", "WARM_NON_INIT_SIGNALS_SUCCESS_TIME", "WARM_NON_INIT_SIGNALS_FAILURE_TIME", "ASSET_CACHE_SUCCESS_TIME", "ASSET_CACHE_FAILURE_TIME", "AD_REFRESH_OUTCOME", "DEFERRED_WEBVIEW_BUILD_SUCCESS_TIME", "DEFERRED_WEBVIEW_BUILD_FAILURE_TIME", "WEBVIEW_LESS", "LOAD_CONFIG_SUCCESS_TIME", "LOAD_CONFIG_FAILURE_TIME", "COHERENCE_INIT_TIME", "COHERENCE_GET_COMMON_ATTRIBUTES_TIME", "COHERENCE_WARM_WASM_TIME", "COHERENCE_EXECUTE_WASM_TIME", "SHOW_ACTIVITY_MISMATCH", "SHOW_CURRENT_ACTIVITY_NULL", "SHOW_START_ACTIVITY_RETRIED_WITH_CURRENT_ACTIVITY", "SHOW_AD_VIEWER_FULLSCREEN", "SHOW_CANCEL_TIMEOUT", "SHOW_IS_FILE_CACHED_SUCCESS", "SHOW_IS_FILE_CACHED_FAILURE", "SHOW_ACTIVITY_NOT_AVAILABLE", "SHOW_DISPLAY_EXTERNAL_DESTROY", "SHOW_DISPLAY_RECOVERY_ATTEMPT", "SHOW_DISPLAY_RECOVERY_SUCCESS", "SHOW_DISPLAY_RECOVERY_FAILURE", "BANNER_DESTROYED", "NETWORK_FAILURE", "NETWORK_PARSE", "WEBVIEW_PROBE_TIME", "WEBVIEW_PROBE_FAILURE", "WEBVIEW_ERROR", "AD_PLAYER_RECOVERY_SUCCESS_TIME", "AD_PLAYER_RECOVERY_FAILURE_TIME", "WEBVIEW_INVOCATION_ERROR", "SYSTEM_CRONET_SUCCESS", "SYSTEM_CRONET_FAILURE", "SYSTEM_CRONET_ENGINE_ERROR", "SYSTEM_CRONET_INSTALL_ERROR", "SYSTEM_CRONET_TIMEOUT", "SYSTEM_CRONET_FALLBACK_AVAILABLE", "WORKMANAGER_FALLBACK", "REASON", "AVAILABLE", "REASON_DEBUG", "RECOVER", "REASON_CODE", "COROUTINE_NAME", "IMPRESSION_OPPORTUNITY_ID", "WEBVIEW_URL", "WEBVIEW_ERROR_CODE", "WEBVIEW_INVOCATION", "OPERATION", "RETRIES", "PROTOCOL", "NETWORK_CLIENT", "SYNC", "STATE", "COMPLETE_STATE", "SAME_SESSION", "APP_ACTIVE", "CACHE_SOURCE", "SIZE_KB", "URL", "AWAITED_INIT", "TOKEN_TYPE", "TOKEN_WAIT", "TIMEOUT_SOURCE", "GAME_ID", "PREVIOUS_GAME_ID", "TEST_MODE", "PREVIOUS_TEST_MODE", "IS_RETRY", "KOTLIN_VERSION", "NEW_API", "MODULE_NAME", "MODULE_COUNT", "MODULES_INIT_ENABLED", "MEDIATION_PROVIDER", "MEDIATION_VERSION", "MEDIATION_ADAPTER_VERSION", "BRIDGE_SEND_EVENT_FAILED", "OM_ACTIVATE_STARTED", "OM_ACTIVATE_FAILURE", "OM_ACTIVATE_SUCCESS", "OM_SESSION_START_SUCCESS", "OM_SESSION_START_FAILURE", "OM_SESSION_FINISH_SUCCESS", "OM_SESSION_FINISH_FAILURE", "OM_IMPRESSION_OCCURRED_SUCCESS", "OM_IMPRESSION_OCCURRED_FAILURE", "SOURCE", "SOURCE_PUBLIC_API", "SOURCE_LOAD_API", "SOURCE_GET_TOKEN_API", "SOURCE_INIT_API", "SOURCE_SHOW_API", "REASON_UNKNOWN", "REASON_TIMEOUT", "REASON_TIMEOUT_INITIALIZATION", "REASON_NO_FILL", "REASON_NETWORK", "REASON_GATEWAY", "REASON_INVALID_GAME_ID", "REASON_CONTEXT_NULL", "REASON_ALREADY_SHOWING", "REASON_NOT_INITIALIZED", "REASON_PLACEMENT_NULL", "REASON_PLACEMENT_NOT_LOADED", "REASON_OPPORTUNITY_ID", "REASON_OPPORTUNITY_USED", "REASON_AD_MARKUP_PARSE", "REASON_UNCAUGHT_EXCEPTION", "REASON_ASSET_CACHE", "REASON_NO_WEBVIEW_ENTRY_POINT", "REASON_INVALID_ENTRY_POINT", "REASON_WEBVIEW_ASSETS_CACHE", "REASON_AD_VIEWER", "REASON_AD_OBJECT_NOT_FOUND", "REASON_AD_OBJECT_EXPIRED", "REASON_AD_PLAYER_SCOPE", "REASON_AD_PLAYER_RECOVERY_FAILED", "REASON_PLACEMENT_VALIDATION", "REASON_OM_NOT_ACTIVE", "REASON_OM_ALREADY_ACTIVE", "REASON_OM_SESSION_NOT_FOUND", "REASON_OM_SESSION_ALREADY_EXISTS", "REASON_OM_CREATIVE_TYPE_NULL", "REASON_OM_CREATIVE_TYPE_INVALID", "REASON_LISTENER_NULL", "REASON_PROTOBUF_PARSING", "REASON_FOREGROUND_TIMEOUT", "REASON_CONFIRM_TIMEOUT", "REASON_BACKGROUND_AGE_EXCEEDED", "REASON_TASK_REMOVED", "REASON_HOST_MISMATCH", "REASON_WEBVIEW_RENDER_PROCESS_GONE", "REASON_NO_CONFIG", "REASON_FAILED", "ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT", "NULL_DIAGNOSTIC_EVENT", "WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL", "INSTALL_REFERRAL_FETCH_COMPLETED", "INSTALL_REFERRAL_FETCH_TIMED_OUT", "INSTALL_REFERRAL_FETCH_FAILED", "NoScopeCoroutineScope", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String AD_PLAYER_RECOVERY_FAILURE_TIME = "native_ad_player_recovery_failure_time";
        public static final String AD_PLAYER_RECOVERY_SUCCESS_TIME = "native_ad_player_recovery_success_time";
        public static final String AD_REFRESH_OUTCOME = "native_ad_refresh_outcome";
        public static final String APP_ACTIVE = "app_active";
        public static final String ASSET_CACHE_FAILURE_TIME = "native_asset_cache_failure_time";
        public static final String ASSET_CACHE_SUCCESS_TIME = "native_asset_cache_success_time";
        public static final String ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT = "attempt_insert_null_diagnostic_event";
        public static final String AVAILABLE = "available";
        public static final String AWAITED_INIT = "awaited_init";
        public static final String BANNER_DESTROYED = "native_banner_destroyed";
        public static final String BRIDGE_SEND_EVENT_FAILED = "bridge_send_event_failed";
        public static final String CACHE_SOURCE = "cache_source";
        public static final String COHERENCE_EXECUTE_WASM_TIME = "native_coherence_execute_wasm_time";
        public static final String COHERENCE_GET_COMMON_ATTRIBUTES_TIME = "native_coherence_get_common_attributes_time";
        public static final String COHERENCE_INIT_TIME = "native_coherence_init_time";
        public static final String COHERENCE_WARM_WASM_TIME = "native_coherence_warm_wasm_time";
        public static final String COMPLETE_STATE = "complete_state";
        public static final String COROUTINE_NAME = "coroutine_name";
        public static final String DEFERRED_WEBVIEW_BUILD_FAILURE_TIME = "native_deferred_webview_build_failure_time";
        public static final String DEFERRED_WEBVIEW_BUILD_SUCCESS_TIME = "native_deferred_webview_build_success_time";
        public static final String GAME_ID = "game_id";
        public static final String IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";
        public static final String INIT_DI_RESOLUTION_TIME = "native_init_di_resolution_time";
        public static final String INIT_GAME_ID_CHANGED = "native_initialize_game_id_changed";
        public static final String INIT_GAME_ID_SAME = "native_initialize_game_id_same";
        public static final String INIT_MISSED_NATIVE_PARSING = "native_initialize_missed_native_parsing";
        public static final String INIT_PAYLOAD_BUILD_TIME = "native_init_payload_build_time";
        public static final String INIT_TEST_MODE_CHANGED = "native_initialize_test_mode_changed";
        public static final String INIT_TEST_MODE_SAME = "native_initialize_test_mode_same";
        public static final String INIT_TOTAL_TIME = "native_init_total_time";
        public static final String INSTALL_REFERRAL_FETCH_COMPLETED = "install_referral_fetch_completed";
        public static final String INSTALL_REFERRAL_FETCH_FAILED = "install_referral_fetch_failed";
        public static final String INSTALL_REFERRAL_FETCH_TIMED_OUT = "install_referral_fetch_timed_out";
        public static final String IS_RETRY = "is_retry";
        public static final String KOTLIN_VERSION = "kotlin_version";
        public static final String LOAD_CONFIG_FAILURE_TIME = "native_load_config_failure_time";
        public static final String LOAD_CONFIG_SUCCESS_TIME = "native_load_config_success_time";
        public static final String MEDIATION_ADAPTER_VERSION = "mediation_adapter_version";
        public static final String MEDIATION_PROVIDER = "mediation_provider";
        public static final String MEDIATION_VERSION = "mediation_version";
        public static final String MODULES_INIT_ENABLED = "modules_init_enabled";
        public static final String MODULE_COUNT = "module_count";
        public static final String MODULE_NAME = "module_name";
        public static final String NETWORK_CLIENT = "network_client";
        public static final String NETWORK_FAILURE = "native_network_failure_time";
        public static final String NETWORK_PARSE = "native_network_parse_failure";
        public static final String NEW_API = "new_api";
        public static final String NULL_DIAGNOSTIC_EVENT = "null_diagnostic_event";
        public static final String OM_ACTIVATE_FAILURE = "om_activate_failure_time";
        public static final String OM_ACTIVATE_STARTED = "om_activate_started";
        public static final String OM_ACTIVATE_SUCCESS = "om_activate_success_time";
        public static final String OM_IMPRESSION_OCCURRED_FAILURE = "om_impression_occurred_failure";
        public static final String OM_IMPRESSION_OCCURRED_SUCCESS = "om_impression_occurred_success";
        public static final String OM_SESSION_FINISH_FAILURE = "om_session_finish_failure";
        public static final String OM_SESSION_FINISH_SUCCESS = "om_session_finish_success";
        public static final String OM_SESSION_START_FAILURE = "om_session_start_failure";
        public static final String OM_SESSION_START_SUCCESS = "om_session_start_success";
        public static final String OPERATION = "operation";
        public static final String PREVIOUS_GAME_ID = "previous_game_id";
        public static final String PREVIOUS_TEST_MODE = "previous_test_mode";
        public static final String PROTOCOL = "protocol";
        public static final String REASON = "reason";
        public static final String REASON_AD_MARKUP_PARSE = "invalid_admarkup";
        public static final String REASON_AD_OBJECT_EXPIRED = "ad_object_expired";
        public static final String REASON_AD_OBJECT_NOT_FOUND = "ad_object_not_found";
        public static final String REASON_AD_PLAYER_RECOVERY_FAILED = "ad_player_recovery_failed";
        public static final String REASON_AD_PLAYER_SCOPE = "ad_player_scope_not_active";
        public static final String REASON_AD_VIEWER = "adviewer";
        public static final String REASON_ALREADY_SHOWING = "already_showing";
        public static final String REASON_ASSET_CACHE = "asset_cache";
        public static final String REASON_BACKGROUND_AGE_EXCEEDED = "background_age_exceeded";
        public static final String REASON_CODE = "reason_code";
        public static final String REASON_CONFIRM_TIMEOUT = "confirm_timeout";
        public static final String REASON_CONTEXT_NULL = "context_null";
        public static final String REASON_DEBUG = "reason_debug";
        public static final String REASON_FAILED = "failed";
        public static final String REASON_FOREGROUND_TIMEOUT = "foreground_timeout";
        public static final String REASON_GATEWAY = "gateway";
        public static final String REASON_HOST_MISMATCH = "host_mismatch";
        public static final String REASON_INVALID_ENTRY_POINT = "invalid_url";
        public static final String REASON_INVALID_GAME_ID = "invalid_game_id";
        public static final String REASON_LISTENER_NULL = "listener_null";
        public static final String REASON_NETWORK = "network";
        public static final String REASON_NOT_INITIALIZED = "not_initialized";
        public static final String REASON_NO_CONFIG = "no_config";
        public static final String REASON_NO_FILL = "no_fill";
        public static final String REASON_NO_WEBVIEW_ENTRY_POINT = "no_webview_entry_point";
        public static final String REASON_OM_ALREADY_ACTIVE = "om_already_active";
        public static final String REASON_OM_CREATIVE_TYPE_INVALID = "om_creative_type_invalid";
        public static final String REASON_OM_CREATIVE_TYPE_NULL = "om_creative_type_null";
        public static final String REASON_OM_NOT_ACTIVE = "om_not_active";
        public static final String REASON_OM_SESSION_ALREADY_EXISTS = "om_session_already_exists";
        public static final String REASON_OM_SESSION_NOT_FOUND = "om_session_not_found";
        public static final String REASON_OPPORTUNITY_ID = "no_opportunity_id";
        public static final String REASON_OPPORTUNITY_USED = "opportunity_id_used";
        public static final String REASON_PLACEMENT_NOT_LOADED = "placement_not_loaded";
        public static final String REASON_PLACEMENT_NULL = "placement_null";
        public static final String REASON_PLACEMENT_VALIDATION = "placement_validation";
        public static final String REASON_PROTOBUF_PARSING = "protobuf_parsing";
        public static final String REASON_TASK_REMOVED = "task_removed";
        public static final String REASON_TIMEOUT = "timeout";
        public static final String REASON_TIMEOUT_INITIALIZATION = "timeout_initialization";
        public static final String REASON_UNCAUGHT_EXCEPTION = "uncaught_exception";
        public static final String REASON_UNKNOWN = "unknown";
        public static final String REASON_WEBVIEW_ASSETS_CACHE = "webview_assets_cache";
        public static final String REASON_WEBVIEW_RENDER_PROCESS_GONE = "webview_render_process_gone";
        public static final String RECOVER = "recover";
        public static final String RETRIES = "retries";
        public static final String SAME_SESSION = "same_session";
        public static final String SHOW_ACTIVITY_MISMATCH = "native_show_activity_mismatch";
        public static final String SHOW_ACTIVITY_NOT_AVAILABLE = "native_show_activity_not_available";
        public static final String SHOW_AD_VIEWER_FULLSCREEN = "native_show_ad_viewer_fullscreen";
        public static final String SHOW_CANCEL_TIMEOUT = "native_show_cancel_timeout";
        public static final String SHOW_CURRENT_ACTIVITY_NULL = "native_show_current_activity_null";
        public static final String SHOW_DISPLAY_EXTERNAL_DESTROY = "native_show_display_external_destroy";
        public static final String SHOW_DISPLAY_RECOVERY_ATTEMPT = "native_show_display_recovery_attempt";
        public static final String SHOW_DISPLAY_RECOVERY_FAILURE = "native_show_display_recovery_failure";
        public static final String SHOW_DISPLAY_RECOVERY_SUCCESS = "native_show_display_recovery_success";
        public static final String SHOW_IS_FILE_CACHED_FAILURE = "native_show_is_file_cached_failure_time";
        public static final String SHOW_IS_FILE_CACHED_SUCCESS = "native_show_is_file_cached_success_time";
        public static final String SHOW_START_ACTIVITY_RETRIED_WITH_CURRENT_ACTIVITY = "native_show_start_activity_retried_with_current_activity";
        public static final String SIZE_KB = "size_kb";
        public static final String SOURCE = "source";
        public static final String SOURCE_GET_TOKEN_API = "get_token";
        public static final String SOURCE_INIT_API = "init";
        public static final String SOURCE_LOAD_API = "load";
        public static final String SOURCE_PUBLIC_API = "api";
        public static final String SOURCE_SHOW_API = "show";
        public static final String STATE = "state";
        public static final String STATIC_DEVICE_INFO_BUILD_TIME = "native_static_device_info_build_time";
        public static final String SYNC = "sync";
        public static final String SYSTEM_CRONET_ENGINE_ERROR = "native_cronet_engine_error";
        public static final String SYSTEM_CRONET_FAILURE = "native_cronet_failure_time";
        public static final String SYSTEM_CRONET_FALLBACK_AVAILABLE = "native_cronet_fallback_available";
        public static final String SYSTEM_CRONET_INSTALL_ERROR = "native_cronet_install_error";
        public static final String SYSTEM_CRONET_SUCCESS = "native_cronet_success_time";
        public static final String SYSTEM_CRONET_TIMEOUT = "native_cronet_timeout";
        public static final String TEST_MODE = "test_mode";
        public static final String TIMEOUT_SOURCE = "timeout_source";
        public static final String TOKEN_TYPE = "token_type";
        public static final String TOKEN_WAIT = "token_wait";
        public static final String URL = "url";
        public static final String WARM_NON_INIT_SIGNALS_FAILURE_TIME = "native_warm_non_init_signals_failure_time";
        public static final String WARM_NON_INIT_SIGNALS_SUCCESS_TIME = "native_warm_non_init_signals_success_time";
        public static final String WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL = "webview_could_not_handle_intercepted_url";
        public static final String WEBVIEW_ERROR = "webview_error";
        public static final String WEBVIEW_ERROR_CODE = "webview_error_code";
        public static final String WEBVIEW_INVOCATION = "webview_invocation";
        public static final String WEBVIEW_INVOCATION_ERROR = "native_webview_invocation_error";
        public static final String WEBVIEW_LESS = "webviewless";
        public static final String WEBVIEW_PROBE_FAILURE = "native_webview_probe_failure";
        public static final String WEBVIEW_PROBE_TIME = "native_webview_probe_time";
        public static final String WEBVIEW_URL = "webview_url";
        public static final String WORKMANAGER_FALLBACK = "native_workmanager_fallback";

        @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion$NoScopeCoroutineScope;", "LSG;", "<init>", "()V", "LHG;", "getCoroutineContext", "()LHG;", "coroutineContext", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class NoScopeCoroutineScope implements InterfaceC1218SG {
            public static final NoScopeCoroutineScope INSTANCE = new NoScopeCoroutineScope();

            private NoScopeCoroutineScope() {
            }

            @Override // p000.InterfaceC1218SG
            public InterfaceC0481HG getCoroutineContext() {
                throw new IllegalStateException("Scope access not allowed for temporary diagnostic AdObjects");
            }
        }

        private Companion() {
        }

        public static /* synthetic */ AdObject getTmpAdObjectForEventSending$default(Companion companion, AbstractC8264us abstractC8264us, String str, boolean z, UnityAdsLoadOptions unityAdsLoadOptions, EnumC7472jT enumC7472jT, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i & 8) != 0) {
                unityAdsLoadOptions = new UnityAdsLoadOptions();
            }
            UnityAdsLoadOptions unityAdsLoadOptions2 = unityAdsLoadOptions;
            if ((i & 16) != 0) {
                enumC7472jT = EnumC7472jT.DIAGNOSTIC_AD_TYPE_UNSPECIFIED;
            }
            return companion.getTmpAdObjectForEventSending(abstractC8264us, str, z2, unityAdsLoadOptions2, enumC7472jT);
        }

        public final AdObject getTmpAdObjectForEventSending(AbstractC8264us opportunityId, String placement, boolean isHeaderBidding, UnityAdsLoadOptions loadOptions, EnumC7472jT adType) {
            AbstractC10379bz0.m10865q(opportunityId, "opportunityId");
            AbstractC10379bz0.m10865q(loadOptions, HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
            AbstractC10379bz0.m10865q(adType, "adType");
            String str = placement == null ? "" : placement;
            C8065rs c8065rs = AbstractC8264us.f58684b;
            AbstractC10379bz0.m10864p(c8065rs, "EMPTY");
            return new AdObject(NoScopeCoroutineScope.INSTANCE, opportunityId, str, c8065rs, false, null, null, null, loadOptions, isHeaderBidding, adType, null, null, null, null, null, null, null, 260272, null);
        }
    }

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void invoke$default(SendDiagnosticEvent sendDiagnosticEvent, String str, Double d, Map map, Map map2, AdObject adObject, Integer num, AbstractC8264us abstractC8264us, MediationInfo mediationInfo, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i & 2) != 0) {
                d = null;
            }
            if ((i & 4) != 0) {
                map = null;
            }
            if ((i & 8) != 0) {
                map2 = null;
            }
            if ((i & 16) != 0) {
                adObject = null;
            }
            if ((i & 32) != 0) {
                num = null;
            }
            if ((i & 64) != 0) {
                abstractC8264us = null;
            }
            if ((i & 128) != 0) {
                mediationInfo = null;
            }
            sendDiagnosticEvent.invoke(str, d, (Map<String, String>) map, (Map<String, Integer>) map2, adObject, num, abstractC8264us, mediationInfo);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void invoke$default(SendDiagnosticEvent sendDiagnosticEvent, EnumC7960qT enumC7960qT, Double d, Map map, Map map2, AdObject adObject, Integer num, AbstractC8264us abstractC8264us, MediationInfo mediationInfo, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i & 2) != 0) {
                d = null;
            }
            if ((i & 4) != 0) {
                map = null;
            }
            if ((i & 8) != 0) {
                map2 = null;
            }
            if ((i & 16) != 0) {
                adObject = null;
            }
            if ((i & 32) != 0) {
                num = null;
            }
            if ((i & 64) != 0) {
                abstractC8264us = null;
            }
            if ((i & 128) != 0) {
                mediationInfo = null;
            }
            sendDiagnosticEvent.invoke(enumC7960qT, d, (Map<String, String>) map, (Map<String, Integer>) map2, adObject, num, abstractC8264us, mediationInfo);
        }
    }

    void invoke(String event, Double value, Map<String, String> tags, Map<String, Integer> intTags, AdObject adObject, Integer tokenNumber, AbstractC8264us errorToken, MediationInfo mediationInfo);

    void invoke(EnumC7960qT event, Double value, Map<String, String> tags, Map<String, Integer> intTags, AdObject adObject, Integer tokenNumber, AbstractC8264us errorToken, MediationInfo mediationInfo);
}

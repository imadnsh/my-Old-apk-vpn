package com.unity3d.ads;

import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.M10;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001f\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\"\u0014\u0010\b\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\n\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t\"\u0014\u0010\u000b\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\t\"\u0014\u0010\f\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\t\"\u0014\u0010\r\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\t\"\u0014\u0010\u000e\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\t\"\u0014\u0010\u000f\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\t\"\u0014\u0010\u0010\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\t\"\u0014\u0010\u0011\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\t\"\u0014\u0010\u0012\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\t\"\u0014\u0010\u0013\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\t\"\u0014\u0010\u0014\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\t\"\u0014\u0010\u0015\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\t\"\u0014\u0010\u0016\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\t\"\u0014\u0010\u0017\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\t\"\u0014\u0010\u0018\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\t\"\u0014\u0010\u0019\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\t\"\u0014\u0010\u001a\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\t\"\u0014\u0010\u001b\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\t\"\u0014\u0010\u001c\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\t\"\u0014\u0010\u001d\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\t\"\u0014\u0010\u001e\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\t\"\u0014\u0010\u001f\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\t¨\u0006 "}, m32050d2 = {"LM10;", "", "getLoadErrorMsg", "(LM10;)Ljava/lang/String;", AndroidGetAdPlayerContext.KEY_GAME_ID, "getInitErrorMsg", "(LM10;Ljava/lang/String;)Ljava/lang/String;", "getShowErrorMsg", "BOLD_LOAD_FAIL_MSG_PREF", "Ljava/lang/String;", "MSG_BOLD_LOAD_FAIL_TIME_OUT", "MSG_BOLD_LOAD_FAIL_NO_FILL", "MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED", "MSG_BOLD_LOAD_FAIL_PLACEMENT_NOT_FOUND", "MSG_BOLD_LOAD_FAIL_PROTO_ERROR", "MSG_BOLD_LOAD_FAIL_UNSUPPORTED_PLACEMENT", "MSG_BOLD_LOAD_FAIL_NETWORK_ERROR", "MSG_BOLD_LOAD_FAIL_INSUFFICIENT_STORAGE", "MSG_BOLD_LOAD_FAIL_PARSING_ERROR", "MSG_INIT_FAIL_TIMEOUT", "MSG_INIT_FAIL_UNKNOWN_ERROR", "MSG_INIT_FAIL_GAME_NOT_FOUND", "MSG_INIT_FAIL_WRONG_PLATFORM", "MSG_INIT_FAIL_PARSING_ERROR", "MSG_INIT_FAIL_SYSTEM_ERROR", "MSG_INIT_FAIL_NETWORK_ERROR", "MSG_INIT_FAIL_INSUFFICIENT_STORAGE", "MSG_INIT_FAIL_MISSING_CONTEXT", "MSG_BOLD_SHOW_FAIL_AD_OBJECT_EXPIRED", "MSG_BOLD_SHOW_FAIL_TIMEOUT", "MSG_BOLD_SHOW_FAIL_ALREADY_SHOWING", "MSG_BOLD_SHOW_FAIL_INTERNAL_ERROR", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class UnityAdsErrorKt {
    private static final String BOLD_LOAD_FAIL_MSG_PREF = "Unity Ads SDK ad load failed:";
    public static final String MSG_BOLD_LOAD_FAIL_INSUFFICIENT_STORAGE = "Unity Ads SDK ad load failed: Insufficient storage space on the device. Free up space and try again.";
    public static final String MSG_BOLD_LOAD_FAIL_NETWORK_ERROR = "Unity Ads SDK ad load failed: Network error occurred. Check your network connection and try again later.";
    public static final String MSG_BOLD_LOAD_FAIL_NO_FILL = "Unity Ads SDK ad load failed: No ad fill available for the requested placement.";
    public static final String MSG_BOLD_LOAD_FAIL_PARSING_ERROR = "Unity Ads SDK ad load failed: Internal error occurred while parsing ad response.";
    public static final String MSG_BOLD_LOAD_FAIL_PLACEMENT_NOT_FOUND = "Unity Ads SDK ad load failed: Placement not found. Use the correct placement ID from your Unity Ads Monetization dashboard.";
    public static final String MSG_BOLD_LOAD_FAIL_PROTO_ERROR = "Unity Ads SDK ad load failed: Internal protocol error occurred. Try again later.";
    public static final String MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED = "Unity Ads SDK ad load failed: The Unity Ads SDK is not initialized. Initialize the SDK before loading ads.";
    public static final String MSG_BOLD_LOAD_FAIL_TIME_OUT = "Unity Ads SDK ad load failed: Request timed out. Check your network connection and try again later.\n";
    public static final String MSG_BOLD_LOAD_FAIL_UNSUPPORTED_PLACEMENT = "Unity Ads SDK ad load failed: The placement ID doesn’t match the ad format or the placement type. Check your placement settings in the Monetization dashboard.";
    public static final String MSG_BOLD_SHOW_FAIL_AD_OBJECT_EXPIRED = "Unity Ads SDK ad show failed: The ad has expired. Load a new ad.";
    public static final String MSG_BOLD_SHOW_FAIL_ALREADY_SHOWING = "Unity Ads SDK ad show failed: An ad is already being shown. Wait until the current ad finishes before showing a new one.";
    public static final String MSG_BOLD_SHOW_FAIL_INTERNAL_ERROR = "Unity Ads SDK ad show failed: Internal error occurred.";
    public static final String MSG_BOLD_SHOW_FAIL_TIMEOUT = "Unity Ads SDK ad show failed: Request timed out. Check your network connection and try again later.";
    public static final String MSG_INIT_FAIL_GAME_NOT_FOUND = "Unity Ads SDK initialization failed: Invalid Game ID: %s. Verify the Game ID in your Unity Ads Monetization dashboard.";
    public static final String MSG_INIT_FAIL_INSUFFICIENT_STORAGE = "Unity Ads SDK initialization failed: Insufficient storage space on the device. Free up space and try again.";
    public static final String MSG_INIT_FAIL_MISSING_CONTEXT = "Unity Ads SDK initialization failed: Application context is not set.";
    public static final String MSG_INIT_FAIL_NETWORK_ERROR = "Unity Ads SDK initialization failed: Network error occurred. Check your network connection and try again later.";
    public static final String MSG_INIT_FAIL_PARSING_ERROR = "Unity Ads SDK initialization failed: Internal protocol error occurred.Try again later.";
    public static final String MSG_INIT_FAIL_SYSTEM_ERROR = "Unity Ads SDK initialization failed: System error occurred. Try again later.";
    public static final String MSG_INIT_FAIL_TIMEOUT = "Unity Ads SDK initialization failed: Request timed out. Check your network connection and try again later.";
    public static final String MSG_INIT_FAIL_UNKNOWN_ERROR = "Unity Ads SDK initialization failed: Unknown error occurred.";
    public static final String MSG_INIT_FAIL_WRONG_PLATFORM = "Unity Ads SDK initialization failed: Game ID mismatch. Use the correct Game ID for the target platform from your Unity Ads Monetization dashboard.";

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[M10.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[10] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[11] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[12] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[13] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[14] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[15] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[16] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[17] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[2] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[3] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[4] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[5] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[6] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[7] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[8] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[9] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[18] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[19] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getInitErrorMsg(M10 m10, String str) {
        AbstractC10379bz0.m10865q(m10, "<this>");
        switch (m10.ordinal()) {
            case 1:
                return MSG_INIT_FAIL_TIMEOUT;
            case 2:
                return MSG_INIT_FAIL_UNKNOWN_ERROR;
            case 3:
                return AbstractC8323vk.m35203n("Unity Ads SDK initialization failed: Invalid Game ID: ", str, ". Verify the Game ID in your Unity Ads Monetization dashboard.");
            case 4:
                return MSG_INIT_FAIL_WRONG_PLATFORM;
            case 5:
                return MSG_INIT_FAIL_PARSING_ERROR;
            case 6:
                return MSG_INIT_FAIL_SYSTEM_ERROR;
            case 7:
                return MSG_INIT_FAIL_NETWORK_ERROR;
            case 8:
                return MSG_INIT_FAIL_INSUFFICIENT_STORAGE;
            case 9:
                return MSG_INIT_FAIL_MISSING_CONTEXT;
            default:
                return null;
        }
    }

    public static /* synthetic */ String getInitErrorMsg$default(M10 m10, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return getInitErrorMsg(m10, str);
    }

    public static final String getLoadErrorMsg(M10 m10) {
        AbstractC10379bz0.m10865q(m10, "<this>");
        int ordinal = m10.ordinal();
        if (ordinal == 1) {
            return MSG_BOLD_LOAD_FAIL_TIME_OUT;
        }
        switch (ordinal) {
            case 10:
                return MSG_BOLD_LOAD_FAIL_NO_FILL;
            case 11:
                return MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED;
            case 12:
                return MSG_BOLD_LOAD_FAIL_PLACEMENT_NOT_FOUND;
            case 13:
                return MSG_BOLD_LOAD_FAIL_PROTO_ERROR;
            case 14:
                return MSG_BOLD_LOAD_FAIL_UNSUPPORTED_PLACEMENT;
            case 15:
                return MSG_BOLD_LOAD_FAIL_NETWORK_ERROR;
            case 16:
                return MSG_BOLD_LOAD_FAIL_INSUFFICIENT_STORAGE;
            case 17:
                return MSG_BOLD_LOAD_FAIL_PARSING_ERROR;
            default:
                return null;
        }
    }

    public static final String getShowErrorMsg(M10 m10) {
        AbstractC10379bz0.m10865q(m10, "<this>");
        int ordinal = m10.ordinal();
        return ordinal != 1 ? ordinal != 18 ? ordinal != 19 ? MSG_BOLD_SHOW_FAIL_INTERNAL_ERROR : MSG_BOLD_SHOW_FAIL_ALREADY_SHOWING : MSG_BOLD_SHOW_FAIL_AD_OBJECT_EXPIRED : MSG_BOLD_SHOW_FAIL_TIMEOUT;
    }
}

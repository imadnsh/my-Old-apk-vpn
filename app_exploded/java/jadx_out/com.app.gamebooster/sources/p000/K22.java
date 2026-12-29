package p000;

import java.util.Iterator;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K22 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ K22[] $VALUES;
    public static final C0671a Companion;
    public static final K22 DISABLED_FROM_REST_API;
    public static final K22 ERROR;
    public static final K22 FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED;
    public static final K22 FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER;
    public static final K22 FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE;
    public static final K22 FIREBASE_FCM_ERROR_MISC_EXCEPTION;
    public static final K22 FIREBASE_FCM_INIT_ERROR;
    public static final K22 HMS_API_EXCEPTION_OTHER;
    public static final K22 HMS_ARGUMENTS_INVALID;
    public static final K22 HMS_TOKEN_TIMEOUT;
    public static final K22 INVALID_FCM_SENDER_ID;
    public static final K22 MANUALLY_UNSUBSCRIBED;
    public static final K22 MISSING_FIREBASE_FCM_LIBRARY;
    public static final K22 MISSING_HMS_PUSHKIT_LIBRARY;
    public static final K22 MISSING_JETPACK_LIBRARY;
    public static final K22 NO_PERMISSION;
    public static final K22 OUTDATED_GOOGLE_PLAY_SERVICES_APP;
    public static final K22 OUTDATED_JETPACK_LIBRARY;
    private static final Set<K22> REMOTE_DISABLES;
    private static final Set<K22> RETRYABLE_TOKEN_ERRORS;
    public static final K22 SUBSCRIBED;
    public static final K22 UNSUBSCRIBE;
    private final int value;

    /* renamed from: K22$a */
    public static final class C0671a {
        public /* synthetic */ C0671a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static K22 m3954a(Integer num) {
            Object obj;
            Iterator it = K22.REMOTE_DISABLES.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                int m3952b = ((K22) obj).m3952b();
                if (num != null && m3952b == num.intValue()) {
                    break;
                }
            }
            return (K22) obj;
        }

        private C0671a() {
        }
    }

    static {
        K22 k22 = new K22("SUBSCRIBED", 0, 1);
        SUBSCRIBED = k22;
        K22 k222 = new K22("NO_PERMISSION", 1, 0);
        NO_PERMISSION = k222;
        K22 k223 = new K22("UNSUBSCRIBE", 2, -2);
        UNSUBSCRIBE = k223;
        K22 k224 = new K22("MISSING_JETPACK_LIBRARY", 3, -3);
        MISSING_JETPACK_LIBRARY = k224;
        K22 k225 = new K22("MISSING_FIREBASE_FCM_LIBRARY", 4, -4);
        MISSING_FIREBASE_FCM_LIBRARY = k225;
        K22 k226 = new K22("OUTDATED_JETPACK_LIBRARY", 5, -5);
        OUTDATED_JETPACK_LIBRARY = k226;
        K22 k227 = new K22("INVALID_FCM_SENDER_ID", 6, -6);
        INVALID_FCM_SENDER_ID = k227;
        K22 k228 = new K22("OUTDATED_GOOGLE_PLAY_SERVICES_APP", 7, -7);
        OUTDATED_GOOGLE_PLAY_SERVICES_APP = k228;
        K22 k229 = new K22("FIREBASE_FCM_INIT_ERROR", 8, -8);
        FIREBASE_FCM_INIT_ERROR = k229;
        K22 k2210 = new K22("FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE", 9, -9);
        FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE = k2210;
        K22 k2211 = new K22("FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER", 10, -11);
        FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER = k2211;
        K22 k2212 = new K22("FIREBASE_FCM_ERROR_MISC_EXCEPTION", 11, -12);
        FIREBASE_FCM_ERROR_MISC_EXCEPTION = k2212;
        K22 k2213 = new K22("MANUALLY_UNSUBSCRIBED", 12, -22);
        MANUALLY_UNSUBSCRIBED = k2213;
        K22 k2214 = new K22("HMS_TOKEN_TIMEOUT", 13, -25);
        HMS_TOKEN_TIMEOUT = k2214;
        K22 k2215 = new K22("HMS_ARGUMENTS_INVALID", 14, -26);
        HMS_ARGUMENTS_INVALID = k2215;
        K22 k2216 = new K22("HMS_API_EXCEPTION_OTHER", 15, -27);
        HMS_API_EXCEPTION_OTHER = k2216;
        K22 k2217 = new K22("MISSING_HMS_PUSHKIT_LIBRARY", 16, -28);
        MISSING_HMS_PUSHKIT_LIBRARY = k2217;
        K22 k2218 = new K22("FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED", 17, -29);
        FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED = k2218;
        K22 k2219 = new K22("DISABLED_FROM_REST_API", 18, -31);
        DISABLED_FROM_REST_API = k2219;
        K22 k2220 = new K22("ERROR", 19, 9999);
        ERROR = k2220;
        K22[] k22Arr = {k22, k222, k223, k224, k225, k226, k227, k228, k229, k2210, k2211, k2212, k2213, k2214, k2215, k2216, k2217, k2218, k2219, k2220};
        $VALUES = k22Arr;
        $ENTRIES = LV1.m4405s(k22Arr);
        Companion = new C0671a(null);
        RETRYABLE_TOKEN_ERRORS = AbstractC7626li.m32280R0(new K22[]{k229, k2210, k2211, k2212, k2214, k2216, k2218});
        REMOTE_DISABLES = AbstractC7626li.m32280R0(new K22[]{k2213, k2219});
    }

    private K22(String str, int i, int i2) {
        this.value = i2;
    }

    public static K22 valueOf(String str) {
        return (K22) Enum.valueOf(K22.class, str);
    }

    public static K22[] values() {
        return (K22[]) $VALUES.clone();
    }

    /* renamed from: b */
    public final int m3952b() {
        return this.value;
    }

    /* renamed from: c */
    public final boolean m3953c() {
        return RETRYABLE_TOKEN_ERRORS.contains(this);
    }
}

package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;

/* renamed from: u61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC13339u61 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f58201a;

    static {
        int[] iArr = new int[FirebaseRemoteConfigException.Code.values().length];
        f58201a = iArr;
        try {
            iArr[FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f58201a[FirebaseRemoteConfigException.Code.CONFIG_UPDATE_MESSAGE_INVALID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f58201a[FirebaseRemoteConfigException.Code.CONFIG_UPDATE_NOT_FETCHED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f58201a[FirebaseRemoteConfigException.Code.CONFIG_UPDATE_UNAVAILABLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f58201a[FirebaseRemoteConfigException.Code.UNKNOWN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}

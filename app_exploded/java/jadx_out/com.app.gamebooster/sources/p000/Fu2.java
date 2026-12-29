package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import java.io.Serializable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum Fu2 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)),
    DOUBLE(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(C8129ss.f57280c),
    ENUM(null),
    MESSAGE(null);


    /* renamed from: a */
    public final Object f4637a;

    Fu2(Serializable serializable) {
        this.f4637a = serializable;
    }
}

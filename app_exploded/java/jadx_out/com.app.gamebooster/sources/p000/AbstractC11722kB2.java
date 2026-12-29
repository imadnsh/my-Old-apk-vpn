package p000;

import java.util.HashMap;

/* renamed from: kB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11722kB2 {

    /* renamed from: a */
    public static final HashMap f50682a;

    /* renamed from: b */
    public static final HashMap f50683b;

    static {
        HashMap hashMap = new HashMap();
        f50682a = hashMap;
        HashMap hashMap2 = new HashMap();
        f50683b = hashMap2;
        hashMap.put(-1, "The Play Store app is either not installed or not the official version.");
        hashMap.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        hashMap.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        hashMap2.put(-1, "PLAY_STORE_NOT_FOUND");
        hashMap2.put(-2, "INVALID_REQUEST");
        hashMap2.put(-100, "INTERNAL_ERROR");
    }
}

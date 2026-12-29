package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: vW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8307vW {

    /* renamed from: a */
    public static final C8241uW f59088a;

    /* renamed from: b */
    public static final C8241uW f59089b;

    static {
        int i = 3;
        InterfaceC8489yF interfaceC8489yF = null;
        f59088a = new C8241uW(i, interfaceC8489yF, 0);
        f59089b = new C8241uW(i, interfaceC8489yF, 1);
    }

    /* renamed from: a */
    public static final long m35142a(long j) {
        boolean isNaN = Float.isNaN(C13280tm2.m34748b(j));
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float m34748b = isNaN ? 0.0f : C13280tm2.m34748b(j);
        if (!Float.isNaN(C13280tm2.m34749c(j))) {
            f = C13280tm2.m34749c(j);
        }
        return IK1.m3462J(m34748b, f);
    }
}

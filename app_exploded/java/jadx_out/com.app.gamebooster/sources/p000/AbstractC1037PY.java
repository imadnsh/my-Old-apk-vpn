package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: PY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1037PY {

    /* renamed from: a */
    public static final C1154RH f11647a = new C1154RH(0.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.2f, 1.0f);

    /* renamed from: b */
    public static final C0496HT f11648b;

    static {
        new C1154RH(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.2f, 1.0f);
        new C1154RH(0.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f);
        f11648b = new C0496HT(9);
    }
}

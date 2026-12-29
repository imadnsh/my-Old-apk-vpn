package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: fF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6551fF {

    /* renamed from: a */
    public final C12342o10 f44838a;

    /* renamed from: b */
    public final P30 f44839b;

    /* renamed from: c */
    public final C9217Kl1 f44840c;

    /* renamed from: d */
    public BV1 f44841d;

    public C6551fF(C12342o10 c12342o10, P30 p30) {
        BV1 bv1 = new BV1(C0039Ab.f327q);
        this.f44838a = c12342o10;
        this.f44839b = p30;
        this.f44840c = new C9217Kl1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f44841d = bv1;
    }
}

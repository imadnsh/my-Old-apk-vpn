package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: nu2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12323nu2 {

    /* renamed from: f */
    public final C8860Dw0 f53617f;

    /* renamed from: g */
    public final C8860Dw0 f53618g;

    /* renamed from: a */
    public final C9433Ol1 f53612a = AbstractC11621je0.m31648I(Boolean.TRUE);

    /* renamed from: b */
    public final C9433Ol1 f53613b = AbstractC11621je0.m31648I(Boolean.FALSE);

    /* renamed from: c */
    public final C9217Kl1 f53614c = new C9217Kl1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: d */
    public final C9325Ml1 f53615d = new C9325Ml1(0);

    /* renamed from: e */
    public final C9217Kl1 f53616e = new C9217Kl1(1.0f);

    /* renamed from: h */
    public long f53619h = -1;

    /* renamed from: i */
    public long f53620i = -1;

    /* renamed from: j */
    public long f53621j = -1;

    /* renamed from: k */
    public long f53622k = -1;

    public C12323nu2(String str) {
        this.f53617f = new C8860Dw0(str.concat(" source"));
        this.f53618g = new C8860Dw0(str.concat(" target"));
    }
}

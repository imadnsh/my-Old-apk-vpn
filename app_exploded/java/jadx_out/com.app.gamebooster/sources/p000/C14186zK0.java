package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: zK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14186zK0 {

    /* renamed from: a */
    public final /* synthetic */ int f61774a;

    /* renamed from: b */
    public final C9271Ll1 f61775b;

    /* renamed from: c */
    public final C9271Ll1 f61776c;

    /* renamed from: d */
    public boolean f61777d;

    /* renamed from: e */
    public Object f61778e;

    /* renamed from: f */
    public final JL0 f61779f;

    public C14186zK0(int i, int i2, int i3) {
        this.f61774a = i3;
        switch (i3) {
            case 1:
                this.f61775b = new C9271Ll1(i);
                this.f61776c = new C9271Ll1(i2);
                this.f61779f = new JL0(i, 30, 100);
                break;
            default:
                this.f61775b = new C9271Ll1(i);
                this.f61776c = new C9271Ll1(i2);
                this.f61779f = new JL0(i, 90, 200);
                break;
        }
    }

    /* renamed from: a */
    public final void m36304a(int i, int i2) {
        switch (this.f61774a) {
            case 0:
                if (i < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    AbstractC13634vw0.m35244a("Index should be non-negative");
                }
                this.f61775b.m4511i(i);
                this.f61779f.m3787b(i);
                this.f61776c.m4511i(i2);
                break;
            default:
                if (i < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    AbstractC13634vw0.m35244a("Index should be non-negative (" + i + ')');
                }
                this.f61775b.m4511i(i);
                this.f61779f.m3787b(i);
                this.f61776c.m4511i(i2);
                break;
        }
    }
}

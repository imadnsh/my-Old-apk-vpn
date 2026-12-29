package p000;

import com.ironsource.AbstractC3286A;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C6730i implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f46758a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC13254te0 f46759b;

    public /* synthetic */ C6730i(InterfaceC13254te0 interfaceC13254te0, int i) {
        this.f46758a = i;
        this.f46759b = interfaceC13254te0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Ti2 m17501b;
        switch (this.f46758a) {
            case 0:
                m17501b = AbstractC3286A.m17501b(this.f46759b);
                return m17501b;
            case 1:
                this.f46759b.invoke();
                return Ti2.f14964a;
            case 2:
                this.f46759b.invoke();
                return Ti2.f14964a;
            case 3:
                this.f46759b.invoke();
                return Ti2.f14964a;
            case 4:
                this.f46759b.invoke();
                return Ti2.f14964a;
            default:
                return new C7887pP(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f46759b);
        }
    }
}

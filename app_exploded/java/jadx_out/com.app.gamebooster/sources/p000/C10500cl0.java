package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: cl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10500cl0 implements AS1 {

    /* renamed from: b */
    public static final C10500cl0 f22756b = new C10500cl0(0);

    /* renamed from: c */
    public static final C10500cl0 f22757c = new C10500cl0(1);

    /* renamed from: a */
    public final /* synthetic */ int f22758a;

    public /* synthetic */ C10500cl0(int i) {
        this.f22758a = i;
    }

    @Override // p000.AS1
    /* renamed from: createOutline-Pq9zytI */
    public final AbstractC13590vh1 mo36416createOutlinePq9zytI(long j, EnumC10270bJ0 enumC10270bJ0, InterfaceC2015cR interfaceC2015cR) {
        switch (this.f22758a) {
            case 0:
                float mo1649G = interfaceC2015cR.mo1649G(AbstractC1719Zx.f19718a);
                return new C13264th1(new C11403iE1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -mo1649G, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + mo1649G));
            case 1:
                float mo1649G2 = interfaceC2015cR.mo1649G(AbstractC1719Zx.f19718a);
                return new C13264th1(new C11403iE1(-mo1649G2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat((int) (j >> 32)) + mo1649G2, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new C13264th1(Uv2.m7504g(0L, j));
        }
    }

    public String toString() {
        switch (this.f22758a) {
            case 2:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}

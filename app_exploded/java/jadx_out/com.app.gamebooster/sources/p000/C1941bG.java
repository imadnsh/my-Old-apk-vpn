package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: bG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C1941bG implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f21724a;

    /* renamed from: b */
    public final /* synthetic */ C12694q82 f21725b;

    public /* synthetic */ C1941bG(C12694q82 c12694q82, int i) {
        this.f21724a = i;
        this.f21725b = c12694q82;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C11403iE1 c11403iE1;
        C10768eN0 c10768eN0;
        YI0 m29105c;
        char c;
        long j;
        float f;
        YI0 m29105c2;
        YI0 m29105c3;
        YI0 m29105c4;
        YI0 m29105c5;
        int i = this.f21724a;
        C12694q82 c12694q82 = this.f21725b;
        switch (i) {
            case 0:
                return new C0747L8(c12694q82, 5);
            case 1:
                c12694q82.m33495r();
                return Ti2.f14964a;
            default:
                YI0 yi0 = (YI0) obj;
                C10768eN0 c10768eN02 = c12694q82.f55338d;
                C11403iE1 c11403iE12 = C11403iE1.f47004e;
                if (c10768eN02 != null) {
                    if (c10768eN02.f44062p) {
                        c10768eN02 = null;
                    }
                    if (c10768eN02 != null) {
                        InterfaceC13578vd1 interfaceC13578vd1 = c12694q82.f55336b;
                        long j2 = c12694q82.m33491n().f883b;
                        int i2 = C13512v92.f58876c;
                        int mo238N = interfaceC13578vd1.mo238N((int) (j2 >> 32));
                        int mo238N2 = c12694q82.f55336b.mo238N((int) (c12694q82.m33491n().f883b & 4294967295L));
                        C10768eN0 c10768eN03 = c12694q82.f55338d;
                        long j3 = 0;
                        long mo8551W = (c10768eN03 == null || (m29105c5 = c10768eN03.m29105c()) == null) ? 0L : m29105c5.mo8551W(c12694q82.m33489l(true));
                        C10768eN0 c10768eN04 = c12694q82.f55338d;
                        if (c10768eN04 != null && (m29105c4 = c10768eN04.m29105c()) != null) {
                            j3 = m29105c4.mo8551W(c12694q82.m33489l(false));
                        }
                        C10768eN0 c10768eN05 = c12694q82.f55338d;
                        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        if (c10768eN05 == null || (m29105c3 = c10768eN05.m29105c()) == null) {
                            c = ' ';
                            j = j3;
                            f = 0.0f;
                        } else {
                            c = ' ';
                            j = j3;
                            f = Float.intBitsToFloat((int) (m29105c3.mo8551W((Float.floatToRawIntBits(c10768eN02.m29106d() != null ? r5.f44681a.m29012c(mo238N).f47006b : 0.0f) & 4294967295L) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32)) & 4294967295L));
                        }
                        C10768eN0 c10768eN06 = c12694q82.f55338d;
                        if (c10768eN06 != null && (m29105c2 = c10768eN06.m29105c()) != null) {
                            f2 = Float.intBitsToFloat((int) (m29105c2.mo8551W((Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << c) | (Float.floatToRawIntBits(c10768eN02.m29106d() != null ? r8.f44681a.m29012c(mo238N2).f47006b : 0.0f) & 4294967295L)) & 4294967295L));
                        }
                        int i3 = (int) (mo8551W >> c);
                        int i4 = (int) (j >> c);
                        c11403iE1 = new C11403iE1(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)), Math.min(f, f2), Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)), (c10768eN02.f44047a.f60926g.getDensity() * 25) + Math.max(Float.intBitsToFloat((int) (mo8551W & 4294967295L)), Float.intBitsToFloat((int) (j & 4294967295L))));
                        c10768eN0 = c12694q82.f55338d;
                        if (c10768eN0 != null || (m29105c = c10768eN0.m29105c()) == null) {
                            return null;
                        }
                        return (m29105c.mo8553k() && yi0.mo8553k()) ? Uv2.m7504g(yi0.mo8557x(AbstractC13263th0.m34729v(m29105c), c11403iE1.m30269d()), c11403iE1.m30268c()) : c11403iE12;
                    }
                }
                c11403iE1 = c11403iE12;
                c10768eN0 = c12694q82.f55338d;
                if (c10768eN0 != null) {
                }
                return null;
        }
    }
}

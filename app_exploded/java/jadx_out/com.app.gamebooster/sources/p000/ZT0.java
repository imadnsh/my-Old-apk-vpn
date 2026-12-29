package p000;

import androidx.compose.p003ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZT0 extends AbstractC10674do1 {

    /* renamed from: b */
    public final /* synthetic */ int f19282b;

    /* renamed from: c */
    public final Object f19283c;

    public /* synthetic */ ZT0(Object obj, int i) {
        this.f19282b = i;
        this.f19283c = obj;
    }

    @Override // p000.AbstractC10674do1
    /* renamed from: c */
    public float mo8964c(C10174al0 c10174al0) {
        float intBitsToFloat;
        int m32264B0;
        switch (this.f19282b) {
            case 0:
                Function2 function2 = c10174al0.f20310a;
                if (function2 != null) {
                    return ((Number) function2.invoke(this, Float.valueOf(Float.NaN))).floatValue();
                }
                YT0 yt0 = (YT0) this.f19283c;
                if (yt0.f18587k) {
                    return Float.NaN;
                }
                YT0 yt02 = yt0;
                while (true) {
                    C1306Te c1306Te = yt02.f18589m;
                    if (!Float.isNaN((c1306Te == null || (m32264B0 = AbstractC7626li.m32264B0((C10174al0[]) c1306Te.f14874b, c10174al0)) < 0) ? Float.NaN : ((float[]) c1306Te.f14875c)[m32264B0])) {
                        yt02.m8616t0(yt0.mo8609B0(), c10174al0);
                        YI0 mo8622z0 = yt02.mo8622z0();
                        YI0 mo8622z02 = yt0.mo8622z0();
                        switch (c10174al0.f20311b) {
                            case 0:
                                intBitsToFloat = Float.intBitsToFloat((int) (mo8622z02.mo8557x(mo8622z0, (Float.floatToRawIntBits(r3) & 4294967295L) | (Float.floatToRawIntBits(((int) (mo8622z0.mo8555o() >> 32)) / 2.0f) << 32)) & 4294967295L));
                                break;
                            default:
                                intBitsToFloat = Float.intBitsToFloat((int) (mo8622z02.mo8557x(mo8622z0, (Float.floatToRawIntBits(r3) << 32) | (Float.floatToRawIntBits(((int) (mo8622z0.mo8555o() & 4294967295L)) / 2.0f) & 4294967295L)) >> 32));
                                break;
                        }
                        return intBitsToFloat;
                    }
                    YT0 mo8611D0 = yt02.mo8611D0();
                    if (mo8611D0 == null) {
                        yt02.m8616t0(yt0.mo8609B0(), c10174al0);
                        return Float.NaN;
                    }
                    yt02 = mo8611D0;
                }
                break;
            default:
                return super.mo8964c(c10174al0);
        }
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        switch (this.f19282b) {
            case 0:
                return ((YT0) this.f19283c).mo498d0();
            default:
                return ((AndroidComposeView) this.f19283c).getDensity().mo498d0();
        }
    }

    @Override // p000.AbstractC10674do1
    /* renamed from: f */
    public final EnumC10270bJ0 mo8965f() {
        switch (this.f19282b) {
            case 0:
                return ((YT0) this.f19283c).getLayoutDirection();
            default:
                return ((AndroidComposeView) this.f19283c).getLayoutDirection();
        }
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        switch (this.f19282b) {
            case 0:
                return ((YT0) this.f19283c).getDensity();
            default:
                return ((AndroidComposeView) this.f19283c).getDensity().getDensity();
        }
    }

    @Override // p000.AbstractC10674do1
    /* renamed from: j */
    public final int mo8966j() {
        switch (this.f19282b) {
            case 0:
                return ((YT0) this.f19283c).mo29123l0();
            default:
                return ((AndroidComposeView) this.f19283c).getRoot().m9512z();
        }
    }
}

package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VT0 implements InterfaceC2015cR {

    /* renamed from: a */
    public boolean f16266a;

    /* renamed from: b */
    public long f16267b = 9223372034707292159L;

    /* renamed from: c */
    public long f16268c = 0;

    /* renamed from: d */
    public final /* synthetic */ YT0 f16269d;

    public VT0(YT0 yt0) {
        this.f16269d = yt0;
    }

    /* renamed from: a */
    public final void m7626a(C10174al0 c10174al0, float f) {
        YT0 yt0 = this.f16269d;
        C1306Te c1306Te = yt0.f18589m;
        if (c1306Te == null) {
            c1306Te = new C1306Te();
            yt0.f18589m = c1306Te;
        }
        int m32264B0 = AbstractC7626li.m32264B0((C10174al0[]) c1306Te.f14874b, c10174al0);
        if (m32264B0 >= 0) {
            float[] fArr = (float[]) c1306Te.f14875c;
            if (fArr[m32264B0] != f) {
                fArr[m32264B0] = f;
                ((byte[]) c1306Te.f14876d)[m32264B0] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) c1306Te.f14876d;
                if (bArr[m32264B0] == 2) {
                    bArr[m32264B0] = 0;
                    return;
                }
                return;
            }
        }
        int i = c1306Te.f14873a;
        C10174al0[] c10174al0Arr = (C10174al0[]) c1306Te.f14874b;
        if (i == c10174al0Arr.length) {
            int i2 = i * 2;
            Object[] copyOf = Arrays.copyOf(c10174al0Arr, i2);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            c1306Te.f14874b = (C10174al0[]) copyOf;
            float[] copyOf2 = Arrays.copyOf((float[]) c1306Te.f14875c, i2);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            c1306Te.f14875c = copyOf2;
            byte[] copyOf3 = Arrays.copyOf((byte[]) c1306Te.f14876d, i2);
            AbstractC10379bz0.m10864p(copyOf3, "copyOf(...)");
            c1306Te.f14876d = copyOf3;
        }
        ((C10174al0[]) c1306Te.f14874b)[i] = c10174al0;
        ((byte[]) c1306Te.f14876d)[i] = 3;
        ((float[]) c1306Te.f14875c)[i] = f;
        c1306Te.f14873a++;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f16269d.mo498d0();
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f16269d.getDensity();
    }
}

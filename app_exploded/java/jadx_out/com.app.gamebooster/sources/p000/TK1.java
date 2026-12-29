package p000;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TK1 extends YJ0 {

    /* renamed from: A */
    public final float[] f14655A;

    /* renamed from: B */
    public final float[] f14656B;

    /* renamed from: C */
    public boolean f14657C;

    /* renamed from: z */
    public OK1 f14658z;

    public TK1() {
        int[] iArr = No2.f10448a;
        this.f14655A = new float[9];
        this.f14656B = new float[9];
        for (int i = 0; i < 9; i++) {
            this.f14655A[i] = Float.NaN;
            this.f14656B[i] = Float.NaN;
        }
    }

    /* renamed from: I */
    public static float m6993I(LK1 lk1, float f, float f2) {
        return lk1 == LK1.f8628a ? f2 : lk1 == LK1.f8630c ? Math.max(f, f2) : f + f2;
    }

    /* renamed from: J */
    public final void m6994J() {
        OK1 ok1 = this.f14658z;
        if (ok1 == null) {
            return;
        }
        SK1 sk1 = ok1.f10819b;
        SK1 sk12 = SK1.f13817a;
        float[] fArr = sk1 == sk12 ? this.f14655A : this.f14656B;
        float f = fArr[8];
        if (Float.isNaN(f)) {
            f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f2 = f;
        float f3 = f2;
        float f4 = f3;
        float f5 = fArr[7];
        if (!Float.isNaN(f5)) {
            f = f5;
            f3 = f;
        }
        float f6 = fArr[6];
        if (!Float.isNaN(f6)) {
            f2 = f6;
            f4 = f2;
        }
        float f7 = fArr[1];
        if (!Float.isNaN(f7)) {
            f = f7;
        }
        float f8 = fArr[2];
        if (!Float.isNaN(f8)) {
            f2 = f8;
        }
        float f9 = fArr[3];
        if (!Float.isNaN(f9)) {
            f3 = f9;
        }
        float f10 = fArr[0];
        if (!Float.isNaN(f10)) {
            f4 = f10;
        }
        float m34703X = AbstractC13263th0.m34703X(f);
        float m34703X2 = AbstractC13263th0.m34703X(f2);
        float m34703X3 = AbstractC13263th0.m34703X(f3);
        float m34703X4 = AbstractC13263th0.m34703X(f4);
        MK1 mk1 = ok1.f10820c;
        LK1 lk1 = mk1.f9292d;
        LK1 lk12 = mk1.f9291c;
        LK1 lk13 = mk1.f9290b;
        LK1 lk14 = mk1.f9289a;
        C1363UY c1363uy = ok1.f10818a;
        if (sk1 == sk12) {
            mo117c(m6993I(lk14, c1363uy.f15550a, m34703X), 1);
            mo117c(m6993I(lk13, c1363uy.f15551b, m34703X2), 2);
            mo117c(m6993I(lk12, c1363uy.f15552c, m34703X3), 3);
            mo117c(m6993I(lk1, c1363uy.f15553d, m34703X4), 0);
            return;
        }
        m29380C(m6993I(lk14, c1363uy.f15550a, m34703X), 1);
        m29380C(m6993I(lk13, c1363uy.f15551b, m34703X2), 2);
        m29380C(m6993I(lk12, c1363uy.f15552c, m34703X3), 3);
        m29380C(m6993I(lk1, c1363uy.f15553d, m34703X4), 0);
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: b */
    public final void mo116b(Object obj) {
        SK1 sk1;
        AbstractC10379bz0.m10865q(obj, "data");
        if (obj instanceof OK1) {
            OK1 ok1 = this.f14658z;
            if (ok1 != null && (sk1 = ok1.f10819b) != ((OK1) obj).f10819b) {
                if (sk1 == SK1.f13817a) {
                    float[] fArr = this.f14655A;
                    mo117c(fArr[1], 1);
                    mo117c(fArr[2], 2);
                    mo117c(fArr[3], 3);
                    mo117c(fArr[0], 0);
                } else {
                    float[] fArr2 = this.f14656B;
                    m29380C(fArr2[1], 1);
                    m29380C(fArr2[2], 2);
                    m29380C(fArr2[3], 3);
                    m29380C(fArr2[0], 0);
                }
                mo1843t();
            }
            this.f14658z = (OK1) obj;
            this.f14657C = false;
            m6994J();
        }
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: f */
    public final void mo1842f(O61 o61) {
        AbstractC10379bz0.m10865q(o61, "nativeViewHierarchyOptimizer");
        if (this.f14657C) {
            this.f14657C = false;
            m6994J();
        }
    }

    @Override // p000.YJ0
    @InterfaceC13843xB1(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i, Dynamic dynamic) {
        AbstractC10379bz0.m10865q(dynamic, "margin");
        this.f14656B[No2.f10449b[i]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setMargins(i, dynamic);
        this.f14657C = true;
    }

    @Override // p000.YJ0
    @InterfaceC13843xB1(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i, Dynamic dynamic) {
        AbstractC10379bz0.m10865q(dynamic, "padding");
        this.f14655A[No2.f10449b[i]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setPaddings(i, dynamic);
        this.f14657C = true;
    }
}

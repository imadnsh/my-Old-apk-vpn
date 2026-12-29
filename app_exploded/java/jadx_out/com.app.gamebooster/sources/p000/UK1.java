package p000;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class UK1 extends YJ0 {

    /* renamed from: A */
    public boolean f15337A;

    /* renamed from: z */
    public final float[] f15338z;

    public UK1() {
        int[] iArr = No2.f10448a;
        this.f15338z = new float[9];
        for (int i = 0; i < 9; i++) {
            this.f15338z[i] = Float.NaN;
        }
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: b */
    public final void mo116b(Object obj) {
        AbstractC10379bz0.m10865q(obj, "data");
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: f */
    public final void mo1842f(O61 o61) {
        AbstractC10379bz0.m10865q(o61, "nativeViewHierarchyOptimizer");
        if (this.f15337A) {
            this.f15337A = false;
        }
    }

    @Override // p000.YJ0
    @InterfaceC13843xB1(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i, Dynamic dynamic) {
        AbstractC10379bz0.m10865q(dynamic, "margin");
        this.f15338z[No2.f10449b[i]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setMargins(i, dynamic);
        this.f15337A = true;
    }
}

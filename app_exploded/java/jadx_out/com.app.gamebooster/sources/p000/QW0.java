package p000;

import com.google.android.material.button.MaterialButton;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QW0 extends AbstractC0677K8 {

    /* renamed from: w */
    public final int f12507w;

    public QW0(int i) {
        this.f12507w = i;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: P */
    public final float mo4054P(InterfaceC10781eT1 interfaceC10781eT1) {
        float[] fArr = ((RW0) interfaceC10781eT1).f13168C;
        return fArr != null ? fArr[this.f12507w] : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: u0 */
    public final void mo4070u0(InterfaceC10781eT1 interfaceC10781eT1, float f) {
        RW0 rw0 = (RW0) interfaceC10781eT1;
        float[] fArr = rw0.f13168C;
        if (fArr != null) {
            int i = this.f12507w;
            if (fArr[i] != f) {
                fArr[i] = f;
                C7647m c7647m = rw0.f13170E;
                if (c7647m != null) {
                    float m6408h = rw0.m6408h();
                    MaterialButton materialButton = (MaterialButton) c7647m.f52007b;
                    int i2 = (int) (m6408h * 0.11f);
                    if (materialButton.f27039E != i2) {
                        materialButton.f27039E = i2;
                        materialButton.m16426w();
                        materialButton.invalidate();
                    }
                }
                rw0.invalidateSelf();
            }
        }
    }
}

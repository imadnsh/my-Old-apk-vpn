package p000;

import java.util.ArrayList;

/* renamed from: Wj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC9860Wj0 extends C7662mE {

    /* renamed from: q0 */
    public C7662mE[] f17153q0 = new C7662mE[4];

    /* renamed from: r0 */
    public int f17154r0 = 0;

    /* renamed from: R */
    public final void m8001R(int i, Os2 os2, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.f17154r0; i2++) {
            C7662mE c7662mE = this.f17153q0[i2];
            ArrayList arrayList2 = os2.f11184a;
            if (!arrayList2.contains(c7662mE)) {
                arrayList2.add(c7662mE);
            }
        }
        for (int i3 = 0; i3 < this.f17154r0; i3++) {
            C90.m1049A(this.f17153q0[i3], i, arrayList, os2);
        }
    }

    /* renamed from: S */
    public void mo8002S() {
    }
}

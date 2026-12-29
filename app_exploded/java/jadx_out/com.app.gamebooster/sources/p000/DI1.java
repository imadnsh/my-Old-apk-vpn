package p000;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DI1 extends AbstractC7575kw {

    /* renamed from: b */
    public final int f2566b;

    public DI1(int i) {
        this.f2566b = i;
    }

    @Override // p000.AbstractC7575kw
    /* renamed from: a */
    public final void mo1490a(ArrayList arrayList) {
        AbstractC10379bz0.m10865q(arrayList, "drawingOperations");
        if (this.f51252a) {
            int i = this.f2566b;
            for (int m7475H = Uv2.m7475H(arrayList); i < m7475H; m7475H--) {
                Collections.swap(arrayList, i, m7475H);
                i++;
            }
        }
    }
}

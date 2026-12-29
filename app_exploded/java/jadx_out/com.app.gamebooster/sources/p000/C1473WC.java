package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* renamed from: WC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1473WC {

    /* renamed from: a */
    public final ArrayList f16786a;

    public C1473WC(int i) {
        switch (i) {
            case 1:
                this.f16786a = new ArrayList();
                break;
            default:
                this.f16786a = new ArrayList();
                break;
        }
    }

    /* renamed from: a */
    public void m7868a(Path path) {
        ArrayList arrayList = this.f16786a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Se2 se2 = (Se2) arrayList.get(size);
            Matrix matrix = AbstractC11644jl2.f50351a;
            if (se2 != null && !se2.f14045a) {
                AbstractC11644jl2.m31759a(path, se2.f14048d.m34135l() / 100.0f, se2.f14049e.m34135l() / 100.0f, se2.f14050f.m34135l() / 360.0f);
            }
        }
    }
}

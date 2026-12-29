package p000;

import android.util.SparseArray;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FE1 {

    /* renamed from: a */
    public SparseArray f4118a;

    /* renamed from: b */
    public int f4119b;

    /* renamed from: c */
    public Set f4120c;

    /* renamed from: a */
    public final EE1 m2254a(int i) {
        SparseArray sparseArray = this.f4118a;
        EE1 ee1 = (EE1) sparseArray.get(i);
        if (ee1 != null) {
            return ee1;
        }
        EE1 ee12 = new EE1();
        sparseArray.put(i, ee12);
        return ee12;
    }
}

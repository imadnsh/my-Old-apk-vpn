package p000;

import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import java.util.ArrayList;

/* renamed from: md0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12107md0 implements InterfaceC11944ld0 {

    /* renamed from: a */
    public final String f52611a;

    /* renamed from: b */
    public final int f52612b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC1831x f52613c;

    public C12107md0(AbstractC1831x abstractC1831x, String str, int i) {
        this.f52613c = abstractC1831x;
        this.f52611a = str;
        this.f52612b = i;
    }

    @Override // p000.InterfaceC11944ld0
    /* renamed from: a */
    public final boolean mo9802a(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC1831x abstractC1831x = this.f52613c;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = abstractC1831x.f21069z;
        if (abstractComponentCallbacksC1822o != null && this.f52612b < 0 && this.f52611a == null && abstractComponentCallbacksC1822o.getChildFragmentManager().m9859U(-1, 0)) {
            return false;
        }
        return abstractC1831x.m9860V(arrayList, arrayList2, this.f52611a, this.f52612b, 1);
    }
}

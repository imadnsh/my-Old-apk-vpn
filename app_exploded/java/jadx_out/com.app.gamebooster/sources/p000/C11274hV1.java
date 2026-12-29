package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: hV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11274hV1 implements InterfaceC8487yD {

    /* renamed from: a */
    public final /* synthetic */ C11437iV1 f46326a;

    public C11274hV1(C11437iV1 c11437iV1) {
        this.f46326a = c11437iV1;
    }

    @Override // p000.InterfaceC8487yD
    /* renamed from: a */
    public final void mo30072a(boolean z) {
        ArrayList arrayList;
        AbstractC10992fl2.m29623a();
        synchronized (this.f46326a) {
            arrayList = new ArrayList((HashSet) this.f46326a.f47149d);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC8487yD) it.next()).mo30072a(z);
        }
    }
}

package p000;

import java.lang.ref.WeakReference;

/* renamed from: no */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7764no extends AbstractC6713hk {

    /* renamed from: a */
    public final WeakReference f53455a;

    public C7764no(C7914po c7914po) {
        this.f53455a = new WeakReference(c7914po);
    }

    @Override // p000.AbstractC6713hk
    /* renamed from: a */
    public final void mo30116a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.f53455a;
        if (weakReference.get() == null || ((C7914po) weakReference.get()).f55093l || !((C7914po) weakReference.get()).f55092k) {
            return;
        }
        ((C7914po) weakReference.get()).m33429b(new C1378Un(i, charSequence));
    }

    @Override // p000.AbstractC6713hk
    /* renamed from: b */
    public final void mo30117b(C7493jo c7493jo) {
        WeakReference weakReference = this.f53455a;
        if (weakReference.get() == null || !((C7914po) weakReference.get()).f55092k) {
            return;
        }
        int i = -1;
        if (c7493jo.f50366b == -1) {
            C1320Ts c1320Ts = c7493jo.f50365a;
            int m33428a = ((C7914po) weakReference.get()).m33428a();
            if ((m33428a & 32767) != 0 && !FB1.m2163m0(m33428a)) {
                i = 2;
            }
            c7493jo = new C7493jo(c1320Ts, i);
        }
        C7914po c7914po = (C7914po) weakReference.get();
        if (c7914po.f55096o == null) {
            c7914po.f55096o = new C13330u31();
        }
        C7914po.m33427f(c7914po.f55096o, c7493jo);
    }
}

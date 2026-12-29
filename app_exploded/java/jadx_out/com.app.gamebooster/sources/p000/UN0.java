package p000;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UN0 implements GN0, WN0 {

    /* renamed from: a */
    public final HashSet f15366a = new HashSet();

    /* renamed from: b */
    public final HN0 f15367b;

    public UN0(HN0 hn0) {
        this.f15367b = hn0;
        hn0.mo3078a(this);
    }

    @Override // p000.GN0
    /* renamed from: i */
    public final void mo2571i(VN0 vn0) {
        this.f15366a.add(vn0);
        FN0 fn0 = ((ZN0) this.f15367b).f19234d;
        if (fn0 == FN0.f4188a) {
            vn0.onDestroy();
        } else if (fn0.compareTo(FN0.f4191d) >= 0) {
            vn0.onStart();
        } else {
            vn0.onStop();
        }
    }

    @Override // p000.GN0
    /* renamed from: n */
    public final void mo2572n(VN0 vn0) {
        this.f15366a.remove(vn0);
    }

    @InterfaceC10807ee1(EN0.ON_DESTROY)
    public void onDestroy(XN0 xn0) {
        Iterator it = AbstractC10992fl2.m29627e(this.f15366a).iterator();
        while (it.hasNext()) {
            ((VN0) it.next()).onDestroy();
        }
        xn0.getLifecycle().mo3079b(this);
    }

    @InterfaceC10807ee1(EN0.ON_START)
    public void onStart(XN0 xn0) {
        Iterator it = AbstractC10992fl2.m29627e(this.f15366a).iterator();
        while (it.hasNext()) {
            ((VN0) it.next()).onStart();
        }
    }

    @InterfaceC10807ee1(EN0.ON_STOP)
    public void onStop(XN0 xn0) {
        Iterator it = AbstractC10992fl2.m29627e(this.f15366a).iterator();
        while (it.hasNext()) {
            ((VN0) it.next()).onStop();
        }
    }
}

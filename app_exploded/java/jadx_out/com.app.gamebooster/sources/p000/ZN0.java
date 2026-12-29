package p000;

import android.os.Looper;
import androidx.lifecycle.DefaultLifecycleObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ZN0 extends HN0 {

    /* renamed from: b */
    public final boolean f19232b;

    /* renamed from: c */
    public Q50 f19233c;

    /* renamed from: d */
    public FN0 f19234d;

    /* renamed from: e */
    public final WeakReference f19235e;

    /* renamed from: f */
    public int f19236f;

    /* renamed from: g */
    public boolean f19237g;

    /* renamed from: h */
    public boolean f19238h;

    /* renamed from: i */
    public final ArrayList f19239i;

    /* renamed from: j */
    public final C11037g02 f19240j;

    public ZN0(XN0 xn0, boolean z) {
        this.f5677a = new C13893xZ1(6);
        this.f19232b = z;
        this.f19233c = new Q50();
        FN0 fn0 = FN0.f4189b;
        this.f19234d = fn0;
        this.f19239i = new ArrayList();
        this.f19235e = new WeakReference(xn0);
        this.f19240j = AbstractC8978Ga2.m2690d(fn0);
    }

    @Override // p000.HN0
    /* renamed from: a */
    public final void mo3078a(WN0 wn0) {
        PN0 c1289to;
        Object obj;
        XN0 xn0;
        AbstractC10379bz0.m10865q(wn0, "observer");
        m8952d("addObserver");
        FN0 fn0 = this.f19234d;
        FN0 fn02 = FN0.f4188a;
        if (fn0 != fn02) {
            fn02 = FN0.f4189b;
        }
        YN0 yn0 = new YN0();
        HashMap hashMap = AbstractC11259hO0.f46245a;
        boolean z = wn0 instanceof PN0;
        boolean z2 = wn0 instanceof DefaultLifecycleObserver;
        int i = 2;
        if (z && z2) {
            c1289to = new C1289TO((DefaultLifecycleObserver) wn0, (PN0) wn0);
        } else if (z2) {
            c1289to = new C1289TO((DefaultLifecycleObserver) wn0, (PN0) null);
        } else if (z) {
            c1289to = (PN0) wn0;
        } else {
            Class<?> cls = wn0.getClass();
            if (AbstractC11259hO0.m30052b(cls) == 2) {
                Object obj2 = AbstractC11259hO0.f46246b.get(cls);
                AbstractC10379bz0.m10862n(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    AbstractC11259hO0.m30051a((Constructor) list.get(0), wn0);
                    throw null;
                }
                int size = list.size();
                InterfaceC8664Af0[] interfaceC8664Af0Arr = new InterfaceC8664Af0[size];
                if (size > 0) {
                    AbstractC11259hO0.m30051a((Constructor) list.get(0), wn0);
                    throw null;
                }
                c1289to = new C11077gE1(interfaceC8664Af0Arr, i);
            } else {
                c1289to = new C1289TO(wn0);
            }
        }
        yn0.f18514b = c1289to;
        yn0.f18513a = fn02;
        Q50 q50 = this.f19233c;
        C10438cL1 mo5874a = q50.mo5874a(wn0);
        if (mo5874a != null) {
            obj = mo5874a.f22430b;
        } else {
            HashMap hashMap2 = q50.f12230e;
            C10438cL1 c10438cL1 = new C10438cL1(wn0, yn0);
            q50.f44904d++;
            C10438cL1 c10438cL12 = q50.f44902b;
            if (c10438cL12 == null) {
                q50.f44901a = c10438cL1;
                q50.f44902b = c10438cL1;
            } else {
                c10438cL12.f22431c = c10438cL1;
                c10438cL1.f22432d = c10438cL12;
                q50.f44902b = c10438cL1;
            }
            hashMap2.put(wn0, c10438cL1);
            obj = null;
        }
        if (((YN0) obj) == null && (xn0 = (XN0) this.f19235e.get()) != null) {
            boolean z3 = this.f19236f != 0 || this.f19237g;
            FN0 m8951c = m8951c(wn0);
            this.f19236f++;
            while (yn0.f18513a.compareTo(m8951c) < 0 && this.f19233c.f12230e.containsKey(wn0)) {
                FN0 fn03 = yn0.f18513a;
                ArrayList arrayList = this.f19239i;
                arrayList.add(fn03);
                CN0 cn0 = EN0.Companion;
                FN0 fn04 = yn0.f18513a;
                cn0.getClass();
                AbstractC10379bz0.m10865q(fn04, "state");
                int ordinal = fn04.ordinal();
                EN0 en0 = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : EN0.ON_RESUME : EN0.ON_START : EN0.ON_CREATE;
                if (en0 == null) {
                    throw new IllegalStateException("no event up from " + yn0.f18513a);
                }
                yn0.m8595a(xn0, en0);
                arrayList.remove(arrayList.size() - 1);
                m8951c = m8951c(wn0);
            }
            if (!z3) {
                m8956h();
            }
            this.f19236f--;
        }
    }

    @Override // p000.HN0
    /* renamed from: b */
    public final void mo3079b(WN0 wn0) {
        AbstractC10379bz0.m10865q(wn0, "observer");
        m8952d("removeObserver");
        this.f19233c.mo5875b(wn0);
    }

    /* renamed from: c */
    public final FN0 m8951c(WN0 wn0) {
        HashMap hashMap = this.f19233c.f12230e;
        C10438cL1 c10438cL1 = hashMap.containsKey(wn0) ? ((C10438cL1) hashMap.get(wn0)).f22432d : null;
        FN0 fn0 = c10438cL1 != null ? ((YN0) c10438cL1.f22430b).f18513a : null;
        ArrayList arrayList = this.f19239i;
        FN0 fn02 = arrayList.isEmpty() ? null : (FN0) AbstractC8323vk.m35196g(1, arrayList);
        FN0 fn03 = this.f19234d;
        AbstractC10379bz0.m10865q(fn03, "state1");
        if (fn0 == null || fn0.compareTo(fn03) >= 0) {
            fn0 = fn03;
        }
        return (fn02 == null || fn02.compareTo(fn0) >= 0) ? fn0 : fn02;
    }

    /* renamed from: d */
    public final void m8952d(String str) {
        if (this.f19232b) {
            C0373Fh.m2337e0().f4461p.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC8323vk.m35203n("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    /* renamed from: e */
    public final void m8953e(EN0 en0) {
        AbstractC10379bz0.m10865q(en0, "event");
        m8952d("handleLifecycleEvent");
        m8954f(en0.m1874a());
    }

    /* renamed from: f */
    public final void m8954f(FN0 fn0) {
        if (this.f19234d == fn0) {
            return;
        }
        XN0 xn0 = (XN0) this.f19235e.get();
        FN0 fn02 = this.f19234d;
        AbstractC10379bz0.m10865q(fn02, "current");
        if (fn02 == FN0.f4189b && fn0 == FN0.f4188a) {
            throw new IllegalStateException(("State must be at least '" + FN0.f4190c + "' to be moved to '" + fn0 + "' in component " + xn0).toString());
        }
        FN0 fn03 = FN0.f4188a;
        if (fn02 == fn03 && fn02 != fn0) {
            throw new IllegalStateException(("State is '" + fn03 + "' and cannot be moved to `" + fn0 + "` in component " + xn0).toString());
        }
        this.f19234d = fn0;
        if (this.f19237g || this.f19236f != 0) {
            this.f19238h = true;
            return;
        }
        this.f19237g = true;
        m8956h();
        this.f19237g = false;
        if (this.f19234d == fn03) {
            this.f19233c = new Q50();
        }
    }

    /* renamed from: g */
    public final void m8955g(FN0 fn0) {
        m8952d("setCurrentState");
        m8954f(fn0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r12.f19238h = false;
        r12.f19240j.m29681j(r12.f19234d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8956h() {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZN0.m8956h():void");
    }
}

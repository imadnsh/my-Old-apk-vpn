package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: Jc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9144Jc0 implements InterfaceC13042sH1 {

    /* renamed from: a */
    public final ArrayList f7271a;

    public C9144Jc0(Set set) {
        this.f7271a = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC13042sH1 interfaceC13042sH1 = (InterfaceC13042sH1) it.next();
            if (interfaceC13042sH1 != null) {
                this.f7271a.add(interfaceC13042sH1);
            }
        }
    }

    /* renamed from: l */
    public static void m3837l(String str, Exception exc) {
        AbstractC13498v50.m35063i("ForwardingRequestListener", str, exc);
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: a */
    public final void mo3838a(C9120Ir0 c9120Ir0, String str, boolean z) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3838a(c9120Ir0, str, z);
            } catch (Exception e) {
                m3837l("InternalListener exception in onRequestSuccess", e);
            }
        }
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: b */
    public final void mo3839b(String str, String str2) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3839b(str, str2);
            } catch (Exception e) {
                m3837l("InternalListener exception in onProducerStart", e);
            }
        }
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: c */
    public final boolean mo3840c(String str) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((InterfaceC13042sH1) arrayList.get(i)).mo3840c(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: d */
    public final void mo3841d(String str, String str2, Map map) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3841d(str, str2, map);
            } catch (Exception e) {
                m3837l("InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: e */
    public final void mo3842e(String str, String str2, Throwable th, Map map) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3842e(str, str2, th, map);
            } catch (Exception e) {
                m3837l("InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: f */
    public final void mo3843f(C9120Ir0 c9120Ir0, Object obj, String str, boolean z) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3843f(c9120Ir0, obj, str, z);
            } catch (Exception e) {
                m3837l("InternalListener exception in onRequestStart", e);
            }
        }
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: g */
    public final void mo3844g(C9120Ir0 c9120Ir0, String str, Throwable th, boolean z) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3844g(c9120Ir0, str, th, z);
            } catch (Exception e) {
                m3837l("InternalListener exception in onRequestFailure", e);
            }
        }
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: h */
    public final void mo3845h(String str, String str2) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3845h(str, str2);
            } catch (Exception e) {
                m3837l("InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: i */
    public final void mo3846i(String str, String str2, boolean z) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3846i(str, str2, z);
            } catch (Exception e) {
                m3837l("InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: j */
    public final void mo3847j(String str) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3847j(str);
            } catch (Exception e) {
                m3837l("InternalListener exception in onIntermediateChunkStart", e);
            }
        }
    }

    @Override // p000.InterfaceC13042sH1
    /* renamed from: k */
    public final void mo3848k(String str) {
        ArrayList arrayList = this.f7271a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC13042sH1) arrayList.get(i)).mo3848k(str);
            } catch (Exception e) {
                m3837l("InternalListener exception in onRequestCancellation", e);
            }
        }
    }

    public C9144Jc0(InterfaceC13042sH1... interfaceC13042sH1Arr) {
        this.f7271a = new ArrayList(interfaceC13042sH1Arr.length);
        for (InterfaceC13042sH1 interfaceC13042sH1 : interfaceC13042sH1Arr) {
            if (interfaceC13042sH1 != null) {
                this.f7271a.add(interfaceC13042sH1);
            }
        }
    }
}

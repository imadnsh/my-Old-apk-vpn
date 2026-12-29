package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: Ic0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9090Ic0 implements InterfaceC12879rH1 {

    /* renamed from: a */
    public final ArrayList f6489a;

    public C9090Ic0(Set set) {
        if (set == null) {
            this.f6489a = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(set.size());
        this.f6489a = arrayList;
        for (Object obj : set) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
    }

    @Override // p000.InterfaceC14111ys1
    /* renamed from: a */
    public final void mo3607a(InterfaceC13623vs1 interfaceC13623vs1, String str, Map map) {
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3607a(interfaceC13623vs1, str, map);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // p000.InterfaceC14111ys1
    /* renamed from: b */
    public final void mo3608b(InterfaceC13623vs1 interfaceC13623vs1) {
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "producerContext");
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3608b(interfaceC13623vs1);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onIntermediateChunkStart", e);
            }
        }
    }

    @Override // p000.InterfaceC14111ys1
    /* renamed from: c */
    public final void mo3609c(InterfaceC13623vs1 interfaceC13623vs1, String str, boolean z) {
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "producerContext");
        AbstractC10379bz0.m10865q(str, "producerName");
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3609c(interfaceC13623vs1, str, z);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // p000.InterfaceC12879rH1
    /* renamed from: d */
    public final void mo3610d(InterfaceC13623vs1 interfaceC13623vs1, Throwable th) {
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "producerContext");
        AbstractC10379bz0.m10865q(th, "throwable");
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3610d(interfaceC13623vs1, th);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e);
            }
        }
    }

    @Override // p000.InterfaceC12879rH1
    /* renamed from: e */
    public final void mo3611e(InterfaceC13623vs1 interfaceC13623vs1) {
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "producerContext");
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3611e(interfaceC13623vs1);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e);
            }
        }
    }

    @Override // p000.InterfaceC14111ys1
    /* renamed from: f */
    public final void mo3612f(InterfaceC13623vs1 interfaceC13623vs1, String str) {
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3612f(interfaceC13623vs1, str);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    @Override // p000.InterfaceC12879rH1
    /* renamed from: g */
    public final void mo3613g(C12411oS1 c12411oS1) {
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3613g(c12411oS1);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e);
            }
        }
    }

    @Override // p000.InterfaceC14111ys1
    /* renamed from: h */
    public final void mo3614h(InterfaceC13623vs1 interfaceC13623vs1, String str, Throwable th, Map map) {
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3614h(interfaceC13623vs1, str, th, map);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // p000.InterfaceC12879rH1
    /* renamed from: i */
    public final void mo3615i(InterfaceC13623vs1 interfaceC13623vs1) {
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "producerContext");
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3615i(interfaceC13623vs1);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onRequestCancellation", e);
            }
        }
    }

    @Override // p000.InterfaceC14111ys1
    /* renamed from: j */
    public final boolean mo3616j(InterfaceC13623vs1 interfaceC13623vs1, String str) {
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "producerContext");
        AbstractC10379bz0.m10865q(str, "producerName");
        ArrayList arrayList = this.f6489a;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((InterfaceC12879rH1) it.next()).mo3616j(interfaceC13623vs1, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC14111ys1
    /* renamed from: k */
    public final void mo3617k(InterfaceC13623vs1 interfaceC13623vs1, String str) {
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "producerContext");
        AbstractC10379bz0.m10865q(str, "producerName");
        Iterator it = this.f6489a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC12879rH1) it.next()).mo3617k(interfaceC13623vs1, str);
            } catch (Exception e) {
                AbstractC13498v50.m35063i("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e);
            }
        }
    }
}

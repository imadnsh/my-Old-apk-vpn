package io.sentry;

import java.util.ArrayList;
import java.util.List;
import p000.AbstractC8323vk;

/* renamed from: io.sentry.J0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6819J0 {

    /* renamed from: a */
    public final ArrayList f47451a;

    public C6819J0() {
        this.f47451a = new ArrayList();
    }

    /* renamed from: a */
    public InterfaceC6799E0 m30507a() {
        ArrayList arrayList = this.f47451a;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (InterfaceC6799E0) AbstractC8323vk.m35196g(1, arrayList);
    }

    /* renamed from: b */
    public boolean m30508b() {
        if (this.f47451a.size() == 1) {
            return true;
        }
        InterfaceC6799E0 m30507a = m30507a();
        m30510d();
        if (!(m30507a() instanceof C6811H0)) {
            if (!(m30507a() instanceof C6803F0)) {
                return false;
            }
            C6803F0 c6803f0 = (C6803F0) m30507a();
            if (m30507a == null || c6803f0 == null) {
                return false;
            }
            c6803f0.f47370a.add(m30507a.getValue());
            return false;
        }
        C6811H0 c6811h0 = (C6811H0) m30507a();
        m30510d();
        C6807G0 c6807g0 = (C6807G0) m30507a();
        if (c6811h0 == null || m30507a == null || c6807g0 == null) {
            return false;
        }
        c6807g0.f47371a.put(c6811h0.f47445a, m30507a.getValue());
        return false;
    }

    /* renamed from: c */
    public boolean m30509c(InterfaceC6795D0 interfaceC6795D0) {
        Object mo30427g = interfaceC6795D0.mo30427g();
        if (m30507a() == null && mo30427g != null) {
            this.f47451a.add(new C6815I0(mo30427g));
            return true;
        }
        if (m30507a() instanceof C6811H0) {
            C6811H0 c6811h0 = (C6811H0) m30507a();
            m30510d();
            ((C6807G0) m30507a()).f47371a.put(c6811h0.f47445a, mo30427g);
            return false;
        }
        if (!(m30507a() instanceof C6803F0)) {
            return false;
        }
        ((C6803F0) m30507a()).f47370a.add(mo30427g);
        return false;
    }

    /* renamed from: d */
    public void m30510d() {
        ArrayList arrayList = this.f47451a;
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.remove(arrayList.size() - 1);
    }

    public C6819J0(List list) {
        this.f47451a = new ArrayList(list == null ? new ArrayList(0) : list);
    }
}

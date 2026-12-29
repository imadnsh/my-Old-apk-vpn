package p000;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: zu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14278zu0 extends AbstractC8140t0 {

    /* renamed from: h */
    public ArrayList f62101h;

    /* renamed from: i */
    public int f62102i;

    /* renamed from: j */
    public int f62103j;

    /* renamed from: k */
    public AtomicInteger f62104k;

    /* renamed from: l */
    public Throwable f62105l;

    /* renamed from: m */
    public Map f62106m;

    /* renamed from: n */
    public final /* synthetic */ C8694Au0 f62107n;

    public C14278zu0(C8694Au0 c8694Au0) {
        this.f62107n = c8694Au0;
        if (this.f62104k != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f62104k == null) {
                    this.f62104k = new AtomicInteger(0);
                    int size = this.f62107n.f642a.size();
                    this.f62103j = size;
                    this.f62102i = size;
                    this.f62101h = new ArrayList(size);
                    for (int i = 0; i < size; i++) {
                        InterfaceC0890NJ interfaceC0890NJ = (InterfaceC0890NJ) ((InterfaceC12024m32) this.f62107n.f642a.get(i)).get();
                        this.f62101h.add(interfaceC0890NJ);
                        AbstractC8140t0 abstractC8140t0 = (AbstractC8140t0) interfaceC0890NJ;
                        abstractC8140t0.m34538k(new C14116yu0(this, i), C1257St.f14184a);
                        if (!abstractC8140t0.mo4920a()) {
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: m */
    public static void m36395m(C14278zu0 c14278zu0, int i, InterfaceC0890NJ interfaceC0890NJ) {
        InterfaceC0890NJ m36396n;
        Throwable th;
        synchronized (c14278zu0) {
            m36396n = interfaceC0890NJ == c14278zu0.m36398p() ? null : interfaceC0890NJ == c14278zu0.m36397o(i) ? c14278zu0.m36396n(i) : interfaceC0890NJ;
        }
        if (m36396n != null) {
            m36396n.close();
        }
        if (i == 0) {
            AbstractC8140t0 abstractC8140t0 = (AbstractC8140t0) interfaceC0890NJ;
            c14278zu0.f62105l = abstractC8140t0.m34530c();
            c14278zu0.f62106m = abstractC8140t0.f57492a;
        }
        if (c14278zu0.f62104k.incrementAndGet() != c14278zu0.f62103j || (th = c14278zu0.f62105l) == null) {
            return;
        }
        c14278zu0.m34535h(th, c14278zu0.f62106m);
    }

    @Override // p000.AbstractC8140t0, p000.InterfaceC0890NJ
    /* renamed from: a */
    public final synchronized boolean mo4920a() {
        boolean z;
        InterfaceC0890NJ m36398p = m36398p();
        if (m36398p != null) {
            z = m36398p.mo4920a();
        }
        return z;
    }

    @Override // p000.AbstractC8140t0, p000.InterfaceC0890NJ
    public final boolean close() {
        synchronized (this) {
            try {
                if (!super.close()) {
                    return false;
                }
                ArrayList arrayList = this.f62101h;
                this.f62101h = null;
                if (arrayList == null) {
                    return true;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    InterfaceC0890NJ interfaceC0890NJ = (InterfaceC0890NJ) arrayList.get(i);
                    if (interfaceC0890NJ != null) {
                        interfaceC0890NJ.close();
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC8140t0, p000.InterfaceC0890NJ
    public final synchronized Object getResult() {
        InterfaceC0890NJ m36398p;
        m36398p = m36398p();
        return m36398p != null ? m36398p.getResult() : null;
    }

    /* renamed from: n */
    public final synchronized InterfaceC0890NJ m36396n(int i) {
        InterfaceC0890NJ interfaceC0890NJ;
        ArrayList arrayList = this.f62101h;
        interfaceC0890NJ = null;
        if (arrayList != null && i < arrayList.size()) {
            interfaceC0890NJ = (InterfaceC0890NJ) this.f62101h.set(i, null);
        }
        return interfaceC0890NJ;
    }

    /* renamed from: o */
    public final synchronized InterfaceC0890NJ m36397o(int i) {
        ArrayList arrayList;
        arrayList = this.f62101h;
        return (arrayList == null || i >= arrayList.size()) ? null : (InterfaceC0890NJ) this.f62101h.get(i);
    }

    /* renamed from: p */
    public final synchronized InterfaceC0890NJ m36398p() {
        return m36397o(this.f62102i);
    }
}

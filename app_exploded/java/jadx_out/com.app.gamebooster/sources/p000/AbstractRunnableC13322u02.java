package p000;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: u02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractRunnableC13322u02 implements Runnable {

    /* renamed from: a */
    public final AtomicInteger f58145a;

    /* renamed from: b */
    public final AbstractC7491jm f58146b;

    /* renamed from: c */
    public final InterfaceC14111ys1 f58147c;

    /* renamed from: d */
    public final InterfaceC13623vs1 f58148d;

    /* renamed from: e */
    public final String f58149e;

    public AbstractRunnableC13322u02(AbstractC7491jm abstractC7491jm, InterfaceC14111ys1 interfaceC14111ys1, InterfaceC13623vs1 interfaceC13623vs1, String str) {
        AbstractC10379bz0.m10865q(abstractC7491jm, "consumer");
        AbstractC10379bz0.m10865q(interfaceC14111ys1, "producerListener");
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "producerContext");
        AbstractC10379bz0.m10865q(str, "producerName");
        this.f58145a = new AtomicInteger(0);
        this.f58146b = abstractC7491jm;
        this.f58147c = interfaceC14111ys1;
        this.f58148d = interfaceC13623vs1;
        this.f58149e = str;
        interfaceC14111ys1.mo3617k(interfaceC13623vs1, str);
    }

    /* renamed from: a */
    public final void m34833a() {
        if (this.f58145a.compareAndSet(0, 2)) {
            mo1885e();
        }
    }

    /* renamed from: b */
    public abstract void mo1882b(Object obj);

    /* renamed from: c */
    public Map mo1883c(Object obj) {
        return null;
    }

    /* renamed from: d */
    public abstract Object mo1884d();

    /* renamed from: e */
    public void mo1885e() {
        InterfaceC14111ys1 interfaceC14111ys1 = this.f58147c;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f58148d;
        String str = this.f58149e;
        interfaceC14111ys1.mo3616j(interfaceC13623vs1, str);
        interfaceC14111ys1.mo3612f(interfaceC13623vs1, str);
        this.f58146b.m31766c();
    }

    /* renamed from: f */
    public void mo1886f(Exception exc) {
        InterfaceC14111ys1 interfaceC14111ys1 = this.f58147c;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f58148d;
        String str = this.f58149e;
        interfaceC14111ys1.mo3616j(interfaceC13623vs1, str);
        interfaceC14111ys1.mo3614h(interfaceC13623vs1, str, exc, null);
        this.f58146b.m31767e(exc);
    }

    /* renamed from: g */
    public void mo1887g(Object obj) {
        InterfaceC14111ys1 interfaceC14111ys1 = this.f58147c;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f58148d;
        String str = this.f58149e;
        interfaceC14111ys1.mo3607a(interfaceC13623vs1, str, interfaceC14111ys1.mo3616j(interfaceC13623vs1, str) ? mo1883c(obj) : null);
        this.f58146b.m31768g(1, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = this.f58145a;
        if (atomicInteger.compareAndSet(0, 1)) {
            try {
                Object mo1884d = mo1884d();
                atomicInteger.set(3);
                try {
                    mo1887g(mo1884d);
                } finally {
                    mo1882b(mo1884d);
                }
            } catch (Exception e) {
                atomicInteger.set(4);
                mo1886f(e);
            }
        }
    }
}

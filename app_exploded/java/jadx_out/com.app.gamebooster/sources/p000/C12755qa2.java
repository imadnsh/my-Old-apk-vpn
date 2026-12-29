package p000;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* renamed from: qa2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12755qa2 implements InterfaceC13460us1 {

    /* renamed from: a */
    public final EH1 f55673a;

    /* renamed from: b */
    public int f55674b;

    /* renamed from: c */
    public final ConcurrentLinkedQueue f55675c;

    /* renamed from: d */
    public final Executor f55676d;

    public C12755qa2(Executor executor, EH1 eh1) {
        executor.getClass();
        this.f55676d = executor;
        this.f55673a = eh1;
        this.f55675c = new ConcurrentLinkedQueue();
        this.f55674b = 0;
    }

    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        boolean z;
        ((C0249Dm) interfaceC13623vs1).f2889c.mo3617k(interfaceC13623vs1, "ThrottlingProducer");
        synchronized (this) {
            try {
                int i = this.f55674b;
                z = true;
                if (i >= 5) {
                    this.f55675c.add(Pair.create(abstractC7491jm, interfaceC13623vs1));
                } else {
                    this.f55674b = i + 1;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        ((C0249Dm) interfaceC13623vs1).f2889c.mo3607a(interfaceC13623vs1, "ThrottlingProducer", null);
        this.f55673a.mo1850b(new C12592pa2(this, abstractC7491jm), interfaceC13623vs1);
    }
}

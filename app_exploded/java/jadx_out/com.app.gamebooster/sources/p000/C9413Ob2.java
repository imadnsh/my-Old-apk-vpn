package p000;

import androidx.glance.session.TimeoutCancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* renamed from: Ob2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9413Ob2 implements InterfaceC1218SG {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC1218SG f10986a;

    /* renamed from: b */
    public final AtomicReference f10987b = new AtomicReference(null);

    /* renamed from: c */
    public final /* synthetic */ C12732qP1 f10988c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC1218SG f10989d;

    /* renamed from: e */
    public final /* synthetic */ Function2 f10990e;

    /* renamed from: f */
    public final /* synthetic */ AtomicReference f10991f;

    public C9413Ob2(InterfaceC1218SG interfaceC1218SG, C12732qP1 c12732qP1, InterfaceC1218SG interfaceC1218SG2, Function2 function2, AtomicReference atomicReference) {
        this.f10988c = c12732qP1;
        this.f10989d = interfaceC1218SG2;
        this.f10990e = function2;
        this.f10991f = atomicReference;
        this.f10986a = interfaceC1218SG;
    }

    /* renamed from: a */
    public final long m5281a() {
        Long l = (Long) this.f10987b.get();
        if (l == null) {
            C1624YX c1624yx = C1691ZX.f19391b;
            return C1691ZX.f19392c;
        }
        long longValue = l.longValue();
        this.f10988c.getClass();
        long currentTimeMillis = longValue - System.currentTimeMillis();
        C1624YX c1624yx2 = C1691ZX.f19391b;
        return Y51.m8414U(currentTimeMillis, EnumC6439dY.f43421d);
    }

    /* renamed from: b */
    public final void m5282b(long j) {
        if (C1691ZX.m9000f(j) <= 0) {
            AbstractC1676ZI.m8932k(this.f10989d, new TimeoutCancellationException("Timed out immediately", this.f10990e.hashCode()));
            return;
        }
        if (C1691ZX.m8998d(m5281a(), j) < 0) {
            return;
        }
        this.f10988c.getClass();
        this.f10987b.set(Long.valueOf(C1691ZX.m9000f(j) + System.currentTimeMillis()));
        Function2 function2 = this.f10990e;
        C12732qP1 c12732qP1 = this.f10988c;
        InterfaceC1218SG interfaceC1218SG = this.f10989d;
        ZA0 za0 = (ZA0) this.f10991f.getAndSet(AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C9359Nb2(this, c12732qP1, interfaceC1218SG, function2, null), 3));
        if (za0 != null) {
            za0.mo8854c(null);
        }
    }

    @Override // p000.InterfaceC1218SG
    public final InterfaceC0481HG getCoroutineContext() {
        return this.f10986a.getCoroutineContext();
    }
}

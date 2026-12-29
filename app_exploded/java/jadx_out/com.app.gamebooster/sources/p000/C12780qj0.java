package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* renamed from: qj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12780qj0 extends AbstractC0685KG implements InterfaceC0160CQ {

    /* renamed from: b */
    public final Handler f55727b;

    /* renamed from: c */
    public final String f55728c;

    /* renamed from: d */
    public final boolean f55729d;

    /* renamed from: e */
    public final C12780qj0 f55730e;

    public C12780qj0(Handler handler, String str, boolean z) {
        this.f55727b = handler;
        this.f55728c = str;
        this.f55729d = z;
        this.f55730e = z ? this : new C12780qj0(handler, str, true);
    }

    @Override // p000.InterfaceC0160CQ
    /* renamed from: M */
    public final InterfaceC1167RU mo1180M(long j, final Runnable runnable, InterfaceC0481HG interfaceC0481HG) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f55727b.postDelayed(runnable, j)) {
            return new InterfaceC1167RU() { // from class: pj0
                @Override // p000.InterfaceC1167RU
                public final void dispose() {
                    C12780qj0.this.f55727b.removeCallbacks(runnable);
                }
            };
        }
        m33671k0(interfaceC0481HG, runnable);
        return C13022s91.f56737a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12780qj0)) {
            return false;
        }
        C12780qj0 c12780qj0 = (C12780qj0) obj;
        return c12780qj0.f55727b == this.f55727b && c12780qj0.f55729d == this.f55729d;
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: g0 */
    public final void mo3536g0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        if (this.f55727b.post(runnable)) {
            return;
        }
        m33671k0(interfaceC0481HG, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f55727b) ^ (this.f55729d ? 1231 : 1237);
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: i0 */
    public final boolean mo4093i0(InterfaceC0481HG interfaceC0481HG) {
        return (this.f55729d && AbstractC10379bz0.m10859k(Looper.myLooper(), this.f55727b.getLooper())) ? false : true;
    }

    /* renamed from: k0 */
    public final void m33671k0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        AbstractC13426uh0.m34967j(interfaceC0481HG, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        ExecutorC0554IO.f6345b.mo3536g0(interfaceC0481HG, runnable);
    }

    @Override // p000.InterfaceC0160CQ
    /* renamed from: p */
    public final void mo1181p(long j, C7770nu c7770nu) {
        RunnableC1614YN runnableC1614YN = new RunnableC1614YN(10, c7770nu, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f55727b.postDelayed(runnableC1614YN, j)) {
            c7770nu.m32865v(new C1201S(12, this, runnableC1614YN));
        } else {
            m33671k0(c7770nu.f53604e, runnableC1614YN);
        }
    }

    @Override // p000.AbstractC0685KG
    public final String toString() {
        C12780qj0 c12780qj0;
        String str;
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        C12780qj0 c12780qj02 = AbstractC11925lV0.f51611a;
        if (this == c12780qj02) {
            str = "Dispatchers.Main";
        } else {
            try {
                c12780qj0 = c12780qj02.f55730e;
            } catch (UnsupportedOperationException unused) {
                c12780qj0 = null;
            }
            str = this == c12780qj0 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.f55728c;
        if (str2 == null) {
            str2 = this.f55727b.toString();
        }
        return this.f55729d ? AbstractC0804Lz.m4593j(str2, ".immediate") : str2;
    }

    public C12780qj0(Handler handler) {
        this(handler, null, false);
    }
}

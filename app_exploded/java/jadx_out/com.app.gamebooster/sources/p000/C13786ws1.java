package p000;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobCancellationException;

/* renamed from: ws1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13786ws1 extends AbstractC7931q0 implements InterfaceC14273zs1, InterfaceC8203tv {

    /* renamed from: d */
    public final C7496jr f59996d;

    public C13786ws1(InterfaceC0481HG interfaceC0481HG, C7496jr c7496jr) {
        super(interfaceC0481HG, true);
        this.f59996d = c7496jr;
    }

    @Override // p000.InterfaceC11264hQ1
    /* renamed from: b */
    public final Object mo30058b(InterfaceC8489yF interfaceC8489yF, Object obj) {
        return this.f59996d.mo30058b(interfaceC8489yF, obj);
    }

    @Override // p000.C12209nB0, p000.ZA0
    /* renamed from: c */
    public final void mo8854c(CancellationException cancellationException) {
        if (mo8853Q()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(mo32637w(), null, this);
        }
        mo32635u(cancellationException);
    }

    @Override // p000.AD1
    /* renamed from: d */
    public final Object mo129d(InterfaceC8489yF interfaceC8489yF) {
        return this.f59996d.mo129d(interfaceC8489yF);
    }

    @Override // p000.AbstractC7931q0
    /* renamed from: g0 */
    public final void mo33461g0(boolean z, Throwable th) {
        if (this.f59996d.m31799i(false, th) || z) {
            return;
        }
        AbstractC1609YI.m8535q(this.f55247c, th);
    }

    @Override // p000.AbstractC7931q0
    /* renamed from: h0 */
    public final void mo33462h0(Object obj) {
        this.f59996d.m31798h(null);
    }

    @Override // p000.AD1
    public final C6523er iterator() {
        C7496jr c7496jr = this.f59996d;
        c7496jr.getClass();
        return new C6523er(c7496jr);
    }

    /* renamed from: j0 */
    public final boolean m35514j0(Throwable th) {
        return this.f59996d.m31799i(false, th);
    }

    @Override // p000.InterfaceC11264hQ1
    /* renamed from: k */
    public final void mo30059k(Function1 function1) {
        this.f59996d.mo30059k(function1);
    }

    @Override // p000.InterfaceC11264hQ1
    /* renamed from: l */
    public final Object mo30060l(Object obj) {
        return this.f59996d.mo30060l(obj);
    }

    @Override // p000.AD1
    /* renamed from: m */
    public final Object mo130m(P32 p32) {
        C7496jr c7496jr = this.f59996d;
        c7496jr.getClass();
        Object m31782D = C7496jr.m31782D(c7496jr, p32);
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m31782D;
    }

    @Override // p000.AD1
    /* renamed from: n */
    public final Object mo131n() {
        return this.f59996d.mo131n();
    }

    @Override // p000.C12209nB0
    /* renamed from: u */
    public final void mo32635u(CancellationException cancellationException) {
        this.f59996d.m31799i(true, cancellationException);
        m32634t(cancellationException);
    }
}

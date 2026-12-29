package p000;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.DispatchException;

/* renamed from: q0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7931q0 extends C12209nB0 implements InterfaceC8489yF, InterfaceC1218SG {

    /* renamed from: c */
    public final InterfaceC0481HG f55247c;

    public AbstractC7931q0(InterfaceC0481HG interfaceC0481HG, boolean z) {
        super(z);
        m32619O((ZA0) interfaceC0481HG.get(V81.f16067h));
        this.f55247c = interfaceC0481HG.plus(this);
    }

    @Override // p000.C12209nB0
    /* renamed from: N */
    public final void mo32618N(CompletionHandlerException completionHandlerException) {
        AbstractC1609YI.m8535q(this.f55247c, completionHandlerException);
    }

    @Override // p000.C12209nB0
    /* renamed from: Y */
    public final void mo32626Y(Object obj) {
        if (!(obj instanceof C1339UA)) {
            mo33462h0(obj);
            return;
        }
        C1339UA c1339ua = (C1339UA) obj;
        mo33461g0(C1339UA.f15265b.get(c1339ua) == 1, c1339ua.f15266a);
    }

    /* renamed from: g0 */
    public void mo33461g0(boolean z, Throwable th) {
    }

    @Override // p000.InterfaceC8489yF
    /* renamed from: getContext */
    public final InterfaceC0481HG get$context() {
        return this.f55247c;
    }

    @Override // p000.InterfaceC1218SG
    public final InterfaceC0481HG getCoroutineContext() {
        return this.f55247c;
    }

    /* renamed from: h0 */
    public void mo33462h0(Object obj) {
    }

    /* renamed from: i0 */
    public final void m33463i0(EnumC1408VG enumC1408VG, AbstractC7931q0 abstractC7931q0, Function2 function2) {
        Object invoke;
        int ordinal = enumC1408VG.ordinal();
        Ti2 ti2 = Ti2.f14964a;
        if (ordinal == 0) {
            try {
                AbstractC12602pe0.m33343R(AbstractC10369bv2.m10803y(AbstractC10369bv2.m10795q(abstractC7931q0, this, function2)), ti2);
                return;
            } finally {
                th = th;
                if (th instanceof DispatchException) {
                    th = ((DispatchException) th).f51160a;
                }
                resumeWith(AbstractC13426uh0.m34972o(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                AbstractC10379bz0.m10865q(function2, "<this>");
                AbstractC10369bv2.m10803y(AbstractC10369bv2.m10795q(abstractC7931q0, this, function2)).resumeWith(ti2);
                return;
            }
            if (ordinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            try {
                InterfaceC0481HG interfaceC0481HG = this.f55247c;
                Object m3118V = AbstractC0492HP.m3118V(interfaceC0481HG, null);
                try {
                    if (function2 instanceof AbstractC7556km) {
                        Cg2.m1340p(2, function2);
                        invoke = function2.invoke(abstractC7931q0, this);
                    } else {
                        invoke = AbstractC10369bv2.m10778Q(function2, abstractC7931q0, this);
                    }
                    AbstractC0492HP.m3111O(interfaceC0481HG, m3118V);
                    if (invoke != EnumC1281TG.f14601a) {
                        resumeWith(invoke);
                    }
                } catch (Throwable th) {
                    AbstractC0492HP.m3111O(interfaceC0481HG, m3118V);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        Throwable m31478a = C11574jI1.m31478a(obj);
        if (m31478a != null) {
            obj = new C1339UA(false, m31478a);
        }
        Object m32624U = m32624U(obj);
        if (m32624U == AbstractC0677K8.f7678g) {
            return;
        }
        mo1892r(m32624U);
    }

    @Override // p000.C12209nB0
    /* renamed from: w */
    public final String mo32637w() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}

package p000;

import com.safedk.android.internal.SafeDKWebAppInterface;
import kotlin.jvm.functions.Function1;

/* renamed from: eT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6498eT extends P32 implements Function1 {

    /* renamed from: f */
    public int f44101f;

    /* renamed from: g */
    public final /* synthetic */ C6566fT f44102g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6498eT(C6566fT c6566fT, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f44102g = c6566fT;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C6498eT(this.f44102g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C6498eT) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f44101f;
        C6566fT c6566fT = this.f44102g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC9114Io0 interfaceC9114Io0 = c6566fT.f44983c;
            this.f44101f = 1;
            obj = ((C8967Fv1) interfaceC9114Io0).m2459a(this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        C9021Gv1 c9021Gv1 = (C9021Gv1) obj;
        boolean mo961j = c6566fT.f44984d.mo961j();
        InterfaceC11491ip0 interfaceC11491ip0 = c6566fT.f44985e;
        String str = c9021Gv1.f5357a;
        K22 k22 = mo961j ? c9021Gv1.f5358b : K22.NO_PERMISSION;
        C13654w22 c13654w22 = (C13654w22) interfaceC11491ip0;
        AbstractC10379bz0.m10865q(k22, "pushTokenStatus");
        InterfaceC11002fp0 m33467a = c13654w22.f59488e.m33467a();
        if (m33467a instanceof Ri2) {
            L22 l22 = L22.PUSH;
            if (str == null) {
                str = "";
            }
            c13654w22.m35305a(l22, str, k22);
        } else {
            AbstractC10379bz0.m10863o(m33467a, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
            C13817x22 c13817x22 = ((AbstractC11369i22) m33467a).f46786a;
            if (str != null) {
                Q01.m5820J(c13817x22, SafeDKWebAppInterface.f40850j, str, 12);
            }
            boolean z = str == null && k22.m3953c();
            boolean z2 = c13817x22.getStatus() == K22.SUBSCRIBED && c13817x22.getAddress().length() > 0;
            if (z && z2) {
                PS0.m5640g("SubscriptionManager: ignoring transient push token status " + k22 + " (" + k22.m3952b() + ").", null);
            } else {
                c13817x22.m35645S(k22);
            }
        }
        return Ti2.f14964a;
    }
}

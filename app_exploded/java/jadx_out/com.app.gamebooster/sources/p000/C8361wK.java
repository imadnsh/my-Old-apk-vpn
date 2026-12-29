package p000;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* renamed from: wK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8361wK extends P32 implements Function2 {

    /* renamed from: f */
    public int f59642f;

    /* renamed from: g */
    public /* synthetic */ Object f59643g;

    /* renamed from: h */
    public final /* synthetic */ C0022AK f59644h;

    /* renamed from: i */
    public final /* synthetic */ Function2 f59645i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8361wK(C0022AK c0022ak, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59644h = c0022ak;
        this.f59645i = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8361wK c8361wK = new C8361wK(this.f59644h, this.f59645i, interfaceC8489yF);
        c8361wK.f59643g = obj;
        return c8361wK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8361wK) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f59642f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f59643g;
        C1079QA m1075a = C90.m1075a();
        C0022AK c0022ak = this.f59644h;
        UZ0 uz0 = new UZ0(this.f59645i, m1075a, c0022ak.f162h.m5907v(), interfaceC1218SG.getCoroutineContext());
        RQ1 rq1 = c0022ak.f166l;
        Object mo30060l = ((C7496jr) rq1.f13111c).mo30060l(uz0);
        if (mo30060l instanceof C0800Lv) {
            Throwable m5060a = C0930Nv.m5060a(mo30060l);
            if (m5060a == null) {
                throw new ClosedSendChannelException("Channel was closed normally");
            }
            throw m5060a;
        }
        if (mo30060l instanceof C0864Mv) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) ((Q71) rq1.f13112d).f12243a).getAndIncrement() == 0) {
            AbstractC13263th0.m34687G((InterfaceC1218SG) rq1.f13109a, null, null, new C10293bU1(rq1, null), 3);
        }
        this.f59642f = 1;
        Object m32633s = m1075a.m32633s(this);
        return m32633s == enumC1281TG ? enumC1281TG : m32633s;
    }
}

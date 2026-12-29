package p000;

import androidx.glance.session.TimeoutCancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: Nb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9359Nb2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f10279f;

    /* renamed from: g */
    public final /* synthetic */ C9413Ob2 f10280g;

    /* renamed from: h */
    public final /* synthetic */ C12732qP1 f10281h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC1218SG f10282i;

    /* renamed from: j */
    public final /* synthetic */ Function2 f10283j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9359Nb2(C9413Ob2 c9413Ob2, C12732qP1 c12732qP1, InterfaceC1218SG interfaceC1218SG, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10280g = c9413Ob2;
        this.f10281h = c12732qP1;
        this.f10282i = interfaceC1218SG;
        this.f10283j = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9359Nb2(this.f10280g, this.f10281h, this.f10282i, this.f10283j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9359Nb2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3 = EnumC1281TG.f14601a;
        int i = this.f10279f;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        do {
            C9413Ob2 c9413Ob2 = this.f10280g;
            Object obj4 = c9413Ob2.f10987b.get();
            AbstractC10379bz0.m10862n(obj4);
            long longValue = ((Number) obj4).longValue();
            this.f10281h.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            obj2 = Ti2.f14964a;
            if (longValue <= currentTimeMillis) {
                AbstractC1676ZI.m8932k(this.f10282i, new TimeoutCancellationException("Timed out of executing block.", this.f10283j.hashCode()));
                return obj2;
            }
            long m5281a = c9413Ob2.m5281a();
            this.f10279f = 1;
            Object m2152Y = FB1.m2152Y(FB1.m2137I0(m5281a), this);
            if (m2152Y == EnumC1281TG.f14601a) {
                obj2 = m2152Y;
            }
        } while (obj2 != obj3);
        return obj3;
    }
}

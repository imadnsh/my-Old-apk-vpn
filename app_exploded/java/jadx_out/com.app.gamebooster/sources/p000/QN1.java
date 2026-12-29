package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QN1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f12427f;

    /* renamed from: g */
    public /* synthetic */ Object f12428g;

    /* renamed from: h */
    public final /* synthetic */ C11912lO1 f12429h;

    /* renamed from: i */
    public final /* synthetic */ long f12430i;

    /* renamed from: j */
    public final /* synthetic */ VE1 f12431j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QN1(C11912lO1 c11912lO1, long j, VE1 ve1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12429h = c11912lO1;
        this.f12430i = j;
        this.f12431j = ve1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        QN1 qn1 = new QN1(this.f12429h, this.f12430i, this.f12431j, interfaceC8489yF);
        qn1.f12428g = obj;
        return qn1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QN1) create((C11423iO1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f12427f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C11423iO1 c11423iO1 = (C11423iO1) this.f12428g;
            long j = this.f12430i;
            C11912lO1 c11912lO1 = this.f12429h;
            float m32208g = c11912lO1.m32208g(j);
            C1962bb c1962bb = new C1962bb(this.f12431j, c11912lO1, c11423iO1, 4);
            this.f12427f = 1;
            if (AbstractC6490eM.m29063g(m32208g, null, c1962bb, this, 12) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}

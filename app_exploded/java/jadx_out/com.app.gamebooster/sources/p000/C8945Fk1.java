package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Fk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8945Fk1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f4496f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC9917Xk1 f4497g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8945Fk1(AbstractC9917Xk1 abstractC9917Xk1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4497g = abstractC9917Xk1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8945Fk1(this.f4497g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8945Fk1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f4496f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f4496f = 1;
        float f = AbstractC10025Zk1.f19555a;
        AbstractC9917Xk1 abstractC9917Xk1 = this.f4497g;
        if (((C9271Ll1) abstractC9917Xk1.f17952d.f49898c).m4510h() - 1 < 0 || (obj2 = AbstractC9917Xk1.m8249g(abstractC9917Xk1, ((C9271Ll1) abstractC9917Xk1.f17952d.f49898c).m4510h() - 1, null, this, 6)) != enumC1281TG) {
            obj2 = ti2;
        }
        return obj2 == enumC1281TG ? enumC1281TG : ti2;
    }
}

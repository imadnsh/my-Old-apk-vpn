package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: kO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11749kO1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f50799f;

    /* renamed from: g */
    public /* synthetic */ Object f50800g;

    /* renamed from: h */
    public final /* synthetic */ C11912lO1 f50801h;

    /* renamed from: i */
    public final /* synthetic */ Function2 f50802i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11749kO1(C11912lO1 c11912lO1, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f50801h = c11912lO1;
        this.f50802i = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11749kO1 c11749kO1 = new C11749kO1(this.f50801h, this.f50802i, interfaceC8489yF);
        c11749kO1.f50800g = obj;
        return c11749kO1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11749kO1) create((FN1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f50799f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            FN1 fn1 = (FN1) this.f50800g;
            C11912lO1 c11912lO1 = this.f50801h;
            c11912lO1.f51547k = fn1;
            C11423iO1 c11423iO1 = c11912lO1.f51548l;
            this.f50799f = 1;
            if (this.f50802i.invoke(c11423iO1, this) == enumC1281TG) {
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

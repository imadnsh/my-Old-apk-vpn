package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: fa2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10959fa2 extends P32 implements Function1 {

    /* renamed from: f */
    public int f45059f;

    /* renamed from: g */
    public final /* synthetic */ Function1 f45060g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10959fa2(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f45060g = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10959fa2(this.f45060g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10959fa2) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45059f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C0027AP c0027ap = AbstractC0624JU.f7176a;
                C12780qj0 c12780qj0 = AbstractC11925lV0.f51611a;
                C10796ea2 c10796ea2 = new C10796ea2(this.f45060g, null);
                this.f45059f = 1;
                if (AbstractC13263th0.m34711c0(c12780qj0, c10796ea2, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
        } catch (Exception e) {
            PS0.m5635b("Exception in suspendifyOnMain", e);
        }
        return Ti2.f14964a;
    }
}

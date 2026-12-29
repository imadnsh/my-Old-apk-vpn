package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: ka2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11774ka2 extends P32 implements Function1 {

    /* renamed from: f */
    public int f50997f;

    /* renamed from: g */
    public final /* synthetic */ Function1 f50998g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC13254te0 f50999h;

    /* renamed from: i */
    public final /* synthetic */ Function1 f51000i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11774ka2(Function1 function1, InterfaceC13254te0 interfaceC13254te0, Function1 function12, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f50998g = function1;
        this.f50999h = interfaceC13254te0;
        this.f51000i = function12;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C11774ka2(this.f50998g, this.f50999h, this.f51000i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C11774ka2) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f50997f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                Function1 function1 = this.f50998g;
                this.f50997f = 1;
                if (function1.invoke(this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            InterfaceC13254te0 interfaceC13254te0 = this.f50999h;
            if (interfaceC13254te0 != null) {
                interfaceC13254te0.invoke();
            }
        } catch (Exception e) {
            PS0.m5635b("Exception in suspendifyWithErrorHandling", e);
            Function1 function12 = this.f51000i;
            if (function12 != null) {
                function12.invoke(e);
            }
        }
        return Ti2.f14964a;
    }
}

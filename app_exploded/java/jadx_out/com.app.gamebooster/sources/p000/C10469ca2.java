package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: ca2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10469ca2 extends P32 implements Function1 {

    /* renamed from: f */
    public int f22614f;

    /* renamed from: g */
    public final /* synthetic */ Function1 f22615g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10469ca2(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f22615g = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10469ca2(this.f22615g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10469ca2) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f22614f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                Function1 function1 = this.f22615g;
                this.f22614f = 1;
                if (function1.invoke(this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
        } catch (Exception e) {
            PS0.m5635b("Exception in launchOnIO", e);
        }
        return Ti2.f14964a;
    }
}

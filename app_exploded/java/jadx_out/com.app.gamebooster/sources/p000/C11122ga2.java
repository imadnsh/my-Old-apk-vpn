package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: ga2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11122ga2 extends P32 implements Function1 {

    /* renamed from: f */
    public int f45672f;

    /* renamed from: g */
    public final /* synthetic */ Function1 f45673g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11122ga2(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f45673g = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C11122ga2(this.f45673g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C11122ga2) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45672f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                Function1 function1 = this.f45673g;
                this.f45672f = 1;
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
            PS0.m5635b("Exception in suspendifyOnSerialIO", e);
        }
        return Ti2.f14964a;
    }
}

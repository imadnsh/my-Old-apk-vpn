package p000;

import kotlin.jvm.functions.Function1;
import p000.C9532Qh0;

/* renamed from: Rh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9586Rh0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f13291f;

    /* renamed from: g */
    public final /* synthetic */ C9532Qh0.C1116b f13292g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9586Rh0(C9532Qh0.C1116b c1116b, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f13292g = c1116b;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9586Rh0(this.f13292g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9586Rh0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f13291f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C9532Qh0 c9532Qh0 = this.f13292g.f12609a;
            this.f13291f = 1;
            if (c9532Qh0.m6085b(this) == enumC1281TG) {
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

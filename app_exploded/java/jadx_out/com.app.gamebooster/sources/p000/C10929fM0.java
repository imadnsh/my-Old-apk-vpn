package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: fM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10929fM0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f44910f;

    /* renamed from: g */
    public final /* synthetic */ C11092gM0 f44911g;

    /* renamed from: h */
    public final /* synthetic */ int f44912h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10929fM0(C11092gM0 c11092gM0, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f44911g = c11092gM0;
        this.f44912h = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10929fM0(this.f44911g, this.f44912h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10929fM0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f44910f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            ZL0 zl0 = this.f44911g.f45553b;
            this.f44910f = 1;
            if (zl0.mo1871f(this.f44912h, this) == enumC1281TG) {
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

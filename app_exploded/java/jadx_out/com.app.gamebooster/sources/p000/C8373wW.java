package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: wW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8373wW extends P32 implements Function2 {

    /* renamed from: f */
    public int f59760f;

    /* renamed from: g */
    public /* synthetic */ Object f59761g;

    /* renamed from: h */
    public final /* synthetic */ C7614lW f59762h;

    /* renamed from: i */
    public final /* synthetic */ C8575zW f59763i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8373wW(C7614lW c7614lW, C8575zW c8575zW, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59762h = c7614lW;
        this.f59763i = c8575zW;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8373wW c8373wW = new C8373wW(this.f59762h, this.f59763i, interfaceC8489yF);
        c8373wW.f59761g = obj;
        return c8373wW;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8373wW) create((C10134aW1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f59760f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C1201S c1201s = new C1201S(7, (C10134aW1) this.f59761g, this.f59763i);
            this.f59760f = 1;
            if (this.f59762h.invoke(c1201s, this) == enumC1281TG) {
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

package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: xK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8430xK extends P32 implements Function2 {

    /* renamed from: f */
    public int f60276f;

    /* renamed from: g */
    public /* synthetic */ Object f60277g;

    /* renamed from: h */
    public final /* synthetic */ C0022AK f60278h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8430xK(C0022AK c0022ak, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f60278h = c0022ak;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8430xK c8430xK = new C8430xK(this.f60278h, interfaceC8489yF);
        c8430xK.f60277g = obj;
        return c8430xK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8430xK) create((UZ0) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f60276f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            UZ0 uz0 = (UZ0) this.f60277g;
            this.f60276f = 1;
            if (C0022AK.m138c(this.f60278h, uz0, this) == enumC1281TG) {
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

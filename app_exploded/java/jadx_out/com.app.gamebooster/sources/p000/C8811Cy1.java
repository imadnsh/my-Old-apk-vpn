package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Cy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8811Cy1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f2337f;

    /* renamed from: g */
    public final /* synthetic */ C9513Py1 f2338g;

    /* renamed from: h */
    public final /* synthetic */ String f2339h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8811Cy1(C9513Py1 c9513Py1, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2338g = c9513Py1;
        this.f2339h = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8811Cy1(this.f2338g, this.f2339h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8811Cy1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f2337f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f2337f = 1;
            if (C9513Py1.m5787a(this.f2338g, this.f2339h, true, this) == enumC1281TG) {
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

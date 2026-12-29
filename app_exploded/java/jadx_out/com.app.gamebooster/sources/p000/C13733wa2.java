package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: wa2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13733wa2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f59793f;

    /* renamed from: g */
    public final /* synthetic */ C14220za2 f59794g;

    /* renamed from: h */
    public final /* synthetic */ float f59795h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13733wa2(C14220za2 c14220za2, float f, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59794g = c14220za2;
        this.f59795h = f;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13733wa2(this.f59794g, this.f59795h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13733wa2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f59793f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C14220za2 c14220za2 = this.f59794g;
            C0844Mb c0844Mb = c14220za2.f61887d;
            if (c0844Mb != null) {
                Float f = new Float(this.f59795h);
                InterfaceC6771id interfaceC6771id = c14220za2.f61886c ? AbstractC12519p42.f54559f : AbstractC12519p42.f54560g;
                this.f59793f = 1;
                obj = C0844Mb.m4753c(c0844Mb, f, interfaceC6771id, this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            }
            return Ti2.f14964a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        return Ti2.f14964a;
    }
}

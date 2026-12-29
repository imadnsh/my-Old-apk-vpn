package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: i02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11363i02 extends P32 implements Function2 {

    /* renamed from: f */
    public int f46762f;

    /* renamed from: g */
    public final /* synthetic */ C8112sc f46763g;

    /* renamed from: h */
    public final /* synthetic */ float f46764h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC6771id f46765i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11363i02(C8112sc c8112sc, float f, InterfaceC6771id interfaceC6771id, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46763g = c8112sc;
        this.f46764h = f;
        this.f46765i = interfaceC6771id;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11363i02(this.f46763g, this.f46764h, this.f46765i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11363i02) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46762f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C0844Mb c0844Mb = (C0844Mb) this.f46763g.f57089c;
            Float f = new Float(this.f46764h);
            this.f46762f = 1;
            if (C0844Mb.m4753c(c0844Mb, f, this.f46765i, this) == enumC1281TG) {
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

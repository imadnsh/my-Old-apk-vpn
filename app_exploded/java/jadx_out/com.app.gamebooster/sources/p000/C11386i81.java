package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: i81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11386i81 extends P32 implements Function2 {

    /* renamed from: f */
    public int f46927f;

    /* renamed from: g */
    public final /* synthetic */ T41 f46928g;

    /* renamed from: h */
    public final /* synthetic */ String f46929h;

    /* renamed from: i */
    public final /* synthetic */ boolean f46930i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11386i81(InterfaceC8489yF interfaceC8489yF, T41 t41, String str, boolean z) {
        super(2, interfaceC8489yF);
        this.f46928g = t41;
        this.f46929h = str;
        this.f46930i = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11386i81(interfaceC8489yF, this.f46928g, this.f46929h, this.f46930i);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11386i81) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46927f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f46927f = 1;
        Object m6912k = T41.m6912k(this.f46928g, this.f46929h, this.f46930i, this);
        return m6912k == enumC1281TG ? enumC1281TG : m6912k;
    }
}

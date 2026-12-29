package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: rS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12900rS0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f56157f;

    /* renamed from: g */
    public final /* synthetic */ C12410oS0 f56158g;

    /* renamed from: h */
    public final /* synthetic */ byte[] f56159h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12900rS0(C12410oS0 c12410oS0, byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f56158g = c12410oS0;
        this.f56159h = bArr;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C12900rS0(this.f56158g, this.f56159h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C12900rS0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f56157f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f56157f = 1;
        Enum m32994b = C12410oS0.m32994b(this.f56158g, this.f56159h, this);
        return m32994b == enumC1281TG ? enumC1281TG : m32994b;
    }
}

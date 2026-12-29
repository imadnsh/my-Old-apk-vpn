package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Fa1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8923Fa1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f4378f;

    /* renamed from: g */
    public final /* synthetic */ C13569va1 f4379g;

    /* renamed from: h */
    public final /* synthetic */ String f4380h;

    /* renamed from: i */
    public final /* synthetic */ String f4381i;

    /* renamed from: j */
    public final /* synthetic */ String f4382j;

    /* renamed from: k */
    public final /* synthetic */ EnumC11971lm0 f4383k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8923Fa1(C13569va1 c13569va1, String str, String str2, String str3, EnumC11971lm0 enumC11971lm0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f4379g = c13569va1;
        this.f4380h = str;
        this.f4381i = str2;
        this.f4382j = str3;
        this.f4383k = enumC11971lm0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C8923Fa1(this.f4379g, this.f4380h, this.f4381i, this.f4382j, this.f4383k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C8923Fa1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f4378f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f4378f = 1;
            if (C13569va1.m35147a(this.f4379g, this.f4380h, this.f4381i, this.f4382j, this.f4383k, this) == enumC1281TG) {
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

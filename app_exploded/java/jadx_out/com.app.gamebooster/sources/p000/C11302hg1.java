package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: hg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11302hg1 extends P32 implements Function2 {

    /* renamed from: f */
    public YE1 f46462f;

    /* renamed from: g */
    public int f46463g;

    /* renamed from: h */
    public final /* synthetic */ YE1 f46464h;

    /* renamed from: i */
    public final /* synthetic */ C9799Vf1 f46465i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11302hg1(YE1 ye1, C9799Vf1 c9799Vf1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46464h = ye1;
        this.f46465i = c9799Vf1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11302hg1(this.f46464h, this.f46465i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11302hg1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        YE1 ye1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46463g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Uq2 uq2 = this.f46465i.f16402i;
            YE1 ye12 = this.f46464h;
            this.f46462f = ye12;
            this.f46463g = 1;
            obj = uq2.f15767a.mo129d(this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
            ye1 = ye12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ye1 = this.f46462f;
            AbstractC13426uh0.m34954S(obj);
        }
        ye1.f18428a = obj;
        return Ti2.f14964a;
    }
}

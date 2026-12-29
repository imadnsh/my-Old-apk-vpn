package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: xv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13958xv1 extends P32 implements Function2 {

    /* renamed from: f */
    public YE1 f60746f;

    /* renamed from: g */
    public int f60747g;

    /* renamed from: h */
    public final /* synthetic */ YE1 f60748h;

    /* renamed from: i */
    public final /* synthetic */ C13632vv1 f60749i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13958xv1(YE1 ye1, C13632vv1 c13632vv1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f60748h = ye1;
        this.f60749i = c13632vv1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13958xv1(this.f60748h, this.f60749i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13958xv1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        YE1 ye1;
        String str;
        YE1 ye12;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f60747g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Uq2 uq2 = this.f60749i.f59409b;
            ye1 = this.f60748h;
            if (uq2 == null) {
                str = null;
                ye1.f18428a = str;
                return Ti2.f14964a;
            }
            this.f60746f = ye1;
            this.f60747g = 1;
            obj = uq2.f15767a.mo129d(this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
            ye12 = ye1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ye12 = this.f60746f;
            AbstractC13426uh0.m34954S(obj);
        }
        str = (String) obj;
        ye1 = ye12;
        ye1.f18428a = str;
        return Ti2.f14964a;
    }
}

package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ov1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12491ov1 extends P32 implements Function2 {

    /* renamed from: f */
    public YE1 f54409f;

    /* renamed from: g */
    public int f54410g;

    /* renamed from: h */
    public final /* synthetic */ YE1 f54411h;

    /* renamed from: i */
    public final /* synthetic */ C12654pv1 f54412i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12491ov1(YE1 ye1, C12654pv1 c12654pv1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f54411h = ye1;
        this.f54412i = c12654pv1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12491ov1(this.f54411h, this.f54412i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12491ov1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        YE1 ye1;
        String str;
        YE1 ye12;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f54410g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Uq2 uq2 = this.f54412i.f55184b;
            ye1 = this.f54411h;
            if (uq2 == null) {
                str = null;
                ye1.f18428a = str;
                return Ti2.f14964a;
            }
            this.f54409f = ye1;
            this.f54410g = 1;
            obj = uq2.f15767a.mo129d(this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
            ye12 = ye1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ye12 = this.f54409f;
            AbstractC13426uh0.m34954S(obj);
        }
        str = (String) obj;
        ye1 = ye12;
        ye1.f18428a = str;
        return Ti2.f14964a;
    }
}

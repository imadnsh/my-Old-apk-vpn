package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y72 extends P32 implements Function2 {

    /* renamed from: f */
    public V31 f18269f;

    /* renamed from: g */
    public int f18270g;

    /* renamed from: h */
    public final /* synthetic */ V31 f18271h;

    /* renamed from: i */
    public final /* synthetic */ boolean f18272i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC13004s31 f18273j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y72(V31 v31, boolean z, InterfaceC13004s31 interfaceC13004s31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f18271h = v31;
        this.f18272i = z;
        this.f18273j = interfaceC13004s31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new Y72(this.f18271h, this.f18272i, this.f18273j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Y72) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        V31 v31;
        V31 v312;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f18270g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            v31 = this.f18271h;
            C8959Fr1 c8959Fr1 = (C8959Fr1) v31.getValue();
            if (c8959Fr1 != null) {
                InterfaceC9618Rx0 c9013Gr1 = this.f18272i ? new C9013Gr1(c8959Fr1) : new C8905Er1(c8959Fr1);
                InterfaceC13004s31 interfaceC13004s31 = this.f18273j;
                if (interfaceC13004s31 != null) {
                    this.f18269f = v31;
                    this.f18270g = 1;
                    if (((C13167t31) interfaceC13004s31).m34549a(c9013Gr1, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                    v312 = v31;
                }
                v31.setValue(null);
            }
            return Ti2.f14964a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        v312 = this.f18269f;
        AbstractC13426uh0.m34954S(obj);
        v31 = v312;
        v31.setValue(null);
        return Ti2.f14964a;
    }
}

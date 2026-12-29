package p000;

import expo.modules.securestore.SecureStoreOptions;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MO1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f9313f;

    /* renamed from: g */
    public final /* synthetic */ SO1 f9314g;

    /* renamed from: h */
    public final /* synthetic */ String f9315h;

    /* renamed from: i */
    public final /* synthetic */ String f9316i;

    /* renamed from: j */
    public final /* synthetic */ SecureStoreOptions f9317j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MO1(SO1 so1, String str, String str2, SecureStoreOptions secureStoreOptions, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9314g = so1;
        this.f9315h = str;
        this.f9316i = str2;
        this.f9317j = secureStoreOptions;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new MO1(this.f9314g, this.f9315h, this.f9316i, this.f9317j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MO1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f9313f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f9313f = 1;
            if (this.f9314g.m6699o(this.f9315h, this.f9316i, this.f9317j, false, this) == enumC1281TG) {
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

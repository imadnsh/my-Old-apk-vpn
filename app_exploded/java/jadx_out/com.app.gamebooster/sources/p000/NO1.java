package p000;

import expo.modules.securestore.SecureStoreOptions;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NO1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f10111f;

    /* renamed from: g */
    public final /* synthetic */ SO1 f10112g;

    /* renamed from: h */
    public final /* synthetic */ String f10113h;

    /* renamed from: i */
    public final /* synthetic */ SecureStoreOptions f10114i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO1(SO1 so1, String str, SecureStoreOptions secureStoreOptions, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10112g = so1;
        this.f10113h = str;
        this.f10114i = secureStoreOptions;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new NO1(this.f10112g, this.f10113h, this.f10114i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NO1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f10111f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f10111f = 1;
        Object m6688d = SO1.m6688d(this.f10112g, this.f10113h, this.f10114i, this);
        return m6688d == enumC1281TG ? enumC1281TG : m6688d;
    }
}

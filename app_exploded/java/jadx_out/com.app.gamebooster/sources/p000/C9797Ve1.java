package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Ve1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9797Ve1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16387f;

    /* renamed from: g */
    public final /* synthetic */ C9149Je1 f16388g;

    /* renamed from: h */
    public final /* synthetic */ String f16389h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9797Ve1(C9149Je1 c9149Je1, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16388g = c9149Je1;
        this.f16389h = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9797Ve1(this.f16388g, this.f16389h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9797Ve1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC13142sv0 enumC13142sv0;
        C1079QA c1079qa;
        Object m3856c;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16387f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C9149Je1 c9149Je1 = this.f16388g;
            String str = this.f16389h;
            this.f16387f = 1;
            synchronized (c9149Je1.f7303r) {
                enumC13142sv0 = c9149Je1.f7287b;
                c1079qa = enumC13142sv0 == EnumC13142sv0.IN_PROGRESS ? c9149Je1.f7286a : null;
            }
            int i2 = AbstractC9041He1.f5920a[enumC13142sv0.ordinal()];
            if (i2 == 1) {
                throw new IllegalStateException(str != null ? AbstractC9327Mm1.m4803j('\'', "Must call 'initWithContext' before '", str) : "Must call 'initWithContext' before use");
            }
            if (i2 == 2) {
                AbstractC10379bz0.m10862n(c1079qa);
                m3856c = c9149Je1.m3856c(c1079qa, str, this);
                if (m3856c != enumC1281TG) {
                    m3856c = Ti2.f14964a;
                }
            } else {
                if (i2 == 3) {
                    IllegalStateException illegalStateException = c9149Je1.f7288c;
                    if (illegalStateException != null) {
                        throw illegalStateException;
                    }
                    throw new IllegalStateException("Initialization failed. Cannot proceed.");
                }
                m3856c = Ti2.f14964a;
            }
            if (m3856c == enumC1281TG) {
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

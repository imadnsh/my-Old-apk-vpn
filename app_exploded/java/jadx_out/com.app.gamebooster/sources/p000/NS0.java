package p000;

import io.sentry.android.core.AbstractC6925S;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NS0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f10139f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC11648jn0 f10140g;

    /* renamed from: h */
    public final /* synthetic */ EnumC10941fS0 f10141h;

    /* renamed from: i */
    public final /* synthetic */ String f10142i;

    /* renamed from: j */
    public final /* synthetic */ Throwable f10143j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NS0(InterfaceC11648jn0 interfaceC11648jn0, EnumC10941fS0 enumC10941fS0, String str, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10140g = interfaceC11648jn0;
        this.f10141h = enumC10941fS0;
        this.f10142i = str;
        this.f10143j = th;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new NS0(this.f10140g, this.f10141h, this.f10142i, this.f10143j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NS0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f10139f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C11267hS0 c11267hS0 = C11267hS0.f46301a;
                InterfaceC11648jn0 interfaceC11648jn0 = this.f10140g;
                String name = this.f10141h.name();
                String str = this.f10142i;
                Throwable th = this.f10143j;
                String name2 = th != null ? th.getClass().getName() : null;
                String message = th != null ? th.getMessage() : null;
                String m1082d0 = th != null ? C90.m1082d0(th) : null;
                this.f10139f = 1;
                c11267hS0.getClass();
                if (C11267hS0.m30064a(interfaceC11648jn0, name, str, name2, message, m1082d0, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
        } catch (Throwable th2) {
            AbstractC6925S.m30752i("OneSignal", "Failed to log to logger module: " + th2.getMessage(), th2);
        }
        return Ti2.f14964a;
    }
}

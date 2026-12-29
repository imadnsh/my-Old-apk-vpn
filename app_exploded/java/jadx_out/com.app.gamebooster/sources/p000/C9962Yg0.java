package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* renamed from: Yg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9962Yg0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f18756f;

    /* renamed from: g */
    public /* synthetic */ Object f18757g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC10488ch0 f18758h;

    /* renamed from: i */
    public final /* synthetic */ Context f18759i;

    /* renamed from: j */
    public final /* synthetic */ int f18760j;

    /* renamed from: k */
    public final /* synthetic */ String f18761k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9962Yg0(AbstractC10488ch0 abstractC10488ch0, Context context, int i, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f18758h = abstractC10488ch0;
        this.f18759i = context;
        this.f18760j = i;
        this.f18761k = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9962Yg0 c9962Yg0 = new C9962Yg0(this.f18758h, this.f18759i, this.f18760j, this.f18761k, interfaceC8489yF);
        c9962Yg0.f18757g = obj;
        return c9962Yg0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9962Yg0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f18756f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f18757g;
        Context context = this.f18759i;
        AbstractC10488ch0 abstractC10488ch0 = this.f18758h;
        AbstractC10488ch0.m11122a(abstractC10488ch0, interfaceC1218SG, context);
        AbstractC9260Lg0 mo11123b = abstractC10488ch0.mo11123b();
        this.f18756f = 1;
        mo11123b.getClass();
        Object m35395a = mo11123b.f8805a.m35395a(new C9098Ig0(this.f18759i, new C0784Lg(this.f18760j), mo11123b, null, new C9152Jg0(this.f18761k, null, 1), null), this);
        if (m35395a != enumC1281TG) {
            m35395a = ti2;
        }
        if (m35395a != enumC1281TG) {
            m35395a = ti2;
        }
        return m35395a == enumC1281TG ? enumC1281TG : ti2;
    }
}

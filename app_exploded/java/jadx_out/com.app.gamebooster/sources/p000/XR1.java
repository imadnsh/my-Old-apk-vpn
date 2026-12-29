package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XR1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f17671f;

    /* renamed from: g */
    public final /* synthetic */ C1437Vg f17672g;

    /* renamed from: h */
    public final /* synthetic */ Context f17673h;

    /* renamed from: i */
    public final /* synthetic */ Throwable f17674i;

    /* renamed from: j */
    public final /* synthetic */ C9413Ob2 f17675j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR1(C1437Vg c1437Vg, Context context, Throwable th, C9413Ob2 c9413Ob2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17672g = c1437Vg;
        this.f17673h = context;
        this.f17674i = th;
        this.f17675j = c9413Ob2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new XR1(this.f17672g, this.f17673h, this.f17674i, this.f17675j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((XR1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17671f;
        Ti2 ti2 = Ti2.f14964a;
        Throwable th = this.f17674i;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f17671f = 1;
            this.f17672g.m7720a(this.f17673h, th);
            if (ti2 == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        AbstractC1676ZI.m8932k(this.f17675j, AbstractC0492HP.m3120b("Error in composition effect coroutine", th));
        return ti2;
    }
}

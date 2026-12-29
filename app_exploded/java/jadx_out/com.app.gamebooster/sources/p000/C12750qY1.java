package p000;

import expo.modules.splashscreen.SplashScreenOptions;
import kotlin.jvm.functions.Function2;

/* renamed from: qY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12750qY1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ SplashScreenOptions f55647f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12750qY1(SplashScreenOptions splashScreenOptions, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f55647f = splashScreenOptions;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12750qY1(this.f55647f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C12750qY1 c12750qY1 = (C12750qY1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c12750qY1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        SplashScreenOptions splashScreenOptions = this.f55647f;
        AbstractC10379bz0.m10865q(splashScreenOptions, "options");
        if (AbstractC12587pY1.f54877c != null) {
            long duration = splashScreenOptions.getDuration();
            GU1 gu1 = AbstractC12587pY1.f54877c;
            if (gu1 == null) {
                AbstractC10379bz0.m10851d0("splashScreen");
                throw null;
            }
            ((C11569jG0) gu1.f5026a).mo31461D(new C12742qU1(duration));
        }
        return Ti2.f14964a;
    }
}

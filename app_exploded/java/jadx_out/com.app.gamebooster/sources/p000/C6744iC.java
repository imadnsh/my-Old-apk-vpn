package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: iC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6744iC implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f46980a;

    /* renamed from: b */
    public final C9576Rc0 f46981b;

    public /* synthetic */ C6744iC(C9576Rc0 c9576Rc0, int i) {
        this.f46980a = i;
        this.f46981b = c9576Rc0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f46980a) {
            case 0:
                InterfaceC1368Ud interfaceC1368Ud = (InterfaceC1368Ud) obj;
                AbstractC10379bz0.m10865q(interfaceC1368Ud, "it");
                return interfaceC1368Ud.mo4982Q(this.f46981b);
            default:
                C9576Rc0 c9576Rc0 = (C9576Rc0) obj;
                AbstractC10379bz0.m10865q(c9576Rc0, "it");
                return Boolean.valueOf(!c9576Rc0.f13237a.m6760c() && c9576Rc0.m6439b().equals(this.f46981b));
        }
    }
}

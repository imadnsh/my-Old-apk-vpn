package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Nk2 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ Qk2 f10418i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Nk2(Qk2 qk2) {
        super(1);
        this.f10418i = qk2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC12635pp0 interfaceC12635pp0 = (InterfaceC12635pp0) obj;
        AbstractC10379bz0.m10865q(interfaceC12635pp0, "it");
        interfaceC12635pp0.onUserStateChange(new Kk2(this.f10418i));
        return Ti2.f14964a;
    }
}

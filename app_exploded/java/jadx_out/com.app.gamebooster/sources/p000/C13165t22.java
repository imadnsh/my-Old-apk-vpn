package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: t22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13165t22 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ InterfaceC11002fp0 f57521i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13165t22(InterfaceC11002fp0 interfaceC11002fp0) {
        super(1);
        this.f57521i = interfaceC11002fp0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC9060Ho0 interfaceC9060Ho0 = (InterfaceC9060Ho0) obj;
        AbstractC10379bz0.m10865q(interfaceC9060Ho0, "it");
        C8697Av1 c8697Av1 = (C8697Av1) this.f57521i;
        C8805Cv1 c8805Cv1 = c8697Av1.f670c;
        String m30166a = c8697Av1.m30166a();
        C13817x22 c13817x22 = c8697Av1.f46786a;
        C8805Cv1 c8805Cv12 = new C8805Cv1(m30166a, c13817x22.getAddress(), c13817x22.getOptedIn() && c13817x22.getStatus() != K22.NO_PERMISSION && c13817x22.getRemoteDisabledReason() == 0);
        c8697Av1.f670c = c8805Cv12;
        interfaceC9060Ho0.onPushSubscriptionChange(new C8751Bv1(c8805Cv1, c8805Cv12));
        return Ti2.f14964a;
    }
}

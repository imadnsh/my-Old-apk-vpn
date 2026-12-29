package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Ql0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9540Ql0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ C9986Ys0 f12658i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9540Ql0(C9986Ys0 c9986Ys0) {
        super(1);
        this.f12658i = c9986Ys0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC8840Dm0 interfaceC8840Dm0 = (InterfaceC8840Dm0) obj;
        AbstractC10379bz0.m10865q(interfaceC8840Dm0, "it");
        C9986Ys0 c9986Ys0 = this.f12658i;
        AbstractC10379bz0.m10865q(c9986Ys0, "message");
        F20 f20 = ((C9502Pt0) interfaceC8840Dm0).f11985v;
        if (f20.m2067c()) {
            f20.m2066b(new C10042Zt0(c9986Ys0));
        } else {
            PS0.m5639f("InAppMessagesManager.onMessageWillDisplay: inAppMessageLifecycleHandler is null");
        }
        return Ti2.f14964a;
    }
}

package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: mc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12105mc1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ boolean f52606i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12105mc1(boolean z) {
        super(1);
        this.f52606i = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC10836eo0 interfaceC10836eo0 = (InterfaceC10836eo0) obj;
        AbstractC10379bz0.m10865q(interfaceC10836eo0, "it");
        interfaceC10836eo0.onNotificationPermissionChange(this.f52606i);
        return Ti2.f14964a;
    }
}

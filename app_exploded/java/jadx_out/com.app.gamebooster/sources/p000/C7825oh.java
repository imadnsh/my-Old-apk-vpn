package p000;

import android.app.Activity;
import kotlin.jvm.functions.Function1;

/* renamed from: oh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7825oh extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ Activity f54206i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7825oh(Activity activity) {
        super(1);
        this.f54206i = activity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC9702Tl0 interfaceC9702Tl0 = (InterfaceC9702Tl0) obj;
        AbstractC10379bz0.m10865q(interfaceC9702Tl0, "it");
        interfaceC9702Tl0.onActivityStopped(this.f54206i);
        return Ti2.f14964a;
    }
}

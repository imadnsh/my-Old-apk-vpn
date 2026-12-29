package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: wL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8362wL extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ Function1 f59666i;

    /* renamed from: j */
    public final /* synthetic */ long f59667j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8362wL(Function1 function1, long j) {
        super(0);
        this.f59666i = function1;
        this.f59667j = j;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        this.f59666i.invoke(Long.valueOf(this.f59667j));
        return Ti2.f14964a;
    }
}

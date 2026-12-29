package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class WT0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ YT0 f16952i;

    /* renamed from: j */
    public final /* synthetic */ long f16953j;

    /* renamed from: k */
    public final /* synthetic */ long f16954k;

    /* renamed from: l */
    public final /* synthetic */ C11163go1 f16955l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WT0(YT0 yt0, long j, long j2, C11163go1 c11163go1) {
        super(0);
        this.f16952i = yt0;
        this.f16953j = j;
        this.f16954k = j2;
        this.f16955l = c11163go1;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        YT0 yt0 = this.f16952i;
        yt0.m8613F0().f16266a = false;
        yt0.m8613F0().f16267b = this.f16953j;
        yt0.m8613F0().f16268c = this.f16954k;
        Function1 mo512c = this.f16955l.f45849a.mo512c();
        if (mo512c != null) {
            mo512c.invoke(yt0.m8613F0());
        }
        return Ti2.f14964a;
    }
}

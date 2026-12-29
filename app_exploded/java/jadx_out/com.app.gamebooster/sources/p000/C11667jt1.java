package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: jt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11667jt1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f50455a;

    /* renamed from: b */
    public final /* synthetic */ C10112aL1 f50456b;

    public /* synthetic */ C11667jt1(C10112aL1 c10112aL1, int i) {
        this.f50455a = i;
        this.f50456b = c10112aL1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f50455a) {
            case 0:
                this.f50456b.resumeWith(obj);
                break;
            default:
                Throwable th = (Throwable) obj;
                AbstractC10379bz0.m10865q(th, "error");
                this.f50456b.resumeWith(AbstractC13426uh0.m34972o(th));
                break;
        }
        return Ti2.f14964a;
    }
}

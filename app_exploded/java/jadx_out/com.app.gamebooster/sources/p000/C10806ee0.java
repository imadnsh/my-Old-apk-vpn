package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, m32050d2 = {"Lee0;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "sqlite-framework_release"}, m32051k = 1, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: ee0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class C10806ee0 extends RuntimeException {

    /* renamed from: a */
    public final int f44276a;

    /* renamed from: b */
    public final Throwable f44277b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10806ee0(int i, Throwable th) {
        super(th);
        AbstractC8432xM.m35732r(i, "callbackName");
        this.f44276a = i;
        this.f44277b = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f44277b;
    }
}

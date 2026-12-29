package kotlinx.coroutines;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.InterfaceC0481HG;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, m32050d2 = {"Lkotlinx/coroutines/DispatchException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "kotlinx-coroutines-core"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DispatchException extends Exception {

    /* renamed from: a */
    public final Throwable f51160a;

    public DispatchException(Throwable th, AbstractC0685KG abstractC0685KG, InterfaceC0481HG interfaceC0481HG) {
        super("Coroutine dispatcher " + abstractC0685KG + " threw an exception, context = " + interfaceC0481HG, th);
        this.f51160a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f51160a;
    }
}

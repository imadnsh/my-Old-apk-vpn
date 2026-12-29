package expo.modules.fetch;

import com.ironsource.C5115lf;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.sharedobjects.SharedObject;
import kotlin.Metadata;
import okhttp3.Call;
import p000.AbstractC10075a61;
import p000.AbstractC10379bz0;
import p000.C12716qH1;
import p000.C6709hg;
import p000.EnumC10922fI1;

@Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Lexpo/modules/fetch/NativeRequest;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class NativeRequest extends SharedObject {

    /* renamed from: c */
    public final NativeResponse f44501c;

    /* renamed from: d */
    public final C12716qH1 f44502d;

    /* renamed from: e */
    public Call f44503e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeRequest(C6709hg c6709hg, NativeResponse nativeResponse) {
        super(c6709hg.f46451b);
        AbstractC10379bz0.m10865q(nativeResponse, C5115lf.f35640n);
        this.f44501c = nativeResponse;
        C12716qH1 c12716qH1 = new C12716qH1();
        c12716qH1.f55425a = null;
        this.f44502d = c12716qH1;
    }

    /* renamed from: c */
    public final void m29225c() {
        Call call = this.f44503e;
        if (call == null) {
            return;
        }
        call.cancel();
        NativeResponse nativeResponse = this.f44501c;
        nativeResponse.getClass();
        FetchRequestCanceledException fetchRequestCanceledException = new FetchRequestCanceledException();
        nativeResponse.f44509h = fetchRequestCanceledException;
        if (nativeResponse.m29228d() == EnumC10922fI1.f44876f) {
            nativeResponse.m29253b("didFailWithError", AbstractC10075a61.m9194p0(fetchRequestCanceledException));
        }
        nativeResponse.m29230f(EnumC10922fI1.f44878h);
    }
}

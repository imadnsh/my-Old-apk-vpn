package com.applovin.shadow.okhttp3;

import com.ironsource.C5115lf;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/applovin/shadow/okhttp3/Callback;", "", "Lcom/applovin/shadow/okhttp3/Call;", "call", "Ljava/io/IOException;", "e", "LTi2;", "onFailure", "(Lcom/applovin/shadow/okhttp3/Call;Ljava/io/IOException;)V", "Lcom/applovin/shadow/okhttp3/Response;", C5115lf.f35640n, "onResponse", "(Lcom/applovin/shadow/okhttp3/Call;Lcom/applovin/shadow/okhttp3/Response;)V", "okhttp"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface Callback {
    void onFailure(Call call, IOException e);

    void onResponse(Call call, Response response) throws IOException;
}

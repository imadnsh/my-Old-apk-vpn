package com.applovin.shadow.okhttp3;

import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.shadow.okio.ByteString;
import com.ironsource.C3597R5;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m32050d2 = {"Lcom/applovin/shadow/okhttp3/Credentials;", "", "()V", "basic", "", AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER, "password", C3597R5.f29670N, "Ljava/nio/charset/Charset;", "okhttp"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Credentials {
    public static final Credentials INSTANCE = new Credentials();

    private Credentials() {
    }

    public static final String basic(String str, String str2) {
        AbstractC10379bz0.m10865q(str, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        AbstractC10379bz0.m10865q(str2, "password");
        return basic$default(str, str2, null, 4, null);
    }

    public static /* synthetic */ String basic$default(String str, String str2, Charset charset, int i, Object obj) {
        if ((i & 4) != 0) {
            charset = StandardCharsets.ISO_8859_1;
            AbstractC10379bz0.m10864p(charset, "ISO_8859_1");
        }
        return basic(str, str2, charset);
    }

    public static final String basic(String username, String password, Charset charset) {
        AbstractC10379bz0.m10865q(username, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        AbstractC10379bz0.m10865q(password, "password");
        AbstractC10379bz0.m10865q(charset, C3597R5.f29670N);
        return AbstractC8323vk.m35202m("Basic ", ByteString.INSTANCE.encodeString(username + ':' + password, charset).base64());
    }
}

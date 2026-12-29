package com.adapty.internal.crossplatform;

import android.app.Activity;
import android.net.Uri;
import com.adapty.internal.data.cloud.BrowserLauncher;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.IF1;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/UrlHandler;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "url", "Lcom/adapty/models/AdaptyWebPresentation;", "presentation", "LTi2;", "openUrl", "(Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class UrlHandler {
    public final void openUrl(Activity activity, String url, AdaptyWebPresentation presentation) {
        Object m34972o;
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(url, "url");
        AbstractC10379bz0.m10865q(presentation, "presentation");
        try {
            ((BrowserLauncher) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(BrowserLauncher.class), null)).openUrl(activity, Uri.parse(url), presentation);
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            return;
        }
        com.adapty.p007ui.internal.utils.UtilsKt.log(AdaptyLogLevel.ERROR, new UrlHandler$openUrl$2$1(url, m31478a));
    }
}

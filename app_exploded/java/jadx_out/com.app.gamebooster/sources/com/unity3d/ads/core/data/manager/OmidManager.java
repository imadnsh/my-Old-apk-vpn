package com.unity3d.ads.core.data.manager;

import android.content.Context;
import android.webkit.WebView;
import com.ironsource.C3447Ig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0138C5;
import p000.C0269E5;
import p000.C0333F5;
import p000.C10341bm1;
import p000.C6408d5;
import p000.EnumC8226uH;
import p000.EnumC8690As0;
import p000.EnumC9105Ij1;

@Metadata(m32049d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0011\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0011\u0010\u0010J7\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u000eH&¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u001fH&¢\u0006\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, m32050d2 = {"Lcom/unity3d/ads/core/data/manager/OmidManager;", "", "Landroid/content/Context;", "context", "LTi2;", "activate", "(Landroid/content/Context;)V", "Lbm1;", "partner", "Landroid/webkit/WebView;", "adView", "", "contentUrl", "customReferenceData", "LF5;", "createHtmlAdSessionContext", "(Lbm1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)LF5;", "createJavaScriptAdSessionContext", "LuH;", "creativeType", "LAs0;", "impressionType", "LIj1;", "owner", "mediaEventsOwner", "", "isolateVerificationScripts", "LE5;", "createAdSessionConfiguration", "(LuH;LAs0;LIj1;LIj1;Z)LE5;", "adSessionConfiguration", "LC5;", "createAdSession", "(LE5;LF5;)LC5;", "adSession", "Ld5;", "createAdEvents", "(LC5;)Ld5;", "isActive", "()Z", C3447Ig.f28626b, "()Ljava/lang/String;", "version", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface OmidManager {
    void activate(Context context);

    C6408d5 createAdEvents(AbstractC0138C5 adSession);

    AbstractC0138C5 createAdSession(C0269E5 adSessionConfiguration, C0333F5 context);

    C0269E5 createAdSessionConfiguration(EnumC8226uH creativeType, EnumC8690As0 impressionType, EnumC9105Ij1 owner, EnumC9105Ij1 mediaEventsOwner, boolean isolateVerificationScripts);

    C0333F5 createHtmlAdSessionContext(C10341bm1 partner, WebView adView, String contentUrl, String customReferenceData);

    C0333F5 createJavaScriptAdSessionContext(C10341bm1 partner, WebView adView, String contentUrl, String customReferenceData);

    String getVersion();

    boolean isActive();
}

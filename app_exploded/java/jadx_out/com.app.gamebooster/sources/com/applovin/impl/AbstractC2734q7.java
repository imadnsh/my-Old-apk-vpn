package com.applovin.impl;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.C2609i6;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.adview.C2513b;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2783m;
import com.applovin.impl.sdk.C2784n;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2800d;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC13186t92;
import p000.RunnableC11393iA2;

/* renamed from: com.applovin.impl.q7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2734q7 {

    /* renamed from: com.applovin.impl.q7$a */
    public class a extends AbstractC2532b {

        /* renamed from: a */
        final /* synthetic */ String f25330a;

        /* renamed from: b */
        final /* synthetic */ C2508a f25331b;

        /* renamed from: c */
        final /* synthetic */ C2782l f25332c;

        public a(String str, C2508a c2508a, C2782l c2782l) {
            this.f25330a = str;
            this.f25331b = c2508a;
            this.f25332c = c2782l;
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof AppLovinWebViewActivity) {
                ((AppLovinWebViewActivity) activity).loadUrl(this.f25330a, null);
                AbstractC2850x2.m15604c(this.f25331b.m11696e(), this.f25331b.m11698g(), this.f25331b.m11700i());
            }
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof AppLovinWebViewActivity) {
                AbstractC2850x2.m15536a(this.f25331b.m11696e(), this.f25331b.m11698g(), this.f25331b.m11700i());
                this.f25332c.m14679e().m11865b(this);
            }
        }
    }

    /* renamed from: a */
    public static boolean m13870a(Uri uri, Context context, C2782l c2782l) {
        return m13875b(uri, null, context, c2782l);
    }

    /* renamed from: c */
    public static void m13876c(Uri uri, AbstractC2770b abstractC2770b, C2782l c2782l) {
        String emptyIfNull = StringUtils.emptyIfNull(uri.getQueryParameter("error"));
        String emptyIfNull2 = StringUtils.emptyIfNull(uri.getQueryParameter("exception"));
        String emptyIfNull3 = StringUtils.emptyIfNull(uri.getQueryParameter(AdaptyInstallationStatusTypeAdapterFactory.DETAILS));
        HashMap<String, String> hashMap = CollectionUtils.hashMap("source", emptyIfNull);
        CollectionUtils.putStringIfValid("top_main_method", emptyIfNull2, hashMap);
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, emptyIfNull3, hashMap);
        if (abstractC2770b != null) {
            hashMap.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b));
            hashMap.putAll(AbstractC2615j2.m12720a(abstractC2770b));
        }
        c2782l.m14617E().m12568d(C2595h2.f24319l1, hashMap);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41162a);
        p0.startActivity(p1);
    }

    /* renamed from: a */
    public static boolean m13871a(Uri uri, String str, AbstractC2770b abstractC2770b, Context context, C2782l c2782l) {
        boolean z = false;
        String str2 = null;
        if (uri == null) {
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.external_redirect_failure"), null);
            return false;
        }
        try {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15054d("UriUtils", "Opening URI: " + uri);
            }
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            str2 = StringUtils.defaultIfEmpty(str, m13860a(intent, uri, abstractC2770b, context));
            intent.setPackage(str2);
            c2782l.m14699o0().pauseForClick();
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            z = true;
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("UriUtils", "Unable to open \"" + uri + "\".", th);
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("url", uri.toString());
            hashMap.put("name", str2);
            if (abstractC2770b != null) {
                hashMap.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b));
                hashMap.putAll(AbstractC2615j2.m12720a(abstractC2770b));
            }
            if ("play.google.com".equals(uri.getHost())) {
                CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, (String) c2782l.m14612B().m14799O().get("ps_version"), hashMap);
            }
            c2782l.m14617E().m14053a("UriUtils", "openUri", th, hashMap);
        }
        if (!z) {
            c2782l.m14699o0().resumeForClick();
        }
        AppLovinBroadcastManager.sendBroadcast(new Intent(z ? "com.applovin.external_redirect_success" : "com.applovin.external_redirect_failure"), CollectionUtils.map("url", uri));
        return z;
    }

    /* renamed from: b */
    public static boolean m13875b(Uri uri, AbstractC2770b abstractC2770b, Context context, C2782l c2782l) {
        return m13871a(uri, null, abstractC2770b, context, c2782l);
    }

    /* renamed from: b */
    public static void m13873b(Uri uri, AbstractC2770b abstractC2770b, C2782l c2782l) {
        String queryParameter = uri.getQueryParameter("url");
        if (!StringUtils.isValidString(queryParameter)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("UriUtils", "Could not find resource URL to preload from query parameters");
            }
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.preload_failure"), CollectionUtils.map("error", "Invalid URL"));
            return;
        }
        if (abstractC2770b == null) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("UriUtils", "Cannot preload resource: ad is null");
            }
            Map map = CollectionUtils.map("error", "Invalid ad reference");
            map.put("resource_url", queryParameter);
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.preload_failure"), map);
            return;
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Attempting to preload resource: ", queryParameter, c2782l.m14635Q(), "UriUtils");
        }
        c2782l.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(c2782l, false, "preloadResource", new RunnableC11393iA2(c2782l, queryParameter, abstractC2770b, 7)), C2609i6.b.CACHING);
    }

    /* renamed from: a */
    private static String m13860a(Intent intent, Uri uri, AbstractC2770b abstractC2770b, Context context) {
        if (!"market".equals(intent.getScheme()) && !"play.google.com".equals(uri.getHost())) {
            if ("https".equals(intent.getScheme()) && abstractC2770b != null) {
                if (abstractC2770b.m14365c1()) {
                    String m14729K = C2783m.m14729K();
                    if (m13872a(m14729K, context)) {
                        return m14729K;
                    }
                }
                for (String str : abstractC2770b.m14326P()) {
                    if (m13872a(str, context)) {
                        return str;
                    }
                }
            }
            return null;
        }
        if (Boolean.FALSE.equals(m13858a(context))) {
            return "com.android.vending";
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m13872a(String str, Context context) {
        return (TextUtils.isEmpty(str) || context.getPackageManager().getLaunchIntentForPackage(str) == null) ? false : true;
    }

    /* renamed from: a */
    public static boolean m13869a(Uri uri) {
        return uri != null && "applovin".equalsIgnoreCase(uri.getScheme()) && "com.applovin.sdk".equalsIgnoreCase(uri.getHost()) && "/adservice/deeplink".equals(uri.getPath());
    }

    /* renamed from: a */
    public static void m13862a(Uri uri, C2508a c2508a, C2782l c2782l) {
        C2513b m11697f = c2508a.m11697f();
        String queryParameter = uri.getQueryParameter("n");
        if (TextUtils.isEmpty(queryParameter)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("UriUtils", "Could not find url to load from query in original uri");
            }
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.external_redirect_failure"), null);
            return;
        }
        C2578f5 m14704r0 = c2782l.m14704r0();
        C2568e5 c2568e5 = C2568e5.f24008V;
        String str = (String) m14704r0.m12277a(c2568e5, null);
        if (uri.getQueryParameterNames().contains("browser")) {
            str = uri.getQueryParameter("browser");
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            if (Boolean.parseBoolean(uri.getQueryParameter("retain_browser"))) {
                c2782l.m14704r0().m12283b(c2568e5, str);
            }
        }
        String queryParameter2 = uri.getQueryParameter("load_type");
        if ("external".equalsIgnoreCase(queryParameter2)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Loading new page externally: ", queryParameter, c2782l.m14635Q(), "UriUtils");
            }
            m13867a(queryParameter, str, c2508a, c2782l);
            return;
        }
        if (RedirectEvent.f40731i.equalsIgnoreCase(queryParameter2)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Loading new page in WebView: ", queryParameter, c2782l.m14635Q(), "UriUtils");
            }
            AppLovinNetworkBridge.webviewLoadUrl(m11697f, queryParameter);
            String queryParameter3 = uri.getQueryParameter("bg_color");
            if (StringUtils.isValidString(queryParameter3)) {
                m11697f.setBackgroundColor(Color.parseColor(queryParameter3));
                return;
            }
            return;
        }
        if ("in_app".equalsIgnoreCase(queryParameter2)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Loading new page in slide-up webview: ", queryParameter, c2782l.m14635Q(), "UriUtils");
            }
            c2782l.m14679e().m11863a(new a(queryParameter, c2508a, c2782l));
            Intent intent = new Intent(C2782l.m14609p(), (Class<?>) AppLovinWebViewActivity.class);
            intent.putExtra("sdk_key", c2782l.m14692k0());
            intent.setFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(C2782l.m14609p(), intent);
            return;
        }
        if ("in_app_v2".equalsIgnoreCase(queryParameter2)) {
            c2508a.m11680a(c2508a.m11698g(), c2508a.m11700i(), null, m11697f.getAndClearLastClickEvent());
            if (c2508a.m11699h() != null) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    AbstractC13186t92.m34600r("Loading new page in Custom Tabs: ", queryParameter, c2782l.m14635Q(), "UriUtils");
                }
                c2782l.m14610A().m12335a(Uri.parse(queryParameter), c2508a, c2782l.m14714w0());
                return;
            }
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Custom Tabs not supported, loading new page externally: ", queryParameter, c2782l.m14635Q(), "UriUtils");
            }
            m13867a(queryParameter, str, c2508a, c2782l);
            return;
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15053b("UriUtils", "Could not find load type in original uri");
        }
    }

    /* renamed from: a */
    public static void m13865a(Uri uri, AbstractC2770b abstractC2770b, C2782l c2782l) {
        String queryParameter = uri.getQueryParameter("n");
        if (URLUtil.isValidUrl(queryParameter)) {
            String queryParameter2 = uri.getQueryParameter("append_clcode");
            if (queryParameter2 == null || Boolean.parseBoolean(queryParameter2)) {
                queryParameter = StringUtils.appendQueryParameter(queryParameter, "clcode", abstractC2770b.getClCode());
            }
            c2782l.m14686h0().m14950e(C2800d.m14953b().m14993d(queryParameter).m14985a(false).m14989b(Boolean.parseBoolean(uri.getQueryParameter("fire_from_webview"))).m14986a());
            return;
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15053b("UriUtils", "Could not find postback url to fire from query in original uri: " + uri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m13866a(C2782l c2782l, String str, AbstractC2770b abstractC2770b) {
        try {
            C2784n m14624I = c2782l.m14624I();
            Context m14609p = C2782l.m14609p();
            String m14838a = m14624I.m14838a(C2782l.m14609p(), str, abstractC2770b.getCachePrefix(), abstractC2770b.m14338V(), true, m14624I.m14835a(str, abstractC2770b), (String) null, AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b));
            if (m14838a != null) {
                String uri = Uri.fromFile(m14624I.m14836a(m14838a, m14609p)).toString();
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15050a("UriUtils", "Successfully cached resource at: " + uri);
                }
                Map map = CollectionUtils.map("resource_url", str);
                map.put("cached_url", uri);
                AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.preload_success"), map);
                return;
            }
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15057k("UriUtils", "Failed to cache resource: " + str);
            }
            Map map2 = CollectionUtils.map("error", "Failed to cache resource");
            map2.put("resource_url", str);
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.preload_failure"), map2);
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("UriUtils", "Exception while caching resource", th);
            }
            Map map3 = CollectionUtils.map("url", str);
            map3.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b));
            map3.putAll(AbstractC2615j2.m12720a(abstractC2770b));
            c2782l.m14617E().m14053a("UriUtils", "handlePreload", th, map3);
            Map map4 = CollectionUtils.map("error", "Internal error while caching");
            map4.put("resource_url", str);
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.preload_failure"), map4);
        }
    }

    /* renamed from: a */
    public static void m13864a(Uri uri, AbstractC2770b abstractC2770b, AppLovinAdView appLovinAdView, C2782l c2782l) {
        Uri uri2;
        AbstractC2770b abstractC2770b2;
        C2782l c2782l2;
        Throwable th;
        C2717p7 c2717p7 = new C2717p7();
        Context m13857a = m13857a(uri.getQueryParameter("context_source"), appLovinAdView, c2782l);
        Intent intent = null;
        try {
            c2717p7.m13712f(uri.getQueryParameter("identifier")).m13710d(uri.getQueryParameter("action")).m13705a(uri.getQueryParameter("data"), uri.getQueryParameter("type")).m13707b(uri.getQueryParameter(HandleInvocationsFromAdViewer.KEY_FLAGS)).m13711e(uri.getQueryParameter(HandleInvocationsFromAdViewer.KEY_EXTRAS)).m13704a(uri.getQueryParameter("categories")).m13706a(uri.getQueryParameter("clip_data_uri"), uri.getQueryParameter("clip_data_mime_type"), uri.getQueryParameter("clip_data_label")).m13714h(uri.getQueryParameter("source_bounds")).m13708b(uri.getQueryParameter("component"), uri.getQueryParameter("class_name"), uri.getQueryParameter("package")).m13713g(uri.getQueryParameter("selector_action"));
            if (!(m13857a instanceof Activity)) {
                c2717p7.m13707b(String.valueOf(268435456));
            }
            Intent m13709c = Boolean.parseBoolean(uri.getQueryParameter("use_chooser")) ? c2717p7.m13709c(uri.getQueryParameter("chooser_title")) : c2717p7.m13703a();
            try {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15050a("UriUtils", "Attempting to launch intent with configuration:\n" + m13859a(m13709c));
                }
                if (m13709c.resolveActivity(m13857a.getPackageManager()) != null) {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(m13857a, m13709c);
                    c2782l.m14635Q();
                    if (C2803p.m15039a()) {
                        c2782l.m14635Q().m15050a("UriUtils", "Successfully launched intent");
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_intent_launch_success"), null);
                    c2782l.m14683g().m12568d(C2595h2.f24297e0, m13861a(m13709c, uri, abstractC2770b));
                    return;
                }
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15053b("UriUtils", "No activity found to handle the intent");
                }
                uri2 = uri;
                abstractC2770b2 = abstractC2770b;
                c2782l2 = c2782l;
                try {
                    m13868a("noActivityToHandleIntent", null, uri2, m13861a(m13709c, uri, abstractC2770b), abstractC2770b2, m13857a, c2782l2);
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    intent = m13709c;
                    c2782l2.m14635Q();
                    if (C2803p.m15039a()) {
                        c2782l2.m14635Q().m15051a("UriUtils", "Exception while launching intent", th);
                    }
                    m13868a("intentLaunchException", th, uri2, m13861a(intent, uri2, abstractC2770b2), abstractC2770b2, m13857a, c2782l2);
                }
            } catch (Throwable th3) {
                th = th3;
                uri2 = uri;
                abstractC2770b2 = abstractC2770b;
                c2782l2 = c2782l;
            }
        } catch (Throwable th4) {
            uri2 = uri;
            abstractC2770b2 = abstractC2770b;
            c2782l2 = c2782l;
            th = th4;
        }
    }

    /* renamed from: a */
    private static Context m13857a(String str, AppLovinAdView appLovinAdView, C2782l c2782l) {
        if ("application".equalsIgnoreCase(str)) {
            return C2782l.m14609p();
        }
        if ("activity".equalsIgnoreCase(str)) {
            Activity m12757b = AbstractC2621j8.m12757b(appLovinAdView, c2782l);
            if (m12757b != null) {
                return m12757b;
            }
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15057k("UriUtils", "Could not retrieve the activity context. Falling back to view context.");
            }
        }
        return appLovinAdView.getContext();
    }

    /* renamed from: a */
    private static void m13868a(String str, Throwable th, Uri uri, Map map, AbstractC2770b abstractC2770b, Context context, C2782l c2782l) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_intent_launch_failure"), null);
        HashMap hashMap = new HashMap(map);
        if (th != null) {
            c2782l.m14617E().m14053a("UriUtils", "launchCustomIntent", th, map);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap);
        }
        CollectionUtils.putStringIfValid("source", str, hashMap);
        c2782l.m14683g().m12568d(C2595h2.f24300f0, hashMap);
        m13863a(uri, abstractC2770b, context, c2782l);
    }

    /* renamed from: a */
    private static void m13863a(Uri uri, AbstractC2770b abstractC2770b, Context context, C2782l c2782l) {
        String queryParameter = uri.getQueryParameter("fallback_url");
        if (TextUtils.isEmpty(queryParameter)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("UriUtils", "Could not find fallback URL to open from query parameters");
                return;
            }
            return;
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Opening fallback URL: ", queryParameter, c2782l.m14635Q(), "UriUtils");
        }
        m13875b(Uri.parse(queryParameter), abstractC2770b, context, c2782l);
    }

    /* renamed from: a */
    private static Map m13861a(Intent intent, Uri uri, AbstractC2770b abstractC2770b) {
        Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b);
        CollectionUtils.putStringIfValid("url", uri.toString(), m12719a);
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, m13859a(intent), m12719a);
        return m12719a;
    }

    /* renamed from: a */
    private static String m13859a(Intent intent) {
        if (intent == null) {
            return "Intent not available";
        }
        ComponentName component = intent.getComponent();
        StringBuilder sb = new StringBuilder("Identifier: ");
        sb.append(AbstractC2710p0.m13664f() ? intent.getIdentifier() : null);
        sb.append("\nAction: ");
        sb.append(intent.getAction());
        sb.append("\nData: ");
        sb.append(intent.getData());
        sb.append("\nType: ");
        sb.append(intent.getType());
        sb.append("\nFlags: ");
        sb.append(intent.getFlags());
        sb.append("\nExtras: ");
        sb.append(intent.getExtras());
        sb.append("\nCategories: ");
        sb.append(intent.getCategories());
        sb.append("\nClipData: ");
        sb.append(intent.getClipData());
        sb.append("\nSourceBounds: ");
        sb.append(intent.getSourceBounds());
        sb.append("\nComponent: ");
        sb.append(component != null ? component.flattenToString() : intent.getPackage());
        sb.append("\nSelector: ");
        sb.append(intent.getSelector());
        return sb.toString();
    }

    /* renamed from: a */
    private static void m13867a(String str, String str2, C2508a c2508a, C2782l c2782l) {
        m13871a(Uri.parse(str), str2, c2508a.m11698g(), c2508a.m11697f().getContext(), c2782l);
        AbstractC2850x2.m15581b(c2508a.m11696e(), c2508a.m11698g(), c2508a.m11700i());
    }

    /* renamed from: a */
    public static Boolean m13858a(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            boolean z = true;
            packageManager.getPackageInfo("com.android.vending", 1);
            int applicationEnabledSetting = packageManager.getApplicationEnabledSetting("com.android.vending");
            if (applicationEnabledSetting != 2 && applicationEnabledSetting != 3) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (PackageManager.NameNotFoundException unused) {
            return Boolean.TRUE;
        } catch (Throwable unused2) {
            return null;
        }
    }
}

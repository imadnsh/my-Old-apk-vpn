package com.safedk.android.analytics.brandsafety.creatives;

import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5573c;
import com.safedk.android.analytics.brandsafety.C5617d;
import com.safedk.android.analytics.brandsafety.C5618e;
import com.safedk.android.analytics.brandsafety.InterfaceC5635v;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.SimpleConcurrentHashSet;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface AdNetworkDiscovery {

    /* renamed from: a */
    public static final float f39268a = 0.15f;

    public enum WebViewResourceMatchingMethod {
        DEFAULT,
        DIRECT_CREATIVE_INFO,
        WEBVIEW_LOOKUP
    }

    /* renamed from: A */
    boolean mo25765A(String str);

    /* renamed from: a */
    long mo25766a(CreativeInfo creativeInfo);

    /* renamed from: a */
    Pair<String, List<String>> mo25767a(Set<String> set);

    /* renamed from: a */
    CreativeInfo mo25768a(SimpleConcurrentHashSet<String> simpleConcurrentHashSet);

    /* renamed from: a */
    CreativeInfo mo25769a(Object obj);

    /* renamed from: a */
    String mo25770a(Bundle bundle);

    /* renamed from: a */
    String mo25771a(View view, BrandSafetyUtils.AdType adType);

    /* renamed from: a */
    String mo25772a(WebView webView, String str, String str2);

    /* renamed from: a */
    String mo25773a(String str, String str2, WeakReference<WebView> weakReference);

    /* renamed from: a */
    String mo25774a(String str, String str2, byte[] bArr);

    /* renamed from: a */
    WeakReference<View> mo25775a(C5617d c5617d);

    /* renamed from: a */
    WeakReference<WebView> mo25776a(List<WeakReference<WebView>> list, String str);

    /* renamed from: a */
    List<CreativeInfo> mo25777a(int i);

    /* renamed from: a */
    List<CreativeInfo> mo25778a(WebView webView, String str);

    /* renamed from: a */
    List<CreativeInfo> mo25779a(String str, String str2, WebView webView);

    /* renamed from: a */
    List<CreativeInfo> mo25780a(String str, String str2, byte[] bArr, Map<String, List<String>> map, C5605c.a aVar);

    /* renamed from: a */
    List<CreativeInfo> mo25781a(WeakReference<View> weakReference, String str, BrandSafetyUtils.AdType adType);

    /* renamed from: a */
    void mo25782a(View view, int i, int i2);

    /* renamed from: a */
    void mo25783a(ViewGroup viewGroup, List<WeakReference<View>> list);

    /* renamed from: a */
    void mo25784a(WebView webView);

    /* renamed from: a */
    void mo25785a(WebView webView, Object obj);

    /* renamed from: a */
    void mo25786a(CreativeInfo creativeInfo, String str);

    /* renamed from: a */
    void mo25787a(C5617d c5617d, List<WeakReference<View>> list);

    /* renamed from: a */
    void mo25788a(InterfaceC5635v interfaceC5635v);

    /* renamed from: a */
    void mo25789a(FileInputStream fileInputStream, FileDescriptor fileDescriptor);

    /* renamed from: a */
    void mo25790a(FileInputStream fileInputStream, String str);

    /* renamed from: a */
    void mo25791a(Object obj, Object obj2);

    /* renamed from: a */
    void mo25792a(Object obj, String str);

    /* renamed from: a */
    void mo25793a(String str, String str2, BrandSafetyEvent.AdFormatType adFormatType, Object obj);

    /* renamed from: a */
    void mo25794a(String str, String str2, String str3, String str4);

    /* renamed from: a */
    void mo25795a(WeakReference<WebView> weakReference, String str);

    /* renamed from: a */
    boolean mo25796a();

    /* renamed from: a */
    boolean mo25797a(View view);

    /* renamed from: a */
    boolean mo25798a(C5573c c5573c);

    /* renamed from: a */
    boolean mo25799a(C5618e c5618e, List<String> list, String str);

    /* renamed from: a */
    boolean mo25800a(String str);

    /* renamed from: a */
    boolean mo25801a(String str, Bundle bundle);

    /* renamed from: a */
    boolean mo25802a(String str, C5618e c5618e);

    /* renamed from: a */
    boolean mo25803a(String str, Object obj);

    /* renamed from: a */
    boolean mo25804a(String str, String str2);

    /* renamed from: b */
    WebViewResourceMatchingMethod mo25805b();

    /* renamed from: b */
    CreativeInfo mo25806b(Object obj);

    /* renamed from: b */
    void mo25807b(WebView webView, String str);

    /* renamed from: b */
    void mo25808b(CreativeInfo creativeInfo);

    /* renamed from: b */
    void mo25809b(InterfaceC5635v interfaceC5635v);

    /* renamed from: b */
    void mo25810b(Object obj, Object obj2);

    /* renamed from: b */
    void mo25811b(String str, String str2, WebView webView);

    /* renamed from: b */
    boolean mo25812b(View view);

    /* renamed from: b */
    boolean mo25813b(String str);

    /* renamed from: b */
    boolean mo25814b(String str, String str2);

    /* renamed from: c */
    CreativeInfo mo25815c(Object obj, Object obj2);

    /* renamed from: c */
    String mo25816c(Object obj);

    /* renamed from: c */
    String mo25817c(String str, String str2);

    /* renamed from: c */
    Set<String> mo25818c();

    /* renamed from: c */
    void mo25819c(View view);

    /* renamed from: c */
    void mo25820c(CreativeInfo creativeInfo);

    /* renamed from: c */
    boolean mo25821c(String str);

    /* renamed from: d */
    C5601b mo25822d();

    /* renamed from: d */
    CreativeInfo mo25823d(Object obj);

    /* renamed from: d */
    void mo25824d(View view);

    /* renamed from: d */
    void mo25825d(Object obj, Object obj2);

    /* renamed from: d */
    void mo25826d(String str, String str2);

    /* renamed from: d */
    boolean mo25827d(CreativeInfo creativeInfo);

    /* renamed from: d */
    boolean mo25828d(String str);

    /* renamed from: e */
    List<String> mo25829e();

    /* renamed from: e */
    void mo25830e(Object obj);

    /* renamed from: e */
    void mo25831e(String str);

    /* renamed from: e */
    void mo25832e(String str, String str2);

    /* renamed from: e */
    boolean mo25833e(View view);

    /* renamed from: f */
    BrandSafetyUtils.AdType mo25834f(View view);

    /* renamed from: f */
    String mo25835f();

    /* renamed from: f */
    String mo25836f(String str);

    /* renamed from: f */
    void mo25837f(String str, String str2);

    /* renamed from: g */
    HashMap<Integer, String> mo25838g();

    /* renamed from: g */
    void mo25839g(String str, String str2);

    /* renamed from: g */
    boolean mo25840g(String str);

    /* renamed from: h */
    String mo25841h(String str);

    /* renamed from: i */
    int mo25842i(String str);

    /* renamed from: j */
    boolean mo25843j(String str);

    /* renamed from: k */
    boolean mo25844k(String str);

    /* renamed from: l */
    RedirectDetails.RedirectType mo25845l(String str);

    /* renamed from: m */
    String mo25846m(String str);

    /* renamed from: n */
    boolean mo25847n(String str);

    /* renamed from: o */
    void mo25848o(String str);

    /* renamed from: p */
    void mo25849p(String str);

    /* renamed from: q */
    boolean mo25850q(String str);

    /* renamed from: r */
    Set<String> mo25851r(String str);

    /* renamed from: s */
    void mo25852s(String str);

    /* renamed from: t */
    List<CreativeInfo> mo25853t(String str);

    /* renamed from: u */
    List<CreativeInfo> mo25854u(String str);

    /* renamed from: v */
    List<CreativeInfo> mo25855v(String str);

    /* renamed from: w */
    String mo25856w(String str);

    /* renamed from: x */
    void mo25857x(String str);

    /* renamed from: y */
    String mo25858y(String str);

    /* renamed from: z */
    void mo25859z(String str);
}

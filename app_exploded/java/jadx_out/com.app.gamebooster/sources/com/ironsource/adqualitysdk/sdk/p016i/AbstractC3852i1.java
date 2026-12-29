package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.i1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC3852i1 {

    /* renamed from: ﾒ */
    public static final String f30818 = StringFog.decrypt("L5QXz5pTqqQMmBnq\n", "ePF1mfM23fE=\n");

    /* renamed from: ﾇ */
    public static boolean f30817 = true;

    /* renamed from: ｋ */
    public static boolean f30816 = true;

    /* renamed from: ﻛ */
    public static boolean f30815 = true;

    /* renamed from: ﻐ */
    public static boolean f30814 = false;

    /* renamed from: ﻏ */
    public static boolean f30813 = false;

    /* renamed from: ﺙ */
    public static C3849h1 f30812 = new C3849h1();

    /* renamed from: ﱡ */
    public static C3849h1 f30811 = new C3849h1();

    /* renamed from: ﾇ */
    public static WebViewClient m20514(WebView webView) {
        JSONObject jSONObject;
        C3825Z0 m20516 = m20516();
        synchronized (m20516) {
            jSONObject = m20516.f32993;
        }
        boolean z = true;
        if (jSONObject.optBoolean(StringFog.decrypt("4+VyLA==\n", "hJIET7XlM0s=\n"), true)) {
            Context context = webView.getContext();
            if (f30816) {
                try {
                    f30816 = false;
                    WebView webView2 = new WebView(context);
                    C3806P0 c3806p0 = new C3806P0(null, new C3834c1());
                    webView2.setWebViewClient(c3806p0);
                    if (c3806p0 != webView2.getWebViewClient()) {
                        z = false;
                    }
                    f30814 = z;
                } catch (Throwable th) {
                    AbstractC4831.m21035(f30818, StringFog.decrypt("+ku8F4MXDn/aWqURn1BNftkZvRmcUk1A2luYEZRALnvWXKAM\n", "vznOePE3bRc=\n"), th, false);
                }
            }
            if (f30814) {
                return webView.getWebViewClient();
            }
        }
        m20520(webView.getContext());
        InterfaceC4408 m20518 = m20518(webView, new C3843f1(), f30812);
        if (m20518 != null) {
            return (WebViewClient) ((C4401) m20518).m20763();
        }
        throw new RuntimeException(StringFog.decrypt("7V5Kgmc5DyuOV1aAZ3d/OsxnVot0FEQ2y19LzmU+TTPK\n", "rjE/7gNXKF8=\n"));
    }

    /* renamed from: ﾒ */
    public static synchronized C3825Z0 m20516() {
        C3825Z0 c3825z0;
        synchronized (AbstractC3852i1.class) {
            c3825z0 = ((C4623) AbstractC4622.m20895()).f33579;
        }
        return c3825z0;
    }

    /* renamed from: ﾒ */
    public static WebChromeClient m20515(WebView webView) {
        JSONObject jSONObject;
        C3825Z0 m20516 = m20516();
        synchronized (m20516) {
            jSONObject = m20516.f32993;
        }
        if (jSONObject.optBoolean(StringFog.decrypt("PCfgUw==\n", "W1CDMOPbBhE=\n"), true)) {
            Context context = webView.getContext();
            if (f30815) {
                f30815 = false;
                WebView webView2 = new WebView(context);
                C3790H0 c3790h0 = new C3790H0(new C3837d1());
                webView2.setWebChromeClient(c3790h0);
                f30813 = c3790h0 == webView2.getWebChromeClient();
            }
            if (f30813) {
                return webView.getWebChromeClient();
            }
        }
        m20520(webView.getContext());
        InterfaceC4408 m20518 = m20518(webView, new C3846g1(), f30811);
        if (m20518 != null) {
            return (WebChromeClient) ((C4401) m20518).m20763();
        }
        throw new RuntimeException(StringFog.decrypt("4+y5bzn4cQ2A5aVtObYBHMLApHEy+zM6zOqpbSm2MBDF76g=\n", "oIPMA12WVnk=\n"));
    }

    /* renamed from: ﾒ */
    public static void m20520(Context context) {
        if (f30817) {
            f30817 = false;
            try {
                WebView webView = new WebView(context);
                C3806P0 c3806p0 = new C3806P0(null, new C3828a1());
                webView.setWebViewClient(c3806p0);
                C3790H0 c3790h0 = new C3790H0(new C3831b1());
                webView.setWebChromeClient(c3790h0);
                f30812 = m20517(webView, c3806p0, new C3843f1());
                f30811 = m20517(webView, c3790h0, new C3846g1());
            } catch (Throwable th) {
                AbstractC4831.m21035(f30818, StringFog.decrypt("FiRgvCOSFEI2NXm6P9VXTDwkMro/3BJYczV+ujTcA1k=\n", "U1YS01Gydyo=\n"), th, false);
            }
        }
    }

    /* renamed from: ﾒ */
    public static C3849h1 m20517(WebView webView, InterfaceC4189 interfaceC4189, InterfaceC4405 interfaceC4405) {
        C3849h1 c3849h1 = new C3849h1();
        C4668 c4668 = m20516().f32992;
        JSONObject jSONObject = c4668.f33720;
        String str = c4668.f33726;
        List list = c4668.f33728;
        String str2 = AbstractC4666.f33714;
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            list = AbstractC4666.m20961(optJSONArray);
        }
        C4668 c46682 = m20516().f32992;
        InterfaceC4408 m20519 = m20519(webView, interfaceC4405, list, c46682.f33720.optInt(c46682.f33725, 7));
        if (m20519 != null) {
            Object m20763 = ((C4401) m20519).m20763();
            if (m20763 == interfaceC4189) {
                c3849h1.f30777 = true;
                return c3849h1;
            }
            C4668 c46683 = m20516().f32992;
            JSONObject jSONObject2 = c46683.f33720;
            String str3 = c46683.f33724;
            List list2 = c46683.f33727;
            JSONArray optJSONArray2 = jSONObject2.optJSONArray(str3);
            if (optJSONArray2 != null) {
                list2 = AbstractC4666.m20961(optJSONArray2);
            }
            C4668 c46684 = m20516().f32992;
            InterfaceC4408 m205192 = m20519(m20763, interfaceC4405, list2, c46684.f33720.optInt(c46684.f33723, 2));
            if (m205192 != null && ((C4401) m205192).m20763() == interfaceC4189) {
                c3849h1.f30776 = true;
            }
        }
        return c3849h1;
    }

    /* renamed from: ﾒ */
    public static InterfaceC4408 m20519(Object obj, InterfaceC4405 interfaceC4405, List list, int i) {
        C4220 c4220 = C4432.m20778().f32839;
        C3840e1 c3840e1 = new C3840e1(list);
        c4220.getClass();
        C4299 c4299 = new C4299();
        C4324 c4324 = c4299.f32455;
        c4324.f32511 = -1;
        c4299.f32454 = interfaceC4405;
        c4299.f32453 = c3840e1;
        c4324.f32516 = list;
        c4324.f32515 = i;
        c4324.f32518 = interfaceC4405.getClass();
        c4299.f32455.f32517 = C3840e1.class;
        return c4220.m20705(obj, c4299);
    }

    /* renamed from: ﾒ */
    public static InterfaceC4408 m20518(WebView webView, InterfaceC4405 interfaceC4405, C3849h1 c3849h1) {
        Object m20763;
        try {
            if (!c3849h1.f30777 && !c3849h1.f30776) {
                return null;
            }
            C4668 c4668 = m20516().f32992;
            JSONObject jSONObject = c4668.f33720;
            String str = c4668.f33726;
            List list = c4668.f33728;
            String str2 = AbstractC4666.f33714;
            JSONArray optJSONArray = jSONObject.optJSONArray(str);
            if (optJSONArray != null) {
                list = AbstractC4666.m20961(optJSONArray);
            }
            C4668 c46682 = m20516().f32992;
            InterfaceC4408 m20519 = m20519(webView, interfaceC4405, list, c46682.f33720.optInt(c46682.f33725, 7));
            if (c3849h1.f30776 && m20519 != null && (m20763 = ((C4401) m20519).m20763()) != null && !m20763.getClass().equals(((C4401) m20519).f32734.getType())) {
                C4668 c46683 = m20516().f32992;
                JSONObject jSONObject2 = c46683.f33720;
                String str3 = c46683.f33724;
                List list2 = c46683.f33727;
                JSONArray optJSONArray2 = jSONObject2.optJSONArray(str3);
                if (optJSONArray2 != null) {
                    list2 = AbstractC4666.m20961(optJSONArray2);
                }
                C4668 c46684 = m20516().f32992;
                return m20519(m20763, interfaceC4405, list2, c46684.f33720.optInt(c46684.f33723, 2));
            }
            return m20519;
        } catch (Throwable th) {
            AbstractC4831.m21035(f30818, StringFog.decrypt("W5m3bWsL0I5qn6xsfgvUh3eOq3Y5Td6Oco8=\n", "HuvFAhkrt+s=\n"), th, false);
            return null;
        }
    }
}

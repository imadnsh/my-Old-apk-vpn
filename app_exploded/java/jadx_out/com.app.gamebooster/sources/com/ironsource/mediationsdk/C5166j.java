package com.ironsource.mediationsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.C3327C4;
import com.ironsource.C3526N5;
import com.ironsource.C3745Z9;
import com.ironsource.C5089k8;
import com.ironsource.C5378v3;
import com.ironsource.EnumC3544O5;
import com.ironsource.InterfaceC3488L3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.unity3d.mediation.adapters.levelplay.LevelPlayBaseAdapter;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.RunnableC7631ln;

/* renamed from: com.ironsource.mediationsdk.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5166j {

    /* renamed from: a */
    public static final String f36412a = "BANNER";

    /* renamed from: b */
    public static final String f36413b = "LARGE";

    /* renamed from: c */
    public static final String f36414c = "RECTANGLE";

    /* renamed from: d */
    public static final String f36415d = "LEADERBOARD";

    /* renamed from: e */
    public static final String f36416e = "SMART";

    /* renamed from: f */
    public static final String f36417f = "CUSTOM";

    /* renamed from: g */
    public static final String f36418g = "MEDIUM_RECTANGLE";

    /* renamed from: h */
    public static final String f36419h = "bannerAdSize";

    /* renamed from: i */
    public static final int f36420i = 0;

    /* renamed from: j */
    public static final int f36421j = 1;

    /* renamed from: k */
    public static final int f36422k = 2;

    /* renamed from: l */
    public static final int f36423l = 3;

    /* renamed from: m */
    public static final int f36424m = 4;

    /* renamed from: n */
    public static final int f36425n = 5;

    /* renamed from: o */
    public static final int f36426o = 6;

    /* renamed from: p */
    public static final int f36427p = -1;

    /* renamed from: q */
    public static final String f36428q = "Adaptive=true";

    /* renamed from: com.ironsource.mediationsdk.j$a */
    public interface a {
        /* renamed from: a */
        void m22801a(Map<String, Object> map, List<String> list, StringBuilder sb);
    }

    /* renamed from: com.ironsource.mediationsdk.j$b */
    public interface b {
        /* renamed from: a */
        void m22802a();

        /* renamed from: a */
        void m22803a(String str);
    }

    /* renamed from: a */
    public static void m22792a(C5175o c5175o, C5378v3 c5378v3, b bVar) {
        String str;
        if (m22800c(c5175o)) {
            str = null;
        } else {
            str = "can't load banner - ".concat(c5175o == null ? "banner is null" : "banner is destroyed");
        }
        if (c5378v3 == null || TextUtils.isEmpty(c5378v3.m18020c())) {
            str = "can't load banner - ".concat(c5378v3 == null ? "placement is null" : "placement name is empty");
        }
        if (TextUtils.isEmpty(str)) {
            bVar.m22802a();
        } else {
            IronLog.INTERNAL.error(str);
            bVar.m22803a(str);
        }
    }

    /* renamed from: c */
    public static boolean m22800c(C5175o c5175o) {
        return (c5175o == null || c5175o.m22838b()) ? false : true;
    }

    /* renamed from: b */
    public static ISBannerSize m22797b() {
        if (AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext())) {
            m22782a(f36416e, 728, 90);
        }
        return m22782a(f36416e, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    }

    /* renamed from: b */
    public static int m22796b(int i) {
        if (!C5176p.m22887g().m22902F()) {
            IronLog.API.error("The mediation must be successfully initiated before calling this API");
            return -1;
        }
        return m22777a(i);
    }

    /* renamed from: b */
    public static void m22798b(C5175o c5175o) {
        ISBannerSize size;
        if (c5175o == null || (size = c5175o.getSize()) == null || !size.isSmart()) {
            return;
        }
        ISBannerSize m22797b = m22797b();
        C5172m.f36459a.m22834a(m22797b, size.f36119e);
        m22797b.setAdaptive(size.isAdaptive());
        c5175o.setBannerSize(m22797b);
    }

    /* renamed from: a */
    public static void m22791a(C5175o c5175o, b bVar) {
        if (c5175o != null && !c5175o.m22838b()) {
            bVar.m22802a();
        } else {
            bVar.m22803a("can't destroy banner - ".concat(c5175o == null ? "banner is null" : "banner is destroyed"));
        }
    }

    /* renamed from: a */
    public static long m22780a(long j, long j2) {
        return j2 - (new Date().getTime() - j);
    }

    /* renamed from: a */
    public static ISBannerSize m22782a(String str, int i, int i2) {
        return new ISBannerSize(str, i, i2);
    }

    /* renamed from: a */
    public static ISBannerSize m22781a() {
        return new ISBannerSize(f36415d, 728, 90);
    }

    /* renamed from: a */
    public static void m22786a(C5175o c5175o) {
        if (c5175o != null) {
            c5175o.m22837a();
        }
    }

    /* renamed from: a */
    public static void m22789a(C5175o c5175o, View view, FrameLayout.LayoutParams layoutParams, InterfaceC3488L3 interfaceC3488L3) {
        if (c5175o == null || view == null || layoutParams == null) {
            return;
        }
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new RunnableC7631ln(c5175o, view, c5175o.getSize(), applicationContext, layoutParams, interfaceC3488L3, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m22790a(C5175o c5175o, View view, ISBannerSize iSBannerSize, Context context, FrameLayout.LayoutParams layoutParams, InterfaceC3488L3 interfaceC3488L3) {
        try {
            c5175o.removeAllViews();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            if (iSBannerSize != null) {
                if (iSBannerSize.isAdaptive()) {
                    m22787a(c5175o, view, context, iSBannerSize);
                } else {
                    c5175o.addView(view, 0, layoutParams);
                }
            }
            if (interfaceC3488L3 != null) {
                interfaceC3488L3.m18935a();
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("Error while binding a banner - " + Log.getStackTraceString(e));
        }
    }

    /* renamed from: a */
    public static void m22788a(C5175o c5175o, View view, FrameLayout.LayoutParams layoutParams) {
        m22789a(c5175o, view, layoutParams, (InterfaceC3488L3) null);
    }

    /* renamed from: a */
    private static void m22787a(C5175o c5175o, View view, Context context, ISBannerSize iSBannerSize) {
        int dpToPixels = AdapterUtils.dpToPixels(context, iSBannerSize.f36119e.m22190d());
        int dpToPixels2 = AdapterUtils.dpToPixels(context, iSBannerSize.f36119e.m22189c());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dpToPixels, dpToPixels2);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setGravity(17);
        relativeLayout.addView(view, 0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) c5175o.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(dpToPixels, dpToPixels2);
        }
        layoutParams2.height = dpToPixels2;
        layoutParams2.width = dpToPixels;
        layoutParams2.gravity = 17;
        c5175o.setLayoutParams(layoutParams2);
        IronLog.INTERNAL.verbose("containerParams height - " + iSBannerSize.f36119e.m22189c() + " width - " + iSBannerSize.f36119e.m22190d());
        c5175o.addView(relativeLayout, 0, layoutParams2);
    }

    /* renamed from: a */
    public static int m22777a(int i) {
        int i2 = -1;
        try {
            i2 = m22779a(m22784a(C5141c.m22536c()), i);
            m22785a(i, i2);
            IronLog.API.verbose("Maximal height - " + i2 + " for width - " + i);
            return i2;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("Failed to get adaptive height: " + e.getMessage());
            return i2;
        }
    }

    /* renamed from: a */
    private static Map<String, Object> m22784a(C5141c c5141c) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(c5141c.m22549a());
        concurrentHashMap.putAll(c5141c.m22560d());
        return concurrentHashMap;
    }

    /* renamed from: a */
    private static int m22779a(Map<String, Object> map, int i) {
        int i2 = -1;
        for (Object obj : map.values()) {
            try {
                i2 = Math.max(i2, m22778a(obj, i));
            } catch (Throwable th) {
                m22793a(obj, th);
            }
        }
        return i2;
    }

    /* renamed from: a */
    private static int m22778a(Object obj, int i) {
        if (obj instanceof AbstractAdapter) {
            return ((AbstractAdapter) obj).getAdaptiveHeight(i);
        }
        if (obj instanceof LevelPlayBaseAdapter) {
            ((LevelPlayBaseAdapter) obj).getClass();
        }
        return -1;
    }

    /* renamed from: a */
    private static void m22793a(Object obj, Throwable th) {
        String simpleName = obj != null ? obj.getClass().getSimpleName() : "unknown";
        C3327C4.m17884d().m17887a(th);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder m4597n = AbstractC0804Lz.m4597n("Exception while calling getAdaptiveHeight for adapter - ", simpleName, ": ");
        m4597n.append(th.getMessage());
        ironLog.error(m4597n.toString());
    }

    /* renamed from: a */
    private static void m22785a(int i, int i2) {
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
            if (i2 == -1) {
                jsonObjectInit.put("errorCode", 2);
                jsonObjectInit.put("reason", "No networks found supporting adaptive banners");
            } else {
                jsonObjectInit.put(IronSourceConstants.EVENTS_EXT1, "w:" + i + ",h:" + i2);
            }
            C3745Z9.m20353i().mo17760a(new C3526N5(EnumC3544O5.f29493y2, jsonObjectInit));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    public static void m22794a(Map<String, Object> map, ISBannerSize iSBannerSize) {
        char c;
        if (iSBannerSize != null) {
            try {
                String description = iSBannerSize.getDescription();
                switch (description.hashCode()) {
                    case -387072689:
                        if (description.equals(f36414c)) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 72205083:
                        if (description.equals(f36413b)) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 79011241:
                        if (description.equals(f36416e)) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 446888797:
                        if (description.equals(f36415d)) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1951953708:
                        if (description.equals("BANNER")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1999208305:
                        if (description.equals(f36417f)) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 0) {
                    map.put(f36419h, 1);
                } else if (c == 1) {
                    map.put(f36419h, 2);
                } else if (c == 2) {
                    map.put(f36419h, 3);
                } else if (c == 3) {
                    map.put(f36419h, 4);
                } else if (c == 4) {
                    map.put(f36419h, 5);
                } else if (c == 5) {
                    map.put(f36419h, 6);
                    map.put("custom_banner_size", iSBannerSize.getWidth() + "x" + iSBannerSize.getHeight());
                }
                if (iSBannerSize.isAdaptive()) {
                    String m22783a = m22783a(iSBannerSize);
                    if (map.containsKey(IronSourceConstants.EVENTS_EXT1)) {
                        m22783a = map.get(IronSourceConstants.EVENTS_EXT1) + " , " + m22783a(iSBannerSize);
                    }
                    map.put(IronSourceConstants.EVENTS_EXT1, m22783a);
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(Log.getStackTraceString(e));
            }
        }
    }

    /* renamed from: a */
    public static String m22783a(ISBannerSize iSBannerSize) {
        return "Adaptive=true, size: " + iSBannerSize.f36119e.m22190d() + "x" + iSBannerSize.f36119e.m22189c() + "; fallback: " + iSBannerSize.getDescription() + ", size: " + iSBannerSize.getWidth() + "x" + iSBannerSize.getHeight() + ";";
    }

    /* renamed from: a */
    public static boolean m22795a(C5089k8 c5089k8, int i, int i2) {
        if (c5089k8 != null && c5089k8.m22190d() > 0 && c5089k8.m22189c() > 0) {
            if (c5089k8.m22190d() >= i && c5089k8.m22189c() >= i2) {
                return true;
            }
            IronLog.API.warning("Container size too small: Banner may not display correctly.");
            return true;
        }
        IronLog.API.warning("Container size is invalid: Default banner size will be used.");
        return false;
    }
}

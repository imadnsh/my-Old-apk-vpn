package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3327C4;
import com.ironsource.C3403G8;
import com.ironsource.C3511M8;
import com.ironsource.C3529N8;
import com.ironsource.C3547O8;
import com.ironsource.C3633T5;
import com.ironsource.C4955da;
import com.ironsource.C5053ia;
import com.ironsource.C5274ra;
import com.ironsource.InterfaceC5056id;
import com.ironsource.InterfaceC5217oa;
import com.ironsource.sdk.controller.C5311e;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class IronSourceNetwork {

    /* renamed from: a */
    static final String f37286a = "IronSourceNetwork";

    /* renamed from: b */
    private static InterfaceC5217oa f37287b;

    /* renamed from: c */
    private static List<InterfaceC5056id> f37288c = new ArrayList();

    /* renamed from: d */
    private static C5274ra f37289d;

    /* renamed from: a */
    private static void m23713a(Context context, JSONObject jSONObject, String str, String str2, String str3, Map<String, String> map) throws Exception {
        if (jSONObject != null) {
            C3633T5 m19178a = C3529N8.m19178a(jSONObject);
            if (m19178a.m19661a()) {
                C3511M8.m19034a(m19178a, C3529N8.m19177a(context, str, str2, str3, map));
            }
        }
    }

    public static synchronized void addInitListener(InterfaceC5056id interfaceC5056id) {
        synchronized (IronSourceNetwork.class) {
            C5274ra c5274ra = f37289d;
            if (c5274ra == null) {
                f37288c.add(interfaceC5056id);
            } else if (c5274ra.m23568b()) {
                interfaceC5056id.onSuccess();
            } else {
                interfaceC5056id.onFail(f37289d.m23567a());
            }
        }
    }

    public static synchronized void destroyAd(C4955da c4955da) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m23712a();
            f37287b.mo22046b(c4955da);
        }
    }

    public static synchronized C5311e getControllerManager() {
        C5311e mo22040a;
        synchronized (IronSourceNetwork.class) {
            mo22040a = f37287b.mo22040a();
        }
        return mo22040a;
    }

    public static String getVersion() {
        return SDKUtils.getSDKVersion();
    }

    public static synchronized void initSDK(Context context, String str, String str2, Map<String, String> map) {
        Context context2;
        String str3;
        String str4;
        synchronized (IronSourceNetwork.class) {
            if (TextUtils.isEmpty(str)) {
                Logger.m24167e(f37286a, "applicationKey is NULL");
                return;
            }
            if (f37287b == null) {
                SDKUtils.setInitSDKParams(map);
                try {
                    context2 = context;
                    str3 = str;
                    str4 = str2;
                } catch (Exception e) {
                    e = e;
                    context2 = context;
                    str3 = str;
                    str4 = str2;
                }
                try {
                    m23713a(context2, SDKUtils.getNetworkConfiguration().optJSONObject("events"), str4, str3, C3547O8.m19237a(), map);
                } catch (Exception e2) {
                    e = e2;
                    Exception exc = e;
                    C3327C4.m17884d().m17887a(exc);
                    Logger.m24167e(f37286a, "Failed to init event tracker: " + exc.getMessage());
                    f37287b = C5053ia.m22026a(context2, str3, str4);
                }
                f37287b = C5053ia.m22026a(context2, str3, str4);
            }
        }
    }

    public static synchronized boolean isAdAvailableForInstance(C4955da c4955da) {
        synchronized (IronSourceNetwork.class) {
            InterfaceC5217oa interfaceC5217oa = f37287b;
            if (interfaceC5217oa == null) {
                return false;
            }
            return interfaceC5217oa.mo22044a(c4955da);
        }
    }

    public static synchronized void loadAd(C4955da c4955da, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m23712a();
            f37287b.mo22043a(c4955da, map);
        }
    }

    public static synchronized void loadAdView(Activity activity, C4955da c4955da, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m23712a();
            f37287b.mo22045b(activity, c4955da, map);
        }
    }

    public static void onPause(Activity activity) {
        InterfaceC5217oa interfaceC5217oa = f37287b;
        if (interfaceC5217oa == null) {
            return;
        }
        interfaceC5217oa.mo18156b(activity);
    }

    public static void onResume(Activity activity) {
        InterfaceC5217oa interfaceC5217oa = f37287b;
        if (interfaceC5217oa == null) {
            return;
        }
        interfaceC5217oa.mo18150a(activity);
    }

    public static synchronized void release(Activity activity) {
        synchronized (IronSourceNetwork.class) {
            InterfaceC5217oa interfaceC5217oa = f37287b;
            if (interfaceC5217oa == null) {
                return;
            }
            interfaceC5217oa.mo18158c(activity);
        }
    }

    public static synchronized void showAd(Activity activity, C4955da c4955da, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            m23712a();
            f37287b.mo22041a(activity, c4955da, map);
        }
    }

    public static synchronized void updateInitFailed(C3403G8 c3403g8) {
        synchronized (IronSourceNetwork.class) {
            try {
                f37289d = new C5274ra(c3403g8);
                Iterator<InterfaceC5056id> it = f37288c.iterator();
                while (it.hasNext()) {
                    it.next().onFail(c3403g8);
                }
                f37288c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void updateInitSucceeded() {
        synchronized (IronSourceNetwork.class) {
            try {
                f37289d = new C5274ra();
                Iterator<InterfaceC5056id> it = f37288c.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess();
                }
                f37288c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private static synchronized void m23712a() throws Exception {
        synchronized (IronSourceNetwork.class) {
            if (f37287b == null) {
                throw new NullPointerException("Call initSDK first");
            }
        }
    }
}

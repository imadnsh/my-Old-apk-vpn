package com.ironsource;

import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import com.ironsource.sdk.utils.SDKUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import p000.AbstractC0205D5;
import p000.AbstractC0535I5;
import p000.AbstractC13019s81;
import p000.AbstractC8323vk;
import p000.C10504cm1;
import p000.C10578dA2;
import p000.C11707k62;
import p000.C11825kr2;
import p000.C14127yx2;
import p000.C14130yy2;
import p000.C6505eZ;
import p000.C8112sc;
import p000.C8389wm;
import p000.C9523Qc1;
import p000.CU1;
import p000.EnumC0469H5;
import p000.EnumC8292vH;
import p000.EnumC8744Bs0;
import p000.EnumC9051Hj1;
import p000.Ey2;
import p000.Ez2;
import p000.Fe2;
import p000.K82;
import p000.Kr2;
import p000.Px2;
import p000.Qw2;
import p000.Ss2;
import p000.Ux2;
import p000.W81;
import p000.Xw2;
import p000.Xx2;

/* renamed from: com.ironsource.cd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C4939cd {

    /* renamed from: d */
    public static final String f34758d = "Ironsrc";

    /* renamed from: e */
    public static final String f34759e = "7";

    /* renamed from: f */
    public static final String f34760f = "1.5.7-Ironsrc";

    /* renamed from: g */
    public static final String f34761g = "omidVersion";

    /* renamed from: h */
    public static final String f34762h = "omidPartnerName";

    /* renamed from: i */
    public static final String f34763i = "omidPartnerVersion";

    /* renamed from: j */
    public static final String f34764j = "omidActiveAdSessions";

    /* renamed from: k */
    private static final String f34765k = "Invalid OMID impressionOwner";

    /* renamed from: l */
    private static final String f34766l = "Invalid OMID videoEventsOwner";

    /* renamed from: m */
    private static final String f34767m = "Missing OMID impressionOwner";

    /* renamed from: n */
    private static final String f34768n = "Missing OMID videoEventsOwner";

    /* renamed from: o */
    private static final String f34769o = "OMID has not been activated";

    /* renamed from: p */
    private static final String f34770p = "Missing OMID creativeType";

    /* renamed from: q */
    private static final String f34771q = "Missing adview id in OMID params";

    /* renamed from: r */
    private static final String f34772r = "No adview found with the provided adViewId";

    /* renamed from: s */
    private static final String f34773s = "OMID Session has already started";

    /* renamed from: t */
    private static final String f34774t = "OMID Session has not started";

    /* renamed from: a */
    private final C10504cm1 f34775a;

    /* renamed from: b */
    private final HashMap<String, AbstractC0205D5> f34776b;

    /* renamed from: c */
    private boolean f34777c;

    /* renamed from: com.ironsource.cd$a */
    public static class a {

        /* renamed from: i */
        private static final String f34778i = "isolateVerificationScripts";

        /* renamed from: j */
        private static final String f34779j = "impressionOwner";

        /* renamed from: k */
        private static final String f34780k = "videoEventsOwner";

        /* renamed from: l */
        private static final String f34781l = "customReferenceData";

        /* renamed from: m */
        private static final String f34782m = "creativeType";

        /* renamed from: n */
        private static final String f34783n = "impressionType";

        /* renamed from: o */
        public static final String f34784o = "adViewId";

        /* renamed from: a */
        public boolean f34785a;

        /* renamed from: b */
        public EnumC9051Hj1 f34786b;

        /* renamed from: c */
        public EnumC9051Hj1 f34787c;

        /* renamed from: d */
        public String f34788d;

        /* renamed from: e */
        public EnumC8744Bs0 f34789e;

        /* renamed from: f */
        public EnumC8292vH f34790f;

        /* renamed from: g */
        public String f34791g;

        /* renamed from: h */
        public EnumC9051Hj1 f34792h;

        /* renamed from: a */
        public static a m21320a(JSONObject jSONObject) throws IllegalArgumentException {
            a aVar = new a();
            aVar.f34785a = jSONObject.optBoolean("isolateVerificationScripts", false);
            String optString = jSONObject.optString("impressionOwner", "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(C4939cd.f34767m);
            }
            try {
                aVar.f34786b = EnumC9051Hj1.valueOf(optString.toUpperCase(Locale.getDefault()));
                String optString2 = jSONObject.optString("videoEventsOwner", "");
                if (TextUtils.isEmpty(optString)) {
                    throw new IllegalArgumentException(C4939cd.f34768n);
                }
                try {
                    aVar.f34787c = EnumC9051Hj1.valueOf(optString2.toUpperCase(Locale.getDefault()));
                    aVar.f34788d = jSONObject.optString("customReferenceData", "");
                    aVar.f34790f = m21321b(jSONObject);
                    aVar.f34789e = m21322c(jSONObject);
                    aVar.f34791g = m21324e(jSONObject);
                    aVar.f34792h = m21323d(jSONObject);
                    return aVar;
                } catch (IllegalArgumentException e) {
                    C3327C4.m17884d().m17887a(e);
                    throw new IllegalArgumentException(AbstractC8323vk.m35202m("Invalid OMID videoEventsOwner ", optString2));
                }
            } catch (IllegalArgumentException e2) {
                C3327C4.m17884d().m17887a(e2);
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Invalid OMID impressionOwner ", optString));
            }
        }

        /* renamed from: b */
        private static EnumC8292vH m21321b(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString("creativeType", "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35202m(C4939cd.f34770p, optString));
            }
            for (EnumC8292vH enumC8292vH : EnumC8292vH.values()) {
                if (optString.equalsIgnoreCase(enumC8292vH.f58948a)) {
                    return enumC8292vH;
                }
            }
            throw new IllegalArgumentException(AbstractC8323vk.m35202m(C4939cd.f34770p, optString));
        }

        /* renamed from: c */
        private static EnumC8744Bs0 m21322c(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString("impressionType", "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35202m(C4939cd.f34770p, optString));
            }
            for (EnumC8744Bs0 enumC8744Bs0 : EnumC8744Bs0.values()) {
                if (optString.equalsIgnoreCase(enumC8744Bs0.f1335a)) {
                    return enumC8744Bs0;
                }
            }
            throw new IllegalArgumentException(AbstractC8323vk.m35202m(C4939cd.f34770p, optString));
        }

        /* renamed from: d */
        private static EnumC9051Hj1 m21323d(JSONObject jSONObject) throws IllegalArgumentException {
            try {
                return EnumC9051Hj1.valueOf(jSONObject.optString("videoEventsOwner", "").toUpperCase(Locale.getDefault()));
            } catch (IllegalArgumentException e) {
                C3327C4.m17884d().m17887a(e);
                return EnumC9051Hj1.NONE;
            }
        }

        /* renamed from: e */
        private static String m21324e(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString("adViewId", "");
            if (TextUtils.isEmpty(optString)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35202m(C4939cd.f34771q, optString));
            }
            return optString;
        }
    }

    public C4939cd() {
        if (TextUtils.isEmpty(f34758d)) {
            throw new IllegalArgumentException("Name is null or empty");
        }
        if (TextUtils.isEmpty(f34759e)) {
            throw new IllegalArgumentException("Version is null or empty");
        }
        this.f34775a = new C10504cm1();
        this.f34777c = false;
        this.f34776b = new HashMap<>();
    }

    /* renamed from: a */
    public void m21315a(Context context) throws IllegalArgumentException {
        if (this.f34777c) {
            return;
        }
        CU1 cu1 = AbstractC13019s81.f56724f;
        Context applicationContext = context.getApplicationContext();
        Ss2.m6799a(applicationContext, "Application Context cannot be null");
        if (!cu1.f1940a) {
            cu1.f1940a = true;
            C8389wm m35505c = C8389wm.m35505c();
            Object obj = m35505c.f59950c;
            m35505c.f59951d = new Ey2(new Handler(), applicationContext, new C9523Qc1(11), m35505c);
            boolean z = applicationContext instanceof Application;
            if (z) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(C14127yx2.f61523e);
            }
            Kr2.f8239b = (UiModeManager) applicationContext.getSystemService("uimode");
            WindowManager windowManager = Ux2.f15892a;
            Ux2.f15894c = applicationContext.getResources().getDisplayMetrics().density;
            Ux2.f15892a = (WindowManager) applicationContext.getSystemService("window");
            applicationContext.registerReceiver(new C11707k62(6), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
            Ez2.f3890b.f3891a = applicationContext.getApplicationContext();
            Qw2 qw2 = Qw2.f12798f;
            C14130yy2 c14130yy2 = qw2.f12802d;
            if (!qw2.f12801c) {
                c14130yy2.getClass();
                if (z) {
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(c14130yy2);
                }
                c14130yy2.f61531d = qw2;
                c14130yy2.f61529b = true;
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                c14130yy2.f61530c = runningAppProcessInfo.importance == 100;
                qw2.f12803e = c14130yy2.f61530c;
                qw2.f12801c = true;
            }
            C10578dA2.f43205d.f43206a = new WeakReference(applicationContext);
            IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            applicationContext.registerReceiver(new C11707k62(8), intentFilter);
        }
        this.f34777c = true;
    }

    /* renamed from: b */
    public void m21317b(JSONObject jSONObject) throws IllegalStateException {
        m21313a(jSONObject);
        String optString = jSONObject.optString("adViewId");
        AbstractC0205D5 abstractC0205D5 = this.f34776b.get(optString);
        if (abstractC0205D5 == null) {
            throw new IllegalStateException(f34774t);
        }
        Xw2 xw2 = (Xw2) abstractC0205D5;
        if (!xw2.f18142g) {
            xw2.f18139d.clear();
            if (!xw2.f18142g) {
                xw2.f18138c.f51296a.clear();
            }
            xw2.f18142g = true;
            AbstractC0535I5 abstractC0535I5 = xw2.f18140e;
            C6505eZ.f44227k.m29151r(abstractC0535I5.m3422h(), "finishSession", (String) abstractC0535I5.f6181b);
            Px2 px2 = Px2.f12065c;
            ArrayList arrayList = px2.f12067b;
            ArrayList arrayList2 = px2.f12067b;
            boolean z = arrayList.size() > 0;
            px2.f12066a.remove(xw2);
            arrayList2.remove(xw2);
            if (z && arrayList2.size() <= 0) {
                C8389wm m35505c = C8389wm.m35505c();
                m35505c.getClass();
                Fe2 fe2 = Fe2.f4435g;
                fe2.getClass();
                Handler handler = Fe2.f4437i;
                if (handler != null) {
                    handler.removeCallbacks(Fe2.f4439k);
                    Fe2.f4437i = null;
                }
                fe2.f4440a.clear();
                Fe2.f4436h.post(new K82(fe2, 6));
                C14127yx2 c14127yx2 = C14127yx2.f61523e;
                c14127yx2.f61529b = false;
                c14127yx2.f61531d = null;
                Ey2 ey2 = (Ey2) m35505c.f59951d;
                ey2.f3881b.getContentResolver().unregisterContentObserver(ey2);
            }
            xw2.f18140e.mo400f();
            xw2.f18140e = null;
        }
        this.f34776b.remove(optString);
    }

    /* renamed from: c */
    public void m21318c(JSONObject jSONObject) throws IllegalArgumentException, IllegalStateException {
        C6505eZ c6505eZ = C6505eZ.f44227k;
        m21313a(jSONObject);
        AbstractC0205D5 abstractC0205D5 = this.f34776b.get(jSONObject.optString("adViewId"));
        if (abstractC0205D5 == null) {
            throw new IllegalStateException(f34774t);
        }
        Xw2 xw2 = (Xw2) abstractC0205D5;
        C8112sc c8112sc = xw2.f18137b;
        AbstractC0535I5 abstractC0535I5 = xw2.f18140e;
        if (((W81) abstractC0535I5.f6185f) != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        if (xw2.f18142g) {
            throw new IllegalStateException("AdSession is finished");
        }
        abstractC0535I5.f6185f = new W81(11);
        boolean optBoolean = jSONObject.optBoolean("signalLoaded");
        EnumC9051Hj1 enumC9051Hj1 = EnumC9051Hj1.NATIVE;
        if (optBoolean) {
            if (!xw2.f18141f) {
                throw new IllegalStateException("AdSession is not started");
            }
            if (xw2.f18142g) {
                throw new IllegalStateException("AdSession is finished");
            }
            if (enumC9051Hj1 != ((EnumC9051Hj1) c8112sc.f57088b)) {
                throw new IllegalStateException("Impression event is not expected from the Native AdSession");
            }
            if (xw2.f18145j) {
                throw new IllegalStateException("Loaded event can only be sent once");
            }
            AbstractC0535I5 abstractC0535I52 = xw2.f18140e;
            c6505eZ.m29151r(abstractC0535I52.m3422h(), "publishLoadedEvent", null, (String) abstractC0535I52.f6181b);
            xw2.f18145j = true;
        }
        boolean z = xw2.f18142g;
        if (z) {
            throw new IllegalStateException("AdSession is finished");
        }
        if (enumC9051Hj1 != ((EnumC9051Hj1) c8112sc.f57088b)) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
        if (!xw2.f18141f || z) {
            try {
                xw2.mo1462a();
            } catch (Exception unused) {
            }
        }
        if (!xw2.f18141f || xw2.f18142g) {
            return;
        }
        if (xw2.f18144i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
        AbstractC0535I5 abstractC0535I53 = xw2.f18140e;
        c6505eZ.m29151r(abstractC0535I53.m3422h(), "publishImpressionEvent", (String) abstractC0535I53.f6181b);
        xw2.f18144i = true;
    }

    /* renamed from: d */
    public void m21319d(JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException {
        m21316a(a.m21320a(jSONObject));
    }

    /* renamed from: a */
    public C3337Ce m21314a() {
        C3337Ce c3337Ce = new C3337Ce();
        c3337Ce.m17943b(f34761g, SDKUtils.encodeString(f34760f));
        c3337Ce.m17943b(f34762h, SDKUtils.encodeString(f34758d));
        c3337Ce.m17943b(f34763i, SDKUtils.encodeString(f34759e));
        c3337Ce.m17943b(f34764j, SDKUtils.encodeString(Arrays.toString(this.f34776b.keySet().toArray())));
        return c3337Ce;
    }

    /* renamed from: a */
    public void m21316a(a aVar) throws IllegalStateException, IllegalArgumentException {
        if (this.f34777c) {
            if (!TextUtils.isEmpty(aVar.f34791g)) {
                String str = aVar.f34791g;
                if (!this.f34776b.containsKey(str)) {
                    InterfaceC3708X8 mo17903a = C3331C8.m17898a().mo17903a(str);
                    if (mo17903a != null) {
                        AbstractC0205D5 m21312a = m21312a(aVar, mo17903a);
                        m21312a.mo1462a();
                        this.f34776b.put(str, m21312a);
                        return;
                    }
                    throw new IllegalStateException(f34772r);
                }
                throw new IllegalStateException(f34773s);
            }
            throw new IllegalStateException(f34771q);
        }
        throw new IllegalStateException(f34769o);
    }

    /* renamed from: a */
    private AbstractC0205D5 m21312a(a aVar, InterfaceC3708X8 interfaceC3708X8) throws IllegalArgumentException {
        EnumC8292vH enumC8292vH = aVar.f34790f;
        EnumC8744Bs0 enumC8744Bs0 = aVar.f34789e;
        EnumC9051Hj1 enumC9051Hj1 = aVar.f34786b;
        EnumC9051Hj1 enumC9051Hj12 = aVar.f34787c;
        boolean z = aVar.f34785a;
        Ss2.m6799a(enumC8292vH, "CreativeType is null");
        Ss2.m6799a(enumC8744Bs0, "ImpressionType is null");
        Ss2.m6799a(enumC9051Hj1, "Impression owner is null");
        if (enumC9051Hj1 == EnumC9051Hj1.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        EnumC8292vH enumC8292vH2 = EnumC8292vH.DEFINED_BY_JAVASCRIPT;
        EnumC9051Hj1 enumC9051Hj13 = EnumC9051Hj1.NATIVE;
        if (enumC8292vH == enumC8292vH2 && enumC9051Hj1 == enumC9051Hj13) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (enumC8744Bs0 == EnumC8744Bs0.DEFINED_BY_JAVASCRIPT && enumC9051Hj1 == enumC9051Hj13) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        C8112sc c8112sc = new C8112sc();
        c8112sc.f57090d = enumC8292vH;
        c8112sc.f57091e = enumC8744Bs0;
        c8112sc.f57088b = enumC9051Hj1;
        if (enumC9051Hj12 == null) {
            c8112sc.f57089c = EnumC9051Hj1.NONE;
        } else {
            c8112sc.f57089c = enumC9051Hj12;
        }
        c8112sc.f57087a = z;
        C10504cm1 c10504cm1 = this.f34775a;
        WebView presentingView = interfaceC3708X8.getPresentingView();
        String str = aVar.f34788d;
        Ss2.m6799a(c10504cm1, "Partner is null");
        Ss2.m6799a(presentingView, "WebView is null");
        if (str != null && str.length() > 256) {
            throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
        }
        Xx2 xx2 = new Xx2();
        xx2.f18150c = new ArrayList();
        xx2.f18151d = new HashMap();
        xx2.f18148a = c10504cm1;
        xx2.f18149b = presentingView;
        xx2.f18153f = EnumC0469H5.HTML;
        xx2.f18152e = str;
        if (AbstractC13019s81.f56724f.f1940a) {
            Xw2 xw2 = new Xw2(c8112sc, xx2);
            WebView presentingView2 = interfaceC3708X8.getPresentingView();
            if (!xw2.f18142g && ((View) xw2.f18139d.get()) != presentingView2) {
                xw2.f18139d = new C11825kr2(presentingView2);
                AbstractC0535I5 abstractC0535I5 = xw2.f18140e;
                abstractC0535I5.getClass();
                abstractC0535I5.f6183d = System.nanoTime();
                abstractC0535I5.f6182c = 1;
                Collection<Xw2> unmodifiableCollection = Collections.unmodifiableCollection(Px2.f12065c.f12066a);
                if (unmodifiableCollection != null && !unmodifiableCollection.isEmpty()) {
                    for (Xw2 xw22 : unmodifiableCollection) {
                        if (xw22 != xw2 && ((View) xw22.f18139d.get()) == presentingView2) {
                            xw22.f18139d.clear();
                        }
                    }
                }
            }
            return xw2;
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    /* renamed from: a */
    private void m21313a(JSONObject jSONObject) throws IllegalStateException {
        if (!this.f34777c) {
            throw new IllegalStateException(f34769o);
        }
        if (jSONObject == null) {
            throw new IllegalStateException(f34774t);
        }
    }
}

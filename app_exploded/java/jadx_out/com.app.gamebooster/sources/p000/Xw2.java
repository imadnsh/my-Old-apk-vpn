package p000;

import android.app.ActivityManager;
import android.provider.Settings;
import android.webkit.WebView;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Xw2 extends AbstractC0205D5 {

    /* renamed from: a */
    public final Xx2 f18136a;

    /* renamed from: b */
    public final C8112sc f18137b;

    /* renamed from: c */
    public final C11849kz2 f18138c;

    /* renamed from: d */
    public C11825kr2 f18139d;

    /* renamed from: e */
    public AbstractC0535I5 f18140e;

    /* renamed from: f */
    public boolean f18141f;

    /* renamed from: g */
    public boolean f18142g;

    /* renamed from: h */
    public final String f18143h;

    /* renamed from: i */
    public boolean f18144i;

    /* renamed from: j */
    public boolean f18145j;

    public Xw2(C8112sc c8112sc, Xx2 xx2) {
        AbstractC0535I5 vw2;
        String uuid = UUID.randomUUID().toString();
        this.f18138c = new C11849kz2();
        this.f18141f = false;
        this.f18142g = false;
        this.f18137b = c8112sc;
        this.f18136a = xx2;
        this.f18143h = uuid;
        this.f18139d = new C11825kr2(null);
        EnumC0469H5 enumC0469H5 = (EnumC0469H5) xx2.f18153f;
        if (enumC0469H5 == EnumC0469H5.HTML || enumC0469H5 == EnumC0469H5.JAVASCRIPT) {
            WebView webView = (WebView) xx2.f18149b;
            vw2 = new Vw2(uuid, 1);
            if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            vw2.f6184e = new C11825kr2(webView);
        } else {
            vw2 = new Ax2(uuid, Collections.unmodifiableMap((HashMap) xx2.f18151d));
        }
        this.f18140e = vw2;
        this.f18140e.mo401i();
        Px2.f12065c.f12066a.add(this);
        AbstractC0535I5 abstractC0535I5 = this.f18140e;
        C6505eZ c6505eZ = C6505eZ.f44227k;
        WebView m3422h = abstractC0535I5.m3422h();
        String str = (String) abstractC0535I5.f6181b;
        JSONObject jSONObject = new JSONObject();
        Ux2.m7542b(jSONObject, "impressionOwner", (EnumC9051Hj1) c8112sc.f57088b);
        Ux2.m7542b(jSONObject, "mediaEventsOwner", (EnumC9051Hj1) c8112sc.f57089c);
        Ux2.m7542b(jSONObject, "creativeType", (EnumC8292vH) c8112sc.f57090d);
        Ux2.m7542b(jSONObject, "impressionType", (EnumC8744Bs0) c8112sc.f57091e);
        Ux2.m7542b(jSONObject, "isolateVerificationScripts", Boolean.valueOf(c8112sc.f57087a));
        c6505eZ.m29151r(m3422h, "init", jSONObject, str);
    }

    @Override // p000.AbstractC0205D5
    /* renamed from: a */
    public final void mo1462a() {
        if (this.f18141f || this.f18140e == null) {
            return;
        }
        this.f18141f = true;
        Px2 px2 = Px2.f12065c;
        boolean z = px2.f12067b.size() > 0;
        px2.f12067b.add(this);
        if (!z) {
            C8389wm m35505c = C8389wm.m35505c();
            m35505c.getClass();
            C14127yx2 c14127yx2 = C14127yx2.f61523e;
            c14127yx2.f61531d = m35505c;
            c14127yx2.f61529b = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            boolean z2 = runningAppProcessInfo.importance == 100 || c14127yx2.mo31821d();
            c14127yx2.f61530c = z2;
            c14127yx2.mo31820a(z2);
            Fe2.f4435g.getClass();
            Fe2.m2326b();
            Ey2 ey2 = (Ey2) m35505c.f59951d;
            ey2.f3887h.submit(new K82(ey2, 9));
            ey2.f3881b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, ey2);
        }
        float f = C8389wm.m35505c().f59949b;
        AbstractC0535I5 abstractC0535I5 = this.f18140e;
        C6505eZ.f44227k.m29151r(abstractC0535I5.m3422h(), "setDeviceVolume", Float.valueOf(f), (String) abstractC0535I5.f6181b);
        AbstractC0535I5 abstractC0535I52 = this.f18140e;
        Date date = Qw2.f12798f.f12800b;
        abstractC0535I52.m3420e(date != null ? (Date) date.clone() : null);
        this.f18140e.mo399c(this, this.f18136a);
    }
}

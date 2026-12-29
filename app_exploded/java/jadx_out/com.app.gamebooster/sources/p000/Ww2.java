package p000;

import android.app.ActivityManager;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Ww2 extends AbstractC0138C5 {

    /* renamed from: a */
    public final C0333F5 f17304a;

    /* renamed from: b */
    public final C0269E5 f17305b;

    /* renamed from: d */
    public C11825kr2 f17307d;

    /* renamed from: e */
    public AbstractC0535I5 f17308e;

    /* renamed from: h */
    public final String f17311h;

    /* renamed from: i */
    public boolean f17312i;

    /* renamed from: j */
    public boolean f17313j;

    /* renamed from: c */
    public final ArrayList f17306c = new ArrayList();

    /* renamed from: f */
    public boolean f17309f = false;

    /* renamed from: g */
    public boolean f17310g = false;

    static {
        Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public Ww2(C0269E5 c0269e5, C0333F5 c0333f5) {
        AbstractC0535I5 dw2;
        this.f17305b = c0269e5;
        this.f17304a = c0333f5;
        String uuid = UUID.randomUUID().toString();
        this.f17311h = uuid;
        this.f17307d = new C11825kr2(null);
        EnumC0398G5 enumC0398G5 = c0333f5.f3972g;
        if (enumC0398G5 == EnumC0398G5.HTML || enumC0398G5 == EnumC0398G5.JAVASCRIPT) {
            WebView webView = c0333f5.f3967b;
            dw2 = new Dw2(uuid, 0);
            if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            dw2.f6184e = new C11825kr2(webView);
        } else {
            dw2 = new C11843kx2(uuid, Collections.unmodifiableMap(c0333f5.f3969d));
        }
        this.f17308e = dw2;
        this.f17308e.mo401i();
        Vx2.f16595c.f16596a.add(this);
        AbstractC0535I5 abstractC0535I5 = this.f17308e;
        C8364wN c8364wN = C8364wN.f59691n;
        WebView m3422h = abstractC0535I5.m3422h();
        String str = (String) abstractC0535I5.f6181b;
        JSONObject jSONObject = new JSONObject();
        Wx2.m8088b(jSONObject, "impressionOwner", c0269e5.f3128a);
        Wx2.m8088b(jSONObject, "mediaEventsOwner", c0269e5.f3129b);
        Wx2.m8088b(jSONObject, "creativeType", c0269e5.f3131d);
        Wx2.m8088b(jSONObject, "impressionType", c0269e5.f3132e);
        Wx2.m8088b(jSONObject, "isolateVerificationScripts", Boolean.valueOf(c0269e5.f3130c));
        c8364wN.m35383j(m3422h, "init", jSONObject, str);
    }

    @Override // p000.AbstractC0138C5
    /* renamed from: a */
    public final void mo1003a(View view) {
        if (this.f17310g) {
            return;
        }
        Ts2.m7151a(view, "AdView is null");
        if (((View) this.f17307d.get()) == view) {
            return;
        }
        this.f17307d = new C11825kr2(view);
        AbstractC0535I5 abstractC0535I5 = this.f17308e;
        abstractC0535I5.getClass();
        abstractC0535I5.f6183d = System.nanoTime();
        abstractC0535I5.f6182c = 1;
        Collection<Ww2> unmodifiableCollection = Collections.unmodifiableCollection(Vx2.f16595c.f16596a);
        if (unmodifiableCollection == null || unmodifiableCollection.isEmpty()) {
            return;
        }
        for (Ww2 ww2 : unmodifiableCollection) {
            if (ww2 != this && ((View) ww2.f17307d.get()) == view) {
                ww2.f17307d.clear();
            }
        }
    }

    @Override // p000.AbstractC0138C5
    /* renamed from: b */
    public final void mo1004b() {
        if (this.f17309f) {
            return;
        }
        this.f17309f = true;
        Vx2 vx2 = Vx2.f16595c;
        boolean z = vx2.f16597b.size() > 0;
        vx2.f16597b.add(this);
        if (!z) {
            C8389wm m35504b = C8389wm.m35504b();
            m35504b.getClass();
            C11680jx2 c11680jx2 = C11680jx2.f50500e;
            c11680jx2.f61531d = m35504b;
            c11680jx2.f61529b = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            boolean z2 = runningAppProcessInfo.importance == 100 || c11680jx2.mo31821d();
            c11680jx2.f61530c = z2;
            c11680jx2.mo31820a(z2);
            Ee2.f3543g.getClass();
            Ee2.m1934b();
            By2 by2 = (By2) m35504b.f59951d;
            by2.f1458e = by2.m944a();
            by2.m945b();
            by2.f1454a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, by2);
        }
        float f = C8389wm.m35504b().f59949b;
        AbstractC0535I5 abstractC0535I5 = this.f17308e;
        C8364wN.f59691n.m35383j(abstractC0535I5.m3422h(), "setDeviceVolume", Float.valueOf(f), (String) abstractC0535I5.f6181b);
        AbstractC0535I5 abstractC0535I52 = this.f17308e;
        Date date = Cw2.f2313f.f2315b;
        abstractC0535I52.m3420e(date != null ? (Date) date.clone() : null);
        this.f17308e.mo3417a(this, this.f17304a);
    }
}

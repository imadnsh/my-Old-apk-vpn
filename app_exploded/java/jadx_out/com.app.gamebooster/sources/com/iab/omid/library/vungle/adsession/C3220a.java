package com.iab.omid.library.vungle.adsession;

import android.view.View;
import com.iab.omid.library.vungle.attestation.C3223c;
import com.iab.omid.library.vungle.internal.C3240a;
import com.iab.omid.library.vungle.internal.C3242c;
import com.iab.omid.library.vungle.internal.C3244e;
import com.iab.omid.library.vungle.internal.C3245f;
import com.iab.omid.library.vungle.internal.C3246g;
import com.iab.omid.library.vungle.internal.C3248i;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import com.iab.omid.library.vungle.publisher.C3259a;
import com.iab.omid.library.vungle.publisher.C3260b;
import com.iab.omid.library.vungle.utils.C3267g;
import com.iab.omid.library.vungle.weakreference.C3282a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.adsession.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C3220a extends AdSession {

    /* renamed from: a */
    private final AdSessionContext f27767a;

    /* renamed from: b */
    private final AdSessionConfiguration f27768b;

    /* renamed from: c */
    private final C3245f f27769c;

    /* renamed from: d */
    private C3282a f27770d;

    /* renamed from: e */
    private AdSessionStatePublisher f27771e;

    /* renamed from: f */
    private boolean f27772f;

    /* renamed from: g */
    private boolean f27773g;

    /* renamed from: h */
    private final String f27774h;

    /* renamed from: i */
    private boolean f27775i;

    /* renamed from: j */
    private boolean f27776j;

    /* renamed from: k */
    private PossibleObstructionListener f27777k;

    /* renamed from: l */
    private final AdSessionViewTracker f27778l;

    public C3220a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    /* renamed from: a */
    private void m17156a() {
        if (this.f27775i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* renamed from: b */
    private void m17158b() {
        if (this.f27776j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f27773g) {
            return;
        }
        this.f27769c.m17257a(view, friendlyObstructionPurpose, str);
    }

    /* renamed from: c */
    public String m17162c() {
        return this.f27774h;
    }

    /* renamed from: d */
    public AdSessionStatePublisher m17163d() {
        return this.f27771e;
    }

    /* renamed from: e */
    public View m17164e() {
        return this.f27770d.get();
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f27773g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C3267g.m17403a(errorType, "Error type is null");
        C3267g.m17405a(str, "Message is null");
        m17163d().m17320a(errorType, str);
    }

    /* renamed from: f */
    public List<C3244e> m17165f() {
        return this.f27769c.m17256a();
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void finish() {
        if (this.f27773g) {
            return;
        }
        this.f27778l.stopTracking();
        this.f27770d.clear();
        removeAllFriendlyObstructions();
        this.f27773g = true;
        m17163d().m17337f();
        C3242c.m17233c().m17237b(this);
        m17163d().mo17329b();
        this.f27771e = null;
        this.f27777k = null;
    }

    /* renamed from: g */
    public boolean m17166g() {
        return this.f27777k != null;
    }

    /* renamed from: h */
    public boolean m17167h() {
        return this.f27772f && !this.f27773g;
    }

    /* renamed from: i */
    public boolean m17168i() {
        return this.f27773g;
    }

    /* renamed from: j */
    public boolean m17169j() {
        return this.f27768b.isNativeImpressionOwner();
    }

    /* renamed from: k */
    public boolean m17170k() {
        return this.f27768b.isNativeMediaEventsOwner();
    }

    /* renamed from: l */
    public boolean m17171l() {
        return this.f27772f;
    }

    /* renamed from: m */
    public void m17172m() {
        m17156a();
        m17163d().m17338g();
        this.f27775i = true;
    }

    /* renamed from: n */
    public void m17173n() {
        m17158b();
        m17163d().m17339h();
        this.f27776j = true;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f27773g || m17164e() == view) {
            return;
        }
        this.f27778l.trackView(view);
        m17159b(view);
        m17163d().m17315a();
        m17157a(view);
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f27773g) {
            return;
        }
        this.f27769c.m17258b();
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f27773g) {
            return;
        }
        this.f27769c.m17259c(view);
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f27777k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void start() {
        if (this.f27772f || this.f27771e == null) {
            return;
        }
        this.f27772f = true;
        C3242c.m17233c().m17238c(this);
        this.f27771e.m17316a(C3248i.m17283c().m17285b());
        this.f27771e.m17327a(C3240a.m17224a().m17228b());
        this.f27771e.m17331b(C3223c.m17180a(C3246g.m17260b().m17261a()).m17182a());
        this.f27771e.mo17321a(this, this.f27767a);
    }

    public C3220a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f27769c = new C3245f();
        this.f27772f = false;
        this.f27773g = false;
        this.f27778l = new AdSessionViewTracker();
        this.f27768b = adSessionConfiguration;
        this.f27767a = adSessionContext;
        this.f27774h = str;
        m17159b(null);
        this.f27771e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C3259a(str, adSessionContext.getWebView()) : new C3260b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f27771e.mo17340i();
        C3242c.m17233c().m17235a(this);
        this.f27771e.m17319a(adSessionConfiguration);
    }

    /* renamed from: a */
    private void m17157a(View view) {
        Collection<C3220a> m17236b = C3242c.m17233c().m17236b();
        if (m17236b == null || m17236b.isEmpty()) {
            return;
        }
        for (C3220a c3220a : m17236b) {
            if (c3220a != this && c3220a.m17164e() == view) {
                c3220a.f27770d.clear();
            }
        }
    }

    /* renamed from: b */
    private void m17159b(View view) {
        this.f27770d = new C3282a(view);
    }

    /* renamed from: a */
    public void m17160a(List<C3282a> list) {
        if (m17166g()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C3282a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f27777k.onPossibleObstructionsDetected(this.f27774h, arrayList);
        }
    }

    /* renamed from: a */
    public void m17161a(JSONObject jSONObject) {
        m17158b();
        m17163d().m17332b(jSONObject);
        this.f27776j = true;
    }
}

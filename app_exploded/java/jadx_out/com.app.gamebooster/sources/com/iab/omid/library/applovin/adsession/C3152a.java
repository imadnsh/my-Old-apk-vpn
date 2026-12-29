package com.iab.omid.library.applovin.adsession;

import android.view.View;
import com.iab.omid.library.applovin.attestation.C3155c;
import com.iab.omid.library.applovin.internal.C3171a;
import com.iab.omid.library.applovin.internal.C3173c;
import com.iab.omid.library.applovin.internal.C3175e;
import com.iab.omid.library.applovin.internal.C3176f;
import com.iab.omid.library.applovin.internal.C3177g;
import com.iab.omid.library.applovin.internal.C3179i;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.publisher.C3189a;
import com.iab.omid.library.applovin.publisher.C3190b;
import com.iab.omid.library.applovin.utils.C3197g;
import com.iab.omid.library.applovin.weakreference.C3212a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.adsession.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3152a extends AdSession {

    /* renamed from: a */
    private final AdSessionContext f27600a;

    /* renamed from: b */
    private final AdSessionConfiguration f27601b;

    /* renamed from: c */
    private final C3176f f27602c;

    /* renamed from: d */
    private C3212a f27603d;

    /* renamed from: e */
    private AdSessionStatePublisher f27604e;

    /* renamed from: f */
    private boolean f27605f;

    /* renamed from: g */
    private boolean f27606g;

    /* renamed from: h */
    private final String f27607h;

    /* renamed from: i */
    private boolean f27608i;

    /* renamed from: j */
    private boolean f27609j;

    /* renamed from: k */
    private PossibleObstructionListener f27610k;

    public C3152a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    /* renamed from: a */
    private void m16844a() {
        if (this.f27608i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* renamed from: b */
    private void m16846b() {
        if (this.f27609j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f27606g) {
            return;
        }
        this.f27602c.m16943a(view, friendlyObstructionPurpose, str);
    }

    /* renamed from: c */
    public String m16850c() {
        return this.f27607h;
    }

    /* renamed from: d */
    public AdSessionStatePublisher m16851d() {
        return this.f27604e;
    }

    /* renamed from: e */
    public View m16852e() {
        return this.f27603d.get();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f27606g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C3197g.m17078a(errorType, "Error type is null");
        C3197g.m17080a(str, "Message is null");
        m16851d().m17004a(errorType, str);
    }

    /* renamed from: f */
    public List<C3175e> m16853f() {
        return this.f27602c.m16942a();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void finish() {
        if (this.f27606g) {
            return;
        }
        this.f27603d.clear();
        removeAllFriendlyObstructions();
        this.f27606g = true;
        m16851d().m17021f();
        C3173c.m16920c().m16924b(this);
        m16851d().mo17013b();
        this.f27604e = null;
        this.f27610k = null;
    }

    /* renamed from: g */
    public boolean m16854g() {
        return this.f27610k != null;
    }

    /* renamed from: h */
    public boolean m16855h() {
        return this.f27605f && !this.f27606g;
    }

    /* renamed from: i */
    public boolean m16856i() {
        return this.f27606g;
    }

    /* renamed from: j */
    public boolean m16857j() {
        return this.f27601b.isNativeImpressionOwner();
    }

    /* renamed from: k */
    public boolean m16858k() {
        return this.f27601b.isNativeMediaEventsOwner();
    }

    /* renamed from: l */
    public boolean m16859l() {
        return this.f27605f;
    }

    /* renamed from: m */
    public void m16860m() {
        m16844a();
        m16851d().m17022g();
        this.f27608i = true;
    }

    /* renamed from: n */
    public void m16861n() {
        m16846b();
        m16851d().m17023h();
        this.f27609j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f27606g || m16852e() == view) {
            return;
        }
        m16847b(view);
        m16851d().m16999a();
        m16845a(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f27606g) {
            return;
        }
        this.f27602c.m16944b();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f27606g) {
            return;
        }
        this.f27602c.m16945c(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f27610k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void start() {
        if (this.f27605f || this.f27604e == null) {
            return;
        }
        this.f27605f = true;
        C3173c.m16920c().m16925c(this);
        this.f27604e.m17000a(C3179i.m16969c().m16971b());
        this.f27604e.m17011a(C3171a.m16911a().m16915b());
        this.f27604e.m17015b(C3155c.m16868a(C3177g.m16946b().m16947a()).m16870a());
        this.f27604e.mo17005a(this, this.f27600a);
    }

    public C3152a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f27602c = new C3176f();
        this.f27605f = false;
        this.f27606g = false;
        this.f27601b = adSessionConfiguration;
        this.f27600a = adSessionContext;
        this.f27607h = str;
        m16847b(null);
        this.f27604e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C3189a(str, adSessionContext.getWebView()) : new C3190b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f27604e.mo17024i();
        C3173c.m16920c().m16922a(this);
        this.f27604e.m17003a(adSessionConfiguration);
    }

    /* renamed from: a */
    private void m16845a(View view) {
        Collection<C3152a> m16923b = C3173c.m16920c().m16923b();
        if (m16923b == null || m16923b.isEmpty()) {
            return;
        }
        for (C3152a c3152a : m16923b) {
            if (c3152a != this && c3152a.m16852e() == view) {
                c3152a.f27603d.clear();
            }
        }
    }

    /* renamed from: b */
    private void m16847b(View view) {
        this.f27603d = new C3212a(view);
    }

    /* renamed from: a */
    public void m16848a(List<C3212a> list) {
        if (m16854g()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C3212a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f27610k.onPossibleObstructionsDetected(this.f27607h, arrayList);
        }
    }

    /* renamed from: a */
    public void m16849a(JSONObject jSONObject) {
        m16846b();
        m16851d().m17016b(jSONObject);
        this.f27609j = true;
    }
}

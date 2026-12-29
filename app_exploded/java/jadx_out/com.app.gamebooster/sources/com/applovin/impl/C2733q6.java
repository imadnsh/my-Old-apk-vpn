package com.applovin.impl;

import com.applovin.impl.C2609i6;
import com.applovin.impl.C2827u7;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashSet;

/* renamed from: com.applovin.impl.q6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class C2733q6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final AbstractC2864y7 f25328g;

    /* renamed from: h */
    private final AppLovinAdLoadListener f25329h;

    public C2733q6(AbstractC2864y7 abstractC2864y7, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        super("TaskRenderVastAd", c2782l);
        this.f25329h = appLovinAdLoadListener;
        this.f25328g = abstractC2864y7;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Rendering VAST ad...");
        }
        int size = this.f25328g.m15814a().size();
        HashSet hashSet = new HashSet(size);
        HashSet hashSet2 = new HashSet(size);
        String str = "";
        C2561d8 c2561d8 = null;
        C2601h8 c2601h8 = null;
        C2855x7 c2855x7 = null;
        C2846w7 c2846w7 = null;
        String str2 = "";
        for (C2818t8 c2818t8 : this.f25328g.m15814a()) {
            C2818t8 m15246b = c2818t8.m15246b(AbstractC2591g8.m12455b(c2818t8) ? "Wrapper" : "InLine");
            if (m15246b != null) {
                C2818t8 m15246b2 = m15246b.m15246b("AdSystem");
                if (m15246b2 != null) {
                    c2561d8 = C2561d8.m12118a(m15246b2, c2561d8, this.f25138a);
                }
                str = AbstractC2591g8.m12442a(m15246b, "AdTitle", str);
                str2 = AbstractC2591g8.m12442a(m15246b, "Description", str2);
                AbstractC2591g8.m12448a(m15246b.m15244a("Impression"), hashSet, this.f25328g, this.f25138a);
                C2818t8 m15248c = m15246b.m15248c("ViewableImpression");
                if (m15248c != null) {
                    AbstractC2591g8.m12448a(m15248c.m15244a("Viewable"), hashSet, this.f25328g, this.f25138a);
                }
                C2818t8 m15246b3 = m15246b.m15246b("AdVerifications");
                if (m15246b3 != null) {
                    c2846w7 = C2846w7.m15510a(m15246b3, c2846w7, this.f25328g, this.f25138a);
                }
                AbstractC2591g8.m12448a(m15246b.m15244a("Error"), hashSet2, this.f25328g, this.f25138a);
                C2818t8 m15248c2 = m15246b.m15248c("Creatives");
                if (m15248c2 != null) {
                    for (C2818t8 c2818t82 : m15248c2.m15247b()) {
                        C2818t8 m15248c3 = c2818t82.m15248c("Linear");
                        if (m15248c3 != null) {
                            c2601h8 = C2601h8.m12524a(m15248c3, c2601h8, this.f25328g, this.f25138a);
                        } else {
                            C2818t8 m15246b4 = c2818t82.m15246b("CompanionAds");
                            if (m15246b4 != null) {
                                C2818t8 m15246b5 = m15246b4.m15246b("Companion");
                                if (m15246b5 != null) {
                                    c2855x7 = C2855x7.m15686a(m15246b5, c2855x7, this.f25328g, this.f25138a);
                                }
                            } else if (C2803p.m15039a()) {
                                this.f25140c.m15053b(this.f25139b, "Received and will skip rendering for an unidentified creative: " + c2818t82);
                            }
                        }
                    }
                }
            } else if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Did not find wrapper or inline response for node: " + c2818t8);
            }
        }
        C2827u7 m15361a = new C2827u7.b().m15355a(this.f25138a).m15360a(this.f25328g.m15815b()).m15364b(this.f25328g.m15818e()).m15352a(this.f25328g.m15816c()).m15362b(str).m15358a(str2).m15353a(c2561d8).m15354a(c2601h8).m15357a(c2855x7).m15356a(c2846w7).m15363b(hashSet).m15356a(c2846w7).m15359a(hashSet2).m15361a();
        EnumC2873z7 m12457c = AbstractC2591g8.m12457c(m15361a);
        if (m12457c != null) {
            AbstractC2591g8.m12447a(this.f25328g, this.f25329h, m12457c, -6, this.f25138a);
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Finished rendering VAST ad: " + m15361a);
        }
        m15361a.getAdEventTracker().m12819e();
        this.f25138a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2752s5(m15361a, this.f25138a, this.f25329h), C2609i6.b.CACHING);
    }
}

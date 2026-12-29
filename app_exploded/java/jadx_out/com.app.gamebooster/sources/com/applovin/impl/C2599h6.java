package com.applovin.impl;

import android.app.Activity;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p000.C10502cl2;
import p000.Zn2;

/* renamed from: com.applovin.impl.h6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2599h6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final C2782l f24380g;

    public C2599h6(C2782l c2782l) {
        super("TaskInitializeSdk", c2782l, true);
        this.f24380g = c2782l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12514a(boolean z, C2812t2 c2812t2, Exception exc) {
        if (exc != null) {
            this.f24380g.m14617E().m14054a("license_validation", exc);
        }
        this.f24380g.m14706s0().m12641a(new C2863y6(this.f24380g, c2812t2, exc));
    }

    /* renamed from: g */
    private void m12519g() {
        String str;
        boolean m12111c = this.f24380g.m14702q0().m12111c();
        Map m14808p = this.f24380g.m14612B().m14808p();
        Map m14798N = this.f24380g.m14612B().m14798N();
        String m15384a = m12111c ? this.f24380g.m14612B().m14806f().m15384a() : "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (m12111c) {
            str = m14808p.get("idfv") + " (use this for test devices)";
        } else {
            str = "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        }
        C2868z2 c2868z2 = new C2868z2();
        c2868z2.m15838a().m15844a("=====AppLovin SDK=====");
        c2868z2.m15844a("===SDK Versions===").m15845a("Version", AppLovinSdk.VERSION).m15845a("Plugin Version", this.f24380g.m14652a(C2548c5.f23578T3)).m15845a("Ad Review Version", C2612j.m12675b()).m15845a("OM SDK Version", this.f24380g.m14684g0().m13604c());
        c2868z2.m15844a("===Device Info===").m15845a("OS", AbstractC2817t7.m15218d()).m15845a(IronSourceConstants.TYPE_GAID, m15384a).m15845a("App Set ID", str).m15845a("Model", m14808p.get(C4933c7.f34604B)).m15845a("Locale", m14808p.get("locale")).m15845a("Emulator", m14808p.get("sim")).m15845a("Tablet", m14808p.get("is_tablet"));
        c2868z2.m15844a("===App Info===").m15845a("Application ID", m14798N.get(C5126m4.i.f35952Y)).m15845a("Target SDK", m14798N.get("target_sdk"));
        c2868z2.m15844a("===SDK Settings===").m15845a("SDK Key", this.f24380g.m14692k0()).m15845a("Mediation Provider", this.f24380g.m14647X()).m15845a("TG", C2754s7.m14124a(this.f24380g)).m15845a("MD", this.f24380g.m14652a(C2548c5.f23799t)).m15845a("Test Mode On", Boolean.valueOf(this.f24380g.m14710u0().m12941c())).m15845a("Verbose Logging On", Boolean.valueOf(m12111c));
        c2868z2.m15844a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").m15844a(AbstractC2727q0.m13765a(m13514a()));
        c2868z2.m15844a("===MAX Terms and Privcay Policy Flow===");
        C2830v0 m14717y = this.f24380g.m14717y();
        boolean m15416j = m14717y.m15416j();
        c2868z2.m15845a("Enabled", Boolean.valueOf(m15416j));
        if (m15416j) {
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.f24380g.m14713w().getConsentFlowUserGeography();
            AppLovinSdkConfiguration.ConsentFlowUserGeography m15410d = m14717y.m15410d();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography2 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            String str2 = "Other";
            c2868z2.m15845a("Consent Flow Geography", consentFlowUserGeography == consentFlowUserGeography2 ? "GDPR" : consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "Unknown");
            if (AbstractC2817t7.m15214c(this.f24380g)) {
                if (m15410d == consentFlowUserGeography2) {
                    str2 = "GDPR";
                } else if (consentFlowUserGeography != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) {
                    str2 = "None";
                }
                c2868z2.m15845a("Debug User Geography", str2);
            }
        }
        c2868z2.m15845a("Privacy Policy URI", m14717y.m15412f()).m15845a("Terms of Service URI", m14717y.m15414h());
        c2868z2.m15844a("===CMP (CONSENT MANAGEMENT PLATFORM)===").m15844a(this.f24380g.m14708t0().m12300i());
        c2868z2.m15838a();
        C2803p.m15045g("AppLovinSdk", c2868z2.toString());
    }

    /* renamed from: h */
    private void m12520h() {
        Long l = (Long) this.f24380g.m14652a(C2548c5.f23844y);
        if (l.longValue() < 0) {
            return;
        }
        Boolean bool = (Boolean) C2578f5.m12269a(C2568e5.f24015i, Boolean.FALSE, C2782l.m14609p());
        Boolean bool2 = (Boolean) this.f24380g.m14652a(C2548c5.f23852z);
        if (!bool.booleanValue() || bool2.booleanValue()) {
            this.f24380g.m14634P().m14059a(l.longValue()).m15673a(this.f24380g.m14706s0().m12638a("lv_task"), new C10502cl2(this, 12));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0171, code lost:
    
        if (r12.f24380g.m14616D0() != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x01dd, code lost:
    
        r5.append(r2);
        r5.append(" in ");
        r5.append(java.lang.System.currentTimeMillis() - r6);
        p000.AbstractC13186t92.m34601s(r5, "ms", r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x01ee, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01dc, code lost:
    
        r2 = "succeeded";
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01da, code lost:
    
        if (r12.f24380g.m14616D0() != false) goto L46;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2599h6.run():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m12515e() {
        this.f24380g.m14642U().m13363a(this.f24380g.m14679e().m11864b());
    }

    /* renamed from: f */
    private void m12517f() {
        if (this.f24380g.m14642U().m13368c()) {
            return;
        }
        Activity m14714w0 = this.f24380g.m14714w0();
        if (m14714w0 != null) {
            this.f24380g.m14642U().m13363a(m14714w0);
            return;
        }
        this.f24380g.m14617E().m12563a(C2595h2.f24263O0, this.f25139b + ":maybeInitializeAdapters()");
        this.f24380g.m14706s0().m12643a(new C2854x6(this.f24380g, true, "initializeAdapters", new Zn2(this, 24)), C2609i6.b.CORE, TimeUnit.SECONDS.toMillis(1L));
    }
}

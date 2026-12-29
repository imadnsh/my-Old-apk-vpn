package com.safedk.android.analytics.brandsafety;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;

/* renamed from: com.safedk.android.analytics.brandsafety.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5628o extends C5573c {

    /* renamed from: W */
    public boolean f40503W;

    /* renamed from: X */
    Set<String> f40504X;

    /* renamed from: Y */
    boolean f40505Y;

    /* renamed from: Z */
    boolean f40506Z;

    /* renamed from: aa */
    long f40507aa;

    /* renamed from: ab */
    boolean f40508ab;

    /* renamed from: ac */
    public String f40509ac;

    /* renamed from: ad */
    public String f40510ad;

    /* renamed from: ae */
    public long f40511ae;

    /* renamed from: af */
    public boolean f40512af;

    /* renamed from: ag */
    public long f40513ag;

    /* renamed from: ah */
    public BrandSafetyUtils.ScreenShotOrientation f40514ah;

    /* renamed from: ai */
    public boolean f40515ai;

    /* renamed from: aj */
    public C5621h f40516aj;

    /* renamed from: ak */
    public boolean f40517ak;

    /* renamed from: al */
    public ScheduledFuture<?> f40518al;

    /* renamed from: am */
    public boolean f40519am;

    /* renamed from: an */
    public boolean f40520an;

    /* renamed from: ao */
    public boolean f40521ao;

    /* renamed from: ap */
    public boolean f40522ap;

    /* renamed from: aq */
    public WeakReference<Activity> f40523aq;

    /* renamed from: ar */
    boolean f40524ar;

    /* renamed from: as */
    String f40525as;

    /* renamed from: at */
    boolean f40526at;

    /* renamed from: au */
    public final Object f40527au;

    /* renamed from: av */
    public final Object f40528av;

    /* renamed from: aw */
    public Map<Integer, Long> f40529aw;

    /* renamed from: H */
    public boolean m26537H() {
        return this.f40524ar;
    }

    /* renamed from: g */
    public void m26544g(boolean z) {
        this.f40524ar = z;
    }

    public C5628o(String str, int i, Bundle bundle) {
        super(i, bundle, null, str, null, BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED, BrandSafetyUtils.AdType.INTERSTITIAL);
        this.f40503W = false;
        this.f40505Y = true;
        this.f40506Z = true;
        this.f40508ab = false;
        this.f40509ac = null;
        this.f40510ad = null;
        this.f40511ae = 0L;
        this.f40512af = false;
        this.f40513ag = 0L;
        this.f40514ah = BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED;
        this.f40515ai = false;
        this.f40516aj = null;
        this.f40517ak = false;
        this.f40518al = null;
        this.f40519am = false;
        this.f40520an = false;
        this.f40521ao = false;
        this.f40522ap = true;
        this.f40524ar = false;
        this.f40525as = null;
        this.f40526at = false;
        this.f40527au = new Object();
        this.f40528av = new Object();
        this.f40529aw = new LinkedHashMap();
        this.f40504X = new HashSet();
        if (str != null) {
            this.f40517ak = CreativeInfoManager.m25904a(str, AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.C5573c
    /* renamed from: c */
    protected boolean mo25737c(String str) {
        C5625l c5625l;
        Logger.m26788d(C5573c.f39123a, "setClickUrl started, url = ", str);
        boolean mo25737c = super.mo25737c(str);
        C5625l i = m25747i();
        if (m25744f() && CreativeInfoManager.m25904a(m25735c(), AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false) && !mo25737c && this.f39169x == null && i != null) {
            Logger.m26788d(C5573c.f39123a, "setClickUrl multi, stage : ", Integer.valueOf(this.f40529aw.size()), " , imp list ", Integer.valueOf(m25745g().size()), ", currentClickUrlCandidate.ts : ", Long.valueOf(this.f40516aj.f40353a), ", impression switch ts ", this.f40529aw);
            if (this.f40529aw.size() < m25745g().size()) {
                C5625l c5625l2 = m25745g().get(this.f40529aw.size());
                if (c5625l2 != null && c5625l2.m26523j() != null && i.m26523j().m26359an()) {
                    c5625l2.m26523j().m26339a(str, false);
                    c5625l2.m26510a(true);
                    Logger.printFullVerboseLog(C5573c.f39123a, "setClickUrl multi , impressionInfo  : ", c5625l2, ", click url set to ", str, " , info address : ", BrandSafetyUtils.m25366a(c5625l2));
                    return true;
                }
                return mo25737c;
            }
            if (this.f40529aw.size() >= m25745g().size()) {
                Logger.m26788d(C5573c.f39123a, "setClickUrl multi, end-card reached, this.currentClickUrlCandidate : ", this.f40516aj);
                String m25870a = CreativeInfoManager.m25870a(m25735c(), AdNetworkConfiguration.FULL_SCREEN_MULTI_VIEW_TAG_AD_SPECIFIC, (String) null);
                if (m25870a != null && this.f40516aj != null && this.f40516aj.f40356d != null && C5672n.m26989b(this.f40516aj.f40356d, m25870a)) {
                    String m26994c = C5672n.m26994c(this.f40516aj.f40356d, m25870a);
                    Logger.m26788d(C5573c.f39123a, "setClickUrl multi, end-card item = ", m26994c);
                    if (m26994c != null) {
                        String replace = this.f40516aj.f40356d.replace(m26994c, "");
                        if (C5672n.m27012k(replace) && (c5625l = m25745g().get(Integer.valueOf(replace).intValue())) != null && c5625l.m26523j() != null && i.m26523j().m26359an()) {
                            c5625l.m26523j().m26339a(str, false);
                            c5625l.m26510a(true);
                            Logger.printFullVerboseLog(C5573c.f39123a, "setClickUrl multi, end-card impressionInfo  : ", c5625l, ", click url set to ", str, ", clicked : ", Boolean.valueOf(c5625l.m26511a()), " , info address : ", BrandSafetyUtils.m25366a(this));
                            return true;
                        }
                    }
                }
            }
        }
        return mo25737c;
    }

    public C5628o(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        super(str, str2, str3, screenShotOrientation, str4, BrandSafetyUtils.AdType.INTERSTITIAL);
        this.f40503W = false;
        this.f40505Y = true;
        this.f40506Z = true;
        this.f40508ab = false;
        this.f40509ac = null;
        this.f40510ad = null;
        this.f40511ae = 0L;
        this.f40512af = false;
        this.f40513ag = 0L;
        this.f40514ah = BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED;
        this.f40515ai = false;
        this.f40516aj = null;
        this.f40517ak = false;
        this.f40518al = null;
        this.f40519am = false;
        this.f40520an = false;
        this.f40521ao = false;
        this.f40522ap = true;
        this.f40524ar = false;
        this.f40525as = null;
        this.f40526at = false;
        this.f40527au = new Object();
        this.f40528av = new Object();
        this.f40529aw = new LinkedHashMap();
        this.f39162q = str5;
    }

    /* renamed from: I */
    public void m26538I() {
        this.f40505Y = true;
    }

    @Override // com.safedk.android.analytics.brandsafety.C5573c
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("maxSdk: ");
        sb.append(this.f39167v != null ? this.f39167v : "");
        sb.append(", activity address: ");
        sb.append(this.f39136B != null ? this.f39136B : "");
        sb.append(", view address: ");
        sb.append(this.f39145K != null ? this.f39145K : "");
        sb.append(", interstitial activity name: ");
        sb.append(this.f40510ad != null ? this.f40510ad : "");
        sb.append(", eventId: ");
        sb.append(this.f39146L != null ? this.f39146L : "");
        sb.append(", isAdFinished: ");
        sb.append(this.f39154U);
        sb.append(", number of CIs: ");
        sb.append(m25749k().size());
        return sb.toString();
    }

    /* renamed from: J */
    public boolean m26539J() {
        return ((this.f40523aq == null || this.f40523aq.get() == null) && (!this.f40517ak || m25748j() == null || m25748j().m26380f() == null)) ? false : true;
    }

    /* renamed from: K */
    public View m26540K() {
        if (this.f40523aq != null && this.f40523aq.get() != null) {
            return this.f40523aq.get().getWindow().getDecorView().findViewById(R.id.content);
        }
        if (this.f40517ak && m25748j() != null) {
            return m25748j().m26380f();
        }
        return null;
    }

    /* renamed from: a */
    public void m26542a(String str, boolean z) {
        if (str != null) {
            if (this.f40525as == null) {
                this.f40525as = str;
                return;
            }
            if (!z || !this.f40525as.contains(str)) {
                this.f40525as += C5626m.f40460ac + str;
            }
        }
    }

    /* renamed from: L */
    public void m26541L() {
        m25738d(this.f40525as);
    }

    /* renamed from: e */
    public void m26543e(String str) {
        m25747i().f40416k = true;
        this.f40526at = true;
        m25732b(C5626m.f40480p, new C5626m.a(C5626m.f40446P, str));
    }
}

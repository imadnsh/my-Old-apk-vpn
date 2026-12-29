package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.C12890rN0;

/* renamed from: com.ironsource.Gg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3411Gg {

    /* renamed from: a */
    private final C3503M0 f28549a;

    public C3411Gg(C3503M0 c3503m0) {
        this.f28549a = c3503m0;
    }

    /* renamed from: a */
    public void m18450a(int i, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", Integer.valueOf(i));
        hashMap.put("reason", str);
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str2);
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_NOTIFICATION_ERROR, hashMap);
    }

    /* renamed from: b */
    public void m18469b(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", Integer.valueOf(i));
        hashMap.put("reason", str);
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_LOAD_FAILED, hashMap);
    }

    /* renamed from: c */
    public void m18471c() {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_SHOW, null);
    }

    /* renamed from: d */
    public void m18473d() {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_SHOW_SUCCESS, null);
    }

    /* renamed from: e */
    public void m18475e(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_RESUME, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: f */
    public void m18476f(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_ILLEGAL_STATE, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: g */
    public void m18477g(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_INTERNAL_ERROR, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: h */
    public void m18478h(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_LOAD_SKIPPED, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: i */
    public void m18479i(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: j */
    public void m18480j(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: k */
    public void m18481k(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: l */
    public void m18482l(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_CLOSED, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: m */
    public void m18483m(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: n */
    public void m18484n(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: o */
    public void m18485o(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: p */
    public void m18486p(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: q */
    public void m18487q(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_OPENED, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: r */
    public void m18488r(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_RELOAD_FAILED, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: s */
    public void m18489s(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_RELOAD_SUCCESS, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: t */
    public void m18490t(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: u */
    public void m18491u(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_UNEXPECTED_TIMEOUT, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: v */
    public void m18492v(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_WATERFALL_OVERHEAD, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: c */
    public void m18472c(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_BN_RELOAD_EXCEPTION, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: d */
    public void m18474d(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_PAUSE, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: b */
    public void m18468b() {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_LOAD_SUCCESS, null);
    }

    /* renamed from: a */
    public void m18448a() {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_LOAD, null);
    }

    /* renamed from: b */
    public void m18470b(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_IMPRESSION_TIMEOUT, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: a */
    public void m18454a(C3621Sb c3621Sb) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, c3621Sb.m19595i());
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_LOAD_GRACE_RESOLVED, hashMap);
    }

    /* renamed from: a */
    public void m18457a(Long l) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", l);
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_LOAD_WHILE_LOADED, hashMap);
    }

    /* renamed from: a */
    public void m18463a(C12235nN0 c12235nN0) {
        HashMap hashMap = new HashMap();
        IronSourceError ironSourceError = c12235nN0.f53176a;
        hashMap.put("errorCode", Integer.valueOf(ironSourceError != null ? ironSourceError.getErrorCode() : 0));
        hashMap.put("reason", c12235nN0.m32696a());
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_SHOW_FAILED, hashMap);
    }

    /* renamed from: a */
    public void m18449a(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", Integer.valueOf(i));
        hashMap.put("reason", str);
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, hashMap);
    }

    /* renamed from: a */
    public void m18452a(long j, int i, String str, int i2, JSONObject jSONObject, int i3, Boolean bool) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        String str2 = "rnd=" + i + ";wtf=" + i3;
        if (bool != null) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str2, ";pld=");
            m4816w.append(bool.booleanValue() ? 1 : 0);
            str2 = m4816w.toString();
        }
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str2);
        if (str != null && !str.isEmpty()) {
            hashMap.put("auctionId", str);
        }
        hashMap.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(i2));
        if (jSONObject != null && jSONObject.length() > 0) {
            hashMap.put("genericParams", jSONObject);
        }
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_AUCTION_ROUND_ENDED, hashMap);
    }

    /* renamed from: a */
    public void m18458a(String str) {
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_AD_EXPIRED, AbstractC13186t92.m34594l("reason", str));
    }

    /* renamed from: a */
    public void m18459a(String str, long j) {
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(str.isEmpty() ? "" : AbstractC8323vk.m35203n("provider=", str, ";"));
        sb.append("expirationDuration=");
        sb.append(j);
        hashMap.put(IronSourceConstants.EVENTS_EXT1, sb.toString());
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_AD_EXPIRED, hashMap);
    }

    /* renamed from: a */
    public void m18467a(boolean z, long j) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, "isAnimated:" + (z ? 1 : 0));
        hashMap.put("duration", Long.valueOf(j));
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_BANNER_REFRESH_TRANSITION, hashMap);
    }

    /* renamed from: a */
    public void m18451a(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_BANNER_REFRESH_ANIMATED, hashMap);
    }

    /* renamed from: a */
    public void m18464a(C12400oN0 c12400oN0, C12400oN0 c12400oN02) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, String.format(Locale.ENGLISH, "oldAdNetwork=%s;oldInstanceId=%s;oldRevenue=%.3f;oldPrecision=%s;newAdNetwork=%s;newInstanceId=%s;newRevenue=%.3f;newPrecision=%s;delta=%.3f", c12400oN0.m32967c(), c12400oN0.m32976l(), Double.valueOf(c12400oN0.m32979o()), c12400oN0.m32978n(), c12400oN02.m32967c(), c12400oN02.m32976l(), Double.valueOf(c12400oN02.m32979o()), c12400oN02.m32978n(), Double.valueOf(c12400oN02.m32979o() - c12400oN0.m32979o())));
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_AD_INFO_CHANGED, hashMap);
    }

    /* renamed from: a */
    public void m18460a(String str, Long l) {
        HashMap m34594l = AbstractC13186t92.m34594l("reason", str);
        if (l != null) {
            m34594l.put(IronSourceConstants.EVENTS_EXT1, "expirationDurationMs=" + l);
        }
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_DESTROY_INSTANCES_READY_TO_SHOW, m34594l);
    }

    /* renamed from: a */
    public void m18466a(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, "prev=" + z);
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_ILR_SUBSCRIBE, hashMap);
    }

    /* renamed from: a */
    public void m18462a(String str, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, "src=" + str + ",prev=" + z);
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_ILR_UNSUBSCRIBE, hashMap);
    }

    /* renamed from: a */
    public void m18465a(C12890rN0 c12890rN0) {
        HashMap hashMap = new HashMap();
        Double m33808b = c12890rN0.m33808b();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, String.format(Locale.ENGLISH, "revenue=%.3f,auctionId=%s", Double.valueOf(m33808b == null ? -1.0d : m33808b.doubleValue()), c12890rN0.m33807a()));
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_ILR_REVENUE_INSTANCE, hashMap);
    }

    /* renamed from: a */
    public void m18456a(C5216o9 c5216o9) {
        HashMap hashMap = new HashMap();
        double m23243o = c5216o9.m23243o();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, String.format(Locale.ENGLISH, "revenue=%.3f,auctionId=%s", Double.valueOf(m23243o), c5216o9.m23233e()));
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_ILR_REVENUE, hashMap);
    }

    /* renamed from: a */
    public void m18455a(EnumC5000fe enumC5000fe) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, enumC5000fe.m21747c());
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_SHOW_RECOVERY_INITIATED, hashMap);
    }

    /* renamed from: a */
    public void m18453a(long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        Locale locale = Locale.ENGLISH;
        StringBuilder m4815v = AbstractC9327Mm1.m4815v(j, "refreshDuration=", ";notVisibleDuration=");
        m4815v.append(j2);
        m4815v.append(";reason=");
        m4815v.append(str);
        hashMap.put(IronSourceConstants.EVENTS_EXT1, m4815v.toString());
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_RELOAD, hashMap);
    }

    /* renamed from: a */
    public void m18461a(String str, String str2, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        hashMap.put("auctionId", str2);
        hashMap.put(IronSourceConstants.EVENTS_EXT1, "wtf=" + i);
        this.f28549a.m18985a(EnumC3449J0.TROUBLESHOOT_AUCTION_ROUND_INVALID, hashMap);
    }
}

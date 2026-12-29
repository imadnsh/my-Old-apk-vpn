package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3327C4;
import com.ironsource.C3415H2;
import com.ironsource.C3586Qb;
import com.ironsource.C5216o9;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: oN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12400oN0 {

    /* renamed from: a */
    public final String f53953a;

    /* renamed from: b */
    public final String f53954b;

    /* renamed from: c */
    public final String f53955c;

    /* renamed from: d */
    public final C3415H2 f53956d;

    /* renamed from: e */
    public final LevelPlayAdSize f53957e;

    /* renamed from: f */
    public final String f53958f;

    /* renamed from: g */
    public final Map f53959g;

    public C12400oN0(String str, String str2, String str3, C3415H2 c3415h2, LevelPlayAdSize levelPlayAdSize, String str4, Map map) {
        AbstractC10379bz0.m10865q(str, "adId");
        AbstractC10379bz0.m10865q(str2, "adUnitId");
        AbstractC10379bz0.m10865q(str3, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(map, "adapterData");
        this.f53953a = str;
        this.f53954b = str2;
        this.f53955c = str3;
        this.f53956d = c3415h2;
        this.f53957e = levelPlayAdSize;
        this.f53958f = str4;
        this.f53959g = map;
    }

    /* renamed from: a */
    public final String m32965a() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt(C5216o9.f36911j);
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    /* renamed from: b */
    public final String m32966b() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt(C5216o9.f36907f);
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? this.f53955c : str;
    }

    /* renamed from: c */
    public final String m32967c() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt(C5216o9.f36914m);
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    /* renamed from: d */
    public final String m32968d() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt("mediationAdUnitId");
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? this.f53954b : str;
    }

    /* renamed from: e */
    public final String m32969e() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt(C5216o9.f36908g);
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12400oN0)) {
            return false;
        }
        C12400oN0 c12400oN0 = (C12400oN0) obj;
        return AbstractC10379bz0.m10859k(this.f53953a, c12400oN0.f53953a) && AbstractC10379bz0.m10859k(this.f53954b, c12400oN0.f53954b) && AbstractC10379bz0.m10859k(this.f53955c, c12400oN0.f53955c) && AbstractC10379bz0.m10859k(this.f53956d, c12400oN0.f53956d) && AbstractC10379bz0.m10859k(this.f53957e, c12400oN0.f53957e) && AbstractC10379bz0.m10859k(this.f53958f, c12400oN0.f53958f) && AbstractC10379bz0.m10859k(this.f53959g, c12400oN0.f53959g);
    }

    /* renamed from: f */
    public final String m32970f() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt("auctionId");
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    /* renamed from: g */
    public final String m32971g() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt(C5216o9.f36910i);
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    /* renamed from: h */
    public final String m32972h() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt(C5216o9.f36920s);
        if (!(opt instanceof String)) {
            opt = null;
        }
        String str = (String) opt;
        if (str != null) {
            return str;
        }
        Object obj = this.f53959g.get(C5216o9.f36920s);
        String str2 = obj instanceof String ? (String) obj : null;
        return str2 == null ? "" : str2;
    }

    public final int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f53953a.hashCode() * 31, 31, this.f53954b), 31, this.f53955c);
        C3415H2 c3415h2 = this.f53956d;
        int hashCode = (m34585c + (c3415h2 == null ? 0 : c3415h2.hashCode())) * 31;
        LevelPlayAdSize levelPlayAdSize = this.f53957e;
        int hashCode2 = (hashCode + (levelPlayAdSize == null ? 0 : levelPlayAdSize.hashCode())) * 31;
        String str = this.f53958f;
        return this.f53959g.hashCode() + ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    /* renamed from: i */
    public final String m32973i() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt(C5216o9.f36919r);
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    /* renamed from: j */
    public final String m32974j() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt("precision");
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    /* renamed from: k */
    public final double m32975k() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Double valueOf = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : Double.valueOf(m18518m.optDouble("revenue"));
        return ((valueOf == null || valueOf.doubleValue() != Double.NaN) && valueOf != null) ? valueOf.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* renamed from: l */
    public final String m32976l() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt("instanceId");
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    /* renamed from: m */
    public final String m32977m() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt("instanceName");
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    /* renamed from: n */
    public final String m32978n() {
        C3586Qb m18509d;
        String m19406c;
        C3415H2 c3415h2 = this.f53956d;
        return (c3415h2 == null || (m18509d = c3415h2.m18509d()) == null || (m19406c = m18509d.m19406c()) == null) ? m32974j() : m19406c;
    }

    /* renamed from: o */
    public final double m32979o() {
        C3586Qb m18509d;
        C3415H2 c3415h2 = this.f53956d;
        return (c3415h2 == null || (m18509d = c3415h2.m18509d()) == null) ? m32975k() : m18509d.m19407d();
    }

    /* renamed from: p */
    public final String m32980p() {
        JSONObject m18518m;
        C3415H2 c3415h2 = this.f53956d;
        Object opt = (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) ? null : m18518m.opt(C5216o9.f36912k);
        String str = (String) (opt instanceof String ? opt : null);
        return str == null ? "" : str;
    }

    /* renamed from: q */
    public final JSONObject m32981q() {
        JSONObject jSONObject;
        String str;
        JSONObject m18518m;
        try {
            C3415H2 c3415h2 = this.f53956d;
            if (c3415h2 == null || (m18518m = c3415h2.m18518m()) == null) {
                jSONObject = new JSONObject();
            } else {
                Iterator<String> keys = m18518m.keys();
                AbstractC10379bz0.m10864p(keys, "keys(...)");
                jSONObject = new JSONObject(m18518m, (String[]) AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34889f0(keys)).toArray(new String[0]));
            }
        } catch (Exception e) {
            IronLog.INTERNAL.error("failed to copy impression JSON", e);
            C3327C4.m17884d().m17887a(e);
            jSONObject = new JSONObject();
        }
        try {
            String optString = jSONObject.optString("placement");
            AbstractC10379bz0.m10862n(optString);
            if (optString.length() > 0 && (str = this.f53958f) != null) {
                jSONObject.put("placement", E12.m1732s0(optString, C5142d.f36200r, str));
            }
            if (m32972h().length() > 0) {
                jSONObject.put(C5216o9.f36920s, m32972h());
            }
        } catch (Exception e2) {
            IronLog.INTERNAL.error("failed to put impression values", e2);
            C3327C4.m17884d().m17887a(e2);
        }
        return jSONObject;
    }

    public final String toString() {
        String m32968d = m32968d();
        String m32969e = m32969e();
        String m32966b = m32966b();
        String str = this.f53958f;
        if (str == null) {
            str = "";
        }
        String m32970f = m32970f();
        String m32971g = m32971g();
        String m32965a = m32965a();
        String m32980p = m32980p();
        String m32967c = m32967c();
        String m32977m = m32977m();
        String m32976l = m32976l();
        double m32979o = m32979o();
        String m32978n = m32978n();
        String m32973i = m32973i();
        String m32972h = m32972h();
        StringBuilder m34593k = AbstractC13186t92.m34593k("adId: ", this.f53953a, ", adUnitId: ", m32968d, ", adUnitName: ");
        m34593k.append(m32969e);
        m34593k.append(", adSize: ");
        m34593k.append(this.f53957e);
        m34593k.append(", adFormat: ");
        AbstractC8323vk.m35210u(m34593k, m32966b, ", placementName: ", str, ", auctionId: ");
        AbstractC8323vk.m35210u(m34593k, m32970f, ", country: ", m32971g, ", ab: ");
        AbstractC8323vk.m35210u(m34593k, m32965a, ", segmentName: ", m32980p, ", adNetwork: ");
        AbstractC8323vk.m35210u(m34593k, m32967c, ", instanceName: ", m32977m, ", instanceId: ");
        m34593k.append(m32976l);
        m34593k.append(", revenue: ");
        m34593k.append(m32979o);
        AbstractC8323vk.m35210u(m34593k, ", precision: ", m32978n, ", encryptedCPM: ", m32973i);
        return AbstractC0804Lz.m4595l(", creativeId: ", m32972h, m34593k);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12400oN0(C12400oN0 c12400oN0, String str) {
        this(c12400oN0.f53953a, c12400oN0.f53954b, c12400oN0.f53955c, c12400oN0.f53956d, c12400oN0.f53957e, str, c12400oN0.f53959g);
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
    }
}

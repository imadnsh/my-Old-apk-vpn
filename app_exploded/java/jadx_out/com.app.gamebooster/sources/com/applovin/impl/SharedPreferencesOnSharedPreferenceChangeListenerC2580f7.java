package com.applovin.impl;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.InterfaceC5463ze;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;

/* renamed from: com.applovin.impl.f7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SharedPreferencesOnSharedPreferenceChangeListenerC2580f7 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a */
    private final C2782l f24133a;

    /* renamed from: b */
    private final SharedPreferences f24134b;

    /* renamed from: c */
    private Integer f24135c;

    /* renamed from: d */
    private Integer f24136d;

    /* renamed from: e */
    private Integer f24137e;

    /* renamed from: f */
    private String f24138f;

    /* renamed from: g */
    private String f24139g;

    /* renamed from: h */
    private String f24140h;

    /* renamed from: i */
    private String f24141i;

    /* renamed from: j */
    private String f24142j;

    public SharedPreferencesOnSharedPreferenceChangeListenerC2580f7(C2782l c2782l) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C2782l.m14609p());
        this.f24134b = defaultSharedPreferences;
        this.f24133a = c2782l;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.f24135c = m12285a(C2568e5.f24027u.m12152a());
        this.f24136d = m12285a(C2568e5.f24028v.m12152a());
        this.f24137e = m12289h();
        this.f24138f = (String) C2578f5.m12270a(C2568e5.f24030x, (Object) null, defaultSharedPreferences, false);
        this.f24139g = (String) C2578f5.m12270a(C2568e5.f24031y, (Object) null, defaultSharedPreferences, false);
        this.f24140h = (String) C2578f5.m12270a(C2568e5.f24032z, (Object) null, defaultSharedPreferences, false);
        this.f24141i = (String) C2578f5.m12270a(C2568e5.f23988B, (Object) null, defaultSharedPreferences, false);
        this.f24142j = (String) C2578f5.m12270a(C2568e5.f23990D, (Object) null, defaultSharedPreferences, false);
        m12288b(this.f24139g);
    }

    /* renamed from: h */
    private Integer m12289h() {
        String m12152a = C2568e5.f24029w.m12152a();
        if (this.f24134b.contains(m12152a)) {
            Integer num = (Integer) C2578f5.m12272a(m12152a, null, Integer.class, this.f24134b, false);
            if (num != null) {
                if (num.intValue() == 1 || num.intValue() == 0) {
                    return num;
                }
                this.f24133a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24133a.m14635Q().m15053b("TcfManager", "Integer value (" + num + ") for " + m12152a + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Long l = (Long) C2578f5.m12272a(m12152a, null, Long.class, this.f24134b, false);
            if (l != null) {
                if (l.longValue() == 1 || l.longValue() == 0) {
                    return Integer.valueOf(l.intValue());
                }
                this.f24133a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24133a.m14635Q().m15053b("TcfManager", "Long value (" + l + ") for " + m12152a + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Boolean bool = (Boolean) C2578f5.m12272a(m12152a, null, Boolean.class, this.f24134b, false);
            if (bool != null) {
                return Integer.valueOf(bool.booleanValue() ? 1 : 0);
            }
            String str = (String) C2578f5.m12272a(m12152a, null, String.class, this.f24134b, false);
            if (str != null) {
                if ("1".equals(str) || "true".equals(str)) {
                    return 1;
                }
                if ("0".equals(str) || "false".equals(str)) {
                    return 0;
                }
                this.f24133a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24133a.m14635Q().m15053b("TcfManager", AbstractC0804Lz.m4594k("String value (", str, ") for ", m12152a, " is invalid - setting GDPR Applies to null"));
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    public Boolean m12290a(int i) {
        return AbstractC2610i7.m12657a(i, this.f24139g);
    }

    /* renamed from: b */
    public boolean m12292b() {
        return AbstractC2610i7.m12658a(this.f24139g);
    }

    /* renamed from: c */
    public String m12294c() {
        return this.f24139g;
    }

    /* renamed from: d */
    public String m12296d() {
        return AbstractC2560d7.m12117a(this.f24135c);
    }

    /* renamed from: e */
    public Integer m12297e() {
        return this.f24135c;
    }

    /* renamed from: f */
    public Integer m12298f() {
        return this.f24136d;
    }

    /* renamed from: g */
    public Integer m12299g() {
        return this.f24137e;
    }

    /* renamed from: i */
    public String m12300i() {
        return m12286a("CMP Name", m12296d()) + m12286a("CMP SDK ID", this.f24135c) + m12286a("CMP SDK Version", this.f24136d) + m12286a(C2568e5.f24029w.m12152a(), this.f24137e) + m12286a(C2568e5.f24030x.m12152a(), this.f24138f) + m12286a(C2568e5.f24031y.m12152a(), this.f24139g);
    }

    /* renamed from: j */
    public String m12301j() {
        return this.f24138f;
    }

    /* renamed from: k */
    public String m12302k() {
        return this.f24140h;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24133a.m14635Q().m15050a("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            m12287a();
            return;
        }
        if (str.equals(C2568e5.f24027u.m12152a())) {
            this.f24135c = m12285a(str);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                C2803p m14635Q = this.f24133a.m14635Q();
                StringBuilder m4597n = AbstractC0804Lz.m4597n("SharedPreferences entry updated - key: ", str, ", value: ");
                m4597n.append(this.f24135c);
                m14635Q.m15050a("TcfManager", m4597n.toString());
            }
            this.f24133a.m14639S0();
            return;
        }
        if (str.equals(C2568e5.f24028v.m12152a())) {
            this.f24136d = m12285a(str);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                C2803p m14635Q2 = this.f24133a.m14635Q();
                StringBuilder m4597n2 = AbstractC0804Lz.m4597n("SharedPreferences entry updated - key: ", str, ", value: ");
                m4597n2.append(this.f24136d);
                m14635Q2.m15050a("TcfManager", m4597n2.toString());
                return;
            }
            return;
        }
        if (str.equals(C2568e5.f24029w.m12152a())) {
            this.f24137e = m12289h();
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                C2803p m14635Q3 = this.f24133a.m14635Q();
                StringBuilder m4597n3 = AbstractC0804Lz.m4597n("SharedPreferences entry updated - key: ", str, ", value: ");
                m4597n3.append(this.f24137e);
                m14635Q3.m15050a("TcfManager", m4597n3.toString());
                return;
            }
            return;
        }
        if (str.equals(C2568e5.f24030x.m12152a())) {
            this.f24138f = (String) C2578f5.m12271a(str, (Object) null, String.class, sharedPreferences);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34601s(AbstractC0804Lz.m4597n("SharedPreferences entry updated - key: ", str, ", value: "), this.f24138f, this.f24133a.m14635Q(), "TcfManager");
            }
            this.f24133a.m14639S0();
            return;
        }
        if (str.equals(C2568e5.f24031y.m12152a())) {
            this.f24139g = (String) C2578f5.m12271a(str, (Object) null, String.class, sharedPreferences);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34601s(AbstractC0804Lz.m4597n("SharedPreferences entry updated - key: ", str, ", value: "), this.f24139g, this.f24133a.m14635Q(), "TcfManager");
            }
            m12288b(this.f24139g);
            return;
        }
        if (str.equals(C2568e5.f24032z.m12152a())) {
            this.f24140h = (String) C2578f5.m12271a(str, (Object) null, String.class, sharedPreferences);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34601s(AbstractC0804Lz.m4597n("SharedPreferences entry updated - key: ", str, ", value: "), this.f24140h, this.f24133a.m14635Q(), "TcfManager");
                return;
            }
            return;
        }
        if (str.equals(C2568e5.f23987A.m12152a())) {
            String str2 = (String) C2578f5.m12271a(str, (Object) null, String.class, sharedPreferences);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24133a.m14635Q().m15050a("TcfManager", AbstractC9327Mm1.m4812s("SharedPreferences entry updated - key: ", str, ", value: ", str2));
                return;
            }
            return;
        }
        if (str.equals(C2568e5.f23988B.m12152a())) {
            this.f24141i = (String) C2578f5.m12271a(str, (Object) null, String.class, sharedPreferences);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34601s(AbstractC0804Lz.m4597n("SharedPreferences entry updated - key: ", str, ", value: "), this.f24141i, this.f24133a.m14635Q(), "TcfManager");
                return;
            }
            return;
        }
        if (str.equals(C2568e5.f23989C.m12152a())) {
            String str3 = (String) C2578f5.m12271a(str, (Object) null, String.class, sharedPreferences);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24133a.m14635Q().m15050a("TcfManager", AbstractC9327Mm1.m4812s("SharedPreferences entry updated - key: ", str, ", value: ", str3));
                return;
            }
            return;
        }
        if (str.equals(C2568e5.f23990D.m12152a())) {
            this.f24142j = (String) C2578f5.m12271a(str, (Object) null, String.class, sharedPreferences);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34601s(AbstractC0804Lz.m4597n("SharedPreferences entry updated - key: ", str, ", value: "), this.f24142j, this.f24133a.m14635Q(), "TcfManager");
                return;
            }
            return;
        }
        if (str.contains("IABTCF_PublisherRestrictions")) {
            String str4 = (String) C2578f5.m12271a(str, (Object) null, String.class, sharedPreferences);
            this.f24133a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24133a.m14635Q().m15050a("TcfManager", AbstractC9327Mm1.m4812s("SharedPreferences entry updated - key: ", str, ", value: ", str4));
            }
        }
    }

    /* renamed from: a */
    private Integer m12285a(String str) {
        if (this.f24134b.contains(str)) {
            Integer num = (Integer) C2578f5.m12272a(str, null, Integer.class, this.f24134b, false);
            if (num != null) {
                return num;
            }
            Long l = (Long) C2578f5.m12272a(str, null, Long.class, this.f24134b, false);
            if (l != null && l.longValue() >= -2147483648L && l.longValue() <= 2147483647L) {
                return Integer.valueOf(l.intValue());
            }
            String str2 = (String) C2578f5.m12272a(str, null, String.class, this.f24134b, false);
            if (str2 != null) {
                if (StringUtils.isNumeric(str2)) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                this.f24133a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24133a.m14635Q().m15053b("TcfManager", AbstractC0804Lz.m4594k("String value (", str2, ") for ", str, " is not numeric - storing value as null"));
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public Boolean m12291b(int i) {
        String str = this.f24141i;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(AbstractC2610i7.m12659a(str, i - 1));
    }

    /* renamed from: c */
    public Boolean m12293c(int i) {
        String str = this.f24142j;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(AbstractC2610i7.m12659a(str, i - 1));
    }

    /* renamed from: d */
    public Boolean m12295d(int i) {
        String str = this.f24140h;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(AbstractC2610i7.m12659a(str, i - 1));
    }

    /* renamed from: b */
    private void m12288b(String str) {
        this.f24133a.m14635Q();
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Attempting to update consent from Additional Consent string: ", str, this.f24133a.m14635Q(), "TcfManager");
        }
        Boolean m12657a = AbstractC2610i7.m12657a(InterfaceC5463ze.c.f38403e, str);
        if (m12657a != null) {
            if (m12657a.booleanValue()) {
                this.f24133a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24133a.m14635Q().m15050a("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
                }
                AbstractC2727q0.m13770b(true, C2782l.m14609p());
            } else {
                this.f24133a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24133a.m14635Q().m15050a("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
                }
                AbstractC2727q0.m13770b(false, C2782l.m14609p());
            }
            this.f24133a.m14639S0();
            return;
        }
        this.f24133a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24133a.m14635Q().m15050a("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
        }
    }

    /* renamed from: a */
    private void m12287a() {
        this.f24135c = null;
        this.f24137e = null;
        this.f24138f = null;
        this.f24139g = null;
        this.f24140h = null;
    }

    /* renamed from: a */
    private String m12286a(String str, Object obj) {
        StringBuilder m4597n = AbstractC0804Lz.m4597n(IOUtils.LINE_SEPARATOR_UNIX, str, " - ");
        m4597n.append(obj != null ? obj.toString() : "No value set");
        return m4597n.toString();
    }
}

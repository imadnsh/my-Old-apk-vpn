package com.vungle.ads.internal.privacy;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.ironsource.C5126m4;
import com.ironsource.C5199nb;
import com.ironsource.C5266r2;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.vungle.ads.internal.AbstractC6376x;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.model.EnumC6103s2;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/vungle/ads/internal/privacy/PrivacyManager;", "", "Lcom/vungle/ads/internal/privacy/PrivacyConsent;", C5126m4.j.f36034b0, "LTi2;", "updateCcpaConsent", "(Lcom/vungle/ads/internal/privacy/PrivacyConsent;)V", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class PrivacyManager {
    public static final PrivacyManager INSTANCE = new PrivacyManager();

    /* renamed from: a */
    public static final AtomicReference f42472a = new AtomicReference();

    /* renamed from: b */
    public static final AtomicReference f42473b = new AtomicReference();

    /* renamed from: c */
    public static final AtomicBoolean f42474c = new AtomicBoolean(false);

    /* renamed from: d */
    public static String f42475d;

    /* renamed from: e */
    public static String f42476e;

    /* renamed from: f */
    public static String f42477f;

    /* renamed from: g */
    public static Long f42478g;

    /* renamed from: h */
    public static PrivacyConsent f42479h;

    /* renamed from: i */
    public static FilePreferences f42480i;

    /* renamed from: j */
    public static SharedPreferences f42481j;

    /* renamed from: b */
    public static String m28285b() {
        String str = f42475d;
        return str == null ? "unknown" : str;
    }

    /* renamed from: c */
    public static COPPA m28286c() {
        AtomicReference atomicReference = f42473b;
        return atomicReference.get() == null ? COPPA.COPPA_NOTSET : AbstractC10379bz0.m10859k(atomicReference.get(), Boolean.TRUE) ? COPPA.COPPA_ENABLED : AbstractC10379bz0.m10859k(atomicReference.get(), Boolean.FALSE) ? COPPA.COPPA_DISABLED : COPPA.COPPA_NOTSET;
    }

    /* renamed from: d */
    public static Boolean m28287d() {
        Object m34972o;
        String string;
        try {
            SharedPreferences sharedPreferences = f42481j;
            m34972o = sharedPreferences != null ? Integer.valueOf(sharedPreferences.getInt("IABTCF_gdprApplies", -1)) : null;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (C11574jI1.m31478a(m34972o) != null) {
            try {
                SharedPreferences sharedPreferences2 = f42481j;
                m34972o = (sharedPreferences2 == null || (string = sharedPreferences2.getString("IABTCF_gdprApplies", C5266r2.f37148f)) == null) ? null : Integer.valueOf(Integer.parseInt(string));
            } catch (Throwable th2) {
                m34972o = AbstractC13426uh0.m34972o(th2);
            }
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        Integer num = (Integer) m34972o;
        if (num != null && num.intValue() == 1) {
            return Boolean.TRUE;
        }
        if (num != null && num.intValue() == 0) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: e */
    public static boolean m28288e() {
        int m28595a = AbstractC6376x.m28595a(m28282a());
        if (m28595a != 0) {
            if (m28595a == 1) {
                return false;
            }
            if (m28595a != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        Boolean bool = (Boolean) f42472a.get();
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    /* renamed from: f */
    public static boolean m28289f() {
        FilePreferences filePreferences;
        if (!AbstractC10379bz0.m10859k(m28287d(), Boolean.TRUE)) {
            return false;
        }
        ConfigManager.INSTANCE.getClass();
        EnumC6103s2 m27606r = ConfigManager.m27606r();
        int i = m27606r == null ? -1 : AbstractC6241a.f42482a[m27606r.ordinal()];
        if (i != -1) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return true;
        }
        SharedPreferences sharedPreferences = f42481j;
        String string = sharedPreferences != null ? sharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "") : null;
        String str = string != null ? string : "";
        FilePreferences filePreferences2 = f42480i;
        if (AbstractC10379bz0.m10859k(filePreferences2 != null ? filePreferences2.m28193c() : null, str)) {
            return false;
        }
        if (str.length() != 0 && (filePreferences = f42480i) != null) {
            filePreferences.m28187a("previous_tcf_token", str).m28192b();
        }
        return true;
    }

    /* renamed from: a */
    public final synchronized void m28290a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        AtomicBoolean atomicBoolean = f42474c;
        if (atomicBoolean.get()) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("PrivacyManager", "PrivacyManager already initialized");
            return;
        }
        f42481j = PreferenceManager.getDefaultSharedPreferences(context);
        FilePreferences filePreferences = (FilePreferences) ServiceLocator.f41613d.m28406a(context).getService(FilePreferences.class);
        f42480i = filePreferences;
        AtomicReference atomicReference = f42472a;
        Boolean bool = (Boolean) atomicReference.get();
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            FilePreferences filePreferences2 = f42480i;
            if (filePreferences2 != null) {
                filePreferences2.m28188a(booleanValue, "disable_ad_id").m28192b();
            }
        } else {
            Boolean m28189a = filePreferences.m28189a("disable_ad_id");
            if (m28189a != null) {
                atomicReference.set(m28189a);
            }
        }
        String str = f42475d;
        if (str != null) {
            String str2 = f42476e;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = f42477f;
            if (str3 == null) {
                str3 = "";
            }
            Long l = f42478g;
            long longValue = l != null ? l.longValue() : 0L;
            FilePreferences filePreferences3 = f42480i;
            if (filePreferences3 != null) {
                filePreferences3.m28187a("gdpr_status", str).m28187a("gdpr_source", str2).m28187a("gdpr_message_version", str3).m28191b("gdpr_timestamp", longValue).m28192b();
            }
        } else {
            String string = filePreferences.getString("gdpr_status");
            PrivacyConsent privacyConsent = PrivacyConsent.OPT_IN;
            if (AbstractC10379bz0.m10859k(string, privacyConsent.getValue())) {
                string = privacyConsent.getValue();
            } else {
                PrivacyConsent privacyConsent2 = PrivacyConsent.OPT_OUT;
                if (AbstractC10379bz0.m10859k(string, privacyConsent2.getValue())) {
                    string = privacyConsent2.getValue();
                }
            }
            f42475d = string;
            f42476e = filePreferences.getString("gdpr_source");
            f42477f = filePreferences.getString("gdpr_message_version");
            f42478g = Long.valueOf(filePreferences.m28186a("gdpr_timestamp", 0L));
        }
        PrivacyConsent privacyConsent3 = f42479h;
        if (privacyConsent3 != null) {
            FilePreferences filePreferences4 = f42480i;
            if (filePreferences4 != null) {
                filePreferences4.m28187a("ccpa_status", privacyConsent3.getValue()).m28192b();
            }
        } else {
            String string2 = filePreferences.getString("ccpa_status");
            PrivacyConsent privacyConsent4 = PrivacyConsent.OPT_OUT;
            if (!AbstractC10379bz0.m10859k(privacyConsent4.getValue(), string2)) {
                privacyConsent4 = PrivacyConsent.OPT_IN;
            }
            f42479h = privacyConsent4;
        }
        AtomicReference atomicReference2 = f42473b;
        Boolean bool2 = (Boolean) atomicReference2.get();
        if (bool2 != null) {
            boolean booleanValue2 = bool2.booleanValue();
            FilePreferences filePreferences5 = f42480i;
            if (filePreferences5 != null) {
                filePreferences5.m28188a(booleanValue2, C5199nb.f36710G).m28192b();
            }
        } else {
            Boolean m28189a2 = filePreferences.m28189a(C5199nb.f36710G);
            if (m28189a2 != null) {
                atomicReference2.set(m28189a2);
            }
        }
        atomicBoolean.set(true);
    }

    public final void updateCcpaConsent(PrivacyConsent consent) {
        AbstractC10379bz0.m10865q(consent, C5126m4.j.f36034b0);
        f42479h = consent;
        FilePreferences filePreferences = f42480i;
        if (filePreferences != null) {
            filePreferences.m28187a("ccpa_status", consent.getValue()).m28192b();
        }
    }

    /* renamed from: a */
    public static void m28283a(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, C5126m4.j.f36034b0);
        AbstractC10379bz0.m10865q(str2, "source");
        f42475d = str;
        f42476e = str2;
        f42477f = str3;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        f42478g = Long.valueOf(currentTimeMillis);
        String str4 = f42477f;
        if (str4 == null) {
            str4 = "";
        }
        FilePreferences filePreferences = f42480i;
        if (filePreferences != null) {
            filePreferences.m28187a("gdpr_status", str).m28187a("gdpr_source", str2).m28187a("gdpr_message_version", str4).m28191b("gdpr_timestamp", currentTimeMillis).m28192b();
        }
    }

    /* renamed from: a */
    public static void m28284a(boolean z) {
        f42472a.set(Boolean.valueOf(z));
        FilePreferences filePreferences = f42480i;
        if (filePreferences != null) {
            filePreferences.m28188a(z, "disable_ad_id").m28192b();
        }
    }

    /* renamed from: a */
    public static int m28282a() {
        Boolean m28287d = m28287d();
        if (!AbstractC10379bz0.m10859k(m28287d, Boolean.TRUE)) {
            return m28287d == null ? 3 : 1;
        }
        ConfigManager.INSTANCE.getClass();
        EnumC6103s2 m27606r = ConfigManager.m27606r();
        int i = m27606r == null ? -1 : AbstractC6241a.f42482a[m27606r.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return 2;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }
}

package com.vungle.ads.internal.embeddedbrowser;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.net.URI;
import java.util.Locale;
import java.util.Set;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC7626li;
import p000.AbstractC8432xM;
import p000.C10428cG1;
import p000.C11411iI1;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC5905f {

    /* renamed from: a */
    public static final Set f41731a = AbstractC7626li.m32280R0(new String[]{"play.google.com", "market.android.com", "play.app.goo.gl"});

    /* renamed from: b */
    public static final Set f41732b = AbstractC7626li.m32280R0(new String[]{C5614g.f40092e, "https", "about", "data", "javascript", "file", "content", "intent", "blob", "ws", "wss", "ftp"});

    /* renamed from: c */
    public static final C10428cG1 f41733c = new C10428cG1("[A-Za-z][A-Za-z0-9+.-]*");

    /* renamed from: a */
    public static boolean m27712a(Context context, String str, C5928x c5928x) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c5928x, "policy");
        return str != null && m27716b(str, c5928x) && m27711a(context, str);
    }

    /* renamed from: b */
    public static boolean m27716b(String str, C5928x c5928x) {
        Object m34972o;
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(c5928x, "policy");
        boolean z = false;
        if (C5925u.m27759c(str)) {
            try {
                m34972o = new URI(str).getHost();
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            if (m34972o != null && !m27715a(str, c5928x)) {
                C10428cG1 m27768d = c5928x.m27768d();
                if (m27768d != null && m27768d.m11015a(str)) {
                    z = true;
                }
                return !z;
            }
        }
        return false;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41165d);
        p0.startActivity(p1);
    }

    /* renamed from: a */
    public static boolean m27715a(String str, C5928x c5928x) {
        Object m34972o;
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(c5928x, "policy");
        if (!C5925u.m27759c(str)) {
            return false;
        }
        if (c5928x.m27768d() == null) {
            C10428cG1 m27765a = c5928x.m27765a();
            return m27765a != null && m27765a.m11015a(str);
        }
        try {
            m34972o = new URI(str).getHost();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        String str2 = (String) m34972o;
        if (str2 == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return f41731a.contains(AbstractC8432xM.m35723i(locale, "ROOT", str2, locale, "this as java.lang.String).toLowerCase(locale)"));
    }

    /* renamed from: a */
    public static boolean m27714a(String str) {
        AbstractC10379bz0.m10865q(str, "url");
        int m35596H0 = AbstractC13814x12.m35596H0(str, ':', 0, 6);
        if (m35596H0 > 0) {
            String substring = str.substring(0, m35596H0);
            AbstractC10379bz0.m10864p(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            if (f41733c.m11017c(substring)) {
                Set set = f41732b;
                Locale locale = Locale.ROOT;
                if (!set.contains(AbstractC8432xM.m35723i(locale, "ROOT", substring, locale, "this as java.lang.String).toLowerCase(locale)"))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m27713a(EmbeddedBrowserActivity embeddedBrowserActivity, String str, Set set) {
        AbstractC10379bz0.m10865q(embeddedBrowserActivity, "context");
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(set, "schemeWhitelist");
        if (!m27714a(str)) {
            return false;
        }
        String m35620f1 = AbstractC13814x12.m35620f1(str, ':');
        Locale locale = Locale.ROOT;
        if (!set.contains(AbstractC8432xM.m35723i(locale, "ROOT", m35620f1, locale, "this as java.lang.String).toLowerCase(locale)"))) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addCategory("android.intent.category.BROWSABLE");
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(embeddedBrowserActivity, intent);
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("EmbeddedBrowser", "custom scheme opened in an installed app");
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        } catch (Exception e) {
            boolean z2 = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("custom-scheme open failed: ");
            m17298a.append(e.getClass().getSimpleName());
            AbstractC6363v.m28589c("EmbeddedBrowser", m17298a.toString());
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m27711a(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "url");
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.addFlags(1024);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("EmbeddedBrowser", "url opened in an installed app");
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        } catch (Exception e) {
            boolean z2 = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("app-open check failed: ");
            m17298a.append(e.getClass().getSimpleName());
            AbstractC6363v.m28589c("EmbeddedBrowser", m17298a.toString());
            return false;
        }
    }
}

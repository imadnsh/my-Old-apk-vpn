package com.vungle.ads.internal.embeddedbrowser;

import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import java.net.URI;
import java.util.Locale;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C10428cG1;
import p000.C11411iI1;
import p000.E12;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5925u {
    /* renamed from: a */
    public static String m27756a(String str) {
        String str2;
        String str3;
        String str4;
        try {
            URI normalize = new URI(str).normalize();
            String scheme = normalize.getScheme();
            if (scheme != null) {
                Locale locale = Locale.ROOT;
                AbstractC10379bz0.m10864p(locale, "ROOT");
                str2 = scheme.toLowerCase(locale);
                AbstractC10379bz0.m10864p(str2, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str2 = null;
            }
            String host = normalize.getHost();
            if (host != null) {
                Locale locale2 = Locale.ROOT;
                AbstractC10379bz0.m10864p(locale2, "ROOT");
                str3 = host.toLowerCase(locale2);
                AbstractC10379bz0.m10864p(str3, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str3 = null;
            }
            boolean z = (AbstractC10379bz0.m10859k(str2, "https") && normalize.getPort() == 443) || (AbstractC10379bz0.m10859k(str2, C5614g.f40092e) && normalize.getPort() == 80);
            String str5 = "";
            if (normalize.getPort() == -1 || z) {
                str4 = "";
            } else {
                str4 = ":" + normalize.getPort();
            }
            String path = normalize.getPath();
            if (path == null) {
                path = "";
            }
            String m35630p1 = AbstractC13814x12.m35630p1(path, IOUtils.DIR_SEPARATOR_UNIX);
            String query = normalize.getQuery();
            String concat = query != null ? "?".concat(query) : null;
            if (concat != null) {
                str5 = concat;
            }
            return str2 + "://" + str3 + str4 + m35630p1 + str5;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m27758b(String str) {
        AbstractC10379bz0.m10865q(str, "url");
        if (E12.m1729p0(0, 0, 11, str, AndroidWebViewClient.BLANK_PAGE, true)) {
            return str.length() == 11 || str.charAt(11) == '#' || str.charAt(11) == '?';
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m27759c(String str) {
        return m27761e(str) == 0;
    }

    /* renamed from: d */
    public static String m27760d(String str) {
        if (str == null) {
            return "null";
        }
        if (str.equals(AndroidWebViewClient.BLANK_PAGE)) {
            return str;
        }
        if (!AbstractC13814x12.m35631y0(str, "://", false)) {
            return AbstractC13814x12.m35620f1(str, ':').concat(":<redacted>");
        }
        String m35621g1 = AbstractC13814x12.m35621g1(str, "://");
        String m35620f1 = AbstractC13814x12.m35620f1(AbstractC13814x12.m35620f1(AbstractC13814x12.m35620f1(AbstractC13814x12.m35617c1(str, "://"), IOUtils.DIR_SEPARATOR_UNIX), '?'), '#');
        return AbstractC8323vk.m35212w(m35621g1, "://", AbstractC13814x12.m35618d1('@', m35620f1, m35620f1));
    }

    /* renamed from: e */
    public static int m27761e(String str) {
        Object m34972o;
        if (str == null || str.length() == 0) {
            return 1;
        }
        try {
            m34972o = new URI(str);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        String str2 = null;
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        URI uri = (URI) m34972o;
        if (uri == null) {
            return 2;
        }
        String scheme = uri.getScheme();
        if (scheme != null) {
            Locale locale = Locale.ROOT;
            str2 = AbstractC8432xM.m35723i(locale, "ROOT", scheme, locale, "this as java.lang.String).toLowerCase(locale)");
        }
        if (!AbstractC10379bz0.m10859k(str2, C5614g.f40092e) && !AbstractC10379bz0.m10859k(str2, "https")) {
            return 3;
        }
        String host = uri.getHost();
        return (host == null || host.length() == 0) ? 2 : 0;
    }

    /* renamed from: a */
    public static AbstractC5923s m27755a(String str, C5928x c5928x) {
        C10428cG1 m27765a;
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(c5928x, "policy");
        if (m27758b(str)) {
            return C5920p.f41774a;
        }
        if (!m27759c(str)) {
            return C5922r.f41776a;
        }
        C10428cG1 m27768d = c5928x.m27768d();
        if ((m27768d != null && m27768d.m11015a(str)) || (c5928x.m27768d() == null && (m27765a = c5928x.m27765a()) != null && m27765a.m11015a(str))) {
            return C5921q.f41775a;
        }
        return C5920p.f41774a;
    }

    /* renamed from: a */
    public static boolean m27757a(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        String m27756a = m27756a(str);
        if (m27756a == null) {
            return false;
        }
        return m27756a.equals(m27756a(str2));
    }
}

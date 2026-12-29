package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2800d;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.g8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC2591g8 {

    /* renamed from: a */
    private static final DateFormat f24225a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);

    /* renamed from: b */
    private static final Random f24226b = new Random(System.currentTimeMillis());

    /* renamed from: a */
    public static void m12447a(AbstractC2864y7 abstractC2864y7, AppLovinAdLoadListener appLovinAdLoadListener, EnumC2873z7 enumC2873z7, int i, C2782l c2782l) {
        if (c2782l == null) {
            throw new IllegalArgumentException("Unable to handle failure. No sdk specified.");
        }
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.failedToReceiveAd(i);
        }
        Set m12445a = m12445a(abstractC2864y7, c2782l);
        if (CollectionUtils.isEmpty(m12445a)) {
            return;
        }
        m12451a(m12445a, enumC2873z7, c2782l);
    }

    /* renamed from: b */
    public static boolean m12456b(C2827u7 c2827u7) {
        C2601h8 m15318p1;
        List m12534g;
        return (c2827u7 == null || (m15318p1 = c2827u7.m15318p1()) == null || (m12534g = m15318p1.m12534g()) == null || m12534g.isEmpty()) ? false : true;
    }

    /* renamed from: c */
    public static EnumC2873z7 m12457c(C2827u7 c2827u7) {
        if (m12456b(c2827u7) || m12453a(c2827u7)) {
            return null;
        }
        return EnumC2873z7.GENERAL_WRAPPER_ERROR;
    }

    /* renamed from: b */
    private static String m12454b() {
        DateFormat dateFormat = f24225a;
        dateFormat.setTimeZone(TimeZone.getDefault());
        return dateFormat.format(new Date());
    }

    /* renamed from: a */
    public static boolean m12453a(C2827u7 c2827u7) {
        C2855x7 m15312g1;
        C2551c8 m15691e;
        if (c2827u7 == null || (m15312g1 = c2827u7.m15312g1()) == null || (m15691e = m15312g1.m15691e()) == null) {
            return false;
        }
        return m15691e.m12012c() != null || StringUtils.isValidString(m15691e.m12011b());
    }

    /* renamed from: b */
    public static boolean m12455b(C2818t8 c2818t8) {
        if (c2818t8 != null) {
            return c2818t8.m15246b("Wrapper") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains a wrapper response");
    }

    /* renamed from: a */
    public static Uri m12439a(String str, long j, Uri uri, EnumC2873z7 enumC2873z7, C2782l c2782l) {
        if (URLUtil.isValidUrl(str)) {
            try {
                String num = Integer.toString(enumC2873z7.m15878b());
                String replace = str.replace("[ERRORCODE]", num).replace("[REASON]", num);
                if (j >= 0) {
                    replace = replace.replace("[CONTENTPLAYHEAD]", m12441a(j));
                }
                if (uri != null) {
                    replace = replace.replace("[ASSETURI]", uri.toString());
                }
                return Uri.parse(replace.replace("[CACHEBUSTING]", m12440a()).replace("[TIMESTAMP]", m12454b()));
            } catch (Throwable th) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("VastUtils", "Unable to replace macros in URL string " + str, th);
                }
                c2782l.m14617E().m14054a("VastUtils", th);
                return null;
            }
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15053b("VastUtils", "Unable to replace macros in invalid URL string.");
        }
        return null;
    }

    /* renamed from: a */
    private static String m12441a(long j) {
        if (j > 0) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long hours = timeUnit.toHours(j);
            long minutes = timeUnit.toMinutes(j);
            TimeUnit timeUnit2 = TimeUnit.MINUTES;
            return String.format(Locale.US, "%02d:%02d:%02d.000", Long.valueOf(hours), Long.valueOf(minutes % timeUnit2.toSeconds(1L)), Long.valueOf(j % timeUnit2.toSeconds(1L)));
        }
        return "00:00:00.000";
    }

    /* renamed from: a */
    private static String m12440a() {
        return Integer.toString(f24226b.nextInt(89999999) + 10000000);
    }

    /* renamed from: a */
    public static void m12450a(Set set, C2782l c2782l) {
        m12449a(set, -1L, (Uri) null, EnumC2873z7.UNSPECIFIED, c2782l);
    }

    /* renamed from: a */
    public static void m12451a(Set set, EnumC2873z7 enumC2873z7, C2782l c2782l) {
        m12449a(set, -1L, (Uri) null, enumC2873z7, c2782l);
    }

    /* renamed from: a */
    public static void m12449a(Set set, long j, Uri uri, EnumC2873z7 enumC2873z7, C2782l c2782l) {
        if (c2782l != null) {
            if (set == null || set.isEmpty()) {
                return;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                C2571e8 c2571e8 = (C2571e8) it.next();
                long j2 = j;
                Uri uri2 = uri;
                EnumC2873z7 enumC2873z72 = enumC2873z7;
                C2782l c2782l2 = c2782l;
                Uri m12439a = m12439a(c2571e8.m12178c(), j2, uri2, enumC2873z72, c2782l2);
                if (m12439a != null) {
                    c2782l2.m14686h0().m14946a(C2800d.m14953b().m14993d(m12439a.toString()).m14985a(false).m14989b(c2571e8.m12179d()).m14986a(), false);
                }
                j = j2;
                uri = uri2;
                enumC2873z7 = enumC2873z72;
                c2782l = c2782l2;
            }
            return;
        }
        throw new IllegalArgumentException("Unable to fire trackers. No sdk specified.");
    }

    /* renamed from: a */
    public static void m12446a(C2818t8 c2818t8, Map map, AbstractC2864y7 abstractC2864y7, C2782l c2782l) {
        List<C2818t8> m15244a;
        if (c2782l == null) {
            throw new IllegalArgumentException("Unable to render event trackers. No sdk specified.");
        }
        if (c2818t8 == null) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("VastUtils", "Unable to render event trackers; null node provided");
                return;
            }
            return;
        }
        if (map == null) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("VastUtils", "Unable to render event trackers; null event trackers provided");
                return;
            }
            return;
        }
        C2818t8 m15248c = c2818t8.m15248c("TrackingEvents");
        if (m15248c == null || (m15244a = m15248c.m15244a("Tracking")) == null) {
            return;
        }
        for (C2818t8 c2818t82 : m15244a) {
            String str = (String) c2818t82.m15245a().get("event");
            if (StringUtils.isValidString(str)) {
                C2571e8 m12174a = C2571e8.m12174a(c2818t82, abstractC2864y7, c2782l);
                if (m12174a != null) {
                    Set set = (Set) map.get(str);
                    if (set != null) {
                        set.add(m12174a);
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(m12174a);
                        map.put(str, hashSet);
                    }
                }
            } else {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15053b("VastUtils", "Could not find event for tracking node = " + c2818t82);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m12448a(List list, Set set, AbstractC2864y7 abstractC2864y7, C2782l c2782l) {
        if (c2782l == null) {
            throw new IllegalArgumentException("Unable to render trackers. No sdk specified.");
        }
        if (list == null) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("VastUtils", "Unable to render trackers; null nodes provided");
                return;
            }
            return;
        }
        if (set == null) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("VastUtils", "Unable to render trackers; null trackers provided");
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2571e8 m12174a = C2571e8.m12174a((C2818t8) it.next(), abstractC2864y7, c2782l);
            if (m12174a != null) {
                set.add(m12174a);
            }
        }
    }

    /* renamed from: a */
    public static boolean m12452a(C2818t8 c2818t8) {
        if (c2818t8 != null) {
            return c2818t8.m15246b("InLine") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains an inline response");
    }

    /* renamed from: a */
    public static String m12443a(AbstractC2864y7 abstractC2864y7) {
        C2818t8 m15246b;
        if (abstractC2864y7 != null) {
            List m15814a = abstractC2864y7.m15814a();
            int size = abstractC2864y7.m15814a().size();
            if (size <= 0 || (m15246b = ((C2818t8) m15814a.get(size - 1)).m15246b("VASTAdTagURI")) == null) {
                return null;
            }
            return m15246b.m15250d();
        }
        throw new IllegalArgumentException("Unable to get resolution uri string for fetching the next wrapper or inline response in the chain");
    }

    /* renamed from: a */
    public static String m12442a(C2818t8 c2818t8, String str, String str2) {
        C2818t8 m15248c = c2818t8.m15248c(str);
        if (m15248c != null) {
            String m15250d = m15248c.m15250d();
            if (StringUtils.isValidString(m15250d)) {
                return m15250d;
            }
        }
        return str2;
    }

    /* renamed from: a */
    private static Set m12445a(AbstractC2864y7 abstractC2864y7, C2782l c2782l) {
        List m15244a;
        if (abstractC2864y7 == null) {
            return null;
        }
        List<C2818t8> m15814a = abstractC2864y7.m15814a();
        HashSet hashSet = new HashSet(m15814a.size());
        for (C2818t8 c2818t8 : m15814a) {
            C2818t8 m15246b = c2818t8.m15246b("Wrapper");
            if (m15246b == null) {
                m15246b = c2818t8.m15246b("InLine");
            }
            if (m15246b != null) {
                m15244a = m15246b.m15244a("Error");
            } else {
                m15244a = c2818t8.m15244a("Error");
            }
            hashSet = m12444a(hashSet, m15244a, abstractC2864y7, c2782l);
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15050a("VastUtils", "Retrieved " + hashSet.size() + " top level error trackers: " + hashSet);
        }
        return hashSet;
    }

    /* renamed from: a */
    private static HashSet m12444a(HashSet hashSet, List list, AbstractC2864y7 abstractC2864y7, C2782l c2782l) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2571e8 m12174a = C2571e8.m12174a((C2818t8) it.next(), abstractC2864y7, c2782l);
                if (m12174a != null) {
                    hashSet.add(m12174a);
                }
            }
        }
        return hashSet;
    }
}

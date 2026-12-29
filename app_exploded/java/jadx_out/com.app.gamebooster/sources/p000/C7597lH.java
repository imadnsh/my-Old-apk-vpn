package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: lH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7597lH {

    /* renamed from: a */
    public static final C7597lH f51452a = new C7597lH();

    /* renamed from: b */
    public static final C7665mH f51453b = new C7665mH(0, 0, 0, 0, null, 31, null);

    private C7597lH() {
    }

    /* renamed from: a */
    public static Long m32186a(C6618gH c6618gH, C7665mH c7665mH) {
        AbstractC10379bz0.m10865q(c6618gH, "entry");
        AbstractC10379bz0.m10865q(c7665mH, "policy");
        Long l = c6618gH.f45495b;
        if (l != null) {
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null) {
                return l;
            }
        }
        return m32190e(c6618gH.f45494a, c7665mH);
    }

    /* renamed from: b */
    public static String m32187b(String str, String str2, List list, long j, C7665mH c7665mH) {
        String str3;
        AbstractC10379bz0.m10865q(c7665mH, "policy");
        if (list.isEmpty()) {
            return AbstractC0804Lz.m4594k("OneSignal: Crash storage inventory [", str, "] (", str2, "): empty");
        }
        List list2 = list;
        int i = 0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String str4 = ((C6618gH) it.next()).f45494a;
                f51452a.getClass();
                if (m32188c(str4, c7665mH) && (i = i + 1) < 0) {
                    Uv2.m7521o0();
                    throw null;
                }
            }
        }
        int size = list.size() - i;
        String m34802X0 = AbstractC8207tz.m34802X0(AbstractC8207tz.m34820p1(list2, 20), "; ", null, null, new C6683hH(c7665mH, j), 30);
        if (list.size() > 20) {
            str3 = " …(+" + (list.size() - 20) + " more)";
        } else {
            str3 = "";
        }
        StringBuilder m34593k = AbstractC13186t92.m34593k("OneSignal: Crash storage inventory [", str, "] (", str2, "): total=");
        m34593k.append(list.size());
        m34593k.append(" otlp=");
        m34593k.append(i);
        m34593k.append(" legacy=");
        m34593k.append(size);
        m34593k.append(" [");
        m34593k.append(m34802X0);
        m34593k.append(']');
        m34593k.append(str3);
        return m34593k.toString();
    }

    /* renamed from: c */
    public static boolean m32188c(String str, C7665mH c7665mH) {
        AbstractC10379bz0.m10865q(c7665mH, "policy");
        return E12.m1724k0(str, c7665mH.f52309e, false);
    }

    /* renamed from: d */
    public static boolean m32189d(List list, Set set, C7665mH c7665mH) {
        AbstractC10379bz0.m10865q(c7665mH, "policy");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((C6618gH) obj).f45494a;
            f51452a.getClass();
            if (m32188c(str, c7665mH)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!set.contains(((C6618gH) next).f45494a)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        long j = 0;
        while (it2.hasNext()) {
            j += Math.min(((C6618gH) it2.next()).f45496c, c7665mH.f52308d);
        }
        return arrayList.size() <= c7665mH.f52306b && j <= c7665mH.f52307c;
    }

    /* renamed from: e */
    public static Long m32190e(String str, C7665mH c7665mH) {
        if (!m32188c(str, c7665mH)) {
            if (!E12.m1724k0(str, c7665mH.f52309e + ".tmp", false)) {
                Long m1737x0 = E12.m1737x0(str);
                if (m1737x0 == null || m1737x0.longValue() <= 0) {
                    return null;
                }
                return m1737x0;
            }
        }
        Long m1737x02 = E12.m1737x0(AbstractC13814x12.m35620f1(str, '-'));
        if (m1737x02 == null || m1737x02.longValue() <= 0) {
            return null;
        }
        return m1737x02;
    }

    /* renamed from: f */
    public static List m32191f(List list, long j, Set set, C7665mH c7665mH) {
        AbstractC10379bz0.m10865q(c7665mH, "policy");
        long j2 = c7665mH.f52308d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((C6618gH) obj).f45494a;
            f51452a.getClass();
            if (m32188c(str, c7665mH)) {
                arrayList.add(obj);
            }
        }
        List<C6618gH> m34819o1 = AbstractC8207tz.m34819o1(new C7524kH(new C7460jH(new C6749iH(j, c7665mH), c7665mH, j), c7665mH, j), arrayList);
        HashSet hashSet = new HashSet();
        for (C6618gH c6618gH : m34819o1) {
            if (set.contains(c6618gH.f45494a)) {
                hashSet.add(c6618gH.f45494a);
            }
        }
        long j3 = 0;
        for (C6618gH c6618gH2 : m34819o1) {
            String str2 = c6618gH2.f45494a;
            long j4 = c6618gH2.f45496c;
            if (!hashSet.contains(str2)) {
                if (hashSet.size() >= c7665mH.f52306b) {
                    break;
                }
                if (Math.min(j4, j2) + j3 <= c7665mH.f52307c) {
                    hashSet.add(c6618gH2.f45494a);
                    j3 += Math.min(j4, j2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : m34819o1) {
            if (!hashSet.contains(((C6618gH) obj2).f45494a)) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC8207tz.m34812h1(arrayList2);
    }

    /* renamed from: g */
    public static ArrayList m32192g(List list, long j, long j2, C7665mH c7665mH) {
        AbstractC10379bz0.m10865q(c7665mH, "policy");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C6618gH c6618gH = (C6618gH) obj;
            f51452a.getClass();
            Long m32186a = m32186a(c6618gH, c7665mH);
            if (!m32188c(c6618gH.f45494a, c7665mH) && m32186a != null && j - m32186a.longValue() >= j2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}

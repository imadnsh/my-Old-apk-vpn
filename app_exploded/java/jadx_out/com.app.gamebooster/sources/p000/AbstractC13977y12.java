package p000;

import com.safedk.android.analytics.brandsafety.C5626m;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.p027io.IOUtils;

/* renamed from: y12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC13977y12 extends AbstractC13032sC2 {
    /* renamed from: e0 */
    public static String m35973e0(String str) {
        List list;
        int i;
        Comparable comparable;
        AbstractC10379bz0.m10865q(str, "<this>");
        HO0 ho0 = new HO0(str);
        if (ho0.hasNext()) {
            Object next = ho0.next();
            if (ho0.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (ho0.hasNext()) {
                    arrayList.add(ho0.next());
                }
                list = arrayList;
            } else {
                list = Uv2.m7483R(next);
            }
        } else {
            list = C12994s00.f56619a;
        }
        List list2 = list;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (!AbstractC13814x12.m35599K0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length = str2.length();
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (!AbstractC10379bz0.m10830M(str2.charAt(i))) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                i = str2.length();
            }
            arrayList3.add(Integer.valueOf(i));
        }
        Iterator it2 = arrayList3.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        list.size();
        int m7475H = Uv2.m7475H(list);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list2) {
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            String str3 = (String) obj2;
            String m35589A0 = ((i == 0 || i == m7475H) && AbstractC13814x12.m35599K0(str3)) ? null : AbstractC13814x12.m35589A0(intValue, str3);
            if (m35589A0 != null) {
                arrayList4.add(m35589A0);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length2);
        AbstractC8207tz.m34801W0(arrayList4, sb, IOUtils.LINE_SEPARATOR_UNIX, null, null, null, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        return sb.toString();
    }

    /* renamed from: f0 */
    public static String m35974f0(String str) {
        List list;
        AbstractC10379bz0.m10865q(str, "<this>");
        if (AbstractC13814x12.m35599K0(C5626m.f40461ad)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        HO0 ho0 = new HO0(str);
        if (ho0.hasNext()) {
            Object next = ho0.next();
            if (ho0.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (ho0.hasNext()) {
                    arrayList.add(ho0.next());
                }
                list = arrayList;
            } else {
                list = Uv2.m7483R(next);
            }
        } else {
            list = C12994s00.f56619a;
        }
        int length = str.length();
        list.size();
        int m7475H = Uv2.m7475H(list);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            String str2 = null;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            String str3 = (String) obj;
            if ((i != 0 && i != m7475H) || !AbstractC13814x12.m35599K0(str3)) {
                int length2 = str3.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!AbstractC10379bz0.m10830M(str3.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && E12.m1734u0(i3, str3, false, C5626m.f40461ad)) {
                    str2 = str3.substring(C5626m.f40461ad.length() + i3);
                    AbstractC10379bz0.m10864p(str2, "substring(...)");
                }
                if (str2 == null) {
                    str2 = str3;
                }
            }
            if (str2 != null) {
                arrayList2.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        AbstractC8207tz.m34801W0(arrayList2, sb, IOUtils.LINE_SEPARATOR_UNIX, null, null, null, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        return sb.toString();
    }
}

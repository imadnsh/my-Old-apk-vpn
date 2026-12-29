package p000;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: Ng1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9369Ng1 {

    /* renamed from: a */
    public static final C9369Ng1 f10378a = new C9369Ng1();

    private C9369Ng1() {
    }

    /* renamed from: a */
    public static byte[] m5021a(Map map, List list) {
        int i;
        AbstractC10379bz0.m10865q(map, "resourceAttributes");
        AbstractC10379bz0.m10865q(list, "records");
        C9883Wu1 c9883Wu1 = new C9883Wu1();
        C9369Ng1 c9369Ng1 = f10378a;
        c9369Ng1.getClass();
        GV0 gv0 = new GV0();
        gv0.putAll(map);
        gv0.put("service.name", "OneSignalDeviceSDK");
        GV0 m2639b = gv0.m2639b();
        C9883Wu1 c9883Wu12 = new C9883Wu1();
        Iterator it = AbstractC8207tz.m34819o1(new C9315Mg1(), m2639b.entrySet()).iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            C9883Wu1 c9883Wu13 = new C9883Wu1();
            c9883Wu13.m8046e(1, str);
            c9369Ng1.getClass();
            C9883Wu1 c9883Wu14 = new C9883Wu1();
            if (str2.length() > 0) {
                c9883Wu14.m8046e(1, str2);
            }
            c9883Wu13.m8045d(2, c9883Wu14.m8043b());
            c9883Wu12.m8045d(1, c9883Wu13.m8043b());
        }
        c9883Wu1.m8045d(1, c9883Wu12.m8043b());
        C9883Wu1 c9883Wu15 = new C9883Wu1();
        C9883Wu1 c9883Wu16 = new C9883Wu1();
        c9883Wu16.m8046e(1, "loggerBuilder");
        c9883Wu15.m8045d(1, c9883Wu16.m8043b());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            D00 d00 = (D00) it2.next();
            C9883Wu1 c9883Wu17 = new C9883Wu1();
            c9883Wu17.m8044c(i, d00.f2357d);
            EnumC11756kS0 enumC11756kS0 = d00.f2354a;
            long m31947a = enumC11756kS0.m31947a();
            long j = 16;
            c9883Wu17.m8047f(j);
            c9883Wu17.m8047f(m31947a);
            c9883Wu17.m8046e(3, enumC11756kS0.m31948b());
            String str3 = d00.f2355b;
            C9883Wu1 c9883Wu18 = new C9883Wu1();
            if (str3.length() > 0) {
                c9883Wu18.m8046e(i, str3);
            }
            c9883Wu17.m8045d(5, c9883Wu18.m8043b());
            Iterator it3 = AbstractC8207tz.m34819o1(new C9261Lg1(), d00.f2358e.entrySet()).iterator();
            int i2 = 0;
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                String str4 = (String) entry2.getKey();
                boolean booleanValue = ((Boolean) entry2.getValue()).booleanValue();
                if (i2 >= 128) {
                    break;
                }
                C9883Wu1 c9883Wu19 = new C9883Wu1();
                c9883Wu19.m8046e(i, str4);
                C9883Wu1 c9883Wu110 = new C9883Wu1();
                Iterator it4 = it3;
                long j2 = booleanValue ? 1L : 0L;
                c9883Wu110.m8047f(j);
                c9883Wu110.m8047f(j2);
                c9883Wu19.m8045d(2, c9883Wu110.m8043b());
                c9883Wu17.m8045d(6, c9883Wu19.m8043b());
                i2++;
                it3 = it4;
                i = 1;
            }
            for (Map.Entry entry3 : AbstractC8207tz.m34819o1(new C9315Mg1(), d00.f2356c.entrySet())) {
                String str5 = (String) entry3.getKey();
                String str6 = (String) entry3.getValue();
                if (i2 < 128) {
                    if (str6.length() > 32000) {
                        str6 = str6.substring(0, 32000);
                        AbstractC10379bz0.m10864p(str6, "substring(...)");
                    }
                    C9883Wu1 c9883Wu111 = new C9883Wu1();
                    c9883Wu111.m8046e(1, str5);
                    c9369Ng1.getClass();
                    C9883Wu1 c9883Wu112 = new C9883Wu1();
                    if (str6.length() > 0) {
                        c9883Wu112.m8046e(1, str6);
                    }
                    c9883Wu111.m8045d(2, c9883Wu112.m8043b());
                    c9883Wu17.m8045d(6, c9883Wu111.m8043b());
                    i2++;
                }
            }
            c9883Wu17.m8044c(11, d00.f2357d);
            c9883Wu15.m8045d(2, c9883Wu17.m8043b());
            i = 1;
        }
        c9883Wu1.m8045d(2, c9883Wu15.m8043b());
        byte[] m8043b = c9883Wu1.m8043b();
        C9883Wu1 c9883Wu113 = new C9883Wu1();
        c9883Wu113.m8045d(1, m8043b);
        return c9883Wu113.m8043b();
    }
}

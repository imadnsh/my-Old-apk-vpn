package com.adjust.sdk.sig;

import java.util.HashMap;

/* renamed from: com.adjust.sdk.sig.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C2481z implements InterfaceC2451r1 {

    /* renamed from: a */
    public static final C2481z f23064a;

    /* renamed from: b */
    public static final C2382d2 f23065b;

    static {
        C2481z c2481z = new C2481z();
        f23064a = c2481z;
        C2382d2 c2382d2 = new C2382d2(c2481z);
        String[] strArr = c2382d2.f22968c;
        int i = c2382d2.f22967b + 1;
        c2382d2.f22967b = i;
        strArr[i] = "os_name";
        c2382d2.f22970e[i] = true;
        c2382d2.f22969d[i] = null;
        if (i == 0) {
            HashMap hashMap = new HashMap();
            int length = c2382d2.f22968c.length;
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(c2382d2.f22968c[i2], Integer.valueOf(i2));
            }
            c2382d2.f22971f = hashMap;
        }
        f23065b = c2382d2;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2451r1
    /* renamed from: a */
    public final InterfaceC2422l2 mo11420a() {
        return f23065b;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2451r1
    /* renamed from: a */
    public final void mo11421a(C2468v2 c2468v2, Object obj) {
        EnumC2443p3 enumC2443p3;
        C2382d2 c2382d2 = f23065b;
        C2388e3 c2388e3 = C2388e3.f22984a;
        if (c2388e3 == C2393f3.f22992a) {
            enumC2443p3 = EnumC2443p3.f23032d;
        } else if (c2388e3 != C2398g3.f22994a) {
            enumC2443p3 = EnumC2443p3.f23031c;
        } else {
            InterfaceC2422l2 m11419a = AbstractC2448q3.m11419a(c2382d2.mo11391b(0));
            AbstractC2442p2 mo11394d = m11419a.mo11394d();
            if (!(mo11394d instanceof C2392f2) && !AbstractC2396g1.m11406a(mo11394d, C2437o2.f23029a)) {
                throw new C2426m1("Value of type '" + m11419a.mo11392b() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + m11419a.mo11394d() + '\'', "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            enumC2443p3 = EnumC2443p3.f23033e;
        }
        c2468v2.f23049a.m11432a(enumC2443p3.f23036a);
        C2473x c2473x = c2468v2.f23049a;
        c2473x.f23059b = true;
        String str = c2468v2.f23054f;
        if (str != null) {
            String str2 = c2468v2.f23055g;
            if (str2 == null) {
                str2 = "com.adjust.sdk.sig.755f89ae93acbe52c30f8a09";
            }
            c2473x.m11431a();
            c2468v2.m11429a(str);
            c2468v2.f23049a.m11432a(':');
            c2468v2.m11429a(str2);
            c2468v2.f23054f = null;
            c2468v2.f23055g = null;
        }
        if (c2468v2.f23051c != enumC2443p3) {
            C2468v2 c2468v22 = c2468v2.f23052d[enumC2443p3.ordinal()];
            if (c2468v22 == null) {
                c2468v22 = new C2468v2(c2468v2.f23049a, c2468v2.f23050b, enumC2443p3, c2468v2.f23052d);
            }
            c2468v2 = c2468v22;
        }
        if (c2468v2.f23053e.f23013a) {
            C2476x2 c2476x2 = C2476x2.f23062a;
            int ordinal = c2468v2.f23051c.ordinal();
            if (ordinal == 1) {
                C2473x c2473x2 = c2468v2.f23049a;
                if (!c2473x2.f23059b) {
                    c2473x2.m11432a(',');
                }
                c2468v2.f23049a.m11431a();
            } else if (ordinal == 2) {
                C2473x c2473x3 = c2468v2.f23049a;
                if (c2473x3.f23059b) {
                    c2473x3.m11431a();
                } else {
                    c2473x3.m11432a(',');
                    c2468v2.f23049a.m11431a();
                }
            } else if (ordinal != 3) {
                C2473x c2473x4 = c2468v2.f23049a;
                if (!c2473x4.f23059b) {
                    c2473x4.m11432a(',');
                }
                c2468v2.f23049a.m11431a();
                AbstractC2396g1.m11406a(c2388e3, c2388e3);
                c2468v2.m11429a(c2382d2.f22968c[0]);
                c2468v2.f23049a.m11432a(':');
            }
            c2468v2.m11428a(c2476x2, "android");
        }
        C2473x c2473x5 = c2468v2.f23049a;
        c2473x5.f23059b = false;
        c2473x5.m11432a(c2468v2.f23051c.f23037b);
    }
}

package com.adjust.sdk.sig;

import android.util.Base64;

/* renamed from: com.adjust.sdk.sig.o3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2438o3 {

    /* renamed from: a */
    public static final C2431n1 f23030a;

    static {
        C2411j1 c2411j1 = new C2411j1(AbstractC2406i1.f23000b);
        m11416a(c2411j1);
        f23030a = new C2431n1(new C2421l1(c2411j1.f23003a, c2411j1.f23004b, c2411j1.f23005c));
    }

    /* renamed from: a */
    public static String m11417a(C2365a0 c2365a0) {
        C2431n1 c2431n1 = f23030a;
        c2431n1.getClass();
        C2481z c2481z = C2481z.f23064a;
        C2436o1 c2436o1 = new C2436o1();
        try {
            new C2468v2(new C2473x(c2436o1), c2431n1, EnumC2443p3.f23031c, new C2468v2[EnumC2443p3.f23035g.f22987a.length]).m11428a(c2481z, c2365a0);
            String c2436o12 = c2436o1.toString();
            c2436o1.m11415a();
            byte[] bArr = AbstractC2456s2.f23041a;
            byte[] m11396a = AbstractC2383d3.m11396a(c2436o12);
            int length = m11396a.length;
            for (int i = 0; i < length; i++) {
                m11396a[i] = (byte) (m11396a[i] ^ bArr[i % 19]);
            }
            return Base64.encodeToString(m11396a, 2);
        } catch (Throwable th) {
            c2436o1.m11415a();
            throw th;
        }
    }

    /* renamed from: a */
    public static final C2428m3 m11416a(C2411j1 c2411j1) {
        c2411j1.f23003a = true;
        c2411j1.f23004b = false;
        return C2428m3.f23022a;
    }
}

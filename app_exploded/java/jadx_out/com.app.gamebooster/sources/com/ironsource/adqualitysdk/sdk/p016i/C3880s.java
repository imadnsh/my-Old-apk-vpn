package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3880s {

    /* renamed from: ﮉ */
    public static volatile boolean f30895;

    /* renamed from: ﮌ */
    public static volatile C3880s f30896;

    /* renamed from: ﱡ */
    public static final String f30899 = StringFog.decrypt("JUfyeQ==\n", "UTWHHLOGMIg=\n");

    /* renamed from: ﱟ */
    public static final String f30898 = StringFog.decrypt("zi7rA90=\n", "qE+HcLhmlPs=\n");

    /* renamed from: ﮐ */
    public static final List f30897 = Arrays.asList(StringFog.decrypt("Ekc=\n", "eyGVV78IF24=\n"), StringFog.decrypt("tzdZLw==\n", "0lsqSh5l+f8=\n"), StringFog.decrypt("dhs32A==\n", "GG5btBjjEIc=\n"), StringFog.decrypt("IvjkbYDe\n", "UJ2QGPKw4go=\n"), StringFog.decrypt("yht1ac0=\n", "uW4FDL9NgHo=\n"), StringFog.decrypt("GpUp\n", "budQVdRNEiA=\n"), StringFog.decrypt("hu3YRB4=\n", "5YysJ3aUtpQ=\n"));

    /* renamed from: ﾇ */
    public final C3877r[] f30905 = new C3877r[128];

    /* renamed from: ｋ */
    public final C3877r[] f30904 = new C3877r[128];

    /* renamed from: ﻛ */
    public final HashMap f30903 = new HashMap();

    /* renamed from: ﻐ */
    public final HashMap f30902 = new HashMap();

    /* renamed from: ﻏ */
    public final HashMap f30901 = new HashMap();

    /* renamed from: ﺙ */
    public final HashMap f30900 = new HashMap();

    /* renamed from: ﾒ */
    public final boolean f30906 = f30895;

    public C3880s() {
        String decrypt = StringFog.decrypt("LZVFdGtiJ84pk0NiaTRwulGERmQ=\n", "DKh5SkBPDeE=\n");
        for (int i = 0; i < decrypt.length(); i++) {
            char charAt = decrypt.charAt(i);
            this.f30905[charAt] = new C3877r(EnumC3874q.f30886, String.valueOf(charAt));
        }
        for (String str : Arrays.asList(StringFog.decrypt("ylA=\n", "920IGwA2mhY=\n"), StringFog.decrypt("fpg=\n", "X6XxzeezK1Q=\n"), StringFog.decrypt("HUw=\n", "IXGFVZ5YV48=\n"), StringFog.decrypt("sXY=\n", "j0tNtCLqKsU=\n"), StringFog.decrypt("0Cc=\n", "+ww35CnEqPo=\n"), StringFog.decrypt("BWI=\n", "KE9rEZmJ4gU=\n"), StringFog.decrypt("hrk=\n", "+sXlkNoUdYM=\n"), StringFog.decrypt("bk0=\n", "SGvF35uz5Cw=\n"))) {
            this.f30904[str.charAt(0)] = new C3877r(EnumC3874q.f30886, str);
        }
        for (String str2 : f30897) {
            this.f30903.put(str2, new C3877r(EnumC3874q.f30888, str2));
        }
        HashMap hashMap = this.f30903;
        String decrypt2 = StringFog.decrypt("qiFPAg==\n", "3lM6Zz0FZEk=\n");
        EnumC3874q enumC3874q = EnumC3874q.f30882;
        hashMap.put(decrypt2, new C3877r(enumC3874q, StringFog.decrypt("3vySWw==\n", "qo7nPv0WaoA=\n")));
        this.f30903.put(StringFog.decrypt("SHNR7xw=\n", "LhI9nHk/ndY=\n"), new C3877r(enumC3874q, StringFog.decrypt("1q4Ei1o=\n", "sM9o+D8PMu8=\n")));
    }

    /* renamed from: ﾒ */
    public static synchronized void m20564() {
        synchronized (C3880s.class) {
            C3880s c3880s = f30896;
            f30896 = null;
            if (c3880s != null) {
                c3880s.m20568();
            }
        }
    }

    /* renamed from: ﻛ */
    public final synchronized C3877r m20565(String str) {
        EnumC3874q enumC3874q;
        try {
            if (this.f30906) {
                return m20571(this.f30903, EnumC3874q.f30887, str);
            }
            if (!f30899.equals(str) && !f30898.equals(str)) {
                enumC3874q = f30897.contains(str) ? EnumC3874q.f30888 : EnumC3874q.f30887;
                return new C3877r(enumC3874q, str);
            }
            enumC3874q = EnumC3874q.f30882;
            return new C3877r(enumC3874q, str);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ｋ */
    public final synchronized C3877r m20566(String str) {
        return m20571(this.f30902, EnumC3874q.f30885, str);
    }

    /* renamed from: ﾇ */
    public final synchronized void m20568() {
        this.f30903.clear();
        this.f30902.clear();
        this.f30901.clear();
        this.f30900.clear();
    }

    /* renamed from: ﾒ */
    public final C3877r m20569(char c, char c2) {
        if (!this.f30906) {
            return new C3877r(EnumC3874q.f30886, "" + c + c2);
        }
        return this.f30904[c];
    }

    /* renamed from: ﾇ */
    public final synchronized C3877r m20567(String str) {
        return m20571(this.f30901, EnumC3874q.f30884, str);
    }

    /* renamed from: ﾒ */
    public final synchronized C3877r m20570(String str) {
        return m20571(this.f30901, EnumC3874q.f30883, str);
    }

    /* renamed from: ﾒ */
    public final C3877r m20571(HashMap hashMap, EnumC3874q enumC3874q, String str) {
        if (!this.f30906) {
            return new C3877r(enumC3874q, str);
        }
        C3877r c3877r = (C3877r) hashMap.get(str);
        if (c3877r != null) {
            return c3877r;
        }
        C3877r c3877r2 = new C3877r(enumC3874q, str);
        hashMap.put(str, c3877r2);
        return c3877r2;
    }
}

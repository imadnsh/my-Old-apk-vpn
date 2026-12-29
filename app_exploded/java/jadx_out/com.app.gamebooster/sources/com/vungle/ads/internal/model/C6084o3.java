package com.vungle.ads.internal.model;

import com.ironsource.C3378F1;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;
import p000.C13488v12;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.GD0;
import p000.InterfaceC7592lC;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.o3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6084o3 {
    public static final C6079n3 Companion = new C6079n3();

    /* renamed from: a */
    public boolean f42111a;

    /* renamed from: b */
    public String f42112b;

    /* renamed from: c */
    public Integer f42113c;

    /* renamed from: d */
    public float f42114d;

    /* renamed from: e */
    public String f42115e;

    /* renamed from: f */
    public int f42116f;

    /* renamed from: g */
    public String f42117g;

    /* renamed from: h */
    public String f42118h;

    /* renamed from: i */
    public String f42119i;

    /* renamed from: j */
    public String f42120j;

    /* renamed from: k */
    public String f42121k;

    /* renamed from: l */
    public float f42122l;

    /* renamed from: m */
    public int f42123m;

    /* renamed from: n */
    public boolean f42124n;

    /* renamed from: o */
    public int f42125o;

    /* renamed from: p */
    public boolean f42126p;

    /* renamed from: q */
    public String f42127q;

    /* renamed from: r */
    public String f42128r;

    /* renamed from: s */
    public Long f42129s;

    /* renamed from: t */
    public Long f42130t;

    /* renamed from: u */
    public Long f42131u;

    /* renamed from: v */
    public Long f42132v;

    /* renamed from: w */
    public String f42133w;

    public /* synthetic */ C6084o3(int i, boolean z, String str, Integer num, float f, String str2, int i2, String str3, String str4, String str5, String str6, String str7, float f2, int i3, boolean z2, int i4, boolean z3, String str8, String str9, Long l, Long l2, Long l3, Long l4, String str10) {
        if ((i & 1) == 0) {
            this.f42111a = false;
        } else {
            this.f42111a = z;
        }
        if ((i & 2) == 0) {
            this.f42112b = null;
        } else {
            this.f42112b = str;
        }
        if ((i & 4) == 0) {
            this.f42113c = null;
        } else {
            this.f42113c = num;
        }
        if ((i & 8) == 0) {
            this.f42114d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        } else {
            this.f42114d = f;
        }
        if ((i & 16) == 0) {
            this.f42115e = null;
        } else {
            this.f42115e = str2;
        }
        if ((i & 32) == 0) {
            this.f42116f = 0;
        } else {
            this.f42116f = i2;
        }
        if ((i & 64) == 0) {
            this.f42117g = null;
        } else {
            this.f42117g = str3;
        }
        if ((i & 128) == 0) {
            this.f42118h = null;
        } else {
            this.f42118h = str4;
        }
        if ((i & 256) == 0) {
            this.f42119i = null;
        } else {
            this.f42119i = str5;
        }
        if ((i & 512) == 0) {
            this.f42120j = null;
        } else {
            this.f42120j = str6;
        }
        if ((i & 1024) == 0) {
            this.f42121k = null;
        } else {
            this.f42121k = str7;
        }
        if ((i & 2048) == 0) {
            this.f42122l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        } else {
            this.f42122l = f2;
        }
        if ((i & 4096) == 0) {
            this.f42123m = 1;
        } else {
            this.f42123m = i3;
        }
        if ((i & 8192) == 0) {
            this.f42124n = false;
        } else {
            this.f42124n = z2;
        }
        if ((i & 16384) == 0) {
            this.f42125o = 1;
        } else {
            this.f42125o = i4;
        }
        if ((32768 & i) == 0) {
            this.f42126p = false;
        } else {
            this.f42126p = z3;
        }
        if ((65536 & i) == 0) {
            this.f42127q = null;
        } else {
            this.f42127q = str8;
        }
        if ((131072 & i) == 0) {
            this.f42128r = null;
        } else {
            this.f42128r = str9;
        }
        if ((262144 & i) == 0) {
            this.f42129s = null;
        } else {
            this.f42129s = l;
        }
        if ((524288 & i) == 0) {
            this.f42130t = null;
        } else {
            this.f42130t = l2;
        }
        if ((1048576 & i) == 0) {
            this.f42131u = null;
        } else {
            this.f42131u = l3;
        }
        if ((2097152 & i) == 0) {
            this.f42132v = null;
        } else {
            this.f42132v = l4;
        }
        if ((i & 4194304) == 0) {
            this.f42133w = null;
        } else {
            this.f42133w = str10;
        }
    }

    /* renamed from: a */
    public static final void m27983a(C6084o3 c6084o3, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        Float valueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        AbstractC10379bz0.m10865q(c6084o3, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42111a) {
            interfaceC7592lC.mo3511j(c9009Gp1, 0, c6084o3.f42111a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42112b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6084o3.f42112b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42113c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, C8916Ex0.f3867a, c6084o3.f42113c);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || !Float.valueOf(c6084o3.f42114d).equals(valueOf)) {
            interfaceC7592lC.mo3504F(c9009Gp1, 3, c6084o3.f42114d);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42115e != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 4, C13488v12.f58779a, c6084o3.f42115e);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42116f != 0) {
            interfaceC7592lC.mo3502B(5, c6084o3.f42116f, c9009Gp1);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42117g != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 6, C13488v12.f58779a, c6084o3.f42117g);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42118h != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 7, C13488v12.f58779a, c6084o3.f42118h);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42119i != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 8, C13488v12.f58779a, c6084o3.f42119i);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42120j != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 9, C13488v12.f58779a, c6084o3.f42120j);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42121k != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 10, C13488v12.f58779a, c6084o3.f42121k);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || !Float.valueOf(c6084o3.f42122l).equals(valueOf)) {
            interfaceC7592lC.mo3504F(c9009Gp1, 11, c6084o3.f42122l);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42123m != 1) {
            interfaceC7592lC.mo3502B(12, c6084o3.f42123m, c9009Gp1);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42124n) {
            interfaceC7592lC.mo3511j(c9009Gp1, 13, c6084o3.f42124n);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42125o != 1) {
            interfaceC7592lC.mo3502B(14, c6084o3.f42125o, c9009Gp1);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42126p) {
            interfaceC7592lC.mo3511j(c9009Gp1, 15, c6084o3.f42126p);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42127q != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 16, C13488v12.f58779a, c6084o3.f42127q);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42128r != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 17, C13488v12.f58779a, c6084o3.f42128r);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42129s != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 18, QT0.f12489a, c6084o3.f42129s);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42130t != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 19, QT0.f12489a, c6084o3.f42130t);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42131u != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 20, QT0.f12489a, c6084o3.f42131u);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6084o3.f42132v != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 21, QT0.f12489a, c6084o3.f42132v);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6084o3.f42133w == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 22, C13488v12.f58779a, c6084o3.f42133w);
    }

    /* renamed from: b */
    public final void m27995b(String str) {
        this.f42112b = str;
    }

    /* renamed from: c */
    public final void m28000c(String str) {
        this.f42115e = str;
    }

    /* renamed from: d */
    public final void m28003d(String str) {
        this.f42117g = str;
    }

    /* renamed from: e */
    public final void m28004e(String str) {
        this.f42118h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6084o3)) {
            return false;
        }
        C6084o3 c6084o3 = (C6084o3) obj;
        return this.f42111a == c6084o3.f42111a && AbstractC10379bz0.m10859k(this.f42112b, c6084o3.f42112b) && AbstractC10379bz0.m10859k(this.f42113c, c6084o3.f42113c) && Float.valueOf(this.f42114d).equals(Float.valueOf(c6084o3.f42114d)) && AbstractC10379bz0.m10859k(this.f42115e, c6084o3.f42115e) && this.f42116f == c6084o3.f42116f && AbstractC10379bz0.m10859k(this.f42117g, c6084o3.f42117g) && AbstractC10379bz0.m10859k(this.f42118h, c6084o3.f42118h) && AbstractC10379bz0.m10859k(this.f42119i, c6084o3.f42119i) && AbstractC10379bz0.m10859k(this.f42120j, c6084o3.f42120j) && AbstractC10379bz0.m10859k(this.f42121k, c6084o3.f42121k) && Float.valueOf(this.f42122l).equals(Float.valueOf(c6084o3.f42122l)) && this.f42123m == c6084o3.f42123m && this.f42124n == c6084o3.f42124n && this.f42125o == c6084o3.f42125o && this.f42126p == c6084o3.f42126p && AbstractC10379bz0.m10859k(this.f42127q, c6084o3.f42127q) && AbstractC10379bz0.m10859k(this.f42128r, c6084o3.f42128r) && AbstractC10379bz0.m10859k(this.f42129s, c6084o3.f42129s) && AbstractC10379bz0.m10859k(this.f42130t, c6084o3.f42130t) && AbstractC10379bz0.m10859k(this.f42131u, c6084o3.f42131u) && AbstractC10379bz0.m10859k(this.f42132v, c6084o3.f42132v) && AbstractC10379bz0.m10859k(this.f42133w, c6084o3.f42133w);
    }

    /* renamed from: f */
    public final void m28005f(String str) {
        this.f42127q = str;
    }

    /* renamed from: g */
    public final void m28006g(String str) {
        this.f42133w = str;
    }

    /* renamed from: h */
    public final void m28007h(String str) {
        this.f42120j = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r3v28, types: [boolean] */
    public final int hashCode() {
        boolean z = this.f42111a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.f42112b;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f42113c;
        int m35716b = AbstractC8432xM.m35716b(this.f42114d, (hashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str2 = this.f42115e;
        int m2519a = GD0.m2519a(this.f42116f, (m35716b + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f42117g;
        int hashCode2 = (m2519a + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f42118h;
        int hashCode3 = (hashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f42119i;
        int hashCode4 = (hashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f42120j;
        int hashCode5 = (hashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f42121k;
        int m2519a2 = GD0.m2519a(this.f42123m, AbstractC8432xM.m35716b(this.f42122l, (hashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31, 31), 31);
        ?? r3 = this.f42124n;
        int i2 = r3;
        if (r3 != 0) {
            i2 = 1;
        }
        int m2519a3 = GD0.m2519a(this.f42125o, (m2519a2 + i2) * 31, 31);
        boolean z2 = this.f42126p;
        int i3 = (m2519a3 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        String str8 = this.f42127q;
        int hashCode6 = (i3 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f42128r;
        int hashCode7 = (hashCode6 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l = this.f42129s;
        int hashCode8 = (hashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f42130t;
        int hashCode9 = (hashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f42131u;
        int hashCode10 = (hashCode9 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f42132v;
        int hashCode11 = (hashCode10 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str10 = this.f42133w;
        return hashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    /* renamed from: i */
    public final void m28008i(String str) {
        this.f42119i = str;
    }

    /* renamed from: j */
    public final void m28009j(String str) {
        this.f42121k = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VungleExt(isGooglePlayServicesAvailable=");
        sb.append(this.f42111a);
        sb.append(", appSetId=");
        sb.append(this.f42112b);
        sb.append(", appSetIdScope=");
        sb.append(this.f42113c);
        sb.append(", batteryLevel=");
        sb.append(this.f42114d);
        sb.append(", batteryState=");
        sb.append(this.f42115e);
        sb.append(", batterySaverEnabled=");
        sb.append(this.f42116f);
        sb.append(", connectionType=");
        sb.append(this.f42117g);
        sb.append(", connectionTypeDetail=");
        sb.append(this.f42118h);
        sb.append(", locale=");
        sb.append(this.f42119i);
        sb.append(", language=");
        sb.append(this.f42120j);
        sb.append(", timeZone=");
        sb.append(this.f42121k);
        sb.append(", volumeLevel=");
        sb.append(this.f42122l);
        sb.append(", soundEnabled=");
        sb.append(this.f42123m);
        sb.append(", isTv=");
        sb.append(this.f42124n);
        sb.append(", sdCardAvailable=");
        sb.append(this.f42125o);
        sb.append(", isSideloadEnabled=");
        sb.append(this.f42126p);
        sb.append(", gaid=");
        sb.append(this.f42127q);
        sb.append(", amazonAdvertisingId=");
        sb.append(this.f42128r);
        sb.append(", sit=");
        sb.append(this.f42129s);
        sb.append(", oit=");
        sb.append(this.f42130t);
        sb.append(", ort=");
        sb.append(this.f42131u);
        sb.append(", obt=");
        sb.append(this.f42132v);
        sb.append(", gpVersion=");
        return GD0.m2531m(sb, this.f42133w, ')');
    }

    public C6084o3(boolean z, String str, Integer num, float f, String str2, int i, String str3, String str4, String str5, String str6, String str7, float f2, int i2, boolean z2, int i3, boolean z3, String str8, String str9, Long l, Long l2, Long l3, Long l4, String str10) {
        this.f42111a = z;
        this.f42112b = str;
        this.f42113c = num;
        this.f42114d = f;
        this.f42115e = str2;
        this.f42116f = i;
        this.f42117g = str3;
        this.f42118h = str4;
        this.f42119i = str5;
        this.f42120j = str6;
        this.f42121k = str7;
        this.f42122l = f2;
        this.f42123m = i2;
        this.f42124n = z2;
        this.f42125o = i3;
        this.f42126p = z3;
        this.f42127q = str8;
        this.f42128r = str9;
        this.f42129s = l;
        this.f42130t = l2;
        this.f42131u = l3;
        this.f42132v = l4;
        this.f42133w = str10;
    }

    /* renamed from: b */
    public final Integer m27991b() {
        return this.f42113c;
    }

    /* renamed from: c */
    public final void m27998c(int i) {
        this.f42123m = i;
    }

    /* renamed from: d */
    public final void m28001d() {
        this.f42126p = false;
    }

    /* renamed from: b */
    public final void m27992b(float f) {
        this.f42122l = f;
    }

    /* renamed from: c */
    public final String m27997c() {
        return this.f42127q;
    }

    /* renamed from: d */
    public final void m28002d(Long l) {
        this.f42129s = l;
    }

    /* renamed from: b */
    public final void m27996b(boolean z) {
        this.f42124n = z;
    }

    /* renamed from: c */
    public final void m27999c(Long l) {
        this.f42131u = l;
    }

    /* renamed from: b */
    public final void m27993b(int i) {
        this.f42125o = i;
    }

    /* renamed from: b */
    public final void m27994b(Long l) {
        this.f42130t = l;
    }

    /* renamed from: a */
    public final void m27990a(boolean z) {
        this.f42111a = z;
    }

    /* renamed from: a */
    public final String m27984a() {
        return this.f42112b;
    }

    /* renamed from: a */
    public final void m27987a(Integer num) {
        this.f42113c = num;
    }

    /* renamed from: a */
    public final void m27985a(float f) {
        this.f42114d = f;
    }

    /* renamed from: a */
    public final void m27986a(int i) {
        this.f42116f = i;
    }

    /* renamed from: a */
    public final void m27989a(String str) {
        this.f42128r = str;
    }

    /* renamed from: a */
    public final void m27988a(Long l) {
        this.f42132v = l;
    }

    public /* synthetic */ C6084o3() {
        this(false, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 0, null, null, null, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1, false, 1, false, null, null, null, null, null, null, null);
    }
}

package com.adjust.sdk.sig;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.adjust.sdk.sig.d2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2382d2 implements InterfaceC2422l2, InterfaceC2399h {

    /* renamed from: a */
    public final C2481z f22966a;

    /* renamed from: b */
    public int f22967b = -1;

    /* renamed from: c */
    public final String[] f22968c = {"[UNINITIALIZED]"};

    /* renamed from: d */
    public final List[] f22969d = new List[1];

    /* renamed from: e */
    public final boolean[] f22970e = new boolean[1];

    /* renamed from: f */
    public Map f22971f = C2380d0.f22965a;

    /* renamed from: g */
    public final InterfaceC2463u1 f22972g;

    /* renamed from: h */
    public final InterfaceC2463u1 f22973h;

    /* renamed from: i */
    public final InterfaceC2463u1 f22974i;

    public C2382d2(C2481z c2481z) {
        this.f22966a = c2481z;
        final int i = 0;
        this.f22972g = AbstractC2467v1.m11427a(new InterfaceC2395g0(this) { // from class: com.adjust.sdk.sig.r

            /* renamed from: b */
            public final /* synthetic */ C2382d2 f23039b;

            {
                this.f23039b = this;
            }

            @Override // com.adjust.sdk.sig.InterfaceC2395g0
            /* renamed from: a */
            public final Object mo11404a() {
                switch (i) {
                    case 0:
                        return C2382d2.m11388b(this.f23039b);
                    case 1:
                        return C2382d2.m11389c(this.f23039b);
                    default:
                        return Integer.valueOf(C2382d2.m11387a(this.f23039b));
                }
            }
        });
        final int i2 = 1;
        this.f22973h = AbstractC2467v1.m11427a(new InterfaceC2395g0(this) { // from class: com.adjust.sdk.sig.r

            /* renamed from: b */
            public final /* synthetic */ C2382d2 f23039b;

            {
                this.f23039b = this;
            }

            @Override // com.adjust.sdk.sig.InterfaceC2395g0
            /* renamed from: a */
            public final Object mo11404a() {
                switch (i2) {
                    case 0:
                        return C2382d2.m11388b(this.f23039b);
                    case 1:
                        return C2382d2.m11389c(this.f23039b);
                    default:
                        return Integer.valueOf(C2382d2.m11387a(this.f23039b));
                }
            }
        });
        final int i3 = 2;
        this.f22974i = AbstractC2467v1.m11427a(new InterfaceC2395g0(this) { // from class: com.adjust.sdk.sig.r

            /* renamed from: b */
            public final /* synthetic */ C2382d2 f23039b;

            {
                this.f23039b = this;
            }

            @Override // com.adjust.sdk.sig.InterfaceC2395g0
            /* renamed from: a */
            public final Object mo11404a() {
                switch (i3) {
                    case 0:
                        return C2382d2.m11388b(this.f23039b);
                    case 1:
                        return C2382d2.m11389c(this.f23039b);
                    default:
                        return Integer.valueOf(C2382d2.m11387a(this.f23039b));
                }
            }
        });
    }

    /* renamed from: a */
    public static final int m11387a(C2382d2 c2382d2) {
        int hashCode = Arrays.hashCode((InterfaceC2422l2[]) c2382d2.f22973h.getValue()) + 1231163861;
        int i = 1;
        int i2 = 1;
        int i3 = 1;
        while (true) {
            int i4 = 0;
            if (i2 <= 0) {
                break;
            }
            int i5 = i2 - 1;
            int i6 = i3 * 31;
            String mo11392b = c2382d2.mo11391b(1 - i2).mo11392b();
            if (mo11392b != null) {
                i4 = mo11392b.hashCode();
            }
            i3 = i6 + i4;
            i2 = i5;
        }
        int i7 = 1;
        while (i > 0) {
            int i8 = i - 1;
            int i9 = i7 * 31;
            AbstractC2442p2 mo11394d = c2382d2.mo11391b(c2382d2.mo11395e() - i).mo11394d();
            i7 = i9 + (mo11394d != null ? mo11394d.toString().hashCode() : 0);
            i = i8;
        }
        return (((hashCode * 31) + i3) * 31) + i7;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: b */
    public final String mo11392b() {
        return "com.adjust.sdk.sig.755f89ae93acbe52c30f8a09";
    }

    @Override // com.adjust.sdk.sig.InterfaceC2399h
    /* renamed from: c */
    public final Set mo11393c() {
        return this.f22971f.keySet();
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: d */
    public final AbstractC2442p2 mo11394d() {
        return C2388e3.f22984a;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: e */
    public final int mo11395e() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2382d2)) {
            return false;
        }
        InterfaceC2422l2 interfaceC2422l2 = (InterfaceC2422l2) obj;
        return "com.adjust.sdk.sig.755f89ae93acbe52c30f8a09".equals(interfaceC2422l2.mo11392b()) && Arrays.equals((InterfaceC2422l2[]) this.f22973h.getValue(), (InterfaceC2422l2[]) ((C2382d2) obj).f22973h.getValue()) && 1 == interfaceC2422l2.mo11395e() && AbstractC2396g1.m11406a(mo11391b(0).mo11392b(), interfaceC2422l2.mo11391b(0).mo11392b()) && AbstractC2396g1.m11406a(mo11391b(0).mo11394d(), interfaceC2422l2.mo11391b(0).mo11394d());
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    public final List getAnnotations() {
        return C2375c0.f22963a;
    }

    public final int hashCode() {
        return ((Number) this.f22974i.getValue()).intValue();
    }

    public final String toString() {
        return AbstractC2387e2.m11403a(this);
    }

    /* renamed from: b */
    public static final InterfaceC2451r1[] m11388b(C2382d2 c2382d2) {
        C2481z c2481z = c2382d2.f22966a;
        return new InterfaceC2451r1[]{new C2483z1()};
    }

    /* renamed from: c */
    public static final InterfaceC2422l2[] m11389c(C2382d2 c2382d2) {
        InterfaceC2422l2[] interfaceC2422l2Arr;
        C2481z c2481z = c2382d2.f22966a;
        ArrayList arrayList = new ArrayList(0);
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return (arrayList == null || (interfaceC2422l2Arr = (InterfaceC2422l2[]) arrayList.toArray(new InterfaceC2422l2[0])) == null) ? AbstractC2377c2.f22964a : interfaceC2422l2Arr;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: b */
    public final InterfaceC2422l2 mo11391b(int i) {
        return ((InterfaceC2451r1[]) this.f22972g.getValue())[i].mo11420a();
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: a */
    public final String mo11390a(int i) {
        return this.f22968c[i];
    }
}

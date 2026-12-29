package p000;

import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.horcrux.svg.C3130g;
import java.util.ArrayList;

/* renamed from: Ph0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9478Ph0 {

    /* renamed from: A */
    public double[] f11754A;

    /* renamed from: B */
    public int f11755B;

    /* renamed from: C */
    public int f11756C;

    /* renamed from: D */
    public int f11757D;

    /* renamed from: E */
    public int f11758E;

    /* renamed from: F */
    public int f11759F;

    /* renamed from: G */
    public int f11760G;

    /* renamed from: H */
    public int f11761H;

    /* renamed from: I */
    public int f11762I;

    /* renamed from: J */
    public int f11763J;

    /* renamed from: K */
    public int f11764K;

    /* renamed from: L */
    public int f11765L;

    /* renamed from: M */
    public final float f11766M;

    /* renamed from: N */
    public final float f11767N;

    /* renamed from: O */
    public final float f11768O;

    /* renamed from: a */
    public final ArrayList f11769a;

    /* renamed from: b */
    public final ArrayList f11770b;

    /* renamed from: c */
    public final ArrayList f11771c;

    /* renamed from: d */
    public final ArrayList f11772d;

    /* renamed from: e */
    public final ArrayList f11773e;

    /* renamed from: f */
    public final ArrayList f11774f;

    /* renamed from: g */
    public final ArrayList f11775g;

    /* renamed from: h */
    public final ArrayList f11776h;

    /* renamed from: i */
    public final ArrayList f11777i;

    /* renamed from: j */
    public final ArrayList f11778j;

    /* renamed from: k */
    public final ArrayList f11779k;

    /* renamed from: l */
    public final ArrayList f11780l;

    /* renamed from: m */
    public final ArrayList f11781m;

    /* renamed from: n */
    public final ArrayList f11782n;

    /* renamed from: o */
    public final ArrayList f11783o;

    /* renamed from: p */
    public final ArrayList f11784p;

    /* renamed from: q */
    public double f11785q;

    /* renamed from: r */
    public C8979Gb0 f11786r;

    /* renamed from: s */
    public double f11787s;

    /* renamed from: t */
    public double f11788t;

    /* renamed from: u */
    public double f11789u;

    /* renamed from: v */
    public double f11790v;

    /* renamed from: w */
    public CK1[] f11791w;

    /* renamed from: x */
    public CK1[] f11792x;

    /* renamed from: y */
    public CK1[] f11793y;

    /* renamed from: z */
    public CK1[] f11794z;

    public C9478Ph0(float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        this.f11769a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f11770b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f11771c = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        this.f11772d = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        this.f11773e = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        this.f11774f = arrayList6;
        ArrayList arrayList7 = new ArrayList();
        this.f11775g = arrayList7;
        ArrayList arrayList8 = new ArrayList();
        this.f11776h = arrayList8;
        ArrayList arrayList9 = new ArrayList();
        this.f11777i = arrayList9;
        ArrayList arrayList10 = new ArrayList();
        this.f11778j = arrayList10;
        ArrayList arrayList11 = new ArrayList();
        this.f11779k = arrayList11;
        this.f11780l = new ArrayList();
        this.f11781m = new ArrayList();
        this.f11782n = new ArrayList();
        this.f11783o = new ArrayList();
        this.f11784p = new ArrayList();
        this.f11785q = 12.0d;
        this.f11786r = C8979Gb0.f5107p;
        CK1[] ck1Arr = new CK1[0];
        this.f11791w = ck1Arr;
        this.f11792x = new CK1[0];
        this.f11793y = new CK1[0];
        this.f11794z = new CK1[0];
        this.f11754A = new double[]{FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE};
        this.f11760G = -1;
        this.f11761H = -1;
        this.f11762I = -1;
        this.f11763J = -1;
        this.f11764K = -1;
        this.f11766M = f;
        this.f11767N = f2;
        this.f11768O = f3;
        arrayList2.add(ck1Arr);
        arrayList3.add(this.f11792x);
        arrayList4.add(this.f11793y);
        arrayList5.add(this.f11794z);
        arrayList6.add(this.f11754A);
        arrayList7.add(Integer.valueOf(this.f11760G));
        arrayList8.add(Integer.valueOf(this.f11761H));
        arrayList9.add(Integer.valueOf(this.f11762I));
        arrayList10.add(Integer.valueOf(this.f11763J));
        arrayList11.add(Integer.valueOf(this.f11764K));
        arrayList.add(this.f11786r);
        m5675e();
    }

    /* renamed from: a */
    public static CK1[] m5671a(ArrayList arrayList) {
        int size = arrayList.size();
        CK1[] ck1Arr = new CK1[size];
        for (int i = 0; i < size; i++) {
            ck1Arr[i] = (CK1) arrayList.get(i);
        }
        return ck1Arr;
    }

    /* renamed from: b */
    public static void m5672b(int i, ArrayList arrayList) {
        while (i >= 0) {
            arrayList.set(i, Integer.valueOf(((Integer) arrayList.get(i)).intValue() + 1));
            i--;
        }
    }

    /* renamed from: c */
    public final double m5673c(double d) {
        m5672b(this.f11755B, this.f11775g);
        int i = this.f11760G + 1;
        CK1[] ck1Arr = this.f11791w;
        if (i < ck1Arr.length) {
            this.f11789u = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            this.f11760G = i;
            this.f11787s = AbstractC6490eM.m29039F(ck1Arr[i], this.f11767N, this.f11766M, this.f11785q);
        }
        double d2 = this.f11787s + d;
        this.f11787s = d2;
        return d2;
    }

    /* renamed from: d */
    public final double m5674d() {
        m5672b(this.f11756C, this.f11776h);
        int i = this.f11761H + 1;
        CK1[] ck1Arr = this.f11792x;
        if (i < ck1Arr.length) {
            this.f11790v = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            this.f11761H = i;
            this.f11788t = AbstractC6490eM.m29039F(ck1Arr[i], this.f11768O, this.f11766M, this.f11785q);
        }
        return this.f11788t;
    }

    /* renamed from: e */
    public final void m5675e() {
        this.f11780l.add(Integer.valueOf(this.f11755B));
        this.f11781m.add(Integer.valueOf(this.f11756C));
        this.f11782n.add(Integer.valueOf(this.f11757D));
        this.f11783o.add(Integer.valueOf(this.f11758E));
        this.f11784p.add(Integer.valueOf(this.f11759F));
    }

    /* renamed from: f */
    public final void m5676f(C3130g c3130g, ReadableMap readableMap) {
        C8979Gb0 c8979Gb0;
        if (this.f11765L > 0) {
            c8979Gb0 = this.f11786r;
        } else {
            C3130g parentTextRoot = c3130g.getParentTextRoot();
            while (true) {
                if (parentTextRoot == null) {
                    c8979Gb0 = C8979Gb0.f5107p;
                    break;
                }
                C8979Gb0 c8979Gb02 = parentTextRoot.f27523b.f11786r;
                if (c8979Gb02 != C8979Gb0.f5107p) {
                    c8979Gb0 = c8979Gb02;
                    break;
                }
                parentTextRoot = parentTextRoot.getParentTextRoot();
            }
        }
        this.f11765L++;
        ArrayList arrayList = this.f11769a;
        if (readableMap == null) {
            arrayList.add(c8979Gb0);
            return;
        }
        C8979Gb0 c8979Gb03 = new C8979Gb0(readableMap, c8979Gb0, this.f11766M);
        this.f11785q = c8979Gb03.f5108a;
        arrayList.add(c8979Gb03);
        this.f11786r = c8979Gb03;
    }
}

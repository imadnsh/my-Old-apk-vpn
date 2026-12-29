package p000;

import android.text.TextUtils;
import com.google.android.gms.ads.AdError;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class T62 {

    /* renamed from: a */
    public float f14411a;

    /* renamed from: b */
    public boolean f14412b;

    /* renamed from: c */
    public boolean f14413c;

    /* renamed from: d */
    public float f14414d;

    /* renamed from: e */
    public int f14415e;

    /* renamed from: f */
    public boolean f14416f;

    /* renamed from: g */
    public int f14417g;

    /* renamed from: h */
    public float f14418h;

    /* renamed from: i */
    public int f14419i;

    /* renamed from: j */
    public float f14420j;

    /* renamed from: k */
    public float f14421k;

    /* renamed from: l */
    public float f14422l;

    /* renamed from: m */
    public J92 f14423m;

    /* renamed from: n */
    public float f14424n;

    /* renamed from: o */
    public float f14425o;

    /* renamed from: p */
    public float f14426p;

    /* renamed from: q */
    public int f14427q;

    /* renamed from: r */
    public boolean f14428r;

    /* renamed from: s */
    public boolean f14429s;

    /* renamed from: t */
    public EnumC13315ty1 f14430t;

    /* renamed from: u */
    public EnumC13478uy1 f14431u;

    /* renamed from: v */
    public int f14432v;

    /* renamed from: w */
    public int f14433w;

    /* renamed from: x */
    public String f14434x;

    /* renamed from: y */
    public String f14435y;

    /* renamed from: z */
    public float f14436z;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static T62 m6933a(CV0 cv0) {
        char c;
        T62 t62 = new T62();
        t62.f14411a = Float.NaN;
        t62.f14412b = false;
        t62.f14413c = true;
        t62.f14414d = Float.NaN;
        t62.f14416f = false;
        t62.f14418h = Float.NaN;
        t62.f14419i = -1;
        t62.f14420j = -1.0f;
        t62.f14421k = -1.0f;
        t62.f14422l = Float.NaN;
        t62.f14423m = J92.f6863b;
        t62.f14424n = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        t62.f14425o = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        t62.f14426p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        t62.f14427q = 1426063360;
        t62.f14428r = false;
        t62.f14429s = false;
        t62.f14430t = null;
        t62.f14431u = null;
        t62.f14432v = -1;
        t62.f14433w = -1;
        t62.f14434x = null;
        t62.f14435y = null;
        t62.f14436z = Float.NaN;
        Iterator it = cv0.iterator();
        while (it.hasNext()) {
            BV0 bv0 = (BV0) it.next();
            switch (bv0.getKey()) {
                case 0:
                    int mo648d = bv0.mo648d();
                    t62.f14412b = true;
                    t62.f14415e = mo648d;
                    break;
                case 1:
                    int mo648d2 = bv0.mo648d();
                    t62.f14416f = true;
                    t62.f14417g = mo648d2;
                    break;
                case 2:
                    t62.f14418h = (float) bv0.mo646b();
                    break;
                case 3:
                    t62.f14434x = bv0.mo647c();
                    break;
                case 4:
                    t62.m6937e((float) bv0.mo646b());
                    break;
                case 6:
                    t62.f14433w = FB1.m2168r0(bv0.mo647c());
                    break;
                case 7:
                    t62.f14432v = FB1.m2166p0(bv0.mo647c());
                    break;
                case 8:
                    CV0 mo649e = bv0.mo649e();
                    if (mo649e != null && mo649e.getF26763c() != 0) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = mo649e.iterator();
                        while (it2.hasNext()) {
                            String mo647c = ((BV0) it2.next()).mo647c();
                            if (mo647c != null) {
                                switch (mo647c.hashCode()) {
                                    case -1983120972:
                                        if (mo647c.equals("stylistic-thirteen")) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1933522176:
                                        if (mo647c.equals("stylistic-fifteen")) {
                                            c = 1;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1534462052:
                                        if (mo647c.equals("stylistic-eighteen")) {
                                            c = 2;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1195362251:
                                        if (mo647c.equals("proportional-nums")) {
                                            c = 3;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1061392823:
                                        if (mo647c.equals("lining-nums")) {
                                            c = 4;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -771984547:
                                        if (mo647c.equals("tabular-nums")) {
                                            c = 5;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -659678800:
                                        if (mo647c.equals("oldstyle-nums")) {
                                            c = 6;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 296506098:
                                        if (mo647c.equals("stylistic-eight")) {
                                            c = 7;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 309330544:
                                        if (mo647c.equals("stylistic-seven")) {
                                            c = '\b';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 310339585:
                                        if (mo647c.equals("stylistic-three")) {
                                            c = '\t';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 604478526:
                                        if (mo647c.equals("stylistic-eleven")) {
                                            c = '\n';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 979426287:
                                        if (mo647c.equals("stylistic-five")) {
                                            c = 11;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 979432035:
                                        if (mo647c.equals("stylistic-four")) {
                                            c = '\f';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 979664367:
                                        if (mo647c.equals("stylistic-nine")) {
                                            c = '\r';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1001434505:
                                        if (mo647c.equals("stylistic-one")) {
                                            c = 14;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1001438213:
                                        if (mo647c.equals("stylistic-six")) {
                                            c = 15;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1001439040:
                                        if (mo647c.equals("stylistic-ten")) {
                                            c = 16;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1001439599:
                                        if (mo647c.equals("stylistic-two")) {
                                            c = 17;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1030714463:
                                        if (mo647c.equals("stylistic-sixteen")) {
                                            c = 18;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1044065430:
                                        if (mo647c.equals("stylistic-twelve")) {
                                            c = 19;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1044067310:
                                        if (mo647c.equals("stylistic-twenty")) {
                                            c = 20;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1183323111:
                                        if (mo647c.equals("small-caps")) {
                                            c = 21;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1463562569:
                                        if (mo647c.equals("stylistic-nineteen")) {
                                            c = 22;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1648446397:
                                        if (mo647c.equals("stylistic-fourteen")) {
                                            c = 23;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2097122634:
                                        if (mo647c.equals("stylistic-seventeen")) {
                                            c = 24;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    default:
                                        c = 65535;
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                        arrayList.add("'ss13'");
                                        break;
                                    case 1:
                                        arrayList.add("'ss15'");
                                        break;
                                    case 2:
                                        arrayList.add("'ss18'");
                                        break;
                                    case 3:
                                        arrayList.add("'pnum'");
                                        break;
                                    case 4:
                                        arrayList.add("'lnum'");
                                        break;
                                    case 5:
                                        arrayList.add("'tnum'");
                                        break;
                                    case 6:
                                        arrayList.add("'onum'");
                                        break;
                                    case 7:
                                        arrayList.add("'ss08'");
                                        break;
                                    case '\b':
                                        arrayList.add("'ss07'");
                                        break;
                                    case '\t':
                                        arrayList.add("'ss03'");
                                        break;
                                    case '\n':
                                        arrayList.add("'ss11'");
                                        break;
                                    case 11:
                                        arrayList.add("'ss05'");
                                        break;
                                    case '\f':
                                        arrayList.add("'ss04'");
                                        break;
                                    case '\r':
                                        arrayList.add("'ss09'");
                                        break;
                                    case 14:
                                        arrayList.add("'ss01'");
                                        break;
                                    case 15:
                                        arrayList.add("'ss06'");
                                        break;
                                    case 16:
                                        arrayList.add("'ss10'");
                                        break;
                                    case 17:
                                        arrayList.add("'ss02'");
                                        break;
                                    case 18:
                                        arrayList.add("'ss16'");
                                        break;
                                    case 19:
                                        arrayList.add("'ss12'");
                                        break;
                                    case 20:
                                        arrayList.add("'ss20'");
                                        break;
                                    case 21:
                                        arrayList.add("'smcp'");
                                        break;
                                    case 22:
                                        arrayList.add("'ss19'");
                                        break;
                                    case 23:
                                        arrayList.add("'ss14'");
                                        break;
                                    case 24:
                                        arrayList.add("'ss17'");
                                        break;
                                }
                            }
                        }
                        t62.f14435y = TextUtils.join(", ", arrayList);
                        break;
                    } else {
                        t62.f14435y = null;
                        break;
                    }
                case 9:
                    boolean mo650f = bv0.mo650f();
                    if (mo650f != t62.f14413c) {
                        t62.f14413c = mo650f;
                        t62.m6937e(t62.f14420j);
                        t62.m6938f(t62.f14421k);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    t62.f14422l = (float) bv0.mo646b();
                    break;
                case 11:
                    t62.m6938f((float) bv0.mo646b());
                    break;
                case 15:
                    String mo647c2 = bv0.mo647c();
                    t62.f14428r = false;
                    t62.f14429s = false;
                    if (mo647c2 != null) {
                        for (String str : mo647c2.split("-")) {
                            if ("underline".equals(str)) {
                                t62.f14428r = true;
                            } else if ("strikethrough".equals(str)) {
                                t62.f14429s = true;
                            }
                        }
                        break;
                    } else {
                        break;
                    }
                case 18:
                    float mo646b = (float) bv0.mo646b();
                    if (mo646b != t62.f14426p) {
                        t62.f14426p = mo646b;
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int mo648d3 = bv0.mo648d();
                    if (mo648d3 != t62.f14427q) {
                        t62.f14427q = mo648d3;
                        break;
                    } else {
                        break;
                    }
                case 20:
                    t62.f14424n = AbstractC13263th0.m34703X((float) bv0.mo646b());
                    break;
                case 21:
                    t62.f14425o = AbstractC13263th0.m34703X((float) bv0.mo646b());
                    break;
                case 23:
                    m6934c(bv0.mo647c());
                    break;
                case 24:
                    String mo647c3 = bv0.mo647c();
                    if (mo647c3 == null) {
                        t62.f14430t = null;
                        break;
                    } else {
                        t62.f14430t = EnumC13315ty1.m34772a(mo647c3);
                        break;
                    }
                case 26:
                    t62.f14431u = EnumC13478uy1.values()[bv0.mo648d()];
                    break;
                case 27:
                    String mo647c4 = bv0.mo647c();
                    if (mo647c4 != null && !"none".equals(mo647c4)) {
                        if ("uppercase".equals(mo647c4)) {
                            t62.f14423m = J92.f6864c;
                            break;
                        } else if ("lowercase".equals(mo647c4)) {
                            t62.f14423m = J92.f6865d;
                            break;
                        } else if ("capitalize".equals(mo647c4)) {
                            t62.f14423m = J92.f6866e;
                            break;
                        } else {
                            AbstractC13498v50.m35073s("ReactNative", "Invalid textTransform: ".concat(mo647c4));
                            t62.f14423m = J92.f6863b;
                            break;
                        }
                    } else {
                        t62.f14423m = J92.f6863b;
                        break;
                    }
                case 29:
                    float mo646b2 = (float) bv0.mo646b();
                    if (mo646b2 != t62.f14414d) {
                        t62.f14414d = mo646b2;
                        t62.m6937e(t62.f14420j);
                        t62.m6938f(t62.f14421k);
                        break;
                    } else {
                        break;
                    }
            }
        }
        return t62;
    }

    /* renamed from: c */
    public static int m6934c(String str) {
        if (str != null && !AdError.UNDEFINED_DOMAIN.equals(str)) {
            if ("rtl".equals(str)) {
                return 1;
            }
            if ("ltr".equals(str)) {
                return 0;
            }
            AbstractC13498v50.m35073s("ReactNative", "Invalid layoutDirection: ".concat(str));
        }
        return -1;
    }

    /* renamed from: b */
    public final float m6935b() {
        float f = this.f14436z;
        return (Float.isNaN(this.f14411a) || Float.isNaN(f) || f <= this.f14411a) ? this.f14411a : f;
    }

    /* renamed from: d */
    public final float m6936d() {
        float m34704Y = this.f14413c ? AbstractC13263th0.m34704Y(this.f14422l, Float.NaN) : AbstractC13263th0.m34703X(this.f14422l);
        int i = this.f14419i;
        if (i > 0) {
            return m34704Y / i;
        }
        throw new IllegalArgumentException("FontSize should be a positive value. Current value: " + this.f14419i);
    }

    /* renamed from: e */
    public final void m6937e(float f) {
        this.f14420j = f;
        if (f != -1.0f) {
            f = (float) (this.f14413c ? Math.ceil(AbstractC13263th0.m34704Y(f, this.f14414d)) : Math.ceil(AbstractC13263th0.m34703X(f)));
        }
        this.f14419i = (int) f;
    }

    /* renamed from: f */
    public final void m6938f(float f) {
        this.f14421k = f;
        if (f == -1.0f) {
            this.f14411a = Float.NaN;
        } else {
            this.f14411a = this.f14413c ? AbstractC13263th0.m34704Y(f, Float.NaN) : AbstractC13263th0.m34703X(f);
        }
    }
}

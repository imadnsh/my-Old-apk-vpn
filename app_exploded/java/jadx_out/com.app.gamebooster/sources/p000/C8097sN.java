package p000;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.EnumC6898E;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: sN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8097sN implements V20, InterfaceC12461ol1 {

    /* renamed from: a */
    public final /* synthetic */ int f56937a;

    /* renamed from: b */
    public final Object f56938b;

    /* renamed from: c */
    public final Object f56939c;

    /* renamed from: d */
    public final Object f56940d;

    /* renamed from: e */
    public final Object f56941e;

    /* renamed from: f */
    public final Object f56942f;

    public /* synthetic */ C8097sN(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f56937a = i;
        this.f56938b = obj;
        this.f56939c = obj2;
        this.f56940d = obj3;
        this.f56941e = obj4;
        this.f56942f = obj5;
    }

    @Override // p000.InterfaceC12461ol1
    /* renamed from: a */
    public boolean mo30075a() {
        ArrayList arrayList = (ArrayList) this.f56942f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C12295nl1) arrayList.get(i)).f53436a.mo30075a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC12461ol1
    /* renamed from: b */
    public float mo30076b() {
        return ((Number) this.f56941e.getValue()).floatValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC12461ol1
    /* renamed from: c */
    public float mo30077c() {
        return ((Number) this.f56940d.getValue()).floatValue();
    }

    /* renamed from: d */
    public void m34222d(Object obj, String str) {
        AbstractC10379bz0.m10865q(str, "key");
        ((LinkedHashMap) this.f56938b).put(str, obj);
        W31 w31 = (W31) ((LinkedHashMap) this.f56940d).get(str);
        if (w31 != null) {
            ((C11037g02) w31).m29681j(obj);
        }
        W31 w312 = (W31) ((LinkedHashMap) this.f56941e).get(str);
        if (w312 != null) {
            ((C11037g02) w312).m29681j(obj);
        }
    }

    public String toString() {
        String str;
        switch (this.f56937a) {
            case 6:
                String str2 = (String) this.f56942f;
                StringBuilder sb = new StringBuilder("since ");
                sb.append((Am2) this.f56938b);
                sb.append(' ');
                sb.append((EnumC7738nR) this.f56940d);
                Integer num = (Integer) this.f56941e;
                String str3 = "";
                if (num != null) {
                    str = " error " + num;
                } else {
                    str = "";
                }
                sb.append(str);
                if (str2 != null) {
                    str3 = ": " + str2;
                }
                sb.append(str3);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C8097sN(int i) {
        this.f56937a = 2;
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(2, new AA0("FrescoIoBoundExecutor"));
        AbstractC10379bz0.m10864p(newFixedThreadPool, "newFixedThreadPool(...)");
        this.f56941e = newFixedThreadPool;
        ExecutorService newFixedThreadPool2 = Executors.newFixedThreadPool(i, new AA0("FrescoDecodeExecutor"));
        AbstractC10379bz0.m10864p(newFixedThreadPool2, "newFixedThreadPool(...)");
        this.f56938b = newFixedThreadPool2;
        ExecutorService newFixedThreadPool3 = Executors.newFixedThreadPool(i, new AA0("FrescoBackgroundExecutor"));
        AbstractC10379bz0.m10864p(newFixedThreadPool3, "newFixedThreadPool(...)");
        this.f56939c = newFixedThreadPool3;
        ExecutorService newFixedThreadPool4 = Executors.newFixedThreadPool(1, new AA0("FrescoLightWeightBackgroundExecutor"));
        AbstractC10379bz0.m10864p(newFixedThreadPool4, "newFixedThreadPool(...)");
        this.f56940d = newFixedThreadPool4;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(i, new AA0("FrescoBackgroundExecutor"));
        AbstractC10379bz0.m10864p(newScheduledThreadPool, "newScheduledThreadPool(...)");
        this.f56942f = newScheduledThreadPool;
    }

    public C8097sN(Am2 am2, EnumC9397Nu1 enumC9397Nu1, EnumC7738nR enumC7738nR, Integer num, String str) {
        this.f56937a = 6;
        AbstractC10379bz0.m10865q(enumC9397Nu1, "kind");
        this.f56938b = am2;
        this.f56939c = enumC9397Nu1;
        this.f56940d = enumC7738nR;
        this.f56941e = num;
        this.f56942f = str;
    }

    public C8097sN(AbstractC12141mo1 abstractC12141mo1, C8112sc c8112sc, Bitmap.Config config, ExecutorService executorService) {
        this.f56937a = 0;
        AbstractC10379bz0.m10865q(abstractC12141mo1, "platformBitmapFactory");
        AbstractC10379bz0.m10865q(config, "bitmapConfig");
        AbstractC10379bz0.m10865q(executorService, "executorService");
        this.f56938b = abstractC12141mo1;
        this.f56939c = c8112sc;
        this.f56940d = config;
        this.f56941e = executorService;
        this.f56942f = new SparseArray();
    }

    public C8097sN(Map map) {
        this.f56937a = 5;
        AbstractC10379bz0.m10865q(map, "initialState");
        this.f56938b = AbstractC10949fW0.m29450w0(map);
        this.f56939c = new LinkedHashMap();
        this.f56940d = new LinkedHashMap();
        this.f56941e = new LinkedHashMap();
        this.f56942f = new C1600YA(this, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    public C8097sN(C8380wd c8380wd, F92 f92, List list, InterfaceC2015cR interfaceC2015cR, InterfaceC9033Hb0 interfaceC9033Hb0) {
        int i;
        String str;
        int i2;
        List list2;
        C8380wd c8380wd2 = c8380wd;
        F92 f922 = f92;
        this.f56937a = 4;
        this.f56938b = c8380wd2;
        this.f56939c = list;
        OM0 om0 = OM0.f10863c;
        final int i3 = 0;
        this.f56940d = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0(this) { // from class: T21

            /* renamed from: b */
            public final /* synthetic */ C8097sN f14347b;

            {
                this.f14347b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                Object obj;
                Object obj2;
                switch (i3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) this.f14347b.f56942f;
                        if (arrayList.isEmpty()) {
                            obj = null;
                        } else {
                            Object obj3 = arrayList.get(0);
                            float mo30077c = ((C12295nl1) obj3).f53436a.mo30077c();
                            int m7475H = Uv2.m7475H(arrayList);
                            int i4 = 1;
                            if (1 <= m7475H) {
                                while (true) {
                                    Object obj4 = arrayList.get(i4);
                                    float mo30077c2 = ((C12295nl1) obj4).f53436a.mo30077c();
                                    if (Float.compare(mo30077c, mo30077c2) < 0) {
                                        obj3 = obj4;
                                        mo30077c = mo30077c2;
                                    }
                                    if (i4 != m7475H) {
                                        i4++;
                                    }
                                }
                            }
                            obj = obj3;
                        }
                        C12295nl1 c12295nl1 = (C12295nl1) obj;
                        return Float.valueOf(c12295nl1 != null ? c12295nl1.f53436a.mo30077c() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    default:
                        ArrayList arrayList2 = (ArrayList) this.f14347b.f56942f;
                        if (arrayList2.isEmpty()) {
                            obj2 = null;
                        } else {
                            Object obj5 = arrayList2.get(0);
                            float m31910c = ((C12295nl1) obj5).f53436a.f46373i.m31910c();
                            int m7475H2 = Uv2.m7475H(arrayList2);
                            int i5 = 1;
                            if (1 <= m7475H2) {
                                while (true) {
                                    Object obj6 = arrayList2.get(i5);
                                    float m31910c2 = ((C12295nl1) obj6).f53436a.f46373i.m31910c();
                                    if (Float.compare(m31910c, m31910c2) < 0) {
                                        obj5 = obj6;
                                        m31910c = m31910c2;
                                    }
                                    if (i5 != m7475H2) {
                                        i5++;
                                    }
                                }
                            }
                            obj2 = obj5;
                        }
                        C12295nl1 c12295nl12 = (C12295nl1) obj2;
                        return Float.valueOf(c12295nl12 != null ? c12295nl12.f53436a.f46373i.m31910c() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
            }
        });
        final int i4 = 1;
        this.f56941e = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0(this) { // from class: T21

            /* renamed from: b */
            public final /* synthetic */ C8097sN f14347b;

            {
                this.f14347b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                Object obj;
                Object obj2;
                switch (i4) {
                    case 0:
                        ArrayList arrayList = (ArrayList) this.f14347b.f56942f;
                        if (arrayList.isEmpty()) {
                            obj = null;
                        } else {
                            Object obj3 = arrayList.get(0);
                            float mo30077c = ((C12295nl1) obj3).f53436a.mo30077c();
                            int m7475H = Uv2.m7475H(arrayList);
                            int i42 = 1;
                            if (1 <= m7475H) {
                                while (true) {
                                    Object obj4 = arrayList.get(i42);
                                    float mo30077c2 = ((C12295nl1) obj4).f53436a.mo30077c();
                                    if (Float.compare(mo30077c, mo30077c2) < 0) {
                                        obj3 = obj4;
                                        mo30077c = mo30077c2;
                                    }
                                    if (i42 != m7475H) {
                                        i42++;
                                    }
                                }
                            }
                            obj = obj3;
                        }
                        C12295nl1 c12295nl1 = (C12295nl1) obj;
                        return Float.valueOf(c12295nl1 != null ? c12295nl1.f53436a.mo30077c() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    default:
                        ArrayList arrayList2 = (ArrayList) this.f14347b.f56942f;
                        if (arrayList2.isEmpty()) {
                            obj2 = null;
                        } else {
                            Object obj5 = arrayList2.get(0);
                            float m31910c = ((C12295nl1) obj5).f53436a.f46373i.m31910c();
                            int m7475H2 = Uv2.m7475H(arrayList2);
                            int i5 = 1;
                            if (1 <= m7475H2) {
                                while (true) {
                                    Object obj6 = arrayList2.get(i5);
                                    float m31910c2 = ((C12295nl1) obj6).f53436a.f46373i.m31910c();
                                    if (Float.compare(m31910c, m31910c2) < 0) {
                                        obj5 = obj6;
                                        m31910c = m31910c2;
                                    }
                                    if (i5 != m7475H2) {
                                        i5++;
                                    }
                                }
                            }
                            obj2 = obj5;
                        }
                        C12295nl1 c12295nl12 = (C12295nl1) obj2;
                        return Float.valueOf(c12295nl12 != null ? c12295nl12.f53436a.f46373i.m31910c() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
            }
        });
        C12787ql1 c12787ql1 = f922.f4061b;
        C8380wd c8380wd3 = AbstractC8449xd.f60474a;
        ArrayList arrayList = c8380wd2.f59825d;
        String str2 = c8380wd2.f59823b;
        C12994s00 c12994s00 = C12994s00.f56619a;
        List m34819o1 = arrayList != null ? AbstractC8207tz.m34819o1(new C12101mb0(9), arrayList) : c12994s00;
        ArrayList arrayList2 = new ArrayList();
        C1181Rh c1181Rh = new C1181Rh();
        int size = m34819o1.size();
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            C8315vd c8315vd = (C8315vd) m34819o1.get(i5);
            C8315vd m35176a = C8315vd.m35176a(c8315vd, c12787ql1.m33681a((C12787ql1) c8315vd.f59219a), i3, 14);
            Object obj = m35176a.f59219a;
            int i7 = m35176a.f59221c;
            int i8 = m35176a.f59220b;
            while (i6 < i8 && !c1181Rh.isEmpty()) {
                C8315vd c8315vd2 = (C8315vd) c1181Rh.last();
                List list3 = m34819o1;
                int i9 = c8315vd2.f59221c;
                C12994s00 c12994s002 = c12994s00;
                Object obj2 = c8315vd2.f59219a;
                if (i8 < i9) {
                    arrayList2.add(new C8315vd(obj2, i6, i8));
                    i6 = i8;
                    m34819o1 = list3;
                    c12994s00 = c12994s002;
                } else {
                    int i10 = size;
                    arrayList2.add(new C8315vd(obj2, i6, i9));
                    i6 = c8315vd2.f59221c;
                    while (!c1181Rh.isEmpty() && i6 == ((C8315vd) c1181Rh.last()).f59221c) {
                        c1181Rh.removeLast();
                    }
                    m34819o1 = list3;
                    c12994s00 = c12994s002;
                    size = i10;
                }
            }
            List list4 = m34819o1;
            C12994s00 c12994s003 = c12994s00;
            int i11 = size;
            if (i6 < i8) {
                arrayList2.add(new C8315vd(c12787ql1, i6, i8));
                i6 = i8;
            }
            C8315vd c8315vd3 = (C8315vd) c1181Rh.m6463m();
            if (c8315vd3 != null) {
                int i12 = c8315vd3.f59221c;
                Object obj3 = c8315vd3.f59219a;
                int i13 = c8315vd3.f59220b;
                if (i13 == i8 && i12 == i7) {
                    c1181Rh.removeLast();
                    c1181Rh.addLast(new C8315vd(((C12787ql1) obj3).m33681a((C12787ql1) obj), i8, i7));
                } else if (i13 == i12) {
                    arrayList2.add(new C8315vd(obj3, i13, i12));
                    c1181Rh.removeLast();
                    c1181Rh.addLast(new C8315vd(obj, i8, i7));
                } else if (i12 >= i7) {
                    c1181Rh.addLast(new C8315vd(((C12787ql1) obj3).m33681a((C12787ql1) obj), i8, i7));
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                c1181Rh.addLast(new C8315vd(obj, i8, i7));
            }
            i5++;
            m34819o1 = list4;
            c12994s00 = c12994s003;
            size = i11;
            i3 = 0;
        }
        C12994s00 c12994s004 = c12994s00;
        while (i6 <= str2.length() && !c1181Rh.isEmpty()) {
            C8315vd c8315vd4 = (C8315vd) c1181Rh.last();
            Object obj4 = c8315vd4.f59219a;
            int i14 = c8315vd4.f59221c;
            arrayList2.add(new C8315vd(obj4, i6, i14));
            while (!c1181Rh.isEmpty() && i14 == ((C8315vd) c1181Rh.last()).f59221c) {
                c1181Rh.removeLast();
            }
            i6 = i14;
        }
        if (i6 < str2.length()) {
            arrayList2.add(new C8315vd(c12787ql1, i6, str2.length()));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new C8315vd(c12787ql1, 0, 0));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i15 = i;
        while (i15 < size2) {
            C8315vd c8315vd5 = (C8315vd) arrayList2.get(i15);
            int i16 = c8315vd5.f59220b;
            int i17 = c8315vd5.f59221c;
            if (i16 != i17) {
                str = str2.substring(i16, i17);
                AbstractC10379bz0.m10864p(str, "substring(...)");
            } else {
                str = "";
            }
            List m35810a = AbstractC8449xd.m35810a(c8380wd2, i16, i17, new C0301Eb(1));
            C8380wd c8380wd4 = new C8380wd(str, m35810a == null ? c12994s004 : m35810a);
            C12787ql1 c12787ql12 = (C12787ql1) c8315vd5.f59219a;
            if (c12787ql12.f55749b == 0) {
                i2 = size2;
                c12787ql12 = new C12787ql1(c12787ql12.f55748a, c12787ql1.f55749b, c12787ql12.f55750c, c12787ql12.f55751d, c12787ql12.f55752e, c12787ql12.f55753f, c12787ql12.f55754g, c12787ql12.f55755h, c12787ql12.f55756i);
            } else {
                i2 = size2;
            }
            F92 f923 = new F92(f922.f4060a, c12787ql1.m33681a(c12787ql12));
            ?? r6 = c8380wd4.f59822a;
            C12994s00 c12994s005 = r6 == 0 ? c12994s004 : r6;
            List list5 = (List) this.f56939c;
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i18 = 0;
            while (i18 < size3) {
                C8315vd c8315vd6 = (C8315vd) list5.get(i18);
                C12787ql1 c12787ql13 = c12787ql1;
                int i19 = c8315vd6.f59220b;
                F92 f924 = f923;
                int i20 = c8315vd6.f59221c;
                if (AbstractC8449xd.m35811b(i16, i17, i19, i20)) {
                    if (i16 > i19 || i20 > i17) {
                        AbstractC13308tw0.m34767a("placeholder can not overlap with paragraph.");
                    }
                    list2 = list5;
                    arrayList4.add(new C8315vd(c8315vd6.f59219a, i19 - i16, i20 - i16));
                } else {
                    list2 = list5;
                }
                i18++;
                list5 = list2;
                f923 = f924;
                c12787ql1 = c12787ql13;
            }
            arrayList3.add(new C12295nl1(new C6703ha(str, f923, c12994s005, arrayList4, interfaceC9033Hb0, interfaceC2015cR), i16, i17));
            i15++;
            c8380wd2 = c8380wd;
            f922 = f92;
            size2 = i2;
        }
        this.f56942f = arrayList3;
    }

    public C8097sN(EnumC6898E enumC6898E) {
        this.f56937a = 7;
        this.f56938b = enumC6898E;
        this.f56939c = null;
        this.f56940d = null;
        this.f56941e = null;
        this.f56942f = null;
    }

    public C8097sN(EnumC6898E enumC6898E, byte[] bArr) {
        this.f56937a = 7;
        this.f56938b = enumC6898E;
        this.f56939c = bArr;
        this.f56940d = null;
        this.f56941e = null;
        this.f56942f = null;
    }
}

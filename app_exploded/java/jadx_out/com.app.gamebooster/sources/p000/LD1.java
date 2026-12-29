package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.ironsource.mediationsdk.C5142d;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class LD1 {

    /* renamed from: a */
    public static final C13344u80 f8524a = new C13344u80(AbstractC11370i30.f46824g);

    /* renamed from: b */
    public static final C13344u80 f8525b = new C13344u80(AbstractC11370i30.f46822e);

    /* renamed from: c */
    public static final C13344u80 f8526c = new C13344u80(AbstractC11370i30.f46821d);

    /* renamed from: a */
    public static final void m4314a(float f, String str, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1274978751);
        int i2 = (c6548fC.m29343c(f) ? 4 : 2) | i | (c6548fC.m29349f(str) ? 32 : 16);
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            AbstractC0492HP.m3119a(LV1.m4393m(AbstractC10369bv2.m10794p(H02.m2936h(AbstractC13032sC2.m34167U(f), new C0171Ca(2131231378)), f / 2), Ls2.m4564b(Ls2.m4565c("app://route/Games?filter=A_Z", str, null))), C7785o7.f53756f, AbstractC10369bv2.f22150a, c6548fC, 384, 0);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new GD1(f, str, i);
        }
    }

    /* renamed from: b */
    public static final void m4315b(final Ns2 ns2, final float f, Bitmap bitmap, String str, InterfaceC1537XB interfaceC1537XB, int i) {
        final Bitmap bitmap2;
        float f2;
        Ns2 ns22;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(989675999);
        int i2 = (c6548fC.m29349f(ns2) ? 4 : 2) | i | (c6548fC.m29343c(f) ? 32 : 16) | (c6548fC.m29353h(bitmap) ? 256 : 128) | (c6548fC.m29349f(str) ? 2048 : 1024);
        if (c6548fC.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
            final float f3 = 2;
            final float m29585q = f - ((C10987fk0.m29585q(0.05f * f, f3, 5) + f3) * f3);
            InterfaceC10978fh0 m4393m = LV1.m4393m(H02.m2936h(AbstractC13032sC2.m34167U(f), new C0171Ca(2131231385)), Ls2.m4564b(Ls2.m4565c("app://game?packageName=".concat(ns2.f10501a), str, null)));
            bitmap2 = bitmap;
            Function2 function2 = new Function2() { // from class: HD1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                    int intValue = ((Integer) obj2).intValue();
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29327O(intValue & 1, (intValue & 3) != 2)) {
                        AbstractC0492HP.m3119a(H02.m2936h(AbstractC13032sC2.m34167U(f - (f3 * 2)), new C0171Ca(2131231384)), C7785o7.f53756f, FB1.m2174x0(183760031, new ED1(m29585q, bitmap2, ns2), c6548fC2), c6548fC2, 384, 0);
                    } else {
                        c6548fC2.m29330R();
                    }
                    return Ti2.f14964a;
                }
            };
            f2 = f;
            ns22 = ns2;
            AbstractC0492HP.m3119a(m4393m, C7785o7.f53756f, FB1.m2174x0(-2111107651, function2, c6548fC), c6548fC, 384, 0);
        } else {
            bitmap2 = bitmap;
            f2 = f;
            ns22 = ns2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new FD1(ns22, f2, bitmap2, str, i);
        }
    }

    /* renamed from: c */
    public static final void m4316c(C11904lK1 c11904lK1, String str, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-987089239);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(c11904lK1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 256 : 128;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            LV1.m4375c(c11904lK1.m32196a(), 0, 1, FB1.m2174x0(-1926993889, new C7946qF(5, c8352wB, str), c6548fC), c6548fC, 3072, 2);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(c11904lK1, str, c8352wB, i, 9);
        }
    }

    /* renamed from: d */
    public static final void m4317d(final Js2 js2, Map map, final boolean z, String str, InterfaceC1537XB interfaceC1537XB, final int i) {
        Map map2;
        String str2;
        Map map3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-193181686);
        int i2 = (c6548fC.m29353h(js2) ? 4 : 2) | i | (c6548fC.m29353h(map) ? 32 : 16);
        if (c6548fC.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
            if (js2 == null || (map3 = js2.f7489i) == null) {
                map3 = C13157t00.f57499a;
            }
            C8668Ah0 c8668Ah0 = new C8668Ah0(map3);
            if (js2 == null || js2.f7481a) {
                if (js2 != null) {
                    List list = js2.f7483c;
                    if (js2.f7482b && !list.isEmpty()) {
                        if (z) {
                            c6548fC.m29337Y(-963994550);
                            map2 = map;
                            str2 = str;
                            m4319f(list, map2, c8668Ah0, str2, c6548fC, i2 & 7280);
                            c6548fC.m29367p(false);
                        } else {
                            map2 = map;
                            str2 = str;
                            c6548fC.m29337Y(-963991959);
                            m4320g(list, map2, c8668Ah0, str2, c6548fC, i2 & 7280);
                            c6548fC.m29367p(false);
                        }
                    }
                }
                map2 = map;
                str2 = str;
                c6548fC.m29337Y(-963996028);
                m4318e(c8668Ah0, c6548fC, 0);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29337Y(-963999477);
                Hs2.m3328a(c8668Ah0, c6548fC, 0);
                c6548fC.m29367p(false);
                map2 = map;
                str2 = str;
            }
        } else {
            map2 = map;
            str2 = str;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            final Map map4 = map2;
            final String str3 = str2;
            m29369r.f9985d = new Function2(map4, z, str3, i) { // from class: ID1

                /* renamed from: b */
                public final /* synthetic */ Object f6241b;

                /* renamed from: c */
                public final /* synthetic */ boolean f6242c;

                /* renamed from: d */
                public final /* synthetic */ String f6243d;

                /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(3457);
                    LD1.m4317d(Js2.this, this.f6241b, this.f6242c, this.f6243d, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: e */
    public static final void m4318e(C8668Ah0 c8668Ah0, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-277578986);
        int i2 = (c6548fC.m29353h(c8668Ah0) ? 4 : 2) | i;
        if (c6548fC.m29327O(i2 & 1, (i2 & 3) != 2)) {
            LV1.m4375c(AbstractC12776qh2.m33638g0(AbstractC13032sC2.m34197u(C10652dh0.f43526a), 16), 1, 1, FB1.m2174x0(-1078386208, new C7526kJ(c8668Ah0, 1), c6548fC), c6548fC, 3072, 0);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7950qJ(c8668Ah0, i, 2);
        }
    }

    /* renamed from: f */
    public static final void m4319f(List list, Map map, C8668Ah0 c8668Ah0, String str, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1016550181);
        int i2 = i | (c6548fC.m29353h(list) ? 4 : 2) | (c6548fC.m29353h(map) ? 32 : 16) | (c6548fC.m29353h(c8668Ah0) ? 256 : 128);
        if (c6548fC.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
            float f = 16;
            float f2 = 44;
            LV1.m4375c(AbstractC13032sC2.m34197u(C10652dh0.f43526a).mo28858b(new C12621pk1(AbstractC12776qh2.m33658r0(f), AbstractC12776qh2.m33658r0(f), AbstractC12776qh2.m33658r0(f), AbstractC12776qh2.m33658r0(f))), 0, 0, FB1.m2174x0(814733723, new JD1(c8668Ah0, AbstractC8207tz.m34820p1(list, 3), C10987fk0.m29585q(C10987fk0.m29585q((C0625JV.m3802b(((C0625JV) c6548fC.m29357j(AbstractC1149RC.f12940a)).f7193a) - (2 * f)) / 4, f2, 86) * 0.86f, f2, 66), map, str, 1), c6548fC), c6548fC, 3072, 6);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new KD1(list, map, c8668Ah0, str, i, 1);
        }
    }

    /* renamed from: g */
    public static final void m4320g(List list, Map map, C8668Ah0 c8668Ah0, String str, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1953268751);
        int i2 = i | (c6548fC.m29353h(list) ? 4 : 2) | (c6548fC.m29353h(map) ? 32 : 16) | (c6548fC.m29353h(c8668Ah0) ? 256 : 128);
        if (c6548fC.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
            float f = 18;
            float f2 = 2;
            LV1.m4375c(AbstractC12776qh2.m33638g0(AbstractC13032sC2.m34197u(C10652dh0.f43526a), f), 0, 0, FB1.m2174x0(534073019, new JD1(c8668Ah0, AbstractC8207tz.m34820p1(list, 2), C10987fk0.m29585q(((C0625JV.m3802b(((C0625JV) c6548fC.m29357j(AbstractC1149RC.f12940a)).f7193a) - (f * f2)) - 10) / f2, 44, 58), map, str, 0), c6548fC), c6548fC, 3072, 6);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new KD1(list, map, c8668Ah0, str, i, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [iI1] */
    /* renamed from: h */
    public static final Map m4321h(Context context, Js2 js2) {
        Bitmap bitmap;
        if (js2 == null) {
            return C13157t00.f57499a;
        }
        List list = js2.f7483c;
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(list, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((Ns2) it.next()).f10501a;
            AbstractC10379bz0.m10865q(context, C5142d.f36183E);
            File m6800b = Ss2.m6800b(context, str);
            if (m6800b.exists()) {
                try {
                    bitmap = BitmapFactory.decodeFile(m6800b.getAbsolutePath());
                } catch (Throwable th) {
                    bitmap = AbstractC13426uh0.m34972o(th);
                }
                r4 = bitmap instanceof C11411iI1 ? null : bitmap;
            }
            linkedHashMap.put(str, r4);
        }
        return linkedHashMap;
    }

    /* renamed from: i */
    public static final InterfaceC10978fh0 m4322i() {
        return AbstractC10369bv2.m10794p(H02.m2936h(AbstractC13032sC2.m34197u(C10652dh0.f43526a), new C0171Ca(2131231380)), 22);
    }
}

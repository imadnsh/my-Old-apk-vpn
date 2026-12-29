package p000;

import android.R;
import android.app.RemoteAction;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import com.app.gamebooster.turbomodule.dnsoptimizer.NativeDnsOptimizerModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.ironsource.C3427He;
import com.ironsource.C3696We;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.IOUtils;

/* renamed from: Ib */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0567Ib implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f6474a;

    /* renamed from: b */
    public final /* synthetic */ Object f6475b;

    /* renamed from: c */
    public final /* synthetic */ Object f6476c;

    /* renamed from: d */
    public final /* synthetic */ Object f6477d;

    public /* synthetic */ C0567Ib(C1083QE c1083qe, C12293nk2 c12293nk2, ZA0 za0, C11423iO1 c11423iO1) {
        this.f6474a = 2;
        this.f6475b = c1083qe;
        this.f6476c = za0;
        this.f6477d = c11423iO1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference failed for: r2v34, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ti2 invoke$lambda$2;
        AbstractC1191Rq mo1048c;
        C82 c82;
        InterfaceC8202tu interfaceC8202tu;
        List actions;
        C8352wB c8352wB;
        boolean shouldShowIcon;
        Ti2 ti2;
        C10768eN0 c10768eN0;
        C8315vd c8315vd;
        Integer m7839e;
        Integer m7838d;
        Integer m7838d2;
        Integer m7839e2;
        C10738e92 c10738e92;
        C10738e92 c10738e922;
        C10901f92 c10901f92;
        C10901f92 c10901f922;
        C10738e92 c10738e923;
        C10738e92 c10738e924;
        C10901f92 c10901f923;
        C10901f92 c10901f924;
        Integer m7838d3;
        Integer m7839e3;
        Integer m7839e4;
        Integer m7838d4;
        PH1 ph1;
        Ti2 m20088a;
        int i = this.f6474a;
        int i2 = 28;
        int i3 = 4;
        B82 b82 = null;
        int i4 = 3;
        Ti2 ti22 = Ti2.f14964a;
        final int i5 = 0;
        Object obj2 = this.f6477d;
        Object obj3 = this.f6476c;
        Object obj4 = this.f6475b;
        switch (i) {
            case 0:
                C0844Mb c0844Mb = (C0844Mb) obj4;
                C7482jd c7482jd = (C7482jd) obj3;
                TE1 te1 = (TE1) obj2;
                C6706hd c6706hd = (C6706hd) obj;
                AbstractC6490eM.m29089t0(c6706hd, c0844Mb.f9412c);
                C9433Ol1 c9433Ol1 = c6706hd.f46409e;
                Object m4751a = C0844Mb.m4751a(c0844Mb, c9433Ol1.getValue());
                if (!AbstractC10379bz0.m10859k(m4751a, c9433Ol1.getValue())) {
                    c0844Mb.f9412c.f50150b.setValue(m4751a);
                    c7482jd.f50150b.setValue(m4751a);
                    c6706hd.m30078a();
                    te1.f14597a = true;
                }
                return ti22;
            case 1:
                invoke$lambda$2 = CleanUpWhenOpportunityExpires.invoke$lambda$2((CleanUpWhenOpportunityExpires) obj4, (AdPlayer) obj3, (C14217zZ1) obj2, (Throwable) obj);
                return invoke$lambda$2;
            case 2:
                C1083QE c1083qe = (C1083QE) obj4;
                ZA0 za0 = (ZA0) obj3;
                C11423iO1 c11423iO1 = (C11423iO1) obj2;
                float floatValue = ((Float) obj).floatValue();
                float f = c1083qe.f12337c ? 1.0f : -1.0f;
                C11912lO1 c11912lO1 = c1083qe.f12336b;
                long m32206e = c11912lO1.m32206e(c11912lO1.m32209h(f * floatValue));
                C11912lO1 c11912lO12 = c11423iO1.f47097a;
                float m32208g = c11912lO1.m32208g(c11912lO1.m32206e(c11912lO12.m32204c(c11912lO12.f51547k, m32206e, 1))) * f;
                if (Math.abs(m32208g) < Math.abs(floatValue)) {
                    za0.mo8854c(AbstractC0492HP.m3120b("Scroll animation cancelled because scroll was not consumed (" + m32208g + " < " + floatValue + ')', null));
                }
                return ti22;
            case 3:
                C10768eN0 c10768eN02 = (C10768eN0) obj4;
                B82 b822 = (B82) obj3;
                InterfaceC13578vd1 interfaceC13578vd1 = (InterfaceC13578vd1) obj2;
                InterfaceC0562IW interfaceC0562IW = (InterfaceC0562IW) obj;
                C10901f92 m29106d = c10768eN02.m29106d();
                if (m29106d == null) {
                    return ti22;
                }
                InterfaceC8202tu m3155B = interfaceC0562IW.mo3594h0().m3155B();
                long j = ((C13512v92) c10768eN02.f44045A.getValue()).f58877a;
                long j2 = ((C13512v92) c10768eN02.f44046B.getValue()).f58877a;
                C10738e92 c10738e925 = m29106d.f44681a;
                S21 s21 = c10738e925.f43866b;
                Z82 z82 = c10738e925.f43865a;
                C1760aa c1760aa = c10768eN02.f44071y;
                long j3 = c10768eN02.f44072z;
                if (!C13512v92.m35088c(j)) {
                    c1760aa.m9293g(j3);
                    int mo238N = interfaceC13578vd1.mo238N(C13512v92.m35091f(j));
                    int mo238N2 = interfaceC13578vd1.mo238N(C13512v92.m35090e(j));
                    if (mo238N != mo238N2) {
                        m3155B.mo28760m(c10738e925.m29018i(mo238N, mo238N2), c1760aa);
                    }
                } else if (!C13512v92.m35088c(j2)) {
                    long m2121b = z82.f19050b.m2121b();
                    C8604zz c8604zz = m2121b == 16 ? null : new C8604zz(m2121b);
                    long j4 = c8604zz != null ? c8604zz.f62156a : C8604zz.f62149b;
                    c1760aa.m9293g(C8604zz.m36408b(C8604zz.m36410d(j4) * 0.2f, j4));
                    int mo238N3 = interfaceC13578vd1.mo238N(C13512v92.m35091f(j2));
                    int mo238N4 = interfaceC13578vd1.mo238N(C13512v92.m35090e(j2));
                    if (mo238N3 != mo238N4) {
                        m3155B.mo28760m(c10738e925.m29018i(mo238N3, mo238N4), c1760aa);
                    }
                } else if (!C13512v92.m35088c(b822.f883b)) {
                    c1760aa.m9293g(j3);
                    long j5 = b822.f883b;
                    int mo238N5 = interfaceC13578vd1.mo238N(C13512v92.m35091f(j5));
                    int mo238N6 = interfaceC13578vd1.mo238N(C13512v92.m35090e(j5));
                    if (mo238N5 != mo238N6) {
                        m3155B.mo28760m(c10738e925.m29018i(mo238N5, mo238N6), c1760aa);
                    }
                }
                boolean z = c10738e925.m29013d() && z82.f19054f != 3;
                if (z) {
                    long j6 = c10738e925.f43867c;
                    C11403iE1 m7504g = Uv2.m7504g(0L, (Float.floatToRawIntBits((int) (j6 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j6 >> 32)) << 32));
                    m3155B.mo28761n();
                    InterfaceC8202tu.m34762s(m3155B, m7504g);
                }
                PX1 px1 = z82.f19050b.f4060a;
                C13506v72 c13506v72 = px1.f11643m;
                D82 d82 = px1.f11631a;
                if (c13506v72 == null) {
                    c13506v72 = C13506v72.f58855b;
                }
                C13506v72 c13506v722 = c13506v72;
                C13064sS1 c13064sS1 = px1.f11644n;
                if (c13064sS1 == null) {
                    c13064sS1 = C13064sS1.f57001d;
                }
                C13064sS1 c13064sS12 = c13064sS1;
                AbstractC0626JW abstractC0626JW = px1.f11646p;
                if (abstractC0626JW == null) {
                    abstractC0626JW = G70.f4784a;
                }
                AbstractC0626JW abstractC0626JW2 = abstractC0626JW;
                try {
                    mo1048c = d82.mo1048c();
                    c82 = C82.f1656a;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (mo1048c != null) {
                        interfaceC8202tu = m3155B;
                        S21.m6605j(s21, interfaceC8202tu, mo1048c, d82 != c82 ? d82.mo1046a() : 1.0f, c13064sS12, c13506v722, abstractC0626JW2);
                    } else {
                        interfaceC8202tu = m3155B;
                        S21.m6604i(s21, interfaceC8202tu, d82 != c82 ? d82.mo1047b() : C8604zz.f62149b, c13064sS12, c13506v722, abstractC0626JW2);
                    }
                    if (!z) {
                        return ti22;
                    }
                    interfaceC8202tu.mo28755h();
                    return ti22;
                } catch (Throwable th2) {
                    th = th2;
                    if (z) {
                        m3155B.mo28755h();
                    }
                    throw th;
                }
            case 4:
                VE1 ve1 = (VE1) obj4;
                C6706hd c6706hd2 = (C6706hd) obj;
                float floatValue2 = ((Number) c6706hd2.f46409e.getValue()).floatValue() - ve1.f16160a;
                float mo1881a = ((FN1) obj3).mo1881a(floatValue2);
                ve1.f16160a = ((Number) c6706hd2.f46409e.getValue()).floatValue();
                ((VE1) obj2).f16160a = ((Number) ((C12278nf2) c6706hd2.f46405a).f53375b.invoke(c6706hd2.f46410f)).floatValue();
                if (Math.abs(floatValue2 - mo1881a) > 0.5f) {
                    c6706hd2.m30078a();
                }
                return ti22;
            case 5:
                Context context = (Context) obj3;
                InterfaceC12691q72 interfaceC12691q72 = (InterfaceC12691q72) obj2;
                C7793oF c7793oF = (C7793oF) obj;
                ?? r2 = ((C10242b72) obj4).f21671a;
                int size = ((Collection) r2).size();
                int i6 = 0;
                while (i6 < size) {
                    AbstractC10079a72 abstractC10079a72 = (AbstractC10079a72) r2.get(i6);
                    if (abstractC10079a72 instanceof C11873l72) {
                        C11873l72 c11873l72 = (C11873l72) abstractC10079a72;
                        C7793oF.m32956b(c7793oF, new C2025ca(c11873l72, i3), ((C11873l72) abstractC10079a72).f51372c == 0 ? null : new C8352wB(new C1417VP(c11873l72, i5), true, -1930700965), new C1401V9(9, c11873l72, interfaceC12691q72), 6);
                    } else {
                        if (!(abstractC10079a72 instanceof C12854r72)) {
                            i5 = 0;
                            if (abstractC10079a72 instanceof C12528p72) {
                                c7793oF.f53875a.add(H02.f5428c);
                            }
                        } else if (Build.VERSION.SDK_INT >= i2) {
                            C12854r72 c12854r72 = (C12854r72) abstractC10079a72;
                            if (context != null) {
                                int i7 = c12854r72.f55971c;
                                TextClassification textClassification = c12854r72.f55970b;
                                if (i7 < 0) {
                                    C2025ca c2025ca = new C2025ca(textClassification, 16);
                                    Drawable icon = textClassification.getIcon();
                                    i5 = 0;
                                    C7793oF.m32956b(c7793oF, c2025ca, icon != null ? new C8352wB(new C1417VP(icon, r12), true, -1123224187) : null, new C11547j72(i5, context, textClassification), 6);
                                } else {
                                    i5 = 0;
                                    actions = textClassification.getActions();
                                    RemoteAction remoteAction = (RemoteAction) actions.get(i7);
                                    boolean z2 = i7 == 0;
                                    C2025ca c2025ca2 = new C2025ca(remoteAction, 17);
                                    if (!z2) {
                                        shouldShowIcon = remoteAction.shouldShowIcon();
                                        if (!shouldShowIcon) {
                                            c8352wB = null;
                                            C7793oF.m32956b(c7793oF, c2025ca2, c8352wB, new KN1(remoteAction, 8), 6);
                                        }
                                    }
                                    c8352wB = new C8352wB(new C1417VP(remoteAction, 2), true, -1261173016);
                                    C7793oF.m32956b(c7793oF, c2025ca2, c8352wB, new KN1(remoteAction, 8), 6);
                                }
                            }
                        }
                        i6++;
                        i2 = 28;
                        i3 = 4;
                    }
                    i5 = 0;
                    i6++;
                    i2 = 28;
                    i3 = 4;
                }
                return ti22;
            case 6:
                XN0 xn0 = (XN0) obj4;
                YE1 ye1 = new YE1();
                NN0 nn0 = new NN0((C10933fO0) obj3, ye1, (Function1) obj2, i5);
                xn0.getLifecycle().mo3078a(nn0);
                return new C1927b3(xn0, nn0, ye1);
            case 7:
                ti2 = NativeDnsOptimizerModule.settleOnce$lambda$2((AtomicBoolean) obj4, (InterfaceC13254te0) obj3, (Promise) obj2, (WritableMap) obj);
                return ti2;
            case 8:
                ReactInstance reactInstance = (ReactInstance) obj;
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(reactInstance, "reactInstance");
                reactInstance.callFunctionOnModule((String) obj4, (String) obj3, (WritableNativeArray) obj2);
                return ti22;
            case 9:
                C12887rL1 c12887rL1 = (C12887rL1) obj4;
                C13702wL1 c13702wL1 = (C13702wL1) obj2;
                O31 o31 = c12887rL1.f56082b;
                if (o31.m5130b(obj3)) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4810q(obj3, "Key ", " was used multiple times ").toString());
                }
                c12887rL1.f56081a.remove(obj3);
                o31.m5141m(obj3, c13702wL1);
                return new C1927b3(c12887rL1, obj3, c13702wL1, i4);
            case 10:
                C11437iV1 c11437iV1 = (C11437iV1) obj4;
                C12732qP1 c12732qP1 = (C12732qP1) obj3;
                TE1 te12 = (TE1) obj2;
                C9765Up1 c9765Up1 = (C9765Up1) obj;
                long j7 = c9765Up1.f15746c;
                C12694q82 c12694q82 = (C12694q82) c11437iV1.f47149d;
                if (c12694q82.m33488k() && c12694q82.m33491n().f882a.f59823b.length() != 0 && (c10768eN0 = c12694q82.f55338d) != null && c10768eN0.m29106d() != null) {
                    c11437iV1.m30308q(c12694q82.m33491n(), j7, false, c12732qP1);
                    i5 = 1;
                }
                if (i5 != 0) {
                    c9765Up1.m7423a();
                    te12.f14597a = true;
                }
                return ti22;
            case 11:
                TE1 te13 = (TE1) obj2;
                C8315vd c8315vd2 = (C8315vd) obj4;
                PX1 px12 = (PX1) obj3;
                C8315vd c8315vd3 = (C8315vd) obj;
                if (te13.f14597a) {
                    Object obj5 = c8315vd3.f59219a;
                    int i8 = c8315vd3.f59221c;
                    int i9 = c8315vd3.f59220b;
                    if ((obj5 instanceof PX1) && i9 == c8315vd2.f59220b && i8 == c8315vd2.f59221c) {
                        if (px12 == null) {
                            px12 = new PX1(0L, 0L, (C12432oc0) null, (C11289hc0) null, (C11452ic0) null, (AbstractC9087Ib0) null, (String) null, 0L, (C1377Um) null, (E82) null, (JQ0) null, 0L, (C13506v72) null, (C13064sS1) null, 65535);
                        }
                        c8315vd = new C8315vd(px12, i9, i8);
                        te13.f14597a = c8315vd2.equals(c8315vd3);
                        return c8315vd;
                    }
                }
                c8315vd = c8315vd3;
                te13.f14597a = c8315vd2.equals(c8315vd3);
                return c8315vd;
            case 12:
                Function1 function1 = (Function1) obj3;
                R82 r82 = (R82) ((YE1) obj2).f18428a;
                B82 m29961j = ((C11197gz2) obj4).m29961j((List) obj);
                if (r82 != null) {
                    r82.m6251a(null, m29961j);
                }
                function1.invoke(m29961j);
                return ti22;
            case 13:
                U72 u72 = (U72) obj3;
                TE1 te14 = (TE1) obj2;
                W72 w72 = (W72) obj;
                switch (((NF0) obj4).ordinal()) {
                    case 0:
                        w72.f16741e.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (C13512v92.m35088c(w72.f16742f)) {
                                w72.m7843i();
                            } else if (w72.m7840f()) {
                                int m35091f = C13512v92.m35091f(w72.f16742f);
                                w72.m7851q(m35091f, m35091f);
                            } else {
                                int m35090e = C13512v92.m35090e(w72.f16742f);
                                w72.m7851q(m35090e, m35090e);
                            }
                        }
                        return ti22;
                    case 1:
                        w72.f16741e.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (C13512v92.m35088c(w72.f16742f)) {
                                w72.m7847m();
                            } else if (w72.m7840f()) {
                                int m35090e2 = C13512v92.m35090e(w72.f16742f);
                                w72.m7851q(m35090e2, m35090e2);
                            } else {
                                int m35091f2 = C13512v92.m35091f(w72.f16742f);
                                w72.m7851q(m35091f2, m35091f2);
                            }
                        }
                        return ti22;
                    case 2:
                        C12697q92 c12697q92 = w72.f16741e;
                        c12697q92.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (w72.m7840f()) {
                                c12697q92.f55367a = null;
                                if (w72.f16743g.f59823b.length() > 0 && (m7838d = w72.m7838d()) != null) {
                                    int intValue = m7838d.intValue();
                                    w72.m7851q(intValue, intValue);
                                }
                            } else {
                                c12697q92.f55367a = null;
                                if (w72.f16743g.f59823b.length() > 0 && (m7839e = w72.m7839e()) != null) {
                                    int intValue2 = m7839e.intValue();
                                    w72.m7851q(intValue2, intValue2);
                                }
                            }
                        }
                        return ti22;
                    case 3:
                        C12697q92 c12697q922 = w72.f16741e;
                        c12697q922.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (w72.m7840f()) {
                                c12697q922.f55367a = null;
                                if (w72.f16743g.f59823b.length() > 0 && (m7839e2 = w72.m7839e()) != null) {
                                    int intValue3 = m7839e2.intValue();
                                    w72.m7851q(intValue3, intValue3);
                                }
                            } else {
                                c12697q922.f55367a = null;
                                if (w72.f16743g.f59823b.length() > 0 && (m7838d2 = w72.m7838d()) != null) {
                                    int intValue4 = m7838d2.intValue();
                                    w72.m7851q(intValue4, intValue4);
                                }
                            }
                        }
                        return ti22;
                    case 4:
                        w72.m7844j();
                        return ti22;
                    case 5:
                        w72.m7846l();
                        return ti22;
                    case 6:
                        w72.m7849o();
                        return ti22;
                    case 7:
                        w72.m7848n();
                        return ti22;
                    case 8:
                        w72.f16741e.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (w72.m7840f()) {
                                w72.m7849o();
                            } else {
                                w72.m7848n();
                            }
                        }
                        return ti22;
                    case 9:
                        w72.f16741e.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (w72.m7840f()) {
                                w72.m7848n();
                            } else {
                                w72.m7849o();
                            }
                        }
                        return ti22;
                    case 10:
                        if (w72.f16743g.f59823b.length() > 0 && (c10738e92 = w72.f16739c) != null) {
                            int m7841g = w72.m7841g(c10738e92, -1);
                            w72.m7851q(m7841g, m7841g);
                        }
                        return ti22;
                    case 11:
                        if (w72.f16743g.f59823b.length() > 0 && (c10738e922 = w72.f16739c) != null) {
                            int m7841g2 = w72.m7841g(c10738e922, 1);
                            w72.m7851q(m7841g2, m7841g2);
                        }
                        return ti22;
                    case 12:
                    case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                        return ti22;
                    case 13:
                        if (w72.f16743g.f59823b.length() > 0 && (c10901f92 = w72.f16745i) != null) {
                            int m7842h = w72.m7842h(c10901f92, -1);
                            w72.m7851q(m7842h, m7842h);
                        }
                        return ti22;
                    case 14:
                        if (w72.f16743g.f59823b.length() > 0 && (c10901f922 = w72.f16745i) != null) {
                            int m7842h2 = w72.m7842h(c10901f922, 1);
                            w72.m7851q(m7842h2, m7842h2);
                        }
                        return ti22;
                    case 15:
                        w72.f16741e.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            w72.m7851q(0, 0);
                        }
                        return ti22;
                    case 16:
                        w72.f16741e.f55367a = null;
                        C8380wd c8380wd = w72.f16743g;
                        if (c8380wd.f59823b.length() > 0) {
                            int length = c8380wd.f59823b.length();
                            w72.m7851q(length, length);
                        }
                        return ti22;
                    case 17:
                        u72.f15217b.m33482d(false);
                        return ti22;
                    case 18:
                        u72.f15217b.m33493p();
                        return ti22;
                    case 19:
                        u72.f15217b.m33483f();
                        return ti22;
                    case 20:
                        List m7835a = w72.m7835a(new NL1(27));
                        if (m7835a != null) {
                            u72.m7273a(m7835a);
                        }
                        return ti22;
                    case 21:
                        List m7835a2 = w72.m7835a(new NL1(i2));
                        if (m7835a2 != null) {
                            u72.m7273a(m7835a2);
                        }
                        return ti22;
                    case 22:
                        List m7835a3 = w72.m7835a(new NL1(29));
                        if (m7835a3 != null) {
                            u72.m7273a(m7835a3);
                        }
                        return ti22;
                    case 23:
                        List m7835a4 = w72.m7835a(new T72(i5));
                        if (m7835a4 != null) {
                            u72.m7273a(m7835a4);
                        }
                        return ti22;
                    case 24:
                        List m7835a5 = w72.m7835a(new T72(r12));
                        if (m7835a5 != null) {
                            u72.m7273a(m7835a5);
                        }
                        return ti22;
                    case 25:
                        List m7835a6 = w72.m7835a(new T72(2));
                        if (m7835a6 != null) {
                            u72.m7273a(m7835a6);
                        }
                        return ti22;
                    case 26:
                        w72.f16741e.f55367a = null;
                        C8380wd c8380wd2 = w72.f16743g;
                        if (c8380wd2.f59823b.length() > 0) {
                            w72.m7851q(0, c8380wd2.f59823b.length());
                        }
                        return ti22;
                    case 27:
                        w72.m7843i();
                        w72.m7850p();
                        return ti22;
                    case 28:
                        w72.m7847m();
                        w72.m7850p();
                        return ti22;
                    case 29:
                        if (w72.f16743g.f59823b.length() > 0 && (c10738e923 = w72.f16739c) != null) {
                            int m7841g3 = w72.m7841g(c10738e923, -1);
                            w72.m7851q(m7841g3, m7841g3);
                        }
                        w72.m7850p();
                        return ti22;
                    case 30:
                        if (w72.f16743g.f59823b.length() > 0 && (c10738e924 = w72.f16739c) != null) {
                            int m7841g4 = w72.m7841g(c10738e924, 1);
                            w72.m7851q(m7841g4, m7841g4);
                        }
                        w72.m7850p();
                        return ti22;
                    case 31:
                        if (w72.f16743g.f59823b.length() > 0 && (c10901f923 = w72.f16745i) != null) {
                            int m7842h3 = w72.m7842h(c10901f923, -1);
                            w72.m7851q(m7842h3, m7842h3);
                        }
                        w72.m7850p();
                        return ti22;
                    case 32:
                        if (w72.f16743g.f59823b.length() > 0 && (c10901f924 = w72.f16745i) != null) {
                            int m7842h4 = w72.m7842h(c10901f924, 1);
                            w72.m7851q(m7842h4, m7842h4);
                        }
                        w72.m7850p();
                        return ti22;
                    case 33:
                        w72.f16741e.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            w72.m7851q(0, 0);
                        }
                        w72.m7850p();
                        return ti22;
                    case 34:
                        w72.f16741e.f55367a = null;
                        C8380wd c8380wd3 = w72.f16743g;
                        if (c8380wd3.f59823b.length() > 0) {
                            int length2 = c8380wd3.f59823b.length();
                            w72.m7851q(length2, length2);
                        }
                        w72.m7850p();
                        return ti22;
                    case 35:
                        C12697q92 c12697q923 = w72.f16741e;
                        c12697q923.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (w72.m7840f()) {
                                c12697q923.f55367a = null;
                                if (w72.f16743g.f59823b.length() > 0 && (m7839e3 = w72.m7839e()) != null) {
                                    int intValue5 = m7839e3.intValue();
                                    w72.m7851q(intValue5, intValue5);
                                }
                            } else {
                                c12697q923.f55367a = null;
                                if (w72.f16743g.f59823b.length() > 0 && (m7838d3 = w72.m7838d()) != null) {
                                    int intValue6 = m7838d3.intValue();
                                    w72.m7851q(intValue6, intValue6);
                                }
                            }
                        }
                        w72.m7850p();
                        return ti22;
                    case 36:
                        C12697q92 c12697q924 = w72.f16741e;
                        c12697q924.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (w72.m7840f()) {
                                c12697q924.f55367a = null;
                                if (w72.f16743g.f59823b.length() > 0 && (m7838d4 = w72.m7838d()) != null) {
                                    int intValue7 = m7838d4.intValue();
                                    w72.m7851q(intValue7, intValue7);
                                }
                            } else {
                                c12697q924.f55367a = null;
                                if (w72.f16743g.f59823b.length() > 0 && (m7839e4 = w72.m7839e()) != null) {
                                    int intValue8 = m7839e4.intValue();
                                    w72.m7851q(intValue8, intValue8);
                                }
                            }
                        }
                        w72.m7850p();
                        return ti22;
                    case 37:
                        w72.m7844j();
                        w72.m7850p();
                        return ti22;
                    case 38:
                        w72.m7846l();
                        w72.m7850p();
                        return ti22;
                    case 39:
                        w72.m7849o();
                        w72.m7850p();
                        return ti22;
                    case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                        w72.m7848n();
                        w72.m7850p();
                        return ti22;
                    case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                        w72.f16741e.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (w72.m7840f()) {
                                w72.m7849o();
                            } else {
                                w72.m7848n();
                            }
                        }
                        w72.m7850p();
                        return ti22;
                    case 42:
                        w72.f16741e.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            if (w72.m7840f()) {
                                w72.m7848n();
                            } else {
                                w72.m7849o();
                            }
                        }
                        w72.m7850p();
                        return ti22;
                    case 43:
                        w72.f16741e.f55367a = null;
                        if (w72.f16743g.f59823b.length() > 0) {
                            long j8 = w72.f16742f;
                            int i10 = C13512v92.f58876c;
                            int i11 = (int) (j8 & 4294967295L);
                            w72.m7851q(i11, i11);
                        }
                        return ti22;
                    case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                        if (u72.f15220e) {
                            te14.f14597a = u72.f15216a.f44070x.f49895b.f44064r.m10635b(u72.f15227l);
                        } else {
                            u72.m7273a(Uv2.m7483R(new C0078BA(IOUtils.LINE_SEPARATOR_UNIX, 1)));
                        }
                        return ti22;
                    case SDK_INIT_API_VALUE:
                        if (u72.f15220e) {
                            te14.f14597a = false;
                        } else {
                            u72.m7273a(Uv2.m7483R(new C0078BA("\t", 1)));
                        }
                        return ti22;
                    case AD_START_EVENT_VALUE:
                        Ni2 ni2 = u72.f15223h;
                        if (ni2 != null) {
                            ni2.m5025a(B82.m452a(w72.f16744h, w72.f16743g, w72.f16742f, 4));
                        }
                        Ni2 ni22 = u72.f15223h;
                        if (ni22 != null) {
                            PH1 ph12 = ni22.f10395a;
                            if (ph12 != null && (ph1 = (PH1) ph12.f11464a) != null) {
                                ni22.f10395a = ph1;
                                ni22.f10397c -= ((B82) ph12.f11465b).f882a.f59823b.length();
                                ni22.f10396b = new PH1(ni22.f10396b, (B82) ph12.f11465b);
                                b82 = (B82) ph1.f11465b;
                            }
                            if (b82 != null) {
                                u72.f15226k.invoke(b82);
                            }
                        }
                        return ti22;
                    case AD_CLICK_EVENT_VALUE:
                        Ni2 ni23 = u72.f15223h;
                        if (ni23 != null) {
                            PH1 ph13 = ni23.f10396b;
                            if (ph13 != null) {
                                ni23.f10396b = (PH1) ph13.f11464a;
                                B82 b823 = (B82) ph13.f11465b;
                                ni23.f10395a = new PH1(ni23.f10395a, b823);
                                ni23.f10397c = b823.f882a.f59823b.length() + ni23.f10397c;
                                b82 = (B82) ph13.f11465b;
                            }
                            if (b82 != null) {
                                u72.f15226k.invoke(b82);
                            }
                        }
                        return ti22;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 14:
                final C12694q82 c12694q822 = (C12694q82) obj4;
                InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) obj3;
                Context context2 = (Context) obj2;
                Z62 z62 = (Z62) obj;
                E31 e31 = z62.f19017a;
                E31 e312 = z62.f19017a;
                C12528p72 c12528p72 = C12528p72.f54596b;
                e31.m1768a(c12528p72);
                EnumC12036m72[] enumC12036m72Arr = EnumC12036m72.f52138b;
                boolean z3 = (C13512v92.m35088c(c12694q822.m33491n().f883b) || !c12694q822.m33487j() || (c12694q822.f55340f instanceof C11483im1) || c12694q822.f55342h == null) ? false : true;
                C11547j72 c11547j72 = new C11547j72(interfaceC1218SG, new C13509v82(c12694q822, null));
                Resources resources = context2.getResources();
                UN1 un1 = new UN1(i4, c11547j72, b82);
                if (z3) {
                    e312.m1768a(new C11873l72(AbstractC0677K8.f7685n, resources.getString(R.string.cut), R.attr.actionModeCutDrawable, un1));
                }
                EnumC12036m72[] enumC12036m72Arr2 = EnumC12036m72.f52138b;
                boolean z4 = (C13512v92.m35088c(c12694q822.m33491n().f883b) || (c12694q822.f55340f instanceof C11483im1) || c12694q822.f55342h == null) ? false : true;
                C11547j72 c11547j722 = new C11547j72(interfaceC1218SG, new C13672w82(c12694q822, null));
                Resources resources2 = context2.getResources();
                UN1 un12 = new UN1(i4, c11547j722, b82);
                if (z4) {
                    e312.m1768a(new C11873l72(AbstractC0677K8.f7686o, resources2.getString(R.string.copy), R.attr.actionModeCopyDrawable, un12));
                }
                EnumC12036m72[] enumC12036m72Arr3 = EnumC12036m72.f52138b;
                boolean z5 = c12694q822.m33487j() && ((Boolean) c12694q822.f55358x.getValue()).booleanValue() && c12694q822.f55342h != null;
                C11547j72 c11547j723 = new C11547j72(interfaceC1218SG, new C13835x82(c12694q822, null));
                Resources resources3 = context2.getResources();
                UN1 un13 = new UN1(i4, c11547j723, b82);
                if (z5) {
                    e312.m1768a(new C11873l72(AbstractC0677K8.f7687p, resources3.getString(R.string.paste), R.attr.actionModePasteDrawable, un13));
                }
                EnumC12036m72[] enumC12036m72Arr4 = EnumC12036m72.f52138b;
                boolean z6 = C13512v92.m35089d(c12694q822.m33491n().f883b) != c12694q822.m33491n().f882a.f59823b.length();
                InterfaceC13254te0 interfaceC13254te0 = new InterfaceC13254te0() { // from class: u82
                    @Override // p000.InterfaceC13254te0
                    public final Object invoke() {
                        switch (i5) {
                            case 0:
                                break;
                            case 1:
                                C12694q82 c12694q823 = c12694q822;
                                B82 m33481e = C12694q82.m33481e(c12694q823.m33491n().f882a, AbstractC10369bv2.m10785g(0, c12694q823.m33491n().f882a.f59823b.length()));
                                c12694q823.f55337c.invoke(m33481e);
                                long j9 = m33481e.f883b;
                                c12694q823.f55357w = new C13512v92(j9);
                                c12694q823.f55355u = B82.m452a(c12694q823.f55355u, null, j9, 5);
                                c12694q823.m33485h(true);
                                break;
                            default:
                                InterfaceC13254te0 interfaceC13254te02 = c12694q822.f55341g;
                                if (interfaceC13254te02 != null) {
                                    interfaceC13254te02.invoke();
                                }
                                break;
                        }
                        return Ti2.f14964a;
                    }
                };
                InterfaceC13254te0 interfaceC13254te02 = new InterfaceC13254te0() { // from class: u82
                    @Override // p000.InterfaceC13254te0
                    public final Object invoke() {
                        switch (r2) {
                            case 0:
                                break;
                            case 1:
                                C12694q82 c12694q823 = c12694q822;
                                B82 m33481e = C12694q82.m33481e(c12694q823.m33491n().f882a, AbstractC10369bv2.m10785g(0, c12694q823.m33491n().f882a.f59823b.length()));
                                c12694q823.f55337c.invoke(m33481e);
                                long j9 = m33481e.f883b;
                                c12694q823.f55357w = new C13512v92(j9);
                                c12694q823.f55355u = B82.m452a(c12694q823.f55355u, null, j9, 5);
                                c12694q823.m33485h(true);
                                break;
                            default:
                                InterfaceC13254te0 interfaceC13254te022 = c12694q822.f55341g;
                                if (interfaceC13254te022 != null) {
                                    interfaceC13254te022.invoke();
                                }
                                break;
                        }
                        return Ti2.f14964a;
                    }
                };
                Resources resources4 = context2.getResources();
                UN1 un14 = new UN1(i4, interfaceC13254te02, interfaceC13254te0);
                if (z6) {
                    e312.m1768a(new C11873l72(AbstractC0677K8.f7688q, resources4.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, un14));
                }
                EnumC12036m72[] enumC12036m72Arr5 = EnumC12036m72.f52138b;
                r12 = (c12694q822.m33487j() && C13512v92.m35088c(c12694q822.m33491n().f883b)) ? 1 : 0;
                final int i12 = 2;
                InterfaceC13254te0 interfaceC13254te03 = new InterfaceC13254te0() { // from class: u82
                    @Override // p000.InterfaceC13254te0
                    public final Object invoke() {
                        switch (i12) {
                            case 0:
                                break;
                            case 1:
                                C12694q82 c12694q823 = c12694q822;
                                B82 m33481e = C12694q82.m33481e(c12694q823.m33491n().f882a, AbstractC10369bv2.m10785g(0, c12694q823.m33491n().f882a.f59823b.length()));
                                c12694q823.f55337c.invoke(m33481e);
                                long j9 = m33481e.f883b;
                                c12694q823.f55357w = new C13512v92(j9);
                                c12694q823.f55355u = B82.m452a(c12694q823.f55355u, null, j9, 5);
                                c12694q823.m33485h(true);
                                break;
                            default:
                                InterfaceC13254te0 interfaceC13254te022 = c12694q822.f55341g;
                                if (interfaceC13254te022 != null) {
                                    interfaceC13254te022.invoke();
                                }
                                break;
                        }
                        return Ti2.f14964a;
                    }
                };
                Resources resources5 = context2.getResources();
                UN1 un15 = new UN1(i4, interfaceC13254te03, b82);
                if (r12 != 0) {
                    e312.m1768a(new C11873l72(AbstractC0677K8.f7689r, resources5.getString(R.string.autofill), 0, un15));
                }
                e312.m1768a(c12528p72);
                return ti22;
            default:
                m20088a = C3696We.m20088a((C3696We) obj4, (YE1) obj3, (Context) obj2, (C3427He) obj);
                return m20088a;
        }
    }

    public /* synthetic */ C0567Ib(TE1 te1, C8315vd c8315vd, PX1 px1) {
        this.f6474a = 11;
        this.f6477d = te1;
        this.f6475b = c8315vd;
        this.f6476c = px1;
    }

    public /* synthetic */ C0567Ib(VE1 ve1, FN1 fn1, VE1 ve12, C7672mO c7672mO) {
        this.f6474a = 4;
        this.f6475b = ve1;
        this.f6476c = fn1;
        this.f6477d = ve12;
    }

    public /* synthetic */ C0567Ib(Object obj, Object obj2, Object obj3, int i) {
        this.f6474a = i;
        this.f6475b = obj;
        this.f6476c = obj2;
        this.f6477d = obj3;
    }
}

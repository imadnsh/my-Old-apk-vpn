package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import androidx.compose.p003ui.platform.AndroidComposeView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: P8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1010P8 {

    /* renamed from: a */
    public static final C1602YC f11356a = new C1602YC(C1073Q4.f12204k);

    /* renamed from: b */
    public static final D02 f11357b = new D02(C1073Q4.f12205l);

    /* renamed from: c */
    public static final C1602YC f11358c = new C1602YC(C6734i3.f46803m);

    /* renamed from: d */
    public static final D02 f11359d = new D02(C1073Q4.f12206m);

    /* renamed from: e */
    public static final D02 f11360e = new D02(C1073Q4.f12207n);

    /* renamed from: f */
    public static final D02 f11361f = new D02(C1073Q4.f12208o);

    /* renamed from: a */
    public static final void m5542a(AndroidComposeView androidComposeView, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        boolean areAllPrimitivesSupported;
        boolean z;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-520299287);
        int i2 = (c6548fC.m29353h(androidComposeView) ? 4 : 2) | i | (c6548fC.m29353h(function2) ? 32 : 16);
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            Context context = androidComposeView.getContext();
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                m29325L = new C7819ob(context);
                c6548fC.m29358j0(m29325L);
            }
            C7819ob c7819ob = (C7819ob) m29325L;
            C7656m8 viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            HL1 hl1 = viewTreeOwners.f52141b;
            Object m29325L2 = c6548fC.m29325L();
            if (m29325L2 == z81) {
                Object parent = androidComposeView.getParent();
                AbstractC10379bz0.m10863o(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(2131362080);
                LinkedHashMap linkedHashMap = null;
                String str = tag instanceof String ? (String) tag : null;
                if (str == null) {
                    str = String.valueOf(view.getId());
                }
                String str2 = InterfaceC13213tL1.class.getSimpleName() + ':' + str;
                EL1 savedStateRegistry = hl1.getSavedStateRegistry();
                Bundle m1857a = savedStateRegistry.m1857a(str2);
                if (m1857a != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str3 : m1857a.keySet()) {
                        ArrayList parcelableArrayList = m1857a.getParcelableArrayList(str3);
                        AbstractC10379bz0.m10863o(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
                        linkedHashMap.put(str3, parcelableArrayList);
                    }
                }
                C7952qL c7952qL = C7952qL.f55470q;
                D02 d02 = AbstractC13539vL1.f58995a;
                C13376uL1 c13376uL1 = new C13376uL1(linkedHashMap, c7952qL);
                try {
                    savedStateRegistry.m1859c(str2, new C1600YA(c13376uL1, 1));
                    z = true;
                } catch (IllegalArgumentException unused) {
                    z = false;
                }
                C1232SU c1232su = new C1232SU(c13376uL1, new C1295TU(z, savedStateRegistry, str2));
                c6548fC.m29358j0(c1232su);
                m29325L2 = c1232su;
            }
            C1232SU c1232su2 = (C1232SU) m29325L2;
            boolean m29353h = c6548fC.m29353h(c1232su2);
            Object m29325L3 = c6548fC.m29325L();
            if (m29353h || m29325L3 == z81) {
                m29325L3 = new C8150t7(c1232su2, 5);
                c6548fC.m29358j0(m29325L3);
            }
            AbstractC9028Gz0.m2877e(Ti2.f14964a, (Function1) m29325L3, c6548fC);
            Object m29325L4 = c6548fC.m29325L();
            if (m29325L4 == z81) {
                if (Build.VERSION.SDK_INT >= 31) {
                    areAllPrimitivesSupported = ((Vibrator) context.getSystemService(Vibrator.class)).areAllPrimitivesSupported(1, 7, 2);
                    if (areAllPrimitivesSupported) {
                        m29325L4 = new C7886pO(androidComposeView.getView(), 0);
                        c6548fC.m29358j0(m29325L4);
                    }
                }
                m29325L4 = new S81();
                c6548fC.m29358j0(m29325L4);
            }
            InterfaceC13432uj0 interfaceC13432uj0 = (InterfaceC13432uj0) m29325L4;
            Configuration configuration = androidComposeView.getConfiguration();
            Object m29325L5 = c6548fC.m29325L();
            if (m29325L5 == z81) {
                m29325L5 = new C9876Wr0();
                c6548fC.m29358j0(m29325L5);
            }
            C9876Wr0 c9876Wr0 = (C9876Wr0) m29325L5;
            Object m29325L6 = c6548fC.m29325L();
            Object obj = m29325L6;
            if (m29325L6 == z81) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c6548fC.m29358j0(configuration2);
                obj = configuration2;
            }
            Configuration configuration3 = (Configuration) obj;
            Object m29325L7 = c6548fC.m29325L();
            if (m29325L7 == z81) {
                m29325L7 = new ComponentCallbacks2C0878N8(configuration3, c9876Wr0);
                c6548fC.m29358j0(m29325L7);
            }
            ComponentCallbacks2C0878N8 componentCallbacks2C0878N8 = (ComponentCallbacks2C0878N8) m29325L7;
            boolean m29353h2 = c6548fC.m29353h(context);
            Object m29325L8 = c6548fC.m29325L();
            if (m29353h2 || m29325L8 == z81) {
                m29325L8 = new C6471e3(1, context, componentCallbacks2C0878N8);
                c6548fC.m29358j0(m29325L8);
            }
            AbstractC9028Gz0.m2877e(c9876Wr0, (Function1) m29325L8, c6548fC);
            Object m29325L9 = c6548fC.m29325L();
            if (m29325L9 == z81) {
                m29325L9 = new UH1();
                c6548fC.m29358j0(m29325L9);
            }
            UH1 uh1 = (UH1) m29325L9;
            Object m29325L10 = c6548fC.m29325L();
            if (m29325L10 == z81) {
                m29325L10 = new ComponentCallbacks2C0944O8(uh1);
                c6548fC.m29358j0(m29325L10);
            }
            ComponentCallbacks2C0944O8 componentCallbacks2C0944O8 = (ComponentCallbacks2C0944O8) m29325L10;
            boolean m29353h3 = c6548fC.m29353h(context);
            Object m29325L11 = c6548fC.m29325L();
            if (m29353h3 || m29325L11 == z81) {
                m29325L11 = new C6471e3(2, context, componentCallbacks2C0944O8);
                c6548fC.m29358j0(m29325L11);
            }
            AbstractC9028Gz0.m2877e(uh1, (Function1) m29325L11, c6548fC);
            C1602YC c1602yc = AbstractC1277TC.f14565v;
            AbstractC9028Gz0.m2873c(new C11021fv1[]{f11356a.mo1432a(androidComposeView.getConfiguration()), f11357b.mo1432a(context), AQ0.f216a.mo1432a(viewTreeOwners.f52140a), DQ0.f2662a.mo1432a(hl1), AbstractC13539vL1.f58995a.mo1432a(c1232su2), f11361f.mo1432a(androidComposeView.getView()), f11359d.mo1432a(c9876Wr0), f11360e.mo1432a(uh1), c1602yc.mo1432a(Boolean.valueOf(((Boolean) c6548fC.m29357j(c1602yc)).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui())), AbstractC1277TC.f14555l.mo1432a(interfaceC13432uj0)}, FB1.m2174x0(1059770793, new C6406d3(androidComposeView, c7819ob, function2, 1), c6548fC), c6548fC, 56);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1931b7(androidComposeView, function2, i, 1);
        }
    }

    /* renamed from: b */
    public static final void m5543b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}

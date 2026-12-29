package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: TC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1277TC {

    /* renamed from: a */
    public static final D02 f14544a = new D02(C1073Q4.f12190A);

    /* renamed from: b */
    public static final D02 f14545b = new D02(C1073Q4.f12192C);

    /* renamed from: c */
    public static final D02 f14546c = new D02(C1073Q4.f12194E);

    /* renamed from: d */
    public static final D02 f14547d = new D02(C1073Q4.f12193D);

    /* renamed from: e */
    public static final D02 f14548e = new D02(C1073Q4.f12196G);

    /* renamed from: f */
    public static final D02 f14549f = new D02(C1073Q4.f12195F);

    /* renamed from: g */
    public static final D02 f14550g = new D02(C1081QC.f12308l);

    /* renamed from: h */
    public static final D02 f14551h = new D02(C1073Q4.f12200K);

    /* renamed from: i */
    public static final D02 f14552i = new D02(C1073Q4.f12201L);

    /* renamed from: j */
    public static final D02 f14553j = new D02(C1081QC.f12306j);

    /* renamed from: k */
    public static final D02 f14554k = new D02(C1073Q4.f12202M);

    /* renamed from: l */
    public static final D02 f14555l = new D02(C1081QC.f12309m);

    /* renamed from: m */
    public static final D02 f14556m = new D02(C1081QC.f12310n);

    /* renamed from: n */
    public static final D02 f14557n = new D02(C1081QC.f12311o);

    /* renamed from: o */
    public static final D02 f14558o = new D02(C1081QC.f12317u);

    /* renamed from: p */
    public static final D02 f14559p = new D02(C1081QC.f12315s);

    /* renamed from: q */
    public static final D02 f14560q = new D02(C1081QC.f12318v);

    /* renamed from: r */
    public static final D02 f14561r = new D02(C1081QC.f12319w);

    /* renamed from: s */
    public static final D02 f14562s = new D02(C1081QC.f12320x);

    /* renamed from: t */
    public static final D02 f14563t = new D02(C1081QC.f12321y);

    /* renamed from: u */
    public static final D02 f14564u = new D02(C1081QC.f12312p);

    /* renamed from: v */
    public static final C1602YC f14565v = new C1602YC(C1081QC.f12313q);

    /* renamed from: w */
    public static final D02 f14566w = new D02(C1073Q4.f12199J);

    /* renamed from: a */
    public static final void m6962a(InterfaceC9159Jj1 interfaceC9159Jj1, C7819ob c7819ob, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1925803616);
        int i2 = i | (c6548fC.m29349f(interfaceC9159Jj1) ? 4 : 2) | (c6548fC.m29349f(c7819ob) ? 32 : 16) | (c6548fC.m29353h(function2) ? 256 : 128);
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            C11021fv1 mo1432a = f14544a.mo1432a(interfaceC9159Jj1.getAccessibilityManager());
            C11021fv1 mo1432a2 = f14545b.mo1432a(interfaceC9159Jj1.getAutofill());
            C11021fv1 mo1432a3 = f14547d.mo1432a(interfaceC9159Jj1.getAutofillManager());
            C11021fv1 mo1432a4 = f14546c.mo1432a(interfaceC9159Jj1.getAutofillTree());
            C11021fv1 mo1432a5 = f14548e.mo1432a(interfaceC9159Jj1.getClipboardManager());
            C11021fv1 mo1432a6 = f14549f.mo1432a(interfaceC9159Jj1.getClipboard());
            C11021fv1 mo1432a7 = f14551h.mo1432a(interfaceC9159Jj1.getDensity());
            C11021fv1 mo1432a8 = f14552i.mo1432a(interfaceC9159Jj1.getFocusOwner());
            C11021fv1 mo1432a9 = f14553j.mo1432a(interfaceC9159Jj1.getFontLoader());
            mo1432a9.f45307f = false;
            C11021fv1 mo1432a10 = f14554k.mo1432a(interfaceC9159Jj1.getFontFamilyResolver());
            mo1432a10.f45307f = false;
            AbstractC9028Gz0.m2873c(new C11021fv1[]{mo1432a, mo1432a2, mo1432a3, mo1432a4, mo1432a5, mo1432a6, mo1432a7, mo1432a8, mo1432a9, mo1432a10, f14555l.mo1432a(interfaceC9159Jj1.getHapticFeedBack()), f14556m.mo1432a(interfaceC9159Jj1.getInputModeManager()), f14557n.mo1432a(interfaceC9159Jj1.getLayoutDirection()), f14558o.mo1432a(interfaceC9159Jj1.getTextInputService()), f14559p.mo1432a(interfaceC9159Jj1.getSoftwareKeyboardController()), f14560q.mo1432a(interfaceC9159Jj1.getTextToolbar()), f14561r.mo1432a(c7819ob), f14562s.mo1432a(interfaceC9159Jj1.getViewConfiguration()), f14563t.mo1432a(interfaceC9159Jj1.getWindowInfo()), f14564u.mo1432a(interfaceC9159Jj1.getPointerIconService()), f14550g.mo1432a(interfaceC9159Jj1.getGraphicsContext()), CQ0.f1859a.mo1432a(interfaceC9159Jj1.getRetainedValuesStore())}, function2, c6548fC, ((i2 >> 3) & 112) | 8);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6406d3(interfaceC9159Jj1, c7819ob, function2, i, 2);
        }
    }

    /* renamed from: b */
    public static final void m6963b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}

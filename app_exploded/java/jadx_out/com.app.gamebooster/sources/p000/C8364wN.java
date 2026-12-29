package p000;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: wN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8364wN implements Nl2, InterfaceC10227b22, MW1, InterfaceC0573Ih, W01, InterfaceC9469Pc1, InterfaceC2003cF, InterfaceC13169t40, InterfaceC10240b70, InterfaceC11192gy0 {

    /* renamed from: b */
    public static C8364wN f59679b;

    /* renamed from: g */
    public static C7473jU f59684g;

    /* renamed from: l */
    public static final C8364wN f59689l;

    /* renamed from: m */
    public static final C12732qP1 f59690m;

    /* renamed from: a */
    public final /* synthetic */ int f59692a;

    /* renamed from: c */
    public static final C8364wN f59680c = new C8364wN(1);

    /* renamed from: d */
    public static final C8364wN f59681d = new C8364wN(2);

    /* renamed from: e */
    public static final C8364wN f59682e = new C8364wN(3);

    /* renamed from: f */
    public static final C8364wN f59683f = new C8364wN(4);

    /* renamed from: h */
    public static final C8364wN f59685h = new C8364wN(5);

    /* renamed from: i */
    public static final C8364wN f59686i = new C8364wN(6);

    /* renamed from: j */
    public static final C8364wN f59687j = new C8364wN(7);

    /* renamed from: k */
    public static final C8364wN f59688k = new C8364wN(8);

    /* renamed from: n */
    public static final C8364wN f59691n = new C8364wN(11);

    static {
        int i = 9;
        f59689l = new C8364wN(i);
        f59690m = new C12732qP1(i);
    }

    public /* synthetic */ C8364wN(int i) {
        this.f59692a = i;
    }

    /* renamed from: A */
    public static final void m35356A(View view, List list) {
        if (!AbstractC8207tz.m34790L0(list, view.getTag(2131362649))) {
            if (view.getTag(2131362421) == null) {
                view.setTag(2131362421, Boolean.valueOf(view.isFocusable()));
            }
            view.setFocusable(false);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                AbstractC10379bz0.m10864p(childAt, "getChildAt(...)");
                m35356A(childAt, list);
            }
        }
    }

    /* renamed from: B */
    public static boolean m35357B(C11140gg2 c11140gg2, InterfaceC13858xI0 interfaceC13858xI0, InterfaceC13858xI0 interfaceC13858xI02) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "a");
        AbstractC10379bz0.m10865q(interfaceC13858xI02, FutureC5932b.f41786b);
        InterfaceC8537yx interfaceC8537yx = c11140gg2.f45756c;
        if (interfaceC13858xI0 == interfaceC13858xI02) {
            return true;
        }
        if (m35360J(interfaceC8537yx, interfaceC13858xI0) && m35360J(interfaceC8537yx, interfaceC13858xI02)) {
            AbstractC11967lk2 m29809d = c11140gg2.m29809d(c11140gg2.m29810e(interfaceC13858xI0));
            AbstractC11967lk2 m29809d2 = c11140gg2.m29809d(c11140gg2.m29810e(interfaceC13858xI02));
            KU1 mo782P = interfaceC8537yx.mo782P(m29809d);
            if (!interfaceC8537yx.mo796b0(interfaceC8537yx.mo804f0(m29809d), interfaceC8537yx.mo804f0(m29809d2))) {
                return false;
            }
            if (interfaceC8537yx.mo777K(mo782P) == 0) {
                return interfaceC8537yx.mo809i(m29809d) || interfaceC8537yx.mo809i(m29809d2) || interfaceC8537yx.mo818m0(mo782P) == interfaceC8537yx.mo818m0(interfaceC8537yx.mo782P(m29809d2));
            }
        }
        C8364wN c8364wN = f59680c;
        return m35362L(c8364wN, c11140gg2, interfaceC13858xI0, interfaceC13858xI02) && m35362L(c8364wN, c11140gg2, interfaceC13858xI02, interfaceC13858xI0);
    }

    /* renamed from: C */
    public static EnumC10453cT0 m35358C(int i) {
        switch (i) {
            case 0:
                return EnumC10453cT0.f22517c;
            case 1:
                return EnumC10453cT0.f22519e;
            case 2:
                return EnumC10453cT0.f22518d;
            case 3:
                return EnumC10453cT0.f22520f;
            case 4:
                return EnumC10453cT0.f22521g;
            case 5:
                return EnumC10453cT0.f22522h;
            case 6:
                return EnumC10453cT0.f22523i;
            case 7:
                return EnumC10453cT0.f22524j;
            case 8:
                return EnumC10453cT0.f22516b;
            case 9:
                return EnumC10453cT0.f22527m;
            case 10:
                return EnumC10453cT0.f22526l;
            case 11:
                return EnumC10453cT0.f22525k;
            default:
                throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unknown spacing type: "));
        }
    }

    /* renamed from: I */
    public static Eg2 m35359I(InterfaceC8537yx interfaceC8537yx, InterfaceC13858xI0 interfaceC13858xI0, InterfaceC13858xI0 interfaceC13858xI02) {
        AbstractC11967lk2 mo826r;
        int mo777K = interfaceC8537yx.mo777K(interfaceC13858xI0);
        int i = 0;
        while (true) {
            if (i >= mo777K) {
                return null;
            }
            Ig2 mo774H = interfaceC8537yx.mo774H(interfaceC13858xI0, i);
            Ig2 ig2 = interfaceC8537yx.mo800d0(mo774H) ? null : mo774H;
            if (ig2 != null && (mo826r = interfaceC8537yx.mo826r(ig2)) != null) {
                boolean z = interfaceC8537yx.mo798c0(interfaceC8537yx.mo782P(mo826r)) && interfaceC8537yx.mo798c0(interfaceC8537yx.mo782P(interfaceC13858xI02));
                if (mo826r.equals(interfaceC13858xI02) || (z && AbstractC10379bz0.m10859k(interfaceC8537yx.mo804f0(mo826r), interfaceC8537yx.mo804f0(interfaceC13858xI02)))) {
                    break;
                }
                Eg2 m35359I = m35359I(interfaceC8537yx, mo826r, interfaceC13858xI02);
                if (m35359I != null) {
                    return m35359I;
                }
            }
            i++;
        }
        return interfaceC8537yx.mo767A(interfaceC8537yx.mo804f0(interfaceC13858xI0), i);
    }

    /* renamed from: J */
    public static boolean m35360J(InterfaceC8537yx interfaceC8537yx, InterfaceC13858xI0 interfaceC13858xI0) {
        if (!interfaceC8537yx.mo784R(interfaceC8537yx.mo804f0(interfaceC13858xI0))) {
            return false;
        }
        interfaceC8537yx.mo797c(interfaceC13858xI0);
        return (interfaceC8537yx.mo821o(interfaceC13858xI0) || interfaceC8537yx.mo768B(interfaceC13858xI0) || interfaceC8537yx.mo816l0(interfaceC13858xI0)) ? false : true;
    }

    /* renamed from: K */
    public static boolean m35361K(C11140gg2 c11140gg2, InterfaceC10487cg2 interfaceC10487cg2, InterfaceC10108aJ1 interfaceC10108aJ1) {
        boolean m35362L;
        AbstractC10379bz0.m10865q(interfaceC10487cg2, "capturedSubArguments");
        InterfaceC8537yx interfaceC8537yx = c11140gg2.f45756c;
        InterfaceC11466ig2 mo785S = interfaceC8537yx.mo785S(interfaceC10108aJ1);
        int mo795b = interfaceC8537yx.mo795b(interfaceC10487cg2);
        int mo828t = interfaceC8537yx.mo828t(mo785S);
        if (mo795b == mo828t && mo795b == interfaceC8537yx.mo777K(interfaceC10108aJ1)) {
            for (int i = 0; i < mo828t; i++) {
                Ig2 mo774H = interfaceC8537yx.mo774H(interfaceC10108aJ1, i);
                AbstractC11967lk2 mo826r = interfaceC8537yx.mo826r(mo774H);
                if (mo826r != null) {
                    Ig2 mo814k0 = interfaceC8537yx.mo814k0(interfaceC10487cg2, i);
                    interfaceC8537yx.mo786T(mo814k0);
                    Wg2 wg2 = Wg2.f17117d;
                    AbstractC11967lk2 mo826r2 = interfaceC8537yx.mo826r(mo814k0);
                    AbstractC10379bz0.m10862n(mo826r2);
                    Wg2 mo801e = interfaceC8537yx.mo801e(interfaceC8537yx.mo767A(mo785S, i));
                    Wg2 mo786T = interfaceC8537yx.mo786T(mo774H);
                    if (mo801e == wg2) {
                        mo801e = mo786T;
                    } else if (mo786T != wg2 && mo801e != mo786T) {
                        mo801e = null;
                    }
                    if (mo801e == null) {
                        return c11140gg2.f45754a;
                    }
                    if (mo801e == wg2) {
                        m35364N(interfaceC8537yx, mo826r2, mo826r);
                        m35364N(interfaceC8537yx, mo826r, mo826r2);
                    }
                    int i2 = c11140gg2.f45759f;
                    if (i2 > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + mo826r2).toString());
                    }
                    c11140gg2.f45759f = i2 + 1;
                    int ordinal = mo801e.ordinal();
                    C8364wN c8364wN = f59680c;
                    if (ordinal == 0) {
                        m35362L = m35362L(c8364wN, c11140gg2, mo826r, mo826r2);
                    } else if (ordinal == 1) {
                        m35362L = m35362L(c8364wN, c11140gg2, mo826r2, mo826r);
                    } else {
                        if (ordinal != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m35362L = m35357B(c11140gg2, mo826r2, mo826r);
                    }
                    c11140gg2.f45759f--;
                    if (!m35362L) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: L */
    public static boolean m35362L(C8364wN c8364wN, C11140gg2 c11140gg2, InterfaceC13858xI0 interfaceC13858xI0, InterfaceC13858xI0 interfaceC13858xI02) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "subType");
        AbstractC10379bz0.m10865q(interfaceC13858xI02, "superType");
        if (interfaceC13858xI0 == interfaceC13858xI02) {
            return true;
        }
        if (c11140gg2.m29807b(interfaceC13858xI0, interfaceC13858xI02)) {
            return m35377y(c11140gg2, interfaceC13858xI0, interfaceC13858xI02);
        }
        return false;
    }

    /* renamed from: M */
    public static boolean m35363M(View view, float f, float f2) {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= f && f <= ((float) view.getWidth()) && UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= f2 && f2 <= ((float) view.getHeight());
    }

    /* renamed from: N */
    public static void m35364N(InterfaceC8537yx interfaceC8537yx, InterfaceC13858xI0 interfaceC13858xI0, InterfaceC13858xI0 interfaceC13858xI02) {
        InterfaceC8037rd mo771E = interfaceC8537yx.mo771E(interfaceC13858xI0);
        if (mo771E instanceof InterfaceC0386Fu) {
            InterfaceC0386Fu interfaceC0386Fu = (InterfaceC0386Fu) mo771E;
            if (!interfaceC8537yx.mo793a(interfaceC0386Fu) && interfaceC8537yx.mo800d0(interfaceC8537yx.mo780N(interfaceC8537yx.mo779M(interfaceC0386Fu))) && interfaceC8537yx.mo819n(interfaceC0386Fu) == EnumC8599zu.f62099a) {
                interfaceC8537yx.mo804f0(interfaceC13858xI02);
            }
        }
    }

    /* renamed from: O */
    public static final void m35365O(View view) {
        Boolean bool = (Boolean) view.getTag(2131362421);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                AbstractC10379bz0.m10864p(childAt, "getChildAt(...)");
                m35365O(childAt);
            }
        }
    }

    /* renamed from: P */
    public static String m35366P(SI0 si0) {
        int ordinal = si0.ordinal();
        if (ordinal == 0) {
            return "create";
        }
        if (ordinal == 1) {
            return "update";
        }
        if (ordinal == 2) {
            return "delete";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: k */
    public static final boolean m35367k(int i) {
        PointF pointF = C11953lg0.f51705o;
        return i == 3 || i == 1 || i == 5;
    }

    /* renamed from: l */
    public static final boolean m35368l(AbstractC11627jg0 abstractC11627jg0, AbstractC11627jg0 abstractC11627jg02) {
        PointF pointF = C11953lg0.f51705o;
        if (!abstractC11627jg0.m31723q(abstractC11627jg02) || abstractC11627jg0 == abstractC11627jg02 || abstractC11627jg0.mo4630E(abstractC11627jg02) || abstractC11627jg02.mo4630E(abstractC11627jg0)) {
            return false;
        }
        if (abstractC11627jg0 == abstractC11627jg02) {
            return true;
        }
        if (abstractC11627jg0.f50198G || abstractC11627jg0.f50205f == 4) {
            return abstractC11627jg0.mo4629D(abstractC11627jg02);
        }
        return true;
    }

    /* renamed from: m */
    public static final boolean m35369m(AbstractC11627jg0 abstractC11627jg0, AbstractC11627jg0 abstractC11627jg02) {
        C9185Jw1 c9185Jw1;
        int[] iArr;
        PointF pointF = C11953lg0.f51705o;
        if (abstractC11627jg0 != abstractC11627jg02) {
            abstractC11627jg0.getClass();
            AbstractC10379bz0.m10865q(abstractC11627jg02, "handler");
            if (abstractC11627jg02 != abstractC11627jg0 && (c9185Jw1 = abstractC11627jg0.f50193B) != null && (iArr = (int[]) c9185Jw1.f7521a.get(abstractC11627jg0.f50203d)) != null) {
                for (int i : iArr) {
                    if (i == abstractC11627jg02.f50203d) {
                        return true;
                    }
                }
            }
            if (abstractC11627jg02.mo29620F(abstractC11627jg0)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public static final void m35370n(float f, float f2, ViewGroup viewGroup, View view, PointF pointF) {
        PointF pointF2 = C11953lg0.f51705o;
        float scrollX = (f + viewGroup.getScrollX()) - view.getLeft();
        float scrollY = (f2 + viewGroup.getScrollY()) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            float[] fArr = C11953lg0.f51706p;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            Matrix matrix2 = C11953lg0.f51707q;
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            float f3 = fArr[0];
            scrollY = fArr[1];
            scrollX = f3;
        }
        pointF.set(scrollX, scrollY);
    }

    /* renamed from: r */
    public static void m35371r(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            webView.evaluateJavascript(str, null);
        } catch (IllegalStateException unused) {
            webView.loadUrl("javascript: " + str);
        }
    }

    /* renamed from: s */
    public static final boolean m35372s(InterfaceC8537yx interfaceC8537yx, InterfaceC10108aJ1 interfaceC10108aJ1) {
        AbstractC11967lk2 mo826r;
        return interfaceC8537yx.mo787U(interfaceC10108aJ1) || ((interfaceC10108aJ1 instanceof InterfaceC0386Fu) && (mo826r = interfaceC8537yx.mo826r(interfaceC8537yx.mo780N(interfaceC8537yx.mo779M((InterfaceC0386Fu) interfaceC10108aJ1)))) != null && interfaceC8537yx.mo787U(interfaceC8537yx.mo830v(mo826r)));
    }

    /* renamed from: t */
    public static final boolean m35373t(InterfaceC8537yx interfaceC8537yx, C11140gg2 c11140gg2, InterfaceC10108aJ1 interfaceC10108aJ1, InterfaceC10108aJ1 interfaceC10108aJ12, boolean z) {
        Collection<InterfaceC13858xI0> mo790X = interfaceC8537yx.mo790X(interfaceC10108aJ1);
        if ((mo790X instanceof Collection) && mo790X.isEmpty()) {
            return false;
        }
        for (InterfaceC13858xI0 interfaceC13858xI0 : mo790X) {
            if (AbstractC10379bz0.m10859k(interfaceC8537yx.mo804f0(interfaceC13858xI0), interfaceC8537yx.mo785S(interfaceC10108aJ12))) {
                return true;
            }
            if (z && m35362L(f59680c, c11140gg2, interfaceC10108aJ12, interfaceC13858xI0)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public static final void m35374u(View view) {
        Boolean bool = (Boolean) view.getTag(2131362421);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (((View) view.getTag(2131361848)) != null) {
            view.setTag(2131361848, null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                AbstractC10379bz0.m10864p(childAt, "getChildAt(...)");
                m35374u(childAt);
            }
        }
    }

    /* renamed from: v */
    public static List m35375v(C11140gg2 c11140gg2, InterfaceC10108aJ1 interfaceC10108aJ1, InterfaceC11629jg2 interfaceC11629jg2) {
        FB1 mo789W;
        C10977fg2 c10977fg2 = C10977fg2.f45119h;
        InterfaceC8537yx interfaceC8537yx = c11140gg2.f45756c;
        interfaceC8537yx.mo820n0(interfaceC10108aJ1, interfaceC11629jg2);
        if (interfaceC8537yx.mo803f(interfaceC11629jg2) || !interfaceC8537yx.mo807h(interfaceC10108aJ1)) {
            if (!interfaceC8537yx.mo773G(interfaceC11629jg2)) {
                C13887xW1 c13887xW1 = new C13887xW1();
                c11140gg2.m29808c();
                ArrayDeque arrayDeque = c11140gg2.f45760g;
                AbstractC10379bz0.m10862n(arrayDeque);
                C14049yW1 c14049yW1 = c11140gg2.f45761h;
                AbstractC10379bz0.m10862n(c14049yW1);
                arrayDeque.push(interfaceC10108aJ1);
                while (!arrayDeque.isEmpty()) {
                    InterfaceC10108aJ1 interfaceC10108aJ12 = (InterfaceC10108aJ1) arrayDeque.pop();
                    AbstractC10379bz0.m10862n(interfaceC10108aJ12);
                    if (c14049yW1.add(interfaceC10108aJ12)) {
                        EnumC8599zu enumC8599zu = EnumC8599zu.f62099a;
                        KU1 mo770D = interfaceC8537yx.mo770D(interfaceC10108aJ12);
                        if (mo770D == null) {
                            mo770D = interfaceC10108aJ12;
                        }
                        if (interfaceC8537yx.mo796b0(interfaceC8537yx.mo785S(mo770D), interfaceC11629jg2)) {
                            c13887xW1.add(mo770D);
                            mo789W = c10977fg2;
                        } else {
                            mo789W = interfaceC8537yx.mo777K(mo770D) == 0 ? C10977fg2.f45118g : interfaceC8537yx.mo789W(mo770D);
                        }
                        if (mo789W.equals(c10977fg2)) {
                            mo789W = null;
                        }
                        if (mo789W != null) {
                            Iterator it = interfaceC8537yx.mo783Q(interfaceC8537yx.mo785S(interfaceC10108aJ12)).iterator();
                            while (it.hasNext()) {
                                arrayDeque.add(mo789W.mo2183J0(c11140gg2, (InterfaceC13858xI0) it.next()));
                            }
                        }
                    }
                }
                c11140gg2.m29806a();
                return c13887xW1;
            }
            if (interfaceC8537yx.mo796b0(interfaceC8537yx.mo785S(interfaceC10108aJ1), interfaceC11629jg2)) {
                EnumC8599zu enumC8599zu2 = EnumC8599zu.f62099a;
                KU1 mo770D2 = interfaceC8537yx.mo770D(interfaceC10108aJ1);
                if (mo770D2 != null) {
                    interfaceC10108aJ1 = mo770D2;
                }
                return Uv2.m7483R(interfaceC10108aJ1);
            }
        }
        return C12994s00.f56619a;
    }

    /* renamed from: x */
    public static List m35376x(C11140gg2 c11140gg2, InterfaceC10108aJ1 interfaceC10108aJ1, InterfaceC11629jg2 interfaceC11629jg2) {
        int i;
        List m35375v = m35375v(c11140gg2, interfaceC10108aJ1, interfaceC11629jg2);
        InterfaceC8537yx interfaceC8537yx = c11140gg2.f45756c;
        if (m35375v.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : m35375v) {
                InterfaceC10487cg2 mo775I = interfaceC8537yx.mo775I((InterfaceC10108aJ1) obj);
                int mo795b = interfaceC8537yx.mo795b(mo775I);
                while (true) {
                    if (i >= mo795b) {
                        arrayList.add(obj);
                        break;
                    }
                    AbstractC11967lk2 mo826r = interfaceC8537yx.mo826r(interfaceC8537yx.mo814k0(mo775I, i));
                    i = (mo826r != null ? interfaceC8537yx.mo802e0(mo826r) : null) == null ? i + 1 : 0;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return m35375v;
    }

    /* JADX WARN: Code restructure failed: missing block: B:255:0x025a, code lost:
    
        r6 = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0258, code lost:
    
        if (m35373t(r1, r17, r3, r2, true) != false) goto L156;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0263  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m35377y(p000.C11140gg2 r17, p000.InterfaceC13858xI0 r18, p000.InterfaceC13858xI0 r19) {
        /*
            Method dump skipped, instructions count: 1241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8364wN.m35377y(gg2, xI0, xI0):boolean");
    }

    /* renamed from: z */
    public static ByteArrayInputStream m35378z(String str) {
        if (!str.startsWith("data:image")) {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
        int indexOf = str.indexOf(44);
        if (indexOf == -1) {
            throw new IllegalArgumentException("Missing comma in data URL.");
        }
        if (str.substring(0, indexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
        }
        throw new IllegalArgumentException("Not a base64 image data URL.");
    }

    /* renamed from: D */
    public C0165CU m35379D(C7538kU c7538kU) {
        int i = c7538kU.f50864a;
        C6762iU c6762iU = c7538kU.f50866c;
        String str = c7538kU.f50865b;
        U81 u81 = c7538kU.f50871h;
        C8108sY c8108sY = new C8108sY(i, c6762iU, str, u81);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        long j = c7538kU.f50869f;
        long j2 = c7538kU.f50868e;
        long j3 = c7538kU.f50867d;
        C0098BU c0098bu = new C0098BU();
        c0098bu.f1087a = j2;
        c0098bu.f1088b = j3;
        return new C0165CU(c8108sY, c7538kU.f50870g, c0098bu, c7538kU.f50872i, u81, newSingleThreadExecutor);
    }

    /* renamed from: E */
    public C0315Eo m35380E(C9120Ir0 c9120Ir0, Object obj) {
        C0315Eo c0315Eo = new C0315Eo(c9120Ir0.f6636b.toString(), c9120Ir0.f6642h, c9120Ir0.f6643i, c9120Ir0.f6641g, null, null);
        c0315Eo.f3722g = obj;
        return c0315Eo;
    }

    /* renamed from: F */
    public C13231tU1 m35381F(Uri uri) {
        return new C13231tU1(uri.toString());
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C1448Vr(new C10381bz2(13), 0);
    }

    /* renamed from: H */
    public C0315Eo m35382H(C9120Ir0 c9120Ir0, Object obj) {
        InterfaceC0993Os interfaceC0993Os;
        String str;
        InterfaceC8849Dq1 interfaceC8849Dq1 = c9120Ir0.f6650p;
        if (interfaceC8849Dq1 != null) {
            InterfaceC0993Os mo1388b = interfaceC8849Dq1.mo1388b();
            str = interfaceC8849Dq1.getClass().getName();
            interfaceC0993Os = mo1388b;
        } else {
            interfaceC0993Os = null;
            str = null;
        }
        C0315Eo c0315Eo = new C0315Eo(c9120Ir0.f6636b.toString(), c9120Ir0.f6642h, c9120Ir0.f6643i, c9120Ir0.f6641g, interfaceC0993Os, str);
        c0315Eo.f3722g = obj;
        return c0315Eo;
    }

    @Override // p000.InterfaceC10240b70
    /* renamed from: a */
    public Class mo10554a() {
        return InputStream.class;
    }

    @Override // p000.InterfaceC10240b70
    /* renamed from: b */
    public void mo10555b(Object obj) {
        ((InputStream) obj).close();
    }

    @Override // p000.InterfaceC2003cF
    /* renamed from: c */
    public long mo6958c(long j, long j2) {
        float m9173f = AbstractC10075a61.m9173f(j, j2);
        long floatToRawIntBits = (Float.floatToRawIntBits(m9173f) << 32) | (4294967295L & Float.floatToRawIntBits(m9173f));
        int i = QL1.f12418a;
        return floatToRawIntBits;
    }

    @Override // p000.InterfaceC11192gy0
    public Object convert(Object obj) {
        int intValue = ((Integer) obj).intValue();
        EnumC6473e5 enumC6473e5 = intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? intValue != 4 ? intValue != 5 ? null : EnumC6473e5.AD_FORMAT_NATIVE : EnumC6473e5.AD_FORMAT_MREC : EnumC6473e5.AD_FORMAT_BANNER : EnumC6473e5.AD_FORMAT_REWARDED : EnumC6473e5.AD_FORMAT_INTERSTITIAL : EnumC6473e5.AD_FORMAT_UNSPECIFIED;
        return enumC6473e5 == null ? EnumC6473e5.UNRECOGNIZED : enumC6473e5;
    }

    @Override // p000.InterfaceC0573Ih
    /* renamed from: e */
    public void mo3275e(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, EnumC10270bJ0 enumC10270bJ0, int[] iArr2) {
        AbstractC0785Lh.m4467b(iArr, iArr2, false);
    }

    @Override // p000.InterfaceC10227b22
    /* renamed from: f */
    public void mo10537f(C10064a22 c10064a22) {
        c10064a22.clear();
    }

    @Override // p000.InterfaceC10227b22
    /* renamed from: g */
    public boolean mo10538g(Object obj, Object obj2) {
        return false;
    }

    @Override // p000.MW1
    /* renamed from: h */
    public int mo4738h(int i, int i2, int i3, int i4) {
        return (((i - i3) - i4) / 2) - (i2 / 2);
    }

    @Override // p000.Nl2
    /* renamed from: i */
    public Object mo3552i(AbstractC12704qC0 abstractC12704qC0, float f) {
        boolean z = abstractC12704qC0.mo2240g() == 1;
        if (z) {
            abstractC12704qC0.beginArray();
        }
        double nextDouble = abstractC12704qC0.nextDouble();
        double nextDouble2 = abstractC12704qC0.nextDouble();
        double nextDouble3 = abstractC12704qC0.nextDouble();
        double nextDouble4 = abstractC12704qC0.mo2240g() == 7 ? abstractC12704qC0.nextDouble() : 1.0d;
        if (z) {
            abstractC12704qC0.endArray();
        }
        if (nextDouble <= 1.0d && nextDouble2 <= 1.0d && nextDouble3 <= 1.0d) {
            nextDouble *= 255.0d;
            nextDouble2 *= 255.0d;
            nextDouble3 *= 255.0d;
            if (nextDouble4 <= 1.0d) {
                nextDouble4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) nextDouble4, (int) nextDouble, (int) nextDouble2, (int) nextDouble3));
    }

    /* renamed from: j */
    public void m35383j(WebView webView, String str, Object... objArr) {
        String obj;
        if (webView != null) {
            StringBuilder sb = new StringBuilder(128);
            sb.append("if(window.omidBridge!==undefined){omidBridge.");
            sb.append(str);
            sb.append("(");
            if (objArr.length > 0) {
                for (Object obj2 : objArr) {
                    if (obj2 == null) {
                        obj = "null";
                    } else {
                        if (obj2 instanceof String) {
                            obj = obj2.toString();
                            if (!obj.startsWith("{")) {
                                sb.append('\"');
                                sb.append(obj);
                                sb.append('\"');
                            }
                        } else {
                            sb.append(obj2);
                        }
                        sb.append(",");
                    }
                    sb.append(obj);
                    sb.append(",");
                }
                sb.setLength(sb.length() - 1);
            }
            sb.append(")}");
            String sb2 = sb.toString();
            Handler handler = webView.getHandler();
            if (handler == null || Looper.myLooper() == handler.getLooper()) {
                m35371r(webView, sb2);
            } else {
                handler.post(new RunnableC13971xz2(this, webView, sb2, 0));
            }
        }
    }

    /* renamed from: o */
    public void m35384o(View view, List list, View[] viewArr) {
        int indexOf;
        AbstractC10379bz0.m10865q(list, "axOrderList");
        Object tag = view.getTag(2131362649);
        view.setTag(2131361848, this);
        if (AbstractC8207tz.m34790L0(list, tag) && (indexOf = list.indexOf(tag)) != -1) {
            viewArr[indexOf] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                AbstractC10379bz0.m10864p(childAt, "getChildAt(...)");
                m35384o(childAt, list, viewArr);
            }
        }
    }

    @Override // p000.InterfaceC10240b70
    /* renamed from: p */
    public Object mo10556p(File file) {
        return AbstractC9327Mm1.m4802i(file, file);
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f59692a) {
            case 22:
                Collection collection = (Collection) obj;
                if (collection != null) {
                    return AbstractC1609YI.m8517Z(collection);
                }
                return null;
            default:
                InterfaceC12500oy1 interfaceC12500oy1 = (InterfaceC12500oy1) obj;
                if (interfaceC12500oy1 != null) {
                    return interfaceC12500oy1.mo271b();
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f59692a) {
            case 9:
                return "Center";
            case 12:
                return "AbsoluteArrangement#Left";
            default:
                return super.toString();
        }
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        return new TreeSet();
    }
}

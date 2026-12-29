package p000;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Trace;
import android.os.UserManager;
import android.util.SizeF;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.common.C1848C;
import com.app.gamebooster.turbomodule.dnsoptimizer.DnsOptimizerOperationException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.horcrux.svg.events.SvgLoadEvent;
import com.ironsource.C5266r2;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: je0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11621je0 {

    /* renamed from: a */
    public static C10510co1 f50165a;

    /* renamed from: b */
    public static volatile boolean f50166b;

    /* renamed from: c */
    public static final Y81 f50167c = new Y81(11);

    /* renamed from: d */
    public static final C1574Xm f50168d = new C1574Xm();

    /* renamed from: e */
    public static final String[] f50169e = {"A0001", "ONE A2001", "ONE A2003", "ONE A2005", "ONE E1001", "ONE E1003", "ONE E1005", "ONEPLUS A3000", "ONEPLUS SM-A3000", "ONEPLUS A3003", "ONEPLUS A3010", "ONEPLUS A5000", "ONEPLUS A5010", "ONEPLUS A6000", "ONEPLUS A6003"};

    /* renamed from: f */
    public static C0402G9 f50170f;

    /* renamed from: g */
    public static C6413d8 f50171g;

    /* renamed from: h */
    public static C8333vu f50172h;

    /* renamed from: A */
    public static void m31640A(int i, C1671ZD c1671zd, C7662mE c7662mE, boolean z) {
        C1150RD c1150rd;
        C1150RD c1150rd2;
        boolean z2;
        C1150RD c1150rd3;
        C1150RD c1150rd4;
        if (c7662mE.f52260m) {
            return;
        }
        if (!(c7662mE instanceof C7725nE) && c7662mE.m32440z() && m31683j(c7662mE)) {
            C7725nE.m32652V(c7662mE, c1671zd, new C1574Xm());
        }
        C1150RD mo8000i = c7662mE.mo8000i(2);
        C1150RD mo8000i2 = c7662mE.mo8000i(4);
        int m6272d = mo8000i.m6272d();
        int m6272d2 = mo8000i2.m6272d();
        HashSet hashSet = mo8000i.f12947a;
        if (hashSet != null && mo8000i.f12949c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C1150RD c1150rd5 = (C1150RD) it.next();
                C7662mE c7662mE2 = c1150rd5.f12950d;
                int i2 = i + 1;
                boolean m31683j = m31683j(c7662mE2);
                C1150RD c1150rd6 = c7662mE2.f52218I;
                C1150RD c1150rd7 = c7662mE2.f52220K;
                if (c7662mE2.m32440z() && m31683j) {
                    z2 = true;
                    C7725nE.m32652V(c7662mE2, c1671zd, new C1574Xm());
                } else {
                    z2 = true;
                }
                boolean z3 = ((c1150rd5 == c1150rd6 && (c1150rd4 = c1150rd7.f12952f) != null && c1150rd4.f12949c) || (c1150rd5 == c1150rd7 && (c1150rd3 = c1150rd6.f12952f) != null && c1150rd3.f12949c)) ? z2 : false;
                int i3 = c7662mE2.f52267p0[0];
                if (i3 != 3 || m31683j) {
                    if (!c7662mE2.m32440z()) {
                        if (c1150rd5 == c1150rd6 && c1150rd7.f12952f == null) {
                            int m6273e = c1150rd6.m6273e() + m6272d;
                            c7662mE2.m32413J(m6273e, c7662mE2.m32431q() + m6273e);
                            m31640A(i2, c1671zd, c7662mE2, z);
                        } else if (c1150rd5 == c1150rd7 && c1150rd6.f12952f == null) {
                            int m6273e2 = m6272d - c1150rd7.m6273e();
                            c7662mE2.m32413J(m6273e2 - c7662mE2.m32431q(), m6273e2);
                            m31640A(i2, c1671zd, c7662mE2, z);
                        } else if (z3 && !c7662mE2.m32438x()) {
                            m31660U(i2, c1671zd, c7662mE2, z);
                        }
                    }
                } else if (i3 == 3 && c7662mE2.f52273v >= 0 && c7662mE2.f52272u >= 0 && (c7662mE2.f52249g0 == 8 || (c7662mE2.f52269r == 0 && c7662mE2.f52232W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT))) {
                    if (!c7662mE2.m32438x() && !c7662mE2.f52215F && z3 && !c7662mE2.m32438x()) {
                        m31661V(i2, c7662mE, c1671zd, c7662mE2, z);
                    }
                }
            }
        }
        if (c7662mE instanceof C9858Wi0) {
            return;
        }
        HashSet hashSet2 = mo8000i2.f12947a;
        if (hashSet2 != null && mo8000i2.f12949c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C1150RD c1150rd8 = (C1150RD) it2.next();
                C7662mE c7662mE3 = c1150rd8.f12950d;
                int i4 = i + 1;
                boolean m31683j2 = m31683j(c7662mE3);
                C1150RD c1150rd9 = c7662mE3.f52218I;
                C1150RD c1150rd10 = c7662mE3.f52220K;
                if (c7662mE3.m32440z() && m31683j2) {
                    C7725nE.m32652V(c7662mE3, c1671zd, new C1574Xm());
                }
                boolean z4 = (c1150rd8 == c1150rd9 && (c1150rd2 = c1150rd10.f12952f) != null && c1150rd2.f12949c) || (c1150rd8 == c1150rd10 && (c1150rd = c1150rd9.f12952f) != null && c1150rd.f12949c);
                int i5 = c7662mE3.f52267p0[0];
                if (i5 != 3 || m31683j2) {
                    if (!c7662mE3.m32440z()) {
                        if (c1150rd8 == c1150rd9 && c1150rd10.f12952f == null) {
                            int m6273e3 = c1150rd9.m6273e() + m6272d2;
                            c7662mE3.m32413J(m6273e3, c7662mE3.m32431q() + m6273e3);
                            m31640A(i4, c1671zd, c7662mE3, z);
                        } else if (c1150rd8 == c1150rd10 && c1150rd9.f12952f == null) {
                            int m6273e4 = m6272d2 - c1150rd10.m6273e();
                            c7662mE3.m32413J(m6273e4 - c7662mE3.m32431q(), m6273e4);
                            m31640A(i4, c1671zd, c7662mE3, z);
                        } else if (z4 && !c7662mE3.m32438x()) {
                            m31660U(i4, c1671zd, c7662mE3, z);
                        }
                    }
                } else if (i5 == 3 && c7662mE3.f52273v >= 0 && c7662mE3.f52272u >= 0) {
                    if (c7662mE3.f52249g0 == 8 || (c7662mE3.f52269r == 0 && c7662mE3.f52232W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
                        if (!c7662mE3.m32438x() && !c7662mE3.f52215F && z4 && !c7662mE3.m32438x()) {
                            m31661V(i4, c7662mE, c1671zd, c7662mE3, z);
                        }
                    }
                }
            }
        }
        c7662mE.f52260m = true;
    }

    /* renamed from: B */
    public static final boolean m31641B(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[2] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[3] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[4] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[5] == 1.0f && fArr[6] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[7] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[8] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[9] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[10] == 1.0f && fArr[11] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[12] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[13] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[14] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[15] == 1.0f;
    }

    /* renamed from: C */
    public static boolean m31642C(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    /* renamed from: D */
    public static final InterfaceC11202h11 m31643D(InterfaceC13701wL0 interfaceC13701wL0, C13893xZ1 c13893xZ1, EnumC8937Fg1 enumC8937Fg1) {
        return new C13049sL0(interfaceC13701wL0, c13893xZ1, enumC8937Fg1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bf, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(((p000.ID0) r6).f6239i, "java/lang/Object") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0115, code lost:
    
        r8 = r9.getType();
        p000.AbstractC10379bz0.m10864p(r8, "getType(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x012a, code lost:
    
        return (p000.KD0) p000.Cg2.m1318d0(p000.Uv2.m7486U(r8), p000.Dg2.f2816k, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0113, code lost:
    
        if (p000.AbstractC0557IR.m3546g(r1).equals(p000.AbstractC0557IR.m3546g(r2)) == false) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.KD0 m31644E(p000.InterfaceC9850We0 r8, p000.Ml2 r9) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11621je0.m31644E(We0, Ml2):KD0");
    }

    /* renamed from: F */
    public static final void m31645F(InterfaceC11440iX0 interfaceC11440iX0, C14218za0 c14218za0, long j, Function1 function1) {
        if (Y51.m8398E(Y51.m8397D(interfaceC11440iX0)) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            c14218za0.getClass();
            interfaceC11440iX0.mo932E(interfaceC11440iX0.mo934L(Integer.MAX_VALUE));
            return;
        }
        Y51.m8397D(interfaceC11440iX0);
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        function1.invoke(mo936P);
        c14218za0.getClass();
        mo936P.mo29123l0();
        mo936P.mo29121i0();
    }

    /* renamed from: G */
    public static final int m31646G(EnumC11996lu1 enumC11996lu1) {
        int i = enumC11996lu1 == null ? -1 : AbstractC9829Vu1.f16569a[enumC11996lu1.ordinal()];
        if (i != 1) {
            int i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                    }
                }
            }
            return i2;
        }
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x016b, code lost:
    
        if (r3 == r9) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bd A[Catch: all -> 0x0056, TryCatch #1 {all -> 0x0056, blocks: (B:36:0x0052, B:37:0x00b5, B:39:0x00bd, B:41:0x00ce, B:43:0x00da, B:63:0x009b), top: B:8:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0059  */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.util.List] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m31647H(p000.InterfaceC7978ql r17, p000.C11437iV1 r18, p000.C0473H9 r19, p000.C9279Lp1 r20, p000.AbstractC7556km r21) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11621je0.m31647H(ql, iV1, H9, Lp1, km):java.lang.Object");
    }

    /* renamed from: I */
    public static C9433Ol1 m31648I(Object obj) {
        return new C9433Ol1(obj, U81.f15242l);
    }

    /* renamed from: J */
    public static void m31649J(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* renamed from: K */
    public static final V31 m31650K(InterfaceC1537XB interfaceC1537XB, Object obj, Function2 function2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = m31648I(obj);
            c6548fC.m29358j0(m29325L);
        }
        V31 v31 = (V31) m29325L;
        boolean m29353h = c6548fC.m29353h(function2);
        Object m29325L2 = c6548fC.m29325L();
        if (m29353h || m29325L2 == z81) {
            m29325L2 = new C10626dX1(function2, v31, null);
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2883h(c6548fC, Ti2.f14964a, (Function2) m29325L2);
        return v31;
    }

    /* renamed from: L */
    public static void m31651L(Throwable th) {
        if (th == null) {
            return;
        }
        if (!(th instanceof CryptoFailedException)) {
            throw new CryptoFailedException(AbstractC8323vk.m35202m("Wrapped error: ", th.getMessage()), th);
        }
        throw ((CryptoFailedException) th);
    }

    /* renamed from: M */
    public static final Object m31652M(Object obj) {
        return obj instanceof C1339UA ? AbstractC13426uh0.m34972o(((C1339UA) obj).f15266a) : obj;
    }

    /* renamed from: N */
    public static final V31 m31653N(Object obj, InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        if (m29325L == C1472WB.f16785a) {
            m29325L = m31648I(obj);
            c6548fC.m29358j0(m29325L);
        }
        V31 v31 = (V31) m29325L;
        v31.setValue(obj);
        return v31;
    }

    /* renamed from: O */
    public static final void m31654O(RemoteViews remoteViews, C12604pe2 c12604pe2, C9454Ow0 c9454Ow0, List list) {
        int i = 0;
        for (Object obj : AbstractC8207tz.m34820p1(list, 10)) {
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            m31671c0(remoteViews, c12604pe2.m33390b(c9454Ow0, i), (InterfaceC8578zZ) obj);
            i = i2;
        }
    }

    /* renamed from: P */
    public static final KU1 m31655P(C10651dg2 c10651dg2, InterfaceC6464dx interfaceC6464dx, List list) {
        AbstractC10379bz0.m10865q(c10651dg2, "attributes");
        AbstractC10379bz0.m10865q(interfaceC6464dx, "descriptor");
        AbstractC10379bz0.m10865q(list, "arguments");
        InterfaceC11466ig2 mo2811o = interfaceC6464dx.mo2811o();
        AbstractC10379bz0.m10864p(mo2811o, "getTypeConstructor(...)");
        return m31656Q(c10651dg2, mo2811o, list, false);
    }

    /* renamed from: Q */
    public static KU1 m31656Q(C10651dg2 c10651dg2, InterfaceC11466ig2 interfaceC11466ig2, List list, boolean z) {
        InterfaceC10139aZ0 m2943r;
        AbstractC12343o11 abstractC12343o11;
        InterfaceC10139aZ0 mo2062D;
        InterfaceC10139aZ0 interfaceC10139aZ0;
        InterfaceC10139aZ0 mo4948G;
        AbstractC10379bz0.m10865q(c10651dg2, "attributes");
        AbstractC10379bz0.m10865q(interfaceC11466ig2, "constructor");
        AbstractC10379bz0.m10865q(list, "arguments");
        if (c10651dg2.isEmpty() && list.isEmpty() && !z && interfaceC11466ig2.mo1043c() != null) {
            InterfaceC8602zx mo1043c = interfaceC11466ig2.mo1043c();
            AbstractC10379bz0.m10862n(mo1043c);
            KU1 mo2810h = mo1043c.mo2810h();
            AbstractC10379bz0.m10864p(mo2810h, "getDefaultType(...)");
            return mo2810h;
        }
        InterfaceC7602lM mo1043c2 = interfaceC11466ig2.mo1043c();
        if (mo1043c2 instanceof Eg2) {
            m2943r = ((Eg2) mo1043c2).mo2810h().mo367y();
        } else if (mo1043c2 instanceof InterfaceC6464dx) {
            AbstractC0557IR.m3548i(AbstractC0557IR.m3549j(mo1043c2));
            boolean isEmpty = list.isEmpty();
            C14182zI0 c14182zI0 = C14182zI0.f61762a;
            if (isEmpty) {
                InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) mo1043c2;
                AbstractC10379bz0.m10865q(interfaceC6464dx, "<this>");
                abstractC12343o11 = interfaceC6464dx instanceof AbstractC12343o11 ? (AbstractC12343o11) interfaceC6464dx : null;
                if (abstractC12343o11 != null && (mo4948G = abstractC12343o11.mo4948G(c14182zI0)) != null) {
                    interfaceC10139aZ0 = mo4948G;
                    return m31658S(c10651dg2, interfaceC11466ig2, list, z, interfaceC10139aZ0, new C13695wI0(c10651dg2, interfaceC11466ig2, list, z));
                }
                m2943r = interfaceC6464dx.mo4951O();
                AbstractC10379bz0.m10864p(m2943r, "getUnsubstitutedMemberScope(...)");
            } else {
                InterfaceC6464dx interfaceC6464dx2 = (InterfaceC6464dx) mo1043c2;
                Og2 m36206f = AbstractC11792kg2.f51061b.m36206f(interfaceC11466ig2, list);
                AbstractC10379bz0.m10865q(interfaceC6464dx2, "<this>");
                abstractC12343o11 = interfaceC6464dx2 instanceof AbstractC12343o11 ? (AbstractC12343o11) interfaceC6464dx2 : null;
                if (abstractC12343o11 != null && (mo2062D = abstractC12343o11.mo2062D(m36206f, c14182zI0)) != null) {
                    interfaceC10139aZ0 = mo2062D;
                    return m31658S(c10651dg2, interfaceC11466ig2, list, z, interfaceC10139aZ0, new C13695wI0(c10651dg2, interfaceC11466ig2, list, z));
                }
                m2943r = interfaceC6464dx2.mo4963x(m36206f);
                AbstractC10379bz0.m10864p(m2943r, "getMemberScope(...)");
            }
        } else if (mo1043c2 instanceof InterfaceC10161ag2) {
            m2943r = X10.m8099a(R10.f12855d, true, ((AbstractC7670mM) ((InterfaceC10161ag2) mo1043c2)).getName().f53731a);
        } else {
            if (!(interfaceC11466ig2 instanceof C9080Hy0)) {
                throw new IllegalStateException("Unsupported classifier: " + mo1043c2 + " for constructor: " + interfaceC11466ig2);
            }
            m2943r = H02.m2943r("member scope for intersection type", ((C9080Hy0) interfaceC11466ig2).f6115b);
        }
        interfaceC10139aZ0 = m2943r;
        return m31658S(c10651dg2, interfaceC11466ig2, list, z, interfaceC10139aZ0, new C13695wI0(c10651dg2, interfaceC11466ig2, list, z));
    }

    /* renamed from: R */
    public static final KU1 m31657R(InterfaceC10139aZ0 interfaceC10139aZ0, C10651dg2 c10651dg2, InterfaceC11466ig2 interfaceC11466ig2, List list, boolean z) {
        AbstractC10379bz0.m10865q(c10651dg2, "attributes");
        AbstractC10379bz0.m10865q(interfaceC11466ig2, "constructor");
        AbstractC10379bz0.m10865q(list, "arguments");
        AbstractC10379bz0.m10865q(interfaceC10139aZ0, "memberScope");
        LU1 lu1 = new LU1(interfaceC11466ig2, list, z, interfaceC10139aZ0, new C13695wI0(interfaceC10139aZ0, c10651dg2, interfaceC11466ig2, list, z));
        return c10651dg2.isEmpty() ? lu1 : new NU1(lu1, c10651dg2);
    }

    /* renamed from: S */
    public static final KU1 m31658S(C10651dg2 c10651dg2, InterfaceC11466ig2 interfaceC11466ig2, List list, boolean z, InterfaceC10139aZ0 interfaceC10139aZ0, Function1 function1) {
        AbstractC10379bz0.m10865q(c10651dg2, "attributes");
        AbstractC10379bz0.m10865q(interfaceC11466ig2, "constructor");
        AbstractC10379bz0.m10865q(list, "arguments");
        AbstractC10379bz0.m10865q(interfaceC10139aZ0, "memberScope");
        LU1 lu1 = new LU1(interfaceC11466ig2, list, z, interfaceC10139aZ0, function1);
        return c10651dg2.isEmpty() ? lu1 : new NU1(lu1, c10651dg2);
    }

    /* renamed from: T */
    public static final C6556fK m31659T(InterfaceC13254te0 interfaceC13254te0) {
        return new C6556fK(new C11604jX1(interfaceC13254te0, null));
    }

    /* renamed from: U */
    public static void m31660U(int i, C1671ZD c1671zd, C7662mE c7662mE, boolean z) {
        float f = c7662mE.f52243d0;
        C1150RD c1150rd = c7662mE.f52218I;
        int m6272d = c1150rd.f12952f.m6272d();
        C1150RD c1150rd2 = c7662mE.f52220K;
        int m6272d2 = c1150rd2.f12952f.m6272d();
        int m6273e = c1150rd.m6273e() + m6272d;
        int m6273e2 = m6272d2 - c1150rd2.m6273e();
        if (m6272d == m6272d2) {
            f = 0.5f;
        } else {
            m6272d = m6273e;
            m6272d2 = m6273e2;
        }
        int m32431q = c7662mE.m32431q();
        int i2 = (m6272d2 - m6272d) - m32431q;
        if (m6272d > m6272d2) {
            i2 = (m6272d - m6272d2) - m32431q;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + m6272d;
        int i4 = i3 + m32431q;
        if (m6272d > m6272d2) {
            i4 = i3 - m32431q;
        }
        c7662mE.m32413J(i3, i4);
        m31640A(i + 1, c1671zd, c7662mE, z);
    }

    /* renamed from: V */
    public static void m31661V(int i, C7662mE c7662mE, C1671ZD c1671zd, C7662mE c7662mE2, boolean z) {
        float f = c7662mE2.f52243d0;
        C1150RD c1150rd = c7662mE2.f52218I;
        int m6273e = c1150rd.m6273e() + c1150rd.f12952f.m6272d();
        C1150RD c1150rd2 = c7662mE2.f52220K;
        int m6272d = c1150rd2.f12952f.m6272d() - c1150rd2.m6273e();
        if (m6272d >= m6273e) {
            int m32431q = c7662mE2.m32431q();
            if (c7662mE2.f52249g0 != 8) {
                int i2 = c7662mE2.f52269r;
                if (i2 == 2) {
                    m32431q = (int) (c7662mE2.f52243d0 * 0.5f * (c7662mE instanceof C7725nE ? c7662mE.m32431q() : c7662mE.f52229T.m32431q()));
                } else if (i2 == 0) {
                    m32431q = m6272d - m6273e;
                }
                m32431q = Math.max(c7662mE2.f52272u, m32431q);
                int i3 = c7662mE2.f52273v;
                if (i3 > 0) {
                    m32431q = Math.min(i3, m32431q);
                }
            }
            int i4 = m6273e + ((int) ((f * ((m6272d - m6273e) - m32431q)) + 0.5f));
            c7662mE2.m32413J(i4, m32431q + i4);
            m31640A(i + 1, c1671zd, c7662mE2, z);
        }
    }

    /* renamed from: W */
    public static void m31662W(int i, C1671ZD c1671zd, C7662mE c7662mE) {
        float f = c7662mE.f52245e0;
        C1150RD c1150rd = c7662mE.f52219J;
        int m6272d = c1150rd.f12952f.m6272d();
        C1150RD c1150rd2 = c7662mE.f52221L;
        int m6272d2 = c1150rd2.f12952f.m6272d();
        int m6273e = c1150rd.m6273e() + m6272d;
        int m6273e2 = m6272d2 - c1150rd2.m6273e();
        if (m6272d == m6272d2) {
            f = 0.5f;
        } else {
            m6272d = m6273e;
            m6272d2 = m6273e2;
        }
        int m32427k = c7662mE.m32427k();
        int i2 = (m6272d2 - m6272d) - m32427k;
        if (m6272d > m6272d2) {
            i2 = (m6272d - m6272d2) - m32427k;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = m6272d + i3;
        int i5 = i4 + m32427k;
        if (m6272d > m6272d2) {
            i4 = m6272d - i3;
            i5 = i4 - m32427k;
        }
        c7662mE.m32414K(i4, i5);
        m31677f0(i + 1, c1671zd, c7662mE);
    }

    /* renamed from: X */
    public static void m31663X(int i, C7662mE c7662mE, C1671ZD c1671zd, C7662mE c7662mE2) {
        float f = c7662mE2.f52245e0;
        C1150RD c1150rd = c7662mE2.f52219J;
        int m6273e = c1150rd.m6273e() + c1150rd.f12952f.m6272d();
        C1150RD c1150rd2 = c7662mE2.f52221L;
        int m6272d = c1150rd2.f12952f.m6272d() - c1150rd2.m6273e();
        if (m6272d >= m6273e) {
            int m32427k = c7662mE2.m32427k();
            if (c7662mE2.f52249g0 != 8) {
                int i2 = c7662mE2.f52270s;
                if (i2 == 2) {
                    m32427k = (int) (f * 0.5f * (c7662mE instanceof C7725nE ? c7662mE.m32427k() : c7662mE.f52229T.m32427k()));
                } else if (i2 == 0) {
                    m32427k = m6272d - m6273e;
                }
                m32427k = Math.max(c7662mE2.f52275x, m32427k);
                int i3 = c7662mE2.f52276y;
                if (i3 > 0) {
                    m32427k = Math.min(i3, m32427k);
                }
            }
            int i4 = m6273e + ((int) ((f * ((m6272d - m6273e) - m32427k)) + 0.5f));
            c7662mE2.m32414K(i4, m32427k + i4);
            m31677f0(i + 1, c1671zd, c7662mE2);
        }
    }

    /* renamed from: Y */
    public static final int m31664Y(C7785o7 c7785o7) {
        int i = c7785o7.f53758a;
        int i2 = 8388611;
        if (i != 0) {
            if (i == 2) {
                i2 = 8388613;
            } else if (i == 1) {
                i2 = 1;
            } else {
                AbstractC6925S.m30769z("GlanceAppWidget", "Unknown horizontal alignment: " + ((Object) C7514k7.m31848b(i)));
            }
        }
        int i3 = c7785o7.f53759b;
        int i4 = 48;
        if (i3 != 0) {
            if (i3 == 2) {
                i4 = 80;
            } else if (i3 == 1) {
                i4 = 16;
            } else {
                AbstractC6925S.m30769z("GlanceAppWidget", "Unknown vertical alignment: " + ((Object) C7655m7.m32389b(i3)));
            }
        }
        return i2 | i4;
    }

    /* renamed from: Z */
    public static final InterfaceC11202h11 m31665Z(InterfaceC11202h11 interfaceC11202h11, boolean z, InterfaceC13004s31 interfaceC13004s31, boolean z2, C12720qJ1 c12720qJ1, Function1 function1) {
        return interfaceC11202h11.then(new C11454ic2(z, interfaceC13004s31, z2, c12720qJ1, function1));
    }

    /* renamed from: a */
    public static final void m31666a(final InterfaceC11202h11 interfaceC11202h11, final InterfaceC0573Ih interfaceC0573Ih, final InterfaceC0719Kh interfaceC0719Kh, InterfaceC7718n7 interfaceC7718n7, int i, int i2, final C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, final int i3) {
        int i4;
        final InterfaceC7718n7 interfaceC7718n72;
        final int i5;
        final int i6;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1303174015);
        if ((i3 & 6) == 0) {
            i4 = i3 | (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2);
        } else {
            i4 = i3;
        }
        int i7 = i4 | 224256;
        if (c6548fC.m29327O(i7 & 1, (599187 & i7) != 599186)) {
            C0184Cn c0184Cn = C14046yV0.f61200k;
            m31668b(interfaceC11202h11, interfaceC0573Ih, interfaceC0719Kh, C8652Aa0.f298h, c8352wB, c6548fC, (i7 & 14) | 14380464);
            i5 = Integer.MAX_VALUE;
            i6 = Integer.MAX_VALUE;
            interfaceC7718n72 = c0184Cn;
        } else {
            c6548fC.m29330R();
            interfaceC7718n72 = interfaceC7718n7;
            i5 = i;
            i6 = i2;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: ta0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC11621je0.m31666a(InterfaceC11202h11.this, interfaceC0573Ih, interfaceC0719Kh, interfaceC7718n72, i5, i6, c8352wB, (InterfaceC1537XB) obj, Cg2.m1345r0(i3 | 1));
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        if (r14 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:12:0x002b, B:13:0x00a5, B:15:0x00ad, B:17:0x00be, B:19:0x00ca, B:21:0x00cd, B:24:0x00d0, B:28:0x00d4, B:32:0x0041, B:34:0x0064, B:36:0x0068, B:40:0x0088, B:45:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m31667a0(p000.InterfaceC7978ql r11, p000.B72 r12, p000.C9279Lp1 r13, p000.AbstractC7556km r14) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11621je0.m31667a0(ql, B72, Lp1, km):java.lang.Object");
    }

    /* renamed from: b */
    public static final void m31668b(InterfaceC11202h11 interfaceC11202h11, InterfaceC0573Ih interfaceC0573Ih, InterfaceC0719Kh interfaceC0719Kh, C8652Aa0 c8652Aa0, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        Z81 z81;
        C0184Cn c0184Cn = C14046yV0.f61200k;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1956591841);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC0573Ih) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29349f(interfaceC0719Kh) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29349f(c0184Cn) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29345d(Integer.MAX_VALUE) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29345d(Integer.MAX_VALUE) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((12582912 & i) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (c6548fC.m29327O(i3 & 1, (i3 & 4793491) != 4793490)) {
            Object m29325L = c6548fC.m29325L();
            Z81 z812 = C1472WB.f16785a;
            if (m29325L == z812) {
                c8652Aa0.getClass();
                EnumC13568va0 enumC13568va0 = EnumC13568va0.f59154a;
                m29325L = new C13894xa0();
                c6548fC.m29358j0(m29325L);
            }
            C13894xa0 c13894xa0 = (C13894xa0) m29325L;
            int i4 = i3 >> 3;
            boolean m29349f = ((((i4 & 14) ^ 6) > 4 && c6548fC.m29349f(interfaceC0573Ih)) || (i4 & 6) == 4) | ((((i4 & 112) ^ 48) > 32 && c6548fC.m29349f(interfaceC0719Kh)) || (i4 & 48) == 32) | ((((i4 & 896) ^ 384) > 256 && c6548fC.m29349f(c0184Cn)) || (i4 & 384) == 256) | ((((i4 & 7168) ^ 3072) > 2048 && c6548fC.m29345d(Integer.MAX_VALUE)) || (i4 & 3072) == 2048) | ((((57344 & i4) ^ 24576) > 16384 && c6548fC.m29345d(Integer.MAX_VALUE)) || (i4 & 24576) == 16384) | c6548fC.m29349f(c13894xa0);
            Object m29325L2 = c6548fC.m29325L();
            if (m29349f || m29325L2 == z812) {
                z81 = z812;
                C14218za0 c14218za0 = new C14218za0(interfaceC0573Ih, interfaceC0719Kh, interfaceC0573Ih.mo3274d(), new C8427xH(c0184Cn), interfaceC0719Kh.mo3274d(), c13894xa0);
                c6548fC.m29358j0(c14218za0);
                m29325L2 = c14218za0;
            } else {
                z81 = z812;
            }
            C14218za0 c14218za02 = (C14218za0) m29325L2;
            boolean z = ((i3 & 29360128) == 8388608) | ((i3 & 458752) == 131072);
            Object m29325L3 = c6548fC.m29325L();
            Object obj = m29325L3;
            if (z || m29325L3 == z81) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C8352wB(new C13405ua0(c8352wB), true, -1192950673));
                c8652Aa0.getClass();
                EnumC13568va0 enumC13568va02 = EnumC13568va0.f59154a;
                c6548fC.m29358j0(arrayList);
                obj = arrayList;
            }
            C8352wB c8352wB2 = new C8352wB(new C7711n0((List) obj, 7), true, 1271844412);
            boolean m29349f2 = c6548fC.m29349f(c14218za02);
            Object m29325L4 = c6548fC.m29325L();
            if (m29349f2 || m29325L4 == z81) {
                m29325L4 = new H21(c14218za02);
                c6548fC.m29358j0(m29325L4);
            }
            InterfaceC12255nX0 interfaceC12255nX0 = (InterfaceC12255nX0) m29325L4;
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC12255nX0, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            c8352wB2.invoke(c6548fC, 0);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8085sB(interfaceC11202h11, interfaceC0573Ih, interfaceC0719Kh, c8652Aa0, c8352wB, i);
        }
    }

    /* renamed from: b0 */
    public static final void m31669b0(int i, String str) {
        AbstractC10379bz0.m10865q(str, "counterName");
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0572Ig.m3621A(i, AbstractC13263th0.m34705Z(str));
            return;
        }
        String m34705Z = AbstractC13263th0.m34705Z(str);
        try {
            if (AbstractC13263th0.f57929o == null) {
                AbstractC13263th0.f57929o = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            Method method = AbstractC13263th0.f57929o;
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            method.invoke(null, Long.valueOf(AbstractC13263th0.f57925k), m34705Z, Integer.valueOf(i));
        } catch (Exception e) {
            AbstractC13263th0.m34683C("traceCounter", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0040 -> B:10:0x0043). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m31670c(p000.InterfaceC7978ql r7, p000.AbstractC7556km r8) {
        /*
            boolean r0 = r8 instanceof p000.C13221tP1
            if (r0 == 0) goto L13
            r0 = r8
            tP1 r0 = (p000.C13221tP1) r0
            int r1 = r0.f57686h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57686h = r1
            goto L18
        L13:
            tP1 r0 = new tP1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f57685g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f57686h
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            ql r7 = r0.f57684f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L43
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
        L34:
            Np1 r8 = p000.EnumC9387Np1.f10456b
            r0.f57684f = r7
            r0.f57686h = r3
            X32 r7 = (p000.X32) r7
            java.lang.Object r8 = r7.m8119c(r8, r0)
            if (r8 != r1) goto L43
            return r1
        L43:
            Lp1 r8 = (p000.C9279Lp1) r8
            java.lang.Object r2 = r8.f8964a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        L4f:
            if (r5 >= r4) goto L61
            java.lang.Object r6 = r2.get(r5)
            Up1 r6 = (p000.C9765Up1) r6
            boolean r6 = p000.AbstractC12586pY0.m33278f(r6)
            if (r6 != 0) goto L5e
            goto L34
        L5e:
            int r5 = r5 + 1
            goto L4f
        L61:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11621je0.m31670c(ql, km):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0387, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(r0 != null ? r0.f15685a : null, r2) != false) goto L167;
     */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31671c0(android.widget.RemoteViews r20, p000.C12604pe2 r21, p000.InterfaceC8578zZ r22) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11621je0.m31671c0(android.widget.RemoteViews, pe2, zZ):void");
    }

    /* renamed from: d */
    public static final void m31672d(En2 en2, LayoutNode layoutNode) {
        long mo8551W = ((C8806Cw0) layoutNode.f20651G.f55489d).mo8551W(0L);
        int round = Math.round(Float.intBitsToFloat((int) (mo8551W >> 32)));
        int round2 = Math.round(Float.intBitsToFloat((int) (mo8551W & 4294967295L)));
        en2.layout(round, round2, en2.getMeasuredWidth() + round, en2.getMeasuredHeight() + round2);
    }

    /* renamed from: d0 */
    public static final RemoteViews m31673d0(Context context, int i, KG1 kg1, XI0 xi0, int i2, ComponentName componentName) {
        int i3 = 0;
        C12604pe2 c12604pe2 = new C12604pe2(context, i, context.getResources().getConfiguration().getLayoutDirection() == 1, xi0, -1, false, new AtomicInteger(1), new C9454Ow0(i3, i3, null, 7), new AtomicBoolean(false), 9205357640488583168L, -1, false, null, componentName);
        ArrayList<InterfaceC8578zZ> arrayList = kg1.f6464b;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!(((InterfaceC8578zZ) it.next()) instanceof C0365FZ)) {
                    InterfaceC8578zZ interfaceC8578zZ = (InterfaceC8578zZ) AbstractC8207tz.m34814j1(arrayList);
                    JG1 m7896a = WJ0.m7896a(c12604pe2, interfaceC8578zZ.mo208b(), i2);
                    RemoteViews remoteViews = m7896a.f6997a;
                    m31671c0(remoteViews, C12604pe2.m33389a(c12604pe2.m33390b(m7896a.f6998b, 0), 0, new AtomicInteger(1), null, new AtomicBoolean(false), 0L, null, 32447), interfaceC8578zZ);
                    return remoteViews;
                }
            }
        }
        Object m34795Q0 = AbstractC8207tz.m34795Q0(arrayList);
        AbstractC10379bz0.m10863o(m34795Q0, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
        InterfaceC13885xV1 interfaceC13885xV1 = ((C0365FZ) m34795Q0).f4308d;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        for (InterfaceC8578zZ interfaceC8578zZ2 : arrayList) {
            AbstractC10379bz0.m10863o(interfaceC8578zZ2, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
            long j = ((C0365FZ) interfaceC8578zZ2).f4307c;
            JG1 m7896a2 = WJ0.m7896a(c12604pe2, interfaceC8578zZ2.mo208b(), i2);
            RemoteViews remoteViews2 = m7896a2.f6997a;
            m31671c0(remoteViews2, C12604pe2.m33389a(c12604pe2.m33390b(m7896a2.f6998b, 0), 0, new AtomicInteger(1), null, new AtomicBoolean(false), j, null, 31935), interfaceC8578zZ2);
            arrayList2.add(new Pair(new SizeF(C0625JV.m3802b(j), C0625JV.m3801a(j)), remoteViews2));
        }
        if (interfaceC13885xV1 instanceof C13722wV1) {
            return (RemoteViews) ((Pair) AbstractC8207tz.m34814j1(arrayList2)).f51158b;
        }
        if (!AbstractC10379bz0.m10859k(interfaceC13885xV1, C13559vV1.f59087a)) {
            throw new NoWhenBranchMatchedException();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return C8316ve.f59231a.m35180a(AbstractC10949fW0.m29447t0(arrayList2));
        }
        if (arrayList2.size() != 1 && arrayList2.size() != 2) {
            throw new IllegalArgumentException("unsupported views size");
        }
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add((RemoteViews) ((Pair) it2.next()).f51158b);
        }
        int size = arrayList3.size();
        if (size == 1) {
            return (RemoteViews) arrayList3.get(0);
        }
        if (size == 2) {
            return new RemoteViews((RemoteViews) arrayList3.get(0), (RemoteViews) arrayList3.get(1));
        }
        throw new IllegalArgumentException("There must be between 1 and 2 views.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c6, code lost:
    
        if (r15 == r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099 A[Catch: CancellationException -> 0x0032, TryCatch #0 {CancellationException -> 0x0032, blocks: (B:12:0x002d, B:13:0x00c9, B:15:0x00d1, B:17:0x00e3, B:19:0x00ef, B:21:0x00f2, B:24:0x00f5, B:27:0x00f9, B:35:0x0095, B:37:0x0099, B:38:0x009b, B:40:0x009f, B:42:0x00a3, B:44:0x00a7, B:46:0x00ab, B:48:0x00af, B:49:0x00b4, B:58:0x0053, B:60:0x0061, B:61:0x0066, B:64:0x0064), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f A[Catch: CancellationException -> 0x0032, TryCatch #0 {CancellationException -> 0x0032, blocks: (B:12:0x002d, B:13:0x00c9, B:15:0x00d1, B:17:0x00e3, B:19:0x00ef, B:21:0x00f2, B:24:0x00f5, B:27:0x00f9, B:35:0x0095, B:37:0x0099, B:38:0x009b, B:40:0x009f, B:42:0x00a3, B:44:0x00a7, B:46:0x00ab, B:48:0x00af, B:49:0x00b4, B:58:0x0053, B:60:0x0061, B:61:0x0066, B:64:0x0064), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a3 A[Catch: CancellationException -> 0x0032, TryCatch #0 {CancellationException -> 0x0032, blocks: (B:12:0x002d, B:13:0x00c9, B:15:0x00d1, B:17:0x00e3, B:19:0x00ef, B:21:0x00f2, B:24:0x00f5, B:27:0x00f9, B:35:0x0095, B:37:0x0099, B:38:0x009b, B:40:0x009f, B:42:0x00a3, B:44:0x00a7, B:46:0x00ab, B:48:0x00af, B:49:0x00b4, B:58:0x0053, B:60:0x0061, B:61:0x0066, B:64:0x0064), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ql] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m31674e(p000.InterfaceC7978ql r11, p000.B72 r12, p000.C9279Lp1 r13, int r14, p000.AbstractC7556km r15) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11621je0.m31674e(ql, B72, Lp1, int, km):java.lang.Object");
    }

    /* renamed from: e0 */
    public static List m31675e0(ReadableArray readableArray) {
        String m28822a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            if (readableArray.getType(i) != ReadableType.String) {
                throw new DnsOptimizerOperationException("DNS_OPTIMIZER_INVALID_SERVER_ADDRESS", "Every DNS server must be a unicast literal IP address.");
            }
            String m28822a2 = AbstractC6436dV.m28822a(readableArray.getString(i));
            if (m28822a2 != null && (m28822a = AbstractC6436dV.m28822a(m28822a2)) != null) {
                try {
                    byte[] address = InetAddress.getByName(m28822a).getAddress();
                    boolean z = true;
                    if (address.length == 4) {
                        int i2 = address[0] & 255;
                        boolean z2 = i2 == 0 && address[1] == 0 && address[2] == 0 && address[3] == 0;
                        if (i2 != 255 || (address[1] & 255) != 255 || (address[2] & 255) != 255 || (address[3] & 255) != 255) {
                            z = false;
                        }
                        if (!z2 && !z && i2 < 224) {
                        }
                    } else {
                        boolean z3 = true;
                        for (byte b : address) {
                            z3 &= b == 0;
                        }
                        if (!z3 && (address[0] & 255) != 255) {
                        }
                    }
                    linkedHashSet.add(m28822a2);
                } catch (Exception unused) {
                }
            }
            throw new DnsOptimizerOperationException("DNS_OPTIMIZER_INVALID_SERVER_ADDRESS", "Every DNS server must be a unicast literal IP address.");
        }
        if (linkedHashSet.isEmpty()) {
            throw new DnsOptimizerOperationException("DNS_OPTIMIZER_EMPTY_SERVER_LIST", "At least one DNS server is required.");
        }
        if (linkedHashSet.size() <= 32) {
            return AbstractC8207tz.m34825u1(linkedHashSet);
        }
        throw new DnsOptimizerOperationException("DNS_OPTIMIZER_TOO_MANY_SERVERS", "A benchmark round accepts at most 32 unique DNS servers.");
    }

    /* renamed from: f */
    public static final float m31676f(float f, float f2) {
        float f3;
        if (f < Math.abs(f2)) {
            f3 = 1 + ((float) Math.pow((f / Math.abs(f2)) - r0, 3));
        } else {
            f3 = 1.0f;
        }
        float f4 = (f2 * f3) + f;
        return f4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : f4;
    }

    /* renamed from: f0 */
    public static void m31677f0(int i, C1671ZD c1671zd, C7662mE c7662mE) {
        boolean z;
        C1150RD c1150rd;
        C1150RD c1150rd2;
        C1150RD c1150rd3;
        C1150RD c1150rd4;
        if (c7662mE.f52262n) {
            return;
        }
        if (!(c7662mE instanceof C7725nE) && c7662mE.m32440z() && m31683j(c7662mE)) {
            C7725nE.m32652V(c7662mE, c1671zd, new C1574Xm());
        }
        C1150RD mo8000i = c7662mE.mo8000i(3);
        C1150RD mo8000i2 = c7662mE.mo8000i(5);
        int m6272d = mo8000i.m6272d();
        int m6272d2 = mo8000i2.m6272d();
        HashSet hashSet = mo8000i.f12947a;
        if (hashSet != null && mo8000i.f12949c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C1150RD c1150rd5 = (C1150RD) it.next();
                C7662mE c7662mE2 = c1150rd5.f12950d;
                int i2 = i + 1;
                boolean m31683j = m31683j(c7662mE2);
                C1150RD c1150rd6 = c7662mE2.f52219J;
                C1150RD c1150rd7 = c7662mE2.f52221L;
                if (c7662mE2.m32440z() && m31683j) {
                    C7725nE.m32652V(c7662mE2, c1671zd, new C1574Xm());
                }
                boolean z2 = (c1150rd5 == c1150rd6 && (c1150rd4 = c1150rd7.f12952f) != null && c1150rd4.f12949c) || (c1150rd5 == c1150rd7 && (c1150rd3 = c1150rd6.f12952f) != null && c1150rd3.f12949c);
                int i3 = c7662mE2.f52267p0[1];
                if (i3 != 3 || m31683j) {
                    if (!c7662mE2.m32440z()) {
                        if (c1150rd5 == c1150rd6 && c1150rd7.f12952f == null) {
                            int m6273e = c1150rd6.m6273e() + m6272d;
                            c7662mE2.m32414K(m6273e, c7662mE2.m32427k() + m6273e);
                            m31677f0(i2, c1671zd, c7662mE2);
                        } else if (c1150rd5 == c1150rd7 && c1150rd6.f12952f == null) {
                            int m6273e2 = m6272d - c1150rd7.m6273e();
                            c7662mE2.m32414K(m6273e2 - c7662mE2.m32427k(), m6273e2);
                            m31677f0(i2, c1671zd, c7662mE2);
                        } else if (z2 && !c7662mE2.m32439y()) {
                            m31662W(i2, c1671zd, c7662mE2);
                        }
                    }
                } else if (i3 == 3 && c7662mE2.f52276y >= 0 && c7662mE2.f52275x >= 0 && (c7662mE2.f52249g0 == 8 || (c7662mE2.f52270s == 0 && c7662mE2.f52232W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT))) {
                    if (!c7662mE2.m32439y() && !c7662mE2.f52215F && z2 && !c7662mE2.m32439y()) {
                        m31663X(i2, c7662mE, c1671zd, c7662mE2);
                    }
                }
            }
        }
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (c7662mE instanceof C9858Wi0) {
            return;
        }
        HashSet hashSet2 = mo8000i2.f12947a;
        if (hashSet2 != null && mo8000i2.f12949c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C1150RD c1150rd8 = (C1150RD) it2.next();
                C7662mE c7662mE3 = c1150rd8.f12950d;
                int i4 = i + 1;
                boolean m31683j2 = m31683j(c7662mE3);
                C1150RD c1150rd9 = c7662mE3.f52219J;
                C1150RD c1150rd10 = c7662mE3.f52221L;
                if (c7662mE3.m32440z() && m31683j2) {
                    C7725nE.m32652V(c7662mE3, c1671zd, new C1574Xm());
                }
                boolean z4 = (c1150rd8 == c1150rd9 && (c1150rd2 = c1150rd10.f12952f) != null && c1150rd2.f12949c) || (c1150rd8 == c1150rd10 && (c1150rd = c1150rd9.f12952f) != null && c1150rd.f12949c);
                int i5 = c7662mE3.f52267p0[1];
                if (i5 != 3 || m31683j2) {
                    if (!c7662mE3.m32440z()) {
                        if (c1150rd8 == c1150rd9 && c1150rd10.f12952f == null) {
                            int m6273e3 = c1150rd9.m6273e() + m6272d2;
                            c7662mE3.m32414K(m6273e3, c7662mE3.m32427k() + m6273e3);
                            m31677f0(i4, c1671zd, c7662mE3);
                        } else if (c1150rd8 == c1150rd10 && c1150rd9.f12952f == null) {
                            int m6273e4 = m6272d2 - c1150rd10.m6273e();
                            c7662mE3.m32414K(m6273e4 - c7662mE3.m32427k(), m6273e4);
                            m31677f0(i4, c1671zd, c7662mE3);
                        } else if (z4 && !c7662mE3.m32439y()) {
                            m31662W(i4, c1671zd, c7662mE3);
                        }
                    }
                } else if (i5 == 3 && c7662mE3.f52276y >= 0 && c7662mE3.f52275x >= 0 && (c7662mE3.f52249g0 == 8 || (c7662mE3.f52270s == 0 && c7662mE3.f52232W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT))) {
                    if (!c7662mE3.m32439y() && !c7662mE3.f52215F && z4 && !c7662mE3.m32439y()) {
                        m31663X(i4, c7662mE, c1671zd, c7662mE3);
                    }
                }
            }
        }
        C1150RD mo8000i3 = c7662mE.mo8000i(6);
        if (mo8000i3.f12947a != null && mo8000i3.f12949c) {
            int m6272d3 = mo8000i3.m6272d();
            Iterator it3 = mo8000i3.f12947a.iterator();
            while (it3.hasNext()) {
                C1150RD c1150rd11 = (C1150RD) it3.next();
                C7662mE c7662mE4 = c1150rd11.f12950d;
                int i6 = i + 1;
                boolean m31683j3 = m31683j(c7662mE4);
                C1150RD c1150rd12 = c7662mE4.f52222M;
                if (c7662mE4.m32440z() && m31683j3) {
                    C7725nE.m32652V(c7662mE4, c1671zd, new C1574Xm());
                }
                if (c7662mE4.f52267p0[z3 ? 1 : 0] != 3 || m31683j3) {
                    if (!c7662mE4.m32440z()) {
                        if (c1150rd11 == c1150rd12) {
                            int m6273e5 = c1150rd11.m6273e() + m6272d3;
                            if (c7662mE4.f52214E) {
                                int i7 = m6273e5 - c7662mE4.f52237a0;
                                int i8 = c7662mE4.f52231V + i7;
                                c7662mE4.f52235Z = i7;
                                c7662mE4.f52219J.m6280l(i7);
                                c7662mE4.f52221L.m6280l(i8);
                                c1150rd12.m6280l(m6273e5);
                                z = z3 ? 1 : 0;
                                c7662mE4.f52258l = z;
                            } else {
                                z = z3 ? 1 : 0;
                            }
                            m31677f0(i6, c1671zd, c7662mE4);
                            z3 = z;
                        }
                    }
                }
                z = z3 ? 1 : 0;
                z3 = z;
            }
        }
        c7662mE.f52262n = z3;
    }

    /* renamed from: g */
    public static final Executor m31678g(AbstractC0685KG abstractC0685KG) {
        Executor mo3539k0;
        T20 t20 = abstractC0685KG instanceof T20 ? (T20) abstractC0685KG : null;
        return (t20 == null || (mo3539k0 = t20.mo3539k0()) == null) ? new ExecutorC0431GU(abstractC0685KG) : mo3539k0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m31679g0(p000.C12732qP1 r5, p000.PR1 r6, p000.AbstractC0017AF r7) {
        /*
            boolean r0 = r7 instanceof p000.C9575Rb2
            if (r0 == 0) goto L13
            r0 = r7
            Rb2 r0 = (p000.C9575Rb2) r0
            int r1 = r0.f13234h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13234h = r1
            goto L18
        L13:
            Rb2 r0 = new Rb2
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f13233g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f13234h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            PR1 r6 = r0.f13232f
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: androidx.glance.session.TimeoutCancellationException -> L2a
            return r7
        L2a:
            r5 = move-exception
            goto L48
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            p000.AbstractC13426uh0.m34954S(r7)
            r0.f13232f = r6     // Catch: androidx.glance.session.TimeoutCancellationException -> L2a
            r0.f13234h = r4     // Catch: androidx.glance.session.TimeoutCancellationException -> L2a
            Qb2 r7 = new Qb2     // Catch: androidx.glance.session.TimeoutCancellationException -> L2a
            r7.<init>(r6, r5, r3)     // Catch: androidx.glance.session.TimeoutCancellationException -> L2a
            java.lang.Object r5 = p000.AbstractC1676ZI.m8934m(r7, r0)     // Catch: androidx.glance.session.TimeoutCancellationException -> L2a
            if (r5 != r1) goto L47
            return r1
        L47:
            return r5
        L48:
            int r7 = r5.f21151b
            int r6 = r6.hashCode()
            if (r7 != r6) goto L51
            return r3
        L51:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11621je0.m31679g0(qP1, PR1, AF):java.lang.Object");
    }

    /* renamed from: h */
    public static final Object m31680h(InterfaceC9981Yp1 interfaceC9981Yp1, C11437iV1 c11437iV1, B72 b72, InterfaceC8489yF interfaceC8489yF) {
        Z32 z32 = (Z32) interfaceC9981Yp1;
        z32.getClass();
        Object m7255n = U51.m7255n(interfaceC9981Yp1, new C13384uP1(new C0473H9(IK1.m3494s0(z32).f20646B), c11437iV1, b72, null), interfaceC8489yF);
        return m7255n == EnumC1281TG.f14601a ? m7255n : Ti2.f14964a;
    }

    /* renamed from: h0 */
    public static Og2 m31681h0(Og2 og2) {
        if (!(og2 instanceof C8964Fu0)) {
            return new C0321Eu(og2, 0);
        }
        C8964Fu0 c8964Fu0 = (C8964Fu0) og2;
        Eg2[] eg2Arr = c8964Fu0.f4617b;
        Ig2[] ig2Arr = c8964Fu0.f4618c;
        AbstractC10379bz0.m10865q(ig2Arr, "<this>");
        AbstractC10379bz0.m10865q(eg2Arr, C5266r2.f37146d);
        int min = Math.min(ig2Arr.length, eg2Arr.length);
        ArrayList arrayList = new ArrayList(min);
        for (int i = 0; i < min; i++) {
            arrayList.add(new Pair(ig2Arr[i], eg2Arr[i]));
        }
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList2.add(m31689q((Ig2) pair.f51157a, (Eg2) pair.f51158b));
        }
        return new C8964Fu0(eg2Arr, (Ig2[]) arrayList2.toArray(new Ig2[0]), true);
    }

    /* renamed from: i */
    public static final void m31682i(String str) {
        AbstractC10379bz0.m10865q(str, "sectionName");
        AbstractC13263th0.m34717h(str);
    }

    /* renamed from: j */
    public static boolean m31683j(C7662mE c7662mE) {
        int[] iArr = c7662mE.f52267p0;
        int i = iArr[0];
        int i2 = iArr[1];
        C7662mE c7662mE2 = c7662mE.f52229T;
        C7725nE c7725nE = c7662mE2 != null ? (C7725nE) c7662mE2 : null;
        if (c7725nE != null) {
            int i3 = c7725nE.f52267p0[0];
        }
        if (c7725nE != null) {
            int i4 = c7725nE.f52267p0[1];
        }
        boolean z = i == 1 || c7662mE.mo7993A() || i == 2 || (i == 3 && c7662mE.f52269r == 0 && c7662mE.f52232W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && c7662mE.m32434t(0)) || (i == 3 && c7662mE.f52269r == 1 && c7662mE.m32435u(0, c7662mE.m32431q()));
        boolean z2 = i2 == 1 || c7662mE.mo7994B() || i2 == 2 || (i2 == 3 && c7662mE.f52270s == 0 && c7662mE.f52232W == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && c7662mE.m32434t(1)) || (i2 == 3 && c7662mE.f52270s == 1 && c7662mE.m32435u(1, c7662mE.m32427k()));
        return (c7662mE.f52232W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (z || z2)) || (z && z2);
    }

    /* renamed from: k */
    public static final void m31684k(int i) {
        if (i < 1) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Expected positive parallelism level, but got ").toString());
        }
    }

    /* renamed from: l */
    public static final void m31685l(List list) {
        List<InterfaceC8578zZ> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        for (InterfaceC8578zZ interfaceC8578zZ : list2) {
        }
    }

    /* renamed from: m */
    public static final V31 m31686m(InterfaceC13999y90 interfaceC13999y90, Object obj, InterfaceC0481HG interfaceC0481HG, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        if ((i2 & 2) != 0) {
            interfaceC0481HG = C12505p00.f54523a;
        }
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        boolean m29353h = c6548fC.m29353h(interfaceC0481HG) | c6548fC.m29353h(interfaceC13999y90);
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29353h || m29325L == z81) {
            m29325L = new C11278hX1(interfaceC0481HG, interfaceC13999y90, null);
            c6548fC.m29358j0(m29325L);
        }
        Function2 function2 = (Function2) m29325L;
        Object m29325L2 = c6548fC.m29325L();
        if (m29325L2 == z81) {
            m29325L2 = m31648I(obj);
            c6548fC.m29358j0(m29325L2);
        }
        V31 v31 = (V31) m29325L2;
        boolean m29353h2 = c6548fC.m29353h(function2);
        Object m29325L3 = c6548fC.m29325L();
        if (m29353h2 || m29325L3 == z81) {
            m29325L3 = new C10789eX1(function2, v31, null);
            c6548fC.m29358j0(m29325L3);
        }
        AbstractC9028Gz0.m2884i(interfaceC13999y90, interfaceC0481HG, (Function2) m29325L3, c6548fC);
        return v31;
    }

    /* renamed from: n */
    public static final V31 m31687n(InterfaceC10711e02 interfaceC10711e02, InterfaceC1537XB interfaceC1537XB) {
        return m31686m(interfaceC10711e02, interfaceC10711e02.getValue(), C12505p00.f54523a, interfaceC1537XB, 0, 0);
    }

    /* renamed from: p */
    public static V31 m31688p() {
        return new C9433Ol1(Ti2.f14964a, Y81.f18282g);
    }

    /* renamed from: q */
    public static final Ig2 m31689q(Ig2 ig2, Eg2 eg2) {
        if (eg2 == null || ig2.mo3230a() == Rl2.f13333c) {
            return ig2;
        }
        if (eg2.mo1944s() != ig2.mo3230a()) {
            C0257Du c0257Du = new C0257Du(ig2);
            C10651dg2.f43522b.getClass();
            return new IZ1(new C0060Au(ig2, c0257Du, false, C10651dg2.f43523c));
        }
        if (!ig2.mo3232c()) {
            return new IZ1(ig2.mo3231b());
        }
        C12572pR0 c12572pR0 = C14038yR0.f61140e;
        AbstractC10379bz0.m10864p(c12572pR0, "NO_LOCKS");
        return new IZ1(new RM0(c12572pR0, new C6733i2(ig2, 5)));
    }

    /* renamed from: s */
    public static final X31 m31690s() {
        C12555pI1 c12555pI1 = AbstractC10462cX1.f22581b;
        X31 x31 = (X31) c12555pI1.get();
        if (x31 != null) {
            return x31;
        }
        X31 x312 = new X31(new C6480eC[0]);
        c12555pI1.m33205q(x312);
        return x312;
    }

    /* renamed from: t */
    public static final C8024rR m31691t(InterfaceC13254te0 interfaceC13254te0) {
        C12555pI1 c12555pI1 = AbstractC10462cX1.f22580a;
        return new C8024rR(interfaceC13254te0, null);
    }

    /* renamed from: u */
    public static final C8024rR m31692u(InterfaceC13254te0 interfaceC13254te0, InterfaceC10299bX1 interfaceC10299bX1) {
        C12555pI1 c12555pI1 = AbstractC10462cX1.f22580a;
        return new C8024rR(interfaceC13254te0, interfaceC10299bX1);
    }

    /* renamed from: v */
    public static final C0621JR m31693v(EnumC9559Qu1 enumC9559Qu1) {
        switch (enumC9559Qu1 == null ? -1 : AbstractC9829Vu1.f16570b[enumC9559Qu1.ordinal()]) {
            case 1:
                C0621JR c0621jr = AbstractC0696KR.f7909d;
                AbstractC10379bz0.m10864p(c0621jr, "INTERNAL");
                return c0621jr;
            case 2:
                C0621JR c0621jr2 = AbstractC0696KR.f7906a;
                AbstractC10379bz0.m10864p(c0621jr2, "PRIVATE");
                return c0621jr2;
            case 3:
                C0621JR c0621jr3 = AbstractC0696KR.f7907b;
                AbstractC10379bz0.m10864p(c0621jr3, "PRIVATE_TO_THIS");
                return c0621jr3;
            case 4:
                C0621JR c0621jr4 = AbstractC0696KR.f7908c;
                AbstractC10379bz0.m10864p(c0621jr4, "PROTECTED");
                return c0621jr4;
            case 5:
                C0621JR c0621jr5 = AbstractC0696KR.f7910e;
                AbstractC10379bz0.m10864p(c0621jr5, "PUBLIC");
                return c0621jr5;
            case 6:
                C0621JR c0621jr6 = AbstractC0696KR.f7911f;
                AbstractC10379bz0.m10864p(c0621jr6, "LOCAL");
                return c0621jr6;
            default:
                C0621JR c0621jr7 = AbstractC0696KR.f7906a;
                AbstractC10379bz0.m10864p(c0621jr7, "PRIVATE");
                return c0621jr7;
        }
    }

    /* renamed from: w */
    public static boolean m31694w(InterfaceC7564kt interfaceC7564kt, InterfaceC7564kt interfaceC7564kt2) {
        AbstractC10379bz0.m10865q(interfaceC7564kt, "superDescriptor");
        AbstractC10379bz0.m10865q(interfaceC7564kt2, "subDescriptor");
        if (!(interfaceC7564kt2 instanceof C12369oA0) || !(interfaceC7564kt instanceof InterfaceC9850We0)) {
            return false;
        }
        C12369oA0 c12369oA0 = (C12369oA0) interfaceC7564kt2;
        c12369oA0.mo1413z().size();
        InterfaceC9850We0 interfaceC9850We0 = (InterfaceC9850We0) interfaceC7564kt;
        interfaceC9850We0.mo1413z().size();
        List mo1413z = c12369oA0.mo191a().mo1413z();
        AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
        List mo1413z2 = interfaceC9850We0.mo191a().mo1413z();
        AbstractC10379bz0.m10864p(mo1413z2, "getValueParameters(...)");
        Iterator it = AbstractC8207tz.m34782A1(mo1413z, mo1413z2).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Ml2 ml2 = (Ml2) pair.f51157a;
            Ml2 ml22 = (Ml2) pair.f51158b;
            AbstractC10379bz0.m10862n(ml2);
            boolean z = m31644E((InterfaceC9850We0) interfaceC7564kt2, ml2) instanceof JD0;
            AbstractC10379bz0.m10862n(ml22);
            if (z != (m31644E(interfaceC9850We0, ml22) instanceof JD0)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    public static String m31695x(int i) {
        if (i == 1) {
            return "topError";
        }
        if (i == 2) {
            return SvgLoadEvent.EVENT_NAME;
        }
        if (i == 3) {
            return "topLoadEnd";
        }
        if (i == 4) {
            return "topLoadStart";
        }
        if (i == 5) {
            return "topProgress";
        }
        throw new IllegalStateException(("Invalid image event: " + i).toString());
    }

    /* renamed from: y */
    public static final AbstractC11967lk2 m31696y(KU1 ku1, KU1 ku12) {
        AbstractC10379bz0.m10865q(ku1, "lowerBound");
        AbstractC10379bz0.m10865q(ku12, "upperBound");
        return ku1.equals(ku12) ? ku1 : new Y80(ku1, ku12);
    }

    /* renamed from: z */
    public static final AbstractC0685KG m31697z(Executor executor) {
        AbstractC0685KG abstractC0685KG;
        ExecutorC0431GU executorC0431GU = executor instanceof ExecutorC0431GU ? (ExecutorC0431GU) executor : null;
        return (executorC0431GU == null || (abstractC0685KG = executorC0431GU.f5023a) == null) ? new U20(executor) : abstractC0685KG;
    }

    /* renamed from: o */
    public abstract void mo1464o(C8351wA c8351wA, Set set);

    /* renamed from: r */
    public abstract int mo1465r(C8351wA c8351wA);
}

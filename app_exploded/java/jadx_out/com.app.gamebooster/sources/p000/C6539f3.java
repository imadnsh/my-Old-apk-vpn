package p000;

import android.content.Context;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.p003ui.node.LayoutNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function1;

/* renamed from: f3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6539f3 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f44603i;

    /* renamed from: j */
    public final /* synthetic */ Object f44604j;

    /* renamed from: k */
    public final /* synthetic */ Object f44605k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6539f3(int i, Object obj, Object obj2) {
        super(0);
        this.f44603i = i;
        this.f44604j = obj;
        this.f44605k = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [g11] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [X31] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [X31] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        DP0 dp0;
        boolean dispatchKeyEvent;
        boolean dispatchGenericMotionEvent;
        QP1 qp1;
        LayoutNode layoutNode;
        C11403iE1 c11403iE1;
        switch (this.f44603i) {
            case 0:
                FP0 fp0 = (FP0) this.f44604j;
                AccessibilityManager accessibilityManager = (AccessibilityManager) this.f44605k;
                fp0.getClass();
                accessibilityManager.removeAccessibilityStateChangeListener(fp0);
                EP0 ep0 = fp0.f4208b;
                if (ep0 != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(ep0);
                }
                if (Build.VERSION.SDK_INT >= 33 && (dp0 = fp0.f4209c) != null) {
                    CP0.m1178b(accessibilityManager, AbstractC1675ZH.m8879e(dp0));
                }
                return Ti2.f14964a;
            case 1:
                dispatchKeyEvent = super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.f44605k);
                return Boolean.valueOf(dispatchKeyEvent);
            case 2:
                dispatchGenericMotionEvent = super/*android.view.View*/.dispatchGenericMotionEvent((MotionEvent) this.f44605k);
                return Boolean.valueOf(dispatchGenericMotionEvent);
            case 3:
                ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C8 = (ViewOnAttachStateChangeListenerC0141C8) this.f44605k;
                EN1 en1 = (EN1) this.f44604j;
                C12728qN1 c12728qN1 = en1.f3323e;
                C12728qN1 c12728qN12 = en1.f3324f;
                Float f = en1.f3321c;
                Float f2 = en1.f3322d;
                float floatValue = (c12728qN1 == null || f == null) ? 0.0f : ((Number) c12728qN1.f55497a.invoke()).floatValue() - f.floatValue();
                float floatValue2 = (c12728qN12 == null || f2 == null) ? 0.0f : ((Number) c12728qN12.f55497a.invoke()).floatValue() - f2.floatValue();
                if (floatValue != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || floatValue2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    int m1015A = viewOnAttachStateChangeListenerC0141C8.m1015A(en1.f3319a);
                    SP1 sp1 = (SP1) viewOnAttachStateChangeListenerC0141C8.m1036s().m35548b(viewOnAttachStateChangeListenerC0141C8.f1636l);
                    if (sp1 != null) {
                        try {
                            C1592Y2 c1592y2 = viewOnAttachStateChangeListenerC0141C8.f1638n;
                            if (c1592y2 != null) {
                                c1592y2.m8369l(viewOnAttachStateChangeListenerC0141C8.m1028k(sp1));
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    SP1 sp12 = (SP1) viewOnAttachStateChangeListenerC0141C8.m1036s().m35548b(viewOnAttachStateChangeListenerC0141C8.f1637m);
                    if (sp12 != null) {
                        try {
                            C1592Y2 c1592y22 = viewOnAttachStateChangeListenerC0141C8.f1639o;
                            if (c1592y22 != null) {
                                c1592y22.m8369l(viewOnAttachStateChangeListenerC0141C8.m1028k(sp12));
                            }
                        } catch (IllegalStateException unused2) {
                        }
                    }
                    viewOnAttachStateChangeListenerC0141C8.f1628d.invalidate();
                    SP1 sp13 = (SP1) viewOnAttachStateChangeListenerC0141C8.m1036s().m35548b(m1015A);
                    if (sp13 != null && (qp1 = sp13.f13869a) != null && (layoutNode = qp1.f12458c) != null) {
                        if (c12728qN1 != null) {
                            viewOnAttachStateChangeListenerC0141C8.f1641q.m33137i(m1015A, c12728qN1);
                        }
                        if (c12728qN12 != null) {
                            viewOnAttachStateChangeListenerC0141C8.f1642r.m33137i(m1015A, c12728qN12);
                        }
                        viewOnAttachStateChangeListenerC0141C8.m1039w(layoutNode);
                    }
                }
                if (c12728qN1 != null) {
                    en1.f3321c = (Float) c12728qN1.f55497a.invoke();
                }
                if (c12728qN12 != null) {
                    en1.f3322d = (Float) c12728qN12.f55497a.invoke();
                }
                return Ti2.f14964a;
            case 4:
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) this.f44604j;
                if (interfaceC13254te0 != null && (c11403iE1 = (C11403iE1) interfaceC13254te0.invoke()) != null) {
                    return c11403iE1;
                }
                AbstractC11715k91 abstractC11715k91 = (AbstractC11715k91) this.f44605k;
                if (!abstractC11715k91.mo8553k()) {
                    abstractC11715k91 = null;
                }
                if (abstractC11715k91 != null) {
                    return Uv2.m7504g(0L, H02.m2931c0(abstractC11715k91.f44411c));
                }
                return null;
            case 5:
                ((C0584Is) this.f44604j).f6660c.invoke((C0659Js) this.f44605k);
                return Ti2.f14964a;
            case 6:
                AbstractC7457jE abstractC7457jE = ((AbstractC1405VD) this.f44604j).f16128a;
                C1278TD c1278td = (C1278TD) this.f44605k;
                abstractC7457jE.getClass();
                synchronized (abstractC7457jE.f49884c) {
                    if (((LinkedHashSet) abstractC7457jE.f49886e).remove(c1278td) && ((LinkedHashSet) abstractC7457jE.f49886e).isEmpty()) {
                        abstractC7457jE.mo31456j();
                    }
                }
                return Ti2.f14964a;
            case 7:
                ((YE1) this.f44604j).f18428a = AbstractC10379bz0.m10819B((C11286hb0) this.f44605k, AbstractC10031Zn1.f19595a);
                return Ti2.f14964a;
            case 8:
                ((YE1) this.f44604j).f18428a = ((C11612jb0) this.f44605k).m31629t0();
                return Ti2.f14964a;
            case 9:
                ((C11313hk0) this.f44604j).m30121d((AbstractC11039g11) this.f44605k);
                return Ti2.f14964a;
            case 10:
                AbstractC13263th0.m34687G((InterfaceC1218SG) this.f44604j, null, null, new C9658Sq0((KR1) this.f44605k, null), 3);
                return Ti2.f14964a;
            case 11:
                C7954qN c7954qN = ((LayoutNode) this.f44604j).f20651G;
                YE1 ye1 = (YE1) this.f44605k;
                if ((((AbstractC11039g11) c7954qN.f55492g).getAggregateChildKindSet$ui() & 8) != 0) {
                    for (AbstractC11039g11 abstractC11039g11 = (C13663w52) c7954qN.f55491f; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getParent$ui()) {
                        if ((abstractC11039g11.getKindSet$ui() & 8) != 0) {
                            AbstractC0766LQ abstractC0766LQ = abstractC11039g11;
                            ?? r4 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof OP1) {
                                    OP1 op1 = (OP1) abstractC0766LQ;
                                    if (op1.mo5201t()) {
                                        KP1 kp1 = new KP1();
                                        ye1.f18428a = kp1;
                                        kp1.f7903d = true;
                                    }
                                    if (op1.mo5200q0()) {
                                        ((KP1) ye1.f18428a).f7902c = true;
                                    }
                                    op1.mo643J((YP1) ye1.f18428a);
                                } else if ((abstractC0766LQ.getKindSet$ui() & 8) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b;
                                    int i = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r4 = r4;
                                    while (abstractC11039g112 != null) {
                                        if ((abstractC11039g112.getKindSet$ui() & 8) != 0) {
                                            i++;
                                            r4 = r4;
                                            if (i == 1) {
                                                abstractC0766LQ = abstractC11039g112;
                                            } else {
                                                if (r4 == 0) {
                                                    r4 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r4.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r4.m8107b(abstractC11039g112);
                                            }
                                        }
                                        abstractC11039g112 = abstractC11039g112.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r4 = r4;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r4);
                            }
                        }
                    }
                }
                return Ti2.f14964a;
            case 12:
                Function1 function1 = (Function1) this.f44604j;
                BI1 bi1 = AbstractC11715k91.f50636M;
                function1.invoke(bi1);
                AbstractC11715k91 abstractC11715k912 = (AbstractC11715k91) this.f44605k;
                AS1 as1 = abstractC11715k912.f50644D;
                AS1 as12 = bi1.f957m;
                boolean z = as1 != as12;
                boolean z2 = abstractC11715k912.f50645E;
                boolean z3 = bi1.f958n;
                boolean z4 = z2 != z3;
                if (z || z4) {
                    abstractC11715k912.f50644D = as12;
                    abstractC11715k912.f50645E = z3;
                    if (abstractC11715k912.f50646F && (z4 || (z3 && z))) {
                        abstractC11715k912.f50653o.m9467H();
                    }
                }
                abstractC11715k912.f50646F = true;
                bi1.f964t = bi1.f957m.mo36416createOutlinePq9zytI(bi1.f960p, bi1.f962r, bi1.f961q);
                return Ti2.f14964a;
            case 13:
                Context context = (Context) this.f44604j;
                AbstractC10379bz0.m10864p(context, "applicationContext");
                return Uv2.m7493a0(context, ((C9929Xq1) this.f44605k).f18011a);
            default:
                ((AbstractC7777o0) this.f44604j).removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC14097yn2) this.f44605k);
                return Ti2.f14964a;
        }
    }
}

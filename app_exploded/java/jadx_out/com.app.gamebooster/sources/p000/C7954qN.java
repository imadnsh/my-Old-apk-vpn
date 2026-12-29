package p000;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.compose.p003ui.node.LayoutNode;
import com.facebook.animated.gif.GifImage;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.ironsource.C5126m4;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: qN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7954qN implements InterfaceC0968OW {

    /* renamed from: a */
    public final /* synthetic */ int f55486a = 1;

    /* renamed from: b */
    public final Object f55487b;

    /* renamed from: c */
    public final Object f55488c;

    /* renamed from: d */
    public final Object f55489d;

    /* renamed from: e */
    public Object f55490e;

    /* renamed from: f */
    public final Object f55491f;

    /* renamed from: g */
    public Object f55492g;

    /* renamed from: h */
    public Object f55493h;

    /* renamed from: i */
    public Object f55494i;

    /* renamed from: j */
    public final Object f55495j;

    /* renamed from: k */
    public Object f55496k;

    public C7954qN(LayoutNode layoutNode) {
        this.f55487b = layoutNode;
        C10574d91 c10574d91 = new C10574d91();
        c10574d91.setAggregateChildKindSet$ui(-1);
        this.f55488c = c10574d91;
        C8806Cw0 c8806Cw0 = new C8806Cw0(layoutNode);
        this.f55489d = c8806Cw0;
        this.f55490e = c8806Cw0;
        C13663w52 c13663w52 = c8806Cw0.f2311R;
        this.f55491f = c13663w52;
        this.f55492g = c13663w52;
        this.f55495j = new X31(new InterfaceC11202h11[16]);
    }

    /* renamed from: a */
    public static final void m33522a(C7954qN c7954qN, AbstractC11039g11 abstractC11039g11, AbstractC11715k91 abstractC11715k91) {
        for (AbstractC11039g11 parent$ui = abstractC11039g11.getParent$ui(); parent$ui != null; parent$ui = parent$ui.getParent$ui()) {
            if (parent$ui == ((C10574d91) c7954qN.f55488c)) {
                LayoutNode m9509w = ((LayoutNode) c7954qN.f55487b).m9509w();
                abstractC11715k91.f50655q = m9509w != null ? (C8806Cw0) m9509w.f20651G.f55489d : null;
                c7954qN.f55490e = abstractC11715k91;
                return;
            } else {
                if ((parent$ui.getKindSet$ui() & 2) != 0) {
                    return;
                }
                parent$ui.updateCoordinator$ui(abstractC11715k91);
            }
        }
    }

    /* renamed from: c */
    public static AbstractC11039g11 m33523c(InterfaceC10876f11 interfaceC10876f11, AbstractC11039g11 abstractC11039g11) {
        AbstractC11039g11 abstractC11039g112;
        if (interfaceC10876f11 instanceof AbstractC11854l11) {
            abstractC11039g112 = ((AbstractC11854l11) interfaceC10876f11).create();
            abstractC11039g112.setKindSet$ui(AbstractC12041m91.m32397g(abstractC11039g112));
        } else {
            C0789Ll c0789Ll = new C0789Ll();
            c0789Ll.setKindSet$ui(AbstractC12041m91.m32395e(interfaceC10876f11));
            c0789Ll.f8921a = interfaceC10876f11;
            new HashSet();
            abstractC11039g112 = c0789Ll;
        }
        if (abstractC11039g112.isAttached()) {
            AbstractC13145sw0.m34491b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        abstractC11039g112.setInsertedNodeAwaitingAttachForInvalidation$ui(true);
        AbstractC11039g11 child$ui = abstractC11039g11.getChild$ui();
        if (child$ui != null) {
            child$ui.setParent$ui(abstractC11039g112);
            abstractC11039g112.setChild$ui(child$ui);
        }
        abstractC11039g11.setChild$ui(abstractC11039g112);
        abstractC11039g112.setParent$ui(abstractC11039g11);
        return abstractC11039g112;
    }

    /* renamed from: d */
    public static AbstractC11039g11 m33524d(AbstractC11039g11 abstractC11039g11) {
        if (abstractC11039g11.isAttached()) {
            A31 a31 = AbstractC12041m91.f52157a;
            if (!abstractC11039g11.isAttached()) {
                AbstractC13145sw0.m34491b("autoInvalidateRemovedNode called on unattached node");
            }
            AbstractC12041m91.m32392b(abstractC11039g11, -1, 2);
            abstractC11039g11.runDetachLifecycle$ui();
            abstractC11039g11.markAsDetached$ui();
        }
        AbstractC11039g11 child$ui = abstractC11039g11.getChild$ui();
        AbstractC11039g11 parent$ui = abstractC11039g11.getParent$ui();
        if (child$ui != null) {
            child$ui.setParent$ui(parent$ui);
            abstractC11039g11.setChild$ui(null);
        }
        if (parent$ui != null) {
            parent$ui.setChild$ui(child$ui);
            abstractC11039g11.setParent$ui(null);
        }
        AbstractC10379bz0.m10862n(parent$ui);
        return parent$ui;
    }

    /* renamed from: i */
    public static void m33525i(InterfaceC10876f11 interfaceC10876f11, InterfaceC10876f11 interfaceC10876f112, AbstractC11039g11 abstractC11039g11) {
        if ((interfaceC10876f11 instanceof AbstractC11854l11) && (interfaceC10876f112 instanceof AbstractC11854l11)) {
            AbstractC10379bz0.m10863o(abstractC11039g11, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((AbstractC11854l11) interfaceC10876f112).update(abstractC11039g11);
            if (abstractC11039g11.isAttached()) {
                AbstractC12041m91.m32394d(abstractC11039g11);
                return;
            } else {
                abstractC11039g11.setUpdatedNodeAwaitingAttachForInvalidation$ui(true);
                return;
            }
        }
        if (!(abstractC11039g11 instanceof C0789Ll)) {
            AbstractC13145sw0.m34491b("Unknown Modifier.Node type");
            return;
        }
        C0789Ll c0789Ll = (C0789Ll) abstractC11039g11;
        if (c0789Ll.isAttached()) {
            c0789Ll.m4507s0();
        }
        c0789Ll.f8921a = interfaceC10876f112;
        c0789Ll.setKindSet$ui(AbstractC12041m91.m32395e(interfaceC10876f112));
        if (c0789Ll.isAttached()) {
            c0789Ll.m4506r0(false);
        }
        if (abstractC11039g11.isAttached()) {
            AbstractC12041m91.m32394d(abstractC11039g11);
        } else {
            abstractC11039g11.setUpdatedNodeAwaitingAttachForInvalidation$ui(true);
        }
    }

    @Override // p000.InterfaceC0968OW
    /* renamed from: b */
    public Drawable mo3179b(InterfaceC1458Vy interfaceC1458Vy) {
        GifImage gifImage;
        C0173Cc c0173Cc;
        InterfaceC8528yo interfaceC8528yo;
        C8097sN c8097sN;
        C8112sc c8112sc;
        InterfaceC8593zo interfaceC8593zo;
        InterfaceC8593zo interfaceC8593zo2 = null;
        if (!(interfaceC1458Vy instanceof C1326Ty)) {
            return null;
        }
        C1326Ty c1326Ty = (C1326Ty) interfaceC1458Vy;
        synchronized (c1326Ty) {
            C0173Cc c0173Cc2 = c1326Ty.f15098d;
            gifImage = c0173Cc2 == null ? null : c0173Cc2.f2084a;
        }
        synchronized (c1326Ty) {
            c0173Cc = c1326Ty.f15098d;
        }
        c0173Cc.getClass();
        Bitmap.Config config = gifImage != null ? gifImage.f26664a : null;
        AbstractC12141mo1 abstractC12141mo1 = (AbstractC12141mo1) this.f55491f;
        C6762iU c6762iU = (C6762iU) this.f55493h;
        GifImage gifImage2 = c0173Cc.f2084a;
        C8183tc mo5155g = ((InterfaceC8247uc) this.f55487b).mo5155g(c0173Cc, new Rect(0, 0, gifImage2.m16107k(), gifImage2.m16104h()));
        C13893xZ1 c13893xZ1 = new C13893xZ1(mo5155g);
        Integer num = 2;
        int intValue = num.intValue();
        if (intValue == 1) {
            interfaceC8528yo = new C12273ne0(new C1320Ts(new C1629Yc(c0173Cc.hashCode(), false), (InterfaceC1942bH) this.f55492g), true);
        } else if (intValue == 2) {
            interfaceC8528yo = new C12273ne0(new C1320Ts(new C1629Yc(c0173Cc.hashCode(), false), (InterfaceC1942bH) this.f55492g), false);
        } else if (intValue != 3) {
            interfaceC8528yo = new Z81(29);
        } else {
            C6454dm c6454dm = new C6454dm(8, false);
            c6454dm.f43601b = -1;
            interfaceC8528yo = c6454dm;
        }
        boolean booleanValue = ((Boolean) c6762iU.f47133b).booleanValue();
        C8112sc c8112sc2 = new C8112sc();
        c8112sc2.f57088b = interfaceC8528yo;
        c8112sc2.f57089c = mo5155g;
        c8112sc2.f57087a = booleanValue;
        C13132sr2 c13132sr2 = new C13132sr2(c8112sc2, 5);
        c8112sc2.f57091e = c13132sr2;
        c8112sc2.f57090d = new C12273ne0(mo5155g, booleanValue, c13132sr2);
        Integer num2 = 3;
        int intValue2 = num2.intValue();
        if (intValue2 > 0) {
            interfaceC8593zo2 = new C13996y80(intValue2, 0);
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            c8097sN = new C8097sN(abstractC12141mo1, c8112sc2, config, (ExecutorService) this.f55489d);
        } else {
            c8097sN = null;
        }
        if (((Boolean) c6762iU.f47133b).booleanValue()) {
            c8112sc = c8112sc2;
            interfaceC8593zo = new C9578Rd0(c0173Cc.f2087d, c13893xZ1, c8112sc, new C9470Pd0(abstractC12141mo1, ((Integer) ((C6762iU) this.f55495j).f47133b).intValue(), ((Integer) ((C6762iU) this.f55496k).f47133b).intValue()), ((Boolean) ((C6762iU) this.f55494i).f47133b).booleanValue());
        } else {
            c8112sc = c8112sc2;
            interfaceC8593zo = interfaceC8593zo2;
        }
        C8061ro c8061ro = new C8061ro((AbstractC12141mo1) this.f55491f, interfaceC8528yo, c13893xZ1, c8112sc, ((Boolean) c6762iU.f47133b).booleanValue(), interfaceC8593zo, c8097sN);
        return new C8036rc(new C1303Tc(c8061ro, c8061ro, (M11) this.f55490e, (ScheduledExecutorService) this.f55488c));
    }

    /* renamed from: e */
    public boolean m33526e(int i) {
        return (i & ((AbstractC11039g11) this.f55492g).getAggregateChildKindSet$ui()) != 0;
    }

    /* renamed from: f */
    public void m33527f() {
        for (AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) this.f55492g; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
            abstractC11039g11.runAttachLifecycle$ui();
            if (abstractC11039g11.getInsertedNodeAwaitingAttachForInvalidation$ui()) {
                AbstractC12041m91.m32391a(abstractC11039g11);
            }
            if (abstractC11039g11.getUpdatedNodeAwaitingAttachForInvalidation$ui()) {
                AbstractC12041m91.m32394d(abstractC11039g11);
            }
            abstractC11039g11.setInsertedNodeAwaitingAttachForInvalidation$ui(false);
            abstractC11039g11.setUpdatedNodeAwaitingAttachForInvalidation$ui(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0195, code lost:
    
        r27 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x019a, code lost:
    
        r25 = r22 + (r25 & r27);
        r22 = r11;
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01a4, code lost:
    
        if (r14 <= r7) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a6, code lost:
    
        if (r11 <= r15) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01a8, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01b4, code lost:
    
        if (r6.m32045a(r14 - 1, r27 - 1) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01b6, code lost:
    
        r14 = r14 - 1;
        r11 = r27 - 1;
        r13 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01c1, code lost:
    
        r20[r17 + r28] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01c5, code lost:
    
        if (r24 == 0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c7, code lost:
    
        r11 = r19 - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c9, code lost:
    
        if (r11 < r12) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01cb, code lost:
    
        if (r11 > r1) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01d1, code lost:
    
        if (r16[r17 + r11] < r14) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d3, code lost:
    
        r26[r33] = r14;
        r11 = 1;
        r26[1] = r27;
        r26[r32] = r22;
        r26[3] = r25;
        r26[4] = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0268, code lost:
    
        r13 = r28 + 2;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01bd, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0198, code lost:
    
        r27 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0191, code lost:
    
        r25 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x017f, code lost:
    
        r11 = r20[(r13 + 1) + r17];
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0172, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x017d, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x026e, code lost:
    
        r1 = r1 + 1;
        r12 = r20;
        r11 = r21;
        r13 = r26;
        r14 = r29;
        r35 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0158, code lost:
    
        r11 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d4, code lost:
    
        if (r16[(r11 + 1) + r17] > r16[(r25 - 1) + r17]) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014e, code lost:
    
        r26 = r13;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0154, code lost:
    
        if ((r19 & 1) != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0156, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x015a, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x015b, code lost:
    
        if (r13 > r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x015d, code lost:
    
        if (r13 == r12) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x015f, code lost:
    
        if (r13 == r1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0161, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x016f, code lost:
    
        if (r20[(r13 + 1) + r17] >= r20[(r13 - 1) + r17]) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0174, code lost:
    
        r11 = r20[(r13 - 1) + r17];
        r14 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0186, code lost:
    
        r22 = r10 - ((r5 - r14) - r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018c, code lost:
    
        if (r1 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018e, code lost:
    
        r25 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0193, code lost:
    
        if (r14 != r11) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fa  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m33528g(int r32, p000.X31 r33, p000.X31 r34, p000.AbstractC11039g11 r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 971
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7954qN.m33528g(int, X31, X31, g11, boolean):void");
    }

    /* renamed from: h */
    public void m33529h() {
        C12556pJ0 c12556pJ0;
        LayoutNode layoutNode = (LayoutNode) this.f55487b;
        AbstractC11715k91 abstractC11715k91 = (C8806Cw0) this.f55489d;
        for (AbstractC11039g11 abstractC11039g11 = ((C13663w52) this.f55491f).getParent$ui(); abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getParent$ui()) {
            InterfaceC12227nJ0 m3468P = IK1.m3468P(abstractC11039g11);
            if (m3468P != null) {
                if (abstractC11039g11.getCoordinator$ui() != null) {
                    AbstractC11715k91 coordinator$ui = abstractC11039g11.getCoordinator$ui();
                    AbstractC10379bz0.m10863o(coordinator$ui, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    C12556pJ0 c12556pJ02 = (C12556pJ0) coordinator$ui;
                    InterfaceC12227nJ0 interfaceC12227nJ0 = c12556pJ02.f54713R;
                    c12556pJ02.m33211v1(m3468P);
                    c12556pJ0 = c12556pJ02;
                    if (interfaceC12227nJ0 != abstractC11039g11) {
                        InterfaceC8943Fj1 interfaceC8943Fj1 = c12556pJ02.f50652L;
                        c12556pJ0 = c12556pJ02;
                        if (interfaceC8943Fj1 != null) {
                            ((C13429ui0) interfaceC8943Fj1).invalidate();
                            c12556pJ0 = c12556pJ02;
                        }
                    }
                } else {
                    C12556pJ0 c12556pJ03 = new C12556pJ0(layoutNode, m3468P);
                    abstractC11039g11.updateCoordinator$ui(c12556pJ03);
                    c12556pJ0 = c12556pJ03;
                }
                abstractC11715k91.f50655q = c12556pJ0;
                c12556pJ0.f50654p = abstractC11715k91;
                abstractC11715k91 = c12556pJ0;
            } else {
                abstractC11039g11.updateCoordinator$ui(abstractC11715k91);
            }
        }
        LayoutNode m9509w = layoutNode.m9509w();
        abstractC11715k91.f50655q = m9509w != null ? (C8806Cw0) m9509w.f20651G.f55489d : null;
        this.f55490e = abstractC11715k91;
    }

    @Override // p000.InterfaceC0968OW
    /* renamed from: j */
    public boolean mo3181j(InterfaceC1458Vy interfaceC1458Vy) {
        return interfaceC1458Vy instanceof C1326Ty;
    }

    public String toString() {
        switch (this.f55486a) {
            case 1:
                StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
                AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) this.f55492g;
                C13663w52 c13663w52 = (C13663w52) this.f55491f;
                if (abstractC11039g11 == c13663w52) {
                    sb.append(C5126m4.j.f36039e);
                } else {
                    while (true) {
                        if (abstractC11039g11 != null && abstractC11039g11 != c13663w52) {
                            sb.append(String.valueOf(abstractC11039g11));
                            if (abstractC11039g11.getChild$ui() == c13663w52) {
                                sb.append(C5126m4.j.f36039e);
                            } else {
                                sb.append(",");
                                abstractC11039g11 = abstractC11039g11.getChild$ui();
                            }
                        }
                    }
                }
                String sb2 = sb.toString();
                AbstractC10379bz0.m10864p(sb2, "toString(...)");
                return sb2;
            default:
                return super.toString();
        }
    }

    public C7954qN(InterfaceC8247uc interfaceC8247uc, ScheduledExecutorServiceC13920xi2 scheduledExecutorServiceC13920xi2, EQ1 eq1, RealtimeSinceBootClock realtimeSinceBootClock, AbstractC12141mo1 abstractC12141mo1, InterfaceC1942bH interfaceC1942bH, C8448xc c8448xc, C8448xc c8448xc2, C6762iU c6762iU, C6762iU c6762iU2, C6762iU c6762iU3, C6762iU c6762iU4) {
        this.f55487b = interfaceC8247uc;
        this.f55488c = scheduledExecutorServiceC13920xi2;
        this.f55489d = eq1;
        this.f55490e = realtimeSinceBootClock;
        this.f55491f = abstractC12141mo1;
        this.f55492g = interfaceC1942bH;
        this.f55493h = c6762iU;
        this.f55495j = c6762iU3;
        this.f55494i = c6762iU2;
        this.f55496k = c6762iU4;
    }
}

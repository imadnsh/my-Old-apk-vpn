package p000;

import android.view.View;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: Va0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9786Va0 implements InterfaceC9678Ta0 {

    /* renamed from: a */
    public final AndroidComposeView f16339a;

    /* renamed from: b */
    public final AndroidComposeView f16340b;

    /* renamed from: d */
    public final C9516Qa0 f16342d;

    /* renamed from: f */
    public C13819x31 f16344f;

    /* renamed from: h */
    public C11612jb0 f16346h;

    /* renamed from: c */
    public final C11612jb0 f16341c = new C11612jb0(2, 14, null);

    /* renamed from: e */
    public final C9732Ua0 f16343e = new C9732Ua0(this);

    /* renamed from: g */
    public final E31 f16345g = new E31(1);

    public C9786Va0(AndroidComposeView androidComposeView, AndroidComposeView androidComposeView2) {
        this.f16339a = androidComposeView;
        this.f16340b = androidComposeView2;
        this.f16342d = new C9516Qa0(this, androidComposeView2);
    }

    /* renamed from: a */
    public final boolean m7673a(boolean z) {
        C7954qN c7954qN;
        if (m7678f() != null) {
            C11612jb0 m7678f = m7678f();
            m7681i(null);
            if (m7678f != null) {
                m7678f.m31628s0(EnumC10797eb0.f44250a, EnumC10797eb0.f44252c);
                if (!m7678f.getNode().isAttached()) {
                    AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
                }
                AbstractC11039g11 parent$ui = m7678f.getNode().getParent$ui();
                LayoutNode m3494s0 = IK1.m3494s0(m7678f);
                while (m3494s0 != null) {
                    if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 1024) != 0) {
                        while (parent$ui != null) {
                            if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                                X31 x31 = null;
                                AbstractC11039g11 abstractC11039g11 = parent$ui;
                                while (abstractC11039g11 != null) {
                                    if (abstractC11039g11 instanceof C11612jb0) {
                                        ((C11612jb0) abstractC11039g11).m31628s0(EnumC10797eb0.f44251b, EnumC10797eb0.f44252c);
                                    } else if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                        int i = 0;
                                        for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                            if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC11039g11 = abstractC11039g112;
                                                } else {
                                                    if (x31 == null) {
                                                        x31 = new X31(new AbstractC11039g11[16]);
                                                    }
                                                    if (abstractC11039g11 != null) {
                                                        x31.m8107b(abstractC11039g11);
                                                        abstractC11039g11 = null;
                                                    }
                                                    x31.m8107b(abstractC11039g112);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC11039g11 = IK1.m3465M(x31);
                                }
                            }
                            parent$ui = parent$ui.getParent$ui();
                        }
                    }
                    m3494s0 = m3494s0.m9509w();
                    parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m7674b(int i, boolean z, boolean z2) {
        boolean z3 = true;
        if (z) {
            m7673a(z);
        } else {
            int ordinal = AbstractC13426uh0.m34945I(this.f16341c, i).ordinal();
            if (ordinal == 0) {
                m7673a(z);
            } else {
                if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                z3 = false;
            }
        }
        if (z3 && z2) {
            m7675c();
        }
        return z3;
    }

    /* renamed from: c */
    public final void m7675c() {
        AndroidComposeView androidComposeView = this.f16339a;
        if (androidComposeView.isFocused() || androidComposeView.hasFocus()) {
            androidComposeView.clearFocus();
        } else if (androidComposeView.hasFocus()) {
            View findFocus = androidComposeView.findFocus();
            if (findFocus != null) {
                findFocus.clearFocus();
            }
            androidComposeView.clearFocus();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        if (r8 == null) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ae A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x0007, B:5:0x000e, B:9:0x001c, B:13:0x0026, B:16:0x0032, B:18:0x003c, B:19:0x0041, B:21:0x004d, B:23:0x0054, B:25:0x005c, B:29:0x0066, B:34:0x01ae, B:36:0x01b8, B:37:0x01bb, B:39:0x01ca, B:42:0x01da, B:46:0x01e6, B:81:0x01ec, B:82:0x01f1, B:75:0x0231, B:48:0x01f5, B:50:0x01fd, B:52:0x0201, B:54:0x0209, B:56:0x0211, B:62:0x0219, B:64:0x0222, B:65:0x0226, B:60:0x0229, B:84:0x0236, B:87:0x023b, B:89:0x0241, B:96:0x0245, B:101:0x0250, B:103:0x0258, B:111:0x026f, B:113:0x0276, B:147:0x027a, B:142:0x02c2, B:115:0x0286, B:117:0x028e, B:119:0x0292, B:121:0x029a, B:123:0x02a2, B:129:0x02aa, B:131:0x02b3, B:132:0x02b7, B:127:0x02ba, B:153:0x02c7, B:157:0x02d7, B:159:0x02de, B:193:0x02e2, B:188:0x032a, B:161:0x02ee, B:163:0x02f6, B:165:0x02fa, B:167:0x0302, B:169:0x030a, B:175:0x0312, B:177:0x031b, B:178:0x031f, B:173:0x0322, B:200:0x0331, B:202:0x0338, B:215:0x0070, B:217:0x007a, B:218:0x007d, B:220:0x0087, B:223:0x0097, B:227:0x00a3, B:262:0x0100, B:264:0x0104, B:229:0x00a8, B:231:0x00b0, B:233:0x00b4, B:235:0x00bc, B:237:0x00c4, B:243:0x00cc, B:245:0x00d5, B:246:0x00d9, B:241:0x00dc, B:252:0x00e4, B:266:0x00e9, B:269:0x00ee, B:271:0x00f4, B:278:0x00f8, B:283:0x010c, B:285:0x0116, B:286:0x0119, B:288:0x0127, B:291:0x0137, B:295:0x0143, B:330:0x01a0, B:332:0x01a4, B:297:0x0148, B:299:0x0150, B:301:0x0154, B:303:0x015c, B:305:0x0164, B:311:0x016c, B:313:0x0175, B:314:0x0179, B:309:0x017c, B:320:0x0184, B:335:0x0189, B:338:0x018e, B:340:0x0194, B:347:0x0198), top: B:2:0x0007 }] */
    /* JADX WARN: Type inference failed for: r0v10, types: [g11] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v16, types: [X31] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [X31] */
    /* JADX WARN: Type inference failed for: r0v24, types: [g11] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v9, types: [g11] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v4, types: [g11] */
    /* JADX WARN: Type inference failed for: r15v5, types: [g11] */
    /* JADX WARN: Type inference failed for: r15v9, types: [g11] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v36, types: [X31] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40, types: [X31] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m7676d(android.view.KeyEvent r14, p000.InterfaceC13254te0 r15) {
        /*
            Method dump skipped, instructions count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9786Va0.m7676d(android.view.KeyEvent, te0):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0131, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r14v1, types: [EI0, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r14v5, types: [EI0, kotlin.jvm.functions.Function1] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean m7677e(int r20, p000.C11403iE1 r21, kotlin.jvm.functions.Function1 r22) {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9786Va0.m7677e(int, iE1, kotlin.jvm.functions.Function1):java.lang.Boolean");
    }

    /* renamed from: f */
    public final C11612jb0 m7678f() {
        C11612jb0 c11612jb0 = this.f16346h;
        if (c11612jb0 == null || !c11612jb0.isAttached()) {
            return null;
        }
        return this.f16346h;
    }

    /* renamed from: g */
    public final boolean m7679g(int i, boolean z) {
        C11612jb0 m7678f = m7678f();
        AndroidComposeView androidComposeView = this.f16339a;
        if (m7678f == null || !m7678f.f50130a || !androidComposeView.m9542t(i)) {
            YE1 ye1 = new YE1();
            ye1.f18428a = Boolean.FALSE;
            C11612jb0 m7678f2 = m7678f();
            Boolean m7677e = m7677e(i, androidComposeView.getEmbeddedViewFocusRect(), new C6603g3(ye1, i, 2));
            if (!AbstractC10379bz0.m10859k(m7677e, Boolean.TRUE) || m7678f2 == m7678f()) {
                if (m7677e != null && ye1.f18428a != null) {
                    if (!m7677e.booleanValue() || !((Boolean) ye1.f18428a).booleanValue()) {
                        if ((i == 1 || i == 2) && z && m7674b(i, false, false)) {
                            Boolean m7677e2 = m7677e(i, null, new C8151t8(i, 6));
                            if (m7677e2 != null ? m7677e2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public final boolean m7680h(int i) {
        if (!m7674b(i, false, false)) {
            return false;
        }
        Boolean m7677e = m7677e(i, null, new C8151t8(i, 5));
        boolean booleanValue = m7677e != null ? m7677e.booleanValue() : false;
        if (!booleanValue) {
            m7675c();
        }
        return booleanValue;
    }

    /* renamed from: i */
    public final void m7681i(C11612jb0 c11612jb0) {
        C11612jb0 c11612jb02 = this.f16346h;
        this.f16346h = c11612jb0;
        E31 e31 = this.f16345g;
        Object[] objArr = e31.f3111a;
        int i = e31.f3112b;
        for (int i2 = 0; i2 < i; i2++) {
            ((InterfaceC9570Ra0) objArr[i2]).mo6436a(c11612jb02, c11612jb0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0345, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0347, code lost:
    
        r11 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009b, code lost:
    
        r36 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) == r36) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a7, code lost:
    
        r3 = r4.m35648b(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ad, code lost:
    
        if (r4.f60115e != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00be, code lost:
    
        if (((r4.f60111a[r3 >> 3] >> ((r3 & 7) << 3)) & 255) != 254) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c6, code lost:
    
        r3 = r4.f60113c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c8, code lost:
    
        if (r3 <= r5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ca, code lost:
    
        r15 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00db, code lost:
    
        if (java.lang.Long.compareUnsigned(r4.f60114d * 32, r3 * 25) > 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00dd, code lost:
    
        r3 = r4.f60111a;
        r8 = r4.f60113c;
        r9 = r4.f60112b;
        r10 = (r8 + 7) >> 3;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e9, code lost:
    
        if (r13 >= r10) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00eb, code lost:
    
        r14 = r5;
        r5 = r3[r13] & (-9187201950435737472L);
        r3[r13] = (-72340172838076674L) & ((~r5) + (r5 >>> 7));
        r13 = r13 + 1;
        r5 = r14;
        r15 = r15;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x010b, code lost:
    
        r32 = r6;
        r17 = r15;
        r5 = p000.AbstractC7626li.m32306y0(r3);
        r6 = r5 - 1;
        r3[r6] = (r3[r6] & 72057594037927935L) | (-72057594037927936L);
        r3[r5] = r3[0];
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x012c, code lost:
    
        if (r5 == r8) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x012e, code lost:
    
        r6 = r5 >> 3;
        r10 = (r5 & 7) << 3;
        r13 = (r3[r6] >> r10) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x013b, code lost:
    
        if (r13 != r17) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0142, code lost:
    
        if (r13 == 254) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0145, code lost:
    
        r13 = java.lang.Long.hashCode(r9[r5]) * r31;
        r14 = (r13 ^ (r13 << 16)) >>> 7;
        r15 = r4.m35648b(r14);
        r14 = r14 & r8;
        r33 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0166, code lost:
    
        if ((((r15 - r14) & r8) / 8) != (((r5 - r14) & r8) / 8)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0168, code lost:
    
        r3[r6] = (r3[r6] & (~(255 << r10))) | ((r13 & 127) << r10);
        r3[r3.length - 1] = (r3[0] & 72057594037927935L) | Long.MIN_VALUE;
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0186, code lost:
    
        r7 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0189, code lost:
    
        r7 = r5;
        r5 = r15 >> 3;
        r34 = r3[r5];
        r6 = (r15 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x019a, code lost:
    
        if (((r34 >> r6) & 255) != r17) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x019c, code lost:
    
        r3[r5] = (r34 & (~(255 << r6))) | ((r13 & 127) << r6);
        r3[r6] = (r3[r6] & (~(255 << r10))) | (r17 << r10);
        r9[r15] = r9[r7];
        r9[r7] = r36;
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01db, code lost:
    
        r3[r3.length - 1] = (r3[0] & 72057594037927935L) | Long.MIN_VALUE;
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01c0, code lost:
    
        r3[r5] = ((r13 & 127) << r6) | (r34 & (~(255 << r6)));
        r5 = r9[r15];
        r9[r15] = r9[r7];
        r9[r7] = r5;
        r5 = r7 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013d, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01e9, code lost:
    
        r33 = r7;
        r4.f60115e = p000.XL1.m8194a(r4.f60113c) - r4.f60114d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0279, code lost:
    
        r3 = r4.m35648b(r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x027d, code lost:
    
        r32 = r3;
        r4.f60114d++;
        r3 = r4.f60115e;
        r5 = r4.f60111a;
        r6 = r32 >> 3;
        r7 = r5[r6];
        r9 = (r32 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0297, code lost:
    
        if (((r7 >> r9) & 255) != r17) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0299, code lost:
    
        r21 = r33 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x029b, code lost:
    
        r4.f60115e = r3 - r21;
        r3 = r4.f60113c;
        r7 = (r7 & (~(255 << r9))) | (r11 << r9);
        r5[r6] = r7;
        r5[(((r32 - 7) & r3) + (r3 & 7)) >> 3] = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01fa, code lost:
    
        r17 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01fc, code lost:
    
        r32 = r6;
        r33 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0204, code lost:
    
        r3 = p000.XL1.m8195b(r4.f60113c);
        r5 = r4.f60111a;
        r6 = r4.f60112b;
        r7 = r4.f60113c;
        r4.m35649c(r3);
        r3 = r4.f60111a;
        r8 = r4.f60112b;
        r9 = r4.f60113c;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x021b, code lost:
    
        if (r10 >= r7) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x022a, code lost:
    
        if (((r5[r10 >> 3] >> ((r10 & 7) << 3)) & 255) >= r17) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x022c, code lost:
    
        r13 = r6[r10];
        r15 = java.lang.Long.hashCode(r13) * r31;
        r15 = r15 ^ (r15 << 16);
        r16 = r3;
        r3 = r4.m35648b(r15 >>> 7);
        r19 = r5;
        r20 = r6;
        r5 = r15 & 127;
        r15 = r3 >> 3;
        r22 = (r3 & 7) << 3;
        r5 = (r16[r15] & (~(255 << r22))) | (r5 << r22);
        r16[r15] = r5;
        r16[(((r3 - 7) & r9) + (r9 & 7)) >> 3] = r5;
        r8[r3] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0270, code lost:
    
        r10 = r10 + 1;
        r3 = r16;
        r5 = r19;
        r6 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x026a, code lost:
    
        r16 = r3;
        r19 = r5;
        r20 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0201, code lost:
    
        r17 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c0, code lost:
    
        r33 = true;
        r17 = 128;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m7682j(android.view.KeyEvent r41) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9786Va0.m7682j(android.view.KeyEvent):boolean");
    }
}

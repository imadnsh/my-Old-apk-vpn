package p000;

import android.os.Handler;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HJ0 implements InterfaceC0476HB {

    /* renamed from: a */
    public final LayoutNode f5611a;

    /* renamed from: b */
    public AbstractC0340FC f5612b;

    /* renamed from: c */
    public InterfaceC10227b22 f5613c;

    /* renamed from: d */
    public int f5614d;

    /* renamed from: e */
    public int f5615e;

    /* renamed from: f */
    public final O31 f5616f;

    /* renamed from: g */
    public final O31 f5617g;

    /* renamed from: h */
    public final CJ0 f5618h;

    /* renamed from: i */
    public final C14184zJ0 f5619i;

    /* renamed from: j */
    public final O31 f5620j;

    /* renamed from: k */
    public final C10064a22 f5621k;

    /* renamed from: l */
    public final O31 f5622l;

    /* renamed from: m */
    public final X31 f5623m;

    /* renamed from: n */
    public int f5624n;

    /* renamed from: o */
    public int f5625o;

    /* renamed from: p */
    public final String f5626p;

    public HJ0(LayoutNode layoutNode, InterfaceC10227b22 interfaceC10227b22) {
        this.f5611a = layoutNode;
        this.f5613c = interfaceC10227b22;
        long[] jArr = XL1.f17624a;
        this.f5616f = new O31();
        this.f5617g = new O31();
        this.f5618h = new CJ0(this);
        this.f5619i = new C14184zJ0(this);
        this.f5620j = new O31();
        this.f5621k = new C10064a22();
        this.f5622l = new O31();
        this.f5623m = new X31(new Object[16]);
        this.f5626p = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    /* renamed from: c */
    public static void m3040c(AJ0 aj0) {
        P31 p31;
        C9543Qm1 c9543Qm1 = aj0.f152f;
        if (c9543Qm1 != null) {
            c9543Qm1.f12668h.set(EnumC9651Sm1.f14119b);
            C13366uG1 c13366uG1 = c9543Qm1.f12671k;
            if (c13366uG1.f58319d.m5526h()) {
                p31 = c13366uG1.f58319d;
                P31 p312 = YL1.f18506a;
                c13366uG1.f58319d = new P31();
                c13366uG1.f58318c.m8112h();
            } else {
                p31 = null;
            }
            c13366uG1.m34865b();
            C0752LC c0752lc = c9543Qm1.f12661a;
            c0752lc.f8497q = null;
            if (p31 != null) {
                c0752lc.f8501u.f58326k = p31;
                c0752lc.f8503w = 2;
            }
            aj0.f152f = null;
            C0752LC c0752lc2 = aj0.f149c;
            if (c0752lc2 != null) {
                c0752lc2.dispose();
            }
            aj0.f149c = null;
        }
    }

    @Override // p000.InterfaceC0476HB
    /* renamed from: a */
    public final void mo3008a() {
        m3045i(true);
    }

    /* renamed from: b */
    public final void m3041b(AJ0 aj0, boolean z) {
        C9543Qm1 c9543Qm1 = aj0.f152f;
        if (c9543Qm1 != null) {
            OW1 m29041J = AbstractC6490eM.m29041J();
            Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
            OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
            try {
                LayoutNode layoutNode = this.f5611a;
                layoutNode.f20680r = true;
                if (z) {
                    while (!c9543Qm1.m6098c()) {
                        try {
                            c9543Qm1.m6100e(new C0496HT(27));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                c9543Qm1.m6096a();
                aj0.f152f = null;
                layoutNode.f20680r = false;
            } finally {
                AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
            }
        }
    }

    /* renamed from: d */
    public final W12 m3042d(Object obj) {
        return !this.f5611a.m9469J() ? new FJ0() : new GJ0(this, obj);
    }

    @Override // p000.InterfaceC0476HB
    /* renamed from: e */
    public final void mo3009e() {
        m3045i(false);
    }

    @Override // p000.InterfaceC0476HB
    /* renamed from: f */
    public final void mo3010f() {
        C0752LC c0752lc;
        LayoutNode layoutNode = this.f5611a;
        layoutNode.f20680r = true;
        O31 o31 = this.f5616f;
        Object[] objArr = o31.f10620c;
        long[] jArr = o31.f10618a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && (c0752lc = ((AJ0) objArr[(i << 3) + i3]).f149c) != null) {
                            c0752lc.dispose();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        layoutNode.m9477S();
        layoutNode.f20680r = false;
        o31.m5129a();
        this.f5617g.m5129a();
        this.f5625o = 0;
        this.f5624n = 0;
        this.f5620j.m5129a();
        m3044h();
    }

    /* renamed from: g */
    public final void m3043g(int i) {
        boolean z;
        boolean z2 = false;
        this.f5624n = 0;
        List m9501o = this.f5611a.m9501o();
        C31 c31 = (C31) m9501o;
        int i2 = (((X31) c31.f1571b).f17380c - this.f5625o) - 1;
        if (i <= i2) {
            this.f5621k.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object m5135g = this.f5616f.m5135g((LayoutNode) c31.get(i3));
                    AbstractC10379bz0.m10862n(m5135g);
                    ((F31) this.f5621k.f19781b).m2070a(((AJ0) m5135g).f147a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.f5613c.mo10537f(this.f5621k);
            OW1 m29041J = AbstractC6490eM.m29041J();
            Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
            OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
            z = false;
            while (i2 >= i) {
                try {
                    LayoutNode layoutNode = (LayoutNode) ((C31) m9501o).get(i2);
                    Object m5135g2 = this.f5616f.m5135g(layoutNode);
                    AbstractC10379bz0.m10862n(m5135g2);
                    AJ0 aj0 = (AJ0) m5135g2;
                    Object obj = aj0.f147a;
                    if (((F31) this.f5621k.f19781b).m2072c(obj)) {
                        this.f5624n++;
                        if (((Boolean) aj0.f153g.getValue()).booleanValue()) {
                            C14022yJ0 c14022yJ0 = layoutNode.f20652H;
                            C12092mX0 c12092mX0 = c14022yJ0.f61021p;
                            EnumC13208tJ0 enumC13208tJ0 = EnumC13208tJ0.f57653c;
                            c12092mX0.f52523l = enumC13208tJ0;
                            C10782eU0 c10782eU0 = c14022yJ0.f61022q;
                            if (c10782eU0 != null) {
                                c10782eU0.f44118j = enumC13208tJ0;
                            }
                            m3047k(aj0, false);
                            if (aj0.f154h) {
                                z = true;
                            }
                        }
                    } else {
                        LayoutNode layoutNode2 = this.f5611a;
                        layoutNode2.f20680r = true;
                        this.f5616f.m5139k(layoutNode);
                        C0752LC c0752lc = aj0.f149c;
                        if (c0752lc != null) {
                            c0752lc.dispose();
                        }
                        this.f5611a.m9478T(i2, 1);
                        layoutNode2.f20680r = false;
                    }
                    this.f5617g.m5139k(obj);
                    i2--;
                } catch (Throwable th) {
                    AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                    throw th;
                }
            }
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
        } else {
            z = false;
        }
        if (z) {
            synchronized (VW1.f16303c) {
                P31 p31 = VW1.f16310j.f14365h;
                if (p31 != null) {
                    if (p31.m5526h()) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                VW1.m7641a();
            }
        }
        m3044h();
    }

    /* renamed from: h */
    public final void m3044h() {
        int i = ((X31) ((C31) this.f5611a.m9501o()).f1571b).f17380c;
        O31 o31 = this.f5616f;
        if (o31.f10622e != i) {
            AbstractC13145sw0.m34490a("Inconsistency between the count of nodes tracked by the state (" + o31.f10622e + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i - this.f5624n) - this.f5625o < 0) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Incorrect state. Total children ", ". Reusable children ");
            m4814u.append(this.f5624n);
            m4814u.append(". Precomposed children ");
            m4814u.append(this.f5625o);
            AbstractC13145sw0.m34490a(m4814u.toString());
        }
        O31 o312 = this.f5620j;
        if (o312.f10622e == this.f5625o) {
            return;
        }
        AbstractC13145sw0.m34490a("Incorrect state. Precomposed children " + this.f5625o + ". Map size " + o312.f10622e);
    }

    /* renamed from: i */
    public final void m3045i(boolean z) {
        this.f5625o = 0;
        this.f5620j.m5129a();
        List m9501o = this.f5611a.m9501o();
        int i = ((X31) ((C31) m9501o).f1571b).f17380c;
        if (this.f5624n != i) {
            this.f5624n = i;
            OW1 m29041J = AbstractC6490eM.m29041J();
            Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
            OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    LayoutNode layoutNode = (LayoutNode) ((C31) m9501o).get(i2);
                    AJ0 aj0 = (AJ0) this.f5616f.m5135g(layoutNode);
                    if (aj0 != null && ((Boolean) aj0.f153g.getValue()).booleanValue()) {
                        C14022yJ0 c14022yJ0 = layoutNode.f20652H;
                        C12092mX0 c12092mX0 = c14022yJ0.f61021p;
                        EnumC13208tJ0 enumC13208tJ0 = EnumC13208tJ0.f57653c;
                        c12092mX0.f52523l = enumC13208tJ0;
                        C10782eU0 c10782eU0 = c14022yJ0.f61022q;
                        if (c10782eU0 != null) {
                            c10782eU0.f44118j = enumC13208tJ0;
                        }
                        m3047k(aj0, z);
                        aj0.f147a = AbstractC10369bv2.f22158i;
                    }
                } catch (Throwable th) {
                    AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                    throw th;
                }
            }
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
            this.f5617g.m5129a();
        }
        m3044h();
    }

    /* renamed from: j */
    public final void m3046j(int i, int i2) {
        LayoutNode layoutNode = this.f5611a;
        layoutNode.f20680r = true;
        layoutNode.m9473N(i, i2, 1);
        layoutNode.f20680r = false;
    }

    /* renamed from: k */
    public final void m3047k(AJ0 aj0, boolean z) {
        C0752LC c0752lc;
        if (z || !aj0.f154h) {
            aj0.f153g = AbstractC11621je0.m31648I(Boolean.FALSE);
        } else {
            aj0.f153g.setValue(Boolean.FALSE);
        }
        if (aj0.f152f != null) {
            m3040c(aj0);
            return;
        }
        if (z) {
            C0752LC c0752lc2 = aj0.f149c;
            if (c0752lc2 != null) {
                c0752lc2.m4299l();
                return;
            }
            return;
        }
        InterfaceC9423Og1 outOfFrameExecutor = AbstractC13860xJ0.m35710a(this.f5611a).getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            if (aj0.f154h || (c0752lc = aj0.f149c) == null) {
                return;
            }
            c0752lc.m4299l();
            return;
        }
        C7684ma c7684ma = new C7684ma(aj0, 17);
        AndroidComposeView androidComposeView = (AndroidComposeView) outOfFrameExecutor;
        C1181Rh c1181Rh = androidComposeView.f20742h;
        boolean isEmpty = c1181Rh.isEmpty();
        c1181Rh.addLast(c7684ma);
        if (isEmpty) {
            Handler handler = androidComposeView.getHandler();
            if (handler == null) {
                throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
            handler.postAtFrontOfQueue(androidComposeView.f20744i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00bd A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ad, B:47:0x00bd, B:49:0x00d2, B:51:0x00d6, B:52:0x010c, B:55:0x00e3, B:56:0x00ee, B:58:0x00f2, B:59:0x0109, B:60:0x00c0, B:63:0x0092, B:65:0x00a0, B:66:0x0116, B:67:0x0120), top: B:36:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ad, B:47:0x00bd, B:49:0x00d2, B:51:0x00d6, B:52:0x010c, B:55:0x00e3, B:56:0x00ee, B:58:0x00f2, B:59:0x0109, B:60:0x00c0, B:63:0x0092, B:65:0x00a0, B:66:0x0116, B:67:0x0120), top: B:36:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ad, B:47:0x00bd, B:49:0x00d2, B:51:0x00d6, B:52:0x010c, B:55:0x00e3, B:56:0x00ee, B:58:0x00f2, B:59:0x0109, B:60:0x00c0, B:63:0x0092, B:65:0x00a0, B:66:0x0116, B:67:0x0120), top: B:36:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c0 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ad, B:47:0x00bd, B:49:0x00d2, B:51:0x00d6, B:52:0x010c, B:55:0x00e3, B:56:0x00ee, B:58:0x00f2, B:59:0x0109, B:60:0x00c0, B:63:0x0092, B:65:0x00a0, B:66:0x0116, B:67:0x0120), top: B:36:0x0076 }] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3048l(androidx.compose.p003ui.node.LayoutNode r10, java.lang.Object r11, boolean r12, kotlin.jvm.functions.Function2 r13) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.HJ0.m3048l(androidx.compose.ui.node.LayoutNode, java.lang.Object, boolean, kotlin.jvm.functions.Function2):void");
    }

    /* renamed from: m */
    public final LayoutNode m3049m(Object obj) {
        O31 o31;
        int i;
        if (this.f5624n == 0) {
            return null;
        }
        C31 c31 = (C31) this.f5611a.m9501o();
        int i2 = ((X31) c31.f1571b).f17380c - this.f5625o;
        int i3 = i2 - this.f5624n;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            o31 = this.f5616f;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object m5135g = o31.m5135g((LayoutNode) c31.get(i5));
            AbstractC10379bz0.m10862n(m5135g);
            if (AbstractC10379bz0.m10859k(((AJ0) m5135g).f147a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (i4 >= i3) {
                Object m5135g2 = o31.m5135g((LayoutNode) c31.get(i4));
                AbstractC10379bz0.m10862n(m5135g2);
                AJ0 aj0 = (AJ0) m5135g2;
                Object obj2 = aj0.f147a;
                if (obj2 == AbstractC10369bv2.f22158i || this.f5613c.mo10538g(obj, obj2)) {
                    aj0.f147a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
            i5 = i4;
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            m3046j(i5, i3);
        }
        this.f5624n--;
        LayoutNode layoutNode = (LayoutNode) c31.get(i3);
        Object m5135g3 = o31.m5135g(layoutNode);
        AbstractC10379bz0.m10862n(m5135g3);
        AJ0 aj02 = (AJ0) m5135g3;
        aj02.f153g = AbstractC11621je0.m31648I(Boolean.TRUE);
        aj02.f151e = true;
        aj02.f150d = true;
        return layoutNode;
    }
}

package p000;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O62 extends AbstractC11039g11 implements InterfaceC12227nJ0, InterfaceC0499HW, OP1 {

    /* renamed from: a */
    public C8380wd f10656a;

    /* renamed from: b */
    public F92 f10657b;

    /* renamed from: c */
    public InterfaceC9033Hb0 f10658c;

    /* renamed from: d */
    public Function1 f10659d;

    /* renamed from: e */
    public int f10660e;

    /* renamed from: f */
    public boolean f10661f;

    /* renamed from: g */
    public int f10662g;

    /* renamed from: h */
    public int f10663h;

    /* renamed from: i */
    public List f10664i;

    /* renamed from: j */
    public Function1 f10665j;

    /* renamed from: k */
    public InterfaceC0528Hz f10666k;

    /* renamed from: l */
    public W62 f10667l;

    /* renamed from: m */
    public Function1 f10668m;

    /* renamed from: n */
    public Map f10669n;

    /* renamed from: o */
    public V21 f10670o;

    /* renamed from: p */
    public M62 f10671p;

    /* renamed from: q */
    public N62 f10672q;

    /* JADX WARN: Type inference failed for: r0v2, types: [M62] */
    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        M62 m62 = this.f10671p;
        M62 m622 = m62;
        if (m62 == null) {
            final int i = 0;
            ?? r0 = new Function1(this) { // from class: M62

                /* renamed from: b */
                public final /* synthetic */ O62 f9180b;

                {
                    this.f9180b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C10738e92 c10738e92;
                    boolean z;
                    switch (i) {
                        case 0:
                            List list = (List) obj;
                            O62 o62 = this.f9180b;
                            C10738e92 c10738e922 = o62.m5177r0().f15970o;
                            if (c10738e922 != null) {
                                Z82 z82 = c10738e922.f43865a;
                                C8380wd c8380wd = z82.f19049a;
                                F92 f92 = o62.f10657b;
                                InterfaceC0528Hz interfaceC0528Hz = o62.f10666k;
                                c10738e92 = new C10738e92(new Z82(c8380wd, F92.m2120e(f92, interfaceC0528Hz != null ? interfaceC0528Hz.mo3392a() : C8604zz.f62154g, 0L, null, 0L, 0L, null, 0, 0L, null, null, 16777214), z82.f19051c, z82.f19052d, z82.f19053e, z82.f19054f, z82.f19055g, z82.f19056h, z82.f19057i, z82.f19058j), c10738e922.f43866b, c10738e922.f43867c);
                                list.add(c10738e92);
                            } else {
                                c10738e92 = null;
                            }
                            return Boolean.valueOf(c10738e92 != null);
                        case 1:
                            C8380wd c8380wd2 = (C8380wd) obj;
                            O62 o622 = this.f9180b;
                            N62 n62 = o622.f10672q;
                            C12994s00 c12994s00 = C12994s00.f56619a;
                            if (n62 == null) {
                                N62 n622 = new N62(o622.f10656a, c8380wd2);
                                V21 v21 = new V21(c8380wd2, o622.f10657b, o622.f10658c, o622.f10660e, o622.f10661f, o622.f10662g, o622.f10663h, c12994s00, o622.f10667l);
                                v21.m7561d(o622.m5177r0().f15966k);
                                n622.f9910d = v21;
                                o622.f10672q = n622;
                            } else if (!AbstractC10379bz0.m10859k(c8380wd2, n62.f9908b)) {
                                n62.f9908b = c8380wd2;
                                V21 v212 = n62.f9910d;
                                if (v212 != null) {
                                    F92 f922 = o622.f10657b;
                                    InterfaceC9033Hb0 interfaceC9033Hb0 = o622.f10658c;
                                    int i2 = o622.f10660e;
                                    boolean z2 = o622.f10661f;
                                    int i3 = o622.f10662g;
                                    int i4 = o622.f10663h;
                                    W62 w62 = o622.f10667l;
                                    v212.f15956a = c8380wd2;
                                    v212.m7563f(f922);
                                    v212.f15957b = interfaceC9033Hb0;
                                    v212.f15958c = i2;
                                    v212.f15959d = z2;
                                    v212.f15960e = i3;
                                    v212.f15961f = i4;
                                    v212.f15962g = c12994s00;
                                    v212.f15963h = w62;
                                    v212.f15974s = (v212.f15974s << 2) | 2;
                                    v212.f15968m = null;
                                    v212.f15970o = null;
                                    v212.f15972q = -1;
                                    v212.f15971p = -1;
                                    v212.f15973r = null;
                                }
                            }
                            IK1.m3494s0(o622).m9467H();
                            IK1.m3494s0(o622).m9466G();
                            AbstractC10216az0.m10525u(o622);
                            return Boolean.TRUE;
                        default:
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            O62 o623 = this.f9180b;
                            N62 n623 = o623.f10672q;
                            if (n623 == null) {
                                z = false;
                            } else {
                                Function1 function1 = o623.f10668m;
                                if (function1 != null) {
                                    function1.invoke(n623);
                                }
                                N62 n624 = o623.f10672q;
                                if (n624 != null) {
                                    n624.f9909c = booleanValue;
                                }
                                IK1.m3494s0(o623).m9467H();
                                IK1.m3494s0(o623).m9466G();
                                AbstractC10216az0.m10525u(o623);
                                z = true;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.f10671p = r0;
            m622 = r0;
        }
        C8380wd c8380wd = this.f10656a;
        InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
        yp1.mo100a(UP1.f15394B, Uv2.m7483R(c8380wd));
        N62 n62 = this.f10672q;
        if (n62 != null) {
            C8380wd c8380wd2 = n62.f9908b;
            XP1 xp1 = UP1.f15395C;
            InterfaceC12711qF0[] interfaceC12711qF0Arr2 = WP1.f16935a;
            InterfaceC12711qF0 interfaceC12711qF0 = interfaceC12711qF0Arr2[16];
            yp1.mo100a(xp1, c8380wd2);
            boolean z = n62.f9909c;
            XP1 xp12 = UP1.f15396D;
            InterfaceC12711qF0 interfaceC12711qF02 = interfaceC12711qF0Arr2[17];
            yp1.mo100a(xp12, Boolean.valueOf(z));
        }
        final int i2 = 1;
        yp1.mo100a(JP1.f7116l, new C8543z2(null, new Function1(this) { // from class: M62

            /* renamed from: b */
            public final /* synthetic */ O62 f9180b;

            {
                this.f9180b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C10738e92 c10738e92;
                boolean z2;
                switch (i2) {
                    case 0:
                        List list = (List) obj;
                        O62 o62 = this.f9180b;
                        C10738e92 c10738e922 = o62.m5177r0().f15970o;
                        if (c10738e922 != null) {
                            Z82 z82 = c10738e922.f43865a;
                            C8380wd c8380wd3 = z82.f19049a;
                            F92 f92 = o62.f10657b;
                            InterfaceC0528Hz interfaceC0528Hz = o62.f10666k;
                            c10738e92 = new C10738e92(new Z82(c8380wd3, F92.m2120e(f92, interfaceC0528Hz != null ? interfaceC0528Hz.mo3392a() : C8604zz.f62154g, 0L, null, 0L, 0L, null, 0, 0L, null, null, 16777214), z82.f19051c, z82.f19052d, z82.f19053e, z82.f19054f, z82.f19055g, z82.f19056h, z82.f19057i, z82.f19058j), c10738e922.f43866b, c10738e922.f43867c);
                            list.add(c10738e92);
                        } else {
                            c10738e92 = null;
                        }
                        return Boolean.valueOf(c10738e92 != null);
                    case 1:
                        C8380wd c8380wd22 = (C8380wd) obj;
                        O62 o622 = this.f9180b;
                        N62 n622 = o622.f10672q;
                        C12994s00 c12994s00 = C12994s00.f56619a;
                        if (n622 == null) {
                            N62 n6222 = new N62(o622.f10656a, c8380wd22);
                            V21 v21 = new V21(c8380wd22, o622.f10657b, o622.f10658c, o622.f10660e, o622.f10661f, o622.f10662g, o622.f10663h, c12994s00, o622.f10667l);
                            v21.m7561d(o622.m5177r0().f15966k);
                            n6222.f9910d = v21;
                            o622.f10672q = n6222;
                        } else if (!AbstractC10379bz0.m10859k(c8380wd22, n622.f9908b)) {
                            n622.f9908b = c8380wd22;
                            V21 v212 = n622.f9910d;
                            if (v212 != null) {
                                F92 f922 = o622.f10657b;
                                InterfaceC9033Hb0 interfaceC9033Hb0 = o622.f10658c;
                                int i22 = o622.f10660e;
                                boolean z22 = o622.f10661f;
                                int i3 = o622.f10662g;
                                int i4 = o622.f10663h;
                                W62 w62 = o622.f10667l;
                                v212.f15956a = c8380wd22;
                                v212.m7563f(f922);
                                v212.f15957b = interfaceC9033Hb0;
                                v212.f15958c = i22;
                                v212.f15959d = z22;
                                v212.f15960e = i3;
                                v212.f15961f = i4;
                                v212.f15962g = c12994s00;
                                v212.f15963h = w62;
                                v212.f15974s = (v212.f15974s << 2) | 2;
                                v212.f15968m = null;
                                v212.f15970o = null;
                                v212.f15972q = -1;
                                v212.f15971p = -1;
                                v212.f15973r = null;
                            }
                        }
                        IK1.m3494s0(o622).m9467H();
                        IK1.m3494s0(o622).m9466G();
                        AbstractC10216az0.m10525u(o622);
                        return Boolean.TRUE;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        O62 o623 = this.f9180b;
                        N62 n623 = o623.f10672q;
                        if (n623 == null) {
                            z2 = false;
                        } else {
                            Function1 function1 = o623.f10668m;
                            if (function1 != null) {
                                function1.invoke(n623);
                            }
                            N62 n624 = o623.f10672q;
                            if (n624 != null) {
                                n624.f9909c = booleanValue;
                            }
                            IK1.m3494s0(o623).m9467H();
                            IK1.m3494s0(o623).m9466G();
                            AbstractC10216az0.m10525u(o623);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final int i3 = 2;
        yp1.mo100a(JP1.f7117m, new C8543z2(null, new Function1(this) { // from class: M62

            /* renamed from: b */
            public final /* synthetic */ O62 f9180b;

            {
                this.f9180b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C10738e92 c10738e92;
                boolean z2;
                switch (i3) {
                    case 0:
                        List list = (List) obj;
                        O62 o62 = this.f9180b;
                        C10738e92 c10738e922 = o62.m5177r0().f15970o;
                        if (c10738e922 != null) {
                            Z82 z82 = c10738e922.f43865a;
                            C8380wd c8380wd3 = z82.f19049a;
                            F92 f92 = o62.f10657b;
                            InterfaceC0528Hz interfaceC0528Hz = o62.f10666k;
                            c10738e92 = new C10738e92(new Z82(c8380wd3, F92.m2120e(f92, interfaceC0528Hz != null ? interfaceC0528Hz.mo3392a() : C8604zz.f62154g, 0L, null, 0L, 0L, null, 0, 0L, null, null, 16777214), z82.f19051c, z82.f19052d, z82.f19053e, z82.f19054f, z82.f19055g, z82.f19056h, z82.f19057i, z82.f19058j), c10738e922.f43866b, c10738e922.f43867c);
                            list.add(c10738e92);
                        } else {
                            c10738e92 = null;
                        }
                        return Boolean.valueOf(c10738e92 != null);
                    case 1:
                        C8380wd c8380wd22 = (C8380wd) obj;
                        O62 o622 = this.f9180b;
                        N62 n622 = o622.f10672q;
                        C12994s00 c12994s00 = C12994s00.f56619a;
                        if (n622 == null) {
                            N62 n6222 = new N62(o622.f10656a, c8380wd22);
                            V21 v21 = new V21(c8380wd22, o622.f10657b, o622.f10658c, o622.f10660e, o622.f10661f, o622.f10662g, o622.f10663h, c12994s00, o622.f10667l);
                            v21.m7561d(o622.m5177r0().f15966k);
                            n6222.f9910d = v21;
                            o622.f10672q = n6222;
                        } else if (!AbstractC10379bz0.m10859k(c8380wd22, n622.f9908b)) {
                            n622.f9908b = c8380wd22;
                            V21 v212 = n622.f9910d;
                            if (v212 != null) {
                                F92 f922 = o622.f10657b;
                                InterfaceC9033Hb0 interfaceC9033Hb0 = o622.f10658c;
                                int i22 = o622.f10660e;
                                boolean z22 = o622.f10661f;
                                int i32 = o622.f10662g;
                                int i4 = o622.f10663h;
                                W62 w62 = o622.f10667l;
                                v212.f15956a = c8380wd22;
                                v212.m7563f(f922);
                                v212.f15957b = interfaceC9033Hb0;
                                v212.f15958c = i22;
                                v212.f15959d = z22;
                                v212.f15960e = i32;
                                v212.f15961f = i4;
                                v212.f15962g = c12994s00;
                                v212.f15963h = w62;
                                v212.f15974s = (v212.f15974s << 2) | 2;
                                v212.f15968m = null;
                                v212.f15970o = null;
                                v212.f15972q = -1;
                                v212.f15971p = -1;
                                v212.f15973r = null;
                            }
                        }
                        IK1.m3494s0(o622).m9467H();
                        IK1.m3494s0(o622).m9466G();
                        AbstractC10216az0.m10525u(o622);
                        return Boolean.TRUE;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        O62 o623 = this.f9180b;
                        N62 n623 = o623.f10672q;
                        if (n623 == null) {
                            z2 = false;
                        } else {
                            Function1 function1 = o623.f10668m;
                            if (function1 != null) {
                                function1.invoke(n623);
                            }
                            N62 n624 = o623.f10672q;
                            if (n624 != null) {
                                n624.f9909c = booleanValue;
                            }
                            IK1.m3494s0(o623).m9467H();
                            IK1.m3494s0(o623).m9466G();
                            AbstractC10216az0.m10525u(o623);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        yp1.mo100a(JP1.f7118n, new C8543z2(null, new KN1(this, 7)));
        WP1.m7938a(yp1, m622);
    }

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        if (isAttached()) {
            C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE;
            InterfaceC8202tu m3155B = c13697wJ0.f59631a.f59386b.m3155B();
            V21 m5178s0 = m5178s0(interfaceC0683KE);
            C10738e92 c10738e92 = m5178s0.f15970o;
            if (c10738e92 == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + m5178s0);
            }
            S21 s21 = c10738e92.f43866b;
            boolean z = true;
            boolean z2 = c10738e92.m29013d() && this.f10660e != 3;
            if (z2) {
                long j = c10738e92.f43867c;
                C11403iE1 m7504g = Uv2.m7504g(0L, (Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L));
                m3155B.mo28761n();
                InterfaceC8202tu.m34762s(m3155B, m7504g);
            }
            try {
                PX1 px1 = this.f10657b.f4060a;
                C13506v72 c13506v72 = px1.f11643m;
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
                AbstractC1191Rq mo1048c = px1.f11631a.mo1048c();
                if (mo1048c != null) {
                    S21.m6605j(s21, m3155B, mo1048c, this.f10657b.f4060a.f11631a.mo1046a(), c13064sS12, c13506v722, abstractC0626JW2);
                } else {
                    InterfaceC0528Hz interfaceC0528Hz = this.f10666k;
                    long mo3392a = interfaceC0528Hz != null ? interfaceC0528Hz.mo3392a() : C8604zz.f62154g;
                    if (mo3392a == 16) {
                        mo3392a = this.f10657b.m2121b() != 16 ? this.f10657b.m2121b() : C8604zz.f62149b;
                    }
                    S21.m6604i(s21, m3155B, mo3392a, c13064sS12, c13506v722, abstractC0626JW2);
                }
                if (z2) {
                    m3155B.mo28755h();
                }
                N62 n62 = this.f10672q;
                if (!((n62 == null || !n62.f9909c) ? AbstractC13426uh0.m34937A(this.f10656a) : false)) {
                    List list = this.f10664i;
                    if (list != null && !list.isEmpty()) {
                        z = false;
                    }
                    if (z) {
                        return;
                    }
                }
                c13697wJ0.m35344a();
            } catch (Throwable th) {
                if (z2) {
                    m3155B.mo28755h();
                }
                throw th;
            }
        }
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return m5178s0(interfaceC9728Ty0).m7558a(i, interfaceC9728Ty0.getLayoutDirection());
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return AbstractC9028Gz0.m2848F(m5178s0(interfaceC9728Ty0).m7562e(interfaceC9728Ty0.getLayoutDirection()).mo30076b());
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            V21 m5178s0 = m5178s0(interfaceC12584pX0);
            boolean m7560c = m5178s0.m7560c(j, interfaceC12584pX0.getLayoutDirection());
            C10738e92 c10738e92 = m5178s0.f15970o;
            if (c10738e92 == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + m5178s0);
            }
            long j2 = c10738e92.f43867c;
            c10738e92.f43866b.f13597a.mo30075a();
            if (m7560c) {
                IK1.m3492q0(this, 2).m31865b1();
                Function1 function1 = this.f10659d;
                if (function1 != null) {
                    function1.invoke(c10738e92);
                }
                Map map = this.f10669n;
                if (map == null) {
                    map = new LinkedHashMap(2);
                }
                map.put(AbstractC8081s7.f56703a, Integer.valueOf(Math.round(c10738e92.f43868d)));
                map.put(AbstractC8081s7.f56704b, Integer.valueOf(Math.round(c10738e92.f43869e)));
                this.f10669n = map;
            }
            Function1 function12 = this.f10665j;
            if (function12 != null) {
                function12.invoke(c10738e92.f43870f);
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(Y51.m8394A(i, i, i2, i2));
            Map map2 = this.f10669n;
            AbstractC10379bz0.m10862n(map2);
            InterfaceC12420oX0 mo3059R = interfaceC12584pX0.mo3059R(i, i2, map2, new C8254ui(mo936P, 6));
            Trace.endSection();
            return mo3059R;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return m5178s0(interfaceC9728Ty0).m7558a(i, interfaceC9728Ty0.getLayoutDirection());
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return AbstractC9028Gz0.m2848F(m5178s0(interfaceC9728Ty0).m7562e(interfaceC9728Ty0.getLayoutDirection()).mo30077c());
    }

    /* renamed from: r0 */
    public final V21 m5177r0() {
        if (this.f10670o == null) {
            this.f10670o = new V21(this.f10656a, this.f10657b, this.f10658c, this.f10660e, this.f10661f, this.f10662g, this.f10663h, this.f10664i, this.f10667l);
        }
        V21 v21 = this.f10670o;
        AbstractC10379bz0.m10862n(v21);
        return v21;
    }

    /* renamed from: s0 */
    public final V21 m5178s0(InterfaceC2015cR interfaceC2015cR) {
        V21 v21;
        N62 n62 = this.f10672q;
        if (n62 != null && n62.f9909c && (v21 = n62.f9910d) != null) {
            v21.m7561d(interfaceC2015cR);
            return v21;
        }
        V21 m5177r0 = m5177r0();
        m5177r0.m7561d(interfaceC2015cR);
        return m5177r0;
    }
}

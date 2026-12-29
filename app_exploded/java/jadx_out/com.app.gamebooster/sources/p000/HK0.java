package p000;

import androidx.compose.p003ui.node.LayoutNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collection;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HK0 implements InterfaceC10608dO1 {

    /* renamed from: w */
    public static final PH1 f5630w = AbstractC13263th0.m34688H(new C0546IG(14, 0), new SB0(3));

    /* renamed from: a */
    public final C1093QO f5631a;

    /* renamed from: b */
    public boolean f5632b;

    /* renamed from: c */
    public C13699wK0 f5633c;

    /* renamed from: d */
    public final C14186zK0 f5634d;

    /* renamed from: e */
    public final C9433Ol1 f5635e;

    /* renamed from: f */
    public final C13167t31 f5636f;

    /* renamed from: g */
    public float f5637g;

    /* renamed from: h */
    public final C0354FP f5638h;

    /* renamed from: i */
    public final boolean f5639i;

    /* renamed from: j */
    public LayoutNode f5640j;

    /* renamed from: k */
    public final EK0 f5641k;

    /* renamed from: l */
    public final C7911pl f5642l;

    /* renamed from: m */
    public final BL0 f5643m;

    /* renamed from: n */
    public final C13893xZ1 f5644n;

    /* renamed from: o */
    public final SL0 f5645o;

    /* renamed from: p */
    public final Q71 f5646p;

    /* renamed from: q */
    public final PL0 f5647q;

    /* renamed from: r */
    public final V31 f5648r;

    /* renamed from: s */
    public final V31 f5649s;

    /* renamed from: t */
    public final C9433Ol1 f5650t;

    /* renamed from: u */
    public final C9433Ol1 f5651u;

    /* renamed from: v */
    public final C10251bA2 f5652v;

    public HK0(int i, int i2) {
        C1093QO c1093qo = new C1093QO();
        c1093qo.f12432a = -1;
        c1093qo.f12436e = new X31(new RL0[16]);
        c1093qo.f12434c = -1;
        this.f5631a = c1093qo;
        this.f5634d = new C14186zK0(i, i2, 0);
        this.f5635e = new C9433Ol1(KK0.f7862a, Y81.f18282g);
        this.f5636f = new C13167t31();
        this.f5638h = new C0354FP(new C7507k0(this, 22));
        this.f5639i = true;
        this.f5641k = new EK0(this, 0);
        this.f5642l = new C7911pl();
        this.f5643m = new BL0();
        this.f5644n = new C13893xZ1(20);
        this.f5645o = new SL0(new DK0(this, i));
        this.f5646p = new Q71(this);
        this.f5647q = new PL0();
        this.f5648r = AbstractC11621je0.m31688p();
        this.f5649s = AbstractC11621je0.m31688p();
        Boolean bool = Boolean.FALSE;
        this.f5650t = AbstractC11621je0.m31648I(bool);
        this.f5651u = AbstractC11621je0.m31648I(bool);
        this.f5652v = new C10251bA2(19);
    }

    /* renamed from: i */
    public static Object m3053i(HK0 hk0, int i, P32 p32) {
        hk0.getClass();
        Object mo2272b = hk0.mo2272b(Z31.f18970a, new GK0(hk0, i, null), p32);
        return mo2272b == EnumC1281TG.f14601a ? mo2272b : Ti2.f14964a;
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: a */
    public final boolean mo2271a() {
        return this.f5638h.mo2271a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r5.f5638h.mo2272b(r6, r7, r0) != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (r5.f5642l.m33400d(r0) == r1) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // p000.InterfaceC10608dO1
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo2272b(p000.Z31 r6, kotlin.jvm.functions.Function2 r7, p000.AbstractC0017AF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof p000.FK0
            if (r0 == 0) goto L13
            r0 = r8
            FK0 r0 = (p000.FK0) r0
            int r1 = r0.f4161j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4161j = r1
            goto L18
        L13:
            FK0 r0 = new FK0
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f4159h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f4161j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)
            goto L6c
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            P32 r6 = r0.f4158g
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            Z31 r6 = r0.f4157f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L5c
        L3d:
            p000.AbstractC13426uh0.m34954S(r8)
            Ol1 r8 = r5.f5635e
            java.lang.Object r8 = r8.getValue()
            wK0 r2 = p000.KK0.f7862a
            if (r8 != r2) goto L5c
            r0.f4157f = r6
            r8 = r7
            P32 r8 = (p000.P32) r8
            r0.f4158g = r8
            r0.f4161j = r4
            pl r8 = r5.f5642l
            java.lang.Object r8 = r8.m33400d(r0)
            if (r8 != r1) goto L5c
            goto L6b
        L5c:
            r8 = 0
            r0.f4157f = r8
            r0.f4158g = r8
            r0.f4161j = r3
            FP r8 = r5.f5638h
            java.lang.Object r6 = r8.mo2272b(r6, r7, r0)
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.HK0.mo2272b(Z31, kotlin.jvm.functions.Function2, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: c */
    public final boolean mo3054c() {
        return ((Boolean) this.f5651u.getValue()).booleanValue();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: d */
    public final boolean mo3055d() {
        return ((Boolean) this.f5650t.getValue()).booleanValue();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: e */
    public final float mo2273e(float f) {
        return this.f5638h.mo2273e(f);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: f */
    public final void m3056f(C13699wK0 c13699wK0, boolean z, boolean z2) {
        C13862xK0 c13862xK0;
        C13862xK0 c13862xK02;
        ?? r0 = c13699wK0.f59658m;
        int i = c13699wK0.f59661p;
        int i2 = c13699wK0.f59647b;
        C14024yK0 c14024yK0 = c13699wK0.f59646a;
        this.f5645o.f13825e = r0.size();
        if (!z && this.f5632b) {
            this.f5633c = c13699wK0;
            return;
        }
        if (z) {
            this.f5632b = true;
        }
        this.f5637g -= c13699wK0.f59649d;
        this.f5635e.setValue(c13699wK0);
        this.f5651u.setValue(Boolean.valueOf(((c14024yK0 != null ? c14024yK0.f61029a : 0) == 0 && i2 == 0) ? false : true));
        this.f5650t.setValue(Boolean.valueOf(c13699wK0.f59648c));
        C14186zK0 c14186zK0 = this.f5634d;
        if (z2) {
            c14186zK0.getClass();
            if (!(((float) i2) >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
                AbstractC13634vw0.m35246c("scrollOffset should be non-negative");
            }
            c14186zK0.f61776c.m4511i(i2);
        } else {
            c14186zK0.getClass();
            c14186zK0.f61778e = (c14024yK0 == null || (c13862xK02 = (C13862xK0) AbstractC7626li.m32304w0(c14024yK0.f61030b)) == null) ? null : c13862xK02.f60280b;
            if (c14186zK0.f61777d || i > 0) {
                c14186zK0.f61777d = true;
                if (!(((float) i2) >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
                    AbstractC13634vw0.m35246c("scrollOffset should be non-negative (" + i2 + ')');
                }
                c14186zK0.m36304a((c14024yK0 == null || (c13862xK0 = (C13862xK0) AbstractC7626li.m32304w0(c14024yK0.f61030b)) == null) ? 0 : c13862xK0.f60279a, i2);
            }
            if (this.f5639i) {
                C1093QO c1093qo = this.f5631a;
                X31 x31 = (X31) c1093qo.f12436e;
                int i3 = c1093qo.f12432a;
                boolean z3 = c1093qo.f12433b;
                if (i3 != -1 && !((Collection) r0).isEmpty() && i3 != C1093QO.m6010c(c13699wK0, z3)) {
                    c1093qo.f12432a = -1;
                    Object[] objArr = x31.f17378a;
                    int i4 = x31.f17380c;
                    for (int i5 = 0; i5 < i4; i5++) {
                        ((RL0) objArr[i5]).cancel();
                    }
                    x31.m8112h();
                }
                int i6 = c1093qo.f12434c;
                if (i6 != -1 && c1093qo.f12435d != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && i6 != i && !((Collection) r0).isEmpty()) {
                    int m6010c = C1093QO.m6010c(c13699wK0, c1093qo.f12435d < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    int m6008a = C1093QO.m6008a(c13699wK0, c1093qo.f12435d < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    if (m6008a >= 0 && m6008a < i && m6010c != c1093qo.f12432a && m6010c >= 0) {
                        c1093qo.f12432a = m6010c;
                        x31.m8112h();
                        x31.m8109d(x31.f17380c, this.f5646p.m5910z(m6010c));
                    }
                }
                c1093qo.f12434c = i;
            }
        }
        if (z) {
            this.f5652v.m10611W(c13699wK0.f59651f, c13699wK0.f59654i, c13699wK0.f59653h);
        }
    }

    /* renamed from: g */
    public final C13699wK0 m3057g() {
        return (C13699wK0) this.f5635e.getValue();
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: h */
    public final void m3058h(float f, C13699wK0 c13699wK0) {
        if (this.f5639i) {
            C1093QO c1093qo = this.f5631a;
            X31 x31 = (X31) c1093qo.f12436e;
            if (!((Collection) c13699wK0.f59658m).isEmpty()) {
                int i = 0;
                boolean z = f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                int m6010c = C1093QO.m6010c(c13699wK0, z);
                int m6008a = C1093QO.m6008a(c13699wK0, z);
                if (m6008a >= 0) {
                    EnumC8937Fg1 enumC8937Fg1 = c13699wK0.f59662q;
                    ?? r7 = c13699wK0.f59658m;
                    if (m6008a < c13699wK0.f59661p) {
                        if (m6010c != c1093qo.f12432a && m6010c >= 0) {
                            if (c1093qo.f12433b != z) {
                                Object[] objArr = x31.f17378a;
                                int i2 = x31.f17380c;
                                for (int i3 = 0; i3 < i2; i3++) {
                                    ((RL0) objArr[i3]).cancel();
                                }
                            }
                            c1093qo.f12433b = z;
                            c1093qo.f12432a = m6010c;
                            x31.m8112h();
                            x31.m8109d(x31.f17380c, this.f5646p.m5910z(m6010c));
                        }
                        if (z) {
                            C13862xK0 c13862xK0 = (C13862xK0) AbstractC8207tz.m34804Z0(r7);
                            if (((U51.m7229B(c13862xK0, enumC8937Fg1) + ((int) (enumC8937Fg1 == EnumC8937Fg1.f4454a ? c13862xK0.f60292n & 4294967295L : c13862xK0.f60292n >> 32))) + c13699wK0.f59664s) - c13699wK0.f59660o < (-f)) {
                                Object[] objArr2 = x31.f17378a;
                                int i4 = x31.f17380c;
                                while (i < i4) {
                                    ((RL0) objArr2[i]).mo6343a();
                                    i++;
                                }
                            }
                        } else if (c13699wK0.f59659n - U51.m7229B((C13862xK0) AbstractC8207tz.m34795Q0(r7), enumC8937Fg1) < f) {
                            Object[] objArr3 = x31.f17378a;
                            int i5 = x31.f17380c;
                            while (i < i5) {
                                ((RL0) objArr3[i]).mo6343a();
                                i++;
                            }
                        }
                    }
                }
            }
            c1093qo.f12435d = f;
        }
    }
}

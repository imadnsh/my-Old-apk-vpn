package p000;

import android.view.autofill.AutofillValue;

/* renamed from: zG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8558zG extends AbstractC0766LQ implements OP1 {

    /* renamed from: c */
    public Md2 f61725c;

    /* renamed from: d */
    public B82 f61726d;

    /* renamed from: e */
    public C10768eN0 f61727e;

    /* renamed from: f */
    public boolean f61728f;

    /* renamed from: g */
    public boolean f61729g;

    /* renamed from: h */
    public InterfaceC13578vd1 f61730h;

    /* renamed from: i */
    public C12694q82 f61731i;

    /* renamed from: j */
    public C10038Zr0 f61732j;

    /* renamed from: k */
    public C10002Za0 f61733k;

    /* renamed from: u0 */
    public static void m36301u0(C10768eN0 c10768eN0, String str, boolean z) {
        if (z) {
            R82 r82 = c10768eN0.f44051e;
            C7459jG c7459jG = c10768eN0.f44068v;
            if (r82 == null) {
                int length = str.length();
                c7459jG.invoke(new B82(str, AbstractC10369bv2.m10785g(length, length), 4));
            } else {
                B82 m29961j = c10768eN0.f44050d.m29961j(Uv2.m7484S(new C1228SQ(), new C0078BA(str, 1)));
                r82.m6251a(null, m29961j);
                c7459jG.invoke(m29961j);
            }
        }
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        boolean z = this.f61729g;
        C8380wd c8380wd = this.f61726d.f882a;
        InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
        XP1 xp1 = UP1.f15397E;
        InterfaceC12711qF0[] interfaceC12711qF0Arr2 = WP1.f16935a;
        InterfaceC12711qF0 interfaceC12711qF0 = interfaceC12711qF0Arr2[18];
        yp1.mo100a(xp1, c8380wd);
        C8380wd c8380wd2 = this.f61725c.f9460a;
        XP1 xp12 = UP1.f15398F;
        InterfaceC12711qF0 interfaceC12711qF02 = interfaceC12711qF0Arr2[19];
        yp1.mo100a(xp12, c8380wd2);
        long j = this.f61726d.f883b;
        XP1 xp13 = UP1.f15399G;
        InterfaceC12711qF0 interfaceC12711qF03 = interfaceC12711qF0Arr2[20];
        yp1.mo100a(xp13, new C13512v92(j));
        C1273T8 c1273t8 = C14046yV0.f61206q;
        XP1 xp14 = UP1.f15426r;
        InterfaceC12711qF0 interfaceC12711qF04 = interfaceC12711qF0Arr2[9];
        yp1.mo100a(xp14, c1273t8);
        C8483y9 c8483y9 = new C8483y9(AutofillValue.forText(this.f61726d.f882a));
        XP1 xp15 = UP1.f15427s;
        InterfaceC12711qF0 interfaceC12711qF05 = interfaceC12711qF0Arr2[10];
        yp1.mo100a(xp15, c8483y9);
        yp1.mo100a(JP1.f7112h, new C8543z2(null, new C8426xG(this, 0)));
        int i = this.f61732j.f19646d;
        if (i == 6) {
            InterfaceC6747iF.f47009a.getClass();
            WP1.m7940c(yp1, C6616gF.f45458d);
        } else if (i == 7 || i == 8) {
            InterfaceC6747iF.f47009a.getClass();
            WP1.m7940c(yp1, C6616gF.f45457c);
        } else if (i == 4) {
            InterfaceC6747iF.f47009a.getClass();
            WP1.m7940c(yp1, C6616gF.f45476v);
        }
        boolean z2 = this.f61728f;
        Ti2 ti2 = Ti2.f14964a;
        if (!z2) {
            yp1.mo100a(UP1.f15417i, ti2);
        }
        if (z) {
            yp1.mo100a(UP1.f15403K, ti2);
        }
        boolean z3 = this.f61728f;
        XP1 xp16 = UP1.f15406N;
        InterfaceC12711qF0 interfaceC12711qF06 = interfaceC12711qF0Arr2[26];
        yp1.mo100a(xp16, Boolean.valueOf(z3));
        WP1.m7938a(yp1, new C8426xG(this, 1));
        int i2 = 2;
        if (z3) {
            yp1.mo100a(JP1.f7115k, new C8543z2(null, new C8426xG(this, i2)));
            yp1.mo100a(JP1.f7119o, new C8543z2(null, new C8426xG(this, yp1)));
        }
        yp1.mo100a(JP1.f7114j, new C8543z2(null, new C8490yG(this, 0)));
        int i3 = this.f61732j.f19647e;
        C8357wG c8357wG = new C8357wG(this, 6);
        yp1.mo100a(UP1.f15400H, new C9984Yr0(i3));
        yp1.mo100a(JP1.f7120p, new C8543z2(null, c8357wG));
        yp1.mo100a(JP1.f7106b, new C8543z2(null, new C8357wG(this, 7)));
        yp1.mo100a(JP1.f7107c, new C8543z2(null, new C8357wG(this, 1)));
        if (!C13512v92.m35088c(this.f61726d.f883b) && !z) {
            yp1.mo100a(JP1.f7121q, new C8543z2(null, new C8357wG(this, 2)));
            if (this.f61728f) {
                yp1.mo100a(JP1.f7122r, new C8543z2(null, new C8357wG(this, 3)));
            }
        }
        if (this.f61728f) {
            yp1.mo100a(JP1.f7123s, new C8543z2(null, new C8357wG(this, 5)));
        }
    }

    @Override // p000.OP1
    /* renamed from: q0 */
    public final boolean mo5200q0() {
        return true;
    }
}

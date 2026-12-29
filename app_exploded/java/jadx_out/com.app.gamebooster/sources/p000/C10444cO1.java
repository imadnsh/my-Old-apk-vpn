package p000;

import android.os.Build;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.EdgeEffect;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collection;

/* renamed from: cO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10444cO1 extends AbstractC7743nW implements TF0, OP1 {

    /* renamed from: A */
    public final C0990Op f22480A;

    /* renamed from: B */
    public final C11612jb0 f22481B;

    /* renamed from: C */
    public final C1083QE f22482C;

    /* renamed from: D */
    public C2025ca f22483D;

    /* renamed from: E */
    public C10281bO1 f22484E;

    /* renamed from: F */
    public C2018cT f22485F;

    /* renamed from: u */
    public C8083s9 f22486u;

    /* renamed from: v */
    public InterfaceC10083a90 f22487v;

    /* renamed from: w */
    public final C13505v71 f22488w;

    /* renamed from: x */
    public final MN1 f22489x;

    /* renamed from: y */
    public final C7672mO f22490y;

    /* renamed from: z */
    public final C11912lO1 f22491z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [LQ, cO1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [a90] */
    public C10444cO1(C8083s9 c8083s9, InterfaceC0657Jq interfaceC0657Jq, InterfaceC10083a90 interfaceC10083a90, InterfaceC13004s31 interfaceC13004s31, EnumC8937Fg1 enumC8937Fg1, InterfaceC10608dO1 interfaceC10608dO1, boolean z, boolean z2) {
        super(RN1.f13074a, z, interfaceC13004s31, enumC8937Fg1);
        this.f22486u = c8083s9;
        this.f22487v = interfaceC10083a90;
        C13505v71 c13505v71 = new C13505v71();
        this.f22488w = c13505v71;
        MN1 mn1 = new MN1();
        mn1.f9307a = z;
        m4337r0(mn1);
        this.f22489x = mn1;
        C7672mO c7672mO = new C7672mO(new C7529kM(new CY1((InterfaceC2015cR) RN1.f13077d)));
        this.f22490y = c7672mO;
        C8083s9 c8083s92 = this.f22486u;
        ?? r1 = this.f22487v;
        C11912lO1 c11912lO1 = new C11912lO1(interfaceC10608dO1, c8083s92, r1 == 0 ? c7672mO : r1, enumC8937Fg1, z2, c13505v71, this, new TN1(this, 0));
        this.f22491z = c11912lO1;
        C0990Op c0990Op = new C0990Op(c11912lO1, z, 8);
        this.f22480A = c0990Op;
        C11612jb0 c11612jb0 = new C11612jb0(2, 10, null);
        m4337r0(c11612jb0);
        this.f22481B = c11612jb0;
        C1083QE c1083qe = new C1083QE(enumC8937Fg1, c11912lO1, z2, interfaceC0657Jq, new TN1(this, 1));
        m4337r0(c1083qe);
        this.f22482C = c1083qe;
        m4337r0(new C14156z71(c0990Op, c13505v71));
        C0453Gq c0453Gq = new C0453Gq();
        c0453Gq.f5296a = c1083qe;
        m4337r0(c0453Gq);
    }

    @Override // p000.AbstractC7743nW
    /* renamed from: D0 */
    public final void mo11030D0(long j) {
    }

    @Override // p000.AbstractC7743nW
    /* renamed from: E0 */
    public final void mo11031E0(C1557XV c1557xv) {
        AbstractC13263th0.m34687G(this.f22488w.m35082c(), null, null, new WN1(c1557xv, this, null), 3);
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        if (this.f53253e && (this.f22483D == null || this.f22484E == null)) {
            this.f22483D = new C2025ca(this, 11);
            this.f22484E = new C10281bO1(this, null);
        }
        C2025ca c2025ca = this.f22483D;
        if (c2025ca != null) {
            InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
            yp1.mo100a(JP1.f7108d, new C8543z2(null, c2025ca));
        }
        C10281bO1 c10281bO1 = this.f22484E;
        if (c10281bO1 != null) {
            InterfaceC12711qF0[] interfaceC12711qF0Arr2 = WP1.f16935a;
            yp1.mo100a(JP1.f7109e, c10281bO1);
        }
    }

    @Override // p000.AbstractC7743nW
    /* renamed from: J0 */
    public final boolean mo11032J0() {
        C11912lO1 c11912lO1 = this.f22491z;
        if (c11912lO1.f51537a.mo2271a()) {
            return true;
        }
        C8083s9 c8083s9 = c11912lO1.f51538b;
        if (c8083s9 == null) {
            return false;
        }
        C1299TY c1299ty = c8083s9.f56730c;
        EdgeEffect edgeEffect = c1299ty.f14779d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? AbstractC8381we.m35487c(edgeEffect) : 0.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = c1299ty.f14780e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? AbstractC8381we.m35487c(edgeEffect2) : 0.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = c1299ty.f14781f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? AbstractC8381we.m35487c(edgeEffect3) : 0.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = c1299ty.f14782g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? AbstractC8381we.m35487c(edgeEffect4) : 0.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        return false;
    }

    @Override // p000.TF0
    /* renamed from: L */
    public final boolean mo6984L(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: M0 */
    public final void m11033M0(C8083s9 c8083s9, InterfaceC0657Jq interfaceC0657Jq, InterfaceC10083a90 interfaceC10083a90, InterfaceC13004s31 interfaceC13004s31, EnumC8937Fg1 enumC8937Fg1, InterfaceC10608dO1 interfaceC10608dO1, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = true;
        boolean z5 = false;
        if (this.f53253e != z) {
            this.f22480A.f11155b = z;
            this.f22489x.f9307a = z;
            z3 = true;
        } else {
            z3 = false;
        }
        InterfaceC10083a90 interfaceC10083a902 = interfaceC10083a90 == null ? this.f22490y : interfaceC10083a90;
        C11912lO1 c11912lO1 = this.f22491z;
        if (!AbstractC10379bz0.m10859k(c11912lO1.f51537a, interfaceC10608dO1)) {
            c11912lO1.f51537a = interfaceC10608dO1;
            z5 = true;
        }
        c11912lO1.f51538b = c8083s9;
        if (c11912lO1.f51540d != enumC8937Fg1) {
            c11912lO1.f51540d = enumC8937Fg1;
            z5 = true;
        }
        if (c11912lO1.f51541e != z2) {
            c11912lO1.f51541e = z2;
        } else {
            z4 = z5;
        }
        c11912lO1.f51539c = interfaceC10083a902;
        c11912lO1.f51542f = this.f22488w;
        C1083QE c1083qe = this.f22482C;
        c1083qe.f12335a = enumC8937Fg1;
        c1083qe.f12337c = z2;
        c1083qe.f12338d = interfaceC0657Jq;
        this.f22486u = c8083s9;
        this.f22487v = interfaceC10083a90;
        NL1 nl1 = RN1.f13074a;
        EnumC8937Fg1 enumC8937Fg12 = c11912lO1.f51540d;
        EnumC8937Fg1 enumC8937Fg13 = EnumC8937Fg1.f4454a;
        if (enumC8937Fg12 != enumC8937Fg13) {
            enumC8937Fg13 = EnumC8937Fg1.f4455b;
        }
        m32737L0(nl1, z, interfaceC13004s31, enumC8937Fg13, z4);
        if (z3) {
            this.f22483D = null;
            this.f22484E = null;
            IK1.m3494s0(this).m9467H();
        }
    }

    @Override // p000.TF0
    /* renamed from: T */
    public final boolean mo6985T(KeyEvent keyEvent) {
        long floatToRawIntBits;
        int floatToRawIntBits2;
        if (!this.f53253e) {
            return false;
        }
        if ((!LF0.m4323a(QF0.m5950D(keyEvent), LF0.f8531D) && !LF0.m4323a(AbstractC0677K8.m4030i(keyEvent.getKeyCode()), LF0.f8530C)) || QF0.m5952F(keyEvent) != 2 || keyEvent.isCtrlPressed()) {
            return false;
        }
        EnumC8937Fg1 enumC8937Fg1 = this.f22491z.f51540d;
        EnumC8937Fg1 enumC8937Fg12 = EnumC8937Fg1.f4454a;
        C1083QE c1083qe = this.f22482C;
        if (enumC8937Fg1 == enumC8937Fg12) {
            int i = (int) (c1083qe.f12342h & 4294967295L);
            float f = LF0.m4323a(AbstractC0677K8.m4030i(keyEvent.getKeyCode()), LF0.f8530C) ? i : -i;
            floatToRawIntBits = Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            floatToRawIntBits2 = Float.floatToRawIntBits(f);
        } else {
            int i2 = (int) (c1083qe.f12342h >> 32);
            floatToRawIntBits = Float.floatToRawIntBits(LF0.m4323a(AbstractC0677K8.m4030i(keyEvent.getKeyCode()), LF0.f8530C) ? i2 : -i2);
            floatToRawIntBits2 = Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new YN1(this, (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L), null), 3);
        return true;
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.util.List] */
    @Override // p000.AbstractC7743nW, p000.InterfaceC9927Xp1
    /* renamed from: m */
    public final void mo4505m(C9279Lp1 c9279Lp1, EnumC9387Np1 enumC9387Np1, long j) {
        ?? r0 = c9279Lp1.f8964a;
        ?? r10 = c9279Lp1.f8964a;
        int size = ((Collection) r0).size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (((Boolean) this.f53252d.invoke(new C10680dq1(((C9765Up1) r0.get(i)).f15752i))).booleanValue()) {
                super.mo4505m(c9279Lp1, enumC9387Np1, j);
                break;
            }
            i++;
        }
        if (this.f53253e) {
            if (enumC9387Np1 == EnumC9387Np1.f10455a && c9279Lp1.f8969f == 6) {
                if (this.f22485F == null) {
                    this.f22485F = new C2018cT(this.f22491z, new C0941O5(ViewConfiguration.get(H02.m2920U(this).getContext()), 4), new C8286vB(2, this, C10444cO1.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4, 1), IK1.m3494s0(this).f20688z);
                }
                C2018cT c2018cT = this.f22485F;
                if (c2018cT != null) {
                    InterfaceC1218SG coroutineScope = getCoroutineScope();
                    if (((C14217zZ1) c2018cT.f22513g) == null) {
                        c2018cT.f22513g = AbstractC13263th0.m34687G(coroutineScope, null, null, new C12512p21(c2018cT, null), 3);
                    }
                }
            }
            C2018cT c2018cT2 = this.f22485F;
            if (c2018cT2 == null || c9279Lp1.f8969f != 6) {
                return;
            }
            int size2 = ((Collection) r10).size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (((C9765Up1) r10.get(i2)).m7424b()) {
                    return;
                }
            }
            if (enumC9387Np1 == EnumC9387Np1.f10455a && c2018cT2.f22507a) {
                c2018cT2.m11044d(c9279Lp1);
                int size3 = ((Collection) r10).size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((C9765Up1) r10.get(i3)).m7423a();
                }
            }
            if (enumC9387Np1 == EnumC9387Np1.f10456b && !c2018cT2.f22507a && c2018cT2.m11044d(c9279Lp1)) {
                int size4 = ((Collection) r10).size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((C9765Up1) r10.get(i4)).m7423a();
                }
            }
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        if (isAttached()) {
            InterfaceC2015cR interfaceC2015cR = IK1.m3494s0(this).f20688z;
            C7672mO c7672mO = this.f22490y;
            c7672mO.getClass();
            c7672mO.f52449a = new C7529kM(new CY1(interfaceC2015cR));
        }
        C2018cT c2018cT = this.f22485F;
        if (c2018cT != null) {
            c2018cT.f22511e = IK1.m3494s0(this).f20688z;
        }
    }

    @Override // p000.InterfaceC0620JQ
    public final void onDensityChange() {
        mo4502V();
        if (isAttached()) {
            InterfaceC2015cR interfaceC2015cR = IK1.m3494s0(this).f20688z;
            C7672mO c7672mO = this.f22490y;
            c7672mO.getClass();
            c7672mO.f52449a = new C7529kM(new CY1(interfaceC2015cR));
        }
        C2018cT c2018cT = this.f22485F;
        if (c2018cT != null) {
            c2018cT.f22511e = IK1.m3494s0(this).f20688z;
        }
    }

    @Override // p000.AbstractC7743nW
    /* renamed from: y0 */
    public final Object mo11034y0(C7614lW c7614lW, C7680mW c7680mW) {
        Z31 z31 = Z31.f18971b;
        C11912lO1 c11912lO1 = this.f22491z;
        Object m32207f = c11912lO1.m32207f(z31, new VN1(c7614lW, c11912lO1, null), c7680mW);
        return m32207f == EnumC1281TG.f14601a ? m32207f : Ti2.f14964a;
    }
}

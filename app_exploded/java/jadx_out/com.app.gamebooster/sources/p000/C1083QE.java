package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: QE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1083QE extends AbstractC11039g11 implements InterfaceC0882NC, TI0 {

    /* renamed from: a */
    public EnumC8937Fg1 f12335a;

    /* renamed from: b */
    public final C11912lO1 f12336b;

    /* renamed from: c */
    public boolean f12337c;

    /* renamed from: d */
    public InterfaceC0657Jq f12338d;

    /* renamed from: e */
    public final TN1 f12339e;

    /* renamed from: g */
    public boolean f12341g;

    /* renamed from: i */
    public boolean f12343i;

    /* renamed from: f */
    public final C13316ty2 f12340f = new C13316ty2(6);

    /* renamed from: h */
    public long f12342h = 0;

    public C1083QE(EnumC8937Fg1 enumC8937Fg1, C11912lO1 c11912lO1, boolean z, InterfaceC0657Jq interfaceC0657Jq, TN1 tn1) {
        this.f12335a = enumC8937Fg1;
        this.f12336b = c11912lO1;
        this.f12337c = z;
        this.f12338d = interfaceC0657Jq;
        this.f12339e = tn1;
    }

    /* renamed from: r0 */
    public static final float m5943r0(C1083QE c1083qe, InterfaceC0657Jq interfaceC0657Jq, long j) {
        C11403iE1 c11403iE1;
        int compare;
        if (C9024Gx0.m2832a(c1083qe.f12342h, 0L)) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        X31 x31 = (X31) c1083qe.f12340f.f58126a;
        int i = x31.f17380c - 1;
        Object[] objArr = x31.f17378a;
        if (i < objArr.length) {
            c11403iE1 = null;
            while (true) {
                if (i < 0) {
                    break;
                }
                C11403iE1 c11403iE12 = (C11403iE1) ((C0885NE) objArr[i]).f9989a.invoke();
                if (c11403iE12 != null) {
                    long m30268c = c11403iE12.m30268c();
                    long m2931c0 = H02.m2931c0(c1083qe.f12342h);
                    int ordinal = c1083qe.f12335a.ordinal();
                    if (ordinal == 0) {
                        compare = Float.compare(Float.intBitsToFloat((int) (m30268c & 4294967295L)), Float.intBitsToFloat((int) (m2931c0 & 4294967295L)));
                    } else {
                        if (ordinal != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        compare = Float.compare(Float.intBitsToFloat((int) (m30268c >> 32)), Float.intBitsToFloat((int) (m2931c0 >> 32)));
                    }
                    if (compare <= 0) {
                        c11403iE1 = c11403iE12;
                    } else if (c11403iE1 == null) {
                        c11403iE1 = c11403iE12;
                    }
                }
                i--;
            }
        } else {
            c11403iE1 = null;
        }
        if (c11403iE1 == null) {
            C11403iE1 c11403iE13 = c1083qe.f12341g ? (C11403iE1) c1083qe.f12339e.invoke() : null;
            if (c11403iE13 == null) {
                return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            c11403iE1 = c11403iE13;
        }
        long m2931c02 = H02.m2931c0(c1083qe.f12342h);
        int ordinal2 = c1083qe.f12335a.ordinal();
        if (ordinal2 == 0) {
            float f = c11403iE1.f47006b;
            return interfaceC0657Jq.mo3910a(f - ((int) (j & 4294967295L)), c11403iE1.f47008d - f, Float.intBitsToFloat((int) (m2931c02 & 4294967295L)));
        }
        if (ordinal2 != 1) {
            throw new NoWhenBranchMatchedException();
        }
        float f2 = c11403iE1.f47005a;
        return interfaceC0657Jq.mo3910a(f2 - ((int) (j >> 32)), c11403iE1.f47007c - f2, Float.intBitsToFloat((int) (m2931c02 >> 32)));
    }

    /* renamed from: s0 */
    public static boolean m5944s0(C1083QE c1083qe, C11403iE1 c11403iE1, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = c1083qe.f12342h;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long m5946u0 = c1083qe.m5946u0(c11403iE1, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (m5946u0 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (m5946u0 & 4294967295L))) <= 0.5f;
    }

    @Override // p000.TI0
    /* renamed from: f */
    public final void mo4503f(long j) {
        int m10869u;
        long j2;
        long j3;
        long j4;
        long j5 = this.f12342h;
        this.f12342h = j;
        int ordinal = this.f12335a.ordinal();
        if (ordinal == 0) {
            m10869u = AbstractC10379bz0.m10869u((int) (j & 4294967295L), (int) (j5 & 4294967295L));
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            m10869u = AbstractC10379bz0.m10869u((int) (j >> 32), (int) (j5 >> 32));
        }
        if (m10869u >= 0) {
            return;
        }
        if (this.f12337c) {
            j2 = 0;
        } else {
            if (this.f12335a == EnumC8937Fg1.f4454a) {
                j3 = 0 << 32;
                j4 = ((int) (j5 & 4294967295L)) - ((int) (j & 4294967295L));
            } else {
                j3 = (((int) (j5 >> 32)) - ((int) (j >> 32))) << 32;
                j4 = 0;
            }
            j2 = j3 | (j4 & 4294967295L);
        }
        long j6 = j2;
        C11403iE1 c11403iE1 = (C11403iE1) this.f12339e.invoke();
        if (c11403iE1 == null || this.f12343i || this.f12341g || !m5944s0(this, c11403iE1, j5, 0L, 2) || m5944s0(this, c11403iE1, 0L, j6, 1)) {
            return;
        }
        this.f12341g = true;
        m5945t0(j6);
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    /* renamed from: t0 */
    public final void m5945t0(long j) {
        InterfaceC0657Jq interfaceC0657Jq = this.f12338d;
        if (interfaceC0657Jq == null) {
            interfaceC0657Jq = (InterfaceC0657Jq) AbstractC10379bz0.m10819B(this, AbstractC0794Lq.f8972a);
        }
        InterfaceC0657Jq interfaceC0657Jq2 = interfaceC0657Jq;
        if (this.f12343i) {
            AbstractC13634vw0.m35246c("launchAnimation called when previous animation was running");
        }
        InterfaceC0657Jq interfaceC0657Jq3 = this.f12338d;
        if (interfaceC0657Jq3 == null) {
            interfaceC0657Jq3 = (InterfaceC0657Jq) AbstractC10379bz0.m10819B(this, AbstractC0794Lq.f8972a);
        }
        interfaceC0657Jq3.getClass();
        InterfaceC0657Jq.f7452a.getClass();
        AbstractC13263th0.m34687G(getCoroutineScope(), null, EnumC1408VG.f16170d, new C1016PE(this, new C12293nk2(C0582Iq.f6625b), interfaceC0657Jq2, j, null), 1);
    }

    /* renamed from: u0 */
    public final long m5946u0(C11403iE1 c11403iE1, long j, long j2) {
        long j3;
        long j4;
        long m2931c0 = H02.m2931c0(j);
        int ordinal = this.f12335a.ordinal();
        if (ordinal == 0) {
            InterfaceC0657Jq interfaceC0657Jq = this.f12338d;
            if (interfaceC0657Jq == null) {
                interfaceC0657Jq = (InterfaceC0657Jq) AbstractC10379bz0.m10819B(this, AbstractC0794Lq.f8972a);
            }
            float f = c11403iE1.f47006b;
            float mo3910a = interfaceC0657Jq.mo3910a(f - ((int) (j2 & 4294967295L)), c11403iE1.f47008d - f, Float.intBitsToFloat((int) (m2931c0 & 4294967295L)));
            long floatToRawIntBits = Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            long floatToRawIntBits2 = Float.floatToRawIntBits(mo3910a);
            j3 = floatToRawIntBits << 32;
            j4 = floatToRawIntBits2 & 4294967295L;
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC0657Jq interfaceC0657Jq2 = this.f12338d;
            if (interfaceC0657Jq2 == null) {
                interfaceC0657Jq2 = (InterfaceC0657Jq) AbstractC10379bz0.m10819B(this, AbstractC0794Lq.f8972a);
            }
            float f2 = c11403iE1.f47005a;
            j3 = Float.floatToRawIntBits(interfaceC0657Jq2.mo3910a(f2 - ((int) (j2 >> 32)), c11403iE1.f47007c - f2, Float.intBitsToFloat((int) (m2931c0 >> 32)))) << 32;
            j4 = Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & 4294967295L;
        }
        return j3 | j4;
    }
}

package p000;

import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p003ui.input.pointer.PointerInputResetException;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z32 extends AbstractC11039g11 implements InterfaceC9981Yp1, InterfaceC2015cR, InterfaceC9927Xp1 {

    /* renamed from: a */
    public Object f18974a;

    /* renamed from: b */
    public Object f18975b;

    /* renamed from: c */
    public P32 f18976c;

    /* renamed from: d */
    public PointerInputEventHandler f18977d;

    /* renamed from: e */
    public C14217zZ1 f18978e;

    /* renamed from: f */
    public C9279Lp1 f18979f = S32.f13612a;

    /* renamed from: g */
    public final X31 f18980g;

    /* renamed from: h */
    public final X31 f18981h;

    /* renamed from: i */
    public final X31 f18982i;

    /* renamed from: j */
    public C9279Lp1 f18983j;

    /* renamed from: k */
    public long f18984k;

    public Z32(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        this.f18974a = obj;
        this.f18975b = obj2;
        this.f18977d = pointerInputEventHandler;
        X31 x31 = new X31(new X32[16]);
        this.f18980g = x31;
        this.f18981h = x31;
        this.f18982i = new X31(new X32[16]);
        this.f18984k = 0L;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p000.InterfaceC9927Xp1
    /* renamed from: V */
    public final void mo4502V() {
        C9279Lp1 c9279Lp1 = this.f18983j;
        if (c9279Lp1 == null) {
            return;
        }
        ?? r1 = c9279Lp1.f8964a;
        int size = ((Collection) r1).size();
        for (int i = 0; i < size; i++) {
            if (((C9765Up1) r1.get(i)).f15747d) {
                ArrayList arrayList = new ArrayList(r1.size());
                int size2 = ((Collection) r1).size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C9765Up1 c9765Up1 = (C9765Up1) r1.get(i2);
                    long j = c9765Up1.f15744a;
                    long j2 = c9765Up1.f15746c;
                    long j3 = c9765Up1.f15745b;
                    float f = c9765Up1.f15748e;
                    boolean z = c9765Up1.f15747d;
                    arrayList.add(new C9765Up1(j, j3, j2, false, f, j3, j2, z, z, c9765Up1.f15752i, 0L));
                }
                C9279Lp1 c9279Lp12 = new C9279Lp1(arrayList, null);
                this.f18979f = c9279Lp12;
                m8800s0(c9279Lp12, EnumC9387Np1.f10455a);
                m8800s0(c9279Lp12, EnumC9387Np1.f10456b);
                m8800s0(c9279Lp12, EnumC9387Np1.f10457c);
                this.f18983j = null;
                return;
            }
        }
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return IK1.m3494s0(this).f20688z.mo498d0();
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return IK1.m3494s0(this).f20688z.getDensity();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p000.InterfaceC9927Xp1
    /* renamed from: m */
    public final void mo4505m(C9279Lp1 c9279Lp1, EnumC9387Np1 enumC9387Np1, long j) {
        this.f18984k = j;
        if (enumC9387Np1 == EnumC9387Np1.f10455a) {
            this.f18979f = c9279Lp1;
        }
        if (this.f18978e == null) {
            this.f18978e = AbstractC13263th0.m34687G(getCoroutineScope(), null, EnumC1408VG.f16170d, new Y32(this, null), 1);
        }
        m8800s0(c9279Lp1, enumC9387Np1);
        ?? r5 = c9279Lp1.f8964a;
        int size = ((Collection) r5).size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c9279Lp1 = null;
                break;
            } else if (!AbstractC12586pY0.m33281i((C9765Up1) r5.get(i))) {
                break;
            } else {
                i++;
            }
        }
        this.f18983j = c9279Lp1;
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: n0 */
    public final void mo8277n0() {
        m8801t0();
    }

    @Override // p000.InterfaceC0620JQ
    public final void onDensityChange() {
        m8801t0();
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        m8801t0();
        super.onDetach();
    }

    /* renamed from: r0 */
    public final Object m8799r0(Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        X32 x32 = new X32(this, c7770nu);
        synchronized (this.f18981h) {
            this.f18980g.m8107b(x32);
            new C10112aL1(AbstractC10369bv2.m10803y(AbstractC10369bv2.m10795q(x32, x32, function2)), EnumC1281TG.f14601a).resumeWith(Ti2.f14964a);
        }
        c7770nu.m32865v(new C9739Uc1(x32, 9));
        return c7770nu.m32862s();
    }

    /* renamed from: s0 */
    public final void m8800s0(C9279Lp1 c9279Lp1, EnumC9387Np1 enumC9387Np1) {
        C7770nu c7770nu;
        C7770nu c7770nu2;
        synchronized (this.f18981h) {
            X31 x31 = this.f18982i;
            x31.m8108c(x31.f17380c, this.f18980g);
        }
        try {
            int ordinal = enumC9387Np1.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    X31 x312 = this.f18982i;
                    int i = x312.f17380c - 1;
                    Object[] objArr = x312.f17378a;
                    if (i < objArr.length) {
                        while (i >= 0) {
                            X32 x32 = (X32) objArr[i];
                            if (enumC9387Np1 == x32.f17384d && (c7770nu2 = x32.f17383c) != null) {
                                x32.f17383c = null;
                                c7770nu2.resumeWith(c9279Lp1);
                            }
                            i--;
                        }
                    }
                    this.f18982i.m8112h();
                }
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            X31 x313 = this.f18982i;
            Object[] objArr2 = x313.f17378a;
            int i2 = x313.f17380c;
            for (int i3 = 0; i3 < i2; i3++) {
                X32 x322 = (X32) objArr2[i3];
                if (enumC9387Np1 == x322.f17384d && (c7770nu = x322.f17383c) != null) {
                    x322.f17383c = null;
                    c7770nu.resumeWith(c9279Lp1);
                }
            }
            this.f18982i.m8112h();
        } catch (Throwable th) {
            this.f18982i.m8112h();
            throw th;
        }
    }

    /* renamed from: t0 */
    public final void m8801t0() {
        C14217zZ1 c14217zZ1 = this.f18978e;
        if (c14217zZ1 != null) {
            c14217zZ1.mo32635u(new PointerInputResetException());
            this.f18978e = null;
        }
    }
}

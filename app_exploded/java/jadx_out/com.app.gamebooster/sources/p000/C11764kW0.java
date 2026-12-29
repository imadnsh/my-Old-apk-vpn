package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.IOException;

/* renamed from: kW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11764kW0 implements InterfaceC12094mY0, InterfaceC11931lY0 {

    /* renamed from: a */
    public final C12912rY0 f50885a;

    /* renamed from: b */
    public final long f50886b;

    /* renamed from: c */
    public final C1091QM f50887c;

    /* renamed from: d */
    public InterfaceC13238tY0 f50888d;

    /* renamed from: e */
    public InterfaceC12094mY0 f50889e;

    /* renamed from: f */
    public InterfaceC11931lY0 f50890f;

    /* renamed from: g */
    public boolean f50891g;

    /* renamed from: h */
    public long f50892h = C1848C.TIME_UNSET;

    public C11764kW0(C12912rY0 c12912rY0, C1091QM c1091qm, long j) {
        this.f50885a = c12912rY0;
        this.f50887c = c1091qm;
        this.f50886b = j;
    }

    /* renamed from: a */
    public final void m31968a(C12912rY0 c12912rY0) {
        long j = this.f50892h;
        if (j == C1848C.TIME_UNSET) {
            j = this.f50886b;
        }
        InterfaceC12094mY0 mo7024c = ((InterfaceC13238tY0) Assertions.checkNotNull(this.f50888d)).mo7024c(c12912rY0, this.f50887c, j);
        this.f50889e = mo7024c;
        if (this.f50890f != null) {
            mo7024c.mo5009l(this, j);
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: b */
    public final long mo5004b(InterfaceC10558d40[] interfaceC10558d40Arr, boolean[] zArr, InterfaceC12397oL1[] interfaceC12397oL1Arr, boolean[] zArr2, long j) {
        long j2 = this.f50892h;
        long j3 = (j2 == C1848C.TIME_UNSET || j != this.f50886b) ? j : j2;
        this.f50892h = C1848C.TIME_UNSET;
        return ((InterfaceC12094mY0) Util.castNonNull(this.f50889e)).mo5004b(interfaceC10558d40Arr, zArr, interfaceC12397oL1Arr, zArr2, j3);
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        return ((InterfaceC12094mY0) Util.castNonNull(this.f50889e)).mo4485c();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: d */
    public final long mo5005d(long j, WO1 wo1) {
        return ((InterfaceC12094mY0) Util.castNonNull(this.f50889e)).mo5005d(j, wo1);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: f */
    public final long mo5006f(long j) {
        return ((InterfaceC12094mY0) Util.castNonNull(this.f50889e)).mo5006f(j);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: g */
    public final long mo5007g() {
        return ((InterfaceC12094mY0) Util.castNonNull(this.f50889e)).mo5007g();
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        InterfaceC12094mY0 interfaceC12094mY0 = this.f50889e;
        return interfaceC12094mY0 != null && interfaceC12094mY0.isLoading();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: j */
    public final void mo5008j() {
        try {
            InterfaceC12094mY0 interfaceC12094mY0 = this.f50889e;
            if (interfaceC12094mY0 != null) {
                interfaceC12094mY0.mo5008j();
                return;
            }
            InterfaceC13238tY0 interfaceC13238tY0 = this.f50888d;
            if (interfaceC13238tY0 != null) {
                interfaceC13238tY0.mo7025d();
            }
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: l */
    public final void mo5009l(InterfaceC11931lY0 interfaceC11931lY0, long j) {
        this.f50890f = interfaceC11931lY0;
        InterfaceC12094mY0 interfaceC12094mY0 = this.f50889e;
        if (interfaceC12094mY0 != null) {
            long j2 = this.f50892h;
            if (j2 == C1848C.TIME_UNSET) {
                j2 = this.f50886b;
            }
            interfaceC12094mY0.mo5009l(this, j2);
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: m */
    public final Vc2 mo5010m() {
        return ((InterfaceC12094mY0) Util.castNonNull(this.f50889e)).mo5010m();
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    public final boolean mo4491o(C12733qQ0 c12733qQ0) {
        InterfaceC12094mY0 interfaceC12094mY0 = this.f50889e;
        return interfaceC12094mY0 != null && interfaceC12094mY0.mo4491o(c12733qQ0);
    }

    @Override // p000.InterfaceC13060sQ1
    public final void onContinueLoadingRequested(InterfaceC13223tQ1 interfaceC13223tQ1) {
        ((InterfaceC11931lY0) Util.castNonNull(this.f50890f)).onContinueLoadingRequested(this);
    }

    @Override // p000.InterfaceC11931lY0
    public final void onPrepared(InterfaceC12094mY0 interfaceC12094mY0) {
        ((InterfaceC11931lY0) Util.castNonNull(this.f50890f)).onPrepared(this);
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        return ((InterfaceC12094mY0) Util.castNonNull(this.f50889e)).mo4492p();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: r */
    public final void mo5011r(long j, boolean z) {
        ((InterfaceC12094mY0) Util.castNonNull(this.f50889e)).mo5011r(j, z);
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
        ((InterfaceC12094mY0) Util.castNonNull(this.f50889e)).mo4495t(j);
    }
}

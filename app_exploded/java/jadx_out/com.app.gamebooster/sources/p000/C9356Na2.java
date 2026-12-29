package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;

/* renamed from: Na2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9356Na2 implements InterfaceC12094mY0, InterfaceC11931lY0 {

    /* renamed from: a */
    public final InterfaceC12094mY0 f10272a;

    /* renamed from: b */
    public final long f10273b;

    /* renamed from: c */
    public InterfaceC11931lY0 f10274c;

    public C9356Na2(InterfaceC12094mY0 interfaceC12094mY0, long j) {
        this.f10272a = interfaceC12094mY0;
        this.f10273b = j;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: b */
    public final long mo5004b(InterfaceC10558d40[] interfaceC10558d40Arr, boolean[] zArr, InterfaceC12397oL1[] interfaceC12397oL1Arr, boolean[] zArr2, long j) {
        InterfaceC12397oL1[] interfaceC12397oL1Arr2 = new InterfaceC12397oL1[interfaceC12397oL1Arr.length];
        int i = 0;
        while (true) {
            InterfaceC12397oL1 interfaceC12397oL1 = null;
            if (i >= interfaceC12397oL1Arr.length) {
                break;
            }
            C9302Ma2 c9302Ma2 = (C9302Ma2) interfaceC12397oL1Arr[i];
            if (c9302Ma2 != null) {
                interfaceC12397oL1 = c9302Ma2.f9408a;
            }
            interfaceC12397oL1Arr2[i] = interfaceC12397oL1;
            i++;
        }
        InterfaceC12094mY0 interfaceC12094mY0 = this.f10272a;
        long j2 = this.f10273b;
        long mo5004b = interfaceC12094mY0.mo5004b(interfaceC10558d40Arr, zArr, interfaceC12397oL1Arr2, zArr2, j - j2);
        for (int i2 = 0; i2 < interfaceC12397oL1Arr.length; i2++) {
            InterfaceC12397oL1 interfaceC12397oL12 = interfaceC12397oL1Arr2[i2];
            if (interfaceC12397oL12 == null) {
                interfaceC12397oL1Arr[i2] = null;
            } else {
                InterfaceC12397oL1 interfaceC12397oL13 = interfaceC12397oL1Arr[i2];
                if (interfaceC12397oL13 == null || ((C9302Ma2) interfaceC12397oL13).f9408a != interfaceC12397oL12) {
                    interfaceC12397oL1Arr[i2] = new C9302Ma2(interfaceC12397oL12, j2);
                }
            }
        }
        return mo5004b + j2;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        long mo4485c = this.f10272a.mo4485c();
        if (mo4485c == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return mo4485c + this.f10273b;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: d */
    public final long mo5005d(long j, WO1 wo1) {
        long j2 = this.f10273b;
        return this.f10272a.mo5005d(j - j2, wo1) + j2;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: f */
    public final long mo5006f(long j) {
        long j2 = this.f10273b;
        return this.f10272a.mo5006f(j - j2) + j2;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: g */
    public final long mo5007g() {
        long mo5007g = this.f10272a.mo5007g();
        return mo5007g == C1848C.TIME_UNSET ? C1848C.TIME_UNSET : mo5007g + this.f10273b;
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        return this.f10272a.isLoading();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: j */
    public final void mo5008j() {
        this.f10272a.mo5008j();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: l */
    public final void mo5009l(InterfaceC11931lY0 interfaceC11931lY0, long j) {
        this.f10274c = interfaceC11931lY0;
        this.f10272a.mo5009l(this, j - this.f10273b);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: m */
    public final Vc2 mo5010m() {
        return this.f10272a.mo5010m();
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    public final boolean mo4491o(C12733qQ0 c12733qQ0) {
        C12570pQ0 c12570pQ0 = new C12570pQ0();
        long j = c12733qQ0.f55511a;
        c12570pQ0.f54805b = c12733qQ0.f55512b;
        c12570pQ0.f54806c = c12733qQ0.f55513c;
        c12570pQ0.f54804a = j - this.f10273b;
        return this.f10272a.mo4491o(new C12733qQ0(c12570pQ0));
    }

    @Override // p000.InterfaceC13060sQ1
    public final void onContinueLoadingRequested(InterfaceC13223tQ1 interfaceC13223tQ1) {
        ((InterfaceC11931lY0) Assertions.checkNotNull(this.f10274c)).onContinueLoadingRequested(this);
    }

    @Override // p000.InterfaceC11931lY0
    public final void onPrepared(InterfaceC12094mY0 interfaceC12094mY0) {
        ((InterfaceC11931lY0) Assertions.checkNotNull(this.f10274c)).onPrepared(this);
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        long mo4492p = this.f10272a.mo4492p();
        if (mo4492p == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return mo4492p + this.f10273b;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: r */
    public final void mo5011r(long j, boolean z) {
        this.f10272a.mo5011r(j - this.f10273b, z);
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
        this.f10272a.mo4495t(j - this.f10273b);
    }
}

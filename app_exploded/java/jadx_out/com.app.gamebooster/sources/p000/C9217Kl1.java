package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Kl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9217Kl1 extends AbstractC12670q02 implements Parcelable, InterfaceC12023m31, ZW1 {
    public static final Parcelable.Creator<C9217Kl1> CREATOR = new DX0(13);

    /* renamed from: b */
    public WW1 f8184b;

    public C9217Kl1(float f) {
        OW1 m7650j = VW1.m7650j();
        WW1 ww1 = new WW1(m7650j.mo5219g(), f);
        if (!(m7650j instanceof C9154Jh0)) {
            ww1.f55900b = new WW1(1, f);
        }
        this.f8184b = ww1;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: b */
    public final void mo4177b(AbstractC12833r02 abstractC12833r02) {
        AbstractC10379bz0.m10863o(abstractC12833r02, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f8184b = (WW1) abstractC12833r02;
    }

    @Override // p000.ZW1
    /* renamed from: c */
    public final InterfaceC10299bX1 mo4178c() {
        return U81.f15242l;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: d */
    public final AbstractC12833r02 mo4179d() {
        return this.f8184b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: f */
    public final AbstractC12833r02 mo4180f(AbstractC12833r02 abstractC12833r02, AbstractC12833r02 abstractC12833r022, AbstractC12833r02 abstractC12833r023) {
        if (((WW1) abstractC12833r022).f17001c == ((WW1) abstractC12833r023).f17001c) {
            return abstractC12833r022;
        }
        return null;
    }

    /* renamed from: h */
    public final float m4181h() {
        return ((WW1) VW1.m7660t(this.f8184b, this)).f17001c;
    }

    /* renamed from: i */
    public final void m4182i(float f) {
        OW1 m7650j;
        WW1 ww1 = (WW1) VW1.m7648h(this.f8184b);
        if (ww1.f17001c == f) {
            return;
        }
        WW1 ww12 = this.f8184b;
        synchronized (VW1.f16303c) {
            m7650j = VW1.m7650j();
            ((WW1) VW1.m7655o(ww12, this, m7650j, ww1)).f17001c = f;
        }
        VW1.m7654n(m7650j, this);
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((WW1) VW1.m7648h(this.f8184b)).f17001c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(m4181h());
    }
}

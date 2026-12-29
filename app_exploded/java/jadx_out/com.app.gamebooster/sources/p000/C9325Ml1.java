package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Ml1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9325Ml1 extends AbstractC12670q02 implements Parcelable, InterfaceC13982y31, ZW1 {
    public static final Parcelable.Creator<C9325Ml1> CREATOR = new DX0(15);

    /* renamed from: b */
    public YW1 f9614b;

    public C9325Ml1(long j) {
        OW1 m7650j = VW1.m7650j();
        YW1 yw1 = new YW1(m7650j.mo5219g(), j);
        if (!(m7650j instanceof C9154Jh0)) {
            yw1.f55900b = new YW1(1, j);
        }
        this.f9614b = yw1;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: b */
    public final void mo4177b(AbstractC12833r02 abstractC12833r02) {
        AbstractC10379bz0.m10863o(abstractC12833r02, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f9614b = (YW1) abstractC12833r02;
    }

    @Override // p000.ZW1
    /* renamed from: c */
    public final InterfaceC10299bX1 mo4178c() {
        return U81.f15242l;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: d */
    public final AbstractC12833r02 mo4179d() {
        return this.f9614b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: f */
    public final AbstractC12833r02 mo4180f(AbstractC12833r02 abstractC12833r02, AbstractC12833r02 abstractC12833r022, AbstractC12833r02 abstractC12833r023) {
        if (((YW1) abstractC12833r022).f18652c == ((YW1) abstractC12833r023).f18652c) {
            return abstractC12833r022;
        }
        return null;
    }

    /* renamed from: h */
    public final long m4778h() {
        return ((YW1) VW1.m7660t(this.f9614b, this)).f18652c;
    }

    /* renamed from: i */
    public final void m4779i(long j) {
        OW1 m7650j;
        YW1 yw1 = (YW1) VW1.m7648h(this.f9614b);
        if (yw1.f18652c != j) {
            YW1 yw12 = this.f9614b;
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                ((YW1) VW1.m7655o(yw12, this, m7650j, yw1)).f18652c = j;
            }
            VW1.m7654n(m7650j, this);
        }
    }

    public final String toString() {
        return "MutableLongState(value=" + ((YW1) VW1.m7648h(this.f9614b)).f18652c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(m4778h());
    }
}

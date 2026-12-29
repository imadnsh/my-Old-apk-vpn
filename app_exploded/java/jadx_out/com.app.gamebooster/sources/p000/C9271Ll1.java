package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Ll1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9271Ll1 extends AbstractC12670q02 implements Parcelable, InterfaceC12841r31, ZW1 {
    public static final Parcelable.Creator<C9271Ll1> CREATOR = new DX0(14);

    /* renamed from: b */
    public XW1 f8924b;

    public C9271Ll1(int i) {
        OW1 m7650j = VW1.m7650j();
        XW1 xw1 = new XW1(m7650j.mo5219g(), i);
        if (!(m7650j instanceof C9154Jh0)) {
            xw1.f55900b = new XW1(1, i);
        }
        this.f8924b = xw1;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: b */
    public final void mo4177b(AbstractC12833r02 abstractC12833r02) {
        AbstractC10379bz0.m10863o(abstractC12833r02, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f8924b = (XW1) abstractC12833r02;
    }

    @Override // p000.ZW1
    /* renamed from: c */
    public final InterfaceC10299bX1 mo4178c() {
        return U81.f15242l;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: d */
    public final AbstractC12833r02 mo4179d() {
        return this.f8924b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: f */
    public final AbstractC12833r02 mo4180f(AbstractC12833r02 abstractC12833r02, AbstractC12833r02 abstractC12833r022, AbstractC12833r02 abstractC12833r023) {
        if (((XW1) abstractC12833r022).f17713c == ((XW1) abstractC12833r023).f17713c) {
            return abstractC12833r022;
        }
        return null;
    }

    /* renamed from: h */
    public final int m4510h() {
        return ((XW1) VW1.m7660t(this.f8924b, this)).f17713c;
    }

    /* renamed from: i */
    public final void m4511i(int i) {
        OW1 m7650j;
        XW1 xw1 = (XW1) VW1.m7648h(this.f8924b);
        if (xw1.f17713c != i) {
            XW1 xw12 = this.f8924b;
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                ((XW1) VW1.m7655o(xw12, this, m7650j, xw1)).f17713c = i;
            }
            VW1.m7654n(m7650j, this);
        }
    }

    public final String toString() {
        return "MutableIntState(value=" + ((XW1) VW1.m7648h(this.f8924b)).f17713c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(m4510h());
    }
}

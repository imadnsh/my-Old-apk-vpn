package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Ol1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9433Ol1 extends AbstractC12670q02 implements Parcelable, ZW1 {
    public static final Parcelable.Creator<C9433Ol1> CREATOR = new C9379Nl1(0);

    /* renamed from: b */
    public final InterfaceC10299bX1 f11117b;

    /* renamed from: c */
    public C10136aX1 f11118c;

    public C9433Ol1(Object obj, InterfaceC10299bX1 interfaceC10299bX1) {
        this.f11117b = interfaceC10299bX1;
        OW1 m7650j = VW1.m7650j();
        C10136aX1 c10136aX1 = new C10136aX1(m7650j.mo5219g(), obj);
        if (!(m7650j instanceof C9154Jh0)) {
            c10136aX1.f55900b = new C10136aX1(1, obj);
        }
        this.f11118c = c10136aX1;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: b */
    public final void mo4177b(AbstractC12833r02 abstractC12833r02) {
        AbstractC10379bz0.m10863o(abstractC12833r02, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f11118c = (C10136aX1) abstractC12833r02;
    }

    @Override // p000.ZW1
    /* renamed from: c */
    public final InterfaceC10299bX1 mo4178c() {
        return this.f11117b;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: d */
    public final AbstractC12833r02 mo4179d() {
        return this.f11118c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: f */
    public final AbstractC12833r02 mo4180f(AbstractC12833r02 abstractC12833r02, AbstractC12833r02 abstractC12833r022, AbstractC12833r02 abstractC12833r023) {
        if (this.f11117b.mo7277l(((C10136aX1) abstractC12833r022).f20117c, ((C10136aX1) abstractC12833r023).f20117c)) {
            return abstractC12833r022;
        }
        return null;
    }

    @Override // p000.InterfaceC10548d02
    public final Object getValue() {
        return ((C10136aX1) VW1.m7660t(this.f11118c, this)).f20117c;
    }

    @Override // p000.V31
    public final void setValue(Object obj) {
        OW1 m7650j;
        C10136aX1 c10136aX1 = (C10136aX1) VW1.m7648h(this.f11118c);
        if (this.f11117b.mo7277l(c10136aX1.f20117c, obj)) {
            return;
        }
        C10136aX1 c10136aX12 = this.f11118c;
        synchronized (VW1.f16303c) {
            m7650j = VW1.m7650j();
            ((C10136aX1) VW1.m7655o(c10136aX12, this, m7650j, c10136aX1)).f20117c = obj;
        }
        VW1.m7654n(m7650j, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((C10136aX1) VW1.m7648h(this.f11118c)).f20117c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        Y81 y81 = Y81.f18282g;
        InterfaceC10299bX1 interfaceC10299bX1 = this.f11117b;
        if (AbstractC10379bz0.m10859k(interfaceC10299bX1, y81)) {
            i2 = 0;
        } else if (AbstractC10379bz0.m10859k(interfaceC10299bX1, U81.f15242l)) {
            i2 = 1;
        } else {
            if (!AbstractC10379bz0.m10859k(interfaceC10299bX1, C6505eZ.f44224h)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}

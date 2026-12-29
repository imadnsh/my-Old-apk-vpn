package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: Rp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1190Rp extends AbstractC8208u {
    public static final Parcelable.Creator<C1190Rp> CREATOR = new C9379Nl1(2);

    /* renamed from: c */
    public final int f13370c;

    /* renamed from: d */
    public final int f13371d;

    /* renamed from: e */
    public final boolean f13372e;

    /* renamed from: f */
    public final boolean f13373f;

    /* renamed from: g */
    public final boolean f13374g;

    public C1190Rp(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f13370c = parcel.readInt();
        this.f13371d = parcel.readInt();
        this.f13372e = parcel.readInt() == 1;
        this.f13373f = parcel.readInt() == 1;
        this.f13374g = parcel.readInt() == 1;
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f13370c);
        parcel.writeInt(this.f13371d);
        parcel.writeInt(this.f13372e ? 1 : 0);
        parcel.writeInt(this.f13373f ? 1 : 0);
        parcel.writeInt(this.f13374g ? 1 : 0);
    }

    public C1190Rp(BottomSheetBehavior bottomSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f13370c = bottomSheetBehavior.f26984O;
        this.f13371d = bottomSheetBehavior.f27006f;
        this.f13372e = bottomSheetBehavior.f26998b;
        this.f13373f = bottomSheetBehavior.f26979J;
        this.f13374g = bottomSheetBehavior.f26980K;
    }
}

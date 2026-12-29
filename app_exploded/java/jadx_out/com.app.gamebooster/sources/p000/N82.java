package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N82 extends AbstractC8208u {
    public static final Parcelable.Creator<N82> CREATOR = new C11767kX1(7);

    /* renamed from: c */
    public CharSequence f9937c;

    /* renamed from: d */
    public boolean f9938d;

    public N82(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f9937c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f9938d = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f9937c) + "}";
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        TextUtils.writeToParcel(this.f9937c, parcel, i);
        parcel.writeInt(this.f9938d ? 1 : 0);
    }
}

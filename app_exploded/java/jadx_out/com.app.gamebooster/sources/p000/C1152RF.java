package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* renamed from: RF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1152RF extends AbstractC8208u {
    public static final Parcelable.Creator<C1152RF> CREATOR = new C9379Nl1(3);

    /* renamed from: c */
    public SparseArray f12965c;

    public C1152RF(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        int[] iArr = new int[readInt];
        parcel.readIntArray(iArr);
        Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
        this.f12965c = new SparseArray(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f12965c.append(iArr[i], readParcelableArray[i]);
        }
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        SparseArray sparseArray = this.f12965c;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = this.f12965c.keyAt(i2);
            parcelableArr[i2] = (Parcelable) this.f12965c.valueAt(i2);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i);
    }
}

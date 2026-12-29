package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BY1 extends AbstractC13402uY1 {
    public static final Parcelable.Creator<BY1> CREATOR = new DX0(28);

    /* renamed from: a */
    public final List f1139a;

    public BY1(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(new AY1(parcel));
        }
        this.f1139a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.f1139a;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            AY1 ay1 = (AY1) list.get(i2);
            parcel.writeLong(ay1.f276a);
            parcel.writeByte(ay1.f277b ? (byte) 1 : (byte) 0);
            parcel.writeByte(ay1.f278c ? (byte) 1 : (byte) 0);
            parcel.writeByte(ay1.f279d ? (byte) 1 : (byte) 0);
            List list2 = ay1.f281f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                C14215zY1 c14215zY1 = (C14215zY1) list2.get(i3);
                parcel.writeInt(c14215zY1.f61869a);
                parcel.writeLong(c14215zY1.f61870b);
            }
            parcel.writeLong(ay1.f280e);
            parcel.writeByte(ay1.f282g ? (byte) 1 : (byte) 0);
            parcel.writeLong(ay1.f283h);
            parcel.writeInt(ay1.f284i);
            parcel.writeInt(ay1.f285j);
            parcel.writeInt(ay1.f286k);
        }
    }

    public BY1(ArrayList arrayList) {
        this.f1139a = Collections.unmodifiableList(arrayList);
    }
}

package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: xY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13891xY1 extends AbstractC13402uY1 {
    public static final Parcelable.Creator<C13891xY1> CREATOR = new DX0(26);

    /* renamed from: a */
    public final long f60424a;

    /* renamed from: b */
    public final boolean f60425b;

    /* renamed from: c */
    public final boolean f60426c;

    /* renamed from: d */
    public final boolean f60427d;

    /* renamed from: e */
    public final boolean f60428e;

    /* renamed from: f */
    public final long f60429f;

    /* renamed from: g */
    public final long f60430g;

    /* renamed from: h */
    public final List f60431h;

    /* renamed from: i */
    public final boolean f60432i;

    /* renamed from: j */
    public final long f60433j;

    /* renamed from: k */
    public final int f60434k;

    /* renamed from: l */
    public final int f60435l;

    /* renamed from: m */
    public final int f60436m;

    public C13891xY1(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List list, boolean z5, long j4, int i, int i2, int i3) {
        this.f60424a = j;
        this.f60425b = z;
        this.f60426c = z2;
        this.f60427d = z3;
        this.f60428e = z4;
        this.f60429f = j2;
        this.f60430g = j3;
        this.f60431h = Collections.unmodifiableList(list);
        this.f60432i = z5;
        this.f60433j = j4;
        this.f60434k = i;
        this.f60435l = i2;
        this.f60436m = i3;
    }

    @Override // p000.AbstractC13402uY1
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb.append(this.f60429f);
        sb.append(", programSplicePlaybackPositionUs= ");
        return GD0.m2527i(this.f60430g, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f60424a);
        parcel.writeByte(this.f60425b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f60426c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f60427d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f60428e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f60429f);
        parcel.writeLong(this.f60430g);
        List list = this.f60431h;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            C13728wY1 c13728wY1 = (C13728wY1) list.get(i2);
            parcel.writeInt(c13728wY1.f59771a);
            parcel.writeLong(c13728wY1.f59772b);
            parcel.writeLong(c13728wY1.f59773c);
        }
        parcel.writeByte(this.f60432i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f60433j);
        parcel.writeInt(this.f60434k);
        parcel.writeInt(this.f60435l);
        parcel.writeInt(this.f60436m);
    }

    public C13891xY1(Parcel parcel) {
        this.f60424a = parcel.readLong();
        this.f60425b = parcel.readByte() == 1;
        this.f60426c = parcel.readByte() == 1;
        this.f60427d = parcel.readByte() == 1;
        this.f60428e = parcel.readByte() == 1;
        this.f60429f = parcel.readLong();
        this.f60430g = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(new C13728wY1(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f60431h = Collections.unmodifiableList(arrayList);
        this.f60432i = parcel.readByte() == 1;
        this.f60433j = parcel.readLong();
        this.f60434k = parcel.readInt();
        this.f60435l = parcel.readInt();
        this.f60436m = parcel.readInt();
    }
}

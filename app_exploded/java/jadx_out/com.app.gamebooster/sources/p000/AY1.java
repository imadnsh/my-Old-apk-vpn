package p000;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AY1 {

    /* renamed from: a */
    public final long f276a;

    /* renamed from: b */
    public final boolean f277b;

    /* renamed from: c */
    public final boolean f278c;

    /* renamed from: d */
    public final boolean f279d;

    /* renamed from: e */
    public final long f280e;

    /* renamed from: f */
    public final List f281f;

    /* renamed from: g */
    public final boolean f282g;

    /* renamed from: h */
    public final long f283h;

    /* renamed from: i */
    public final int f284i;

    /* renamed from: j */
    public final int f285j;

    /* renamed from: k */
    public final int f286k;

    public AY1(long j, boolean z, boolean z2, boolean z3, ArrayList arrayList, long j2, boolean z4, long j3, int i, int i2, int i3) {
        this.f276a = j;
        this.f277b = z;
        this.f278c = z2;
        this.f279d = z3;
        this.f281f = Collections.unmodifiableList(arrayList);
        this.f280e = j2;
        this.f282g = z4;
        this.f283h = j3;
        this.f284i = i;
        this.f285j = i2;
        this.f286k = i3;
    }

    public AY1(Parcel parcel) {
        this.f276a = parcel.readLong();
        this.f277b = parcel.readByte() == 1;
        this.f278c = parcel.readByte() == 1;
        this.f279d = parcel.readByte() == 1;
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(new C14215zY1(parcel.readInt(), parcel.readLong()));
        }
        this.f281f = Collections.unmodifiableList(arrayList);
        this.f280e = parcel.readLong();
        this.f282g = parcel.readByte() == 1;
        this.f283h = parcel.readLong();
        this.f284i = parcel.readInt();
        this.f285j = parcel.readInt();
        this.f286k = parcel.readInt();
    }
}

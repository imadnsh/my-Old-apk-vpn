package p000;

import android.os.Parcel;
import android.util.SparseIntArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Em2 extends Dm2 {

    /* renamed from: d */
    public final SparseIntArray f3689d;

    /* renamed from: e */
    public final Parcel f3690e;

    /* renamed from: f */
    public final int f3691f;

    /* renamed from: g */
    public final int f3692g;

    /* renamed from: h */
    public final String f3693h;

    /* renamed from: i */
    public int f3694i;

    /* renamed from: j */
    public int f3695j;

    /* renamed from: k */
    public int f3696k;

    public Em2(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C1969bi(0), new C1969bi(0), new C1969bi(0));
    }

    @Override // p000.Dm2
    /* renamed from: a */
    public final Em2 mo1596a() {
        Parcel parcel = this.f3690e;
        int dataPosition = parcel.dataPosition();
        int i = this.f3695j;
        if (i == this.f3691f) {
            i = this.f3692g;
        }
        return new Em2(parcel, dataPosition, i, AbstractC0804Lz.m4595l(this.f3693h, "  ", new StringBuilder()), this.f2901a, this.f2902b, this.f2903c);
    }

    @Override // p000.Dm2
    /* renamed from: e */
    public final boolean mo1600e(int i) {
        while (this.f3695j < this.f3692g) {
            int i2 = this.f3696k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i3 = this.f3695j;
            Parcel parcel = this.f3690e;
            parcel.setDataPosition(i3);
            int readInt = parcel.readInt();
            this.f3696k = parcel.readInt();
            this.f3695j += readInt;
        }
        return this.f3696k == i;
    }

    @Override // p000.Dm2
    /* renamed from: i */
    public final void mo1604i(int i) {
        int i2 = this.f3694i;
        SparseIntArray sparseIntArray = this.f3689d;
        Parcel parcel = this.f3690e;
        if (i2 >= 0) {
            int i3 = sparseIntArray.get(i2);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(dataPosition - i3);
            parcel.setDataPosition(dataPosition);
        }
        this.f3694i = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    public Em2(Parcel parcel, int i, int i2, String str, C1969bi c1969bi, C1969bi c1969bi2, C1969bi c1969bi3) {
        super(c1969bi, c1969bi2, c1969bi3);
        this.f3689d = new SparseIntArray();
        this.f3694i = -1;
        this.f3696k = -1;
        this.f3690e = parcel;
        this.f3691f = i;
        this.f3692g = i2;
        this.f3695j = i;
        this.f3693h = str;
    }
}

package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* renamed from: dt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6460dt implements Parcelable {
    public static final Parcelable.Creator<C6460dt> CREATOR = new C0533I3(9);

    /* renamed from: a */
    public final Q11 f43678a;

    /* renamed from: b */
    public final Q11 f43679b;

    /* renamed from: c */
    public final C1286TL f43680c;

    /* renamed from: d */
    public final Q11 f43681d;

    /* renamed from: e */
    public final int f43682e;

    /* renamed from: f */
    public final int f43683f;

    /* renamed from: g */
    public final int f43684g;

    public C6460dt(Q11 q11, Q11 q112, C1286TL c1286tl, Q11 q113, int i) {
        Objects.requireNonNull(q11, "start cannot be null");
        Objects.requireNonNull(q112, "end cannot be null");
        Objects.requireNonNull(c1286tl, "validator cannot be null");
        this.f43678a = q11;
        this.f43679b = q112;
        this.f43681d = q113;
        this.f43682e = i;
        this.f43680c = c1286tl;
        if (q113 != null && q11.f12152a.compareTo(q113.f12152a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (q113 != null && q113.f12152a.compareTo(q112.f12152a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > Sk2.m6776c(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f43684g = q11.m5855d(q112) + 1;
        this.f43683f = (q112.f12154c - q11.f12154c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6460dt)) {
            return false;
        }
        C6460dt c6460dt = (C6460dt) obj;
        return this.f43678a.equals(c6460dt.f43678a) && this.f43679b.equals(c6460dt.f43679b) && Objects.equals(this.f43681d, c6460dt.f43681d) && this.f43682e == c6460dt.f43682e && this.f43680c.equals(c6460dt.f43680c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f43678a, this.f43679b, this.f43681d, Integer.valueOf(this.f43682e), this.f43680c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f43678a, 0);
        parcel.writeParcelable(this.f43679b, 0);
        parcel.writeParcelable(this.f43681d, 0);
        parcel.writeParcelable(this.f43680c, 0);
        parcel.writeInt(this.f43682e);
    }
}

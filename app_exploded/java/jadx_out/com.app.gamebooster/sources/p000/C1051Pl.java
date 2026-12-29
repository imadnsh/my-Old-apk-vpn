package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* renamed from: Pl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1051Pl implements Parcelable {
    public static final Parcelable.Creator<C1051Pl> CREATOR = new C0533I3(7);

    /* renamed from: A */
    public Integer f11829A;

    /* renamed from: B */
    public Integer f11830B;

    /* renamed from: C */
    public Integer f11831C;

    /* renamed from: D */
    public Boolean f11832D;

    /* renamed from: E */
    public Integer f11833E;

    /* renamed from: a */
    public int f11834a;

    /* renamed from: b */
    public Integer f11835b;

    /* renamed from: c */
    public Integer f11836c;

    /* renamed from: d */
    public Integer f11837d;

    /* renamed from: e */
    public Integer f11838e;

    /* renamed from: f */
    public Integer f11839f;

    /* renamed from: g */
    public Integer f11840g;

    /* renamed from: h */
    public Integer f11841h;

    /* renamed from: j */
    public String f11843j;

    /* renamed from: n */
    public Locale f11847n;

    /* renamed from: o */
    public CharSequence f11848o;

    /* renamed from: p */
    public CharSequence f11849p;

    /* renamed from: q */
    public int f11850q;

    /* renamed from: r */
    public int f11851r;

    /* renamed from: s */
    public Integer f11852s;

    /* renamed from: u */
    public Integer f11854u;

    /* renamed from: v */
    public Integer f11855v;

    /* renamed from: w */
    public Integer f11856w;

    /* renamed from: x */
    public Integer f11857x;

    /* renamed from: y */
    public Integer f11858y;

    /* renamed from: z */
    public Integer f11859z;

    /* renamed from: i */
    public int f11842i = 255;

    /* renamed from: k */
    public int f11844k = -2;

    /* renamed from: l */
    public int f11845l = -2;

    /* renamed from: m */
    public int f11846m = -2;

    /* renamed from: t */
    public Boolean f11853t = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f11834a);
        parcel.writeSerializable(this.f11835b);
        parcel.writeSerializable(this.f11836c);
        parcel.writeSerializable(this.f11837d);
        parcel.writeSerializable(this.f11838e);
        parcel.writeSerializable(this.f11839f);
        parcel.writeSerializable(this.f11840g);
        parcel.writeSerializable(this.f11841h);
        parcel.writeInt(this.f11842i);
        parcel.writeString(this.f11843j);
        parcel.writeInt(this.f11844k);
        parcel.writeInt(this.f11845l);
        parcel.writeInt(this.f11846m);
        CharSequence charSequence = this.f11848o;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = this.f11849p;
        parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
        parcel.writeInt(this.f11850q);
        parcel.writeSerializable(this.f11852s);
        parcel.writeSerializable(this.f11854u);
        parcel.writeSerializable(this.f11855v);
        parcel.writeSerializable(this.f11856w);
        parcel.writeSerializable(this.f11857x);
        parcel.writeSerializable(this.f11858y);
        parcel.writeSerializable(this.f11859z);
        parcel.writeSerializable(this.f11831C);
        parcel.writeSerializable(this.f11829A);
        parcel.writeSerializable(this.f11830B);
        parcel.writeSerializable(this.f11853t);
        parcel.writeSerializable(this.f11847n);
        parcel.writeSerializable(this.f11832D);
        parcel.writeSerializable(this.f11833E);
    }
}

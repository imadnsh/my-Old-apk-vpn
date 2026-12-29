package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import p000.C0533I3;
import p000.C13740wd0;

/* renamed from: androidx.fragment.app.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1809b implements Parcelable {
    public static final Parcelable.Creator<C1809b> CREATOR = new C0533I3(5);

    /* renamed from: a */
    public final int[] f20967a;

    /* renamed from: b */
    public final ArrayList f20968b;

    /* renamed from: c */
    public final int[] f20969c;

    /* renamed from: d */
    public final int[] f20970d;

    /* renamed from: e */
    public final int f20971e;

    /* renamed from: f */
    public final String f20972f;

    /* renamed from: g */
    public final int f20973g;

    /* renamed from: h */
    public final int f20974h;

    /* renamed from: i */
    public final CharSequence f20975i;

    /* renamed from: j */
    public final int f20976j;

    /* renamed from: k */
    public final CharSequence f20977k;

    /* renamed from: l */
    public final ArrayList f20978l;

    /* renamed from: m */
    public final ArrayList f20979m;

    /* renamed from: n */
    public final boolean f20980n;

    public C1809b(C1808a c1808a) {
        int size = c1808a.f60475a.size();
        this.f20967a = new int[size * 6];
        if (!c1808a.f60481g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f20968b = new ArrayList(size);
        this.f20969c = new int[size];
        this.f20970d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C13740wd0 c13740wd0 = (C13740wd0) c1808a.f60475a.get(i2);
            int i3 = i + 1;
            this.f20967a[i] = c13740wd0.f59826a;
            ArrayList arrayList = this.f20968b;
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c13740wd0.f59827b;
            arrayList.add(abstractComponentCallbacksC1822o != null ? abstractComponentCallbacksC1822o.mWho : null);
            int[] iArr = this.f20967a;
            iArr[i3] = c13740wd0.f59828c ? 1 : 0;
            iArr[i + 2] = c13740wd0.f59829d;
            iArr[i + 3] = c13740wd0.f59830e;
            int i4 = i + 5;
            iArr[i + 4] = c13740wd0.f59831f;
            i += 6;
            iArr[i4] = c13740wd0.f59832g;
            this.f20969c[i2] = c13740wd0.f59833h.ordinal();
            this.f20970d[i2] = c13740wd0.f59834i.ordinal();
        }
        this.f20971e = c1808a.f60480f;
        this.f20972f = c1808a.f60483i;
        this.f20973g = c1808a.f20966t;
        this.f20974h = c1808a.f60484j;
        this.f20975i = c1808a.f60485k;
        this.f20976j = c1808a.f60486l;
        this.f20977k = c1808a.f60487m;
        this.f20978l = c1808a.f60488n;
        this.f20979m = c1808a.f60489o;
        this.f20980n = c1808a.f60490p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f20967a);
        parcel.writeStringList(this.f20968b);
        parcel.writeIntArray(this.f20969c);
        parcel.writeIntArray(this.f20970d);
        parcel.writeInt(this.f20971e);
        parcel.writeString(this.f20972f);
        parcel.writeInt(this.f20973g);
        parcel.writeInt(this.f20974h);
        TextUtils.writeToParcel(this.f20975i, parcel, 0);
        parcel.writeInt(this.f20976j);
        TextUtils.writeToParcel(this.f20977k, parcel, 0);
        parcel.writeStringList(this.f20978l);
        parcel.writeStringList(this.f20979m);
        parcel.writeInt(this.f20980n ? 1 : 0);
    }

    public C1809b(Parcel parcel) {
        this.f20967a = parcel.createIntArray();
        this.f20968b = parcel.createStringArrayList();
        this.f20969c = parcel.createIntArray();
        this.f20970d = parcel.createIntArray();
        this.f20971e = parcel.readInt();
        this.f20972f = parcel.readString();
        this.f20973g = parcel.readInt();
        this.f20974h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f20975i = (CharSequence) creator.createFromParcel(parcel);
        this.f20976j = parcel.readInt();
        this.f20977k = (CharSequence) creator.createFromParcel(parcel);
        this.f20978l = parcel.createStringArrayList();
        this.f20979m = parcel.createStringArrayList();
        this.f20980n = parcel.readInt() != 0;
    }
}

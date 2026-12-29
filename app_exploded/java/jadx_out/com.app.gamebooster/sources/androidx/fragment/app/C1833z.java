package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import p000.C0533I3;

/* renamed from: androidx.fragment.app.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1833z implements Parcelable {
    public static final Parcelable.Creator<C1833z> CREATOR = new C0533I3(18);

    /* renamed from: a */
    public final String f21077a;

    /* renamed from: b */
    public final String f21078b;

    /* renamed from: c */
    public final boolean f21079c;

    /* renamed from: d */
    public final boolean f21080d;

    /* renamed from: e */
    public final int f21081e;

    /* renamed from: f */
    public final int f21082f;

    /* renamed from: g */
    public final String f21083g;

    /* renamed from: h */
    public final boolean f21084h;

    /* renamed from: i */
    public final boolean f21085i;

    /* renamed from: j */
    public final boolean f21086j;

    /* renamed from: k */
    public final boolean f21087k;

    /* renamed from: l */
    public final int f21088l;

    /* renamed from: m */
    public final String f21089m;

    /* renamed from: n */
    public final int f21090n;

    /* renamed from: o */
    public final boolean f21091o;

    public C1833z(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        this.f21077a = abstractComponentCallbacksC1822o.getClass().getName();
        this.f21078b = abstractComponentCallbacksC1822o.mWho;
        this.f21079c = abstractComponentCallbacksC1822o.mFromLayout;
        this.f21080d = abstractComponentCallbacksC1822o.mInDynamicContainer;
        this.f21081e = abstractComponentCallbacksC1822o.mFragmentId;
        this.f21082f = abstractComponentCallbacksC1822o.mContainerId;
        this.f21083g = abstractComponentCallbacksC1822o.mTag;
        this.f21084h = abstractComponentCallbacksC1822o.mRetainInstance;
        this.f21085i = abstractComponentCallbacksC1822o.mRemoving;
        this.f21086j = abstractComponentCallbacksC1822o.mDetached;
        this.f21087k = abstractComponentCallbacksC1822o.mHidden;
        this.f21088l = abstractComponentCallbacksC1822o.mMaxState.ordinal();
        this.f21089m = abstractComponentCallbacksC1822o.mTargetWho;
        this.f21090n = abstractComponentCallbacksC1822o.mTargetRequestCode;
        this.f21091o = abstractComponentCallbacksC1822o.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f21077a);
        sb.append(" (");
        sb.append(this.f21078b);
        sb.append(")}:");
        if (this.f21079c) {
            sb.append(" fromLayout");
        }
        if (this.f21080d) {
            sb.append(" dynamicContainer");
        }
        int i = this.f21082f;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.f21083g;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f21084h) {
            sb.append(" retainInstance");
        }
        if (this.f21085i) {
            sb.append(" removing");
        }
        if (this.f21086j) {
            sb.append(" detached");
        }
        if (this.f21087k) {
            sb.append(" hidden");
        }
        String str2 = this.f21089m;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f21090n);
        }
        if (this.f21091o) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f21077a);
        parcel.writeString(this.f21078b);
        parcel.writeInt(this.f21079c ? 1 : 0);
        parcel.writeInt(this.f21080d ? 1 : 0);
        parcel.writeInt(this.f21081e);
        parcel.writeInt(this.f21082f);
        parcel.writeString(this.f21083g);
        parcel.writeInt(this.f21084h ? 1 : 0);
        parcel.writeInt(this.f21085i ? 1 : 0);
        parcel.writeInt(this.f21086j ? 1 : 0);
        parcel.writeInt(this.f21087k ? 1 : 0);
        parcel.writeInt(this.f21088l);
        parcel.writeString(this.f21089m);
        parcel.writeInt(this.f21090n);
        parcel.writeInt(this.f21091o ? 1 : 0);
    }

    public C1833z(Parcel parcel) {
        this.f21077a = parcel.readString();
        this.f21078b = parcel.readString();
        this.f21079c = parcel.readInt() != 0;
        this.f21080d = parcel.readInt() != 0;
        this.f21081e = parcel.readInt();
        this.f21082f = parcel.readInt();
        this.f21083g = parcel.readString();
        this.f21084h = parcel.readInt() != 0;
        this.f21085i = parcel.readInt() != 0;
        this.f21086j = parcel.readInt() != 0;
        this.f21087k = parcel.readInt() != 0;
        this.f21088l = parcel.readInt();
        this.f21089m = parcel.readString();
        this.f21090n = parcel.readInt();
        this.f21091o = parcel.readInt() != 0;
    }
}

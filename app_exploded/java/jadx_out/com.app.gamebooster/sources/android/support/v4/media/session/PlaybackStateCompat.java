package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import p000.AbstractC12586pY0;
import p000.DX0;
import p000.GD0;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new DX0(18);

    /* renamed from: a */
    public final int f20367a;

    /* renamed from: b */
    public final long f20368b;

    /* renamed from: c */
    public final long f20369c;

    /* renamed from: d */
    public final float f20370d;

    /* renamed from: e */
    public final long f20371e;

    /* renamed from: f */
    public final int f20372f;

    /* renamed from: g */
    public final CharSequence f20373g;

    /* renamed from: h */
    public final long f20374h;

    /* renamed from: i */
    public final ArrayList f20375i;

    /* renamed from: j */
    public final long f20376j;

    /* renamed from: k */
    public final Bundle f20377k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C1781b();

        /* renamed from: a */
        public final String f20378a;

        /* renamed from: b */
        public final CharSequence f20379b;

        /* renamed from: c */
        public final int f20380c;

        /* renamed from: d */
        public final Bundle f20381d;

        public CustomAction(Parcel parcel) {
            this.f20378a = parcel.readString();
            this.f20379b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f20380c = parcel.readInt();
            this.f20381d = parcel.readBundle(AbstractC12586pY0.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f20379b) + ", mIcon=" + this.f20380c + ", mExtras=" + this.f20381d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f20378a);
            TextUtils.writeToParcel(this.f20379b, parcel, i);
            parcel.writeInt(this.f20380c);
            parcel.writeBundle(this.f20381d);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f20367a = parcel.readInt();
        this.f20368b = parcel.readLong();
        this.f20370d = parcel.readFloat();
        this.f20374h = parcel.readLong();
        this.f20369c = parcel.readLong();
        this.f20371e = parcel.readLong();
        this.f20373g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f20375i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f20376j = parcel.readLong();
        this.f20377k = parcel.readBundle(AbstractC12586pY0.class.getClassLoader());
        this.f20372f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f20367a);
        sb.append(", position=");
        sb.append(this.f20368b);
        sb.append(", buffered position=");
        sb.append(this.f20369c);
        sb.append(", speed=");
        sb.append(this.f20370d);
        sb.append(", updated=");
        sb.append(this.f20374h);
        sb.append(", actions=");
        sb.append(this.f20371e);
        sb.append(", error code=");
        sb.append(this.f20372f);
        sb.append(", error message=");
        sb.append(this.f20373g);
        sb.append(", custom actions=");
        sb.append(this.f20375i);
        sb.append(", active item id=");
        return GD0.m2527i(this.f20376j, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f20367a);
        parcel.writeLong(this.f20368b);
        parcel.writeFloat(this.f20370d);
        parcel.writeLong(this.f20374h);
        parcel.writeLong(this.f20369c);
        parcel.writeLong(this.f20371e);
        TextUtils.writeToParcel(this.f20373g, parcel, i);
        parcel.writeTypedList(this.f20375i);
        parcel.writeLong(this.f20376j);
        parcel.writeBundle(this.f20377k);
        parcel.writeInt(this.f20372f);
    }
}

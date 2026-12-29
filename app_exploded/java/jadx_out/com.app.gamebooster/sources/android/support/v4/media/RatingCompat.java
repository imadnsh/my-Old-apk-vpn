package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.unity3d.services.UnityAdsConstants;
import p000.DX0;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new DX0(21);

    /* renamed from: a */
    public final int f20355a;

    /* renamed from: b */
    public final float f20356b;

    public RatingCompat(int i, float f) {
        this.f20355a = i;
        this.f20356b = f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f20355a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f20355a);
        sb.append(" rating=");
        float f = this.f20356b;
        sb.append(f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f20355a);
        parcel.writeFloat(this.f20356b);
    }
}

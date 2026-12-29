package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p000.AbstractC10953fY0;
import p000.AbstractC11116gY0;
import p000.DX0;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new DX0(1);

    /* renamed from: a */
    public final String f20345a;

    /* renamed from: b */
    public final CharSequence f20346b;

    /* renamed from: c */
    public final CharSequence f20347c;

    /* renamed from: d */
    public final CharSequence f20348d;

    /* renamed from: e */
    public final Bitmap f20349e;

    /* renamed from: f */
    public final Uri f20350f;

    /* renamed from: g */
    public final Bundle f20351g;

    /* renamed from: h */
    public final Uri f20352h;

    /* renamed from: i */
    public MediaDescription f20353i;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f20345a = str;
        this.f20346b = charSequence;
        this.f20347c = charSequence2;
        this.f20348d = charSequence3;
        this.f20349e = bitmap;
        this.f20350f = uri;
        this.f20351g = bundle;
        this.f20352h = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f20346b) + ", " + ((Object) this.f20347c) + ", " + ((Object) this.f20348d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescription = this.f20353i;
        if (mediaDescription == null) {
            MediaDescription.Builder m29473b = AbstractC10953fY0.m29473b();
            AbstractC10953fY0.m29485n(m29473b, this.f20345a);
            AbstractC10953fY0.m29487p(m29473b, this.f20346b);
            AbstractC10953fY0.m29486o(m29473b, this.f20347c);
            AbstractC10953fY0.m29481j(m29473b, this.f20348d);
            AbstractC10953fY0.m29483l(m29473b, this.f20349e);
            AbstractC10953fY0.m29484m(m29473b, this.f20350f);
            AbstractC10953fY0.m29482k(m29473b, this.f20351g);
            AbstractC11116gY0.m29796b(m29473b, this.f20352h);
            mediaDescription = AbstractC10953fY0.m29472a(m29473b);
            this.f20353i = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i);
    }
}

package p000;

import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DX0 implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f2717a;

    public /* synthetic */ DX0(int i) {
        this.f2717a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01b9  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createFromParcel(final android.os.Parcel r14) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.DX0.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f2717a) {
            case 0:
                return new MediaBrowserCompat$MediaItem[i];
            case 1:
                return new MediaDescriptionCompat[i];
            case 2:
                return new MediaMetadataCompat[i];
            case 3:
                return new MediaSessionCompat$QueueItem[i];
            case 4:
                return new MediaSessionCompat$Token[i];
            case 5:
                return new E01[i];
            case 6:
                return new Q11[i];
            case 7:
                return new C10389c21[i];
            case 8:
                return new C13979y21[i];
            case 9:
                return new C14141z21[i];
            case 10:
                return new C11383i71[i];
            case 11:
                return new B71[i];
            case 12:
                return new ParcelImpl[i];
            case 13:
                return new C9217Kl1[i];
            case 14:
                return new C9271Ll1[i];
            case 15:
                return new C9325Ml1[i];
            case 16:
                return new ParcelableVolumeInfo[i];
            case 17:
                return new C9275Ln1[i];
            case 18:
                return new PlaybackStateCompat[i];
            case 19:
                return new C11012fs1[i];
            case 20:
                return new C11664js1[i];
            case 21:
                return new RatingCompat[i];
            case 22:
                return new C12881rI1[i];
            case 23:
                return new C11928lW1[i];
            case 24:
                return new C11765kW1[i];
            case 25:
                return new AW1[i];
            case 26:
                return new C13891xY1[i];
            case 27:
                return new C14053yY1[i];
            case 28:
                return new BY1[i];
            default:
                return new C13241tZ1[i];
        }
    }
}

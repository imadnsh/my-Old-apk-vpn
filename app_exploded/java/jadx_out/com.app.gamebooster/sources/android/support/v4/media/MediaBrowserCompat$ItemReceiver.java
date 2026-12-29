package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import p000.AbstractC12586pY0;
import p000.C12881rI1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class MediaBrowserCompat$ItemReceiver extends C12881rI1 {
    @Override // p000.C12881rI1
    /* renamed from: a */
    public final void mo9368a(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = AbstractC12586pY0.m33270M(bundle);
        }
        if (i != 0) {
            throw null;
        }
        if (bundle == null) {
            throw null;
        }
        if (!bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}

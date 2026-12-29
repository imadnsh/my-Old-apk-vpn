package com.ironsource.mediationsdk.ads.nativead.interfaces;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface NativeAdDataInterface {

    public static class Image {

        /* renamed from: a */
        private final Drawable f36151a;

        /* renamed from: b */
        private final Uri f36152b;

        public Image(Drawable drawable, Uri uri) {
            this.f36151a = drawable;
            this.f36152b = uri;
        }

        public final Drawable getDrawable() {
            return this.f36151a;
        }

        public final Uri getUri() {
            return this.f36152b;
        }
    }

    String getAdvertiser();

    String getBody();

    String getCallToAction();

    Image getIcon();

    String getTitle();
}

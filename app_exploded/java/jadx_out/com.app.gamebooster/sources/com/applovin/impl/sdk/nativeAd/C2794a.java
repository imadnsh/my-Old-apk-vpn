package com.applovin.impl.sdk.nativeAd;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.UUID;

/* renamed from: com.applovin.impl.sdk.nativeAd.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2794a extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final AppLovinNativeAdImpl f25820g;

    /* renamed from: h */
    private final a f25821h;

    /* renamed from: i */
    private final String f25822i;

    /* renamed from: com.applovin.impl.sdk.nativeAd.a$a */
    public interface a {
        /* renamed from: a */
        void mo14879a(AppLovinNativeAdImpl appLovinNativeAdImpl);
    }

    public C2794a(AppLovinNativeAdImpl appLovinNativeAdImpl, C2782l c2782l, a aVar) {
        super("TaskCacheNativeAd", c2782l);
        this.f25822i = UUID.randomUUID().toString();
        this.f25820g = appLovinNativeAdImpl;
        this.f25821h = aVar;
    }

    /* renamed from: a */
    private float m14877a(Uri uri) {
        FileInputStream fileInputStream;
        int i;
        int i2;
        File file = new File(uri.getPath());
        if (!file.exists()) {
            return -1.0f;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(fileInputStream, null, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } finally {
            }
        } catch (IOException e) {
            if (C2803p.m15039a()) {
                this.f25140c.m15051a(this.f25139b, "Failed to calculate aspect ratio", e);
            }
        }
        if (i <= 0 || i2 <= 0) {
            fileInputStream.close();
            return -1.0f;
        }
        float f = i / i2;
        fileInputStream.close();
        return f;
    }

    /* renamed from: b */
    private Uri m14878b(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Attempting to cache resource: " + uri);
        }
        String m14839a = this.f25138a.m14624I().m14839a(m13514a(), uri.toString(), this.f25820g.getCachePrefix(), Collections.EMPTY_LIST, false, false, 1, this.f25822i, AbstractC2615j2.m12721a(this.f25820g));
        if (TextUtils.isEmpty(m14839a)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to cache resource for uri: " + uri);
            }
            return null;
        }
        File m14836a = this.f25138a.m14624I().m14836a(m14839a, m13514a());
        if (m14836a != null) {
            Uri fromFile = Uri.fromFile(m14836a);
            if (fromFile != null) {
                return fromFile;
            }
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to extract Uri from image file");
            }
            return null;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "Unable to retrieve File from cached image filename = " + m14839a);
        }
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Begin caching ad #" + this.f25820g.getAdIdNumber() + "...");
        }
        Uri m14878b = m14878b(this.f25820g.getIconUri());
        if (m14878b != null) {
            this.f25820g.setIconUri(m14878b);
        }
        Uri m14878b2 = m14878b(this.f25820g.getMainImageUri());
        if (m14878b2 != null) {
            this.f25820g.setMainImageUri(m14878b2);
            float m14877a = m14877a(m14878b2);
            if (m14877a > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.f25820g.setMainImageAspectRatio(m14877a);
            }
        }
        Uri m14878b3 = m14878b(this.f25820g.getPrivacyIconUri());
        if (m14878b3 != null) {
            this.f25820g.setPrivacyIconUri(m14878b3);
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Finished caching ad #" + this.f25820g.getAdIdNumber());
        }
        this.f25821h.mo14879a(this.f25820g);
    }
}

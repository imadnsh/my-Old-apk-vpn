package com.applovin.impl.sdk.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.StrictMode;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.InputStream;
import java.net.URL;
import p000.RunnableC0400G7;
import p000.RunnableC1397V5;
import p000.RunnableC1614YN;
import p000.RunnableC9930Xr0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class ImageViewUtils {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15078a(String str, C2782l c2782l, ImageView imageView, Uri uri) {
        try {
            InputStream openStream = new URL(str).openStream();
            try {
                AppLovinSdkUtils.runOnUiThread(new RunnableC0400G7(c2782l, BitmapFactory.decodeStream(openStream), imageView, 19));
                if (openStream != null) {
                    openStream.close();
                }
            } finally {
            }
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("ImageViewUtils", "Failed to fetch image: " + uri, th);
            }
            c2782l.m14635Q().m15052a("ImageViewUtils", th);
            c2782l.m14617E().m14049a("ImageViewUtils", "setImageUri", th);
        }
    }

    public static void setAndDownscaleBitmap(ImageView imageView, Uri uri) {
        if (uri == null || imageView == null) {
            return;
        }
        C2782l c2782l = C2782l.f25691E0;
        if (c2782l == null) {
            C2803p.m15046h("ImageViewUtils", "SDK has not been initialized");
        } else {
            c2782l.m14706s0().m12647b().execute(new RunnableC9930Xr0(uri, imageView));
        }
    }

    public static void setAndDownscaleImageUri(ImageView imageView, Uri uri) {
        if (uri == null || imageView == null) {
            return;
        }
        if (imageView.getHeight() <= 0 || imageView.getWidth() <= 0) {
            imageView.post(new RunnableC9930Xr0(imageView, uri, 2));
        } else {
            setAndDownscaleBitmap(imageView, uri);
        }
    }

    public static void setImageUri(ImageView imageView, Uri uri, C2782l c2782l) {
        if (imageView == null || uri == null) {
            return;
        }
        String uri2 = uri.toString();
        if (URLUtil.isFileUrl(uri2) || URLUtil.isContentUrl(uri2)) {
            AppLovinSdkUtils.runOnUiThread(new RunnableC9930Xr0(imageView, uri, 0));
            return;
        }
        if (c2782l == null) {
            return;
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15050a("ImageViewUtils", "Fetching image: " + uri);
        }
        c2782l.m14706s0().m12647b().execute(new RunnableC1397V5(uri2, c2782l, imageView, uri, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15080b(ImageView imageView, Uri uri) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        imageView.setImageURI(uri);
        StrictMode.setThreadPolicy(allowThreadDiskReads);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15077a(C2782l c2782l, Bitmap bitmap, ImageView imageView) {
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15050a("ImageViewUtils", "Image fetched");
        }
        imageView.setImageDrawable(new BitmapDrawable(C2782l.m14609p().getResources(), bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15074a(Uri uri, ImageView imageView) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(uri.getPath(), options);
        int height = imageView.getHeight();
        int width = imageView.getWidth();
        if (height <= 0 || width <= 0) {
            Point m13652b = AbstractC2710p0.m13652b(imageView.getContext());
            height = Math.min(m13652b.x, m13652b.y);
            width = height;
        }
        int i2 = options.outHeight;
        int i3 = options.outWidth;
        if (i2 > height || i3 > width) {
            while (true) {
                int i4 = i * 2;
                if (i2 / i4 < height && i3 / i4 < width) {
                    break;
                } else {
                    i = i4;
                }
            }
        }
        options.inSampleSize = i;
        options.inJustDecodeBounds = false;
        C2782l.f25691E0.m14635Q();
        if (C2803p.m15039a()) {
            C2782l.f25691E0.m14635Q().m15050a("ImageViewUtils", "Loading image: " + uri.getLastPathSegment() + "...");
        }
        AppLovinSdkUtils.runOnUiThread(new RunnableC1614YN(15, imageView, BitmapFactory.decodeFile(uri.getPath(), options)));
    }
}

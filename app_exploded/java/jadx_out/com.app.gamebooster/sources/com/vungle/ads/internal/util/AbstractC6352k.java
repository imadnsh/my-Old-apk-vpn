package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.util.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC6352k {
    /* renamed from: a */
    public static Bitmap m28533a(String str, C6362u c6362u) {
        AbstractC10379bz0.m10865q(str, "assetFile");
        String name = new File(str).getName();
        AbstractC10379bz0.m10864p(name, "File(assetFile).name");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int m28532a = m28532a(options.outWidth, options.outHeight);
        if (m28532a <= 1) {
            return BitmapFactory.decodeFile(str);
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = m28532a;
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options2);
        if (decodeFile != null) {
            m28535a(name, options.outWidth, options.outHeight, m28532a, decodeFile, c6362u);
        }
        return decodeFile;
    }

    /* renamed from: a */
    public static Bitmap m28534a(byte[] bArr, C6362u c6362u) {
        AbstractC10379bz0.m10865q(bArr, "bytes");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int m28532a = m28532a(options.outWidth, options.outHeight);
        if (m28532a <= 1) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = m28532a;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
        if (decodeByteArray != null) {
            m28535a("base64", options.outWidth, options.outHeight, m28532a, decodeByteArray, c6362u);
        }
        return decodeByteArray;
    }

    /* renamed from: a */
    public static void m28535a(String str, int i, int i2, int i3, Bitmap bitmap, C6362u c6362u) {
        String str2 = "original=" + i + 'x' + i2 + ",decoded=" + bitmap.getWidth() + 'x' + bitmap.getHeight() + ",file=" + str;
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("BoundedBitmapDecoder", "Downsampled native image with sampleSize=" + i3 + ", " + str2);
        AnalyticsClient.INSTANCE.m27575c(Sdk.SDKMetric.SDKMetricType.NATIVE_IMAGE_DOWNSAMPLED, (long) i3, c6362u, str2);
    }

    /* renamed from: a */
    public static int m28532a(int i, int i2) {
        int i3 = 1;
        if (i <= 0 || i2 <= 0) {
            return 1;
        }
        while (true) {
            long j = i3;
            long max = Math.max(1L, i / j);
            long max2 = Math.max(1L, i2 / j);
            if (max <= 4096 && max2 <= 4096 && max * max2 <= 4194304) {
                return i3;
            }
            i3 *= 2;
        }
    }
}

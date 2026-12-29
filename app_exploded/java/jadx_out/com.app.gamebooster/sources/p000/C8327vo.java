package p000;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: vo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8327vo implements SH1 {

    /* renamed from: b */
    public static final C14075yg1 f59343b = C14075yg1.m36169a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* renamed from: c */
    public static final C14075yg1 f59344c = new C14075yg1("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, C14075yg1.f61328e);

    /* renamed from: a */
    public final C13210tK0 f59345a;

    public C8327vo(C13210tK0 c13210tK0) {
        this.f59345a = c13210tK0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [pr] */
    @Override // p000.J00
    /* renamed from: m */
    public final boolean mo3362m(Object obj, File file, C8721Bg1 c8721Bg1) {
        boolean z;
        Bitmap bitmap = (Bitmap) ((JH1) obj).get();
        C14075yg1 c14075yg1 = f59344c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c8721Bg1.m711a(c14075yg1);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = AbstractC13715wS0.f59737b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int intValue = ((Integer) c8721Bg1.m711a(f59343b)).intValue();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                fileOutputStream = AbstractC7152a.m31041k(new FileOutputStream(file), file);
                C13210tK0 c13210tK0 = this.f59345a;
                if (c13210tK0 != null) {
                    fileOutputStream = new C7917pr(fileOutputStream, c13210tK0);
                }
                bitmap.compress(compressFormat, intValue, fileOutputStream);
                fileOutputStream.close();
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
                z = true;
            } catch (IOException e) {
                if (Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                z = false;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + AbstractC10992fl2.m29625c(bitmap) + " in " + AbstractC13715wS0.m35396a(elapsedRealtimeNanos) + ", options format: " + c8721Bg1.m711a(c14075yg1) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z;
        } catch (Throwable th) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    @Override // p000.SH1
    /* renamed from: p */
    public final int mo3365p(C8721Bg1 c8721Bg1) {
        return 2;
    }
}

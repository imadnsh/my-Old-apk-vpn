package p000;

import android.graphics.Bitmap;

/* renamed from: ar0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10192ar0 {

    /* renamed from: c */
    public static final C10192ar0 f21545c;

    /* renamed from: a */
    public final Bitmap.Config f21546a;

    /* renamed from: b */
    public final Bitmap.Config f21547b;

    static {
        C9076Hw0 c9076Hw0 = new C9076Hw0(17, false);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        c9076Hw0.f6090b = config;
        c9076Hw0.f6091c = config;
        f21545c = new C10192ar0(c9076Hw0);
    }

    public C10192ar0(C9076Hw0 c9076Hw0) {
        this.f21546a = (Bitmap.Config) c9076Hw0.f6090b;
        this.f21547b = (Bitmap.Config) c9076Hw0.f6091c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C10192ar0.class != obj.getClass()) {
            return false;
        }
        C10192ar0 c10192ar0 = (C10192ar0) obj;
        return this.f21546a == c10192ar0.f21546a && this.f21547b == c10192ar0.f21547b;
    }

    public final int hashCode() {
        int ordinal = (this.f21546a.ordinal() - 552645669) * 31;
        Bitmap.Config config = this.f21547b;
        return (ordinal + (config != null ? config.ordinal() : 0)) * 29791;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageDecodeOptions{");
        C7473jU m1094j0 = C90.m1094j0(this);
        m1094j0.m31522d(100, "minDecodeIntervalMs");
        m1094j0.m31522d(Integer.MAX_VALUE, "maxDimensionPx");
        m1094j0.m31523e("decodePreviewFrame", false);
        m1094j0.m31523e("useLastFrameForPreview", false);
        m1094j0.m31523e("useEncodedImageForPreview", false);
        m1094j0.m31523e("decodeAllFrames", false);
        m1094j0.m31523e("forceStaticImage", false);
        m1094j0.m31524f(this.f21546a.name(), "bitmapConfigName");
        m1094j0.m31524f(this.f21547b.name(), "animatedBitmapConfigName");
        m1094j0.m31524f(null, "customImageDecoder");
        m1094j0.m31524f(null, "bitmapTransformation");
        m1094j0.m31524f(null, "colorSpace");
        return AbstractC0804Lz.m4595l(m1094j0.toString(), "}", sb);
    }
}

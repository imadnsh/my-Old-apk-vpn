package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Pair;

/* renamed from: No */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC0922No {

    /* renamed from: a */
    public static final C13497v42 f10436a = AbstractC13019s81.m34078U(new C8475y2(13));

    /* renamed from: a */
    public static final C9568Qz0 m5032a(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C13497v42 c13497v42 = f10436a;
        ByteBuffer byteBuffer = (ByteBuffer) ((C13454uq1) c13497v42.getValue()).mo3940b();
        if (byteBuffer == null) {
            C6769ib c6769ib = C8166tM.f57674a;
            byteBuffer = ByteBuffer.allocate(16384);
            AbstractC10379bz0.m10864p(byteBuffer, "allocate(...)");
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            options.inTempStorage = byteBuffer.array();
            Pair pair = null;
            BitmapFactory.decodeStream(inputStream, null, options);
            ColorSpace colorSpace = options.outColorSpace;
            int i = options.outWidth;
            int i2 = options.outHeight;
            C9568Qz0 c9568Qz0 = new C9568Qz0();
            c9568Qz0.f12837a = colorSpace;
            if (i != -1 && i2 != -1) {
                pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
            }
            c9568Qz0.f12838b = pair;
            return c9568Qz0;
        } finally {
            ((C13454uq1) c13497v42.getValue()).mo3939a(byteBuffer);
        }
    }

    /* renamed from: b */
    public static final int m5033b(Bitmap.Config config) {
        switch (config == null ? -1 : AbstractC0857Mo.f9637a[config.ordinal()]) {
            case 1:
                return 4;
            case 2:
                return 1;
            case 3:
            case 4:
                return 2;
            case 5:
                return 8;
            case 6:
            case 7:
                return 4;
            default:
                throw new UnsupportedOperationException("The provided Bitmap.Config is not supported");
        }
    }

    /* renamed from: c */
    public static final int m5034c(int i, int i2, Bitmap.Config config) {
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "width must be > 0, width is: ").toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i2, "height must be > 0, height is: ").toString());
        }
        int m5033b = m5033b(config);
        int i3 = i * i2 * m5033b;
        if (i3 > 0) {
            return i3;
        }
        StringBuilder m2533o = GD0.m2533o(i3, "size must be > 0: size: ", i, ", width: ", ", height: ");
        m2533o.append(i2);
        m2533o.append(", pixelSize: ");
        m2533o.append(m5033b);
        throw new IllegalStateException(m2533o.toString().toString());
    }

    /* renamed from: d */
    public static final int m5035d(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (NullPointerException unused) {
            return bitmap.getByteCount();
        }
    }
}

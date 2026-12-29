package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import java.util.HashMap;

/* renamed from: kT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11759kT1 {

    /* renamed from: a */
    public static final HashMap f50862a = new HashMap();

    /* renamed from: b */
    public static boolean f50863b;

    /* renamed from: a */
    public static Bitmap m31966a(View view, long j) {
        Canvas canvas;
        AbstractC10379bz0.m10865q(view, "source");
        C11596jT1 c11596jT1 = (C11596jT1) f50862a.get(view);
        if (c11596jT1 == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return null;
        }
        int width = view.getWidth() / 3;
        if (width < 1) {
            width = 1;
        }
        int height = view.getHeight() / 3;
        if (height < 1) {
            height = 1;
        }
        Bitmap bitmap = c11596jT1.f50014a;
        boolean z = (bitmap != null && bitmap.getWidth() == width && bitmap.getHeight() == height) ? false : true;
        if (z) {
            Bitmap bitmap2 = c11596jT1.f50014a;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            c11596jT1.f50014a = bitmap;
            c11596jT1.f50015b = new Canvas(bitmap);
            c11596jT1.f50016c = 0L;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if ((!z && uptimeMillis - c11596jT1.f50016c < j) || (canvas = c11596jT1.f50015b) == null) {
            return bitmap;
        }
        AbstractC10379bz0.m10862n(bitmap);
        bitmap.eraseColor(0);
        int save = canvas.save();
        float f = 1.0f / 3;
        canvas.scale(f, f);
        f50863b = true;
        try {
            view.draw(canvas);
            f50863b = false;
            canvas.restoreToCount(save);
            c11596jT1.f50016c = uptimeMillis;
            c11596jT1.f50018e++;
            return bitmap;
        } catch (Exception unused) {
            f50863b = false;
            canvas.restoreToCount(save);
            return bitmap;
        } catch (Throwable th) {
            f50863b = false;
            canvas.restoreToCount(save);
            throw th;
        }
    }
}

package p000;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class S91 extends W91 {

    /* renamed from: e */
    public IconCompat f13716e;

    /* renamed from: f */
    public IconCompat f13717f;

    /* renamed from: g */
    public boolean f13718g;

    @Override // p000.W91
    /* renamed from: a */
    public final void mo6667a(C1320Ts c1320Ts) {
        Bitmap bitmap;
        Notification.Builder builder = (Notification.Builder) c1320Ts.f15039c;
        Context context = (Context) c1320Ts.f15038b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle((CharSequence) this.f16771c);
        IconCompat iconCompat = this.f13716e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                R91.m6252a(bigContentTitle, iconCompat.m9586e(context));
            } else if (iconCompat.m9584c() == 1) {
                IconCompat iconCompat2 = this.f13716e;
                int i = iconCompat2.f20837a;
                if (i == -1) {
                    Object obj = iconCompat2.f20838b;
                    bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i == 1) {
                    bitmap = (Bitmap) iconCompat2.f20838b;
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                    }
                    Bitmap bitmap2 = (Bitmap) iconCompat2.f20838b;
                    int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.6666667f);
                    Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    float f = min;
                    float f2 = 0.5f * f;
                    float f3 = 0.9166667f * f2;
                    float f4 = 0.010416667f * f;
                    paint.setColor(0);
                    paint.setShadowLayer(f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f * 0.020833334f, 1023410176);
                    canvas.drawCircle(f2, f2, f3, paint);
                    paint.setShadowLayer(f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 503316480);
                    canvas.drawCircle(f2, f2, f3, paint);
                    paint.clearShadowLayer();
                    paint.setColor(-16777216);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    matrix.setTranslate((-(bitmap2.getWidth() - min)) / 2.0f, (-(bitmap2.getHeight() - min)) / 2.0f);
                    bitmapShader.setLocalMatrix(matrix);
                    paint.setShader(bitmapShader);
                    canvas.drawCircle(f2, f2, f3, paint);
                    canvas.setBitmap(null);
                    bitmap = createBitmap;
                }
                bigContentTitle = bigContentTitle.bigPicture(bitmap);
            }
        }
        if (this.f13718g) {
            IconCompat iconCompat3 = this.f13717f;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                Q91.m5928a(bigContentTitle, iconCompat3.m9586e(context));
            }
        }
        if (this.f16769a) {
            bigContentTitle.setSummaryText((CharSequence) this.f16772d);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            R91.m6254c(bigContentTitle, false);
            R91.m6253b(bigContentTitle, null);
        }
    }

    @Override // p000.W91
    /* renamed from: d */
    public final String mo6668d() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}

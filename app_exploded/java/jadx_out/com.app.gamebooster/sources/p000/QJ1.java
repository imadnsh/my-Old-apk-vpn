package p000;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QJ1 extends ZJ1 {

    /* renamed from: y */
    public static final /* synthetic */ int f12390y = 0;

    /* renamed from: u */
    public final Paint f12391u;

    /* renamed from: v */
    public final Bitmap f12392v;

    /* renamed from: w */
    public WeakReference f12393w;

    /* renamed from: x */
    public RectF f12394x;

    public QJ1(Resources resources, Bitmap bitmap, Paint paint) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.f12391u = paint2;
        Paint paint3 = new Paint(1);
        this.f12394x = null;
        this.f12392v = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
    }

    @Override // p000.ZJ1
    /* renamed from: b */
    public final void mo6001b() {
        super.mo6001b();
        if (this.f12394x == null) {
            this.f12394x = new RectF();
        }
        this.f19179q.mapRect(this.f12394x, this.f19172j);
    }

    @Override // p000.ZJ1, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Shader shader;
        AbstractC12602pe0.m33331F();
        if (!(this.f19164b && this.f12392v != null)) {
            super.draw(canvas);
            AbstractC12602pe0.m33331F();
            return;
        }
        mo6001b();
        m8949a();
        WeakReference weakReference = this.f12393w;
        Paint paint = this.f12391u;
        Bitmap bitmap = this.f12392v;
        if (weakReference == null || weakReference.get() != bitmap) {
            this.f12393w = new WeakReference(bitmap);
            if (bitmap != null) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.f19166d = true;
            }
        }
        if (this.f19166d && (shader = paint.getShader()) != null) {
            shader.setLocalMatrix(this.f19179q);
            this.f19166d = false;
        }
        paint.setFilterBitmap(this.f19180r);
        int save = canvas.save();
        canvas.concat(this.f19178p);
        RectF rectF = this.f12394x;
        Path path = this.f19165c;
        if (rectF != null) {
            int save2 = canvas.save();
            canvas.clipRect(this.f12394x);
            canvas.drawPath(path, paint);
            canvas.restoreToCount(save2);
        } else {
            canvas.drawPath(path, paint);
        }
        canvas.restoreToCount(save);
        AbstractC12602pe0.m33331F();
    }

    @Override // p000.ZJ1, p000.PJ1
    /* renamed from: n */
    public final void mo5602n() {
    }

    @Override // p000.ZJ1, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        super.setAlpha(i);
        Paint paint = this.f12391u;
        if (i != paint.getAlpha()) {
            paint.setAlpha(i);
            super.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // p000.ZJ1, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f12391u.setColorFilter(colorFilter);
    }
}

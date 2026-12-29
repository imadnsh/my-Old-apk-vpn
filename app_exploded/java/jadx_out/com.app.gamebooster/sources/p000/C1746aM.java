package p000;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: aM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1746aM extends Drawable {

    /* renamed from: a */
    public String f19970a;

    /* renamed from: b */
    public int f19971b;

    /* renamed from: c */
    public int f19972c;

    /* renamed from: d */
    public int f19973d;

    /* renamed from: e */
    public WL1 f19974e;

    /* renamed from: g */
    public int f19976g;

    /* renamed from: h */
    public int f19977h;

    /* renamed from: n */
    public int f19983n;

    /* renamed from: o */
    public int f19984o;

    /* renamed from: p */
    public int f19985p;

    /* renamed from: q */
    public int f19986q;

    /* renamed from: r */
    public int f19987r;

    /* renamed from: s */
    public long f19988s;

    /* renamed from: f */
    public HashMap f19975f = new HashMap();

    /* renamed from: i */
    public final int f19978i = 80;

    /* renamed from: j */
    public final Paint f19979j = new Paint(1);

    /* renamed from: k */
    public final Matrix f19980k = new Matrix();

    /* renamed from: l */
    public final Rect f19981l = new Rect();

    /* renamed from: m */
    public final RectF f19982m = new RectF();

    public C1746aM() {
        m9241b();
    }

    /* renamed from: a */
    public final void m9240a(Canvas canvas, String str, String str2, int i) {
        String m4593j = AbstractC0804Lz.m4593j(str, ": ");
        Paint paint = this.f19979j;
        float measureText = paint.measureText(m4593j);
        float measureText2 = paint.measureText(str2);
        paint.setColor(1711276032);
        int i2 = this.f19986q;
        int i3 = this.f19987r;
        canvas.drawRect(i2 - 4, i3 + 8, i2 + measureText + measureText2 + 4.0f, i3 + this.f19985p + 8, paint);
        paint.setColor(-1);
        canvas.drawText(m4593j, this.f19986q, this.f19987r, paint);
        paint.setColor(i);
        canvas.drawText(str2, this.f19986q + measureText, this.f19987r, paint);
        this.f19987r += this.f19985p;
    }

    /* renamed from: b */
    public final void m9241b() {
        this.f19971b = -1;
        this.f19972c = -1;
        this.f19973d = -1;
        this.f19975f = new HashMap();
        this.f19976g = -1;
        this.f19977h = -1;
        this.f19970a = "none";
        invalidateSelf();
        this.f19988s = -1L;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.f19979j;
        paint.setStyle(style);
        paint.setStrokeWidth(2.0f);
        paint.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, paint);
        Paint.Style style2 = Paint.Style.FILL;
        paint.setStyle(style2);
        paint.setColor(0);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, paint);
        paint.setStyle(style2);
        paint.setStrokeWidth(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        paint.setColor(-1);
        this.f19986q = this.f19983n;
        this.f19987r = this.f19984o;
        m9240a(canvas, "ID", this.f19970a, -1);
        int width = bounds.width();
        int height = bounds.height();
        Locale locale = Locale.US;
        m9240a(canvas, "D", width + "x" + height, -1);
        if (bounds.height() > 0) {
            m9240a(canvas, "DAR", String.valueOf(Float.valueOf(bounds.width() / bounds.height())), -1);
        }
        int i = this.f19971b;
        int i2 = this.f19972c;
        WL1 wl1 = this.f19974e;
        int width2 = getBounds().width();
        int height2 = getBounds().height();
        int i3 = -65536;
        if (width2 > 0 && height2 > 0 && i > 0 && i2 > 0) {
            if (wl1 != null) {
                Rect rect = this.f19981l;
                rect.top = 0;
                rect.left = 0;
                rect.right = width2;
                rect.bottom = height2;
                Matrix matrix = this.f19980k;
                matrix.reset();
                ((Uv2) wl1).m7537K(matrix, this.f19981l, i, i2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                RectF rectF = this.f19982m;
                rectF.top = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                rectF.left = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                rectF.right = i;
                rectF.bottom = i2;
                matrix.mapRect(rectF);
                int width3 = (int) rectF.width();
                int height3 = (int) rectF.height();
                width2 = Math.min(width2, width3);
                height2 = Math.min(height2, height3);
            }
            float f = width2;
            float f2 = f * 0.1f;
            float f3 = f * 0.5f;
            float f4 = height2;
            float f5 = 0.1f * f4;
            float f6 = f4 * 0.5f;
            int abs = Math.abs(i - width2);
            int abs2 = Math.abs(i2 - height2);
            float f7 = abs;
            if (f7 < f2 && abs2 < f5) {
                i3 = -16711936;
            } else if (f7 < f3 && abs2 < f6) {
                i3 = -256;
            }
        }
        m9240a(canvas, "I", this.f19971b + "x" + this.f19972c, i3);
        int i4 = this.f19972c;
        if (i4 > 0) {
            m9240a(canvas, "IAR", String.valueOf(Float.valueOf(this.f19971b / i4)), -1);
        }
        m9240a(canvas, "I", AbstractC8323vk.m35198i(this.f19973d / 1024, " KiB"), -1);
        int i5 = this.f19976g;
        if (i5 > 0) {
            m9240a(canvas, "anim", GD0.m2524f(i5, "f ", this.f19977h, ", l "), -1);
        }
        WL1 wl12 = this.f19974e;
        if (wl12 != null) {
            m9240a(canvas, "scale", String.valueOf(wl12), -1);
        }
        long j = this.f19988s;
        if (j >= 0) {
            m9240a(canvas, "t", j + " ms", -1);
        }
        for (Map.Entry entry : this.f19975f.entrySet()) {
            m9240a(canvas, (String) entry.getKey(), (String) entry.getValue(), -1);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int min = Math.min(40, Math.max(10, Math.min(rect.width() / 8, rect.height() / 9)));
        this.f19979j.setTextSize(min);
        int i = min + 8;
        this.f19985p = i;
        int i2 = this.f19978i;
        if (i2 == 80) {
            this.f19985p = i * (-1);
        }
        this.f19983n = rect.left + 10;
        this.f19984o = i2 == 80 ? rect.bottom - 10 : rect.top + 20;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

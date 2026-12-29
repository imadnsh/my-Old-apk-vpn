package p000;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.media3.common.util.Assertions;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V22 {

    /* renamed from: A */
    public int f15975A;

    /* renamed from: B */
    public int f15976B;

    /* renamed from: C */
    public int f15977C;

    /* renamed from: D */
    public int f15978D;

    /* renamed from: E */
    public StaticLayout f15979E;

    /* renamed from: F */
    public StaticLayout f15980F;

    /* renamed from: G */
    public int f15981G;

    /* renamed from: H */
    public int f15982H;

    /* renamed from: I */
    public int f15983I;

    /* renamed from: J */
    public Rect f15984J;

    /* renamed from: a */
    public final float f15985a;

    /* renamed from: b */
    public final float f15986b;

    /* renamed from: c */
    public final float f15987c;

    /* renamed from: d */
    public final float f15988d;

    /* renamed from: e */
    public final float f15989e;

    /* renamed from: f */
    public final TextPaint f15990f;

    /* renamed from: g */
    public final Paint f15991g;

    /* renamed from: h */
    public final Paint f15992h;

    /* renamed from: i */
    public CharSequence f15993i;

    /* renamed from: j */
    public Layout.Alignment f15994j;

    /* renamed from: k */
    public Bitmap f15995k;

    /* renamed from: l */
    public float f15996l;

    /* renamed from: m */
    public int f15997m;

    /* renamed from: n */
    public int f15998n;

    /* renamed from: o */
    public float f15999o;

    /* renamed from: p */
    public int f16000p;

    /* renamed from: q */
    public float f16001q;

    /* renamed from: r */
    public float f16002r;

    /* renamed from: s */
    public int f16003s;

    /* renamed from: t */
    public int f16004t;

    /* renamed from: u */
    public int f16005u;

    /* renamed from: v */
    public int f16006v;

    /* renamed from: w */
    public int f16007w;

    /* renamed from: x */
    public float f16008x;

    /* renamed from: y */
    public float f16009y;

    /* renamed from: z */
    public float f16010z;

    public V22(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f15989e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f15988d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f15985a = round;
        this.f15986b = round;
        this.f15987c = round;
        TextPaint textPaint = new TextPaint();
        this.f15990f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f15991g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f15992h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* renamed from: a */
    public final void m7566a(Canvas canvas, boolean z) {
        Canvas canvas2;
        if (!z) {
            Assertions.checkNotNull(this.f15984J);
            Assertions.checkNotNull(this.f15995k);
            canvas.drawBitmap(this.f15995k, (Rect) null, this.f15984J, this.f15992h);
            return;
        }
        StaticLayout staticLayout = this.f15979E;
        StaticLayout staticLayout2 = this.f15980F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(this.f15981G, this.f15982H);
        if (Color.alpha(this.f16005u) > 0) {
            int i = this.f16005u;
            Paint paint = this.f15991g;
            paint.setColor(i);
            canvas2 = canvas;
            canvas2.drawRect(-this.f15983I, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, staticLayout.getWidth() + this.f15983I, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        int i2 = this.f16007w;
        TextPaint textPaint = this.f15990f;
        if (i2 == 1) {
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.f15985a);
            textPaint.setColor(this.f16006v);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else {
            float f = this.f15986b;
            if (i2 == 2) {
                float f2 = this.f15987c;
                textPaint.setShadowLayer(f, f2, f2, this.f16006v);
            } else if (i2 == 3 || i2 == 4) {
                boolean z2 = i2 == 3;
                int i3 = z2 ? -1 : this.f16006v;
                int i4 = z2 ? this.f16006v : -1;
                float f3 = f / 2.0f;
                textPaint.setColor(this.f16003s);
                textPaint.setStyle(Paint.Style.FILL);
                float f4 = -f3;
                textPaint.setShadowLayer(f, f4, f4, i3);
                staticLayout2.draw(canvas2);
                textPaint.setShadowLayer(f, f3, f3, i4);
            }
        }
        textPaint.setColor(this.f16003s);
        textPaint.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint.setShadowLayer(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
        canvas2.restoreToCount(save);
    }
}

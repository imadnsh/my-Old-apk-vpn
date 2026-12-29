package io.sentry.android.replay.util;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;
import p000.C12994s00;

/* renamed from: io.sentry.android.replay.util.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7094b extends Drawable {

    /* renamed from: d */
    public static final int f48512d = Color.argb(32, 255, 20, 20);

    /* renamed from: e */
    public static final int f48513e = Color.argb(128, 255, 20, 20);

    /* renamed from: a */
    public final Paint f48514a = new Paint(1);

    /* renamed from: b */
    public final Rect f48515b = new Rect();

    /* renamed from: c */
    public final Object f48516c = C12994s00.f56619a;

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        Paint paint = this.f48514a;
        paint.setTextSize(32.0f);
        paint.setColor(-16777216);
        paint.setStrokeWidth(6.0f);
        for (Rect rect : this.f48516c) {
            paint.setColor(f48512d);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            canvas.drawRect(rect, paint);
            paint.setColor(f48513e);
            Paint.Style style2 = Paint.Style.STROKE;
            paint.setStyle(style2);
            canvas.drawRect(rect, paint);
            StringBuilder sb = new StringBuilder();
            sb.append(rect.left);
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb.append(rect.top);
            String sb2 = sb.toString();
            int length = sb2.length();
            Rect rect2 = this.f48515b;
            paint.getTextBounds(sb2, 0, length, rect2);
            float f = rect.left;
            float f2 = rect.top;
            paint.setColor(-1);
            paint.setStyle(style2);
            canvas.drawText(sb2, f, f2, paint);
            paint.setColor(-16777216);
            paint.setStyle(style);
            canvas.drawText(sb2, f, f2, paint);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(rect.right);
            sb3.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb3.append(rect.bottom);
            String sb4 = sb3.toString();
            paint.getTextBounds(sb4, 0, sb4.length(), rect2);
            float width = rect.right - rect2.width();
            float height = rect.bottom + rect2.height();
            paint.setColor(-1);
            paint.setStyle(style2);
            canvas.drawText(sb4, width, height, paint);
            paint.setColor(-16777216);
            paint.setStyle(style);
            canvas.drawText(sb4, width, height, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

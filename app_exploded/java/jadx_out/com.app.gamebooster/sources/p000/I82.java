package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class I82 extends ReplacementSpan implements InterfaceC11072gC1 {

    /* renamed from: a */
    public final int f6206a;

    /* renamed from: b */
    public final int f6207b;

    /* renamed from: c */
    public final int f6208c;

    public I82(int i, int i2, int i3) {
        this.f6206a = i;
        this.f6207b = i2;
        this.f6208c = i3;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        AbstractC10379bz0.m10865q(paint, "paint");
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        AbstractC10379bz0.m10865q(paint, "paint");
        if (fontMetricsInt != null) {
            int i3 = -this.f6208c;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        return this.f6207b;
    }
}

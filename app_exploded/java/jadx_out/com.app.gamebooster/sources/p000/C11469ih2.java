package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* renamed from: ih2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11469ih2 extends ReplacementSpan {

    /* renamed from: b */
    public final C11306hh2 f47258b;

    /* renamed from: e */
    public TextPaint f47261e;

    /* renamed from: a */
    public final Paint.FontMetricsInt f47257a = new Paint.FontMetricsInt();

    /* renamed from: c */
    public short f47259c = -1;

    /* renamed from: d */
    public float f47260d = 1.0f;

    public C11469ih2(C11306hh2 c11306hh2) {
        AbstractC12776qh2.m33656q(c11306hh2, "rasterizer cannot be null");
        this.f47258b = c11306hh2;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f47261e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f47261e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            characterStyle.updateDrawState(textPaint);
                        }
                    }
                }
            }
            if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.f47259c, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        C0972OZ.m5261a().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        C11306hh2 c11306hh2 = this.f47258b;
        C1320Ts c1320Ts = c11306hh2.f46509b;
        Typeface typeface = (Typeface) c1320Ts.f15041e;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) c1320Ts.f15039c, c11306hh2.f46508a * 2, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f47257a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C11306hh2 c11306hh2 = this.f47258b;
        this.f47260d = abs / (c11306hh2.m30098b().m2293a(14) != 0 ? ((ByteBuffer) r8.f4284d).getShort(r1 + r8.f4281a) : (short) 0);
        C11362i01 m30098b = c11306hh2.m30098b();
        int m2293a = m30098b.m2293a(14);
        if (m2293a != 0) {
            ((ByteBuffer) m30098b.f4284d).getShort(m2293a + m30098b.f4281a);
        }
        short s = (short) ((c11306hh2.m30098b().m2293a(12) != 0 ? ((ByteBuffer) r5.f4284d).getShort(r7 + r5.f4281a) : (short) 0) * this.f47260d);
        this.f47259c = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}

package p000;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* renamed from: Gq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9011Gq1 {

    /* renamed from: a */
    public final TextPaint f5299a;

    /* renamed from: b */
    public final TextDirectionHeuristic f5300b;

    /* renamed from: c */
    public final int f5301c;

    /* renamed from: d */
    public final int f5302d;

    public C9011Gq1(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
        PrecomputedText.Params.Builder breakStrategy;
        PrecomputedText.Params.Builder hyphenationFrequency;
        PrecomputedText.Params.Builder textDirection;
        if (Build.VERSION.SDK_INT >= 29) {
            breakStrategy = AbstractC8953Fo1.m2399h(textPaint).setBreakStrategy(i);
            hyphenationFrequency = breakStrategy.setHyphenationFrequency(i2);
            textDirection = hyphenationFrequency.setTextDirection(textDirectionHeuristic);
            textDirection.build();
        }
        this.f5299a = textPaint;
        this.f5300b = textDirectionHeuristic;
        this.f5301c = i;
        this.f5302d = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9011Gq1)) {
            return false;
        }
        C9011Gq1 c9011Gq1 = (C9011Gq1) obj;
        if (this.f5301c != c9011Gq1.f5301c || this.f5302d != c9011Gq1.f5302d) {
            return false;
        }
        TextPaint textPaint = this.f5299a;
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = c9011Gq1.f5299a;
        if (textSize != textPaint2.getTextSize() || textPaint.getTextScaleX() != textPaint2.getTextScaleX() || textPaint.getTextSkewX() != textPaint2.getTextSkewX() || textPaint.getLetterSpacing() != textPaint2.getLetterSpacing() || !TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) || textPaint.getFlags() != textPaint2.getFlags() || !textPaint.getTextLocales().equals(textPaint2.getTextLocales())) {
            return false;
        }
        if (textPaint.getTypeface() == null) {
            if (textPaint2.getTypeface() != null) {
                return false;
            }
        } else if (!textPaint.getTypeface().equals(textPaint2.getTypeface())) {
            return false;
        }
        return this.f5300b == c9011Gq1.f5300b;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f5299a;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f5300b, Integer.valueOf(this.f5301c), Integer.valueOf(this.f5302d));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f5299a;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb.append(", textLocale=" + textPaint.getTextLocales());
        sb.append(", typeface=" + textPaint.getTypeface());
        sb.append(", variationSettings=" + textPaint.getFontVariationSettings());
        sb.append(", textDir=" + this.f5300b);
        sb.append(", breakStrategy=" + this.f5301c);
        sb.append(", hyphenationFrequency=" + this.f5302d);
        sb.append("}");
        return sb.toString();
    }

    public C9011Gq1(PrecomputedText.Params params) {
        TextPaint textPaint;
        TextDirectionHeuristic textDirection;
        int breakStrategy;
        int hyphenationFrequency;
        textPaint = params.getTextPaint();
        this.f5299a = textPaint;
        textDirection = params.getTextDirection();
        this.f5300b = textDirection;
        breakStrategy = params.getBreakStrategy();
        this.f5301c = breakStrategy;
        hyphenationFrequency = params.getHyphenationFrequency();
        this.f5302d = hyphenationFrequency;
    }
}

package p000;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: Vm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1443Vm extends MetricAffectingSpan {

    /* renamed from: a */
    public final /* synthetic */ int f16469a;

    /* renamed from: b */
    public final float f16470b;

    public /* synthetic */ C1443Vm(float f, int i) {
        this.f16469a = i;
        this.f16470b = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f16469a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f16470b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f16470b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f16469a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f16470b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f16470b);
                break;
        }
    }
}

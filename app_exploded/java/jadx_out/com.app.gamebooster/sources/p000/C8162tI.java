package p000;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: tI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8162tI extends MetricAffectingSpan implements InterfaceC11072gC1 {

    /* renamed from: a */
    public final float f57641a;

    public C8162tI(float f) {
        this.f57641a = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC10379bz0.m10865q(textPaint, "paint");
        float f = this.f57641a;
        if (Float.isNaN(f)) {
            return;
        }
        textPaint.setLetterSpacing(f);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        AbstractC10379bz0.m10865q(textPaint, "paint");
        float f = this.f57641a;
        if (Float.isNaN(f)) {
            return;
        }
        textPaint.setLetterSpacing(f);
    }
}

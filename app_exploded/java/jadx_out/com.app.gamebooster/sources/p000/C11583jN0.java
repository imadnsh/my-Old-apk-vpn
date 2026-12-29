package p000;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: jN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11583jN0 extends MetricAffectingSpan {

    /* renamed from: a */
    public final float f49967a;

    public C11583jN0(float f) {
        this.f49967a = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setLetterSpacing(this.f49967a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setLetterSpacing(this.f49967a);
    }
}

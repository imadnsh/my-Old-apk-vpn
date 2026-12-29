package p000;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: Lb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9249Lb0 extends MetricAffectingSpan {

    /* renamed from: a */
    public final /* synthetic */ int f8775a;

    /* renamed from: b */
    public final Object f8776b;

    public /* synthetic */ C9249Lb0(Object obj, int i) {
        this.f8775a = i;
        this.f8776b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f8775a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f8776b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f8776b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f8775a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f8776b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f8776b);
                break;
        }
    }
}

package p000;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* renamed from: uI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8227uI implements LineHeightSpan, InterfaceC11072gC1 {

    /* renamed from: a */
    public final int f58346a;

    public C8227uI(float f) {
        this.f58346a = (int) Math.ceil(f);
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        AbstractC10379bz0.m10865q(charSequence, "text");
        AbstractC10379bz0.m10865q(fontMetricsInt, "fm");
        double d = (this.f58346a - ((-r8) + fontMetricsInt.descent)) / 2.0f;
        fontMetricsInt.ascent = fontMetricsInt.ascent - ((int) Math.ceil(d));
        fontMetricsInt.descent += (int) Math.floor(d);
        if (i == 0) {
            fontMetricsInt.top = fontMetricsInt.ascent;
        }
        if (i2 == charSequence.length()) {
            fontMetricsInt.bottom = fontMetricsInt.descent;
        }
    }
}

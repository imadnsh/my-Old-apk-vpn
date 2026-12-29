package p000;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: KW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0708KW extends CharacterStyle implements UpdateAppearance {

    /* renamed from: a */
    public final AbstractC0626JW f7990a;

    public C0708KW(AbstractC0626JW abstractC0626JW) {
        this.f7990a = abstractC0626JW;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            G70 g70 = G70.f4784a;
            AbstractC0626JW abstractC0626JW = this.f7990a;
            if (AbstractC10379bz0.m10859k(abstractC0626JW, g70)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(abstractC0626JW instanceof F12)) {
                throw new NoWhenBranchMatchedException();
            }
            textPaint.setStyle(Paint.Style.STROKE);
            F12 f12 = (F12) abstractC0626JW;
            textPaint.setStrokeWidth(f12.f3919a);
            textPaint.setStrokeMiter(f12.f3920b);
            int i = f12.f3922d;
            textPaint.setStrokeJoin(i == 0 ? Paint.Join.MITER : i == 1 ? Paint.Join.ROUND : i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER);
            int i2 = f12.f3921c;
            textPaint.setStrokeCap(i2 == 0 ? Paint.Cap.BUTT : i2 == 1 ? Paint.Cap.ROUND : i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
            f12.getClass();
            textPaint.setPathEffect(null);
        }
    }
}

package p000;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* renamed from: kB1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11721kB1 extends CharacterStyle implements UpdateAppearance, InterfaceC11072gC1 {

    /* renamed from: a */
    public final float f50681a;

    public C11721kB1(float f) {
        this.f50681a = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC10379bz0.m10865q(textPaint, "paint");
        float alpha = Color.alpha(textPaint.getColor());
        float f = this.f50681a;
        textPaint.setAlpha(C10987fk0.m29576l0(alpha * f));
        if (textPaint.bgColor != 0) {
            textPaint.bgColor = Color.argb(C10987fk0.m29576l0(Color.alpha(r0) * f), Color.red(textPaint.bgColor), Color.green(textPaint.bgColor), Color.blue(textPaint.bgColor));
        }
    }
}

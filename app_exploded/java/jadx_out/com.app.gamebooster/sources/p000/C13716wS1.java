package p000;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* renamed from: wS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13716wS1 extends CharacterStyle {

    /* renamed from: a */
    public final int f59738a;

    /* renamed from: b */
    public final float f59739b;

    /* renamed from: c */
    public final float f59740c;

    /* renamed from: d */
    public final float f59741d;

    public C13716wS1(float f, float f2, float f3, int i) {
        this.f59738a = i;
        this.f59739b = f;
        this.f59740c = f2;
        this.f59741d = f3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f59741d, this.f59739b, this.f59740c, this.f59738a);
    }
}

package p000;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* renamed from: xS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13879xS1 extends CharacterStyle implements InterfaceC11072gC1 {

    /* renamed from: a */
    public final float f60392a;

    /* renamed from: b */
    public final float f60393b;

    /* renamed from: c */
    public final float f60394c;

    /* renamed from: d */
    public final int f60395d;

    public C13879xS1(float f, float f2, float f3, int i) {
        this.f60392a = f;
        this.f60393b = f2;
        this.f60394c = f3;
        this.f60395d = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC10379bz0.m10865q(textPaint, "textPaint");
        textPaint.setShadowLayer(this.f60394c, this.f60392a, this.f60393b, this.f60395d);
    }
}

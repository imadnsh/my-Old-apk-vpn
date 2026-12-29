package p000;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* renamed from: rS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12901rS1 extends CharacterStyle implements UpdateAppearance {

    /* renamed from: a */
    public final AbstractC12738qS1 f56160a;

    /* renamed from: b */
    public final float f56161b;

    /* renamed from: c */
    public final C9433Ol1 f56162c = AbstractC11621je0.m31648I(new C12417oV1(9205357640488583168L));

    /* renamed from: d */
    public final C8024rR f56163d = AbstractC11621je0.m31691t(new KN1(this, 3));

    public C12901rS1(AbstractC12738qS1 abstractC12738qS1, float f) {
        this.f56160a = abstractC12738qS1;
        this.f56161b = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Uv2.m7513k0(textPaint, this.f56161b);
        textPaint.setShader((Shader) this.f56163d.getValue());
    }
}

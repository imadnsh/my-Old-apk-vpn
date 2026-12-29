package p000;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* renamed from: w72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13669w72 extends CharacterStyle {

    /* renamed from: a */
    public final boolean f59542a;

    /* renamed from: b */
    public final boolean f59543b;

    public C13669w72(boolean z, boolean z2) {
        this.f59542a = z;
        this.f59543b = z2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f59542a);
        textPaint.setStrikeThruText(this.f59543b);
    }
}

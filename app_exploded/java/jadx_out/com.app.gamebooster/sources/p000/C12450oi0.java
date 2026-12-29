package p000;

import android.text.TextPaint;

/* renamed from: oi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12450oi0 extends AbstractC6490eM {

    /* renamed from: l */
    public final CharSequence f54214l;

    /* renamed from: m */
    public final TextPaint f54215m;

    public C12450oi0(CharSequence charSequence, TextPaint textPaint) {
        this.f54214l = charSequence;
        this.f54215m = textPaint;
    }

    @Override // p000.AbstractC6490eM
    /* renamed from: e0 */
    public final int mo29101e0(int i) {
        int textRunCursor;
        CharSequence charSequence = this.f54214l;
        textRunCursor = this.f54215m.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
        return textRunCursor;
    }

    @Override // p000.AbstractC6490eM
    /* renamed from: i0 */
    public final int mo29102i0(int i) {
        int textRunCursor;
        CharSequence charSequence = this.f54214l;
        textRunCursor = this.f54215m.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
        return textRunCursor;
    }
}

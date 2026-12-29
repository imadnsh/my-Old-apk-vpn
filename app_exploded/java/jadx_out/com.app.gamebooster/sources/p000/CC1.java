package p000;

import android.text.TextPaint;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CC1 implements InterfaceC11072gC1 {

    /* renamed from: a */
    public final TextPaint f1729a;

    public CC1(TextPaint textPaint) {
        this.f1729a = textPaint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CC1) && AbstractC10379bz0.m10859k(this.f1729a, ((CC1) obj).f1729a);
    }

    public final int hashCode() {
        return this.f1729a.hashCode();
    }

    public final String toString() {
        return "ReactTextPaintHolderSpan(textPaint=" + this.f1729a + ")";
    }
}

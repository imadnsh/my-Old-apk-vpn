package p000;

import android.view.textclassifier.TextClassification;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y62 {

    /* renamed from: a */
    public final CharSequence f18262a;

    /* renamed from: b */
    public final long f18263b;

    /* renamed from: c */
    public final TextClassification f18264c;

    public Y62(CharSequence charSequence, long j, TextClassification textClassification) {
        this.f18262a = charSequence;
        this.f18263b = j;
        this.f18264c = textClassification;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y62)) {
            return false;
        }
        Y62 y62 = (Y62) obj;
        return AbstractC10379bz0.m10859k(this.f18262a, y62.f18262a) && C13512v92.m35087b(this.f18263b, y62.f18263b) && AbstractC10379bz0.m10859k(this.f18264c, y62.f18264c);
    }

    public final int hashCode() {
        int hashCode = this.f18262a.hashCode() * 31;
        int i = C13512v92.f58876c;
        return this.f18264c.hashCode() + AbstractC9327Mm1.m4799f(hashCode, 31, this.f18263b);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.f18262a) + ", selection=" + ((Object) C13512v92.m35093h(this.f18263b)) + ", textClassification=" + this.f18264c + ')';
    }
}

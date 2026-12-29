package p000;

/* renamed from: wh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13752wh0 implements Appendable {

    /* renamed from: a */
    public final Appendable f59878a;

    /* renamed from: b */
    public boolean f59879b = true;

    public C13752wh0(Appendable appendable) {
        this.f59878a = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        boolean z = this.f59879b;
        Appendable appendable = this.f59878a;
        if (z) {
            this.f59879b = false;
            appendable.append("  ");
        }
        this.f59879b = c == '\n';
        appendable.append(c);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z = this.f59879b;
        Appendable appendable = this.f59878a;
        boolean z2 = false;
        if (z) {
            this.f59879b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
            z2 = true;
        }
        this.f59879b = z2;
        appendable.append(charSequence, i, i2);
        return this;
    }
}

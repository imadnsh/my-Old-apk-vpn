package p000;

/* renamed from: En */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0314En {

    /* renamed from: e */
    public static final byte[] f3697e = new byte[1792];

    /* renamed from: a */
    public final CharSequence f3698a;

    /* renamed from: b */
    public final int f3699b;

    /* renamed from: c */
    public int f3700c;

    /* renamed from: d */
    public char f3701d;

    static {
        for (int i = 0; i < 1792; i++) {
            f3697e[i] = Character.getDirectionality(i);
        }
    }

    public C0314En(CharSequence charSequence) {
        this.f3698a = charSequence;
        this.f3699b = charSequence.length();
    }

    /* renamed from: a */
    public final byte m1970a() {
        int i = this.f3700c - 1;
        CharSequence charSequence = this.f3698a;
        char charAt = charSequence.charAt(i);
        this.f3701d = charAt;
        if (Character.isLowSurrogate(charAt)) {
            int codePointBefore = Character.codePointBefore(charSequence, this.f3700c);
            this.f3700c -= Character.charCount(codePointBefore);
            return Character.getDirectionality(codePointBefore);
        }
        this.f3700c--;
        char c = this.f3701d;
        return c < 1792 ? f3697e[c] : Character.getDirectionality(c);
    }
}

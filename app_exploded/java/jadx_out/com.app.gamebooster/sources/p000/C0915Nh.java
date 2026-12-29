package p000;

/* renamed from: Nh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0915Nh implements CharSequence {

    /* renamed from: a */
    public final char[] f10379a;

    /* renamed from: b */
    public int f10380b;

    public C0915Nh(char[] cArr) {
        this.f10379a = cArr;
        this.f10380b = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f10379a[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f10380b;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return E12.m1722i0(this.f10379a, i, Math.min(i2, this.f10380b));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i = this.f10380b;
        return E12.m1722i0(this.f10379a, 0, Math.min(i, i));
    }
}

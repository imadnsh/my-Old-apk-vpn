package p000;

/* renamed from: gK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11088gK0 extends Number {

    /* renamed from: a */
    public final String f45512a;

    public C11088gK0(String str) {
        this.f45512a = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f45512a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11088gK0) {
            return this.f45512a.equals(((C11088gK0) obj).f45512a);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f45512a);
    }

    public final int hashCode() {
        return this.f45512a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f45512a;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return AbstractC1676ZI.m8911K(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f45512a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return AbstractC1676ZI.m8911K(str).longValue();
        }
    }

    public final String toString() {
        return this.f45512a;
    }
}

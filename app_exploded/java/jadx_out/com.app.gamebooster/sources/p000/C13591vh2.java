package p000;

/* renamed from: vh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13591vh2 implements Comparable {

    /* renamed from: a */
    public final byte f59283a;

    /* renamed from: a */
    public static String m35185a(byte b) {
        return String.valueOf(b & 255);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return AbstractC10379bz0.m10869u(this.f59283a & 255, ((C13591vh2) obj).f59283a & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C13591vh2) {
            return this.f59283a == ((C13591vh2) obj).f59283a;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f59283a);
    }

    public final String toString() {
        return m35185a(this.f59283a);
    }
}

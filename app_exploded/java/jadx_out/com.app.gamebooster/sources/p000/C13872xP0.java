package p000;

/* renamed from: xP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13872xP0 extends AP0 {

    /* renamed from: a */
    public final C8093sJ f60359a = C8093sJ.f56878c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C13872xP0.class != obj.getClass()) {
            return false;
        }
        return this.f60359a.equals(((C13872xP0) obj).f60359a);
    }

    public final int hashCode() {
        return this.f60359a.hashCode() + (C13872xP0.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f60359a + '}';
    }
}

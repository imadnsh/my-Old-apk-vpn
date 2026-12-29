package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S22 implements Comparable {

    /* renamed from: a */
    public final long f13605a;

    /* renamed from: b */
    public final byte[] f13606b;

    public S22(long j, byte[] bArr) {
        this.f13605a = j;
        this.f13606b = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f13605a, ((S22) obj).f13605a);
    }
}

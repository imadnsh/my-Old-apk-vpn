package p000;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LH1 implements KF0 {

    /* renamed from: j */
    public static final XU0 f8598j = new XU0(50);

    /* renamed from: b */
    public final C13210tK0 f8599b;

    /* renamed from: c */
    public final KF0 f8600c;

    /* renamed from: d */
    public final KF0 f8601d;

    /* renamed from: e */
    public final int f8602e;

    /* renamed from: f */
    public final int f8603f;

    /* renamed from: g */
    public final Class f8604g;

    /* renamed from: h */
    public final C8721Bg1 f8605h;

    /* renamed from: i */
    public final Id2 f8606i;

    public LH1(C13210tK0 c13210tK0, KF0 kf0, KF0 kf02, int i, int i2, Id2 id2, Class cls, C8721Bg1 c8721Bg1) {
        this.f8599b = c13210tK0;
        this.f8600c = kf0;
        this.f8601d = kf02;
        this.f8602e = i;
        this.f8603f = i2;
        this.f8606i = id2;
        this.f8604g = cls;
        this.f8605h = c8721Bg1;
    }

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        if (obj instanceof LH1) {
            LH1 lh1 = (LH1) obj;
            if (this.f8603f == lh1.f8603f && this.f8602e == lh1.f8602e && AbstractC10992fl2.m29624b(this.f8606i, lh1.f8606i) && this.f8604g.equals(lh1.f8604g) && this.f8600c.equals(lh1.f8600c) && this.f8601d.equals(lh1.f8601d) && this.f8605h.equals(lh1.f8605h)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.KF0
    public final int hashCode() {
        int hashCode = ((((this.f8601d.hashCode() + (this.f8600c.hashCode() * 31)) * 31) + this.f8602e) * 31) + this.f8603f;
        Id2 id2 = this.f8606i;
        if (id2 != null) {
            hashCode = (hashCode * 31) + id2.hashCode();
        }
        return this.f8605h.f1209b.hashCode() + ((this.f8604g.hashCode() + (hashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f8600c + ", signature=" + this.f8601d + ", width=" + this.f8602e + ", height=" + this.f8603f + ", decodedResourceClass=" + this.f8604g + ", transformation='" + this.f8606i + "', options=" + this.f8605h + '}';
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        Object m34634i;
        C13210tK0 c13210tK0 = this.f8599b;
        synchronized (c13210tK0) {
            UU0 uu0 = (UU0) c13210tK0.f57660d;
            InterfaceC12639pq1 interfaceC12639pq1 = (InterfaceC12639pq1) ((ArrayDeque) uu0.f1b).poll();
            if (interfaceC12639pq1 == null) {
                interfaceC12639pq1 = uu0.m7318F0();
            }
            TU0 tu0 = (TU0) interfaceC12639pq1;
            tu0.f14734b = 8;
            tu0.f14735c = byte[].class;
            m34634i = c13210tK0.m34634i(tu0, byte[].class);
        }
        byte[] bArr = (byte[]) m34634i;
        ByteBuffer.wrap(bArr).putInt(this.f8602e).putInt(this.f8603f).array();
        this.f8601d.updateDiskCacheKey(messageDigest);
        this.f8600c.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        Id2 id2 = this.f8606i;
        if (id2 != null) {
            id2.updateDiskCacheKey(messageDigest);
        }
        this.f8605h.updateDiskCacheKey(messageDigest);
        XU0 xu0 = f8598j;
        Class cls = this.f8604g;
        byte[] bArr2 = (byte[]) xu0.m8214c(cls);
        if (bArr2 == null) {
            bArr2 = cls.getName().getBytes(KF0.f7801a);
            xu0.m8216f(cls, bArr2);
        }
        messageDigest.update(bArr2);
        this.f8599b.m34636k(bArr);
    }
}

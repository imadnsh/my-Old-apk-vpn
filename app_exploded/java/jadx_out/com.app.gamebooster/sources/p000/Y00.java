package p000;

import java.security.MessageDigest;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y00 implements KF0 {

    /* renamed from: b */
    public final Object f18184b;

    /* renamed from: c */
    public final int f18185c;

    /* renamed from: d */
    public final int f18186d;

    /* renamed from: e */
    public final Class f18187e;

    /* renamed from: f */
    public final Class f18188f;

    /* renamed from: g */
    public final KF0 f18189g;

    /* renamed from: h */
    public final Map f18190h;

    /* renamed from: i */
    public final C8721Bg1 f18191i;

    /* renamed from: j */
    public int f18192j;

    public Y00(Object obj, KF0 kf0, int i, int i2, Map map, Class cls, Class cls2, C8721Bg1 c8721Bg1) {
        H02.m2941p(obj, "Argument must not be null");
        this.f18184b = obj;
        this.f18189g = kf0;
        this.f18185c = i;
        this.f18186d = i2;
        H02.m2941p(map, "Argument must not be null");
        this.f18190h = map;
        H02.m2941p(cls, "Resource class must not be null");
        this.f18187e = cls;
        H02.m2941p(cls2, "Transcode class must not be null");
        this.f18188f = cls2;
        H02.m2941p(c8721Bg1, "Argument must not be null");
        this.f18191i = c8721Bg1;
    }

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        if (obj instanceof Y00) {
            Y00 y00 = (Y00) obj;
            if (this.f18184b.equals(y00.f18184b) && this.f18189g.equals(y00.f18189g) && this.f18186d == y00.f18186d && this.f18185c == y00.f18185c && this.f18190h.equals(y00.f18190h) && this.f18187e.equals(y00.f18187e) && this.f18188f.equals(y00.f18188f) && this.f18191i.equals(y00.f18191i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.KF0
    public final int hashCode() {
        if (this.f18192j == 0) {
            int hashCode = this.f18184b.hashCode();
            this.f18192j = hashCode;
            int hashCode2 = ((((this.f18189g.hashCode() + (hashCode * 31)) * 31) + this.f18185c) * 31) + this.f18186d;
            this.f18192j = hashCode2;
            int hashCode3 = this.f18190h.hashCode() + (hashCode2 * 31);
            this.f18192j = hashCode3;
            int hashCode4 = this.f18187e.hashCode() + (hashCode3 * 31);
            this.f18192j = hashCode4;
            int hashCode5 = this.f18188f.hashCode() + (hashCode4 * 31);
            this.f18192j = hashCode5;
            this.f18192j = this.f18191i.f1209b.hashCode() + (hashCode5 * 31);
        }
        return this.f18192j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f18184b + ", width=" + this.f18185c + ", height=" + this.f18186d + ", resourceClass=" + this.f18187e + ", transcodeClass=" + this.f18188f + ", signature=" + this.f18189g + ", hashCode=" + this.f18192j + ", transformations=" + this.f18190h + ", options=" + this.f18191i + '}';
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}

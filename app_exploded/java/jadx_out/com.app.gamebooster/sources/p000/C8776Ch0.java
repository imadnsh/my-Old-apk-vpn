package p000;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* renamed from: Ch0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8776Ch0 implements KF0 {

    /* renamed from: b */
    public final InterfaceC9266Lj0 f2143b;

    /* renamed from: c */
    public final URL f2144c;

    /* renamed from: d */
    public final String f2145d;

    /* renamed from: e */
    public String f2146e;

    /* renamed from: f */
    public URL f2147f;

    /* renamed from: g */
    public volatile byte[] f2148g;

    /* renamed from: h */
    public int f2149h;

    public C8776Ch0(URL url) {
        NK0 nk0 = InterfaceC9266Lj0.f8835a;
        H02.m2941p(url, "Argument must not be null");
        this.f2144c = url;
        this.f2145d = null;
        H02.m2941p(nk0, "Argument must not be null");
        this.f2143b = nk0;
    }

    /* renamed from: a */
    public final String m1359a() {
        String str = this.f2145d;
        if (str != null) {
            return str;
        }
        URL url = this.f2144c;
        H02.m2941p(url, "Argument must not be null");
        return url.toString();
    }

    /* renamed from: b */
    public final URL m1360b() {
        if (this.f2147f == null) {
            if (TextUtils.isEmpty(this.f2146e)) {
                String str = this.f2145d;
                if (TextUtils.isEmpty(str)) {
                    URL url = this.f2144c;
                    H02.m2941p(url, "Argument must not be null");
                    str = url.toString();
                }
                this.f2146e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$[]");
            }
            this.f2147f = new URL(this.f2146e);
        }
        return this.f2147f;
    }

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        if (obj instanceof C8776Ch0) {
            C8776Ch0 c8776Ch0 = (C8776Ch0) obj;
            if (m1359a().equals(c8776Ch0.m1359a()) && this.f2143b.equals(c8776Ch0.f2143b)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.KF0
    public final int hashCode() {
        if (this.f2149h == 0) {
            int hashCode = m1359a().hashCode();
            this.f2149h = hashCode;
            this.f2149h = this.f2143b.hashCode() + (hashCode * 31);
        }
        return this.f2149h;
    }

    public final String toString() {
        return m1359a();
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        if (this.f2148g == null) {
            this.f2148g = m1359a().getBytes(KF0.f7801a);
        }
        messageDigest.update(this.f2148g);
    }

    public C8776Ch0(String str) {
        NK0 nk0 = InterfaceC9266Lj0.f8835a;
        this.f2144c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f2145d = str;
            H02.m2941p(nk0, "Argument must not be null");
            this.f2143b = nk0;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}

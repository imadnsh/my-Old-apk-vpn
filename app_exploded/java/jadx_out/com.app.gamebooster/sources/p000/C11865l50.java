package p000;

import java.util.zip.ZipEntry;

/* renamed from: l50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11865l50 extends Gj2 implements Comparable {

    /* renamed from: c */
    public final ZipEntry f51357c;

    /* renamed from: d */
    public final int f51358d;

    public C11865l50(String str, ZipEntry zipEntry, int i) {
        super(str, String.valueOf(zipEntry.getCrc()));
        this.f51357c = zipEntry;
        this.f51358d = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f5202a.compareTo(((C11865l50) obj).f5202a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11865l50.class == obj.getClass()) {
            C11865l50 c11865l50 = (C11865l50) obj;
            if (this.f51357c.equals(c11865l50.f51357c) && this.f51358d == c11865l50.f51358d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f51357c.hashCode() + (this.f51358d * 31);
    }
}

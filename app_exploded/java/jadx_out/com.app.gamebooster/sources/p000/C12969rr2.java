package p000;

import java.util.Objects;

/* renamed from: rr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12969rr2 {

    /* renamed from: a */
    public final String f56492a;

    /* renamed from: b */
    public final int f56493b;

    public C12969rr2(String str) {
        this.f56492a = str;
        this.f56493b = 0;
    }

    /* renamed from: a */
    public final String m33967a() {
        int i = this.f56493b;
        if (i == 0) {
            return this.f56492a;
        }
        throw new IllegalStateException(GD0.m2530l(i != 0 ? i != 1 ? "Unknown" : "ArrayBuffer" : "String", " expected, but got ", new StringBuilder("Wrong data accessor type detected. "), "String"));
    }

    public C12969rr2(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f56492a = null;
        this.f56493b = 1;
    }
}

package p000;

import java.util.Arrays;
import java.util.Map;

/* renamed from: dS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10615dS0 {

    /* renamed from: a */
    public final String f43376a;

    /* renamed from: b */
    public final Map f43377b;

    /* renamed from: c */
    public final String f43378c;

    /* renamed from: d */
    public final byte[] f43379d;

    public C10615dS0(String str, Map<String, String> map, String str2, byte[] bArr) {
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(str2, "contentType");
        AbstractC10379bz0.m10865q(bArr, "body");
        this.f43376a = str;
        this.f43377b = map;
        this.f43378c = str2;
        this.f43379d = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10615dS0)) {
            return false;
        }
        C10615dS0 c10615dS0 = (C10615dS0) obj;
        return AbstractC10379bz0.m10859k(this.f43376a, c10615dS0.f43376a) && AbstractC10379bz0.m10859k(this.f43377b, c10615dS0.f43377b) && AbstractC10379bz0.m10859k(this.f43378c, c10615dS0.f43378c) && Arrays.equals(this.f43379d, c10615dS0.f43379d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f43379d) + AbstractC13186t92.m34585c(AbstractC0804Lz.m4588e(this.f43376a.hashCode() * 31, 31, this.f43377b), 31, this.f43378c);
    }

    public final String toString() {
        return "LogHttpRequest(url=" + this.f43376a + ", headers=" + this.f43377b + ", contentType=" + this.f43378c + ", body=" + Arrays.toString(this.f43379d) + ')';
    }
}

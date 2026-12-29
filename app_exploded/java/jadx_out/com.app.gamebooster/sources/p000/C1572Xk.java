package p000;

import android.util.Base64;
import java.util.Arrays;

/* renamed from: Xk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1572Xk {

    /* renamed from: a */
    public final String f17937a;

    /* renamed from: b */
    public final byte[] f17938b;

    /* renamed from: c */
    public final EnumC10196as1 f17939c;

    public C1572Xk(String str, byte[] bArr, EnumC10196as1 enumC10196as1) {
        this.f17937a = str;
        this.f17938b = bArr;
        this.f17939c = enumC10196as1;
    }

    /* renamed from: a */
    public static C0495HS m8248a() {
        C0495HS c0495hs = new C0495HS();
        c0495hs.f5795c = EnumC10196as1.f21551a;
        return c0495hs;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1572Xk) {
            C1572Xk c1572Xk = (C1572Xk) obj;
            if (this.f17937a.equals(c1572Xk.f17937a) && Arrays.equals(this.f17938b, c1572Xk.f17938b) && this.f17939c.equals(c1572Xk.f17939c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f17937a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f17938b)) * 1000003) ^ this.f17939c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f17938b;
        String encodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.f17937a);
        sb.append(", ");
        sb.append(this.f17939c);
        sb.append(", ");
        return AbstractC0804Lz.m4595l(encodeToString, ")", sb);
    }
}

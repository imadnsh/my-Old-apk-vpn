package p000;

import com.applovin.sdk.AppLovinEventParameters;
import java.security.Key;
import java.util.Arrays;

/* renamed from: HH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0482HH {

    /* renamed from: a */
    public final String f5598a;

    /* renamed from: b */
    public final Key f5599b;

    /* renamed from: c */
    public final byte[] f5600c;

    /* renamed from: d */
    public final byte[] f5601d;

    /* renamed from: e */
    public final EnumC1086QH f5602e;

    public C0482HH(String str, Key key, byte[] bArr, byte[] bArr2, EnumC1086QH enumC1086QH) {
        AbstractC10379bz0.m10865q(bArr, "password");
        AbstractC10379bz0.m10865q(bArr2, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        this.f5598a = str;
        this.f5599b = key;
        this.f5600c = bArr;
        this.f5601d = bArr2;
        this.f5602e = enumC1086QH;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0482HH)) {
            return false;
        }
        C0482HH c0482hh = (C0482HH) obj;
        return AbstractC10379bz0.m10859k(this.f5598a, c0482hh.f5598a) && AbstractC10379bz0.m10859k(this.f5599b, c0482hh.f5599b) && AbstractC10379bz0.m10859k(this.f5600c, c0482hh.f5600c) && AbstractC10379bz0.m10859k(this.f5601d, c0482hh.f5601d) && this.f5602e == c0482hh.f5602e;
    }

    public final int hashCode() {
        return this.f5602e.hashCode() + ((Arrays.hashCode(this.f5601d) + ((Arrays.hashCode(this.f5600c) + ((this.f5599b.hashCode() + (this.f5598a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.f5600c);
        String arrays2 = Arrays.toString(this.f5601d);
        StringBuilder sb = new StringBuilder("CryptoContext(alias=");
        sb.append(this.f5598a);
        sb.append(", key=");
        sb.append(this.f5599b);
        sb.append(", password=");
        AbstractC8323vk.m35210u(sb, arrays, ", username=", arrays2, ", operation=");
        sb.append(this.f5602e);
        sb.append(")");
        return sb.toString();
    }
}

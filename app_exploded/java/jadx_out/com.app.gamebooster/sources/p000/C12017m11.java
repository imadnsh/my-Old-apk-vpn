package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* renamed from: m11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12017m11 {

    /* renamed from: a */
    public final String f52025a;

    /* renamed from: b */
    public final LinkedHashSet f52026b;

    /* renamed from: c */
    public final LinkedHashMap f52027c;

    /* renamed from: d */
    public final LinkedHashSet f52028d;

    /* renamed from: e */
    public final ArrayList f52029e;

    public C12017m11() {
        byte[] bArr = new byte[16];
        LO1.f8677a.nextBytes(bArr);
        byte b = (byte) (bArr[6] & 15);
        bArr[6] = b;
        bArr[6] = (byte) (b | 64);
        byte b2 = (byte) (bArr[8] & 63);
        bArr[8] = b2;
        bArr[8] = (byte) (b2 | 128);
        long m9146K = AbstractC10075a61.m9146K(0, bArr);
        long m9146K2 = AbstractC10075a61.m9146K(8, bArr);
        this.f52025a = ((m9146K == 0 && m9146K2 == 0) ? C11970ll2.f51793c : new C11970ll2(m9146K, m9146K2)).toString();
        this.f52026b = new LinkedHashSet();
        this.f52027c = new LinkedHashMap();
        this.f52028d = new LinkedHashSet();
        this.f52029e = new ArrayList();
    }

    /* renamed from: a */
    public final void m32351a(AbstractC11189gx0 abstractC11189gx0) {
        String str;
        C8459xn c8459xn = abstractC11189gx0.f45946a;
        XD0 xd0 = c8459xn.f60599b;
        InterfaceC9291Lv1 interfaceC9291Lv1 = c8459xn.f60600c;
        InterfaceC9291Lv1 interfaceC9291Lv12 = c8459xn.f60598a;
        StringBuilder sb = new StringBuilder();
        sb.append(YD0.m8480a(xd0));
        sb.append(':');
        if (interfaceC9291Lv1 == null || (str = interfaceC9291Lv1.getValue()) == null) {
            str = "";
        }
        sb.append(str);
        sb.append(':');
        sb.append(interfaceC9291Lv12);
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        this.f52027c.put(sb2, abstractC11189gx0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12017m11)) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f52025a, ((C12017m11) obj).f52025a);
    }

    public final int hashCode() {
        return this.f52025a.hashCode();
    }
}

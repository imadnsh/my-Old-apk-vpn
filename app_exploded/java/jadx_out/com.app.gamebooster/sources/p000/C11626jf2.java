package p000;

import com.ironsource.C3629T1;

/* renamed from: jf2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11626jf2 {

    /* renamed from: a */
    public static final C11626jf2 f50184a = new C11626jf2();

    /* renamed from: b */
    public static final C10428cG1 f50185b = new C10428cG1("^\\d{6}(-[^/\\s]+)?$");

    private C11626jf2() {
    }

    /* renamed from: a */
    public static String m31705a(String str) {
        AbstractC10379bz0.m10865q(str, C3629T1.f29871i);
        byte[] bytes = str.getBytes(AbstractC6595fw.f45310a);
        AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
        StringBuilder sb = new StringBuilder(bytes.length * 3);
        for (byte b : bytes) {
            int i = b & 255;
            f50184a.getClass();
            if ((65 > i || i >= 91) && ((97 > i || i >= 123) && !((48 <= i && i < 58) || i == 45 || i == 46 || i == 95 || i == 126))) {
                sb.append('%');
                sb.append("0123456789ABCDEF".charAt(i >> 4));
                sb.append("0123456789ABCDEF".charAt(b & 15));
            } else {
                sb.append((char) i);
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}

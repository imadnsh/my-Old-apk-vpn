package p000;

import org.apache.commons.p027io.IOUtils;

/* renamed from: Zv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1717Zv extends AbstractC1651Yv {

    /* renamed from: a */
    public final char f19699a;

    public C1717Zv(char c) {
        this.f19699a = c;
    }

    @Override // p000.AbstractC1651Yv
    /* renamed from: a */
    public final boolean mo8730a(char c) {
        return c == this.f19699a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CharMatcher.is('");
        char[] cArr = new char[6];
        cArr[0] = IOUtils.DIR_SEPARATOR_WINDOWS;
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        char c = this.f19699a;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        sb.append(String.copyValueOf(cArr));
        sb.append("')");
        return sb.toString();
    }
}

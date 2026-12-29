package p000;

import java.io.Closeable;
import java.util.Arrays;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: qC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12704qC0 implements Closeable {

    /* renamed from: e */
    public static final String[] f55395e = new String[128];

    /* renamed from: a */
    public int f55396a;

    /* renamed from: b */
    public int[] f55397b;

    /* renamed from: c */
    public String[] f55398c;

    /* renamed from: d */
    public int[] f55399d;

    static {
        for (int i = 0; i <= 31; i++) {
            f55395e[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f55395e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* renamed from: A */
    public final void m33502A(String str) {
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " at path ");
        m4816w.append(m33503c());
        throw new WB0(m4816w.toString());
    }

    public abstract void beginArray();

    public abstract void beginObject();

    /* renamed from: c */
    public final String m33503c() {
        int i = this.f55396a;
        int[] iArr = this.f55397b;
        String[] strArr = this.f55398c;
        int[] iArr2 = this.f55399d;
        StringBuilder sb = new StringBuilder("$");
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(iArr2[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                String str = strArr[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: e */
    public abstract boolean mo2239e();

    public abstract void endArray();

    public abstract void endObject();

    /* renamed from: g */
    public abstract int mo2240g();

    /* renamed from: h */
    public final void m33504h(int i) {
        int i2 = this.f55396a;
        int[] iArr = this.f55397b;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new IB0("Nesting too deep at " + m33503c());
            }
            this.f55397b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f55398c;
            this.f55398c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f55399d;
            this.f55399d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f55397b;
        int i3 = this.f55396a;
        this.f55396a = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract boolean hasNext();

    /* renamed from: i */
    public abstract int mo2243i(C9568Qz0 c9568Qz0);

    public abstract double nextDouble();

    public abstract int nextInt();

    public abstract String nextString();

    /* renamed from: p */
    public abstract void mo2244p();

    public abstract void skipValue();
}

package p000;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class HC0 implements Closeable, Flushable {

    /* renamed from: l */
    public static final Pattern f5551l = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: m */
    public static final String[] f5552m = new String[128];

    /* renamed from: n */
    public static final String[] f5553n;

    /* renamed from: a */
    public final Writer f5554a;

    /* renamed from: b */
    public int[] f5555b;

    /* renamed from: c */
    public int f5556c;

    /* renamed from: d */
    public C14224zc0 f5557d;

    /* renamed from: e */
    public String f5558e;

    /* renamed from: f */
    public String f5559f;

    /* renamed from: g */
    public boolean f5560g;

    /* renamed from: h */
    public EnumC12510p12 f5561h;

    /* renamed from: i */
    public boolean f5562i;

    /* renamed from: j */
    public String f5563j;

    /* renamed from: k */
    public boolean f5564k;

    static {
        for (int i = 0; i <= 31; i++) {
            f5552m[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f5552m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f5553n = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public HC0(Writer writer) {
        int[] iArr = new int[32];
        this.f5555b = iArr;
        this.f5556c = 0;
        if (iArr.length == 0) {
            this.f5555b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f5555b;
        int i = this.f5556c;
        this.f5556c = i + 1;
        iArr2[i] = 6;
        this.f5561h = EnumC12510p12.f54529b;
        this.f5564k = true;
        Objects.requireNonNull(writer, "out == null");
        this.f5554a = writer;
        m3011A(C14224zc0.f61901d);
    }

    /* renamed from: A */
    public final void m3011A(C14224zc0 c14224zc0) {
        Objects.requireNonNull(c14224zc0);
        this.f5557d = c14224zc0;
        this.f5559f = ",";
        if (c14224zc0.f61905c) {
            this.f5558e = ": ";
            if (c14224zc0.f61903a.isEmpty()) {
                this.f5559f = ", ";
            }
        } else {
            this.f5558e = ":";
        }
        this.f5560g = this.f5557d.f61903a.isEmpty() && this.f5557d.f61904b.isEmpty();
    }

    /* renamed from: C */
    public final void m3012C(EnumC12510p12 enumC12510p12) {
        Objects.requireNonNull(enumC12510p12);
        this.f5561h = enumC12510p12;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3013D(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.f5562i
            if (r0 == 0) goto L7
            java.lang.String[] r0 = p000.HC0.f5553n
            goto L9
        L7:
            java.lang.String[] r0 = p000.HC0.f5552m
        L9:
            java.io.Writer r1 = r8.f5554a
            r2 = 34
            r1.write(r2)
            int r3 = r9.length()
            r4 = 0
            r5 = r4
        L16:
            if (r4 >= r3) goto L41
            char r6 = r9.charAt(r4)
            r7 = 128(0x80, float:1.794E-43)
            if (r6 >= r7) goto L25
            r6 = r0[r6]
            if (r6 != 0) goto L32
            goto L3e
        L25:
            r7 = 8232(0x2028, float:1.1535E-41)
            if (r6 != r7) goto L2c
            java.lang.String r6 = "\\u2028"
            goto L32
        L2c:
            r7 = 8233(0x2029, float:1.1537E-41)
            if (r6 != r7) goto L3e
            java.lang.String r6 = "\\u2029"
        L32:
            if (r5 >= r4) goto L39
            int r7 = r4 - r5
            r1.write(r9, r5, r7)
        L39:
            r1.write(r6)
            int r5 = r4 + 1
        L3e:
            int r4 = r4 + 1
            goto L16
        L41:
            if (r5 >= r3) goto L47
            int r3 = r3 - r5
            r1.write(r9, r5, r3)
        L47:
            r1.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.HC0.m3013D(java.lang.String):void");
    }

    /* renamed from: G */
    public void mo1829G(double d) {
        m3017h0();
        if (this.f5561h == EnumC12510p12.f54528a || !(Double.isNaN(d) || Double.isInfinite(d))) {
            m3014c();
            this.f5554a.append((CharSequence) Double.toString(d));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
    }

    /* renamed from: H */
    public void mo1830H(long j) {
        m3017h0();
        m3014c();
        this.f5554a.write(Long.toString(j));
    }

    /* renamed from: I */
    public void mo1831I(Boolean bool) {
        if (bool == null) {
            mo1836i();
            return;
        }
        m3017h0();
        m3014c();
        this.f5554a.write(bool.booleanValue() ? "true" : "false");
    }

    /* renamed from: M */
    public void mo1832M(Number number) {
        if (number == null) {
            mo1836i();
            return;
        }
        m3017h0();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !f5551l.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (this.f5561h != EnumC12510p12.f54528a) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
        }
        m3014c();
        this.f5554a.append((CharSequence) obj);
    }

    /* renamed from: Q */
    public void mo1833Q(String str) {
        if (str == null) {
            mo1836i();
            return;
        }
        m3017h0();
        m3014c();
        m3013D(str);
    }

    public void beginArray() {
        m3017h0();
        m3014c();
        int i = this.f5556c;
        int[] iArr = this.f5555b;
        if (i == iArr.length) {
            this.f5555b = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.f5555b;
        int i2 = this.f5556c;
        this.f5556c = i2 + 1;
        iArr2[i2] = 1;
        this.f5554a.write(91);
    }

    public void beginObject() {
        m3017h0();
        m3014c();
        int i = this.f5556c;
        int[] iArr = this.f5555b;
        if (i == iArr.length) {
            this.f5555b = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.f5555b;
        int i2 = this.f5556c;
        this.f5556c = i2 + 1;
        iArr2[i2] = 3;
        this.f5554a.write(123);
    }

    /* renamed from: c */
    public final void m3014c() {
        int m3018p = m3018p();
        if (m3018p == 1) {
            this.f5555b[this.f5556c - 1] = 2;
            m3016h();
            return;
        }
        Writer writer = this.f5554a;
        if (m3018p == 2) {
            writer.append((CharSequence) this.f5559f);
            m3016h();
        } else {
            if (m3018p == 4) {
                writer.append((CharSequence) this.f5558e);
                this.f5555b[this.f5556c - 1] = 5;
                return;
            }
            if (m3018p != 6) {
                if (m3018p != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f5561h != EnumC12510p12.f54528a) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f5555b[this.f5556c - 1] = 7;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5554a.close();
        int i = this.f5556c;
        if (i > 1 || (i == 1 && this.f5555b[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f5556c = 0;
    }

    /* renamed from: e */
    public final void m3015e(int i, int i2, char c) {
        int m3018p = m3018p();
        if (m3018p != i2 && m3018p != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f5563j != null) {
            throw new IllegalStateException("Dangling name: " + this.f5563j);
        }
        this.f5556c--;
        if (m3018p == i2) {
            m3016h();
        }
        this.f5554a.write(c);
    }

    public void endArray() {
        m3015e(1, 2, ']');
    }

    public void endObject() {
        m3015e(3, 5, '}');
    }

    public void flush() {
        if (this.f5556c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f5554a.flush();
    }

    /* renamed from: g */
    public void mo1834g(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f5563j != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int m3018p = m3018p();
        if (m3018p != 3 && m3018p != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f5563j = str;
    }

    /* renamed from: g0 */
    public void mo1835g0(boolean z) {
        m3017h0();
        m3014c();
        this.f5554a.write(z ? "true" : "false");
    }

    /* renamed from: h */
    public final void m3016h() {
        if (this.f5560g) {
            return;
        }
        String str = this.f5557d.f61903a;
        Writer writer = this.f5554a;
        writer.write(str);
        int i = this.f5556c;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(this.f5557d.f61904b);
        }
    }

    /* renamed from: h0 */
    public final void m3017h0() {
        if (this.f5563j != null) {
            int m3018p = m3018p();
            if (m3018p == 5) {
                this.f5554a.write(this.f5559f);
            } else if (m3018p != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            m3016h();
            this.f5555b[this.f5556c - 1] = 4;
            m3013D(this.f5563j);
            this.f5563j = null;
        }
    }

    /* renamed from: i */
    public HC0 mo1836i() {
        if (this.f5563j != null) {
            if (!this.f5564k) {
                this.f5563j = null;
                return this;
            }
            m3017h0();
        }
        m3014c();
        this.f5554a.write("null");
        return this;
    }

    /* renamed from: p */
    public final int m3018p() {
        int i = this.f5556c;
        if (i != 0) {
            return this.f5555b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }
}

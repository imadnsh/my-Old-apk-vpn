package io.sentry.vendor.gson.stream;

import java.io.Closeable;
import java.io.EOFException;
import java.io.Reader;
import java.util.Arrays;
import org.apache.commons.p027io.FilenameUtils;
import p000.AbstractC8323vk;
import p000.GD0;

/* renamed from: io.sentry.vendor.gson.stream.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7411a implements Closeable {

    /* renamed from: a */
    public final Reader f49453a;

    /* renamed from: i */
    public long f49461i;

    /* renamed from: j */
    public int f49462j;

    /* renamed from: k */
    public String f49463k;

    /* renamed from: l */
    public int[] f49464l;

    /* renamed from: n */
    public String[] f49466n;

    /* renamed from: o */
    public int[] f49467o;

    /* renamed from: b */
    public boolean f49454b = false;

    /* renamed from: c */
    public final char[] f49455c = new char[1024];

    /* renamed from: d */
    public int f49456d = 0;

    /* renamed from: e */
    public int f49457e = 0;

    /* renamed from: f */
    public int f49458f = 0;

    /* renamed from: g */
    public int f49459g = 0;

    /* renamed from: h */
    public int f49460h = 0;

    /* renamed from: m */
    public int f49465m = 1;

    public C7411a(Reader reader) {
        int[] iArr = new int[32];
        this.f49464l = iArr;
        iArr[0] = 6;
        this.f49466n = new String[32];
        this.f49467o = new int[32];
        this.f49453a = reader;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.f49456d = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        r1.append(r7, r3, r2 - r3);
        r10.f49456d = r2;
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m31312A(char r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r10.f49456d
            int r3 = r10.f49457e
        L6:
            r4 = r3
            r3 = r2
        L8:
            r5 = 16
            r6 = 1
            char[] r7 = r10.f49455c
            if (r2 >= r4) goto L5b
            int r8 = r2 + 1
            char r2 = r7[r2]
            if (r2 != r11) goto L29
            r10.f49456d = r8
            int r8 = r8 - r3
            int r8 = r8 - r6
            if (r1 != 0) goto L21
            java.lang.String r11 = new java.lang.String
            r11.<init>(r7, r3, r8)
            return r11
        L21:
            r1.append(r7, r3, r8)
            java.lang.String r11 = r1.toString()
            return r11
        L29:
            r9 = 92
            if (r2 != r9) goto L4e
            r10.f49456d = r8
            int r8 = r8 - r3
            int r2 = r8 + (-1)
            if (r1 != 0) goto L3f
            int r8 = r8 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r8, r5)
            r1.<init>(r4)
        L3f:
            r1.append(r7, r3, r2)
            char r2 = r10.m31315G()
            r1.append(r2)
            int r2 = r10.f49456d
            int r3 = r10.f49457e
            goto L6
        L4e:
            r5 = 10
            if (r2 != r5) goto L59
            int r2 = r10.f49458f
            int r2 = r2 + r6
            r10.f49458f = r2
            r10.f49459g = r8
        L59:
            r2 = r8
            goto L8
        L5b:
            if (r1 != 0) goto L6b
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L6b:
            int r4 = r2 - r3
            r1.append(r7, r3, r4)
            r10.f49456d = r2
            boolean r2 = r10.m31321g(r6)
            if (r2 == 0) goto L79
            goto L2
        L79:
            java.lang.String r11 = "Unterminated string"
            r10.m31318M(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.C7411a.m31312A(char):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        m31319c();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m31313C() {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r7.f49456d
            int r4 = r3 + r2
            int r5 = r7.f49457e
            char[] r6 = r7.f49455c
            if (r4 >= r5) goto L4e
            int r3 = r3 + r2
            char r3 = r6[r3]
            r4 = 9
            if (r3 == r4) goto L5a
            r4 = 10
            if (r3 == r4) goto L5a
            r4 = 12
            if (r3 == r4) goto L5a
            r4 = 13
            if (r3 == r4) goto L5a
            r4 = 32
            if (r3 == r4) goto L5a
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5a
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5a
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5a
            r4 = 58
            if (r3 == r4) goto L5a
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5a;
                case 92: goto L4a;
                case 93: goto L5a;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r7.m31319c()
            goto L5a
        L4e:
            int r3 = r6.length
            if (r2 >= r3) goto L5c
            int r3 = r2 + 1
            boolean r3 = r7.m31321g(r3)
            if (r3 == 0) goto L5a
            goto L3
        L5a:
            r1 = r2
            goto L7a
        L5c:
            if (r0 != 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L69:
            int r3 = r7.f49456d
            r0.append(r6, r3, r2)
            int r3 = r7.f49456d
            int r3 = r3 + r2
            r7.f49456d = r3
            r2 = 1
            boolean r2 = r7.m31321g(r2)
            if (r2 != 0) goto L2
        L7a:
            if (r0 != 0) goto L84
            java.lang.String r0 = new java.lang.String
            int r2 = r7.f49456d
            r0.<init>(r6, r2, r1)
            goto L8d
        L84:
            int r2 = r7.f49456d
            r0.append(r6, r2, r1)
            java.lang.String r0 = r0.toString()
        L8d:
            int r2 = r7.f49456d
            int r2 = r2 + r1
            r7.f49456d = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.C7411a.m31313C():java.lang.String");
    }

    /* renamed from: D */
    public final void m31314D(int i) {
        int i2 = this.f49465m;
        int[] iArr = this.f49464l;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.f49464l = Arrays.copyOf(iArr, i3);
            this.f49467o = Arrays.copyOf(this.f49467o, i3);
            this.f49466n = (String[]) Arrays.copyOf(this.f49466n, i3);
        }
        int[] iArr2 = this.f49464l;
        int i4 = this.f49465m;
        this.f49465m = i4 + 1;
        iArr2[i4] = i;
    }

    /* renamed from: G */
    public final char m31315G() {
        int i;
        if (this.f49456d == this.f49457e && !m31321g(1)) {
            m31318M("Unterminated escape sequence");
            throw null;
        }
        int i2 = this.f49456d;
        int i3 = i2 + 1;
        this.f49456d = i3;
        char[] cArr = this.f49455c;
        char c = cArr[i2];
        if (c == '\n') {
            this.f49458f++;
            this.f49459g = i3;
            return c;
        }
        if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            m31318M("Invalid escape sequence");
            throw null;
        }
        if (i2 + 5 > this.f49457e && !m31321g(4)) {
            m31318M("Unterminated escape sequence");
            throw null;
        }
        int i4 = this.f49456d;
        int i5 = i4 + 4;
        char c2 = 0;
        while (i4 < i5) {
            char c3 = cArr[i4];
            char c4 = (char) (c2 << 4);
            if (c3 >= '0' && c3 <= '9') {
                i = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i = c3 - 'W';
            } else {
                if (c3 < 'A' || c3 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(cArr, this.f49456d, 4)));
                }
                i = c3 - '7';
            }
            c2 = (char) (i + c4);
            i4++;
        }
        this.f49456d += 4;
        return c2;
    }

    /* renamed from: H */
    public final void m31316H(char c) {
        do {
            int i = this.f49456d;
            int i2 = this.f49457e;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.f49455c[i];
                if (c2 == c) {
                    this.f49456d = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.f49456d = i3;
                    m31315G();
                    i = this.f49456d;
                    i2 = this.f49457e;
                } else {
                    if (c2 == '\n') {
                        this.f49458f++;
                        this.f49459g = i3;
                    }
                    i = i3;
                }
            }
            this.f49456d = i;
        } while (m31321g(1));
        m31318M("Unterminated string");
        throw null;
    }

    /* renamed from: I */
    public final void m31317I() {
        char c;
        do {
            if (this.f49456d >= this.f49457e && !m31321g(1)) {
                return;
            }
            int i = this.f49456d;
            int i2 = i + 1;
            this.f49456d = i2;
            c = this.f49455c[i];
            if (c == '\n') {
                this.f49458f++;
                this.f49459g = i2;
                return;
            }
        } while (c != '\r');
    }

    /* renamed from: M */
    public final void m31318M(String str) {
        StringBuilder m35205p = AbstractC8323vk.m35205p(str);
        m35205p.append(m31323i());
        throw new MalformedJsonException(m35205p.toString());
    }

    /* renamed from: c */
    public final void m31319c() {
        if (this.f49454b) {
            return;
        }
        m31318M("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f49460h = 0;
        this.f49464l[0] = 8;
        this.f49465m = 1;
        this.f49453a.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0215, code lost:
    
        if (m31322h(r1) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x019d, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0218, code lost:
    
        if (r7 != 2) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x021a, code lost:
    
        if (r13 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0220, code lost:
    
        if (r14 != Long.MIN_VALUE) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0222, code lost:
    
        if (r17 == 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0229, code lost:
    
        if (r14 != r21) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x022b, code lost:
    
        if (r17 != 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x022d, code lost:
    
        if (r17 == 0) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0230, code lost:
    
        r14 = -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0231, code lost:
    
        r23.f49461i = r14;
        r23.f49456d += r11;
        r9 = 15;
        r23.f49460h = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0225, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x023d, code lost:
    
        if (r7 == r9) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0240, code lost:
    
        if (r7 == 4) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0243, code lost:
    
        if (r7 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0245, code lost:
    
        r23.f49462j = r11;
        r9 = 16;
        r23.f49460h = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x027c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e8  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m31320e() {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.C7411a.m31320e():int");
    }

    /* renamed from: g */
    public final boolean m31321g(int i) {
        int i2;
        int i3;
        int i4 = this.f49459g;
        int i5 = this.f49456d;
        this.f49459g = i4 - i5;
        int i6 = this.f49457e;
        char[] cArr = this.f49455c;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f49457e = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f49457e = 0;
        }
        this.f49456d = 0;
        do {
            int i8 = this.f49457e;
            int read = this.f49453a.read(cArr, i8, cArr.length - i8);
            if (read == -1) {
                return false;
            }
            i2 = this.f49457e + read;
            this.f49457e = i2;
            if (this.f49458f == 0 && (i3 = this.f49459g) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f49456d++;
                this.f49459g = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    /* renamed from: h */
    public final boolean m31322h(char c) {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case AD_UNPLAYED_AT_CLEANUP_VALUE:
                        case ']':
                            return false;
                        case NATIVE_AD_CREATIVE_SIZE_VALUE:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m31319c();
        return false;
    }

    public final boolean hasNext() {
        int i = this.f49460h;
        if (i == 0) {
            i = m31320e();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    /* renamed from: i */
    public final String m31323i() {
        StringBuilder m2533o = GD0.m2533o(this.f49458f + 1, " at line ", (this.f49456d - this.f49459g) + 1, " column ", " path ");
        StringBuilder sb = new StringBuilder("$");
        int i = this.f49465m;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f49464l[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.f49467o[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                String str = this.f49466n[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        m2533o.append(sb.toString());
        return m2533o.toString();
    }

    public final double nextDouble() {
        int i = this.f49460h;
        if (i == 0) {
            i = m31320e();
        }
        if (i == 15) {
            this.f49460h = 0;
            int[] iArr = this.f49467o;
            int i2 = this.f49465m - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f49461i;
        }
        if (i == 16) {
            this.f49463k = new String(this.f49455c, this.f49456d, this.f49462j);
            this.f49456d += this.f49462j;
        } else if (i == 8 || i == 9) {
            this.f49463k = m31312A(i == 8 ? '\'' : '\"');
        } else if (i == 10) {
            this.f49463k = m31313C();
        } else if (i != 11) {
            throw new IllegalStateException("Expected a double but was " + peek() + m31323i());
        }
        this.f49460h = 11;
        double parseDouble = Double.parseDouble(this.f49463k);
        if (!this.f49454b && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble + m31323i());
        }
        this.f49463k = null;
        this.f49460h = 0;
        int[] iArr2 = this.f49467o;
        int i3 = this.f49465m - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return parseDouble;
    }

    public final String nextName() {
        String m31312A;
        int i = this.f49460h;
        if (i == 0) {
            i = m31320e();
        }
        if (i == 14) {
            m31312A = m31313C();
        } else if (i == 12) {
            m31312A = m31312A('\'');
        } else {
            if (i != 13) {
                throw new IllegalStateException("Expected a name but was " + peek() + m31323i());
            }
            m31312A = m31312A('\"');
        }
        this.f49460h = 0;
        this.f49466n[this.f49465m - 1] = m31312A;
        return m31312A;
    }

    /* renamed from: p */
    public final int m31324p(boolean z) {
        char c;
        int i = this.f49456d;
        int i2 = this.f49457e;
        while (true) {
            if (i == i2) {
                this.f49456d = i;
                if (!m31321g(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m31323i());
                }
                i = this.f49456d;
                i2 = this.f49457e;
            }
            int i3 = i + 1;
            char[] cArr = this.f49455c;
            c = cArr[i];
            if (c == '\n') {
                this.f49458f++;
                this.f49459g = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.f49456d = i3;
                    if (i3 == i2) {
                        this.f49456d = i;
                        boolean m31321g = m31321g(2);
                        this.f49456d++;
                        if (!m31321g) {
                            break;
                        }
                    }
                    m31319c();
                    int i4 = this.f49456d;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.f49456d = i4 + 1;
                        while (true) {
                            if (this.f49456d + 2 > this.f49457e && !m31321g(2)) {
                                m31318M("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.f49456d;
                            if (cArr[i5] != '\n') {
                                for (int i6 = 0; i6 < 2; i6++) {
                                    if (cArr[this.f49456d + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                }
                                i = this.f49456d + 2;
                                i2 = this.f49457e;
                                break;
                            }
                            this.f49458f++;
                            this.f49459g = i5 + 1;
                            this.f49456d++;
                        }
                    } else {
                        if (c2 != '/') {
                            break;
                        }
                        this.f49456d = i4 + 1;
                        m31317I();
                        i = this.f49456d;
                        i2 = this.f49457e;
                    }
                } else {
                    if (c != '#') {
                        this.f49456d = i3;
                        return c;
                    }
                    this.f49456d = i3;
                    m31319c();
                    m31317I();
                    i = this.f49456d;
                    i2 = this.f49457e;
                }
            }
            i = i3;
        }
        return c;
    }

    public final EnumC7412b peek() {
        int i = this.f49460h;
        if (i == 0) {
            i = m31320e();
        }
        switch (i) {
            case 1:
                return EnumC7412b.BEGIN_OBJECT;
            case 2:
                return EnumC7412b.END_OBJECT;
            case 3:
                return EnumC7412b.BEGIN_ARRAY;
            case 4:
                return EnumC7412b.END_ARRAY;
            case 5:
            case 6:
                return EnumC7412b.BOOLEAN;
            case 7:
                return EnumC7412b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC7412b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC7412b.NAME;
            case 15:
            case 16:
                return EnumC7412b.NUMBER;
            case 17:
                return EnumC7412b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final String toString() {
        return C7411a.class.getSimpleName() + m31323i();
    }
}

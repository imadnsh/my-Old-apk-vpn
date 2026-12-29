package p000;

import java.io.EOFException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FC0 extends AbstractC12704qC0 {

    /* renamed from: l */
    public static final ByteString f4080l = ByteString.encodeUtf8("'\\");

    /* renamed from: m */
    public static final ByteString f4081m = ByteString.encodeUtf8("\"\\");

    /* renamed from: n */
    public static final ByteString f4082n = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: f */
    public final BufferedSource f4083f;

    /* renamed from: g */
    public final Buffer f4084g;

    /* renamed from: h */
    public int f4085h;

    /* renamed from: i */
    public long f4086i;

    /* renamed from: j */
    public int f4087j;

    /* renamed from: k */
    public String f4088k;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public FC0(BufferedSource bufferedSource) {
        this.f55397b = new int[32];
        this.f55398c = new String[32];
        this.f55399d = new int[32];
        this.f4085h = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f4083f = bufferedSource;
        this.f4084g = bufferedSource.getBufferField();
        m33504h(6);
    }

    /* renamed from: C */
    public final void m2232C() {
        m33502A("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01bb, code lost:
    
        if (r1 == 4) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01be, code lost:
    
        if (r1 != 7) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01c0, code lost:
    
        r22.f4087j = r2;
        r9 = 17;
        r22.f4085h = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0195, code lost:
    
        if (m2235H(r10) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0197, code lost:
    
        if (r1 != 2) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0199, code lost:
    
        if (r4 == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x019f, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01a1, code lost:
    
        if (r13 == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a5, code lost:
    
        if (r8 != r17) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01a7, code lost:
    
        if (r13 != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01a9, code lost:
    
        if (r13 == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ac, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ad, code lost:
    
        r22.f4086i = r8;
        r7.skip(r2);
        r9 = 16;
        r22.f4085h = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b8, code lost:
    
        if (r1 == 2) goto L153;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ee  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m2233D() {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.FC0.m2233D():int");
    }

    /* renamed from: G */
    public final int m2234G(String str, C9568Qz0 c9568Qz0) {
        int length = ((String[]) c9568Qz0.f12837a).length;
        for (int i = 0; i < length; i++) {
            if (str.equals(((String[]) c9568Qz0.f12837a)[i])) {
                this.f4085h = 0;
                this.f55398c[this.f55396a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    /* renamed from: H */
    public final boolean m2235H(int i) {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case AD_UNPLAYED_AT_CLEANUP_VALUE:
                        case 93:
                            return false;
                        case NATIVE_AD_CREATIVE_SIZE_VALUE:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m2232C();
        throw null;
    }

    /* renamed from: I */
    public final int m2236I(boolean z) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            BufferedSource bufferedSource = this.f4083f;
            if (!bufferedSource.request(i2)) {
                if (z) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i;
            Buffer buffer = this.f4084g;
            byte b = buffer.getByte(j);
            if (b != 10 && b != 32 && b != 13 && b != 9) {
                buffer.skip(j);
                if (b == 47) {
                    if (bufferedSource.request(2L)) {
                        m2232C();
                        throw null;
                    }
                } else if (b == 35) {
                    m2232C();
                    throw null;
                }
                return b;
            }
            i = i2;
        }
    }

    /* renamed from: M */
    public final String m2237M(ByteString byteString) {
        StringBuilder sb = null;
        while (true) {
            long indexOfElement = this.f4083f.indexOfElement(byteString);
            if (indexOfElement == -1) {
                m33502A("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f4084g;
            if (buffer.getByte(indexOfElement) != 92) {
                if (sb == null) {
                    String readUtf8 = buffer.readUtf8(indexOfElement);
                    buffer.readByte();
                    return readUtf8;
                }
                sb.append(buffer.readUtf8(indexOfElement));
                buffer.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(buffer.readUtf8(indexOfElement));
            buffer.readByte();
            sb.append(m2241g0());
        }
    }

    /* renamed from: Q */
    public final String m2238Q() {
        long indexOfElement = this.f4083f.indexOfElement(f4082n);
        Buffer buffer = this.f4084g;
        return indexOfElement != -1 ? buffer.readUtf8(indexOfElement) : buffer.readUtf8();
    }

    @Override // p000.AbstractC12704qC0
    public final void beginArray() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i == 3) {
            m33504h(1);
            this.f55399d[this.f55396a - 1] = 0;
            this.f4085h = 0;
        } else {
            throw new IB0("Expected BEGIN_ARRAY but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
        }
    }

    @Override // p000.AbstractC12704qC0
    public final void beginObject() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i == 1) {
            m33504h(3);
            this.f4085h = 0;
        } else {
            throw new IB0("Expected BEGIN_OBJECT but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4085h = 0;
        this.f55397b[0] = 8;
        this.f55396a = 1;
        this.f4084g.clear();
        this.f4083f.close();
    }

    @Override // p000.AbstractC12704qC0
    /* renamed from: e */
    public final boolean mo2239e() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i == 5) {
            this.f4085h = 0;
            int[] iArr = this.f55399d;
            int i2 = this.f55396a - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (i == 6) {
            this.f4085h = 0;
            int[] iArr2 = this.f55399d;
            int i3 = this.f55396a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        }
        throw new IB0("Expected a boolean but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
    }

    @Override // p000.AbstractC12704qC0
    public final void endArray() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i != 4) {
            throw new IB0("Expected END_ARRAY but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
        }
        int i2 = this.f55396a;
        this.f55396a = i2 - 1;
        int[] iArr = this.f55399d;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        this.f4085h = 0;
    }

    @Override // p000.AbstractC12704qC0
    public final void endObject() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i != 2) {
            throw new IB0("Expected END_OBJECT but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
        }
        int i2 = this.f55396a;
        int i3 = i2 - 1;
        this.f55396a = i3;
        this.f55398c[i3] = null;
        int[] iArr = this.f55399d;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.f4085h = 0;
    }

    @Override // p000.AbstractC12704qC0
    /* renamed from: g */
    public final int mo2240g() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        switch (i) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
            case 15:
                return 5;
            case 16:
            case 17:
                return 7;
            case 18:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: g0 */
    public final char m2241g0() {
        int i;
        BufferedSource bufferedSource = this.f4083f;
        if (!bufferedSource.request(1L)) {
            m33502A("Unterminated escape sequence");
            throw null;
        }
        Buffer buffer = this.f4084g;
        byte readByte = buffer.readByte();
        if (readByte == 10 || readByte == 34 || readByte == 39 || readByte == 47 || readByte == 92) {
            return (char) readByte;
        }
        if (readByte == 98) {
            return '\b';
        }
        if (readByte == 102) {
            return '\f';
        }
        if (readByte == 110) {
            return '\n';
        }
        if (readByte == 114) {
            return '\r';
        }
        if (readByte == 116) {
            return '\t';
        }
        if (readByte != 117) {
            m33502A("Invalid escape sequence: \\" + ((char) readByte));
            throw null;
        }
        if (!bufferedSource.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + m33503c());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte b = buffer.getByte(i2);
            char c2 = (char) (c << 4);
            if (b >= 48 && b <= 57) {
                i = b - 48;
            } else if (b >= 97 && b <= 102) {
                i = b - 87;
            } else {
                if (b < 65 || b > 70) {
                    m33502A("\\u" + buffer.readUtf8(4L));
                    throw null;
                }
                i = b - 55;
            }
            c = (char) (i + c2);
        }
        buffer.skip(4L);
        return c;
    }

    /* renamed from: h0 */
    public final void m2242h0(ByteString byteString) {
        while (true) {
            long indexOfElement = this.f4083f.indexOfElement(byteString);
            if (indexOfElement == -1) {
                m33502A("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f4084g;
            if (buffer.getByte(indexOfElement) != 92) {
                buffer.skip(indexOfElement + 1);
                return;
            } else {
                buffer.skip(indexOfElement + 1);
                m2241g0();
            }
        }
    }

    @Override // p000.AbstractC12704qC0
    public final boolean hasNext() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        return (i == 2 || i == 4 || i == 18) ? false : true;
    }

    @Override // p000.AbstractC12704qC0
    /* renamed from: i */
    public final int mo2243i(C9568Qz0 c9568Qz0) {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i < 12 || i > 15) {
            return -1;
        }
        if (i == 15) {
            return m2234G(this.f4088k, c9568Qz0);
        }
        int select = this.f4083f.select((Options) c9568Qz0.f12838b);
        if (select != -1) {
            this.f4085h = 0;
            this.f55398c[this.f55396a - 1] = ((String[]) c9568Qz0.f12837a)[select];
            return select;
        }
        String str = this.f55398c[this.f55396a - 1];
        String nextName = nextName();
        int m2234G = m2234G(nextName, c9568Qz0);
        if (m2234G == -1) {
            this.f4085h = 15;
            this.f4088k = nextName;
            this.f55398c[this.f55396a - 1] = str;
        }
        return m2234G;
    }

    @Override // p000.AbstractC12704qC0
    public final double nextDouble() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i == 16) {
            this.f4085h = 0;
            int[] iArr = this.f55399d;
            int i2 = this.f55396a - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f4086i;
        }
        if (i == 17) {
            this.f4088k = this.f4084g.readUtf8(this.f4087j);
        } else if (i == 9) {
            this.f4088k = m2237M(f4081m);
        } else if (i == 8) {
            this.f4088k = m2237M(f4080l);
        } else if (i == 10) {
            this.f4088k = m2238Q();
        } else if (i != 11) {
            throw new IB0("Expected a double but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
        }
        this.f4085h = 11;
        try {
            double parseDouble = Double.parseDouble(this.f4088k);
            if (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble)) {
                throw new WB0("JSON forbids NaN and infinities: " + parseDouble + " at path " + m33503c());
            }
            this.f4088k = null;
            this.f4085h = 0;
            int[] iArr2 = this.f55399d;
            int i3 = this.f55396a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        } catch (NumberFormatException unused) {
            throw new IB0("Expected a double but was " + this.f4088k + " at path " + m33503c());
        }
    }

    @Override // p000.AbstractC12704qC0
    public final int nextInt() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i == 16) {
            long j = this.f4086i;
            int i2 = (int) j;
            if (j == i2) {
                this.f4085h = 0;
                int[] iArr = this.f55399d;
                int i3 = this.f55396a - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new IB0("Expected an int but was " + this.f4086i + " at path " + m33503c());
        }
        if (i == 17) {
            this.f4088k = this.f4084g.readUtf8(this.f4087j);
        } else if (i == 9 || i == 8) {
            String m2237M = i == 9 ? m2237M(f4081m) : m2237M(f4080l);
            this.f4088k = m2237M;
            try {
                int parseInt = Integer.parseInt(m2237M);
                this.f4085h = 0;
                int[] iArr2 = this.f55399d;
                int i4 = this.f55396a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i != 11) {
            throw new IB0("Expected an int but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
        }
        this.f4085h = 11;
        try {
            double parseDouble = Double.parseDouble(this.f4088k);
            int i5 = (int) parseDouble;
            if (i5 != parseDouble) {
                throw new IB0("Expected an int but was " + this.f4088k + " at path " + m33503c());
            }
            this.f4088k = null;
            this.f4085h = 0;
            int[] iArr3 = this.f55399d;
            int i6 = this.f55396a - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        } catch (NumberFormatException unused2) {
            throw new IB0("Expected an int but was " + this.f4088k + " at path " + m33503c());
        }
    }

    public final String nextName() {
        String str;
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i == 14) {
            str = m2238Q();
        } else if (i == 13) {
            str = m2237M(f4081m);
        } else if (i == 12) {
            str = m2237M(f4080l);
        } else {
            if (i != 15) {
                throw new IB0("Expected a name but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
            }
            str = this.f4088k;
        }
        this.f4085h = 0;
        this.f55398c[this.f55396a - 1] = str;
        return str;
    }

    @Override // p000.AbstractC12704qC0
    public final String nextString() {
        String readUtf8;
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i == 10) {
            readUtf8 = m2238Q();
        } else if (i == 9) {
            readUtf8 = m2237M(f4081m);
        } else if (i == 8) {
            readUtf8 = m2237M(f4080l);
        } else if (i == 11) {
            readUtf8 = this.f4088k;
            this.f4088k = null;
        } else if (i == 16) {
            readUtf8 = Long.toString(this.f4086i);
        } else {
            if (i != 17) {
                throw new IB0("Expected a string but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
            }
            readUtf8 = this.f4084g.readUtf8(this.f4087j);
        }
        this.f4085h = 0;
        int[] iArr = this.f55399d;
        int i2 = this.f55396a - 1;
        iArr[i2] = iArr[i2] + 1;
        return readUtf8;
    }

    @Override // p000.AbstractC12704qC0
    /* renamed from: p */
    public final void mo2244p() {
        int i = this.f4085h;
        if (i == 0) {
            i = m2233D();
        }
        if (i == 14) {
            long indexOfElement = this.f4083f.indexOfElement(f4082n);
            Buffer buffer = this.f4084g;
            if (indexOfElement == -1) {
                indexOfElement = buffer.size();
            }
            buffer.skip(indexOfElement);
        } else if (i == 13) {
            m2242h0(f4081m);
        } else if (i == 12) {
            m2242h0(f4080l);
        } else if (i != 15) {
            throw new IB0("Expected a name but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
        }
        this.f4085h = 0;
        this.f55398c[this.f55396a - 1] = "null";
    }

    @Override // p000.AbstractC12704qC0
    public final void skipValue() {
        int i = 0;
        do {
            int i2 = this.f4085h;
            if (i2 == 0) {
                i2 = m2233D();
            }
            if (i2 == 3) {
                m33504h(1);
            } else if (i2 == 1) {
                m33504h(3);
            } else {
                if (i2 == 4) {
                    i--;
                    if (i < 0) {
                        throw new IB0("Expected a value but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
                    }
                    this.f55396a--;
                } else if (i2 == 2) {
                    i--;
                    if (i < 0) {
                        throw new IB0("Expected a value but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
                    }
                    this.f55396a--;
                } else {
                    Buffer buffer = this.f4084g;
                    if (i2 == 14 || i2 == 10) {
                        long indexOfElement = this.f4083f.indexOfElement(f4082n);
                        if (indexOfElement == -1) {
                            indexOfElement = buffer.size();
                        }
                        buffer.skip(indexOfElement);
                    } else if (i2 == 9 || i2 == 13) {
                        m2242h0(f4081m);
                    } else if (i2 == 8 || i2 == 12) {
                        m2242h0(f4080l);
                    } else if (i2 == 17) {
                        buffer.skip(this.f4087j);
                    } else if (i2 == 18) {
                        throw new IB0("Expected a value but was " + AbstractC8432xM.m35739y(mo2240g()) + " at path " + m33503c());
                    }
                }
                this.f4085h = 0;
            }
            i++;
            this.f4085h = 0;
        } while (i != 0);
        int[] iArr = this.f55399d;
        int i3 = this.f55396a - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f55398c[i3] = "null";
    }

    public final String toString() {
        return "JsonReader(" + this.f4083f + ")";
    }
}

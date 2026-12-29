package p000;

import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZW0 implements InterfaceC12354o50 {

    /* renamed from: e0 */
    public static final byte[] f19329e0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: f0 */
    public static final byte[] f19330f0 = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: g0 */
    public static final byte[] f19331g0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: h0 */
    public static final byte[] f19332h0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* renamed from: i0 */
    public static final UUID f19333i0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: j0 */
    public static final Map f19334j0;

    /* renamed from: A */
    public boolean f19335A;

    /* renamed from: B */
    public long f19336B;

    /* renamed from: C */
    public long f19337C;

    /* renamed from: D */
    public long f19338D;

    /* renamed from: E */
    public LongArray f19339E;

    /* renamed from: F */
    public LongArray f19340F;

    /* renamed from: G */
    public boolean f19341G;

    /* renamed from: H */
    public boolean f19342H;

    /* renamed from: I */
    public int f19343I;

    /* renamed from: J */
    public long f19344J;

    /* renamed from: K */
    public long f19345K;

    /* renamed from: L */
    public int f19346L;

    /* renamed from: M */
    public int f19347M;

    /* renamed from: N */
    public int[] f19348N;

    /* renamed from: O */
    public int f19349O;

    /* renamed from: P */
    public int f19350P;

    /* renamed from: Q */
    public int f19351Q;

    /* renamed from: R */
    public int f19352R;

    /* renamed from: S */
    public boolean f19353S;

    /* renamed from: T */
    public long f19354T;

    /* renamed from: U */
    public int f19355U;

    /* renamed from: V */
    public int f19356V;

    /* renamed from: W */
    public int f19357W;

    /* renamed from: X */
    public boolean f19358X;

    /* renamed from: Y */
    public boolean f19359Y;

    /* renamed from: Z */
    public boolean f19360Z;

    /* renamed from: a */
    public final C6429dO f19361a;

    /* renamed from: a0 */
    public int f19362a0;

    /* renamed from: b */
    public final Sl2 f19363b;

    /* renamed from: b0 */
    public byte f19364b0;

    /* renamed from: c */
    public final SparseArray f19365c;

    /* renamed from: c0 */
    public boolean f19366c0;

    /* renamed from: d */
    public final boolean f19367d;

    /* renamed from: d0 */
    public InterfaceC12846r50 f19368d0;

    /* renamed from: e */
    public final boolean f19369e;

    /* renamed from: f */
    public final C1162RP f19370f;

    /* renamed from: g */
    public final ParsableByteArray f19371g;

    /* renamed from: h */
    public final ParsableByteArray f19372h;

    /* renamed from: i */
    public final ParsableByteArray f19373i;

    /* renamed from: j */
    public final ParsableByteArray f19374j;

    /* renamed from: k */
    public final ParsableByteArray f19375k;

    /* renamed from: l */
    public final ParsableByteArray f19376l;

    /* renamed from: m */
    public final ParsableByteArray f19377m;

    /* renamed from: n */
    public final ParsableByteArray f19378n;

    /* renamed from: o */
    public final ParsableByteArray f19379o;

    /* renamed from: p */
    public final ParsableByteArray f19380p;

    /* renamed from: q */
    public ByteBuffer f19381q;

    /* renamed from: r */
    public long f19382r;

    /* renamed from: s */
    public long f19383s;

    /* renamed from: t */
    public long f19384t;

    /* renamed from: u */
    public long f19385u;

    /* renamed from: v */
    public long f19386v;

    /* renamed from: w */
    public YW0 f19387w;

    /* renamed from: x */
    public boolean f19388x;

    /* renamed from: y */
    public int f19389y;

    /* renamed from: z */
    public long f19390z;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", 180);
        hashMap.put("htc_video_rotA-270", 270);
        f19334j0 = Collections.unmodifiableMap(hashMap);
    }

    public ZW0(int i, C1162RP c1162rp) {
        C6429dO c6429dO = new C6429dO(0);
        this.f19383s = -1L;
        this.f19384t = C1848C.TIME_UNSET;
        this.f19385u = C1848C.TIME_UNSET;
        this.f19386v = C1848C.TIME_UNSET;
        this.f19336B = -1L;
        this.f19337C = -1L;
        this.f19338D = C1848C.TIME_UNSET;
        this.f19361a = c6429dO;
        c6429dO.f43328g = new T41(this, 19);
        this.f19370f = c1162rp;
        this.f19367d = (i & 1) == 0;
        this.f19369e = (i & 2) == 0;
        this.f19363b = new Sl2();
        this.f19365c = new SparseArray();
        this.f19373i = new ParsableByteArray(4);
        this.f19374j = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.f19375k = new ParsableByteArray(4);
        this.f19371g = new ParsableByteArray(C10987fk0.f45165h);
        this.f19372h = new ParsableByteArray(4);
        this.f19376l = new ParsableByteArray();
        this.f19377m = new ParsableByteArray();
        this.f19378n = new ParsableByteArray(8);
        this.f19379o = new ParsableByteArray();
        this.f19380p = new ParsableByteArray();
        this.f19348N = new int[1];
    }

    /* renamed from: h */
    public static byte[] m8986h(long j, long j2, String str) {
        Assertions.checkArgument(j != C1848C.TIME_UNSET);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / C1848C.MICROS_PER_SECOND);
        return Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * C1848C.MICROS_PER_SECOND)) / j2))));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01cd, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x08fc, code lost:
    
        if (r1.readLong() == r9.getLeastSignificantBits()) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0c39, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0fc8, code lost:
    
        if (r5 == false) goto L834;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0fca, code lost:
    
        r2 = r1.getPosition();
        r0 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0fd2, code lost:
    
        if (r0.f19335A == false) goto L828;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0fe7, code lost:
    
        if (r0.f19388x == false) goto L886;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0fe9, code lost:
    
        r6 = r0.f19337C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0fef, code lost:
    
        if (r6 == (-1)) goto L887;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0ff1, code lost:
    
        r40.f3157a = r6;
        r0.f19337C = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0ff5, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0ffc, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0fd4, code lost:
    
        r0.f19337C = r2;
        r40.f3157a = r0.f19336B;
        r0.f19335A = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0fe0, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0ff6, code lost:
    
        r0 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:818:0x1012, code lost:
    
        if (r5 != false) goto L847;
     */
    /* JADX WARN: Code restructure failed: missing block: B:819:0x1014, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:820:0x1015, code lost:
    
        r1 = r0.f19365c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:821:0x101b, code lost:
    
        if (r3 >= r1.size()) goto L911;
     */
    /* JADX WARN: Code restructure failed: missing block: B:822:0x101d, code lost:
    
        r1 = (p000.YW0) r1.valueAt(r3);
        androidx.media3.common.util.Assertions.checkNotNull(r1.f18624Y);
        r2 = r1.f18620U;
     */
    /* JADX WARN: Code restructure failed: missing block: B:823:0x102a, code lost:
    
        if (r2 == null) goto L913;
     */
    /* JADX WARN: Code restructure failed: missing block: B:824:0x102c, code lost:
    
        r2.m7979a(r1.f18624Y, r1.f18635j);
     */
    /* JADX WARN: Code restructure failed: missing block: B:826:0x1033, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:829:0x1036, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:830:0x1039, code lost:
    
        return 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x095b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0b64  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0980  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x095d  */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v16 */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo87a(p000.InterfaceC12520p50 r39, p000.E80 r40) {
        /*
            Method dump skipped, instructions count: 4972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZW0.mo87a(p50, E80):int");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        C6454dm c6454dm = new C6454dm(17);
        ParsableByteArray parsableByteArray = (ParsableByteArray) c6454dm.f43602c;
        C6756iO c6756iO = (C6756iO) interfaceC12520p50;
        long j = c6756iO.f47091c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        c6756iO.mo5271a(parsableByteArray.getData(), 0, 4, false);
        long readUnsignedInt = parsableByteArray.readUnsignedInt();
        c6454dm.f43601b = 4;
        while (true) {
            if (readUnsignedInt != 440786851) {
                int i2 = c6454dm.f43601b + 1;
                c6454dm.f43601b = i2;
                if (i2 == i) {
                    break;
                }
                c6756iO.mo5271a(parsableByteArray.getData(), 0, 1, false);
                readUnsignedInt = ((readUnsignedInt << 8) & (-256)) | (parsableByteArray.getData()[0] & 255);
            } else {
                long m28887A = c6454dm.m28887A(c6756iO);
                long j3 = c6454dm.f43601b;
                if (m28887A != Long.MIN_VALUE && (j == -1 || j3 + m28887A < j)) {
                    while (true) {
                        long j4 = c6454dm.f43601b;
                        long j5 = j3 + m28887A;
                        if (j4 < j5) {
                            if (c6454dm.m28887A(c6756iO) != Long.MIN_VALUE) {
                                long m28887A2 = c6454dm.m28887A(c6756iO);
                                if (m28887A2 < 0 || m28887A2 > 2147483647L) {
                                    break;
                                }
                                if (m28887A2 != 0) {
                                    int i3 = (int) m28887A2;
                                    c6756iO.m30285j(i3, false);
                                    c6454dm.f43601b += i3;
                                }
                            } else {
                                break;
                            }
                        } else if (j4 == j5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        this.f19338D = C1848C.TIME_UNSET;
        this.f19343I = 0;
        C6429dO c6429dO = this.f19361a;
        c6429dO.f43323b = 0;
        ((ArrayDeque) c6429dO.f43326e).clear();
        Sl2 sl2 = (Sl2) c6429dO.f43327f;
        sl2.f14113a = 0;
        sl2.f14114b = 0;
        Sl2 sl22 = this.f19363b;
        sl22.f14113a = 0;
        sl22.f14114b = 0;
        m8991k();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f19365c;
            if (i >= sparseArray.size()) {
                return;
            }
            We2 we2 = ((YW0) sparseArray.valueAt(i)).f18620U;
            if (we2 != null) {
                we2.f17085b = false;
                we2.f17086c = 0;
            }
            i++;
        }
    }

    /* renamed from: d */
    public final void m8987d(int i) {
        if (this.f19339E == null || this.f19340F == null) {
            throw ParserException.createForMalformedContainer("Element " + i + " must be in a Cues", null);
        }
    }

    /* renamed from: f */
    public final void m8988f(int i) {
        if (this.f19387w != null) {
            return;
        }
        throw ParserException.createForMalformedContainer("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00e3  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8989g(p000.YW0 r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZW0.m8989g(YW0, long, int, int, int):void");
    }

    /* renamed from: j */
    public final void m8990j(InterfaceC12520p50 interfaceC12520p50, int i) {
        ParsableByteArray parsableByteArray = this.f19373i;
        if (parsableByteArray.limit() >= i) {
            return;
        }
        if (parsableByteArray.capacity() < i) {
            parsableByteArray.ensureCapacity(Math.max(parsableByteArray.capacity() * 2, i));
        }
        interfaceC12520p50.readFully(parsableByteArray.getData(), parsableByteArray.limit(), i - parsableByteArray.limit());
        parsableByteArray.setLimit(i);
    }

    /* renamed from: k */
    public final void m8991k() {
        this.f19355U = 0;
        this.f19356V = 0;
        this.f19357W = 0;
        this.f19358X = false;
        this.f19359Y = false;
        this.f19360Z = false;
        this.f19362a0 = 0;
        this.f19364b0 = (byte) 0;
        this.f19366c0 = false;
        this.f19376l.reset(0);
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f19368d0 = interfaceC12846r50;
        if (this.f19369e) {
            interfaceC12846r50 = new Z22(interfaceC12846r50, this.f19370f);
        }
        this.f19368d0 = interfaceC12846r50;
    }

    /* renamed from: m */
    public final long m8992m(long j) {
        long j2 = this.f19384t;
        if (j2 != C1848C.TIME_UNSET) {
            return Util.scaleLargeTimestamp(j, j2, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* renamed from: n */
    public final int m8993n(InterfaceC12520p50 interfaceC12520p50, YW0 yw0, int i, boolean z) {
        int mo3881d;
        int mo3881d2;
        int i2;
        if ("S_TEXT/UTF8".equals(yw0.f18627b)) {
            m8994o(interfaceC12520p50, f19329e0, i);
            int i3 = this.f19356V;
            m8991k();
            return i3;
        }
        if ("S_TEXT/ASS".equals(yw0.f18627b)) {
            m8994o(interfaceC12520p50, f19331g0, i);
            int i4 = this.f19356V;
            m8991k();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(yw0.f18627b)) {
            m8994o(interfaceC12520p50, f19332h0, i);
            int i5 = this.f19356V;
            m8991k();
            return i5;
        }
        Yc2 yc2 = yw0.f18624Y;
        boolean z2 = this.f19358X;
        ParsableByteArray parsableByteArray = this.f19376l;
        if (!z2) {
            boolean z3 = yw0.f18633h;
            ParsableByteArray parsableByteArray2 = this.f19373i;
            if (z3) {
                this.f19351Q &= -1073741825;
                if (!this.f19359Y) {
                    interfaceC12520p50.readFully(parsableByteArray2.getData(), 0, 1);
                    this.f19355U++;
                    if ((parsableByteArray2.getData()[0] & 128) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.f19364b0 = parsableByteArray2.getData()[0];
                    this.f19359Y = true;
                }
                byte b = this.f19364b0;
                if ((b & 1) == 1) {
                    boolean z4 = (b & 2) == 2;
                    this.f19351Q |= 1073741824;
                    if (!this.f19366c0) {
                        ParsableByteArray parsableByteArray3 = this.f19378n;
                        interfaceC12520p50.readFully(parsableByteArray3.getData(), 0, 8);
                        this.f19355U += 8;
                        this.f19366c0 = true;
                        parsableByteArray2.getData()[0] = (byte) ((z4 ? 128 : 0) | 8);
                        parsableByteArray2.setPosition(0);
                        yc2.mo3879b(parsableByteArray2, 1, 1);
                        this.f19356V++;
                        parsableByteArray3.setPosition(0);
                        yc2.mo3879b(parsableByteArray3, 8, 1);
                        this.f19356V += 8;
                    }
                    if (z4) {
                        if (!this.f19360Z) {
                            interfaceC12520p50.readFully(parsableByteArray2.getData(), 0, 1);
                            this.f19355U++;
                            parsableByteArray2.setPosition(0);
                            this.f19362a0 = parsableByteArray2.readUnsignedByte();
                            this.f19360Z = true;
                        }
                        int i6 = this.f19362a0 * 4;
                        parsableByteArray2.reset(i6);
                        interfaceC12520p50.readFully(parsableByteArray2.getData(), 0, i6);
                        this.f19355U += i6;
                        short s = (short) ((this.f19362a0 / 2) + 1);
                        int i7 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.f19381q;
                        if (byteBuffer == null || byteBuffer.capacity() < i7) {
                            this.f19381q = ByteBuffer.allocate(i7);
                        }
                        this.f19381q.position(0);
                        this.f19381q.putShort(s);
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            i2 = this.f19362a0;
                            if (i8 >= i2) {
                                break;
                            }
                            int readUnsignedIntToInt = parsableByteArray2.readUnsignedIntToInt();
                            if (i8 % 2 == 0) {
                                this.f19381q.putShort((short) (readUnsignedIntToInt - i9));
                            } else {
                                this.f19381q.putInt(readUnsignedIntToInt - i9);
                            }
                            i8++;
                            i9 = readUnsignedIntToInt;
                        }
                        int i10 = (i - this.f19355U) - i9;
                        if (i2 % 2 == 1) {
                            this.f19381q.putInt(i10);
                        } else {
                            this.f19381q.putShort((short) i10);
                            this.f19381q.putInt(0);
                        }
                        byte[] array = this.f19381q.array();
                        ParsableByteArray parsableByteArray4 = this.f19379o;
                        parsableByteArray4.reset(array, i7);
                        yc2.mo3879b(parsableByteArray4, i7, 1);
                        this.f19356V += i7;
                    }
                }
            } else {
                byte[] bArr = yw0.f18634i;
                if (bArr != null) {
                    parsableByteArray.reset(bArr, bArr.length);
                }
            }
            if ("A_OPUS".equals(yw0.f18627b) ? z : yw0.f18631f > 0) {
                this.f19351Q |= 268435456;
                this.f19380p.reset(0);
                int limit = (parsableByteArray.limit() + i) - this.f19355U;
                parsableByteArray2.reset(4);
                parsableByteArray2.getData()[0] = (byte) ((limit >> 24) & 255);
                parsableByteArray2.getData()[1] = (byte) ((limit >> 16) & 255);
                parsableByteArray2.getData()[2] = (byte) ((limit >> 8) & 255);
                parsableByteArray2.getData()[3] = (byte) (limit & 255);
                yc2.mo3879b(parsableByteArray2, 4, 2);
                this.f19356V += 4;
            }
            this.f19358X = true;
        }
        int limit2 = parsableByteArray.limit() + i;
        if (!"V_MPEG4/ISO/AVC".equals(yw0.f18627b) && !"V_MPEGH/ISO/HEVC".equals(yw0.f18627b)) {
            if (yw0.f18620U != null) {
                Assertions.checkState(parsableByteArray.limit() == 0);
                yw0.f18620U.m7981c(interfaceC12520p50);
            }
            while (true) {
                int i11 = this.f19355U;
                if (i11 >= limit2) {
                    break;
                }
                int i12 = limit2 - i11;
                int bytesLeft = parsableByteArray.bytesLeft();
                if (bytesLeft > 0) {
                    mo3881d2 = Math.min(i12, bytesLeft);
                    yc2.mo3879b(parsableByteArray, mo3881d2, 0);
                } else {
                    mo3881d2 = yc2.mo3881d(interfaceC12520p50, i12, false);
                }
                this.f19355U += mo3881d2;
                this.f19356V += mo3881d2;
            }
        } else {
            ParsableByteArray parsableByteArray5 = this.f19372h;
            byte[] data = parsableByteArray5.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i13 = yw0.f18625Z;
            int i14 = 4 - i13;
            while (this.f19355U < limit2) {
                int i15 = this.f19357W;
                if (i15 == 0) {
                    int min = Math.min(i13, parsableByteArray.bytesLeft());
                    interfaceC12520p50.readFully(data, i14 + min, i13 - min);
                    if (min > 0) {
                        parsableByteArray.readBytes(data, i14, min);
                    }
                    this.f19355U += i13;
                    parsableByteArray5.setPosition(0);
                    this.f19357W = parsableByteArray5.readUnsignedIntToInt();
                    ParsableByteArray parsableByteArray6 = this.f19371g;
                    parsableByteArray6.setPosition(0);
                    yc2.mo3879b(parsableByteArray6, 4, 0);
                    this.f19356V += 4;
                } else {
                    int bytesLeft2 = parsableByteArray.bytesLeft();
                    if (bytesLeft2 > 0) {
                        mo3881d = Math.min(i15, bytesLeft2);
                        yc2.mo3879b(parsableByteArray, mo3881d, 0);
                    } else {
                        mo3881d = yc2.mo3881d(interfaceC12520p50, i15, false);
                    }
                    this.f19355U += mo3881d;
                    this.f19356V += mo3881d;
                    this.f19357W -= mo3881d;
                }
            }
        }
        if ("A_VORBIS".equals(yw0.f18627b)) {
            ParsableByteArray parsableByteArray7 = this.f19374j;
            parsableByteArray7.setPosition(0);
            yc2.mo3879b(parsableByteArray7, 4, 0);
            this.f19356V += 4;
        }
        int i16 = this.f19356V;
        m8991k();
        return i16;
    }

    /* renamed from: o */
    public final void m8994o(InterfaceC12520p50 interfaceC12520p50, byte[] bArr, int i) {
        int length = bArr.length + i;
        ParsableByteArray parsableByteArray = this.f19377m;
        if (parsableByteArray.capacity() < length) {
            parsableByteArray.reset(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, parsableByteArray.getData(), 0, bArr.length);
        }
        interfaceC12520p50.readFully(parsableByteArray.getData(), bArr.length, i);
        parsableByteArray.setPosition(0);
        parsableByteArray.setLimit(length);
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}

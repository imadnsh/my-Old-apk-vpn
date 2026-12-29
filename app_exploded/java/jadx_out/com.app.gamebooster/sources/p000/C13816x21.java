package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* renamed from: x21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13816x21 implements InterfaceC12354o50, VO1 {

    /* renamed from: A */
    public C10389c21 f60075A;

    /* renamed from: a */
    public final C1162RP f60076a;

    /* renamed from: b */
    public final int f60077b;

    /* renamed from: c */
    public final ParsableByteArray f60078c;

    /* renamed from: d */
    public final ParsableByteArray f60079d;

    /* renamed from: e */
    public final ParsableByteArray f60080e;

    /* renamed from: f */
    public final ParsableByteArray f60081f;

    /* renamed from: g */
    public final ArrayDeque f60082g;

    /* renamed from: h */
    public final C10283bP1 f60083h;

    /* renamed from: i */
    public final ArrayList f60084i;

    /* renamed from: j */
    public C11081gG1 f60085j;

    /* renamed from: k */
    public int f60086k;

    /* renamed from: l */
    public int f60087l;

    /* renamed from: m */
    public long f60088m;

    /* renamed from: n */
    public int f60089n;

    /* renamed from: o */
    public ParsableByteArray f60090o;

    /* renamed from: p */
    public int f60091p;

    /* renamed from: q */
    public int f60092q;

    /* renamed from: r */
    public int f60093r;

    /* renamed from: s */
    public int f60094s;

    /* renamed from: t */
    public boolean f60095t;

    /* renamed from: u */
    public InterfaceC12846r50 f60096u;

    /* renamed from: v */
    public C13653w21[] f60097v;

    /* renamed from: w */
    public long[][] f60098w;

    /* renamed from: x */
    public int f60099x;

    /* renamed from: y */
    public long f60100y;

    /* renamed from: z */
    public int f60101z;

    public C13816x21(int i, C1162RP c1162rp) {
        this.f60076a = c1162rp;
        this.f60077b = i;
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        this.f60085j = C11081gG1.f45491e;
        this.f60086k = (i & 4) != 0 ? 3 : 0;
        this.f60083h = new C10283bP1();
        this.f60084i = new ArrayList();
        this.f60081f = new ParsableByteArray(16);
        this.f60082g = new ArrayDeque();
        this.f60078c = new ParsableByteArray(C10987fk0.f45165h);
        this.f60079d = new ParsableByteArray(4);
        this.f60080e = new ParsableByteArray();
        this.f60091p = -1;
        this.f60096u = InterfaceC12846r50.f55934W8;
        this.f60097v = new C13653w21[0];
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        int i;
        int i2;
        int i3;
        char c;
        boolean z;
        C1373Ui c1373Ui;
        while (true) {
            int i4 = this.f60086k;
            ArrayDeque arrayDeque = this.f60082g;
            ParsableByteArray parsableByteArray = this.f60080e;
            int i5 = 4;
            if (i4 == 0) {
                int i6 = this.f60089n;
                ParsableByteArray parsableByteArray2 = this.f60081f;
                if (i6 == 0) {
                    if (!interfaceC12520p50.mo5273c(parsableByteArray2.getData(), 0, 8, true)) {
                        if (this.f60101z != 2 || (this.f60077b & 2) == 0) {
                            return -1;
                        }
                        this.f60096u.mo4490n(0, 4).mo3880c(new Format.Builder().setMetadata(this.f60075A == null ? null : new Metadata(this.f60075A)).build());
                        this.f60096u.mo4489k();
                        this.f60096u.mo4487h(new C6649gl(C1848C.TIME_UNSET));
                        return -1;
                    }
                    this.f60089n = 8;
                    parsableByteArray2.setPosition(0);
                    this.f60088m = parsableByteArray2.readUnsignedInt();
                    this.f60087l = parsableByteArray2.readInt();
                }
                long j = this.f60088m;
                if (j == 1) {
                    interfaceC12520p50.readFully(parsableByteArray2.getData(), 8, 8);
                    this.f60089n += 8;
                    this.f60088m = parsableByteArray2.readUnsignedLongToLong();
                } else if (j == 0) {
                    long length = interfaceC12520p50.getLength();
                    if (length == -1 && (c1373Ui = (C1373Ui) arrayDeque.peek()) != null) {
                        length = c1373Ui.f15658c;
                    }
                    if (length != -1) {
                        this.f60088m = (length - interfaceC12520p50.getPosition()) + this.f60089n;
                    }
                }
                long j2 = this.f60088m;
                int i7 = this.f60089n;
                if (j2 < i7) {
                    throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                }
                int i8 = this.f60087l;
                if (i8 == 1836019574 || i8 == 1953653099 || i8 == 1835297121 || i8 == 1835626086 || i8 == 1937007212 || i8 == 1701082227 || i8 == 1835365473) {
                    long position = interfaceC12520p50.getPosition();
                    long j3 = this.f60088m;
                    long j4 = this.f60089n;
                    long j5 = (position + j3) - j4;
                    if (j3 != j4 && this.f60087l == 1835365473) {
                        parsableByteArray.reset(8);
                        interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), 8);
                        byte[] bArr = AbstractC2037cj.f22734a;
                        int position2 = parsableByteArray.getPosition();
                        parsableByteArray.skipBytes(4);
                        if (parsableByteArray.readInt() != 1751411826) {
                            position2 += 4;
                        }
                        parsableByteArray.setPosition(position2);
                        interfaceC12520p50.mo5279i(parsableByteArray.getPosition());
                        interfaceC12520p50.mo5272b();
                    }
                    arrayDeque.push(new C1373Ui(this.f60087l, j5));
                    if (this.f60088m == this.f60089n) {
                        m35639m(j5);
                    } else {
                        this.f60086k = 0;
                        this.f60089n = 0;
                    }
                } else if (i8 == 1835296868 || i8 == 1836476516 || i8 == 1751411826 || i8 == 1937011556 || i8 == 1937011827 || i8 == 1937011571 || i8 == 1668576371 || i8 == 1701606260 || i8 == 1937011555 || i8 == 1937011578 || i8 == 1937013298 || i8 == 1937007471 || i8 == 1668232756 || i8 == 1953196132 || i8 == 1718909296 || i8 == 1969517665 || i8 == 1801812339 || i8 == 1768715124) {
                    Assertions.checkState(i7 == 8);
                    Assertions.checkState(this.f60088m <= 2147483647L);
                    ParsableByteArray parsableByteArray3 = new ParsableByteArray((int) this.f60088m);
                    System.arraycopy(parsableByteArray2.getData(), 0, parsableByteArray3.getData(), 0, 8);
                    this.f60090o = parsableByteArray3;
                    this.f60086k = 1;
                } else {
                    long position3 = interfaceC12520p50.getPosition();
                    long j6 = this.f60089n;
                    long j7 = position3 - j6;
                    if (this.f60087l == 1836086884) {
                        this.f60075A = new C10389c21(0L, j7, C1848C.TIME_UNSET, j7 + j6, this.f60088m - j6);
                    }
                    this.f60090o = null;
                    this.f60086k = 1;
                }
            } else {
                if (i4 != 1) {
                    if (i4 == 2) {
                        long position4 = interfaceC12520p50.getPosition();
                        if (this.f60091p == -1) {
                            int i9 = 0;
                            int i10 = -1;
                            int i11 = -1;
                            boolean z2 = true;
                            boolean z3 = true;
                            long j8 = Long.MAX_VALUE;
                            long j9 = Long.MAX_VALUE;
                            long j10 = Long.MAX_VALUE;
                            while (true) {
                                C13653w21[] c13653w21Arr = this.f60097v;
                                if (i9 >= c13653w21Arr.length) {
                                    break;
                                }
                                C13653w21 c13653w21 = c13653w21Arr[i9];
                                int i12 = c13653w21.f59483e;
                                C10152ad2 c10152ad2 = c13653w21.f59480b;
                                if (i12 != c10152ad2.f20189b) {
                                    long j11 = c10152ad2.f20190c[i12];
                                    long j12 = ((long[][]) Util.castNonNull(this.f60098w))[i9][i12];
                                    long j13 = j11 - position4;
                                    boolean z4 = j13 < 0 || j13 >= 262144;
                                    if ((!z4 && z3) || (z4 == z3 && j13 < j10)) {
                                        z3 = z4;
                                        i11 = i9;
                                        j10 = j13;
                                        j9 = j12;
                                    }
                                    if (j12 < j8) {
                                        z2 = z4;
                                        i10 = i9;
                                        j8 = j12;
                                    }
                                }
                                i9++;
                            }
                            if (j8 == Long.MAX_VALUE || !z2 || j9 < j8 + 10485760) {
                                i10 = i11;
                            }
                            this.f60091p = i10;
                            if (i10 == -1) {
                                return -1;
                            }
                        }
                        C13653w21 c13653w212 = this.f60097v[this.f60091p];
                        Yc2 yc2 = c13653w212.f59481c;
                        Pc2 pc2 = c13653w212.f59479a;
                        C10152ad2 c10152ad22 = c13653w212.f59480b;
                        int i13 = c13653w212.f59483e;
                        long j14 = c10152ad22.f20190c[i13];
                        int i14 = c10152ad22.f20191d[i13];
                        We2 we2 = c13653w212.f59482d;
                        int i15 = 0;
                        long j15 = (j14 - position4) + this.f60092q;
                        if (j15 < 0 || j15 >= 262144) {
                            e80.f3157a = j14;
                            return 1;
                        }
                        int i16 = pc2.f11705g;
                        int i17 = pc2.f11708j;
                        if (i16 == 1) {
                            j15 += 8;
                            i14 -= 8;
                        }
                        interfaceC12520p50.mo5279i((int) j15);
                        if (i17 == 0) {
                            if (MimeTypes.AUDIO_AC4.equals(pc2.f11704f.sampleMimeType)) {
                                if (this.f60093r == 0) {
                                    AbstractC8406x2.m35633a(i14, parsableByteArray);
                                    yc2.mo3879b(parsableByteArray, 7, 0);
                                    this.f60093r += 7;
                                }
                                i14 += 7;
                            } else if (we2 != null) {
                                we2.m7981c(interfaceC12520p50);
                            }
                            while (true) {
                                int i18 = this.f60093r;
                                if (i18 >= i14) {
                                    break;
                                }
                                int mo3881d = yc2.mo3881d(interfaceC12520p50, i14 - i18, false);
                                this.f60092q += mo3881d;
                                this.f60093r += mo3881d;
                                this.f60094s -= mo3881d;
                            }
                        } else {
                            ParsableByteArray parsableByteArray4 = this.f60079d;
                            byte[] data = parsableByteArray4.getData();
                            data[0] = 0;
                            data[1] = 0;
                            data[2] = 0;
                            int i19 = 4 - i17;
                            while (this.f60093r < i14) {
                                int i20 = this.f60094s;
                                if (i20 == 0) {
                                    interfaceC12520p50.readFully(data, i19, i17);
                                    this.f60092q += i17;
                                    int i21 = i15;
                                    parsableByteArray4.setPosition(i21);
                                    int readInt = parsableByteArray4.readInt();
                                    if (readInt < 0) {
                                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                                    }
                                    this.f60094s = readInt;
                                    ParsableByteArray parsableByteArray5 = this.f60078c;
                                    parsableByteArray5.setPosition(i21);
                                    yc2.mo3879b(parsableByteArray5, 4, i21);
                                    this.f60093r += 4;
                                    i14 += i19;
                                    i15 = i21;
                                } else {
                                    int mo3881d2 = yc2.mo3881d(interfaceC12520p50, i20, i15);
                                    this.f60092q += mo3881d2;
                                    this.f60093r += mo3881d2;
                                    this.f60094s -= mo3881d2;
                                    i15 = 0;
                                }
                            }
                        }
                        int i22 = i14;
                        long j16 = c10152ad22.f20193f[i13];
                        int i23 = c10152ad22.f20194g[i13];
                        if (we2 != null) {
                            we2.m7980b(yc2, j16, i23, i22, 0, null);
                            if (i13 + 1 == c10152ad22.f20189b) {
                                we2.m7979a(yc2, null);
                            }
                        } else {
                            yc2.mo3878a(j16, i23, i22, 0, null);
                        }
                        c13653w212.f59483e++;
                        this.f60091p = -1;
                        this.f60092q = 0;
                        this.f60093r = 0;
                        this.f60094s = 0;
                        return 0;
                    }
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    C10283bP1 c10283bP1 = this.f60083h;
                    ArrayList arrayList = c10283bP1.f21782a;
                    int i24 = c10283bP1.f21783b;
                    if (i24 != 0) {
                        if (i24 != 1) {
                            short s = 2817;
                            short s2 = 2192;
                            if (i24 == 2) {
                                long length2 = interfaceC12520p50.getLength();
                                int i25 = c10283bP1.f21784c - 20;
                                ParsableByteArray parsableByteArray6 = new ParsableByteArray(i25);
                                interfaceC12520p50.readFully(parsableByteArray6.getData(), 0, i25);
                                int i26 = 0;
                                while (i26 < i25 / 12) {
                                    parsableByteArray6.skipBytes(2);
                                    short readLittleEndianShort = parsableByteArray6.readLittleEndianShort();
                                    if (readLittleEndianShort != s2 && readLittleEndianShort != 2816 && readLittleEndianShort != s) {
                                        if (readLittleEndianShort != 2819 && readLittleEndianShort != 2820) {
                                            parsableByteArray6.skipBytes(8);
                                            i2 = i25;
                                            i26++;
                                            i25 = i2;
                                            s = 2817;
                                            s2 = 2192;
                                        }
                                    }
                                    i2 = i25;
                                    arrayList.add(new C10120aP1((length2 - c10283bP1.f21784c) - parsableByteArray6.readLittleEndianInt(), parsableByteArray6.readLittleEndianInt()));
                                    i26++;
                                    i25 = i2;
                                    s = 2817;
                                    s2 = 2192;
                                }
                                if (arrayList.isEmpty()) {
                                    e80.f3157a = 0L;
                                } else {
                                    c10283bP1.f21783b = 3;
                                    e80.f3157a = ((C10120aP1) arrayList.get(0)).f20043a;
                                }
                            } else {
                                if (i24 != 3) {
                                    throw new IllegalStateException();
                                }
                                long position5 = interfaceC12520p50.getPosition();
                                int length3 = (int) ((interfaceC12520p50.getLength() - interfaceC12520p50.getPosition()) - c10283bP1.f21784c);
                                ParsableByteArray parsableByteArray7 = new ParsableByteArray(length3);
                                interfaceC12520p50.readFully(parsableByteArray7.getData(), 0, length3);
                                int i27 = 0;
                                while (i27 < arrayList.size()) {
                                    C10120aP1 c10120aP1 = (C10120aP1) arrayList.get(i27);
                                    parsableByteArray7.setPosition((int) (c10120aP1.f20043a - position5));
                                    parsableByteArray7.skipBytes(i5);
                                    int readLittleEndianInt = parsableByteArray7.readLittleEndianInt();
                                    String readString = parsableByteArray7.readString(readLittleEndianInt);
                                    readString.getClass();
                                    switch (readString.hashCode()) {
                                        case -1711564334:
                                            if (readString.equals("SlowMotion_Data")) {
                                                i3 = 0;
                                                break;
                                            }
                                            break;
                                        case -1332107749:
                                            if (readString.equals("Super_SlowMotion_Edit_Data")) {
                                                i3 = 1;
                                                break;
                                            }
                                            break;
                                        case -1251387154:
                                            if (readString.equals("Super_SlowMotion_Data")) {
                                                i3 = 2;
                                                break;
                                            }
                                            break;
                                        case -830665521:
                                            if (readString.equals("Super_SlowMotion_Deflickering_On")) {
                                                i3 = 3;
                                                break;
                                            }
                                            break;
                                        case 1760745220:
                                            if (readString.equals("Super_SlowMotion_BGM")) {
                                                i3 = i5;
                                                break;
                                            }
                                            break;
                                    }
                                    i3 = -1;
                                    switch (i3) {
                                        case 0:
                                            c = 2192;
                                            break;
                                        case 1:
                                            c = 2819;
                                            break;
                                        case 2:
                                            c = 2816;
                                            break;
                                        case 3:
                                            c = 2820;
                                            break;
                                        case 4:
                                            c = 2817;
                                            break;
                                        default:
                                            throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                    }
                                    int i28 = c10120aP1.f20044b - (readLittleEndianInt + 8);
                                    if (c == 2192) {
                                        ArrayList arrayList2 = new ArrayList();
                                        List m6791b = C10283bP1.f21781e.m6791b(parsableByteArray7.readString(i28));
                                        for (int i29 = 0; i29 < m6791b.size(); i29++) {
                                            List m6791b2 = C10283bP1.f21780d.m6791b((CharSequence) m6791b.get(i29));
                                            if (m6791b2.size() != 3) {
                                                throw ParserException.createForMalformedContainer(null, null);
                                            }
                                            try {
                                                arrayList2.add(new C11765kW1(Long.parseLong((String) m6791b2.get(0)), Long.parseLong((String) m6791b2.get(1)), 1 << (Integer.parseInt((String) m6791b2.get(2)) - 1)));
                                            } catch (NumberFormatException e) {
                                                throw ParserException.createForMalformedContainer(null, e);
                                            }
                                        }
                                        this.f60084i.add(new C11928lW1(arrayList2));
                                    } else if (c != 2816 && c != 2817 && c != 2819 && c != 2820) {
                                        throw new IllegalStateException();
                                    }
                                    i27++;
                                    i5 = 4;
                                }
                                e80.f3157a = 0L;
                            }
                        } else {
                            ParsableByteArray parsableByteArray8 = new ParsableByteArray(8);
                            interfaceC12520p50.readFully(parsableByteArray8.getData(), 0, 8);
                            c10283bP1.f21784c = parsableByteArray8.readLittleEndianInt() + 8;
                            if (parsableByteArray8.readInt() != 1397048916) {
                                e80.f3157a = 0L;
                            } else {
                                e80.f3157a = interfaceC12520p50.getPosition() - (c10283bP1.f21784c - 12);
                                c10283bP1.f21783b = 2;
                            }
                        }
                        i = 1;
                    } else {
                        long length4 = interfaceC12520p50.getLength();
                        e80.f3157a = (length4 == -1 || length4 < 8) ? 0L : length4 - 8;
                        i = 1;
                        c10283bP1.f21783b = 1;
                    }
                    if (e80.f3157a != 0) {
                        return i;
                    }
                    this.f60086k = 0;
                    this.f60089n = 0;
                    return i;
                }
                long j17 = this.f60088m - this.f60089n;
                long position6 = interfaceC12520p50.getPosition() + j17;
                ParsableByteArray parsableByteArray9 = this.f60090o;
                if (parsableByteArray9 != null) {
                    interfaceC12520p50.readFully(parsableByteArray9.getData(), this.f60089n, (int) j17);
                    if (this.f60087l == 1718909296) {
                        this.f60095t = true;
                        parsableByteArray9.setPosition(8);
                        int readInt2 = parsableByteArray9.readInt();
                        int i30 = readInt2 != 1751476579 ? readInt2 != 1903435808 ? 0 : 1 : 2;
                        if (i30 == 0) {
                            parsableByteArray9.skipBytes(4);
                            while (true) {
                                if (parsableByteArray9.bytesLeft() <= 0) {
                                    i30 = 0;
                                    break;
                                }
                                int readInt3 = parsableByteArray9.readInt();
                                i30 = readInt3 != 1751476579 ? readInt3 != 1903435808 ? 0 : 1 : 2;
                                if (i30 != 0) {
                                    break;
                                }
                            }
                        }
                        this.f60101z = i30;
                    } else if (!arrayDeque.isEmpty()) {
                        ((C1373Ui) arrayDeque.peek()).f15659d.add(new C1439Vi(this.f60087l, parsableByteArray9));
                    }
                } else {
                    if (!this.f60095t && this.f60087l == 1835295092) {
                        this.f60101z = 1;
                    }
                    if (j17 < 262144) {
                        interfaceC12520p50.mo5279i((int) j17);
                    } else {
                        e80.f3157a = interfaceC12520p50.getPosition() + j17;
                        z = true;
                        m35639m(position6);
                        if (z && this.f60086k != 2) {
                            return 1;
                        }
                    }
                }
                z = false;
                m35639m(position6);
                if (z) {
                    return 1;
                }
                continue;
            }
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        C11081gG1 c11081gG1;
        InterfaceC12421oX1 m3499x0 = IK1.m3499x0(interfaceC12520p50, false, (this.f60077b & 2) != 0);
        if (m3499x0 != null) {
            c11081gG1 = AbstractC12315ns0.m32846u(m3499x0);
        } else {
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            c11081gG1 = C11081gG1.f45491e;
        }
        this.f60085j = c11081gG1;
        return m3499x0 == null;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        this.f60082g.clear();
        this.f60089n = 0;
        this.f60091p = -1;
        this.f60092q = 0;
        this.f60093r = 0;
        this.f60094s = 0;
        if (j == 0) {
            if (this.f60086k != 3) {
                this.f60086k = 0;
                this.f60089n = 0;
                return;
            } else {
                C10283bP1 c10283bP1 = this.f60083h;
                c10283bP1.f21782a.clear();
                c10283bP1.f21783b = 0;
                this.f60084i.clear();
                return;
            }
        }
        for (C13653w21 c13653w21 : this.f60097v) {
            C10152ad2 c10152ad2 = c13653w21.f59480b;
            int binarySearchFloor = Util.binarySearchFloor(c10152ad2.f20193f, j2, true, false);
            while (true) {
                if (binarySearchFloor < 0) {
                    binarySearchFloor = -1;
                    break;
                } else if ((c10152ad2.f20194g[binarySearchFloor] & 1) != 0) {
                    break;
                } else {
                    binarySearchFloor--;
                }
            }
            if (binarySearchFloor == -1) {
                binarySearchFloor = c10152ad2.m9304a(j2);
            }
            c13653w21.f59483e = binarySearchFloor;
            We2 we2 = c13653w21.f59482d;
            if (we2 != null) {
                we2.f17085b = false;
                we2.f17086c = 0;
            }
        }
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        long j2;
        long j3;
        char c;
        int i;
        long j4;
        int m9304a;
        long j5 = j;
        C13653w21[] c13653w21Arr = this.f60097v;
        int length = c13653w21Arr.length;
        XO1 xo1 = XO1.f17638c;
        if (length == 0) {
            return new UO1(xo1, xo1);
        }
        int i2 = this.f60099x;
        boolean z = false;
        boolean z2 = true;
        char c2 = 65535;
        long j6 = -1;
        if (i2 != -1) {
            C10152ad2 c10152ad2 = c13653w21Arr[i2].f59480b;
            long[] jArr = c10152ad2.f20193f;
            int binarySearchFloor = Util.binarySearchFloor(jArr, j5, true, false);
            while (true) {
                if (binarySearchFloor < 0) {
                    binarySearchFloor = -1;
                    break;
                }
                if ((c10152ad2.f20194g[binarySearchFloor] & 1) != 0) {
                    break;
                }
                binarySearchFloor--;
            }
            if (binarySearchFloor == -1) {
                binarySearchFloor = c10152ad2.m9304a(j5);
            }
            long[] jArr2 = c10152ad2.f20190c;
            if (binarySearchFloor == -1) {
                return new UO1(xo1, xo1);
            }
            long j7 = jArr[binarySearchFloor];
            j2 = jArr2[binarySearchFloor];
            if (j7 >= j5 || binarySearchFloor >= c10152ad2.f20189b - 1 || (m9304a = c10152ad2.m9304a(j5)) == -1 || m9304a == binarySearchFloor) {
                j4 = C1848C.TIME_UNSET;
            } else {
                j4 = jArr[m9304a];
                j6 = jArr2[m9304a];
            }
            j3 = j4;
            j5 = j7;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = C1848C.TIME_UNSET;
        }
        int i3 = 0;
        long j8 = j2;
        while (true) {
            C13653w21[] c13653w21Arr2 = this.f60097v;
            if (i3 >= c13653w21Arr2.length) {
                break;
            }
            if (i3 != this.f60099x) {
                C10152ad2 c10152ad22 = c13653w21Arr2[i3].f59480b;
                long[] jArr3 = c10152ad22.f20190c;
                int[] iArr = c10152ad22.f20194g;
                long[] jArr4 = c10152ad22.f20193f;
                int binarySearchFloor2 = Util.binarySearchFloor(jArr4, j5, z2, z);
                while (true) {
                    if (binarySearchFloor2 < 0) {
                        i = -1;
                        break;
                    }
                    if ((iArr[binarySearchFloor2] & 1) != 0) {
                        i = binarySearchFloor2;
                        break;
                    }
                    binarySearchFloor2--;
                }
                if (i == -1) {
                    i = c10152ad22.m9304a(j5);
                }
                if (i != -1) {
                    j8 = Math.min(jArr3[i], j8);
                }
                if (j3 != C1848C.TIME_UNSET) {
                    z = false;
                    z2 = true;
                    int binarySearchFloor3 = Util.binarySearchFloor(jArr4, j3, true, false);
                    while (true) {
                        if (binarySearchFloor3 < 0) {
                            binarySearchFloor3 = -1;
                            break;
                        }
                        if ((iArr[binarySearchFloor3] & 1) != 0) {
                            break;
                        }
                        binarySearchFloor3--;
                    }
                    c = 65535;
                    if (binarySearchFloor3 == -1) {
                        binarySearchFloor3 = c10152ad22.m9304a(j3);
                    }
                    if (binarySearchFloor3 != -1) {
                        j6 = Math.min(jArr3[binarySearchFloor3], j6);
                    }
                } else {
                    z = false;
                    z2 = true;
                    c = 65535;
                }
            } else {
                c = c2;
            }
            i3++;
            c2 = c;
        }
        XO1 xo12 = new XO1(j5, j8);
        return j3 == C1848C.TIME_UNSET ? new UO1(xo12, xo12) : new UO1(xo12, new XO1(j3, j6));
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return true;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: i */
    public final List mo5018i() {
        return this.f60085j;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return this.f60100y;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        if ((this.f60077b & 16) == 0) {
            interfaceC12846r50 = new Z22(interfaceC12846r50, this.f60076a);
        }
        this.f60096u = interfaceC12846r50;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01d1, code lost:
    
        if (r7.getPosition() >= r15) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01d3, code lost:
    
        r10 = r7.getPosition();
        r28 = r7.readInt();
        r14 = r7.readInt();
        r30 = r4;
        r7.skipBytes(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01e8, code lost:
    
        if (r14 != 1835360622) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01ea, code lost:
    
        r8 = r7.readNullTerminatedString(r28 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f0, code lost:
    
        r4 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f6, code lost:
    
        if (r14 != 1851878757) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01f8, code lost:
    
        r9 = r7.readNullTerminatedString(r28 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0202, code lost:
    
        if (r14 != 1684108385) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0204, code lost:
    
        r0 = r10;
        r4 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x020a, code lost:
    
        r7.skipBytes(r28 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0208, code lost:
    
        r4 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0211, code lost:
    
        r30 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0213, code lost:
    
        if (r8 == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0215, code lost:
    
        if (r9 == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0218, code lost:
    
        if (r0 != (-1)) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x021b, code lost:
    
        r7.setPosition(r0);
        r7.skipBytes(16);
        r0 = new p000.C12988ry0(r8, r9, r7.readNullTerminatedString(r30 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0231, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02b4, code lost:
    
        androidx.media3.common.util.Log.m10126d("MetadataUtil", "Skipped unknown metadata entry: " + p000.AbstractC1506Wi.m7983h(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02c7, code lost:
    
        r7.setPosition(r15);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x00de, code lost:
    
        r8 = p000.AbstractC8902Eq0.m2013a(p000.AbstractC12177n01.m32566d(r7) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x00e8, code lost:
    
        if (r8 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x00ea, code lost:
    
        r0 = new p000.G82("TCON", null, p000.AbstractC12315ns0.m32846u(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x00f5, code lost:
    
        androidx.media3.common.util.Log.m10132w("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x00fb, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x010e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02ef, code lost:
    
        r7.setPosition(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02f2, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0234, code lost:
    
        r10 = 16777215 & r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x023b, code lost:
    
        if (r10 != 6516084) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x023d, code lost:
    
        r0 = p000.AbstractC12177n01.m32563a(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0246, code lost:
    
        if (r10 == 7233901) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x024b, code lost:
    
        if (r10 != 7631467) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0252, code lost:
    
        if (r10 == 6516589) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0257, code lost:
    
        if (r10 != 7828084) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x025e, code lost:
    
        if (r10 != 6578553) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0260, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x026b, code lost:
    
        if (r10 != 4280916) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x026d, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0278, code lost:
    
        if (r10 != 7630703) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x027a, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0285, code lost:
    
        if (r10 != 6384738) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0287, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0292, code lost:
    
        if (r10 != 7108978) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0294, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x029f, code lost:
    
        if (r10 != 6776174) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02a1, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02aa, code lost:
    
        if (r10 != 6779504) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02ac, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02cc, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02d4, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02f3, code lost:
    
        r29 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02f9, code lost:
    
        if (r3.isEmpty() == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02fb, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02fd, code lost:
    
        r0 = new androidx.media3.common.Metadata(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x034d, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a0, code lost:
    
        r7.setPosition(r4);
        r4 = r4 + r22;
        r7.skipBytes(r9);
        r3 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b1, code lost:
    
        if (r7.getPosition() >= r4) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b3, code lost:
    
        r15 = r7.readInt() + r7.getPosition();
        r9 = r7.readInt();
        r10 = (r9 >> 24) & 255;
        r29 = r0;
        r22 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d1, code lost:
    
        if (r10 == 169) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d5, code lost:
    
        if (r10 != 253) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00dc, code lost:
    
        if (r9 != 1735291493) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0105, code lost:
    
        if (r9 != 1684632427) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0107, code lost:
    
        r0 = p000.AbstractC12177n01.m32565c(r9, r7, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x02dc, code lost:
    
        if (r0 == null) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x02de, code lost:
    
        r3.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x02e1, code lost:
    
        r4 = r22;
        r0 = r29;
        r19 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0114, code lost:
    
        if (r9 != 1953655662) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0116, code lost:
    
        r0 = p000.AbstractC12177n01.m32565c(r9, r7, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0120, code lost:
    
        if (r9 != 1953329263) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0122, code lost:
    
        r0 = p000.AbstractC12177n01.m32567e(r9, "TBPM", r7, r19, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012f, code lost:
    
        if (r9 != 1668311404) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0131, code lost:
    
        r0 = p000.AbstractC12177n01.m32567e(r9, "TCMP", r7, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013c, code lost:
    
        if (r9 != 1668249202) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x013e, code lost:
    
        r0 = p000.AbstractC12177n01.m32564b(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0146, code lost:
    
        if (r9 != 1631670868) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0148, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0152, code lost:
    
        if (r9 != 1936682605) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0154, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015e, code lost:
    
        if (r9 != 1936679276) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0160, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016a, code lost:
    
        if (r9 != 1936679282) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x016c, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0176, code lost:
    
        if (r9 != 1936679265) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0178, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0183, code lost:
    
        if (r9 != 1936679791) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0185, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0190, code lost:
    
        if (r9 != 1920233063) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0192, code lost:
    
        r0 = p000.AbstractC12177n01.m32567e(r9, "ITUNESADVISORY", r7, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x019e, code lost:
    
        if (r9 != 1885823344) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a0, code lost:
    
        r0 = p000.AbstractC12177n01.m32567e(r9, "ITUNESGAPLESS", r7, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ad, code lost:
    
        if (r9 != 1936683886) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01af, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ba, code lost:
    
        if (r9 != 1953919848) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01bc, code lost:
    
        r0 = p000.AbstractC12177n01.m32568f(r9, r7, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01c7, code lost:
    
        if (r9 != 757935405) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01c9, code lost:
    
        r8 = null;
        r9 = null;
        r0 = -1;
        r4 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x06d0 A[EDGE_INSN: B:365:0x06d0->B:366:0x06d0 BREAK  A[LOOP:10: B:289:0x0574->B:295:0x06c2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x06f1 A[LOOP:13: B:367:0x06ee->B:369:0x06f1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0558  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m35639m(long r34) {
        /*
            Method dump skipped, instructions count: 1922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13816x21.m35639m(long):void");
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}

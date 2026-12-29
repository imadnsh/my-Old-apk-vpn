package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class D80 implements InterfaceC12354o50 {

    /* renamed from: e */
    public InterfaceC12846r50 f2459e;

    /* renamed from: f */
    public Yc2 f2460f;

    /* renamed from: h */
    public Metadata f2462h;

    /* renamed from: i */
    public H80 f2463i;

    /* renamed from: j */
    public int f2464j;

    /* renamed from: k */
    public int f2465k;

    /* renamed from: l */
    public C80 f2466l;

    /* renamed from: m */
    public int f2467m;

    /* renamed from: n */
    public long f2468n;

    /* renamed from: a */
    public final byte[] f2455a = new byte[42];

    /* renamed from: b */
    public final ParsableByteArray f2456b = new ParsableByteArray(new byte[32768], 0);

    /* renamed from: c */
    public final boolean f2457c = false;

    /* renamed from: d */
    public final E80 f2458d = new E80();

    /* renamed from: g */
    public int f2461g = 0;

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        H80 h80;
        int i;
        VO1 c6649gl;
        long j;
        long j2;
        boolean z;
        int i2 = this.f2461g;
        Metadata metadata = null;
        if (i2 == 0) {
            interfaceC12520p50.mo5272b();
            long mo5275e = interfaceC12520p50.mo5275e();
            Metadata m34442S = new C13132sr2(17).m34442S(interfaceC12520p50, !this.f2457c ? null : C8740Bq0.f1313b);
            if (m34442S != null && m34442S.length() != 0) {
                metadata = m34442S;
            }
            interfaceC12520p50.mo5279i((int) (interfaceC12520p50.mo5275e() - mo5275e));
            this.f2462h = metadata;
            this.f2461g = 1;
            return 0;
        }
        byte[] bArr = this.f2455a;
        if (i2 == 1) {
            interfaceC12520p50.mo5274d(0, bArr, bArr.length);
            interfaceC12520p50.mo5272b();
            this.f2461g = 2;
            return 0;
        }
        int i3 = 4;
        int i4 = 3;
        if (i2 == 2) {
            ParsableByteArray parsableByteArray = new ParsableByteArray(4);
            interfaceC12520p50.readFully(parsableByteArray.getData(), 0, 4);
            if (parsableByteArray.readUnsignedInt() != 1716281667) {
                throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
            }
            this.f2461g = 3;
            return 0;
        }
        int i5 = 6;
        if (i2 == 3) {
            int i6 = 0;
            H80 h802 = this.f2463i;
            boolean z2 = false;
            while (!z2) {
                interfaceC12520p50.mo5272b();
                ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[i3]);
                int i7 = i6;
                interfaceC12520p50.mo5274d(i7, parsableBitArray.data, i3);
                boolean readBit = parsableBitArray.readBit();
                int readBits = parsableBitArray.readBits(r10);
                int readBits2 = parsableBitArray.readBits(24) + i3;
                if (readBits == 0) {
                    byte[] bArr2 = new byte[38];
                    interfaceC12520p50.readFully(bArr2, i7, 38);
                    h802 = new H80(bArr2, i3);
                } else {
                    if (h802 == null) {
                        throw new IllegalArgumentException();
                    }
                    Metadata metadata2 = h802.f5498l;
                    if (readBits == i4) {
                        ParsableByteArray parsableByteArray2 = new ParsableByteArray(readBits2);
                        interfaceC12520p50.readFully(parsableByteArray2.getData(), i7, readBits2);
                        h802 = new H80(h802.f5487a, h802.f5488b, h802.f5489c, h802.f5490d, h802.f5491e, h802.f5493g, h802.f5494h, h802.f5496j, Uv2.m7495b0(parsableByteArray2), h802.f5498l);
                    } else {
                        if (readBits == i3) {
                            ParsableByteArray parsableByteArray3 = new ParsableByteArray(readBits2);
                            interfaceC12520p50.readFully(parsableByteArray3.getData(), 0, readBits2);
                            parsableByteArray3.skipBytes(i3);
                            Metadata m7425a = Up2.m7425a(Arrays.asList((String[]) Up2.m7426b(parsableByteArray3, false, false).f5026a));
                            if (metadata2 != null) {
                                m7425a = metadata2.copyWithAppendedEntriesFrom(m7425a);
                            }
                            h80 = new H80(h802.f5487a, h802.f5488b, h802.f5489c, h802.f5490d, h802.f5491e, h802.f5493g, h802.f5494h, h802.f5496j, h802.f5497k, m7425a);
                        } else if (readBits == i5) {
                            ParsableByteArray parsableByteArray4 = new ParsableByteArray(readBits2);
                            interfaceC12520p50.readFully(parsableByteArray4.getData(), 0, readBits2);
                            parsableByteArray4.skipBytes(4);
                            Metadata metadata3 = new Metadata(AbstractC12315ns0.m32846u(C9275Ln1.m4515a(parsableByteArray4)));
                            if (metadata2 != null) {
                                metadata3 = metadata2.copyWithAppendedEntriesFrom(metadata3);
                            }
                            h80 = new H80(h802.f5487a, h802.f5488b, h802.f5489c, h802.f5490d, h802.f5491e, h802.f5493g, h802.f5494h, h802.f5496j, h802.f5497k, metadata3);
                        } else {
                            interfaceC12520p50.mo5279i(readBits2);
                        }
                        h802 = h80;
                    }
                }
                this.f2463i = (H80) Util.castNonNull(h802);
                z2 = readBit;
                i3 = 4;
                i4 = 3;
                r10 = 7;
                i5 = 6;
                i6 = 0;
            }
            Assertions.checkNotNull(this.f2463i);
            this.f2464j = Math.max(this.f2463i.f5489c, 6);
            ((Yc2) Util.castNonNull(this.f2460f)).mo3880c(this.f2463i.m2982c(bArr, this.f2462h));
            this.f2461g = 4;
            return 0;
        }
        long j3 = 0;
        if (i2 == 4) {
            interfaceC12520p50.mo5272b();
            ParsableByteArray parsableByteArray5 = new ParsableByteArray(2);
            interfaceC12520p50.mo5274d(0, parsableByteArray5.getData(), 2);
            int readUnsignedShort = parsableByteArray5.readUnsignedShort();
            if ((readUnsignedShort >> 2) != 16382) {
                interfaceC12520p50.mo5272b();
                throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
            }
            interfaceC12520p50.mo5272b();
            this.f2465k = readUnsignedShort;
            InterfaceC12846r50 interfaceC12846r50 = (InterfaceC12846r50) Util.castNonNull(this.f2459e);
            long position = interfaceC12520p50.getPosition();
            long length = interfaceC12520p50.getLength();
            Assertions.checkNotNull(this.f2463i);
            H80 h803 = this.f2463i;
            if (h803.f5497k != null) {
                c6649gl = new C6649gl(h803, position, 1);
                i = 0;
            } else if (length == -1 || h803.f5496j <= 0) {
                i = 0;
                c6649gl = new C6649gl(h803.m2981b());
            } else {
                int i8 = this.f2465k;
                int i9 = h803.f5489c;
                C7647m c7647m = new C7647m(h803, 25);
                C0473H9 c0473h9 = new C0473H9(h803, i8);
                long m2981b = h803.m2981b();
                long j4 = h803.f5496j;
                int i10 = h803.f5490d;
                if (i10 > 0) {
                    i = 0;
                    j = ((i10 + i9) / 2) + 1;
                } else {
                    i = 0;
                    int i11 = h803.f5487a;
                    j = 64 + (((((i11 != h803.f5488b || i11 <= 0) ? 4096L : i11) * h803.f5493g) * h803.f5494h) / 8);
                }
                C80 c80 = new C80(c7647m, c0473h9, m2981b, j4, position, length, j, Math.max(6, i9));
                this.f2466l = c80;
                c6649gl = (C0856Mn) c80.f22217c;
            }
            interfaceC12846r50.mo4487h(c6649gl);
            this.f2461g = 5;
            return i;
        }
        if (i2 != 5) {
            throw new IllegalStateException();
        }
        Assertions.checkNotNull(this.f2460f);
        Assertions.checkNotNull(this.f2463i);
        C80 c802 = this.f2466l;
        if (c802 != null && ((C0921Nn) c802.f22219e) != null) {
            return c802.m10922v(interfaceC12520p50, e80);
        }
        if (this.f2468n == -1) {
            H80 h804 = this.f2463i;
            interfaceC12520p50.mo5272b();
            interfaceC12520p50.mo5276f(1);
            byte[] bArr3 = new byte[1];
            interfaceC12520p50.mo5274d(0, bArr3, 1);
            boolean z3 = (bArr3[0] & 1) == 1;
            interfaceC12520p50.mo5276f(2);
            r10 = z3 ? 7 : 6;
            ParsableByteArray parsableByteArray6 = new ParsableByteArray(r10);
            byte[] data = parsableByteArray6.getData();
            int i12 = 0;
            while (i12 < r10) {
                int mo5277g = interfaceC12520p50.mo5277g(i12, data, r10 - i12);
                if (mo5277g == -1) {
                    break;
                }
                i12 += mo5277g;
            }
            parsableByteArray6.setLimit(i12);
            interfaceC12520p50.mo5272b();
            try {
                long readUtf8EncodedLong = parsableByteArray6.readUtf8EncodedLong();
                if (!z3) {
                    readUtf8EncodedLong *= h804.f5488b;
                }
                j3 = readUtf8EncodedLong;
            } catch (NumberFormatException unused) {
                r4 = false;
            }
            if (!r4) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            this.f2468n = j3;
        } else {
            ParsableByteArray parsableByteArray7 = this.f2456b;
            int limit = parsableByteArray7.limit();
            if (limit < 32768) {
                int read = interfaceC12520p50.read(parsableByteArray7.getData(), limit, 32768 - limit);
                r4 = read == -1;
                if (!r4) {
                    parsableByteArray7.setLimit(limit + read);
                } else if (parsableByteArray7.bytesLeft() == 0) {
                    m1469d();
                    return -1;
                }
            } else {
                r4 = false;
            }
            int position2 = parsableByteArray7.getPosition();
            int i13 = this.f2467m;
            int i14 = this.f2464j;
            if (i13 < i14) {
                parsableByteArray7.skipBytes(Math.min(i14 - i13, parsableByteArray7.bytesLeft()));
            }
            Assertions.checkNotNull(this.f2463i);
            int position3 = parsableByteArray7.getPosition();
            while (true) {
                int limit2 = parsableByteArray7.limit() - 16;
                E80 e802 = this.f2458d;
                if (position3 <= limit2) {
                    parsableByteArray7.setPosition(position3);
                    if (AbstractC10369bv2.m10790l(parsableByteArray7, this.f2463i, this.f2465k, e802)) {
                        parsableByteArray7.setPosition(position3);
                        j2 = e802.f3157a;
                        break;
                    }
                    position3++;
                } else {
                    if (r4) {
                        while (position3 <= parsableByteArray7.limit() - this.f2464j) {
                            parsableByteArray7.setPosition(position3);
                            try {
                                z = AbstractC10369bv2.m10790l(parsableByteArray7, this.f2463i, this.f2465k, e802);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (parsableByteArray7.getPosition() > parsableByteArray7.limit()) {
                                z = false;
                            }
                            if (z) {
                                parsableByteArray7.setPosition(position3);
                                j2 = e802.f3157a;
                                break;
                            }
                            position3++;
                        }
                        parsableByteArray7.setPosition(parsableByteArray7.limit());
                    } else {
                        parsableByteArray7.setPosition(position3);
                    }
                    j2 = -1;
                }
            }
            int position4 = parsableByteArray7.getPosition() - position2;
            parsableByteArray7.setPosition(position2);
            this.f2460f.mo3879b(parsableByteArray7, position4, 0);
            this.f2467m += position4;
            if (j2 != -1) {
                m1469d();
                this.f2467m = 0;
                this.f2468n = j2;
            }
            if (parsableByteArray7.bytesLeft() < 16) {
                int bytesLeft = parsableByteArray7.bytesLeft();
                System.arraycopy(parsableByteArray7.getData(), parsableByteArray7.getPosition(), parsableByteArray7.getData(), 0, bytesLeft);
                parsableByteArray7.setPosition(0);
                parsableByteArray7.setLimit(bytesLeft);
            }
        }
        return 0;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        Metadata m34442S = new C13132sr2(17).m34442S(interfaceC12520p50, C8740Bq0.f1313b);
        if (m34442S != null) {
            m34442S.length();
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        ((C6756iO) interfaceC12520p50).mo5271a(parsableByteArray.getData(), 0, 4, false);
        return parsableByteArray.readUnsignedInt() == 1716281667;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        if (j == 0) {
            this.f2461g = 0;
        } else {
            C80 c80 = this.f2466l;
            if (c80 != null) {
                c80.m10898C(j2);
            }
        }
        this.f2468n = j2 != 0 ? -1L : 0L;
        this.f2467m = 0;
        this.f2456b.reset(0);
    }

    /* renamed from: d */
    public final void m1469d() {
        ((Yc2) Util.castNonNull(this.f2460f)).mo3878a((this.f2468n * C1848C.MICROS_PER_SECOND) / ((H80) Util.castNonNull(this.f2463i)).f5491e, 1, this.f2467m, 0, null);
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f2459e = interfaceC12846r50;
        this.f2460f = interfaceC12846r50.mo4490n(0, 1);
        interfaceC12846r50.mo4489k();
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}

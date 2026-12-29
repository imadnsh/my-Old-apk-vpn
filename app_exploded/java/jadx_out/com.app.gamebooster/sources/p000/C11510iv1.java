package p000;

import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import com.vungle.ads.internal.protos.Sdk;

/* renamed from: iv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11510iv1 implements InterfaceC12354o50 {

    /* renamed from: e */
    public boolean f49641e;

    /* renamed from: f */
    public boolean f49642f;

    /* renamed from: g */
    public boolean f49643g;

    /* renamed from: h */
    public long f49644h;

    /* renamed from: i */
    public C80 f49645i;

    /* renamed from: j */
    public InterfaceC12846r50 f49646j;

    /* renamed from: k */
    public boolean f49647k;

    /* renamed from: a */
    public final TimestampAdjuster f49637a = new TimestampAdjuster(0);

    /* renamed from: c */
    public final ParsableByteArray f49639c = new ParsableByteArray(4096);

    /* renamed from: b */
    public final SparseArray f49638b = new SparseArray();

    /* renamed from: d */
    public final C11184gv1 f49640d = new C11184gv1(0);

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        int i;
        int i2;
        TimestampAdjuster timestampAdjuster;
        InterfaceC7746nZ interfaceC7746nZ;
        long j;
        Assertions.checkStateNotNull(this.f49646j);
        long length = interfaceC12520p50.getLength();
        int i3 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j2 = C1848C.TIME_UNSET;
        C11184gv1 c11184gv1 = this.f49640d;
        if (i3 != 0) {
            boolean z = c11184gv1.f45924c;
            ParsableByteArray parsableByteArray = c11184gv1.f45923b;
            if (!z) {
                TimestampAdjuster timestampAdjuster2 = c11184gv1.f45922a;
                if (!c11184gv1.f45926e) {
                    long length2 = interfaceC12520p50.getLength();
                    int min = (int) Math.min(20000L, length2);
                    long j3 = length2 - min;
                    if (interfaceC12520p50.getPosition() != j3) {
                        e80.f3157a = j3;
                        return 1;
                    }
                    parsableByteArray.reset(min);
                    interfaceC12520p50.mo5272b();
                    interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), min);
                    int position = parsableByteArray.getPosition();
                    int limit = parsableByteArray.limit() - 4;
                    while (true) {
                        if (limit < position) {
                            break;
                        }
                        if (C11184gv1.m29865b(limit, parsableByteArray.getData()) == 442) {
                            parsableByteArray.setPosition(limit + 4);
                            long m29866c = C11184gv1.m29866c(parsableByteArray);
                            if (m29866c != C1848C.TIME_UNSET) {
                                j2 = m29866c;
                                break;
                            }
                        }
                        limit--;
                    }
                    c11184gv1.f45928g = j2;
                    c11184gv1.f45926e = true;
                    return 0;
                }
                if (c11184gv1.f45928g == C1848C.TIME_UNSET) {
                    parsableByteArray.reset(Util.EMPTY_BYTE_ARRAY);
                    c11184gv1.f45924c = true;
                    interfaceC12520p50.mo5272b();
                    return 0;
                }
                if (c11184gv1.f45925d) {
                    long j4 = c11184gv1.f45927f;
                    if (j4 == C1848C.TIME_UNSET) {
                        parsableByteArray.reset(Util.EMPTY_BYTE_ARRAY);
                        c11184gv1.f45924c = true;
                        interfaceC12520p50.mo5272b();
                        return 0;
                    }
                    c11184gv1.f45929h = timestampAdjuster2.adjustTsTimestampGreaterThanPreviousTimestamp(c11184gv1.f45928g) - timestampAdjuster2.adjustTsTimestamp(j4);
                    parsableByteArray.reset(Util.EMPTY_BYTE_ARRAY);
                    c11184gv1.f45924c = true;
                    interfaceC12520p50.mo5272b();
                    return 0;
                }
                int min2 = (int) Math.min(20000L, interfaceC12520p50.getLength());
                long j5 = 0;
                if (interfaceC12520p50.getPosition() != j5) {
                    e80.f3157a = j5;
                    return 1;
                }
                parsableByteArray.reset(min2);
                interfaceC12520p50.mo5272b();
                interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), min2);
                int position2 = parsableByteArray.getPosition();
                int limit2 = parsableByteArray.limit();
                while (true) {
                    if (position2 >= limit2 - 3) {
                        j = -9223372036854775807L;
                        break;
                    }
                    if (C11184gv1.m29865b(position2, parsableByteArray.getData()) == 442) {
                        parsableByteArray.setPosition(position2 + 4);
                        long m29866c2 = C11184gv1.m29866c(parsableByteArray);
                        if (m29866c2 != C1848C.TIME_UNSET) {
                            j = m29866c2;
                            break;
                        }
                    }
                    position2++;
                }
                c11184gv1.f45927f = j;
                c11184gv1.f45925d = true;
                return 0;
            }
        }
        if (this.f49647k) {
            i = i3;
            i2 = 4;
        } else {
            this.f49647k = true;
            long j6 = c11184gv1.f45929h;
            if (j6 != C1848C.TIME_UNSET) {
                i = i3;
                i2 = 4;
                C80 c80 = new C80(new C6505eZ(13), new C9076Hw0(c11184gv1.f45922a), j6, j6 + 1, 0L, length, 188L, 1000);
                this.f49645i = c80;
                this.f49646j.mo4487h((C0856Mn) c80.f22217c);
            } else {
                i = i3;
                i2 = 4;
                this.f49646j.mo4487h(new C6649gl(j6));
            }
        }
        C80 c802 = this.f49645i;
        if (c802 != null && ((C0921Nn) c802.f22219e) != null) {
            return c802.m10922v(interfaceC12520p50, e80);
        }
        interfaceC12520p50.mo5272b();
        long mo5275e = i != 0 ? length - interfaceC12520p50.mo5275e() : -1L;
        if (mo5275e != -1 && mo5275e < 4) {
            return -1;
        }
        ParsableByteArray parsableByteArray2 = this.f49639c;
        if (!interfaceC12520p50.mo5271a(parsableByteArray2.getData(), 0, i2, true)) {
            return -1;
        }
        parsableByteArray2.setPosition(0);
        int readInt = parsableByteArray2.readInt();
        if (readInt == 441) {
            return -1;
        }
        if (readInt == 442) {
            interfaceC12520p50.mo5274d(0, parsableByteArray2.getData(), 10);
            parsableByteArray2.setPosition(9);
            interfaceC12520p50.mo5279i((parsableByteArray2.readUnsignedByte() & 7) + 14);
            return 0;
        }
        if (readInt == 443) {
            interfaceC12520p50.mo5274d(0, parsableByteArray2.getData(), 2);
            parsableByteArray2.setPosition(0);
            interfaceC12520p50.mo5279i(parsableByteArray2.readUnsignedShort() + 6);
            return 0;
        }
        if (((readInt & (-256)) >> 8) != 1) {
            interfaceC12520p50.mo5279i(1);
            return 0;
        }
        int i4 = readInt & 255;
        SparseArray sparseArray = this.f49638b;
        C11347hv1 c11347hv1 = (C11347hv1) sparseArray.get(i4);
        if (!this.f49641e) {
            if (c11347hv1 == null) {
                if (i4 == 189) {
                    interfaceC7746nZ = new C8076s2();
                    this.f49642f = true;
                    this.f49644h = interfaceC12520p50.getPosition();
                } else if ((readInt & Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE) == 192) {
                    interfaceC7746nZ = new B21(null, 0);
                    this.f49642f = true;
                    this.f49644h = interfaceC12520p50.getPosition();
                } else if ((readInt & 240) == 224) {
                    interfaceC7746nZ = new C10020Zi0(null);
                    this.f49643g = true;
                    this.f49644h = interfaceC12520p50.getPosition();
                } else {
                    interfaceC7746nZ = null;
                }
                if (interfaceC7746nZ != null) {
                    interfaceC7746nZ.mo432e(this.f49646j, new C1350UL(i4, 256));
                    c11347hv1 = new C11347hv1(interfaceC7746nZ, this.f49637a);
                    sparseArray.put(i4, c11347hv1);
                }
            }
            if (interfaceC12520p50.getPosition() > ((this.f49642f && this.f49643g) ? this.f49644h + 8192 : 1048576L)) {
                this.f49641e = true;
                this.f49646j.mo4489k();
            }
        }
        interfaceC12520p50.mo5274d(0, parsableByteArray2.getData(), 2);
        parsableByteArray2.setPosition(0);
        int readUnsignedShort = parsableByteArray2.readUnsignedShort() + 6;
        if (c11347hv1 == null) {
            interfaceC12520p50.mo5279i(readUnsignedShort);
            return 0;
        }
        parsableByteArray2.reset(readUnsignedShort);
        interfaceC12520p50.readFully(parsableByteArray2.getData(), 0, readUnsignedShort);
        parsableByteArray2.setPosition(6);
        InterfaceC7746nZ interfaceC7746nZ2 = c11347hv1.f46700a;
        ParsableBitArray parsableBitArray = c11347hv1.f46702c;
        parsableByteArray2.readBytes(parsableBitArray.data, 0, 3);
        parsableBitArray.setPosition(0);
        parsableBitArray.skipBits(8);
        c11347hv1.f46703d = parsableBitArray.readBit();
        c11347hv1.f46704e = parsableBitArray.readBit();
        parsableBitArray.skipBits(6);
        parsableByteArray2.readBytes(parsableBitArray.data, 0, parsableBitArray.readBits(8));
        parsableBitArray.setPosition(0);
        TimestampAdjuster timestampAdjuster3 = c11347hv1.f46701b;
        c11347hv1.f46706g = 0L;
        if (c11347hv1.f46703d) {
            parsableBitArray.skipBits(i2);
            parsableBitArray.skipBits(1);
            parsableBitArray.skipBits(1);
            long readBits = (parsableBitArray.readBits(3) << 30) | (parsableBitArray.readBits(15) << 15) | parsableBitArray.readBits(15);
            parsableBitArray.skipBits(1);
            if (c11347hv1.f46705f || !c11347hv1.f46704e) {
                timestampAdjuster = timestampAdjuster3;
            } else {
                parsableBitArray.skipBits(i2);
                parsableBitArray.skipBits(1);
                timestampAdjuster = timestampAdjuster3;
                parsableBitArray.skipBits(1);
                parsableBitArray.skipBits(1);
                timestampAdjuster.adjustTsTimestamp((parsableBitArray.readBits(15) << 15) | (parsableBitArray.readBits(3) << 30) | parsableBitArray.readBits(15));
                c11347hv1.f46705f = true;
            }
            c11347hv1.f46706g = timestampAdjuster.adjustTsTimestamp(readBits);
        }
        interfaceC7746nZ2.mo433f(i2, c11347hv1.f46706g);
        interfaceC7746nZ2.mo429a(parsableByteArray2);
        interfaceC7746nZ2.mo431d(false);
        parsableByteArray2.setLimit(parsableByteArray2.capacity());
        return 0;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        byte[] bArr = new byte[14];
        C6756iO c6756iO = (C6756iO) interfaceC12520p50;
        c6756iO.mo5271a(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            c6756iO.m30285j(bArr[13] & 7, false);
            c6756iO.mo5271a(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        TimestampAdjuster timestampAdjuster = this.f49637a;
        boolean z = timestampAdjuster.getTimestampOffsetUs() == C1848C.TIME_UNSET;
        if (!z) {
            long firstSampleTimestampUs = timestampAdjuster.getFirstSampleTimestampUs();
            z = (firstSampleTimestampUs == C1848C.TIME_UNSET || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j2) ? false : true;
        }
        if (z) {
            timestampAdjuster.reset(j2);
        }
        C80 c80 = this.f49645i;
        if (c80 != null) {
            c80.m10898C(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f49638b;
            if (i >= sparseArray.size()) {
                return;
            }
            C11347hv1 c11347hv1 = (C11347hv1) sparseArray.valueAt(i);
            c11347hv1.f46705f = false;
            c11347hv1.f46700a.mo430c();
            i++;
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f49646j = interfaceC12846r50;
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}

package p000;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: af2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10158af2 implements InterfaceC12354o50 {

    /* renamed from: a */
    public final int f20203a;

    /* renamed from: b */
    public final int f20204b;

    /* renamed from: c */
    public final int f20205c;

    /* renamed from: d */
    public final List f20206d;

    /* renamed from: e */
    public final ParsableByteArray f20207e;

    /* renamed from: f */
    public final SparseIntArray f20208f;

    /* renamed from: g */
    public final InterfaceC10484cf2 f20209g;

    /* renamed from: h */
    public final C1162RP f20210h;

    /* renamed from: i */
    public final SparseArray f20211i;

    /* renamed from: j */
    public final SparseBooleanArray f20212j;

    /* renamed from: k */
    public final SparseBooleanArray f20213k;

    /* renamed from: l */
    public final C11184gv1 f20214l;

    /* renamed from: m */
    public C80 f20215m;

    /* renamed from: n */
    public InterfaceC12846r50 f20216n;

    /* renamed from: o */
    public int f20217o;

    /* renamed from: p */
    public boolean f20218p;

    /* renamed from: q */
    public boolean f20219q;

    /* renamed from: r */
    public boolean f20220r;

    /* renamed from: s */
    public InterfaceC10648df2 f20221s;

    /* renamed from: t */
    public int f20222t;

    /* renamed from: u */
    public int f20223u;

    public C10158af2(int i, int i2, C1162RP c1162rp, TimestampAdjuster timestampAdjuster, C7888pQ c7888pQ) {
        InterfaceC10484cf2 interfaceC10484cf2 = (InterfaceC10484cf2) Assertions.checkNotNull(c7888pQ);
        this.f20209g = interfaceC10484cf2;
        this.f20205c = 112800;
        this.f20203a = i;
        this.f20204b = i2;
        this.f20210h = c1162rp;
        if (i == 1 || i == 2) {
            this.f20206d = Collections.singletonList(timestampAdjuster);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f20206d = arrayList;
            arrayList.add(timestampAdjuster);
        }
        this.f20207e = new ParsableByteArray(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f20212j = sparseBooleanArray;
        this.f20213k = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f20211i = sparseArray;
        this.f20208f = new SparseIntArray();
        this.f20214l = new C11184gv1(1);
        this.f20216n = InterfaceC12846r50.f55934W8;
        this.f20223u = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        ((C7888pQ) interfaceC10484cf2).getClass();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (InterfaceC10648df2) sparseArray2.valueAt(i3));
        }
        PH1 ph1 = new PH1();
        ph1.f11465b = this;
        ph1.f11464a = new ParsableBitArray(new byte[4]);
        sparseArray.put(0, new JO1(ph1));
        this.f20221s = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        InterfaceC12520p50 interfaceC12520p502;
        ?? r1;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        long length = interfaceC12520p50.getLength();
        int i5 = this.f20203a;
        boolean z2 = i5 == 2;
        if (this.f20218p) {
            long j = C1848C.TIME_UNSET;
            C11184gv1 c11184gv1 = this.f20214l;
            if (length != -1 && !z2 && !c11184gv1.f45924c) {
                int i6 = this.f20223u;
                TimestampAdjuster timestampAdjuster = c11184gv1.f45922a;
                ParsableByteArray parsableByteArray = c11184gv1.f45923b;
                if (i6 <= 0) {
                    c11184gv1.m29867a(interfaceC12520p50);
                    return 0;
                }
                if (c11184gv1.f45926e) {
                    if (c11184gv1.f45928g == C1848C.TIME_UNSET) {
                        c11184gv1.m29867a(interfaceC12520p50);
                        return 0;
                    }
                    if (c11184gv1.f45925d) {
                        long j2 = c11184gv1.f45927f;
                        if (j2 == C1848C.TIME_UNSET) {
                            c11184gv1.m29867a(interfaceC12520p50);
                            return 0;
                        }
                        c11184gv1.f45929h = timestampAdjuster.adjustTsTimestampGreaterThanPreviousTimestamp(c11184gv1.f45928g) - timestampAdjuster.adjustTsTimestamp(j2);
                        c11184gv1.m29867a(interfaceC12520p50);
                        return 0;
                    }
                    int min = (int) Math.min(112800, interfaceC12520p50.getLength());
                    long j3 = 0;
                    if (interfaceC12520p50.getPosition() != j3) {
                        e80.f3157a = j3;
                        return 1;
                    }
                    parsableByteArray.reset(min);
                    interfaceC12520p50.mo5272b();
                    interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), min);
                    int position = parsableByteArray.getPosition();
                    int limit = parsableByteArray.limit();
                    while (true) {
                        if (position >= limit) {
                            break;
                        }
                        if (parsableByteArray.getData()[position] == 71) {
                            long m29566g0 = C10987fk0.m29566g0(parsableByteArray, position, i6);
                            if (m29566g0 != C1848C.TIME_UNSET) {
                                j = m29566g0;
                                break;
                            }
                        }
                        position++;
                    }
                    c11184gv1.f45927f = j;
                    c11184gv1.f45925d = true;
                    return 0;
                }
                long length2 = interfaceC12520p50.getLength();
                int min2 = (int) Math.min(112800, length2);
                long j4 = length2 - min2;
                if (interfaceC12520p50.getPosition() != j4) {
                    e80.f3157a = j4;
                    return 1;
                }
                parsableByteArray.reset(min2);
                interfaceC12520p50.mo5272b();
                interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), min2);
                int position2 = parsableByteArray.getPosition();
                int limit2 = parsableByteArray.limit();
                int i7 = limit2 - 188;
                while (true) {
                    if (i7 < position2) {
                        break;
                    }
                    byte[] data = parsableByteArray.getData();
                    int i8 = -4;
                    int i9 = 0;
                    while (true) {
                        if (i8 > 4) {
                            break;
                        }
                        int i10 = (i8 * 188) + i7;
                        if (i10 < position2 || i10 >= limit2 || data[i10] != 71) {
                            i9 = 0;
                        } else {
                            i9++;
                            if (i9 == 5) {
                                long m29566g02 = C10987fk0.m29566g0(parsableByteArray, i7, i6);
                                if (m29566g02 != C1848C.TIME_UNSET) {
                                    j = m29566g02;
                                    break;
                                }
                            }
                        }
                        i8++;
                    }
                    i7--;
                }
                c11184gv1.f45928g = j;
                c11184gv1.f45926e = true;
                return 0;
            }
            if (this.f20219q) {
                i = 1;
                z = false;
                i2 = i5;
            } else {
                this.f20219q = true;
                long j5 = c11184gv1.f45929h;
                if (j5 != C1848C.TIME_UNSET) {
                    z = false;
                    i2 = i5;
                    i = 1;
                    C80 c80 = new C80(new C6505eZ(13), new C1774aj(this.f20223u, c11184gv1.f45922a, this.f20205c), j5, 1 + j5, 0L, length, 188L, 940);
                    this.f20215m = c80;
                    this.f20216n.mo4487h((C0856Mn) c80.f22217c);
                } else {
                    i = 1;
                    z = false;
                    i2 = i5;
                    this.f20216n.mo4487h(new C6649gl(j5));
                }
            }
            if (this.f20220r) {
                this.f20220r = z;
                mo89c(0L, 0L);
                if (interfaceC12520p50.getPosition() != 0) {
                    e80.f3157a = 0L;
                    return i;
                }
            }
            C80 c802 = this.f20215m;
            if (c802 != null && ((C0921Nn) c802.f22219e) != null) {
                return c802.m10922v(interfaceC12520p50, e80);
            }
            interfaceC12520p502 = interfaceC12520p50;
            r1 = z;
        } else {
            interfaceC12520p502 = interfaceC12520p50;
            r1 = 0;
            i = 1;
            i2 = i5;
        }
        ParsableByteArray parsableByteArray2 = this.f20207e;
        byte[] data2 = parsableByteArray2.getData();
        if (9400 - parsableByteArray2.getPosition() < 188) {
            int bytesLeft = parsableByteArray2.bytesLeft();
            if (bytesLeft > 0) {
                System.arraycopy(data2, parsableByteArray2.getPosition(), data2, r1, bytesLeft);
            }
            parsableByteArray2.reset(data2, bytesLeft);
        }
        while (true) {
            int bytesLeft2 = parsableByteArray2.bytesLeft();
            SparseArray sparseArray = this.f20211i;
            if (bytesLeft2 >= 188) {
                int position3 = parsableByteArray2.getPosition();
                int limit3 = parsableByteArray2.limit();
                byte[] data3 = parsableByteArray2.getData();
                int i11 = position3;
                while (i11 < limit3 && data3[i11] != 71) {
                    i11++;
                }
                parsableByteArray2.setPosition(i11);
                int i12 = i11 + 188;
                if (i12 > limit3) {
                    int i13 = (i11 - position3) + this.f20222t;
                    this.f20222t = i13;
                    i3 = i2;
                    i4 = 2;
                    if (i3 == 2 && i13 > 376) {
                        throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    i3 = i2;
                    i4 = 2;
                    this.f20222t = r1;
                }
                int limit4 = parsableByteArray2.limit();
                if (i12 > limit4) {
                    return r1;
                }
                int readInt = parsableByteArray2.readInt();
                if ((8388608 & readInt) != 0) {
                    parsableByteArray2.setPosition(i12);
                    return r1;
                }
                int i14 = (4194304 & readInt) != 0 ? 1 : r1;
                int i15 = (2096896 & readInt) >> 8;
                boolean z3 = (readInt & 32) != 0 ? true : r1;
                InterfaceC10648df2 interfaceC10648df2 = (readInt & 16) != 0 ? (InterfaceC10648df2) sparseArray.get(i15) : null;
                if (interfaceC10648df2 == null) {
                    parsableByteArray2.setPosition(i12);
                    return r1;
                }
                if (i3 != i4) {
                    int i16 = readInt & 15;
                    SparseIntArray sparseIntArray = this.f20208f;
                    int i17 = sparseIntArray.get(i15, i16 - 1);
                    sparseIntArray.put(i15, i16);
                    if (i17 == i16) {
                        parsableByteArray2.setPosition(i12);
                        return r1;
                    }
                    if (i16 != ((i17 + 1) & 15)) {
                        interfaceC10648df2.mo3321c();
                    }
                }
                if (z3) {
                    int readUnsignedByte = parsableByteArray2.readUnsignedByte();
                    i14 |= (parsableByteArray2.readUnsignedByte() & 64) != 0 ? i4 : r1;
                    parsableByteArray2.skipBytes(readUnsignedByte - 1);
                }
                boolean z4 = this.f20218p;
                if (i3 == i4 || z4 || !this.f20213k.get(i15, r1)) {
                    parsableByteArray2.setLimit(i12);
                    interfaceC10648df2.mo3319a(i14, parsableByteArray2);
                    parsableByteArray2.setLimit(limit4);
                }
                if (i3 != i4 && !z4 && this.f20218p && length != -1) {
                    this.f20220r = true;
                }
                parsableByteArray2.setPosition(i12);
                return r1;
            }
            int limit5 = parsableByteArray2.limit();
            int read = interfaceC12520p502.read(data2, limit5, 9400 - limit5);
            if (read == -1) {
                int i18 = r1;
                while (i18 < sparseArray.size()) {
                    InterfaceC10648df2 interfaceC10648df22 = (InterfaceC10648df2) sparseArray.valueAt(i18);
                    if (interfaceC10648df22 instanceof C9059Hn1) {
                        C9059Hn1 c9059Hn1 = (C9059Hn1) interfaceC10648df22;
                        if (c9059Hn1.f5980c == 3 && c9059Hn1.f5987j == -1 && (!z2 || !(c9059Hn1.f5978a instanceof C10020Zi0))) {
                            c9059Hn1.mo3319a(i, new ParsableByteArray());
                        }
                    }
                    i18++;
                    i = 1;
                }
                return -1;
            }
            parsableByteArray2.setLimit(limit5 + read);
            i = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        r2 = r2 + 1;
     */
    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo88b(p000.InterfaceC12520p50 r7) {
        /*
            r6 = this;
            androidx.media3.common.util.ParsableByteArray r0 = r6.f20207e
            byte[] r0 = r0.getData()
            iO r7 = (p000.C6756iO) r7
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r7.mo5271a(r0, r1, r2, r1)
            r2 = r1
        Lf:
            r3 = 188(0xbc, float:2.63E-43)
            if (r2 >= r3) goto L2b
            r3 = r1
        L14:
            r4 = 5
            if (r3 >= r4) goto L26
            int r4 = r3 * 188
            int r4 = r4 + r2
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L23
            int r2 = r2 + 1
            goto Lf
        L23:
            int r3 = r3 + 1
            goto L14
        L26:
            r7.mo5279i(r2)
            r7 = 1
            return r7
        L2b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10158af2.mo88b(p50):boolean");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        C80 c80;
        Assertions.checkState(this.f20203a != 2);
        List list = this.f20206d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            TimestampAdjuster timestampAdjuster = (TimestampAdjuster) list.get(i);
            boolean z = timestampAdjuster.getTimestampOffsetUs() == C1848C.TIME_UNSET;
            if (!z) {
                long firstSampleTimestampUs = timestampAdjuster.getFirstSampleTimestampUs();
                z = (firstSampleTimestampUs == C1848C.TIME_UNSET || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j2) ? false : true;
            }
            if (z) {
                timestampAdjuster.reset(j2);
            }
        }
        if (j2 != 0 && (c80 = this.f20215m) != null) {
            c80.m10898C(j2);
        }
        this.f20207e.reset(0);
        this.f20208f.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f20211i;
            if (i2 >= sparseArray.size()) {
                this.f20222t = 0;
                return;
            } else {
                ((InterfaceC10648df2) sparseArray.valueAt(i2)).mo3321c();
                i2++;
            }
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        if ((this.f20204b & 1) == 0) {
            interfaceC12846r50 = new Z22(interfaceC12846r50, this.f20210h);
        }
        this.f20216n = interfaceC12846r50;
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}

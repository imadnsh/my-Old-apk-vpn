package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: vY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13565vY1 extends EU1 {

    /* renamed from: a */
    public final ParsableByteArray f59109a = new ParsableByteArray();

    /* renamed from: b */
    public final ParsableBitArray f59110b = new ParsableBitArray();

    /* renamed from: c */
    public TimestampAdjuster f59111c;

    @Override // p000.EU1
    /* renamed from: b */
    public final Metadata mo878b(C11199h01 c11199h01, ByteBuffer byteBuffer) {
        int i;
        Metadata.Entry c14053yY1;
        int i2;
        long j;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        long j3;
        boolean z4;
        long j4;
        long j5;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i6;
        int i7;
        int i8;
        char c;
        long j6;
        boolean z9;
        TimestampAdjuster timestampAdjuster = this.f59111c;
        if (timestampAdjuster == null || c11199h01.f45986j != timestampAdjuster.getTimestampOffsetUs()) {
            TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(c11199h01.f7067g);
            this.f59111c = timestampAdjuster2;
            timestampAdjuster2.adjustSampleTimestamp(c11199h01.f7067g - c11199h01.f45986j);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        ParsableByteArray parsableByteArray = this.f59109a;
        parsableByteArray.reset(array, limit);
        ParsableBitArray parsableBitArray = this.f59110b;
        parsableBitArray.reset(array, limit);
        parsableBitArray.skipBits(39);
        boolean z10 = true;
        long readBits = (parsableBitArray.readBits(1) << 32) | parsableBitArray.readBits(32);
        parsableBitArray.skipBits(20);
        int readBits2 = parsableBitArray.readBits(12);
        int readBits3 = parsableBitArray.readBits(8);
        parsableByteArray.skipBytes(14);
        if (readBits3 == 0) {
            i = 0;
            c14053yY1 = new C14053yY1();
        } else if (readBits3 != 255) {
            long j7 = C1848C.TIME_UNSET;
            if (readBits3 == 4) {
                int readUnsignedByte = parsableByteArray.readUnsignedByte();
                ArrayList arrayList = new ArrayList(readUnsignedByte);
                int i9 = 0;
                while (i9 < readUnsignedByte) {
                    long readUnsignedInt = parsableByteArray.readUnsignedInt();
                    boolean z11 = (parsableByteArray.readUnsignedByte() & 128) != 0 ? z10 : false;
                    ArrayList arrayList2 = new ArrayList();
                    if (z11) {
                        i2 = readUnsignedByte;
                        j = -9223372036854775807L;
                        j2 = -9223372036854775807L;
                        z = false;
                        z2 = false;
                        z3 = false;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                        boolean z12 = (readUnsignedByte2 & 128) != 0 ? z10 : false;
                        boolean z13 = (readUnsignedByte2 & 64) != 0 ? z10 : false;
                        boolean z14 = (readUnsignedByte2 & 32) != 0 ? z10 : false;
                        long readUnsignedInt2 = z13 ? parsableByteArray.readUnsignedInt() : -9223372036854775807L;
                        if (!z13) {
                            int readUnsignedByte3 = parsableByteArray.readUnsignedByte();
                            ArrayList arrayList3 = new ArrayList(readUnsignedByte3);
                            int i10 = 0;
                            while (i10 < readUnsignedByte3) {
                                arrayList3.add(new C14215zY1(parsableByteArray.readUnsignedByte(), parsableByteArray.readUnsignedInt()));
                                i10++;
                                readUnsignedByte = readUnsignedByte;
                            }
                            arrayList2 = arrayList3;
                        }
                        i2 = readUnsignedByte;
                        if (z14) {
                            long readUnsignedByte4 = parsableByteArray.readUnsignedByte();
                            z4 = (readUnsignedByte4 & 128) != 0;
                            j3 = ((((readUnsignedByte4 & 1) << 32) | parsableByteArray.readUnsignedInt()) * 1000) / 90;
                        } else {
                            j3 = -9223372036854775807L;
                            z4 = false;
                        }
                        j2 = j3;
                        z3 = z4;
                        i3 = parsableByteArray.readUnsignedShort();
                        z = z12;
                        z2 = z13;
                        j = readUnsignedInt2;
                        i4 = parsableByteArray.readUnsignedByte();
                        i5 = parsableByteArray.readUnsignedByte();
                    }
                    arrayList.add(new AY1(readUnsignedInt, z11, z, z2, arrayList2, j, z3, j2, i3, i4, i5));
                    i9++;
                    readUnsignedByte = i2;
                    z10 = true;
                }
                c14053yY1 = new BY1(arrayList);
            } else if (readBits3 == 5) {
                TimestampAdjuster timestampAdjuster3 = this.f59111c;
                long readUnsignedInt3 = parsableByteArray.readUnsignedInt();
                boolean z15 = (parsableByteArray.readUnsignedByte() & 128) != 0;
                List list = Collections.EMPTY_LIST;
                if (z15) {
                    j4 = -9223372036854775807L;
                    j5 = -9223372036854775807L;
                    z5 = false;
                    z6 = false;
                    z7 = false;
                    z8 = false;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                } else {
                    int readUnsignedByte5 = parsableByteArray.readUnsignedByte();
                    boolean z16 = (readUnsignedByte5 & 128) != 0;
                    boolean z17 = (readUnsignedByte5 & 64) != 0;
                    boolean z18 = (readUnsignedByte5 & 32) != 0;
                    boolean z19 = (readUnsignedByte5 & 16) != 0;
                    long m693a = (!z17 || z19) ? -9223372036854775807L : C8711Bb2.m693a(readBits, parsableByteArray);
                    if (z17) {
                        c = ' ';
                        j6 = 90;
                    } else {
                        int readUnsignedByte6 = parsableByteArray.readUnsignedByte();
                        c = ' ';
                        ArrayList arrayList4 = new ArrayList(readUnsignedByte6);
                        j6 = 90;
                        for (int i11 = 0; i11 < readUnsignedByte6; i11++) {
                            int readUnsignedByte7 = parsableByteArray.readUnsignedByte();
                            long m693a2 = !z19 ? C8711Bb2.m693a(readBits, parsableByteArray) : -9223372036854775807L;
                            arrayList4.add(new C13728wY1(readUnsignedByte7, m693a2, timestampAdjuster3.adjustTsTimestamp(m693a2)));
                        }
                        list = arrayList4;
                    }
                    if (z18) {
                        long readUnsignedByte8 = parsableByteArray.readUnsignedByte();
                        z9 = (readUnsignedByte8 & 128) != 0;
                        j7 = ((((readUnsignedByte8 & 1) << c) | parsableByteArray.readUnsignedInt()) * 1000) / j6;
                    } else {
                        z9 = false;
                    }
                    int readUnsignedShort = parsableByteArray.readUnsignedShort();
                    int readUnsignedByte9 = parsableByteArray.readUnsignedByte();
                    z8 = z9;
                    i8 = parsableByteArray.readUnsignedByte();
                    z7 = z19;
                    i6 = readUnsignedShort;
                    i7 = readUnsignedByte9;
                    j5 = j7;
                    j4 = m693a;
                    z5 = z16;
                    z6 = z17;
                }
                c14053yY1 = new C13891xY1(readUnsignedInt3, z15, z5, z6, z7, j4, timestampAdjuster3.adjustTsTimestamp(j4), list, z8, j5, i6, i7, i8);
            } else if (readBits3 != 6) {
                c14053yY1 = null;
            } else {
                TimestampAdjuster timestampAdjuster4 = this.f59111c;
                long m693a3 = C8711Bb2.m693a(readBits, parsableByteArray);
                c14053yY1 = new C8711Bb2(m693a3, timestampAdjuster4.adjustTsTimestamp(m693a3));
            }
            i = 0;
        } else {
            long readUnsignedInt4 = parsableByteArray.readUnsignedInt();
            int i12 = readBits2 - 4;
            byte[] bArr = new byte[i12];
            i = 0;
            parsableByteArray.readBytes(bArr, 0, i12);
            c14053yY1 = new C11664js1(readUnsignedInt4, readBits, bArr);
        }
        if (c14053yY1 == null) {
            return new Metadata(new Metadata.Entry[i]);
        }
        Metadata.Entry[] entryArr = new Metadata.Entry[1];
        entryArr[i] = c14053yY1;
        return new Metadata(entryArr);
    }
}

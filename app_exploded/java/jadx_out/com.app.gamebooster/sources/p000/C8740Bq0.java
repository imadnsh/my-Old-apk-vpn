package p000;

import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: Bq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8740Bq0 extends EU1 {

    /* renamed from: b */
    public static final C0496HT f1313b = new C0496HT(25);

    /* renamed from: a */
    public final InterfaceC14266zq0 f1314a;

    public C8740Bq0(InterfaceC14266zq0 interfaceC14266zq0) {
        this.f1314a = interfaceC14266zq0;
    }

    /* renamed from: d */
    public static C0441Ge m857d(ParsableByteArray parsableByteArray, int i, int i2) {
        int m875v;
        String concat;
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        Charset m872s = m872s(readUnsignedByte);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        parsableByteArray.readBytes(bArr, 0, i3);
        if (i2 == 2) {
            concat = "image/" + AbstractC13019s81.m34111n0(new String(bArr, 0, 3, AbstractC6661gw.f45931b));
            if ("image/jpg".equals(concat)) {
                concat = MimeTypes.IMAGE_JPEG;
            }
            m875v = 2;
        } else {
            m875v = m875v(0, bArr);
            String m34111n0 = AbstractC13019s81.m34111n0(new String(bArr, 0, m875v, AbstractC6661gw.f45931b));
            concat = m34111n0.indexOf(47) == -1 ? "image/".concat(m34111n0) : m34111n0;
        }
        int i4 = bArr[m875v + 1] & 255;
        int i5 = m875v + 2;
        int m874u = m874u(i5, bArr, readUnsignedByte);
        String str = new String(bArr, i5, m874u - i5, m872s);
        int m871r = m871r(readUnsignedByte) + m874u;
        return new C0441Ge(concat, str, i4, i3 <= m871r ? Util.EMPTY_BYTE_ARRAY : Arrays.copyOfRange(bArr, m871r, i3));
    }

    /* renamed from: e */
    public static C1196Rv m858e(ParsableByteArray parsableByteArray, int i, int i2, boolean z, int i3, InterfaceC14266zq0 interfaceC14266zq0) {
        int position = parsableByteArray.getPosition();
        int m875v = m875v(position, parsableByteArray.getData());
        String str = new String(parsableByteArray.getData(), position, m875v - position, AbstractC6661gw.f45931b);
        parsableByteArray.setPosition(m875v + 1);
        int readInt = parsableByteArray.readInt();
        int readInt2 = parsableByteArray.readInt();
        long readUnsignedInt = parsableByteArray.readUnsignedInt();
        if (readUnsignedInt == 4294967295L) {
            readUnsignedInt = -1;
        }
        long readUnsignedInt2 = parsableByteArray.readUnsignedInt();
        long j = readUnsignedInt2 == 4294967295L ? -1L : readUnsignedInt2;
        ArrayList arrayList = new ArrayList();
        int i4 = position + i;
        while (parsableByteArray.getPosition() < i4) {
            AbstractC8794Cq0 m861h = m861h(i2, parsableByteArray, z, i3, interfaceC14266zq0);
            if (m861h != null) {
                arrayList.add(m861h);
            }
        }
        return new C1196Rv(str, readInt, readInt2, readUnsignedInt, j, (AbstractC8794Cq0[]) arrayList.toArray(new AbstractC8794Cq0[0]));
    }

    /* renamed from: f */
    public static C1259Sv m859f(ParsableByteArray parsableByteArray, int i, int i2, boolean z, int i3, InterfaceC14266zq0 interfaceC14266zq0) {
        int position = parsableByteArray.getPosition();
        int m875v = m875v(position, parsableByteArray.getData());
        String str = new String(parsableByteArray.getData(), position, m875v - position, AbstractC6661gw.f45931b);
        parsableByteArray.setPosition(m875v + 1);
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        boolean z2 = (readUnsignedByte & 2) != 0;
        boolean z3 = (readUnsignedByte & 1) != 0;
        int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
        String[] strArr = new String[readUnsignedByte2];
        for (int i4 = 0; i4 < readUnsignedByte2; i4++) {
            int position2 = parsableByteArray.getPosition();
            int m875v2 = m875v(position2, parsableByteArray.getData());
            strArr[i4] = new String(parsableByteArray.getData(), position2, m875v2 - position2, AbstractC6661gw.f45931b);
            parsableByteArray.setPosition(m875v2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = position + i;
        while (parsableByteArray.getPosition() < i5) {
            AbstractC8794Cq0 m861h = m861h(i2, parsableByteArray, z, i3, interfaceC14266zq0);
            if (m861h != null) {
                arrayList.add(m861h);
            }
        }
        return new C1259Sv(str, z2, z3, strArr, (AbstractC8794Cq0[]) arrayList.toArray(new AbstractC8794Cq0[0]));
    }

    /* renamed from: g */
    public static C0012AA m860g(int i, ParsableByteArray parsableByteArray) {
        if (i < 4) {
            return null;
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        Charset m872s = m872s(readUnsignedByte);
        byte[] bArr = new byte[3];
        parsableByteArray.readBytes(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        parsableByteArray.readBytes(bArr2, 0, i2);
        int m874u = m874u(0, bArr2, readUnsignedByte);
        String str2 = new String(bArr2, 0, m874u, m872s);
        int m871r = m871r(readUnsignedByte) + m874u;
        return new C0012AA(str, str2, m865l(bArr2, m871r, m874u(m871r, bArr2, readUnsignedByte), m872s));
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x01ba, code lost:
    
        if (r5 == 67) goto L142;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0259  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [Cq0] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [androidx.media3.common.util.ParsableByteArray] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.AbstractC8794Cq0 m861h(int r19, androidx.media3.common.util.ParsableByteArray r20, boolean r21, int r22, p000.InterfaceC14266zq0 r23) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8740Bq0.m861h(int, androidx.media3.common.util.ParsableByteArray, boolean, int, zq0):Cq0");
    }

    /* renamed from: i */
    public static C11138gg0 m862i(int i, ParsableByteArray parsableByteArray) {
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        Charset m872s = m872s(readUnsignedByte);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.readBytes(bArr, 0, i2);
        int m875v = m875v(0, bArr);
        String normalizeMimeType = MimeTypes.normalizeMimeType(new String(bArr, 0, m875v, AbstractC6661gw.f45931b));
        int i3 = m875v + 1;
        int m874u = m874u(i3, bArr, readUnsignedByte);
        String m865l = m865l(bArr, i3, m874u, m872s);
        int m871r = m871r(readUnsignedByte) + m874u;
        int m874u2 = m874u(m871r, bArr, readUnsignedByte);
        String m865l2 = m865l(bArr, m871r, m874u2, m872s);
        int m871r2 = m871r(readUnsignedByte) + m874u2;
        return new C11138gg0(normalizeMimeType, m865l, m865l2, i2 <= m871r2 ? Util.EMPTY_BYTE_ARRAY : Arrays.copyOfRange(bArr, m871r2, i2));
    }

    /* renamed from: j */
    public static E01 m863j(int i, ParsableByteArray parsableByteArray) {
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int readUnsignedInt24 = parsableByteArray.readUnsignedInt24();
        int readUnsignedInt242 = parsableByteArray.readUnsignedInt24();
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.reset(parsableByteArray);
        int i2 = ((i - 10) * 8) / (readUnsignedByte + readUnsignedByte2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int readBits = parsableBitArray.readBits(readUnsignedByte);
            int readBits2 = parsableBitArray.readBits(readUnsignedByte2);
            iArr[i3] = readBits;
            iArr2[i3] = readBits2;
        }
        return new E01(readUnsignedShort, readUnsignedInt24, readUnsignedInt242, iArr, iArr2);
    }

    /* renamed from: k */
    public static C11012fs1 m864k(int i, ParsableByteArray parsableByteArray) {
        byte[] bArr = new byte[i];
        parsableByteArray.readBytes(bArr, 0, i);
        int m875v = m875v(0, bArr);
        String str = new String(bArr, 0, m875v, AbstractC6661gw.f45931b);
        int i2 = m875v + 1;
        return new C11012fs1(str, i <= i2 ? Util.EMPTY_BYTE_ARRAY : Arrays.copyOfRange(bArr, i2, i));
    }

    /* renamed from: l */
    public static String m865l(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    /* renamed from: m */
    public static G82 m866m(int i, ParsableByteArray parsableByteArray, String str) {
        if (i < 1) {
            return null;
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.readBytes(bArr, 0, i2);
        return new G82(str, null, m867n(readUnsignedByte, bArr, 0));
    }

    /* renamed from: n */
    public static C11081gG1 m867n(int i, byte[] bArr, int i2) {
        if (i2 >= bArr.length) {
            return AbstractC12315ns0.m32846u("");
        }
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        int m874u = m874u(i2, bArr, i);
        while (i2 < m874u) {
            m32841n.m29208a(new String(bArr, i2, m874u - i2, m872s(i)));
            i2 = m871r(i) + m874u;
            m874u = m874u(i2, bArr, i);
        }
        C11081gG1 m31341g = m32841n.m31341g();
        return m31341g.isEmpty() ? AbstractC12315ns0.m32846u("") : m31341g;
    }

    /* renamed from: o */
    public static G82 m868o(int i, ParsableByteArray parsableByteArray) {
        if (i < 1) {
            return null;
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.readBytes(bArr, 0, i2);
        int m874u = m874u(0, bArr, readUnsignedByte);
        return new G82("TXXX", new String(bArr, 0, m874u, m872s(readUnsignedByte)), m867n(readUnsignedByte, bArr, m871r(readUnsignedByte) + m874u));
    }

    /* renamed from: p */
    public static Ek2 m869p(int i, ParsableByteArray parsableByteArray, String str) {
        byte[] bArr = new byte[i];
        parsableByteArray.readBytes(bArr, 0, i);
        return new Ek2(str, null, new String(bArr, 0, m875v(0, bArr), AbstractC6661gw.f45931b));
    }

    /* renamed from: q */
    public static Ek2 m870q(int i, ParsableByteArray parsableByteArray) {
        if (i < 1) {
            return null;
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.readBytes(bArr, 0, i2);
        int m874u = m874u(0, bArr, readUnsignedByte);
        String str = new String(bArr, 0, m874u, m872s(readUnsignedByte));
        int m871r = m871r(readUnsignedByte) + m874u;
        return new Ek2("WXXX", str, m865l(bArr, m871r, m875v(m871r, bArr), AbstractC6661gw.f45931b));
    }

    /* renamed from: r */
    public static int m871r(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* renamed from: s */
    public static Charset m872s(int i) {
        return i != 1 ? i != 2 ? i != 3 ? AbstractC6661gw.f45931b : AbstractC6661gw.f45932c : AbstractC6661gw.f45933d : AbstractC6661gw.f45935f;
    }

    /* renamed from: t */
    public static String m873t(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: u */
    public static int m874u(int i, byte[] bArr, int i2) {
        int m875v = m875v(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return m875v;
        }
        while (m875v < bArr.length - 1) {
            if ((m875v - i) % 2 == 0 && bArr[m875v + 1] == 0) {
                return m875v;
            }
            m875v = m875v(m875v + 1, bArr);
        }
        return bArr.length;
    }

    /* renamed from: v */
    public static int m875v(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* renamed from: w */
    public static int m876w(int i, ParsableByteArray parsableByteArray) {
        byte[] data = parsableByteArray.getData();
        int position = parsableByteArray.getPosition();
        int i2 = position;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= position + i) {
                return i;
            }
            if ((data[i2] & 255) == 255 && data[i3] == 0) {
                System.arraycopy(data, i2 + 2, data, i3, (i - (i2 - position)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        if ((r10 & 1) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0089, code lost:
    
        if ((r10 & 128) != 0) goto L45;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m877x(androidx.media3.common.util.ParsableByteArray r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.getPosition()
        L8:
            int r3 = r1.bytesLeft()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r1.readInt()     // Catch: java.lang.Throwable -> L22
            long r8 = r1.readUnsignedInt()     // Catch: java.lang.Throwable -> L22
            int r10 = r1.readUnsignedShort()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb2
        L25:
            int r7 = r1.readUnsignedInt24()     // Catch: java.lang.Throwable -> L22
            int r8 = r1.readUnsignedInt24()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = r6
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.setPosition(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4e
            r1.setPosition(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7e
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = r4
            goto L77
        L76:
            r3 = r6
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L7c
            goto L8e
        L7c:
            r4 = r6
            goto L8e
        L7e:
            if (r0 != r3) goto L8c
            r3 = r10 & 32
            if (r3 == 0) goto L86
            r3 = r4
            goto L87
        L86:
            r3 = r6
        L87:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L7c
            goto L8e
        L8c:
            r3 = r6
            r4 = r3
        L8e:
            if (r4 == 0) goto L92
            int r3 = r3 + 4
        L92:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L9b
            r1.setPosition(r2)
            return r6
        L9b:
            int r3 = r1.bytesLeft()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La8
            r1.setPosition(r2)
            return r6
        La8:
            int r3 = (int) r8
            r1.skipBytes(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lae:
            r1.setPosition(r2)
            return r4
        Lb2:
            r1.setPosition(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8740Bq0.m877x(androidx.media3.common.util.ParsableByteArray, int, int, boolean):boolean");
    }

    @Override // p000.EU1
    /* renamed from: b */
    public final Metadata mo878b(C11199h01 c11199h01, ByteBuffer byteBuffer) {
        return m879c(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.media3.common.Metadata m879c(int r13, byte[] r14) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8740Bq0.m879c(int, byte[]):androidx.media3.common.Metadata");
    }
}

package p000;

import android.util.Log;
import com.adjust.sdk.Constants;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* renamed from: FO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0353FO implements InterfaceC11334hr0 {

    /* renamed from: a */
    public static final byte[] f4194a = "Exif\u0000\u0000".getBytes(Charset.forName(Constants.ENCODING));

    /* renamed from: b */
    public static final byte[] f4195b = "MPF".getBytes(Charset.forName(Constants.ENCODING));

    /* renamed from: c */
    public static final int[] f4196c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: g */
    public static int m2259g(InterfaceC0288EO interfaceC0288EO, C13210tK0 c13210tK0) {
        try {
            int mo1877i = interfaceC0288EO.mo1877i();
            if ((mo1877i & 65496) == 65496 || mo1877i == 19789 || mo1877i == 18761) {
                int m2263k = m2263k(interfaceC0288EO, 225);
                if (m2263k != -1) {
                    byte[] bArr = (byte[]) c13210tK0.m34631f(byte[].class, m2263k);
                    try {
                        return m2264l(interfaceC0288EO, bArr, m2263k);
                    } finally {
                        c13210tK0.m34636k(bArr);
                    }
                }
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                    return -1;
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + mo1877i);
                return -1;
            }
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
        }
        return -1;
    }

    /* renamed from: h */
    public static ImageHeaderParser$ImageType m2260h(InterfaceC0288EO interfaceC0288EO) {
        try {
            int mo1877i = interfaceC0288EO.mo1877i();
            if (mo1877i == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int mo1876I = (mo1877i << 8) | interfaceC0288EO.mo1876I();
            if (mo1876I == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int mo1876I2 = (mo1876I << 8) | interfaceC0288EO.mo1876I();
            if (mo1876I2 == -1991225785) {
                interfaceC0288EO.skip(21L);
                try {
                    return interfaceC0288EO.mo1876I() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (mo1876I2 == 1380533830) {
                interfaceC0288EO.skip(4L);
                if (((interfaceC0288EO.mo1877i() << 16) | interfaceC0288EO.mo1877i()) != 1464156752) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int mo1877i2 = (interfaceC0288EO.mo1877i() << 16) | interfaceC0288EO.mo1877i();
                if ((mo1877i2 & (-256)) != 1448097792) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int i = mo1877i2 & 255;
                if (i == 88) {
                    interfaceC0288EO.skip(4L);
                    short mo1876I3 = interfaceC0288EO.mo1876I();
                    return (mo1876I3 & 2) != 0 ? ImageHeaderParser$ImageType.ANIMATED_WEBP : (mo1876I3 & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
                }
                if (i != 76) {
                    return ImageHeaderParser$ImageType.WEBP;
                }
                interfaceC0288EO.skip(4L);
                return (interfaceC0288EO.mo1876I() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (((interfaceC0288EO.mo1877i() << 16) | interfaceC0288EO.mo1877i()) != 1718909296) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int mo1877i3 = (interfaceC0288EO.mo1877i() << 16) | interfaceC0288EO.mo1877i();
            if (mo1877i3 == 1635150195) {
                return ImageHeaderParser$ImageType.ANIMATED_AVIF;
            }
            int i2 = 0;
            boolean z = mo1877i3 == 1635150182;
            interfaceC0288EO.skip(4L);
            int i3 = mo1876I2 - 16;
            if (i3 % 4 == 0) {
                while (i2 < 5 && i3 > 0) {
                    int mo1877i4 = (interfaceC0288EO.mo1877i() << 16) | interfaceC0288EO.mo1877i();
                    if (mo1877i4 == 1635150195) {
                        return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                    }
                    if (mo1877i4 == 1635150182) {
                        z = true;
                    }
                    i2++;
                    i3 -= 4;
                }
            }
            return z ? ImageHeaderParser$ImageType.AVIF : ImageHeaderParser$ImageType.UNKNOWN;
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    /* renamed from: i */
    public static boolean m2261i(InterfaceC0288EO interfaceC0288EO, C13210tK0 c13210tK0) {
        boolean m2262j;
        if (m2260h(interfaceC0288EO) == ImageHeaderParser$ImageType.JPEG) {
            int m2263k = m2263k(interfaceC0288EO, 226);
            while (m2263k > 0) {
                byte[] bArr = (byte[]) c13210tK0.m34631f(byte[].class, m2263k);
                try {
                    int mo1878v = interfaceC0288EO.mo1878v(m2263k, bArr);
                    if (mo1878v != m2263k) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Unable to read APP2 segment data, length: " + m2263k + ", actually read: " + mo1878v);
                        }
                        m2262j = false;
                    } else {
                        m2262j = m2262j(bArr, m2263k, f4195b);
                    }
                    if (m2262j) {
                        c13210tK0.m34636k(bArr);
                        return true;
                    }
                    c13210tK0.m34636k(bArr);
                    m2263k = m2263k(interfaceC0288EO, 226);
                } catch (Throwable th) {
                    c13210tK0.m34636k(bArr);
                    throw th;
                }
            }
            if (Log.isLoggable("DfltImageHeaderParser", 2)) {
                Log.v("DfltImageHeaderParser", "hasMpf: Failed to parse APP2 segment length, or no APP2 segment with MPF metadata not found");
            }
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m2262j(byte[] bArr, int i, byte[] bArr2) {
        boolean z = (bArr == null || bArr2 == null || i <= bArr2.length) ? false : true;
        if (z) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0079, code lost:
    
        return -1;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m2263k(p000.InterfaceC0288EO r9, int r10) {
        /*
        L0:
            short r0 = r9.mo1876I()
            r1 = 255(0xff, float:3.57E-43)
            r2 = 3
            r3 = -1
            java.lang.String r4 = "DfltImageHeaderParser"
            if (r0 == r1) goto L24
            boolean r9 = android.util.Log.isLoggable(r4, r2)
            if (r9 == 0) goto L79
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Unknown segmentId="
            r9.<init>(r10)
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r4, r9)
            return r3
        L24:
            short r0 = r9.mo1876I()
            r1 = 218(0xda, float:3.05E-43)
            if (r0 != r1) goto L2d
            goto L79
        L2d:
            r1 = 217(0xd9, float:3.04E-43)
            if (r0 != r1) goto L4e
            boolean r9 = android.util.Log.isLoggable(r4, r2)
            if (r9 == 0) goto L79
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Found MARKER_EOI in "
            r9.<init>(r0)
            r9.append(r10)
            java.lang.String r10 = " segment"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r4, r9)
            return r3
        L4e:
            int r1 = r9.mo1877i()
            int r1 = r1 + (-2)
            if (r0 == r10) goto L7a
            long r5 = (long) r1
            long r7 = r9.skip(r5)
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 == 0) goto L0
            boolean r9 = android.util.Log.isLoggable(r4, r2)
            if (r9 == 0) goto L79
            java.lang.String r9 = ", wanted to skip: "
            java.lang.String r10 = ", but actually skipped: "
            java.lang.String r2 = "Unable to skip enough data, type: "
            java.lang.StringBuilder r9 = p000.GD0.m2533o(r0, r2, r1, r9, r10)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r4, r9)
        L79:
            return r3
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0353FO.m2263k(EO, int):int");
    }

    /* renamed from: l */
    public static int m2264l(InterfaceC0288EO interfaceC0288EO, byte[] bArr, int i) {
        ByteOrder byteOrder;
        int mo1878v = interfaceC0288EO.mo1878v(i, bArr);
        if (mo1878v != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + mo1878v);
                return -1;
            }
        } else if (m2262j(bArr, i, f4194a)) {
            ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
            short s = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
            if (s == 18761) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            } else if (s != 19789) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) s));
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.BIG_ENDIAN;
            }
            byteBuffer.order(byteOrder);
            int i2 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
            int i3 = i2 + 6;
            short s2 = byteBuffer.remaining() - i3 >= 2 ? byteBuffer.getShort(i3) : (short) -1;
            for (int i4 = 0; i4 < s2; i4++) {
                int i5 = (i4 * 12) + i2 + 8;
                short s3 = byteBuffer.remaining() - i5 >= 2 ? byteBuffer.getShort(i5) : (short) -1;
                if (s3 == 274) {
                    int i6 = i5 + 2;
                    short s4 = byteBuffer.remaining() - i6 >= 2 ? byteBuffer.getShort(i6) : (short) -1;
                    if (s4 >= 1 && s4 <= 12) {
                        int i7 = i5 + 4;
                        int i8 = byteBuffer.remaining() - i7 >= 4 ? byteBuffer.getInt(i7) : -1;
                        if (i8 >= 0) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                StringBuilder m2533o = GD0.m2533o(i4, "Got tagIndex=", s3, " tagType=", " formatCode=");
                                m2533o.append((int) s4);
                                m2533o.append(" componentCount=");
                                m2533o.append(i8);
                                Log.d("DfltImageHeaderParser", m2533o.toString());
                            }
                            int i9 = i8 + f4196c[s4];
                            if (i9 <= 4) {
                                int i10 = i5 + 8;
                                if (i10 >= 0 && i10 <= byteBuffer.remaining()) {
                                    if (i9 >= 0 && i9 + i10 <= byteBuffer.remaining()) {
                                        if (byteBuffer.remaining() - i10 >= 2) {
                                            return byteBuffer.getShort(i10);
                                        }
                                        return -1;
                                    }
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) s3));
                                    }
                                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i10 + " tagType=" + ((int) s3));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) s4));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Negative tiff component count");
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) s4));
                    }
                }
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
        }
        return -1;
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: a */
    public final int mo2265a(InputStream inputStream, C13210tK0 c13210tK0) {
        C13132sr2 c13132sr2 = new C13132sr2(inputStream, 13);
        H02.m2941p(c13210tK0, "Argument must not be null");
        return m2259g(c13132sr2, c13210tK0);
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: b */
    public final boolean mo2266b(InputStream inputStream, C13210tK0 c13210tK0) {
        H02.m2941p(inputStream, "Argument must not be null");
        C13132sr2 c13132sr2 = new C13132sr2(inputStream, 13);
        H02.m2941p(c13210tK0, "Argument must not be null");
        return m2261i(c13132sr2, c13210tK0);
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: c */
    public final ImageHeaderParser$ImageType mo2267c(ByteBuffer byteBuffer) {
        H02.m2941p(byteBuffer, "Argument must not be null");
        return m2260h(new C13893xZ1(byteBuffer));
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: d */
    public final ImageHeaderParser$ImageType mo2268d(InputStream inputStream) {
        return m2260h(new C13132sr2(inputStream, 13));
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: e */
    public final boolean mo2269e(ByteBuffer byteBuffer, C13210tK0 c13210tK0) {
        C13893xZ1 c13893xZ1 = new C13893xZ1(byteBuffer);
        H02.m2941p(c13210tK0, "Argument must not be null");
        return m2261i(c13893xZ1, c13210tK0);
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: f */
    public final int mo2270f(ByteBuffer byteBuffer, C13210tK0 c13210tK0) {
        C13893xZ1 c13893xZ1 = new C13893xZ1(byteBuffer);
        H02.m2941p(c13210tK0, "Argument must not be null");
        return m2259g(c13893xZ1, c13210tK0);
    }
}

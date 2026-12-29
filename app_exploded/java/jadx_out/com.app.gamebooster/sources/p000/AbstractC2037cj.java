package p000;

import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;

/* renamed from: cj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2037cj {

    /* renamed from: a */
    public static final byte[] f22734a = Util.getUtf8Bytes("OpusHead");

    /* renamed from: a */
    public static C1637Yi m11129a(int i, ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(i + 12);
        parsableByteArray.skipBytes(1);
        m11130b(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        if ((readUnsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((readUnsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedByte());
        }
        if ((readUnsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        m11130b(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return new C1637Yi(mimeTypeFromMp4ObjectType, null, -1L, -1L);
        }
        parsableByteArray.skipBytes(4);
        long readUnsignedInt = parsableByteArray.readUnsignedInt();
        long readUnsignedInt2 = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(1);
        int m11130b = m11130b(parsableByteArray);
        long j = readUnsignedInt2;
        byte[] bArr = new byte[m11130b];
        parsableByteArray.readBytes(bArr, 0, m11130b);
        if (j <= 0) {
            j = -1;
        }
        return new C1637Yi(mimeTypeFromMp4ObjectType, bArr, j, readUnsignedInt > 0 ? readUnsignedInt : -1L);
    }

    /* renamed from: b */
    public static int m11130b(ParsableByteArray parsableByteArray) {
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int i = readUnsignedByte & 127;
        while ((readUnsignedByte & 128) == 128) {
            readUnsignedByte = parsableByteArray.readUnsignedByte();
            i = (i << 7) | (readUnsignedByte & 127);
        }
        return i;
    }

    /* renamed from: c */
    public static C14141z21 m11131c(ParsableByteArray parsableByteArray) {
        long readLong;
        long readLong2;
        parsableByteArray.setPosition(8);
        if (AbstractC1506Wi.m7984s(parsableByteArray.readInt()) == 0) {
            readLong = parsableByteArray.readUnsignedInt();
            readLong2 = parsableByteArray.readUnsignedInt();
        } else {
            readLong = parsableByteArray.readLong();
            readLong2 = parsableByteArray.readLong();
        }
        return new C14141z21(readLong, readLong2, parsableByteArray.readUnsignedInt());
    }

    /* renamed from: d */
    public static Pair m11132d(ParsableByteArray parsableByteArray, int i, int i2) {
        Integer num;
        Rc2 rc2;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int readInt = parsableByteArray.readInt();
            AbstractC10075a61.m9205v("childAtomSize must be positive", readInt > 0);
            if (parsableByteArray.readInt() == 1936289382) {
                int i5 = position + 8;
                int i6 = 0;
                int i7 = -1;
                Integer num3 = null;
                String str = null;
                while (i5 - position < readInt) {
                    parsableByteArray.setPosition(i5);
                    int readInt2 = parsableByteArray.readInt();
                    int readInt3 = parsableByteArray.readInt();
                    if (readInt3 == 1718775137) {
                        num3 = Integer.valueOf(parsableByteArray.readInt());
                    } else if (readInt3 == 1935894637) {
                        parsableByteArray.skipBytes(4);
                        str = parsableByteArray.readString(4);
                    } else if (readInt3 == 1935894633) {
                        i7 = i5;
                        i6 = readInt2;
                    }
                    i5 += readInt2;
                }
                byte[] bArr = null;
                if (C1848C.CENC_TYPE_cenc.equals(str) || C1848C.CENC_TYPE_cbc1.equals(str) || C1848C.CENC_TYPE_cens.equals(str) || C1848C.CENC_TYPE_cbcs.equals(str)) {
                    AbstractC10075a61.m9205v("frma atom is mandatory", num3 != null);
                    AbstractC10075a61.m9205v("schi atom is mandatory", i7 != -1);
                    int i8 = i7 + 8;
                    while (true) {
                        if (i8 - i7 >= i6) {
                            num = num3;
                            rc2 = null;
                            break;
                        }
                        parsableByteArray.setPosition(i8);
                        int readInt4 = parsableByteArray.readInt();
                        if (parsableByteArray.readInt() == 1952804451) {
                            int m7984s = AbstractC1506Wi.m7984s(parsableByteArray.readInt());
                            parsableByteArray.skipBytes(1);
                            if (m7984s == 0) {
                                parsableByteArray.skipBytes(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int readUnsignedByte = parsableByteArray.readUnsignedByte();
                                i3 = readUnsignedByte & 15;
                                i4 = (readUnsignedByte & 240) >> 4;
                            }
                            if (parsableByteArray.readUnsignedByte() == 1) {
                                num2 = num3;
                                z = true;
                            } else {
                                num2 = num3;
                                z = false;
                            }
                            int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                            byte[] bArr2 = new byte[16];
                            parsableByteArray.readBytes(bArr2, 0, 16);
                            if (z && readUnsignedByte2 == 0) {
                                int readUnsignedByte3 = parsableByteArray.readUnsignedByte();
                                byte[] bArr3 = new byte[readUnsignedByte3];
                                parsableByteArray.readBytes(bArr3, 0, readUnsignedByte3);
                                bArr = bArr3;
                            }
                            num = num2;
                            rc2 = new Rc2(z, str, readUnsignedByte2, bArr2, i4, i3, bArr);
                        } else {
                            i8 += readInt4;
                        }
                    }
                    AbstractC10075a61.m9205v("tenc atom is mandatory", rc2 != null);
                    create = Pair.create(num, (Rc2) Util.castNonNull(rc2));
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            position += readInt;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:495:0x0b32  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0b49  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0c69  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0c6b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C1774aj m11133e(androidx.media3.common.util.ParsableByteArray r59, int r60, int r61, java.lang.String r62, androidx.media3.common.DrmInitData r63, boolean r64) {
        /*
            Method dump skipped, instructions count: 3941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC2037cj.m11133e(androidx.media3.common.util.ParsableByteArray, int, int, java.lang.String, androidx.media3.common.DrmInitData, boolean):aj");
    }

    /* JADX WARN: Code restructure failed: missing block: B:295:0x00e5, code lost:
    
        if (r15 == 0) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05fa A[ADDED_TO_REGION, LOOP:13: B:241:0x05fa->B:244:0x0604, LOOP_START, PHI: r17
      0x05fa: PHI (r17v16 int) = (r17v11 int), (r17v17 int) binds: [B:240:0x05f8, B:244:0x0604] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x05ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x08ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x068a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList m11134f(p000.C1373Ui r53, p000.C13909xf0 r54, long r55, androidx.media3.common.DrmInitData r57, boolean r58, boolean r59, p000.InterfaceC8824De0 r60) {
        /*
            Method dump skipped, instructions count: 2294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC2037cj.m11134f(Ui, xf0, long, androidx.media3.common.DrmInitData, boolean, boolean, De0):java.util.ArrayList");
    }
}

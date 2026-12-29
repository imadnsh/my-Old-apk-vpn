package p000;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* renamed from: Zj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10022Zj0 {

    /* renamed from: a */
    public final List f19541a;

    /* renamed from: b */
    public final int f19542b;

    /* renamed from: c */
    public final int f19543c;

    /* renamed from: d */
    public final int f19544d;

    /* renamed from: e */
    public final int f19545e;

    /* renamed from: f */
    public final int f19546f;

    /* renamed from: g */
    public final int f19547g;

    /* renamed from: h */
    public final float f19548h;

    /* renamed from: i */
    public final int f19549i;

    /* renamed from: j */
    public final String f19550j;

    public C10022Zj0(List list, int i, int i2, int i3, int i4, int i5, int i6, float f, int i7, String str) {
        this.f19541a = list;
        this.f19542b = i;
        this.f19543c = i2;
        this.f19544d = i3;
        this.f19545e = i4;
        this.f19546f = i5;
        this.f19547g = i6;
        this.f19548h = f;
        this.f19549i = i7;
        this.f19550j = str;
    }

    /* renamed from: a */
    public static C10022Zj0 m9041a(ParsableByteArray parsableByteArray) {
        boolean z;
        int i;
        try {
            parsableByteArray.skipBytes(21);
            int readUnsignedByte = parsableByteArray.readUnsignedByte() & 3;
            int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
            int position = parsableByteArray.getPosition();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                z = true;
                if (i3 >= readUnsignedByte2) {
                    break;
                }
                parsableByteArray.skipBytes(1);
                int readUnsignedShort = parsableByteArray.readUnsignedShort();
                for (int i5 = 0; i5 < readUnsignedShort; i5++) {
                    int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
                    i4 += readUnsignedShort2 + 4;
                    parsableByteArray.skipBytes(readUnsignedShort2);
                }
                i3++;
            }
            parsableByteArray.setPosition(position);
            byte[] bArr = new byte[i4];
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            float f = 1.0f;
            String str = null;
            int i12 = 0;
            int i13 = 0;
            while (i12 < readUnsignedByte2) {
                int readUnsignedByte3 = parsableByteArray.readUnsignedByte() & 63;
                int readUnsignedShort3 = parsableByteArray.readUnsignedShort();
                int i14 = i2;
                while (i14 < readUnsignedShort3) {
                    int readUnsignedShort4 = parsableByteArray.readUnsignedShort();
                    boolean z2 = z;
                    int i15 = readUnsignedByte;
                    System.arraycopy(C10987fk0.f45165h, i2, bArr, i13, 4);
                    int i16 = i13 + 4;
                    System.arraycopy(parsableByteArray.getData(), parsableByteArray.getPosition(), bArr, i16, readUnsignedShort4);
                    if (readUnsignedByte3 == 33 && i14 == 0) {
                        C11863l41 m29560d0 = C10987fk0.m29560d0(i16, bArr, i16 + readUnsignedShort4);
                        i6 = m29560d0.f51344e + 8;
                        i7 = m29560d0.f51345f + 8;
                        i8 = m29560d0.f51352m;
                        int i17 = m29560d0.f51353n;
                        int i18 = m29560d0.f51354o;
                        i = readUnsignedByte2;
                        float f2 = m29560d0.f51350k;
                        int i19 = m29560d0.f51351l;
                        str = CodecSpecificDataUtil.buildHevcCodecString(m29560d0.f51340a, m29560d0.f51341b, m29560d0.f51342c, m29560d0.f51343d, m29560d0.f51346g, m29560d0.f51347h);
                        f = f2;
                        i11 = i19;
                        i10 = i18;
                        i9 = i17;
                    } else {
                        i = readUnsignedByte2;
                    }
                    i13 = i16 + readUnsignedShort4;
                    parsableByteArray.skipBytes(readUnsignedShort4);
                    i14++;
                    z = z2;
                    readUnsignedByte = i15;
                    readUnsignedByte2 = i;
                    i2 = 0;
                }
                i12++;
                i2 = 0;
            }
            return new C10022Zj0(i4 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), readUnsignedByte + 1, i6, i7, i8, i9, i10, f, i11, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing HEVC config", e);
        }
    }
}

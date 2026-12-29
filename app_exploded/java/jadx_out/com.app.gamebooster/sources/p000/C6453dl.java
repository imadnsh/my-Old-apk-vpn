package p000;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import java.util.ArrayList;

/* renamed from: dl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6453dl {

    /* renamed from: a */
    public final ArrayList f43583a;

    /* renamed from: b */
    public final int f43584b;

    /* renamed from: c */
    public final int f43585c;

    /* renamed from: d */
    public final int f43586d;

    /* renamed from: e */
    public final int f43587e;

    /* renamed from: f */
    public final int f43588f;

    /* renamed from: g */
    public final int f43589g;

    /* renamed from: h */
    public final int f43590h;

    /* renamed from: i */
    public final int f43591i;

    /* renamed from: j */
    public final int f43592j;

    /* renamed from: k */
    public final float f43593k;

    /* renamed from: l */
    public final String f43594l;

    public C6453dl(ArrayList arrayList, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, String str) {
        this.f43583a = arrayList;
        this.f43584b = i;
        this.f43585c = i2;
        this.f43586d = i3;
        this.f43587e = i4;
        this.f43588f = i5;
        this.f43589g = i6;
        this.f43590h = i7;
        this.f43591i = i8;
        this.f43592j = i9;
        this.f43593k = f;
        this.f43594l = str;
    }

    /* renamed from: a */
    public static C6453dl m28883a(ParsableByteArray parsableByteArray) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        int i8;
        try {
            parsableByteArray.skipBytes(4);
            int readUnsignedByte = (parsableByteArray.readUnsignedByte() & 3) + 1;
            if (readUnsignedByte == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int readUnsignedByte2 = parsableByteArray.readUnsignedByte() & 31;
            for (int i9 = 0; i9 < readUnsignedByte2; i9++) {
                int readUnsignedShort = parsableByteArray.readUnsignedShort();
                int position = parsableByteArray.getPosition();
                parsableByteArray.skipBytes(readUnsignedShort);
                arrayList.add(CodecSpecificDataUtil.buildNalUnit(parsableByteArray.getData(), position, readUnsignedShort));
            }
            int readUnsignedByte3 = parsableByteArray.readUnsignedByte();
            for (int i10 = 0; i10 < readUnsignedByte3; i10++) {
                int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
                int position2 = parsableByteArray.getPosition();
                parsableByteArray.skipBytes(readUnsignedShort2);
                arrayList.add(CodecSpecificDataUtil.buildNalUnit(parsableByteArray.getData(), position2, readUnsignedShort2));
            }
            if (readUnsignedByte2 > 0) {
                C12189n41 m29562e0 = C10987fk0.m29562e0(readUnsignedByte, (byte[]) arrayList.get(0), ((byte[]) arrayList.get(0)).length);
                int i11 = m29562e0.f52915e;
                int i12 = m29562e0.f52916f;
                int i13 = m29562e0.f52918h + 8;
                int i14 = m29562e0.f52919i + 8;
                int i15 = m29562e0.f52926p;
                int i16 = m29562e0.f52927q;
                int i17 = m29562e0.f52928r;
                int i18 = m29562e0.f52929s;
                float f2 = m29562e0.f52917g;
                str = CodecSpecificDataUtil.buildAvcCodecString(m29562e0.f52911a, m29562e0.f52912b, m29562e0.f52913c);
                i5 = i17;
                i6 = i18;
                f = f2;
                i4 = i14;
                i7 = i15;
                i8 = i16;
                i = i11;
                i2 = i12;
                i3 = i13;
            } else {
                str = null;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = 16;
                f = 1.0f;
                i7 = -1;
                i8 = -1;
            }
            return new C6453dl(arrayList, readUnsignedByte, i, i2, i3, i4, i7, i8, i5, i6, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e);
        }
    }
}

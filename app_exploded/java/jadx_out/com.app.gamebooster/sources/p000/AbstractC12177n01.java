package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: n01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12177n01 {
    /* renamed from: a */
    public static C0012AA m32563a(int i, ParsableByteArray parsableByteArray) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            String readNullTerminatedString = parsableByteArray.readNullTerminatedString(readInt - 16);
            return new C0012AA(C1848C.LANGUAGE_UNDETERMINED, readNullTerminatedString, readNullTerminatedString);
        }
        Log.m10132w("MetadataUtil", "Failed to parse comment attribute: " + AbstractC1506Wi.m7983h(i));
        return null;
    }

    /* renamed from: b */
    public static C0441Ge m32564b(ParsableByteArray parsableByteArray) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() != 1684108385) {
            Log.m10132w("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int readInt2 = parsableByteArray.readInt() & 16777215;
        String str = readInt2 == 13 ? MimeTypes.IMAGE_JPEG : readInt2 == 14 ? MimeTypes.IMAGE_PNG : null;
        if (str == null) {
            GD0.m2535q(readInt2, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        parsableByteArray.skipBytes(4);
        int i = readInt - 16;
        byte[] bArr = new byte[i];
        parsableByteArray.readBytes(bArr, 0, i);
        return new C0441Ge(str, null, 3, bArr);
    }

    /* renamed from: c */
    public static G82 m32565c(int i, ParsableByteArray parsableByteArray, String str) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385 && readInt >= 22) {
            parsableByteArray.skipBytes(10);
            int readUnsignedShort = parsableByteArray.readUnsignedShort();
            if (readUnsignedShort > 0) {
                String m4805l = AbstractC9327Mm1.m4805l(readUnsignedShort, "");
                int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
                if (readUnsignedShort2 > 0) {
                    m4805l = m4805l + "/" + readUnsignedShort2;
                }
                return new G82(str, null, AbstractC12315ns0.m32846u(m4805l));
            }
        }
        Log.m10132w("MetadataUtil", "Failed to parse index/count attribute: " + AbstractC1506Wi.m7983h(i));
        return null;
    }

    /* renamed from: d */
    public static int m32566d(ParsableByteArray parsableByteArray) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            int i = readInt - 16;
            if (i == 1) {
                return parsableByteArray.readUnsignedByte();
            }
            if (i == 2) {
                return parsableByteArray.readUnsignedShort();
            }
            if (i == 3) {
                return parsableByteArray.readUnsignedInt24();
            }
            if (i == 4 && (parsableByteArray.peekUnsignedByte() & 128) == 0) {
                return parsableByteArray.readUnsignedIntToInt();
            }
        }
        Log.m10132w("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    /* renamed from: e */
    public static AbstractC8794Cq0 m32567e(int i, String str, ParsableByteArray parsableByteArray, boolean z, boolean z2) {
        int m32566d = m32566d(parsableByteArray);
        if (z2) {
            m32566d = Math.min(1, m32566d);
        }
        if (m32566d >= 0) {
            return z ? new G82(str, null, AbstractC12315ns0.m32846u(Integer.toString(m32566d))) : new C0012AA(C1848C.LANGUAGE_UNDETERMINED, str, Integer.toString(m32566d));
        }
        Log.m10132w("MetadataUtil", "Failed to parse uint8 attribute: " + AbstractC1506Wi.m7983h(i));
        return null;
    }

    /* renamed from: f */
    public static G82 m32568f(int i, ParsableByteArray parsableByteArray, String str) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            return new G82(str, null, AbstractC12315ns0.m32846u(parsableByteArray.readNullTerminatedString(readInt - 16)));
        }
        Log.m10132w("MetadataUtil", "Failed to parse text attribute: " + AbstractC1506Wi.m7983h(i));
        return null;
    }
}

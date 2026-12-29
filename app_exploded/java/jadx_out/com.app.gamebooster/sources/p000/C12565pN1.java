package p000;

import androidx.media3.common.util.ParsableByteArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* renamed from: pN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12565pN1 extends AbstractC0000A {

    /* renamed from: c */
    public long f54785c;

    /* renamed from: d */
    public long[] f54786d;

    /* renamed from: e */
    public long[] f54787e;

    /* renamed from: F0 */
    public static Serializable m33219F0(int i, ParsableByteArray parsableByteArray) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(parsableByteArray.readLong()));
        }
        if (i == 1) {
            return Boolean.valueOf(parsableByteArray.readUnsignedByte() == 1);
        }
        if (i == 2) {
            return m33221H0(parsableByteArray);
        }
        if (i != 3) {
            if (i == 8) {
                return m33220G0(parsableByteArray);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(parsableByteArray.readLong()));
                parsableByteArray.skipBytes(2);
                return date;
            }
            int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            ArrayList arrayList = new ArrayList(readUnsignedIntToInt);
            for (int i2 = 0; i2 < readUnsignedIntToInt; i2++) {
                Serializable m33219F0 = m33219F0(parsableByteArray.readUnsignedByte(), parsableByteArray);
                if (m33219F0 != null) {
                    arrayList.add(m33219F0);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String m33221H0 = m33221H0(parsableByteArray);
            int readUnsignedByte = parsableByteArray.readUnsignedByte();
            if (readUnsignedByte == 9) {
                return hashMap;
            }
            Serializable m33219F02 = m33219F0(readUnsignedByte, parsableByteArray);
            if (m33219F02 != null) {
                hashMap.put(m33221H0, m33219F02);
            }
        }
    }

    /* renamed from: G0 */
    public static HashMap m33220G0(ParsableByteArray parsableByteArray) {
        int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        HashMap hashMap = new HashMap(readUnsignedIntToInt);
        for (int i = 0; i < readUnsignedIntToInt; i++) {
            String m33221H0 = m33221H0(parsableByteArray);
            Serializable m33219F0 = m33219F0(parsableByteArray.readUnsignedByte(), parsableByteArray);
            if (m33219F0 != null) {
                hashMap.put(m33221H0, m33219F0);
            }
        }
        return hashMap;
    }

    /* renamed from: H0 */
    public static String m33221H0(ParsableByteArray parsableByteArray) {
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(readUnsignedShort);
        return new String(parsableByteArray.getData(), position, readUnsignedShort);
    }
}

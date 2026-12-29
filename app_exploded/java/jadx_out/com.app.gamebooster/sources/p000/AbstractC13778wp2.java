package p000;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.nio.ByteOrder;

/* renamed from: wp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC13778wp2 {
    /* renamed from: a */
    public static byte m35510a(byte b, int i, boolean z) {
        int i2;
        if (z) {
            i2 = b | (1 << i);
        } else {
            int i3 = 1 << i;
            i2 = (b | i3) ^ i3;
        }
        return (byte) i2;
    }

    /* renamed from: b */
    public static void m35511b(long j, byte[] bArr, int i, int i2) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        int i3 = 0;
        while (true) {
            int i4 = i2 - i;
            if (i3 > i4) {
                return;
            }
            bArr[ByteOrder.BIG_ENDIAN.equals(byteOrder) ? i4 - (i3 - i) : i3 + i] = (byte) (j % 256);
            j >>= 8;
            i3++;
        }
    }

    /* renamed from: c */
    public static final WritableMap m35512c(Rect rect) {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("x", AbstractC13263th0.m34702W(rect.left));
        createMap.putDouble("y", AbstractC13263th0.m34702W(rect.top));
        createMap.putDouble("width", AbstractC13263th0.m34702W(rect.width()));
        createMap.putDouble("height", AbstractC13263th0.m34702W(rect.height()));
        return createMap;
    }

    /* renamed from: d */
    public static long m35513d(int i, byte[] bArr, int i2) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        long j = 0;
        int i3 = 0;
        while (true) {
            if (i3 > i2 - i) {
                return j;
            }
            j = (j << 8) + ((ByteOrder.BIG_ENDIAN.equals(byteOrder) ? bArr[i3 + i] : bArr[r4 - (i3 - i)]) & 255);
            i3++;
        }
    }
}

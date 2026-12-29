package p000;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableBitArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: qg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7973qg extends EU1 {
    @Override // p000.EU1
    /* renamed from: b */
    public final Metadata mo878b(C11199h01 c11199h01, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            ParsableBitArray parsableBitArray = new ParsableBitArray(byteBuffer.array(), byteBuffer.limit());
            parsableBitArray.skipBits(12);
            int bytePosition = (parsableBitArray.getBytePosition() + parsableBitArray.readBits(12)) - 4;
            parsableBitArray.skipBits(44);
            parsableBitArray.skipBytes(parsableBitArray.readBits(12));
            parsableBitArray.skipBits(16);
            ArrayList arrayList = new ArrayList();
            while (parsableBitArray.getBytePosition() < bytePosition) {
                parsableBitArray.skipBits(48);
                int readBits = parsableBitArray.readBits(8);
                parsableBitArray.skipBits(4);
                int bytePosition2 = parsableBitArray.getBytePosition() + parsableBitArray.readBits(12);
                String str = null;
                String str2 = null;
                while (parsableBitArray.getBytePosition() < bytePosition2) {
                    int readBits2 = parsableBitArray.readBits(8);
                    int readBits3 = parsableBitArray.readBits(8);
                    int bytePosition3 = parsableBitArray.getBytePosition() + readBits3;
                    if (readBits2 == 2) {
                        int readBits4 = parsableBitArray.readBits(16);
                        parsableBitArray.skipBits(8);
                        if (readBits4 == 3) {
                            while (parsableBitArray.getBytePosition() < bytePosition3) {
                                str = parsableBitArray.readBytesAsString(parsableBitArray.readBits(8), AbstractC6661gw.f45930a);
                                int readBits5 = parsableBitArray.readBits(8);
                                for (int i = 0; i < readBits5; i++) {
                                    parsableBitArray.skipBytes(parsableBitArray.readBits(8));
                                }
                            }
                        }
                    } else if (readBits2 == 21) {
                        str2 = parsableBitArray.readBytesAsString(readBits3, AbstractC6661gw.f45930a);
                    }
                    parsableBitArray.setPosition(bytePosition3 * 8);
                }
                parsableBitArray.setPosition(bytePosition2 * 8);
                if (str != null && str2 != null) {
                    arrayList.add(new C7905pg(readBits, str.concat(str2)));
                }
            }
            if (!arrayList.isEmpty()) {
                return new Metadata(arrayList);
            }
        }
        return null;
    }
}

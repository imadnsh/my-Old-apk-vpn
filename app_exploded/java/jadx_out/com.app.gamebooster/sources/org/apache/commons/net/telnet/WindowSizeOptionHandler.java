package org.apache.commons.net.telnet;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class WindowSizeOptionHandler extends TelnetOptionHandler {
    protected static final int WINDOW_SIZE = 31;
    private int height;
    private int width;

    public WindowSizeOptionHandler(int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        super(31, z, z2, z3, z4);
        this.width = i;
        this.height = i2;
    }

    @Override // org.apache.commons.net.telnet.TelnetOptionHandler
    public int[] startSubnegotiationLocal() {
        int i = this.width;
        int i2 = C1848C.DEFAULT_BUFFER_SEGMENT_SIZE * i;
        int i3 = this.height;
        int i4 = i2 + i3;
        int i5 = i % 256 == 255 ? 6 : 5;
        if (i / 256 == 255) {
            i5++;
        }
        if (i3 % 256 == 255) {
            i5++;
        }
        if (i3 / 256 == 255) {
            i5++;
        }
        int[] iArr = new int[i5];
        iArr[0] = 31;
        int i6 = 24;
        int i7 = 1;
        while (i7 < i5) {
            int i8 = ((255 << i6) & i4) >>> i6;
            iArr[i7] = i8;
            if (i8 == 255) {
                i7++;
                iArr[i7] = 255;
            }
            i7++;
            i6 -= 8;
        }
        return iArr;
    }

    public WindowSizeOptionHandler(int i, int i2) {
        super(31, false, false, false, false);
        this.width = i;
        this.height = i2;
    }
}

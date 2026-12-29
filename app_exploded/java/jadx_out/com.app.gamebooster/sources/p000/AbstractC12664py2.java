package p000;

import com.speedchecker.android.sdk.Public.PayloadType;
import java.util.Random;

/* renamed from: py2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12664py2 {

    /* renamed from: a */
    public static final int f55239a = PayloadType.G723_2.getValue();

    /* renamed from: a */
    public static String m33459a() {
        int nextInt = new Random().nextInt(4) + 5;
        byte[] bArr = new byte[nextInt];
        for (int i = 0; i < nextInt; i++) {
            bArr[i] = (byte) ((r0.nextFloat() * 25.0f) + 97.0f);
        }
        return new String(bArr);
    }
}

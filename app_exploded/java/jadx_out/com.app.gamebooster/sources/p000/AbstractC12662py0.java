package p000;

import androidx.datastore.preferences.protobuf.C1791b;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.apache.commons.net.ftp.FTP;

/* renamed from: py0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12662py0 {

    /* renamed from: a */
    public static final Charset f55237a;

    /* renamed from: b */
    public static final byte[] f55238b;

    static {
        Charset.forName("US-ASCII");
        f55237a = Charset.forName(Constants.ENCODING);
        Charset.forName(FTP.DEFAULT_CONTROL_ENCODING);
        byte[] bArr = new byte[0];
        f55238b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C1791b(bArr, 0, 0, false).mo9626e(0);
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public static void m33457a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: b */
    public static int m33458b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}

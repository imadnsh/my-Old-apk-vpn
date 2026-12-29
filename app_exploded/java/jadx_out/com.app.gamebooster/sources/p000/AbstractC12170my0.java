package p000;

import androidx.glance.appwidget.protobuf.C1835b;
import androidx.glance.appwidget.protobuf.InvalidProtocolBufferException;
import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.apache.commons.net.ftp.FTP;

/* renamed from: my0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12170my0 {

    /* renamed from: a */
    public static final Charset f52843a;

    /* renamed from: b */
    public static final byte[] f52844b;

    static {
        Charset.forName("US-ASCII");
        f52843a = Charset.forName(Constants.ENCODING);
        Charset.forName(FTP.DEFAULT_CONTROL_ENCODING);
        byte[] bArr = new byte[0];
        f52844b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C1835b(bArr, 0, 0, false).mo9626e(0);
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public static void m32558a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: b */
    public static int m32559b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}

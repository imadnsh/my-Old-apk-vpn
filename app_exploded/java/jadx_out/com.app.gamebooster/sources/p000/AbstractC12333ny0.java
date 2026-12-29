package p000;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.apache.commons.net.ftp.FTP;

/* renamed from: ny0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12333ny0 {

    /* renamed from: a */
    public static final Charset f53668a;

    /* renamed from: b */
    public static final byte[] f53669b;

    static {
        Charset.forName("US-ASCII");
        f53668a = Charset.forName(Constants.ENCODING);
        Charset.forName(FTP.DEFAULT_CONTROL_ENCODING);
        byte[] bArr = new byte[0];
        f53669b = bArr;
        ByteBuffer.wrap(bArr);
        AbstractC6466dz.m28984g(bArr, 0, 0, false);
    }

    /* renamed from: a */
    public static void m32878a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: b */
    public static int m32879b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}

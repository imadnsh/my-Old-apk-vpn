package p000;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import org.apache.commons.net.ftp.FTP;

/* renamed from: fw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6595fw {

    /* renamed from: a */
    public static final Charset f45310a;

    /* renamed from: b */
    public static final Charset f45311b;

    /* renamed from: c */
    public static volatile Charset f45312c;

    /* renamed from: d */
    public static volatile Charset f45313d;

    static {
        Charset forName = Charset.forName(Constants.ENCODING);
        AbstractC10379bz0.m10864p(forName, "forName(...)");
        f45310a = forName;
        AbstractC10379bz0.m10864p(Charset.forName("UTF-16"), "forName(...)");
        AbstractC10379bz0.m10864p(Charset.forName("UTF-16BE"), "forName(...)");
        AbstractC10379bz0.m10864p(Charset.forName("UTF-16LE"), "forName(...)");
        AbstractC10379bz0.m10864p(Charset.forName("US-ASCII"), "forName(...)");
        Charset forName2 = Charset.forName(FTP.DEFAULT_CONTROL_ENCODING);
        AbstractC10379bz0.m10864p(forName2, "forName(...)");
        f45311b = forName2;
    }
}

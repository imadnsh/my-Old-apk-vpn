package com.adjust.sdk.sig;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import org.apache.commons.net.ftp.FTP;

/* renamed from: com.adjust.sdk.sig.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC2409j {

    /* renamed from: a */
    public static final Charset f23002a = Charset.forName(Constants.ENCODING);

    static {
        Charset.forName("UTF-16");
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        Charset.forName("US-ASCII");
        Charset.forName(FTP.DEFAULT_CONTROL_ENCODING);
    }
}

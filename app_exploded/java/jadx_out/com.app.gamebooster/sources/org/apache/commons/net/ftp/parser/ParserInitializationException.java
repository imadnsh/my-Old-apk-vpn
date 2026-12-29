package org.apache.commons.net.ftp.parser;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class ParserInitializationException extends RuntimeException {
    private static final long serialVersionUID = 5563335279583210658L;

    public ParserInitializationException(String str) {
        super(str);
    }

    @Deprecated
    public Throwable getRootCause() {
        return super.getCause();
    }

    public ParserInitializationException(String str, Throwable th) {
        super(str, th);
    }
}

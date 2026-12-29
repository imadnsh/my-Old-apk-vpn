package org.apache.commons.net.smtp;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class SimpleSMTPHeader {

    /* renamed from: cc */
    private StringBuffer f54350cc;
    private final String from;
    private boolean hasHeaderDate;
    private final StringBuffer headerFields;
    private final String subject;

    /* renamed from: to */
    private final String f54351to;

    public SimpleSMTPHeader(String str, String str2, String str3) {
        if (str == null) {
            throw new IllegalArgumentException("From cannot be null");
        }
        this.f54351to = str2;
        this.from = str;
        this.subject = str3;
        this.headerFields = new StringBuffer();
        this.f54350cc = null;
    }

    public void addCC(String str) {
        StringBuffer stringBuffer = this.f54350cc;
        if (stringBuffer == null) {
            this.f54350cc = new StringBuffer();
        } else {
            stringBuffer.append(", ");
        }
        this.f54350cc.append(str);
    }

    public void addHeaderField(String str, String str2) {
        if (!this.hasHeaderDate && "Date".equals(str)) {
            this.hasHeaderDate = true;
        }
        this.headerFields.append(str);
        this.headerFields.append(": ");
        this.headerFields.append(str2);
        this.headerFields.append('\n');
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z", Locale.ENGLISH);
        if (!this.hasHeaderDate) {
            addHeaderField("Date", simpleDateFormat.format(new Date()));
        }
        if (this.headerFields.length() > 0) {
            sb.append(this.headerFields.toString());
        }
        sb.append("From: ");
        sb.append(this.from);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        if (this.f54351to != null) {
            sb.append("To: ");
            sb.append(this.f54351to);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f54350cc != null) {
            sb.append("Cc: ");
            sb.append(this.f54350cc.toString());
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.subject != null) {
            sb.append("Subject: ");
            sb.append(this.subject);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        sb.append('\n');
        return sb.toString();
    }
}

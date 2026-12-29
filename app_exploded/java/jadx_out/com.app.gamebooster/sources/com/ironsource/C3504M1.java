package com.ironsource;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import org.apache.commons.p027io.FilenameUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC6595fw;
import p000.E12;

/* renamed from: com.ironsource.M1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3504M1 {

    /* renamed from: a */
    public static final C3504M1 f28930a = new C3504M1();

    /* renamed from: b */
    private static final String f28931b = "\"main\"";

    /* renamed from: c */
    private static final String f28932c = "at ";

    /* renamed from: d */
    private static final String f28933d = "|";

    /* renamed from: e */
    private static final String f28934e = "- ";

    /* renamed from: f */
    private static final String f28935f = "\"";

    /* renamed from: g */
    private static final String f28936g = "Native method";

    /* renamed from: h */
    private static final int f28937h = 256;

    /* renamed from: i */
    private static final int f28938i = 20000;

    /* renamed from: j */
    private static final int f28939j = -1;

    private C3504M1() {
    }

    /* renamed from: b */
    private final StackTraceElement[] m18995b(BufferedReader bufferedReader) {
        StackTraceElement m18996c;
        ArrayList arrayList = new ArrayList();
        String readLine = bufferedReader.readLine();
        while (readLine != null && arrayList.size() < 256) {
            String obj = AbstractC13814x12.m35628n1(readLine).toString();
            if (obj.length() == 0) {
                return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]);
            }
            if (E12.m1735v0(obj, f28935f, false)) {
                return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]);
            }
            if (!E12.m1735v0(obj, "|", false) && !E12.m1735v0(obj, f28934e, false) && E12.m1735v0(obj, f28932c, false) && (m18996c = m18996c(obj)) != null) {
                arrayList.add(m18996c);
            }
            readLine = bufferedReader.readLine();
        }
        return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]);
    }

    /* renamed from: c */
    private final StackTraceElement m18996c(String str) {
        int m35596H0 = AbstractC13814x12.m35596H0(str, '(', 0, 6);
        int m35601M0 = AbstractC13814x12.m35601M0(str, ')', 0, 6);
        if (m35596H0 <= 3 || m35601M0 < m35596H0) {
            return null;
        }
        String substring = str.substring(3, m35596H0);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        String obj = AbstractC13814x12.m35628n1(substring).toString();
        int m35601M02 = AbstractC13814x12.m35601M0(obj, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
        if (m35601M02 <= 0 || m35601M02 == obj.length() - 1) {
            return null;
        }
        String substring2 = obj.substring(0, m35601M02);
        AbstractC10379bz0.m10864p(substring2, "substring(...)");
        String substring3 = obj.substring(m35601M02 + 1);
        AbstractC10379bz0.m10864p(substring3, "substring(...)");
        String substring4 = str.substring(m35596H0 + 1, m35601M0);
        AbstractC10379bz0.m10864p(substring4, "substring(...)");
        return new StackTraceElement(substring2, substring3, m18993a(substring4), m18994b(substring4));
    }

    /* renamed from: a */
    public final StackTraceElement[] m18998a(InputStream inputStream) {
        AbstractC10379bz0.m10865q(inputStream, "input");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AbstractC6595fw.f45310a), 8192);
        try {
            StackTraceElement[] m18997a = f28930a.m18997a(bufferedReader);
            bufferedReader.close();
            return m18997a;
        } finally {
        }
    }

    /* renamed from: a */
    public final StackTraceElement[] m18997a(BufferedReader bufferedReader) {
        CharSequence charSequence;
        AbstractC10379bz0.m10865q(bufferedReader, "reader");
        String readLine = bufferedReader.readLine();
        int i = 0;
        while (readLine != null) {
            int i2 = i + 1;
            if (i >= 20000) {
                break;
            }
            int length = readLine.length();
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    if (!AbstractC10379bz0.m10830M(readLine.charAt(i3))) {
                        charSequence = readLine.subSequence(i3, readLine.length());
                        break;
                    }
                    i3++;
                } else {
                    charSequence = "";
                    break;
                }
            }
            if (E12.m1735v0(charSequence.toString(), f28931b, false)) {
                return m18995b(bufferedReader);
            }
            readLine = bufferedReader.readLine();
            i = i2;
        }
        return new StackTraceElement[0];
    }

    /* renamed from: a */
    private final String m18993a(String str) {
        if (AbstractC10379bz0.m10859k(str, f28936g)) {
            return null;
        }
        return AbstractC13814x12.m35632z0(str, ':') ? AbstractC13814x12.m35622h1(':', str, str) : str;
    }

    /* renamed from: b */
    private final int m18994b(String str) {
        Integer m1736w0;
        if (!AbstractC13814x12.m35632z0(str, ':') || (m1736w0 = E12.m1736w0(AbstractC13814x12.m35618d1(':', str, str))) == null) {
            return -1;
        }
        return m1736w0.intValue();
    }
}

package org.apache.commons.net.p028io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CRLFLineReader extends BufferedReader {

    /* renamed from: CR */
    private static final char f54342CR = '\r';

    /* renamed from: LF */
    private static final char f54343LF = '\n';

    public CRLFLineReader(Reader reader) {
        super(reader);
    }

    @Override // java.io.BufferedReader
    public String readLine() throws IOException {
        StringBuilder sb = new StringBuilder();
        synchronized (((BufferedReader) this).lock) {
            boolean z = false;
            while (true) {
                try {
                    int read = read();
                    if (read == -1) {
                        String sb2 = sb.toString();
                        if (sb2.isEmpty()) {
                            return null;
                        }
                        return sb2;
                    }
                    if (z && read == 10) {
                        return sb.substring(0, sb.length() - 1);
                    }
                    z = read == 13;
                    sb.append((char) read);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}

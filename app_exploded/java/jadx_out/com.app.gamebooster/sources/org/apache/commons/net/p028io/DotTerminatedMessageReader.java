package org.apache.commons.net.p028io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class DotTerminatedMessageReader extends BufferedReader {

    /* renamed from: CR */
    private static final char f54344CR = '\r';
    private static final int DOT = 46;

    /* renamed from: LF */
    private static final char f54345LF = '\n';
    private boolean atBeginning;
    private boolean eof;
    private boolean seenCR;

    public DotTerminatedMessageReader(Reader reader) {
        super(reader);
        this.atBeginning = true;
        this.eof = false;
    }

    @Override // java.io.BufferedReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (((BufferedReader) this).lock) {
            try {
                if (!this.eof) {
                    while (read() != -1) {
                    }
                }
                this.eof = true;
                this.atBeginning = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public int read() throws IOException {
        synchronized (((BufferedReader) this).lock) {
            try {
                if (this.eof) {
                    return -1;
                }
                int read = super.read();
                if (read == -1) {
                    this.eof = true;
                    return -1;
                }
                if (this.atBeginning) {
                    this.atBeginning = false;
                    if (read == 46) {
                        mark(2);
                        int read2 = super.read();
                        if (read2 == -1) {
                            this.eof = true;
                            return 46;
                        }
                        if (read2 == 46) {
                            return read2;
                        }
                        if (read2 == 13) {
                            int read3 = super.read();
                            if (read3 == -1) {
                                reset();
                                return 46;
                            }
                            if (read3 == 10) {
                                this.atBeginning = true;
                                this.eof = true;
                                return -1;
                            }
                        }
                        reset();
                        return 46;
                    }
                }
                if (this.seenCR) {
                    this.seenCR = false;
                    if (read == 10) {
                        this.atBeginning = true;
                    }
                }
                if (read == 13) {
                    this.seenCR = true;
                }
                return read;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.BufferedReader
    public String readLine() throws IOException {
        StringBuilder sb = new StringBuilder();
        synchronized (((BufferedReader) this).lock) {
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
                    if (read == 10 && this.atBeginning) {
                        return sb.substring(0, sb.length() - 1);
                    }
                    sb.append((char) read);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr) throws IOException {
        return read(cArr, 0, cArr.length);
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        int i3;
        if (i2 < 1) {
            return 0;
        }
        synchronized (((BufferedReader) this).lock) {
            try {
                int read = read();
                if (read == -1) {
                    return -1;
                }
                int i4 = i;
                while (true) {
                    i3 = i4 + 1;
                    cArr[i4] = (char) read;
                    i2--;
                    if (i2 <= 0 || (read = read()) == -1) {
                        break;
                    }
                    i4 = i3;
                }
                return i3 - i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

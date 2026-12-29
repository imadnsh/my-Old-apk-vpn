package p000;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.cache.CacheDataSink$CacheDataSinkException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D62 implements InterfaceC0955OJ {

    /* renamed from: a */
    public final InterfaceC0955OJ f2435a;

    /* renamed from: b */
    public final C0384Fs f2436b;

    /* renamed from: c */
    public boolean f2437c;

    /* renamed from: d */
    public long f2438d;

    public D62(InterfaceC0955OJ interfaceC0955OJ, C0384Fs c0384Fs) {
        this.f2435a = (InterfaceC0955OJ) Assertions.checkNotNull(interfaceC0955OJ);
        this.f2436b = (C0384Fs) Assertions.checkNotNull(c0384Fs);
    }

    @Override // p000.InterfaceC0955OJ
    public final void addTransferListener(InterfaceC13416ud2 interfaceC13416ud2) {
        Assertions.checkNotNull(interfaceC13416ud2);
        this.f2435a.addTransferListener(interfaceC13416ud2);
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        C0384Fs c0384Fs = this.f2436b;
        try {
            this.f2435a.close();
            if (this.f2437c) {
                this.f2437c = false;
                if (c0384Fs.f4580d == null) {
                    return;
                }
                try {
                    c0384Fs.m2431a();
                } catch (IOException e) {
                    throw new CacheDataSink$CacheDataSinkException(e);
                }
            }
        } catch (Throwable th) {
            if (this.f2437c) {
                this.f2437c = false;
                if (c0384Fs.f4580d != null) {
                    try {
                        c0384Fs.m2431a();
                    } catch (IOException e2) {
                        throw new CacheDataSink$CacheDataSinkException(e2);
                    }
                }
            }
            throw th;
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Map getResponseHeaders() {
        return this.f2435a.getResponseHeaders();
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return this.f2435a.getUri();
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        long open = this.f2435a.open(c1221sj);
        this.f2438d = open;
        if (open == 0) {
            return 0L;
        }
        if (c1221sj.f13786g == -1 && open != -1) {
            c1221sj = c1221sj.m6676b(0L, open);
        }
        int i = c1221sj.f13788i;
        this.f2437c = true;
        C0384Fs c0384Fs = this.f2436b;
        c0384Fs.getClass();
        Assertions.checkNotNull(c1221sj.f13787h);
        if (c1221sj.f13786g == -1 && (i & 2) == 2) {
            c0384Fs.f4580d = null;
        } else {
            c0384Fs.f4580d = c1221sj;
            c0384Fs.f4581e = (i & 4) == 4 ? c0384Fs.f4578b : Long.MAX_VALUE;
            c0384Fs.f4585i = 0L;
            try {
                c0384Fs.m2432b(c1221sj);
            } catch (IOException e) {
                throw new CacheDataSink$CacheDataSinkException(e);
            }
        }
        return this.f2438d;
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        if (this.f2438d == 0) {
            return -1;
        }
        int read = this.f2435a.read(bArr, i, i2);
        if (read > 0) {
            C0384Fs c0384Fs = this.f2436b;
            C1221SJ c1221sj = c0384Fs.f4580d;
            if (c1221sj != null) {
                int i3 = 0;
                while (i3 < read) {
                    try {
                        if (c0384Fs.f4584h == c0384Fs.f4581e) {
                            c0384Fs.m2431a();
                            c0384Fs.m2432b(c1221sj);
                        }
                        int min = (int) Math.min(read - i3, c0384Fs.f4581e - c0384Fs.f4584h);
                        ((OutputStream) Util.castNonNull(c0384Fs.f4583g)).write(bArr, i + i3, min);
                        i3 += min;
                        long j = min;
                        c0384Fs.f4584h += j;
                        c0384Fs.f4585i += j;
                    } catch (IOException e) {
                        throw new CacheDataSink$CacheDataSinkException(e);
                    }
                }
            }
            long j2 = this.f2438d;
            if (j2 != -1) {
                this.f2438d = j2 - read;
            }
        }
        return read;
    }
}

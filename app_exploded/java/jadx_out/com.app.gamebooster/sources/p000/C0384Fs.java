package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.cache.Cache$CacheException;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: Fs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0384Fs {

    /* renamed from: a */
    public final InterfaceC0255Ds f4577a;

    /* renamed from: b */
    public final long f4578b;

    /* renamed from: c */
    public final int f4579c;

    /* renamed from: d */
    public C1221SJ f4580d;

    /* renamed from: e */
    public long f4581e;

    /* renamed from: f */
    public File f4582f;

    /* renamed from: g */
    public OutputStream f4583g;

    /* renamed from: h */
    public long f4584h;

    /* renamed from: i */
    public long f4585i;

    /* renamed from: j */
    public AI1 f4586j;

    public C0384Fs(InterfaceC0255Ds interfaceC0255Ds) {
        Assertions.checkState(true, "fragmentSize must be positive or C.LENGTH_UNSET.");
        this.f4577a = (InterfaceC0255Ds) Assertions.checkNotNull(interfaceC0255Ds);
        this.f4578b = 5242880L;
        this.f4579c = 20480;
    }

    /* renamed from: a */
    public final void m2431a() {
        OutputStream outputStream = this.f4583g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            Util.closeQuietly(this.f4583g);
            this.f4583g = null;
            File file = (File) Util.castNonNull(this.f4582f);
            this.f4582f = null;
            InterfaceC0255Ds interfaceC0255Ds = this.f4577a;
            long j = this.f4584h;
            C13068sU1 c13068sU1 = (C13068sU1) interfaceC0255Ds;
            synchronized (c13068sU1) {
                boolean z = true;
                Assertions.checkState(true);
                if (file.exists()) {
                    if (j == 0) {
                        file.delete();
                        return;
                    }
                    C13394uU1 c13394uU1 = (C13394uU1) Assertions.checkNotNull(C13394uU1.m34911b(file, j, C1848C.TIME_UNSET, c13068sU1.f57021c));
                    C1256Ss c1256Ss = (C1256Ss) Assertions.checkNotNull(c13068sU1.f57021c.m8331J(c13394uU1.f12735a));
                    Assertions.checkState(c1256Ss.m6798a(c13394uU1.f12736b, c13394uU1.f12737c));
                    long m8170a = InterfaceC1540XE.m8170a(c1256Ss.f14176e);
                    if (m8170a != -1) {
                        if (c13394uU1.f12736b + c13394uU1.f12737c > m8170a) {
                            z = false;
                        }
                        Assertions.checkState(z);
                    }
                    if (c13068sU1.f57022d != null) {
                        try {
                            c13068sU1.f57022d.m6135E(c13394uU1.f12737c, c13394uU1.f12740f, file.getName());
                        } catch (IOException e) {
                            throw new Cache$CacheException(e);
                        }
                    }
                    c13068sU1.m34246b(c13394uU1);
                    try {
                        c13068sU1.f57021c.m8349c0();
                        c13068sU1.notifyAll();
                    } catch (IOException e2) {
                        throw new Cache$CacheException(e2);
                    }
                }
            }
        } catch (Throwable th) {
            Util.closeQuietly(this.f4583g);
            this.f4583g = null;
            File file2 = (File) Util.castNonNull(this.f4582f);
            this.f4582f = null;
            file2.delete();
            throw th;
        }
    }

    /* renamed from: b */
    public final void m2432b(C1221SJ c1221sj) {
        File m34912c;
        long j = c1221sj.f13786g;
        long min = j == -1 ? -1L : Math.min(j - this.f4585i, this.f4581e);
        InterfaceC0255Ds interfaceC0255Ds = this.f4577a;
        String str = (String) Util.castNonNull(c1221sj.f13787h);
        long j2 = c1221sj.f13785f + this.f4585i;
        C13068sU1 c13068sU1 = (C13068sU1) interfaceC0255Ds;
        synchronized (c13068sU1) {
            try {
                Assertions.checkState(true);
                c13068sU1.m34248d();
                C1256Ss m8331J = c13068sU1.f57021c.m8331J(str);
                Assertions.checkNotNull(m8331J);
                Assertions.checkState(m8331J.m6798a(j2, min));
                if (!c13068sU1.f57019a.exists()) {
                    C13068sU1.m34244e(c13068sU1.f57019a);
                    c13068sU1.m34254l();
                }
                SM0 sm0 = c13068sU1.f57020b;
                if (min != -1) {
                    sm0.m6681a(c13068sU1, min);
                } else {
                    sm0.getClass();
                }
                File file = new File(c13068sU1.f57019a, Integer.toString(c13068sU1.f57024f.nextInt(10)));
                if (!file.exists()) {
                    C13068sU1.m34244e(file);
                }
                m34912c = C13394uU1.m34912c(file, m8331J.f14172a, j2, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4582f = m34912c;
        File file2 = this.f4582f;
        FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file2), file2);
        if (this.f4579c > 0) {
            AI1 ai1 = this.f4586j;
            if (ai1 == null) {
                this.f4586j = new AI1(m31041k, this.f4579c);
            } else {
                ai1.m135c(m31041k);
            }
            this.f4583g = this.f4586j;
        } else {
            this.f4583g = m31041k;
        }
        this.f4584h = 0L;
    }
}

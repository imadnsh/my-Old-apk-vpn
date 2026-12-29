package p000;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.cache.Cache$CacheException;
import java.io.File;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: Hs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0521Hs implements InterfaceC0955OJ {

    /* renamed from: a */
    public final InterfaceC0255Ds f6020a;

    /* renamed from: b */
    public final InterfaceC0955OJ f6021b;

    /* renamed from: c */
    public final D62 f6022c;

    /* renamed from: d */
    public final InterfaceC0955OJ f6023d;

    /* renamed from: e */
    public final boolean f6024e = false;

    /* renamed from: f */
    public final boolean f6025f;

    /* renamed from: g */
    public final boolean f6026g;

    /* renamed from: h */
    public Uri f6027h;

    /* renamed from: i */
    public C1221SJ f6028i;

    /* renamed from: j */
    public C1221SJ f6029j;

    /* renamed from: k */
    public InterfaceC0955OJ f6030k;

    /* renamed from: l */
    public long f6031l;

    /* renamed from: m */
    public long f6032m;

    /* renamed from: n */
    public long f6033n;

    /* renamed from: o */
    public C13394uU1 f6034o;

    /* renamed from: p */
    public boolean f6035p;

    /* renamed from: q */
    public boolean f6036q;

    /* renamed from: r */
    public long f6037r;

    public C0521Hs(InterfaceC0255Ds interfaceC0255Ds, InterfaceC0955OJ interfaceC0955OJ, InterfaceC0955OJ interfaceC0955OJ2, C0384Fs c0384Fs, int i) {
        this.f6020a = interfaceC0255Ds;
        this.f6021b = interfaceC0955OJ2;
        this.f6025f = (i & 2) != 0;
        this.f6026g = false;
        if (interfaceC0955OJ != null) {
            this.f6023d = interfaceC0955OJ;
            this.f6022c = c0384Fs != null ? new D62(interfaceC0955OJ, c0384Fs) : null;
        } else {
            this.f6023d = C11489io1.f49540a;
            this.f6022c = null;
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final void addTransferListener(InterfaceC13416ud2 interfaceC13416ud2) {
        Assertions.checkNotNull(interfaceC13416ud2);
        this.f6021b.addTransferListener(interfaceC13416ud2);
        this.f6023d.addTransferListener(interfaceC13416ud2);
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        this.f6028i = null;
        this.f6027h = null;
        this.f6032m = 0L;
        try {
            m3325j();
        } catch (Throwable th) {
            if (this.f6030k == this.f6021b || (th instanceof Cache$CacheException)) {
                this.f6035p = true;
            }
            throw th;
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Map getResponseHeaders() {
        return !(this.f6030k == this.f6021b) ? this.f6023d.getResponseHeaders() : Collections.EMPTY_MAP;
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return this.f6027h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final void m3325j() {
        InterfaceC0255Ds interfaceC0255Ds = this.f6020a;
        InterfaceC0955OJ interfaceC0955OJ = this.f6030k;
        if (interfaceC0955OJ == null) {
            return;
        }
        try {
            interfaceC0955OJ.close();
        } finally {
            this.f6029j = null;
            this.f6030k = null;
            C13394uU1 c13394uU1 = this.f6034o;
            if (c13394uU1 != null) {
                ((C13068sU1) interfaceC0255Ds).m34252j(c13394uU1);
                this.f6034o = null;
            }
        }
    }

    /* renamed from: k */
    public final void m3326k(C1221SJ c1221sj, boolean z) {
        C13394uU1 m34255m;
        long j;
        C1221SJ m6325a;
        InterfaceC0955OJ interfaceC0955OJ;
        String str = (String) Util.castNonNull(c1221sj.f13787h);
        if (this.f6036q) {
            m34255m = null;
        } else if (this.f6024e) {
            try {
                InterfaceC0255Ds interfaceC0255Ds = this.f6020a;
                long j2 = this.f6032m;
                long j3 = this.f6033n;
                C13068sU1 c13068sU1 = (C13068sU1) interfaceC0255Ds;
                synchronized (c13068sU1) {
                    Assertions.checkState(true);
                    c13068sU1.m34248d();
                    while (true) {
                        m34255m = c13068sU1.m34255m(j2, j3, str);
                        if (m34255m != null) {
                            break;
                        } else {
                            c13068sU1.wait();
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            m34255m = ((C13068sU1) this.f6020a).m34255m(this.f6032m, this.f6033n, str);
        }
        if (m34255m == null) {
            interfaceC0955OJ = this.f6023d;
            C1156RJ m6675a = c1221sj.m6675a();
            m6675a.f13030f = this.f6032m;
            m6675a.f13031g = this.f6033n;
            m6325a = m6675a.m6325a();
            j = -1;
        } else if (m34255m.f12738d) {
            Uri fromFile = Uri.fromFile((File) Util.castNonNull(m34255m.f12739e));
            long j4 = m34255m.f12736b;
            long j5 = this.f6032m - j4;
            long j6 = m34255m.f12737c - j5;
            j = -1;
            long j7 = this.f6033n;
            if (j7 != -1) {
                j6 = Math.min(j6, j7);
            }
            C1156RJ m6675a2 = c1221sj.m6675a();
            m6675a2.f13025a = fromFile;
            m6675a2.f13026b = j4;
            m6675a2.f13030f = j5;
            m6675a2.f13031g = j6;
            m6325a = m6675a2.m6325a();
            interfaceC0955OJ = this.f6021b;
        } else {
            j = -1;
            long j8 = m34255m.f12737c;
            if (j8 == -1) {
                j8 = this.f6033n;
            } else {
                long j9 = this.f6033n;
                if (j9 != -1) {
                    j8 = Math.min(j8, j9);
                }
            }
            C1156RJ m6675a3 = c1221sj.m6675a();
            m6675a3.f13030f = this.f6032m;
            m6675a3.f13031g = j8;
            m6325a = m6675a3.m6325a();
            interfaceC0955OJ = this.f6022c;
            if (interfaceC0955OJ == null) {
                interfaceC0955OJ = this.f6023d;
                ((C13068sU1) this.f6020a).m34252j(m34255m);
                m34255m = null;
            }
        }
        this.f6037r = (this.f6036q || interfaceC0955OJ != this.f6023d) ? Long.MAX_VALUE : this.f6032m + 102400;
        if (z) {
            Assertions.checkState(this.f6030k == this.f6023d);
            if (interfaceC0955OJ == this.f6023d) {
                return;
            }
            try {
                m3325j();
            } catch (Throwable th) {
                if (!((AbstractC1129Qs) Util.castNonNull(m34255m)).f12738d) {
                    ((C13068sU1) this.f6020a).m34252j(m34255m);
                }
                throw th;
            }
        }
        if (m34255m != null && !m34255m.f12738d) {
            this.f6034o = m34255m;
        }
        this.f6030k = interfaceC0955OJ;
        this.f6029j = m6325a;
        this.f6031l = 0L;
        long open = interfaceC0955OJ.open(m6325a);
        C10251bA2 c10251bA2 = new C10251bA2(9);
        if (m6325a.f13786g == j && open != j) {
            this.f6033n = open;
            c10251bA2.m10595E(Long.valueOf(this.f6032m + open), "exo_len");
        }
        if (!(this.f6030k == this.f6021b)) {
            Uri uri = interfaceC0955OJ.getUri();
            this.f6027h = uri;
            Uri uri2 = c1221sj.f13780a.equals(uri) ? null : this.f6027h;
            if (uri2 == null) {
                ((ArrayList) c10251bA2.f21692b).add("exo_redir");
                ((HashMap) c10251bA2.f21691a).remove("exo_redir");
            } else {
                c10251bA2.m10595E(uri2.toString(), "exo_redir");
            }
        }
        if (this.f6030k == this.f6022c) {
            ((C13068sU1) this.f6020a).m34247c(str, c10251bA2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:3:0x0007, B:6:0x0010, B:7:0x0016, B:9:0x0038, B:14:0x004b, B:16:0x0056, B:20:0x0066, B:22:0x006c, B:25:0x0097, B:28:0x00a3, B:29:0x009f, B:30:0x00a5, B:37:0x00b5, B:39:0x00af, B:40:0x0072, B:42:0x0083, B:45:0x008b, B:46:0x0092, B:47:0x005b, B:52:0x0044), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:3:0x0007, B:6:0x0010, B:7:0x0016, B:9:0x0038, B:14:0x004b, B:16:0x0056, B:20:0x0066, B:22:0x006c, B:25:0x0097, B:28:0x00a3, B:29:0x009f, B:30:0x00a5, B:37:0x00b5, B:39:0x00af, B:40:0x0072, B:42:0x0083, B:45:0x008b, B:46:0x0092, B:47:0x005b, B:52:0x0044), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:3:0x0007, B:6:0x0010, B:7:0x0016, B:9:0x0038, B:14:0x004b, B:16:0x0056, B:20:0x0066, B:22:0x006c, B:25:0x0097, B:28:0x00a3, B:29:0x009f, B:30:0x00a5, B:37:0x00b5, B:39:0x00af, B:40:0x0072, B:42:0x0083, B:45:0x008b, B:46:0x0092, B:47:0x005b, B:52:0x0044), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:3:0x0007, B:6:0x0010, B:7:0x0016, B:9:0x0038, B:14:0x004b, B:16:0x0056, B:20:0x0066, B:22:0x006c, B:25:0x0097, B:28:0x00a3, B:29:0x009f, B:30:0x00a5, B:37:0x00b5, B:39:0x00af, B:40:0x0072, B:42:0x0083, B:45:0x008b, B:46:0x0092, B:47:0x005b, B:52:0x0044), top: B:2:0x0007 }] */
    @Override // p000.InterfaceC0955OJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long open(p000.C1221SJ r18) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0521Hs.open(SJ):long");
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        InterfaceC0955OJ interfaceC0955OJ = this.f6021b;
        if (i2 == 0) {
            return 0;
        }
        if (this.f6033n == 0) {
            return -1;
        }
        C1221SJ c1221sj = (C1221SJ) Assertions.checkNotNull(this.f6028i);
        C1221SJ c1221sj2 = (C1221SJ) Assertions.checkNotNull(this.f6029j);
        try {
            if (this.f6032m >= this.f6037r) {
                m3326k(c1221sj, true);
            }
            int read = ((InterfaceC0955OJ) Assertions.checkNotNull(this.f6030k)).read(bArr, i, i2);
            if (read != -1) {
                long j2 = read;
                this.f6032m += j2;
                this.f6031l += j2;
                long j3 = this.f6033n;
                if (j3 == -1) {
                    return read;
                }
                this.f6033n = j3 - j2;
                return read;
            }
            if (!(this.f6030k == interfaceC0955OJ)) {
                j = -1;
                long j4 = c1221sj2.f13786g;
                if (j4 != -1) {
                    i3 = read;
                    if (this.f6031l < j4) {
                    }
                } else {
                    i3 = read;
                }
                String str = (String) Util.castNonNull(c1221sj.f13787h);
                this.f6033n = 0L;
                if (!(this.f6030k == this.f6022c)) {
                    return i3;
                }
                C10251bA2 c10251bA2 = new C10251bA2(9);
                c10251bA2.m10595E(Long.valueOf(this.f6032m), "exo_len");
                ((C13068sU1) this.f6020a).m34247c(str, c10251bA2);
                return i3;
            }
            i3 = read;
            j = -1;
            long j5 = this.f6033n;
            if (j5 <= 0 && j5 != j) {
                return i3;
            }
            m3325j();
            m3326k(c1221sj, false);
            return read(bArr, i, i2);
        } catch (Throwable th) {
            if (this.f6030k == interfaceC0955OJ || (th instanceof Cache$CacheException)) {
                this.f6035p = true;
            }
            throw th;
        }
    }
}

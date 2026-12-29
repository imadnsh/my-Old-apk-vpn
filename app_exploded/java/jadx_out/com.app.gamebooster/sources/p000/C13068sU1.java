package p000;

import android.database.SQLException;
import android.os.ConditionVariable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.AtomicFile;
import androidx.media3.common.util.Log;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.datasource.cache.Cache$CacheException;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;

/* renamed from: sU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13068sU1 implements InterfaceC0255Ds {

    /* renamed from: j */
    public static final HashSet f57018j = new HashSet();

    /* renamed from: a */
    public final File f57019a;

    /* renamed from: b */
    public final SM0 f57020b;

    /* renamed from: c */
    public final Xx2 f57021c;

    /* renamed from: d */
    public final C9568Qz0 f57022d;

    /* renamed from: e */
    public final HashMap f57023e;

    /* renamed from: f */
    public final Random f57024f;

    /* renamed from: g */
    public final boolean f57025g;

    /* renamed from: h */
    public long f57026h;

    /* renamed from: i */
    public Cache$CacheException f57027i;

    public C13068sU1(File file, SM0 sm0, AZ1 az1) {
        boolean add;
        Xx2 xx2 = new Xx2();
        Assertions.checkState(true);
        xx2.f18148a = new HashMap();
        xx2.f18149b = new SparseArray();
        xx2.f18150c = new SparseBooleanArray();
        xx2.f18151d = new SparseBooleanArray();
        C1320Ts c1320Ts = new C1320Ts(az1);
        File file2 = new File(file, "cached_content_index.exi");
        C8112sc c8112sc = new C8112sc();
        Assertions.checkState(true);
        Assertions.checkArgument(true);
        c8112sc.f57088b = null;
        c8112sc.f57089c = null;
        c8112sc.f57090d = new AtomicFile(file2);
        xx2.f18152e = c1320Ts;
        xx2.f18153f = c8112sc;
        C9568Qz0 c9568Qz0 = new C9568Qz0();
        c9568Qz0.f12837a = az1;
        synchronized (C13068sU1.class) {
            add = f57018j.add(file.getAbsoluteFile());
        }
        if (!add) {
            throw new IllegalStateException(AbstractC8432xM.m35718d(file, "Another SimpleCache instance uses the folder: "));
        }
        this.f57019a = file;
        this.f57020b = sm0;
        this.f57021c = xx2;
        this.f57022d = c9568Qz0;
        this.f57023e = new HashMap();
        this.f57024f = new Random();
        this.f57025g = true;
        this.f57026h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new C12905rU1(this, conditionVariable).start();
        conditionVariable.block();
    }

    /* renamed from: a */
    public static void m34243a(C13068sU1 c13068sU1) {
        long j;
        C9568Qz0 c9568Qz0 = c13068sU1.f57022d;
        Xx2 xx2 = c13068sU1.f57021c;
        File file = c13068sU1.f57019a;
        if (!file.exists()) {
            try {
                m34244e(file);
            } catch (Cache$CacheException e) {
                c13068sU1.f57027i = e;
                return;
            }
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            Log.m10128e("SimpleCache", str);
            c13068sU1.f57027i = new Cache$CacheException(str);
            return;
        }
        int length = listFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                j = -1;
                break;
            }
            File file2 = listFiles[i];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    Log.m10128e("SimpleCache", "Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i++;
        }
        c13068sU1.f57026h = j;
        if (j == -1) {
            try {
                c13068sU1.f57026h = m34245f(file);
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + file;
                Log.m10129e("SimpleCache", str2, e2);
                c13068sU1.f57027i = new Cache$CacheException(str2, e2);
                return;
            }
        }
        try {
            xx2.m8336Q(c13068sU1.f57026h);
            if (c9568Qz0 != null) {
                c9568Qz0.m6147r(c13068sU1.f57026h);
                HashMap m6144n = c9568Qz0.m6144n();
                c13068sU1.m34251i(file, true, listFiles, m6144n);
                c9568Qz0.m6134D(m6144n.keySet());
            } else {
                c13068sU1.m34251i(file, true, listFiles, null);
            }
            AbstractC13434uj2 it = AbstractC13622vs0.m35233o(((HashMap) xx2.f18148a).keySet()).iterator();
            while (it.hasNext()) {
                xx2.m8344Y((String) it.next());
            }
            try {
                xx2.m8349c0();
            } catch (IOException e3) {
                Log.m10129e("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + file;
            Log.m10129e("SimpleCache", str3, e4);
            c13068sU1.f57027i = new Cache$CacheException(str3, e4);
        }
    }

    /* renamed from: e */
    public static void m34244e(File file) {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        Log.m10128e("SimpleCache", str);
        throw new Cache$CacheException(str);
    }

    /* renamed from: f */
    public static long m34245f(File file) {
        long nextLong = new SecureRandom().nextLong();
        long abs = nextLong == Long.MIN_VALUE ? 0L : Math.abs(nextLong);
        File file2 = new File(file, AbstractC0804Lz.m4593j(Long.toString(abs, 16), ".uid"));
        if (file2.createNewFile()) {
            return abs;
        }
        throw new IOException(AbstractC8432xM.m35718d(file2, "Failed to create UID file: "));
    }

    /* renamed from: b */
    public final void m34246b(C13394uU1 c13394uU1) {
        String str = c13394uU1.f12735a;
        this.f57021c.m8332L(str).f14174c.add(c13394uU1);
        ArrayList arrayList = (ArrayList) this.f57023e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((SM0) arrayList.get(size)).m6682b(this, c13394uU1);
            }
        }
        this.f57020b.m6682b(this, c13394uU1);
    }

    /* renamed from: c */
    public final synchronized void m34247c(String str, C10251bA2 c10251bA2) {
        Assertions.checkState(true);
        m34248d();
        Xx2 xx2 = this.f57021c;
        C1256Ss m8332L = xx2.m8332L(str);
        C0287EN c0287en = m8332L.f14176e;
        C0287EN m1873b = c0287en.m1873b(c10251bA2);
        m8332L.f14176e = m1873b;
        if (!m1873b.equals(c0287en)) {
            ((InterfaceC1383Us) xx2.f18152e).mo7134g(m8332L);
        }
        try {
            this.f57021c.m8349c0();
        } catch (IOException e) {
            throw new Cache$CacheException(e);
        }
    }

    /* renamed from: d */
    public final synchronized void m34248d() {
        Cache$CacheException cache$CacheException = this.f57027i;
        if (cache$CacheException != null) {
            throw cache$CacheException;
        }
    }

    /* renamed from: g */
    public final synchronized C0287EN m34249g(String str) {
        C1256Ss m8331J;
        Assertions.checkState(true);
        m8331J = this.f57021c.m8331J(str);
        return m8331J != null ? m8331J.f14176e : C0287EN.f3316c;
    }

    /* renamed from: h */
    public final C13394uU1 m34250h(long j, long j2, String str) {
        C13394uU1 c13394uU1;
        long j3;
        C1256Ss m8331J = this.f57021c.m8331J(str);
        if (m8331J == null) {
            return new C13394uU1(str, j, j2, C1848C.TIME_UNSET, null);
        }
        while (true) {
            C13394uU1 c13394uU12 = new C13394uU1(m8331J.f14173b, j, -1L, C1848C.TIME_UNSET, null);
            TreeSet treeSet = m8331J.f14174c;
            c13394uU1 = (C13394uU1) treeSet.floor(c13394uU12);
            if (c13394uU1 == null || c13394uU1.f12736b + c13394uU1.f12737c <= j) {
                C13394uU1 c13394uU13 = (C13394uU1) treeSet.ceiling(c13394uU12);
                if (c13394uU13 != null) {
                    long j4 = c13394uU13.f12736b - j;
                    if (j2 != -1) {
                        j4 = Math.min(j4, j2);
                    }
                    j3 = j4;
                } else {
                    j3 = j2;
                }
                c13394uU1 = new C13394uU1(m8331J.f14173b, j, j3, C1848C.TIME_UNSET, null);
            }
            if (!c13394uU1.f12738d || ((File) Assertions.checkNotNull(c13394uU1.f12739e)).length() == c13394uU1.f12737c) {
                break;
            }
            m34254l();
        }
        return c13394uU1;
    }

    /* renamed from: i */
    public final void m34251i(File file, boolean z, File[] fileArr, Map map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                m34251i(file2, false, file2.listFiles(), map);
            } else if (!z || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                C0861Ms c0861Ms = map != null ? (C0861Ms) map.remove(name) : null;
                if (c0861Ms != null) {
                    j = c0861Ms.f9701a;
                    j2 = c0861Ms.f9702b;
                } else {
                    j = -1;
                    j2 = C1848C.TIME_UNSET;
                }
                C13394uU1 m34911b = C13394uU1.m34911b(file2, j, j2, this.f57021c);
                if (m34911b != null) {
                    m34246b(m34911b);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* renamed from: j */
    public final synchronized void m34252j(C13394uU1 c13394uU1) {
        Assertions.checkState(true);
        C1256Ss c1256Ss = (C1256Ss) Assertions.checkNotNull(this.f57021c.m8331J(c13394uU1.f12735a));
        long j = c13394uU1.f12736b;
        ArrayList arrayList = c1256Ss.f14175d;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((C1193Rs) arrayList.get(i)).f13412a == j) {
                arrayList.remove(i);
                this.f57021c.m8344Y(c1256Ss.f14173b);
                notifyAll();
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: k */
    public final void m34253k(AbstractC1129Qs abstractC1129Qs) {
        String str = abstractC1129Qs.f12735a;
        long j = abstractC1129Qs.f12737c;
        File file = abstractC1129Qs.f12739e;
        Xx2 xx2 = this.f57021c;
        C1256Ss m8331J = xx2.m8331J(str);
        if (m8331J == null || !m8331J.f14174c.remove(abstractC1129Qs)) {
            return;
        }
        if (file != null) {
            file.delete();
        }
        C9568Qz0 c9568Qz0 = this.f57022d;
        if (c9568Qz0 != null) {
            String name = ((File) Assertions.checkNotNull(file)).getName();
            try {
                Assertions.checkNotNull((String) c9568Qz0.f12838b);
                try {
                    ((AZ1) c9568Qz0.f12837a).getWritableDatabase().delete((String) c9568Qz0.f12838b, "name = ?", new String[]{name});
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            } catch (IOException unused) {
                AbstractC9327Mm1.m4817x("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        xx2.m8344Y(m8331J.f14173b);
        ArrayList arrayList = (ArrayList) this.f57023e.get(abstractC1129Qs.f12735a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                SM0 sm0 = (SM0) arrayList.get(size);
                sm0.f13845a.remove(abstractC1129Qs);
                sm0.f13846b -= j;
            }
        }
        SM0 sm02 = this.f57020b;
        sm02.f13845a.remove(abstractC1129Qs);
        sm02.f13846b -= j;
    }

    /* renamed from: l */
    public final void m34254l() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.f57021c.f18148a).values()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((C1256Ss) it.next()).f14174c.iterator();
            while (it2.hasNext()) {
                AbstractC1129Qs abstractC1129Qs = (AbstractC1129Qs) it2.next();
                if (((File) Assertions.checkNotNull(abstractC1129Qs.f12739e)).length() != abstractC1129Qs.f12737c) {
                    arrayList.add(abstractC1129Qs);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m34253k((AbstractC1129Qs) arrayList.get(i));
        }
    }

    /* renamed from: m */
    public final synchronized C13394uU1 m34255m(long j, long j2, String str) {
        int i;
        Assertions.checkState(true);
        m34248d();
        C13394uU1 m34250h = m34250h(j, j2, str);
        if (m34250h.f12738d) {
            return m34256n(str, m34250h);
        }
        C1256Ss m8332L = this.f57021c.m8332L(str);
        long j3 = m34250h.f12737c;
        ArrayList arrayList = m8332L.f14175d;
        while (i < arrayList.size()) {
            C1193Rs c1193Rs = (C1193Rs) arrayList.get(i);
            long j4 = c1193Rs.f13412a;
            if (j4 <= j) {
                long j5 = c1193Rs.f13413b;
                i = (j5 != -1 && j4 + j5 <= j) ? i + 1 : 0;
                return null;
            }
            if (j3 != -1 && j + j3 <= j4) {
            }
            return null;
        }
        arrayList.add(new C1193Rs(j, j3));
        return m34250h;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00af  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C13394uU1 m34256n(java.lang.String r22, p000.C13394uU1 r23) {
        /*
            r21 = this;
            r0 = r21
            r1 = r23
            long r2 = r1.f12737c
            java.io.File r4 = r1.f12739e
            boolean r5 = r0.f57025g
            if (r5 != 0) goto Ld
            return r1
        Ld:
            java.lang.Object r5 = androidx.media3.common.util.Assertions.checkNotNull(r4)
            java.io.File r5 = (java.io.File) r5
            java.lang.String r11 = r5.getName()
            long r7 = r1.f12737c
            long r16 = java.lang.System.currentTimeMillis()
            r5 = 1
            Qz0 r6 = r0.f57022d
            if (r6 == 0) goto L33
            r9 = r16
            r6.m6135E(r7, r9, r11)     // Catch: java.io.IOException -> L28
            goto L31
        L28:
            r16 = r9
            java.lang.String r6 = "SimpleCache"
            java.lang.String r7 = "Failed to update index with new touch timestamp."
            androidx.media3.common.util.Log.m10132w(r6, r7)
        L31:
            r6 = 0
            goto L34
        L33:
            r6 = r5
        L34:
            Xx2 r7 = r0.f57021c
            r8 = r22
            Ss r7 = r7.m8331J(r8)
            java.lang.Object r7 = androidx.media3.common.util.Assertions.checkNotNull(r7)
            Ss r7 = (p000.C1256Ss) r7
            java.util.TreeSet r8 = r7.f14174c
            boolean r9 = r8.remove(r1)
            androidx.media3.common.util.Assertions.checkState(r9)
            java.lang.Object r4 = androidx.media3.common.util.Assertions.checkNotNull(r4)
            java.io.File r4 = (java.io.File) r4
            if (r6 == 0) goto L8a
            java.io.File r6 = r4.getParentFile()
            java.lang.Object r6 = androidx.media3.common.util.Assertions.checkNotNull(r6)
            r12 = r6
            java.io.File r12 = (java.io.File) r12
            long r14 = r1.f12736b
            int r13 = r7.f14172a
            java.io.File r6 = p000.C13394uU1.m34912c(r12, r13, r14, r16)
            boolean r7 = r4.renameTo(r6)
            if (r7 == 0) goto L6f
            r20 = r6
            goto L8c
        L6f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Failed to rename "
            r7.<init>(r9)
            r7.append(r4)
            java.lang.String r9 = " to "
            r7.append(r9)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "CachedContent"
            androidx.media3.common.util.Log.m10132w(r7, r6)
        L8a:
            r20 = r4
        L8c:
            boolean r4 = r1.f12738d
            androidx.media3.common.util.Assertions.checkState(r4)
            uU1 r12 = new uU1
            java.lang.String r13 = r1.f12735a
            long r14 = r1.f12736b
            long r6 = r1.f12737c
            r18 = r16
            r16 = r6
            r12.<init>(r13, r14, r16, r18, r20)
            r8.add(r12)
            java.util.HashMap r4 = r0.f57023e
            java.lang.String r6 = r1.f12735a
            java.lang.Object r4 = r4.get(r6)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto Lcc
            int r6 = r4.size()
            int r6 = r6 - r5
        Lb4:
            if (r6 < 0) goto Lcc
            java.lang.Object r5 = r4.get(r6)
            SM0 r5 = (p000.SM0) r5
            java.util.TreeSet r7 = r5.f13845a
            r7.remove(r1)
            long r7 = r5.f13846b
            long r7 = r7 - r2
            r5.f13846b = r7
            r5.m6682b(r0, r12)
            int r6 = r6 + (-1)
            goto Lb4
        Lcc:
            SM0 r4 = r0.f57020b
            java.util.TreeSet r5 = r4.f13845a
            r5.remove(r1)
            long r5 = r4.f13846b
            long r5 = r5 - r2
            r4.f13846b = r5
            r4.m6682b(r0, r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13068sU1.m34256n(java.lang.String, uU1):uU1");
    }
}

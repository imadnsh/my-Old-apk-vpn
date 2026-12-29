package p000;

import android.os.StrictMode;
import com.ironsource.C5126m4;
import io.sentry.config.AbstractC7152a;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.commons.p027io.IOUtils;

/* renamed from: xU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8440xU implements Closeable {

    /* renamed from: a */
    public final File f60399a;

    /* renamed from: b */
    public final File f60400b;

    /* renamed from: c */
    public final File f60401c;

    /* renamed from: d */
    public final File f60402d;

    /* renamed from: f */
    public final long f60404f;

    /* renamed from: i */
    public BufferedWriter f60407i;

    /* renamed from: k */
    public int f60409k;

    /* renamed from: h */
    public long f60406h = 0;

    /* renamed from: j */
    public final LinkedHashMap f60408j = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: l */
    public long f60410l = 0;

    /* renamed from: m */
    public final ThreadPoolExecutor f60411m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC8305vU());

    /* renamed from: n */
    public final CallableC8239uU f60412n = new CallableC8239uU(this, 0);

    /* renamed from: e */
    public final int f60403e = 1;

    /* renamed from: g */
    public final int f60405g = 1;

    public C8440xU(File file, long j) {
        this.f60399a = file;
        this.f60400b = new File(file, "journal");
        this.f60401c = new File(file, "journal.tmp");
        this.f60402d = new File(file, "journal.bkp");
        this.f60404f = j;
    }

    /* renamed from: C */
    public static C8440xU m35753C(File file, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m35754M(file2, file3, false);
            }
        }
        C8440xU c8440xU = new C8440xU(file, j);
        if (c8440xU.f60400b.exists()) {
            try {
                c8440xU.m35761G();
                c8440xU.m35760D();
                return c8440xU;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                c8440xU.close();
                AbstractC11155gl2.m29830a(c8440xU.f60399a);
            }
        }
        file.mkdirs();
        C8440xU c8440xU2 = new C8440xU(file, j);
        c8440xU2.m35763I();
        return c8440xU2;
    }

    /* renamed from: M */
    public static void m35754M(File file, File file2, boolean z) {
        if (z) {
            m35757g(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: c */
    public static void m35755c(C8440xU c8440xU, C12273ne0 c12273ne0, boolean z) {
        synchronized (c8440xU) {
            C8371wU c8371wU = (C8371wU) c12273ne0.f53351b;
            if (c8371wU.f59753f != c12273ne0) {
                throw new IllegalStateException();
            }
            if (z && !c8371wU.f59752e) {
                for (int i = 0; i < c8440xU.f60405g; i++) {
                    if (!((boolean[]) c12273ne0.f53352c)[i]) {
                        c12273ne0.m32780b();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!c8371wU.f59751d[i].exists()) {
                        c12273ne0.m32780b();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < c8440xU.f60405g; i2++) {
                File file = c8371wU.f59751d[i2];
                if (!z) {
                    m35757g(file);
                } else if (file.exists()) {
                    File file2 = c8371wU.f59750c[i2];
                    file.renameTo(file2);
                    long j = c8371wU.f59749b[i2];
                    long length = file2.length();
                    c8371wU.f59749b[i2] = length;
                    c8440xU.f60406h = (c8440xU.f60406h - j) + length;
                }
            }
            c8440xU.f60409k++;
            c8371wU.f59753f = null;
            if (c8371wU.f59752e || z) {
                c8371wU.f59752e = true;
                c8440xU.f60407i.append((CharSequence) "CLEAN");
                c8440xU.f60407i.append(' ');
                c8440xU.f60407i.append((CharSequence) c8371wU.f59748a);
                c8440xU.f60407i.append((CharSequence) c8371wU.m35399a());
                c8440xU.f60407i.append('\n');
                if (z) {
                    c8440xU.f60410l++;
                }
            } else {
                c8440xU.f60408j.remove(c8371wU.f59748a);
                c8440xU.f60407i.append((CharSequence) "REMOVE");
                c8440xU.f60407i.append(' ');
                c8440xU.f60407i.append((CharSequence) c8371wU.f59748a);
                c8440xU.f60407i.append('\n');
            }
            m35758i(c8440xU.f60407i);
            if (c8440xU.f60406h > c8440xU.f60404f || c8440xU.m35759A()) {
                c8440xU.f60411m.submit(c8440xU.f60412n);
            }
        }
    }

    /* renamed from: e */
    public static void m35756e(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: g */
    public static void m35757g(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: i */
    public static void m35758i(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: A */
    public final boolean m35759A() {
        int i = this.f60409k;
        return i >= 2000 && i >= this.f60408j.size();
    }

    /* renamed from: D */
    public final void m35760D() {
        m35757g(this.f60401c);
        Iterator it = this.f60408j.values().iterator();
        while (it.hasNext()) {
            C8371wU c8371wU = (C8371wU) it.next();
            C12273ne0 c12273ne0 = c8371wU.f59753f;
            int i = this.f60405g;
            int i2 = 0;
            if (c12273ne0 == null) {
                while (i2 < i) {
                    this.f60406h += c8371wU.f59749b[i2];
                    i2++;
                }
            } else {
                c8371wU.f59753f = null;
                while (i2 < i) {
                    m35757g(c8371wU.f59750c[i2]);
                    m35757g(c8371wU.f59751d[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: G */
    public final void m35761G() {
        File file = this.f60400b;
        C12181n12 c12181n12 = new C12181n12(AbstractC7152a.m31037g(new FileInputStream(file), file), AbstractC11155gl2.f45811a);
        try {
            String m32573c = c12181n12.m32573c();
            String m32573c2 = c12181n12.m32573c();
            String m32573c3 = c12181n12.m32573c();
            String m32573c4 = c12181n12.m32573c();
            String m32573c5 = c12181n12.m32573c();
            if (!"libcore.io.DiskLruCache".equals(m32573c) || !"1".equals(m32573c2) || !Integer.toString(this.f60403e).equals(m32573c3) || !Integer.toString(this.f60405g).equals(m32573c4) || !"".equals(m32573c5)) {
                throw new IOException("unexpected journal header: [" + m32573c + ", " + m32573c2 + ", " + m32573c4 + ", " + m32573c5 + C5126m4.j.f36039e);
            }
            int i = 0;
            while (true) {
                try {
                    m35762H(c12181n12.m32573c());
                    i++;
                } catch (EOFException unused) {
                    this.f60409k = i - this.f60408j.size();
                    if (c12181n12.f52881e == -1) {
                        m35763I();
                    } else {
                        this.f60407i = new BufferedWriter(new OutputStreamWriter(AbstractC7152a.m31040j(file, new FileOutputStream(file, true), true), AbstractC11155gl2.f45811a));
                    }
                    try {
                        c12181n12.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                c12181n12.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    /* renamed from: H */
    public final void m35762H(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = indexOf + 1;
        int indexOf2 = str.indexOf(32, i);
        LinkedHashMap linkedHashMap = this.f60408j;
        if (indexOf2 == -1) {
            substring = str.substring(i);
            if (indexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        C8371wU c8371wU = (C8371wU) linkedHashMap.get(substring);
        if (c8371wU == null) {
            c8371wU = new C8371wU(this, substring);
            linkedHashMap.put(substring, c8371wU);
        }
        if (indexOf2 == -1 || indexOf != 5 || !str.startsWith("CLEAN")) {
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                c8371wU.f59753f = new C12273ne0(this, c8371wU);
                return;
            } else {
                if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] split = str.substring(indexOf2 + 1).split(" ");
        c8371wU.f59752e = true;
        c8371wU.f59753f = null;
        if (split.length != c8371wU.f59754g.f60405g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(split));
        }
        for (int i2 = 0; i2 < split.length; i2++) {
            try {
                c8371wU.f59749b[i2] = Long.parseLong(split[i2]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            }
        }
    }

    /* renamed from: I */
    public final synchronized void m35763I() {
        try {
            BufferedWriter bufferedWriter = this.f60407i;
            if (bufferedWriter != null) {
                m35756e(bufferedWriter);
            }
            File file = this.f60401c;
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(AbstractC7152a.m31041k(new FileOutputStream(file), file), AbstractC11155gl2.f45811a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter2.write("1");
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter2.write(Integer.toString(this.f60403e));
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter2.write(Integer.toString(this.f60405g));
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                for (C8371wU c8371wU : this.f60408j.values()) {
                    if (c8371wU.f59753f != null) {
                        bufferedWriter2.write("DIRTY " + c8371wU.f59748a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + c8371wU.f59748a + c8371wU.m35399a() + '\n');
                    }
                }
                m35756e(bufferedWriter2);
                if (this.f60400b.exists()) {
                    m35754M(this.f60400b, this.f60402d, true);
                }
                m35754M(this.f60401c, this.f60400b, false);
                this.f60402d.delete();
                File file2 = this.f60400b;
                this.f60407i = new BufferedWriter(new OutputStreamWriter(AbstractC7152a.m31040j(file2, new FileOutputStream(file2, true), true), AbstractC11155gl2.f45811a));
            } catch (Throwable th) {
                m35756e(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: Q */
    public final void m35764Q() {
        while (this.f60406h > this.f60404f) {
            String str = (String) ((Map.Entry) this.f60408j.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f60407i == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    C8371wU c8371wU = (C8371wU) this.f60408j.get(str);
                    if (c8371wU != null && c8371wU.f59753f == null) {
                        for (int i = 0; i < this.f60405g; i++) {
                            File file = c8371wU.f59750c[i];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.f60406h;
                            long[] jArr = c8371wU.f59749b;
                            this.f60406h = j - jArr[i];
                            jArr[i] = 0;
                        }
                        this.f60409k++;
                        this.f60407i.append((CharSequence) "REMOVE");
                        this.f60407i.append(' ');
                        this.f60407i.append((CharSequence) str);
                        this.f60407i.append('\n');
                        this.f60408j.remove(str);
                        if (m35759A()) {
                            this.f60411m.submit(this.f60412n);
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f60407i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f60408j.values()).iterator();
            while (it.hasNext()) {
                C12273ne0 c12273ne0 = ((C8371wU) it.next()).f59753f;
                if (c12273ne0 != null) {
                    c12273ne0.m32780b();
                }
            }
            m35764Q();
            m35756e(this.f60407i);
            this.f60407i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: h */
    public final C12273ne0 m35765h(String str) {
        synchronized (this) {
            try {
                if (this.f60407i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                C8371wU c8371wU = (C8371wU) this.f60408j.get(str);
                if (c8371wU == null) {
                    c8371wU = new C8371wU(this, str);
                    this.f60408j.put(str, c8371wU);
                } else if (c8371wU.f59753f != null) {
                    return null;
                }
                C12273ne0 c12273ne0 = new C12273ne0(this, c8371wU);
                c8371wU.f59753f = c12273ne0;
                this.f60407i.append((CharSequence) "DIRTY");
                this.f60407i.append(' ');
                this.f60407i.append((CharSequence) str);
                this.f60407i.append('\n');
                m35758i(this.f60407i);
                return c12273ne0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: p */
    public final synchronized C13893xZ1 m35766p(String str) {
        if (this.f60407i == null) {
            throw new IllegalStateException("cache is closed");
        }
        C8371wU c8371wU = (C8371wU) this.f60408j.get(str);
        if (c8371wU == null) {
            return null;
        }
        if (!c8371wU.f59752e) {
            return null;
        }
        for (File file : c8371wU.f59750c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f60409k++;
        this.f60407i.append((CharSequence) "READ");
        this.f60407i.append(' ');
        this.f60407i.append((CharSequence) str);
        this.f60407i.append('\n');
        if (m35759A()) {
            this.f60411m.submit(this.f60412n);
        }
        return new C13893xZ1(c8371wU.f59750c, 15);
    }
}

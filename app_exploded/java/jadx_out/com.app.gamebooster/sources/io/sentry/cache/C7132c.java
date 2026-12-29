package io.sentry.cache;

import com.adjust.sdk.Constants;
import io.sentry.C6871W1;
import io.sentry.C7171f3;
import io.sentry.C7201i2;
import io.sentry.C7225j2;
import io.sentry.EnumC7356s2;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7251n0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.config.AbstractC7152a;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import io.sentry.util.C7390f;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p000.C10502cl2;

/* renamed from: io.sentry.cache.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C7132c implements InterfaceC7133d {

    /* renamed from: i */
    public static final Charset f48600i = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final SentryAndroidOptions f48601a;

    /* renamed from: c */
    public final C6871W1 f48603c;

    /* renamed from: d */
    public final int f48604d;

    /* renamed from: b */
    public final C7390f f48602b = new C7390f(new C10502cl2(this, 27));

    /* renamed from: f */
    public final WeakHashMap f48606f = new WeakHashMap();

    /* renamed from: g */
    public final C7385a f48607g = new C7385a();

    /* renamed from: h */
    public final C7385a f48608h = new C7385a();

    /* renamed from: e */
    public final CountDownLatch f48605e = new CountDownLatch(1);

    public C7132c(SentryAndroidOptions sentryAndroidOptions, String str, int i) {
        this.f48601a = sentryAndroidOptions;
        this.f48603c = new C6871W1(str);
        this.f48604d = i;
    }

    @Override // io.sentry.cache.InterfaceC7133d
    /* renamed from: G */
    public final void mo30968G(C7213c c7213c) {
        AbstractC7386b.m31279t(c7213c, "Envelope is required.");
        File m30970b = m30970b(c7213c);
        boolean delete = m30970b.delete();
        SentryAndroidOptions sentryAndroidOptions = this.f48601a;
        if (delete) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Discarding envelope from cache: %s", m30970b.getAbsolutePath());
        } else {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Envelope was not cached or could not be deleted: %s", m30970b.getAbsolutePath());
        }
    }

    /* renamed from: a */
    public final File[] m30969a() {
        C6871W1 c6871w1 = this.f48603c;
        File file = (File) c6871w1.f47566b;
        if (file.isDirectory() && file.canWrite() && file.canRead()) {
            File[] listFiles = ((File) c6871w1.f47566b).listFiles(new C7131b());
            if (listFiles != null) {
                return listFiles;
            }
        } else {
            this.f48601a.getLogger().mo30505i(EnumC7361t2.ERROR, "The directory for caching files is inaccessible.: %s", file.getAbsolutePath());
        }
        return new File[0];
    }

    /* renamed from: b */
    public final File m30970b(C7213c c7213c) {
        String str;
        WeakHashMap weakHashMap = this.f48606f;
        C7385a c7385a = this.f48607g;
        c7385a.m31259c();
        try {
            if (weakHashMap.containsKey(c7213c)) {
                str = (String) weakHashMap.get(c7213c);
            } else {
                String concat = AbstractC7152a.m31052v().concat(".envelope");
                weakHashMap.put(c7213c, concat);
                str = concat;
            }
            File file = new File((File) this.f48603c.f47566b, str);
            c7385a.close();
            return file;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: d */
    public final void m30971d(File file, File file2) {
        C7385a c7385a = this.f48608h;
        c7385a.m31259c();
        try {
            if (!file.exists()) {
                c7385a.close();
                return;
            }
            boolean exists = file2.exists();
            SentryAndroidOptions sentryAndroidOptions = this.f48601a;
            if (exists) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Previous session file already exists, deleting it.", new Object[0]);
                if (!file2.delete()) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Unable to delete previous session file: %s", file2);
                }
            }
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Moving current session to previous session.", new Object[0]);
            try {
                if (!file.renameTo(file2)) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Unable to move current session to previous session.", new Object[0]);
                }
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Error moving current session to previous session.", th);
            }
            c7385a.close();
        } catch (Throwable th2) {
            try {
                c7385a.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: f */
    public final C7213c m30972f(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                C7213c mo30578a = ((InterfaceC7251n0) this.f48602b.m31291a()).mo30578a(bufferedInputStream);
                bufferedInputStream.close();
                return mo30578a;
            } finally {
            }
        } catch (IOException e) {
            this.f48601a.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to deserialize the envelope.", e);
            return null;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        SentryAndroidOptions sentryAndroidOptions = this.f48601a;
        File[] m30969a = m30969a();
        ArrayList arrayList = new ArrayList(m30969a.length);
        for (File file : m30969a) {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    arrayList.add(((InterfaceC7251n0) this.f48602b.m31291a()).mo30578a(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", file.getAbsolutePath());
            } catch (IOException e) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Error while reading cached envelope from file " + file.getAbsolutePath(), e);
            }
        }
        return arrayList.iterator();
    }

    /* renamed from: j */
    public final C7171f3 m30973j(C7201i2 c7201i2) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(c7201i2.m31133g()), f48600i));
            try {
                C7171f3 c7171f3 = (C7171f3) ((InterfaceC7251n0) this.f48602b.m31291a()).mo30581d(bufferedReader, C7171f3.class);
                bufferedReader.close();
                return c7171f3;
            } finally {
            }
        } catch (Throwable th) {
            this.f48601a.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to deserialize the session.", th);
            return null;
        }
    }

    /* renamed from: k */
    public final C7171f3 m30974k(C7213c c7213c) {
        Iterable iterable = (Iterable) c7213c.f48806c;
        boolean hasNext = iterable.iterator().hasNext();
        SentryAndroidOptions sentryAndroidOptions = this.f48601a;
        if (!hasNext) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Current envelope is empty.", new Object[0]);
            return null;
        }
        C7201i2 c7201i2 = (C7201i2) iterable.iterator().next();
        EnumC7356s2 enumC7356s2 = EnumC7356s2.Session;
        C7225j2 c7225j2 = c7201i2.f48783a;
        if (!enumC7356s2.equals(c7225j2.f48833e)) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Current envelope has a different envelope type %s", c7225j2.f48833e);
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(c7201i2.m31133g()), f48600i));
            try {
                C7171f3 c7171f3 = (C7171f3) ((InterfaceC7251n0) this.f48602b.m31291a()).mo30581d(bufferedReader, C7171f3.class);
                if (c7171f3 != null) {
                    bufferedReader.close();
                    return c7171f3;
                }
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Item of type %s returned null by the parser.", c7225j2.f48833e);
                bufferedReader.close();
                return null;
            } finally {
            }
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Item failed to process.", th);
            return null;
        }
    }

    /* renamed from: l */
    public final boolean m30975l() {
        SentryAndroidOptions sentryAndroidOptions = this.f48601a;
        try {
            return this.f48605e.await(sentryAndroidOptions.getSessionFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Timed out waiting for previous session to flush.", new Object[0]);
            return false;
        }
    }

    /* renamed from: m */
    public final void m30976m(File file, C7171f3 c7171f3) {
        String str = c7171f3.f48703e;
        SentryAndroidOptions sentryAndroidOptions = this.f48601a;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f48600i));
                try {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Overwriting session to offline storage: %s", str);
                    ((InterfaceC7251n0) this.f48602b.m31291a()).mo30580c(c7171f3, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Error writing Session to offline storage: %s", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x021d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01af A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v21, types: [java.lang.String] */
    @Override // io.sentry.cache.InterfaceC7133d
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo30806p(io.sentry.internal.debugmeta.C7213c r27, io.sentry.C6826L r28) {
        /*
            Method dump skipped, instructions count: 1313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.cache.C7132c.mo30806p(io.sentry.internal.debugmeta.c, io.sentry.L):boolean");
    }
}

package io.sentry;

import io.sentry.transport.C7377p;
import io.sentry.util.AbstractC7386b;
import java.io.File;

/* renamed from: io.sentry.O1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C6840O1 {

    /* renamed from: a */
    public final /* synthetic */ ILogger f47512a;

    /* renamed from: b */
    public final /* synthetic */ String f47513b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC7426z f47514c;

    /* renamed from: d */
    public final /* synthetic */ File f47515d;

    public /* synthetic */ C6840O1(ILogger iLogger, String str, AbstractC7426z abstractC7426z, File file) {
        this.f47512a = iLogger;
        this.f47513b = str;
        this.f47514c = abstractC7426z;
        this.f47515d = file;
    }

    /* renamed from: a */
    public final void m30590a() {
        File file = this.f47515d;
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        String str = this.f47513b;
        ILogger iLogger = this.f47512a;
        iLogger.mo30505i(enumC7361t2, "Started processing cached files from %s", str);
        AbstractC7426z abstractC7426z = this.f47514c;
        C7246m3 c7246m3 = abstractC7426z.f49533d;
        ILogger iLogger2 = abstractC7426z.f49531b;
        try {
            iLogger2.mo30505i(enumC7361t2, "Processing dir. %s", file.getAbsolutePath());
            File[] listFiles = file.listFiles(new C7418x(abstractC7426z, 0));
            if (listFiles != null) {
                iLogger2.mo30505i(enumC7361t2, "Processing %d items from cache dir %s", Integer.valueOf(listFiles.length), file.getAbsolutePath());
                int length = listFiles.length;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    File file2 = listFiles[i2];
                    if (file2.isFile()) {
                        String absolutePath = file2.getAbsolutePath();
                        if (!c7246m3.contains(absolutePath)) {
                            C7377p mo30556f = abstractC7426z.f49530a.mo30556f();
                            if (mo30556f != null && mo30556f.m31256e(EnumC7261p.All)) {
                                iLogger2.mo30505i(EnumC7361t2.INFO, "DirectoryProcessor, rate limiting active.", new Object[i]);
                                break;
                            } else {
                                iLogger2.mo30505i(EnumC7361t2.DEBUG, "Processing file: %s", absolutePath);
                                abstractC7426z.mo30447b(file2, AbstractC7386b.m31265f(new C7422y(abstractC7426z.f49532c, abstractC7426z.f49531b, absolutePath, c7246m3)));
                                Thread.sleep(100L);
                            }
                        } else {
                            iLogger2.mo30505i(EnumC7361t2.DEBUG, "File '%s' has already been processed so it will not be processed again.", absolutePath);
                        }
                    } else {
                        iLogger2.mo30505i(EnumC7361t2.DEBUG, "File %s is not a File.", file2.getAbsolutePath());
                    }
                    i2++;
                    i = 0;
                }
            } else {
                iLogger2.mo30505i(EnumC7361t2.ERROR, "Cache dir %s is null or is not a directory.", file.getAbsolutePath());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            iLogger2.mo30503d(EnumC7361t2.INFO, e, "Thread interrupted during processing '%s'", file.getAbsolutePath());
        } catch (Throwable th) {
            iLogger2.mo30503d(EnumC7361t2.ERROR, th, "Failed processing '%s'", file.getAbsolutePath());
        }
        iLogger.mo30505i(EnumC7361t2.DEBUG, "Finished processing cached files from %s", str);
    }
}

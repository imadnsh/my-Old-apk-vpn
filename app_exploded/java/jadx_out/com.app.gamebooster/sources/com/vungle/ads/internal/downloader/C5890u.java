package com.vungle.ads.internal.downloader;

import com.iab.omid.library.vungle.AbstractC3234d;
import com.ironsource.C5087k6;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.load.C5986d;
import com.vungle.ads.internal.model.C6010b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C12994s00;
import p000.E12;
import p000.InterfaceC13254te0;
import p000.Uv2;

/* renamed from: com.vungle.ads.internal.downloader.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5890u {

    /* renamed from: a */
    public final InterfaceC5931a f41681a;

    /* renamed from: b */
    public final PathProvider f41682b;

    /* renamed from: c */
    public final ReentrantLock f41683c;

    /* renamed from: d */
    public final AtomicBoolean f41684d;

    /* renamed from: e */
    public volatile boolean f41685e;

    /* renamed from: f */
    public final LinkedHashSet f41686f;

    /* renamed from: g */
    public volatile C5878i f41687g;

    /* renamed from: h */
    public volatile C5878i f41688h;

    /* renamed from: i */
    public final HashMap f41689i;

    public C5890u(InterfaceC5931a interfaceC5931a, PathProvider pathProvider) {
        AbstractC10379bz0.m10865q(interfaceC5931a, "executors");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        this.f41681a = interfaceC5931a;
        this.f41682b = pathProvider;
        this.f41683c = new ReentrantLock();
        this.f41684d = new AtomicBoolean(false);
        this.f41686f = new LinkedHashSet();
        this.f41689i = new HashMap();
    }

    /* renamed from: a */
    public static String m27671a(String str) {
        Object m34972o;
        AbstractC10379bz0.m10865q(str, "url");
        try {
            String path = new URI(str).getPath();
            AbstractC10379bz0.m10864p(path, "URI(url).path");
            List m35613Y0 = AbstractC13814x12.m35613Y0(AbstractC13814x12.m35629o1(path, IOUtils.DIR_SEPARATOR_UNIX), new char[]{IOUtils.DIR_SEPARATOR_UNIX});
            m34972o = m35613Y0.size() >= 2 ? AbstractC8207tz.m34802X0(AbstractC8207tz.m34821q1(2, m35613Y0), "_", null, null, null, 62) : null;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return (String) (m34972o instanceof C11411iI1 ? null : m34972o);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0038 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m27680b(java.util.Map r12) {
        /*
            r11 = this;
            java.lang.String r0 = "vmTemplates"
            p000.AbstractC10379bz0.m10865q(r12, r0)
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto Ld
            goto Le4
        Ld:
            boolean r0 = r11.f41685e
            if (r0 == 0) goto L13
            goto Le4
        L13:
            com.vungle.ads.internal.util.PathProvider r0 = r11.f41682b
            java.io.File r1 = r0.getVmDir()
            r2 = 0
            java.lang.String r0 = r1.getCanonicalPath()     // Catch: java.io.IOException -> L20
            r3 = r0
            goto L21
        L20:
            r3 = r2
        L21:
            java.util.Set r12 = r12.entrySet()
            com.vungle.ads.internal.downloader.r r0 = new com.vungle.ads.internal.downloader.r
            r0.<init>()
            java.util.List r12 = p000.AbstractC8207tz.m34819o1(r0, r12)
            r0 = 10
            java.util.List r12 = p000.AbstractC8207tz.m34820p1(r12, r0)
            java.util.Iterator r12 = r12.iterator()
        L38:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Le4
            java.lang.Object r0 = r12.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            boolean r0 = r11.f41685e
            if (r0 == 0) goto L51
            goto Le4
        L51:
            java.lang.String r0 = "url"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            java.lang.String r0 = "vmDir"
            p000.AbstractC10379bz0.m10865q(r1, r0)
            java.lang.String r4 = m27671a(r5)
            java.lang.String r6 = "TemplateDownloadManager"
            if (r4 != 0) goto L64
            goto L9e
        L64:
            java.io.File r0 = new java.io.File
            r0.<init>(r1, r4)
            if (r3 != 0) goto L72
            java.lang.String r7 = r1.getCanonicalPath()     // Catch: java.io.IOException -> L70
            goto L73
        L70:
            r0 = move-exception
            goto La0
        L72:
            r7 = r3
        L73:
            java.lang.String r8 = r0.getCanonicalPath()     // Catch: java.io.IOException -> L70
            java.lang.String r9 = "file.canonicalPath"
            p000.AbstractC10379bz0.m10864p(r8, r9)     // Catch: java.io.IOException -> L70
            java.lang.String r9 = "dirCanonical"
            p000.AbstractC10379bz0.m10864p(r7, r9)     // Catch: java.io.IOException -> L70
            r9 = 0
            boolean r7 = p000.E12.m1735v0(r8, r7, r9)     // Catch: java.io.IOException -> L70
            if (r7 != 0) goto Lb9
            boolean r0 = com.vungle.ads.internal.util.AbstractC6364w.f42790a     // Catch: java.io.IOException -> L70
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L70
            r0.<init>()     // Catch: java.io.IOException -> L70
            java.lang.String r7 = "Template file path escapes vmDir: "
            r0.append(r7)     // Catch: java.io.IOException -> L70
            r0.append(r4)     // Catch: java.io.IOException -> L70
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L70
            com.vungle.ads.internal.util.AbstractC6363v.m28588b(r6, r0)     // Catch: java.io.IOException -> L70
        L9e:
            r0 = r2
            goto Lb9
        La0:
            boolean r7 = com.vungle.ads.internal.util.AbstractC6364w.f42790a
            java.lang.String r7 = "Failed to resolve canonical path for template: "
            java.lang.String r8 = ", error: "
            java.lang.StringBuilder r4 = p000.AbstractC0804Lz.m4597n(r7, r4, r8)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            com.vungle.ads.internal.util.AbstractC6363v.m28588b(r6, r0)
            goto L9e
        Lb9:
            if (r0 != 0) goto Lbd
            goto L38
        Lbd:
            boolean r4 = com.vungle.ads.internal.util.AbstractC6364w.f42790a
            java.lang.String r4 = "Pre-downloading template: "
            java.lang.String r4 = r4.concat(r5)
            com.vungle.ads.internal.util.AbstractC6363v.m28583a(r6, r4)
            java.lang.String r6 = r0.getAbsolutePath()
            java.lang.String r0 = "templateFile.absolutePath"
            p000.AbstractC10379bz0.m10864p(r6, r0)
            com.vungle.ads.internal.downloader.k r7 = com.vungle.ads.internal.downloader.EnumC5880k.LOWEST
            com.vungle.ads.internal.downloader.s r10 = new com.vungle.ads.internal.downloader.s
            r10.<init>(r5)
            com.vungle.ads.internal.downloader.p r9 = new com.vungle.ads.internal.downloader.p
            r9.<init>(r11)
            r8 = 0
            r4 = r11
            r4.m27677a(r5, r6, r7, r8, r9, r10)
            goto L38
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.downloader.C5890u.m27680b(java.util.Map):void");
    }

    /* renamed from: a */
    public final void m27679a(Set set) {
        AbstractC10379bz0.m10865q(set, "fileNames");
        ReentrantLock reentrantLock = this.f41683c;
        reentrantLock.lock();
        try {
            this.f41686f.addAll(set);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: a */
    public static void m27673a(C5890u c5890u, String str, String str2, C6362u c6362u, C5986d c5986d) {
        EnumC5880k enumC5880k = EnumC5880k.CRITICAL;
        c5890u.getClass();
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(str2, "localPath");
        AbstractC10379bz0.m10865q(enumC5880k, HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        AbstractC10379bz0.m10865q(c5986d, "callback");
        c5890u.m27677a(str, str2, enumC5880k, c6362u, new C5886q(c5890u), c5986d);
    }

    /* renamed from: a */
    public final void m27677a(String str, String str2, EnumC5880k enumC5880k, C6362u c6362u, InterfaceC13254te0 interfaceC13254te0, Function1 function1) {
        boolean z;
        boolean z2;
        ReentrantLock reentrantLock;
        Collection collection = C12994s00.f56619a;
        boolean z3 = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("TemplateDownloadManager", "Requesting template: " + str);
        if (this.f41685e) {
            function1.invoke(new C11574jI1(AbstractC13426uh0.m34972o(new Exception("TemplateDownloadManager is stopped"))));
            return;
        }
        File file = new File(str2);
        String name = file.getName();
        this.f41683c.lock();
        try {
            boolean z4 = false;
            if (this.f41685e) {
                z2 = false;
                z = false;
                z4 = true;
            } else {
                LinkedHashSet linkedHashSet = this.f41686f;
                AbstractC10379bz0.m10864p(name, C5087k6.c.f35393b);
                linkedHashSet.add(name);
                if (file.exists()) {
                    z2 = true;
                    z = false;
                } else {
                    List list = (List) this.f41689i.get(str);
                    if (list != null) {
                        list.add(function1);
                        z2 = false;
                        z = false;
                    } else {
                        this.f41689i.put(str, Uv2.m7487V(function1));
                        z = true;
                        z2 = false;
                    }
                }
            }
            if (z4) {
                function1.invoke(new C11574jI1(AbstractC13426uh0.m34972o(new Exception("TemplateDownloadManager is stopped"))));
                return;
            }
            if (z2) {
                AnalyticsClient.INSTANCE.m27575c(Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_CACHE_HIT, 1L, c6362u, str);
                AbstractC6363v.m28583a("TemplateDownloadManager", "Template cache hit: " + str);
                function1.invoke(new C11574jI1(file));
                return;
            }
            if (z) {
                AbstractC6363v.m28583a("TemplateDownloadManager", "Starting template download: " + str);
                C5878i c5878i = (C5878i) interfaceC13254te0.invoke();
                if (c5878i == null) {
                    reentrantLock = this.f41683c;
                    reentrantLock.lock();
                    try {
                        Collection collection2 = (List) this.f41689i.remove(str);
                        if (collection2 != null) {
                            collection = collection2;
                        }
                        reentrantLock.unlock();
                        C11411iI1 m34972o = AbstractC13426uh0.m34972o(new Exception("TemplateDownloadManager is stopped"));
                        Iterator<E> it = ((List) collection).iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(new C11574jI1(m34972o));
                        }
                        return;
                    } finally {
                    }
                }
                File file2 = new File(AbstractC3234d.m17210a(str2, ".tmp"));
                try {
                    String absolutePath = file2.getAbsolutePath();
                    AbstractC10379bz0.m10864p(absolutePath, "tmpFile.absolutePath");
                    c5878i.m27658a(new C5881l(enumC5880k, new C6010b("vmURL", str, absolutePath, true)), new C5889t(this, file2, str2, str));
                } catch (Exception e) {
                    reentrantLock = this.f41683c;
                    reentrantLock.lock();
                    try {
                        Collection collection3 = (List) this.f41689i.remove(str);
                        if (collection3 != null) {
                            collection = collection3;
                        }
                        boolean z5 = this.f41685e;
                        reentrantLock.unlock();
                        C12994s00 c12994s00 = (List) collection;
                        boolean z6 = AbstractC6364w.f42790a;
                        StringBuilder m4597n = AbstractC0804Lz.m4597n("Failed to start template download: ", str, ", error: ");
                        m4597n.append(e.getMessage());
                        AbstractC6363v.m28588b("TemplateDownloadManager", m4597n.toString());
                        if (z5) {
                            return;
                        }
                        C11411iI1 m34972o2 = AbstractC13426uh0.m34972o(e);
                        Iterator<E> it2 = c12994s00.iterator();
                        while (it2.hasNext()) {
                            ((Function1) it2.next()).invoke(new C11574jI1(m34972o2));
                        }
                    } finally {
                    }
                }
            }
        } finally {
        }
    }

    /* renamed from: a */
    public final void m27678a(Map map) {
        if (map == null || map.isEmpty() || this.f41685e) {
            return;
        }
        if (!this.f41684d.compareAndSet(false, true)) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("TemplateDownloadManager", "Initial template cleanup already performed this session, skipping");
            return;
        }
        File[] listFiles = this.f41682b.getVmDir().listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            if (this.f41685e) {
                return;
            }
            String name = file.getName();
            AbstractC10379bz0.m10864p(name, "file.name");
            if (E12.m1724k0(name, ".html", false) && AbstractC13814x12.m35632z0(name, '_') && file.isFile()) {
                ReentrantLock reentrantLock = this.f41683c;
                reentrantLock.lock();
                try {
                    if (!this.f41686f.contains(file.getName())) {
                        try {
                            if (file.delete()) {
                                boolean z2 = AbstractC6364w.f42790a;
                                AbstractC6363v.m28583a("TemplateDownloadManager", "Removed expired template: " + file.getName());
                            } else {
                                boolean z3 = AbstractC6364w.f42790a;
                                AbstractC6363v.m28588b("TemplateDownloadManager", "Failed to delete expired template: " + file.getName());
                            }
                        } catch (Exception e) {
                            boolean z4 = AbstractC6364w.f42790a;
                            AbstractC6363v.m28588b("TemplateDownloadManager", "Error deleting expired template: " + file.getName() + ", error: " + e.getMessage());
                        }
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m27676a() {
        ReentrantLock reentrantLock = this.f41683c;
        reentrantLock.lock();
        try {
            C5878i c5878i = this.f41687g;
            if (c5878i != null) {
                c5878i.m27657a();
            }
            C5878i c5878i2 = this.f41688h;
            if (c5878i2 != null) {
                c5878i2.m27657a();
            }
            this.f41687g = null;
            this.f41688h = null;
            Collection values = this.f41689i.values();
            AbstractC10379bz0.m10864p(values, "inFlight.values");
            ArrayList m35022u0 = AbstractC8272uz.m35022u0(values);
            this.f41689i.clear();
            this.f41686f.clear();
            this.f41685e = true;
            reentrantLock.unlock();
            C11411iI1 m34972o = AbstractC13426uh0.m34972o(new Exception("TemplateDownloadManager is stopped"));
            Iterator it = m35022u0.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(new C11574jI1(m34972o));
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}

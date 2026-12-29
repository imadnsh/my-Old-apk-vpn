package com.vungle.ads.internal.downloader;

import com.iab.omid.library.vungle.AbstractC3234d;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C12994s00;

/* renamed from: com.vungle.ads.internal.downloader.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5889t implements InterfaceC5874e {

    /* renamed from: a */
    public final /* synthetic */ C5890u f41677a;

    /* renamed from: b */
    public final /* synthetic */ File f41678b;

    /* renamed from: c */
    public final /* synthetic */ String f41679c;

    /* renamed from: d */
    public final /* synthetic */ String f41680d;

    public C5889t(C5890u c5890u, File file, String str, String str2) {
        this.f41677a = c5890u;
        this.f41678b = file;
        this.f41679c = str;
        this.f41680d = str2;
    }

    @Override // com.vungle.ads.internal.downloader.InterfaceC5874e
    /* renamed from: a */
    public final void mo27652a(File file, C5881l c5881l) {
        ReentrantLock reentrantLock;
        HashMap hashMap;
        boolean z;
        AbstractC10379bz0.m10865q(file, "file");
        AbstractC10379bz0.m10865q(c5881l, "downloadRequest");
        reentrantLock = this.f41677a.f41683c;
        C5890u c5890u = this.f41677a;
        String str = this.f41680d;
        reentrantLock.lock();
        try {
            hashMap = c5890u.f41689i;
            List list = (List) hashMap.remove(str);
            if (list == null) {
                list = C12994s00.f56619a;
            }
            z = c5890u.f41685e;
            reentrantLock.unlock();
            List list2 = list;
            if (z) {
                this.f41678b.delete();
                return;
            }
            File file2 = new File(this.f41679c);
            if (this.f41678b.renameTo(file2)) {
                boolean z2 = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("Template download succeeded: ");
                m17298a.append(this.f41680d);
                AbstractC6363v.m28583a("TemplateDownloadManager", m17298a.toString());
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(new C11574jI1(file2));
                }
                return;
            }
            this.f41678b.delete();
            if (file2.exists()) {
                boolean z3 = AbstractC6364w.f42790a;
                StringBuilder m17298a2 = AbstractC3251l.m17298a("Template download succeeded: ");
                m17298a2.append(this.f41680d);
                AbstractC6363v.m28583a("TemplateDownloadManager", m17298a2.toString());
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    ((Function1) it2.next()).invoke(new C11574jI1(file2));
                }
                return;
            }
            boolean z4 = AbstractC6364w.f42790a;
            StringBuilder m17298a3 = AbstractC3251l.m17298a("Template download failed to promote: ");
            m17298a3.append(this.f41680d);
            AbstractC6363v.m28588b("TemplateDownloadManager", m17298a3.toString());
            String str2 = this.f41680d;
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                ((Function1) it3.next()).invoke(new C11574jI1(AbstractC13426uh0.m34972o(new Exception(AbstractC3234d.m17210a("Failed to promote template: ", str2)))));
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.vungle.ads.internal.downloader.InterfaceC5874e
    /* renamed from: a */
    public final void mo27651a(C5872c c5872c, C5881l c5881l) {
        ReentrantLock reentrantLock;
        HashMap hashMap;
        boolean z;
        AbstractC10379bz0.m10865q(c5881l, "downloadRequest");
        reentrantLock = this.f41677a.f41683c;
        C5890u c5890u = this.f41677a;
        String str = this.f41680d;
        reentrantLock.lock();
        try {
            hashMap = c5890u.f41689i;
            List list = (List) hashMap.remove(str);
            if (list == null) {
                list = C12994s00.f56619a;
            }
            z = c5890u.f41685e;
            reentrantLock.unlock();
            List list2 = list;
            this.f41678b.delete();
            if (z) {
                return;
            }
            boolean z2 = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Template download failed: ");
            m17298a.append(this.f41680d);
            m17298a.append(", error: ");
            m17298a.append(c5872c.m27646a().getMessage());
            AbstractC6363v.m28588b("TemplateDownloadManager", m17298a.toString());
            C11411iI1 m34972o = AbstractC13426uh0.m34972o(new C5884o(this.f41680d, c5872c));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(new C11574jI1(m34972o));
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}

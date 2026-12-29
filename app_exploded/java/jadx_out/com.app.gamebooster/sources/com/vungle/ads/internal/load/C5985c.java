package com.vungle.ads.internal.load;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.AssetRequestError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.PrivacyIconFallbackError;
import com.vungle.ads.TemplateDownloadError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.downloader.AbstractC5879j;
import com.vungle.ads.internal.downloader.C5872c;
import com.vungle.ads.internal.downloader.C5881l;
import com.vungle.ads.internal.downloader.InterfaceC5874e;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.model.C6010b;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.EnumC6004a;
import com.vungle.ads.internal.platform.AbstractC6201e;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p000.AbstractC10379bz0;
import p000.RunnableC1397V5;

/* renamed from: com.vungle.ads.internal.load.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5985c implements InterfaceC5874e {

    /* renamed from: a */
    public final /* synthetic */ AbstractC5991i f41890a;

    public C5985c(AbstractC5991i abstractC5991i) {
        this.f41890a = abstractC5991i;
    }

    @Override // com.vungle.ads.internal.downloader.InterfaceC5874e
    /* renamed from: a */
    public final void mo27651a(C5872c c5872c, C5881l c5881l) {
        AbstractC10379bz0.m10865q(c5881l, "downloadRequest");
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28588b("BaseAdLoader", "onError called: " + c5872c);
        ((C5934d) this.f41890a.m27855g()).m27772b().execute(new RunnableC1397V5(c5881l, this.f41890a, this, c5872c, 23));
    }

    /* renamed from: a */
    public static final void m27829a(C5881l c5881l, AbstractC5991i abstractC5991i, C5985c c5985c, C5872c c5872c) {
        AtomicBoolean atomicBoolean;
        AtomicLong atomicLong;
        AtomicLong atomicLong2;
        AtomicBoolean atomicBoolean2;
        AbstractC10379bz0.m10865q(c5881l, "$downloadRequest");
        AbstractC10379bz0.m10865q(abstractC5991i, "this$0");
        AbstractC10379bz0.m10865q(c5985c, "this$1");
        C6010b m27662a = c5881l.m27662a();
        if (m27662a.m27883i()) {
            File m27661b = AbstractC5879j.m27661b(abstractC5991i.m27854f().getVmDir());
            if (m27661b != null && m27661b.exists()) {
                c5985c.mo27652a(m27661b, c5881l);
                return;
            }
            new PrivacyIconFallbackError("Failed to inject default privacy icon").setLogEntry$vungle_ads_release(abstractC5991i.m27853e()).logErrorNoReturnValue$vungle_ads_release();
        } else if (m27662a.m27878d()) {
            File m27660a = AbstractC5879j.m27660a(abstractC5991i.m27854f().getVmDir());
            if (m27660a != null && m27660a.exists()) {
                c5985c.mo27652a(m27660a, c5881l);
                return;
            }
            new NativeAssetError("Failed to inject default AI label").setLogEntry$vungle_ads_release(abstractC5991i.m27853e()).logErrorNoReturnValue$vungle_ads_release();
        }
        m27662a.m27875a(EnumC6004a.DOWNLOAD_FAILED);
        atomicBoolean = abstractC5991i.f41917q;
        atomicBoolean.set(false);
        if (m27662a.m27884j()) {
            atomicBoolean2 = abstractC5991i.f41918r;
            atomicBoolean2.set(false);
        }
        StringBuilder m17298a = AbstractC3251l.m17298a("Failed to download assets ");
        m17298a.append(m27662a.m27877c());
        m17298a.append(". error: ");
        m17298a.append(c5872c);
        m17298a.append(" errorType=");
        m17298a.append(AbstractC6201e.m28216a(c5872c != null ? c5872c.m27646a() : null));
        m17298a.append(" proxyEnabled=");
        m17298a.append(AbstractC6201e.m28222e(abstractC5991i.m27852d()));
        m17298a.append(" privateDns=");
        m17298a.append(AbstractC6201e.m28219b(abstractC5991i.m27852d()));
        m17298a.append(" network=");
        m17298a.append(AbstractC6201e.m28215a(abstractC5991i.m27852d()));
        String sb = m17298a.toString();
        (m27662a.m27880f() ? new TemplateDownloadError(sb) : new AssetRequestError(sb)).setLogEntry$vungle_ads_release(abstractC5991i.m27853e()).logErrorNoReturnValue$vungle_ads_release();
        if (m27662a.m27884j()) {
            atomicLong2 = abstractC5991i.f41910j;
            if (atomicLong2.decrementAndGet() <= 0) {
                abstractC5991i.m27845a();
                abstractC5991i.m27846a(new AssetRequestError("Error: Failed to download required assets."));
                return;
            }
        }
        atomicLong = abstractC5991i.f41909i;
        if (atomicLong.decrementAndGet() <= 0) {
            abstractC5991i.m27846a(new AssetRequestError("Error: Failed to download assets."));
        }
    }

    @Override // com.vungle.ads.internal.downloader.InterfaceC5874e
    /* renamed from: a */
    public final void mo27652a(File file, C5881l c5881l) {
        AbstractC10379bz0.m10865q(file, "file");
        AbstractC10379bz0.m10865q(c5881l, "downloadRequest");
        ((C5934d) this.f41890a.m27855g()).m27772b().execute(new RunnableC1397V5(file, this, c5881l, this.f41890a, 22));
    }

    /* renamed from: a */
    public static final void m27830a(File file, C5985c c5985c, C5881l c5881l, AbstractC5991i abstractC5991i) {
        C6003m2 c6003m2;
        C6003m2 c6003m22;
        AtomicLong atomicLong;
        AtomicBoolean atomicBoolean;
        AtomicLong atomicLong2;
        AtomicBoolean atomicBoolean2;
        AtomicBoolean atomicBoolean3;
        AtomicBoolean atomicBoolean4;
        C6003m2 c6003m23;
        C6003m2 c6003m24;
        AbstractC10379bz0.m10865q(file, "$file");
        AbstractC10379bz0.m10865q(c5985c, "this$0");
        AbstractC10379bz0.m10865q(c5881l, "$downloadRequest");
        AbstractC10379bz0.m10865q(abstractC5991i, "this$1");
        if (!file.exists()) {
            c5985c.mo27651a(new C5872c(-1, new IOException("Downloaded file not found!"), 3), c5881l);
            return;
        }
        C6010b m27662a = c5881l.m27662a();
        m27662a.m27874a(file.length());
        m27662a.m27875a(EnumC6004a.DOWNLOAD_SUCCESS);
        if (m27662a.m27880f()) {
            c5881l.m27669g();
            c6003m23 = abstractC5991i.f41921u;
            c6003m23.m27871a(Long.valueOf(file.length()));
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            c6003m24 = abstractC5991i.f41921u;
            analyticsClient.m27570a(c6003m24, abstractC5991i.m27853e(), m27662a.m27877c());
        } else if (m27662a.m27882h()) {
            c6003m2 = abstractC5991i.f41920t;
            c6003m2.m27871a(Long.valueOf(file.length()));
            AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
            c6003m22 = abstractC5991i.f41920t;
            analyticsClient2.m27570a(c6003m22, abstractC5991i.m27853e(), m27662a.m27877c());
        }
        C6071m0 m27851c = abstractC5991i.m27851c();
        if (m27851c != null) {
            m27851c.m27945a(file, m27662a.m27873a());
        }
        if (m27662a.m27880f() && !AbstractC5991i.m27835a(abstractC5991i, m27662a, abstractC5991i.m27851c())) {
            atomicBoolean3 = abstractC5991i.f41917q;
            atomicBoolean3.set(false);
            if (m27662a.m27884j()) {
                atomicBoolean4 = abstractC5991i.f41918r;
                atomicBoolean4.set(false);
            }
        }
        if (m27662a.m27884j()) {
            atomicLong2 = abstractC5991i.f41910j;
            if (atomicLong2.decrementAndGet() <= 0) {
                atomicBoolean2 = abstractC5991i.f41918r;
                if (atomicBoolean2.get()) {
                    AbstractC5991i.m27842h(abstractC5991i);
                } else {
                    abstractC5991i.m27845a();
                    abstractC5991i.m27846a(new AssetRequestError("Failed to download required assets."));
                    return;
                }
            }
        }
        atomicLong = abstractC5991i.f41909i;
        if (atomicLong.decrementAndGet() <= 0) {
            atomicBoolean = abstractC5991i.f41917q;
            if (atomicBoolean.get()) {
                AbstractC5991i.m27834a(abstractC5991i, abstractC5991i.m27850b());
            } else {
                abstractC5991i.m27846a(new AssetRequestError("Failed to download assets."));
            }
        }
    }
}

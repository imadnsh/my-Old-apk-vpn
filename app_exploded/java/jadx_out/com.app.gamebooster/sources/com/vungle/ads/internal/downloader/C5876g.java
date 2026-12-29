package com.vungle.ads.internal.downloader;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.AbstractC6285i;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.vungle.ads.internal.downloader.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5876g extends AbstractC6285i {

    /* renamed from: a */
    public final /* synthetic */ C5878i f41654a;

    /* renamed from: b */
    public final /* synthetic */ C5881l f41655b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC5874e f41656c;

    public C5876g(C5878i c5878i, C5881l c5881l, InterfaceC5874e interfaceC5874e) {
        this.f41654a = c5878i;
        this.f41655b = c5881l;
        this.f41656c = interfaceC5874e;
    }

    @Override // com.vungle.ads.internal.task.AbstractC6285i
    /* renamed from: a */
    public final int mo27654a() {
        return this.f41655b.f41667a.f41666a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5878i c5878i = this.f41654a;
        C5881l c5881l = this.f41655b;
        InterfaceC5874e interfaceC5874e = this.f41656c;
        C5872c m27659b = c5878i.m27659b(c5881l, interfaceC5874e);
        while (true) {
            if (m27659b != null) {
                if (!c5881l.f41671e.get()) {
                    if (c5881l.f41672f.get() >= c5881l.f41670d) {
                        boolean z = AbstractC6364w.f42790a;
                        StringBuilder m17298a = AbstractC3251l.m17298a("Max retry attempts reached (");
                        m17298a.append(c5881l.f41670d);
                        m17298a.append(')');
                        AbstractC6363v.m28583a("AssetDownloader", m17298a.toString());
                        break;
                    }
                    if (!AbstractC5870a.m27645a(m27659b)) {
                        boolean z2 = AbstractC6364w.f42790a;
                        StringBuilder m17298a2 = AbstractC3251l.m17298a("Error reason ");
                        m17298a2.append(m27659b.f41650c);
                        m17298a2.append(" is not retryable");
                        AbstractC6363v.m28583a("AssetDownloader", m17298a2.toString());
                        break;
                    }
                    c5881l.f41672f.incrementAndGet();
                    c5881l.m27663a("Error: " + m27659b.f41649b.getMessage() + ", Code: " + m27659b.f41648a + ", Reason: " + m27659b.f41650c);
                    boolean z3 = AbstractC6364w.f42790a;
                    StringBuilder m17298a3 = AbstractC3251l.m17298a("Download failed, retrying immediately. Attempt ");
                    m17298a3.append(c5881l.f41672f.get());
                    m17298a3.append(IOUtils.DIR_SEPARATOR_UNIX);
                    m17298a3.append(c5881l.f41670d);
                    m17298a3.append(". URL: ");
                    m17298a3.append(c5881l.f41668b.f41947b);
                    m17298a3.append(", Error: ");
                    m17298a3.append(m27659b.f41649b.getMessage());
                    AbstractC6363v.m28589c("AssetDownloader", m17298a3.toString());
                    m27659b = c5878i.m27659b(c5881l, interfaceC5874e);
                } else {
                    boolean z4 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28583a("AssetDownloader", "Download cancelled, not retrying");
                    break;
                }
            } else {
                break;
            }
        }
        if (m27659b != null) {
            boolean z5 = AbstractC6364w.f42790a;
            StringBuilder m17298a4 = AbstractC3251l.m17298a("Download failed after ");
            m17298a4.append(c5881l.f41672f.get() + 1);
            m17298a4.append(" attempts. URL: ");
            m17298a4.append(c5881l.f41668b.f41947b);
            m17298a4.append(". Retry history: ");
            m17298a4.append(c5881l.m27666d());
            AbstractC6363v.m28588b("AssetDownloader", m17298a4.toString());
            if (c5881l.f41672f.get() > 0) {
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS;
                C6362u c6362u = c5881l.f41669c;
                StringBuilder m17298a5 = AbstractC3251l.m17298a("retryCount=");
                m17298a5.append(c5881l.f41672f.get());
                m17298a5.append(" url=");
                m17298a5.append(c5881l.f41668b.f41947b);
                analyticsClient.m27575c(sDKMetricType, 2L, c6362u, m17298a5.toString());
            }
            if (interfaceC5874e != null) {
                interfaceC5874e.mo27651a(m27659b, c5881l);
            }
        }
        c5878i.f41661d.remove(c5881l);
    }
}

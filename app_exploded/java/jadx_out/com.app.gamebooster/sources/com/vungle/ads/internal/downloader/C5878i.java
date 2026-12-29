package com.vungle.ads.internal.downloader;

import com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.util.PathProvider;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.RealResponseBody;
import okio.GzipSource;
import okio.Okio;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.RunnableC12808qs1;

/* renamed from: com.vungle.ads.internal.downloader.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5878i implements InterfaceC5883n {

    /* renamed from: a */
    public final C5940j f41658a;

    /* renamed from: b */
    public final PathProvider f41659b;

    /* renamed from: c */
    public final Lazy f41660c;

    /* renamed from: d */
    public final CopyOnWriteArrayList f41661d;

    public C5878i(C5940j c5940j, PathProvider pathProvider) {
        AbstractC10379bz0.m10865q(c5940j, "downloadExecutor");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        this.f41658a = c5940j;
        this.f41659b = pathProvider;
        this.f41660c = AbstractC13019s81.m34078U(new C5877h(this));
        this.f41661d = new CopyOnWriteArrayList();
    }

    /* renamed from: a */
    public final void m27658a(C5881l c5881l, InterfaceC5874e interfaceC5874e) {
        this.f41661d.add(c5881l);
        this.f41658a.m27785a(new C5876g(this, c5881l, interfaceC5874e), new RunnableC12808qs1(this, c5881l, interfaceC5874e, 22));
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x022f, code lost:
    
        r10.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0237, code lost:
    
        if (r6.m27649a() != 1) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0239, code lost:
    
        r6.m27650a(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0241, code lost:
    
        if (com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge.okhttp3Response_body(r15) == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0243, code lost:
    
        r0 = com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge.okhttp3Response_body(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0247, code lost:
    
        if (r0 == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0249, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x024c, code lost:
    
        r14.cancel();
        com.vungle.ads.internal.util.AbstractC6357p.m28542a(r10);
        com.vungle.ads.internal.util.AbstractC6357p.m28542a(r8);
        r0 = com.vungle.ads.internal.util.AbstractC6364w.f42790a;
        r0 = com.iab.omid.library.vungle.internal.AbstractC3251l.m17298a("download status: ");
        r0.append(r6.m27649a());
        com.vungle.ads.internal.util.AbstractC6363v.m28583a("AssetDownloader", r0.toString());
        r5 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0304 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02e0  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.vungle.ads.internal.downloader.C5872c m27659b(com.vungle.ads.internal.downloader.C5881l r22, com.vungle.ads.internal.downloader.InterfaceC5874e r23) {
        /*
            Method dump skipped, instructions count: 915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.downloader.C5878i.m27659b(com.vungle.ads.internal.downloader.l, com.vungle.ads.internal.downloader.e):com.vungle.ads.internal.downloader.c");
    }

    /* renamed from: a */
    public static final void m27656a(C5878i c5878i, C5881l c5881l, InterfaceC5874e interfaceC5874e) {
        AbstractC10379bz0.m10865q(c5878i, "this$0");
        c5878i.f41661d.remove(c5881l);
        C5872c c5872c = new C5872c(-1, new OutOfMemory("Failed to execute download request: " + c5881l.m27662a().m27877c()), 4);
        if (interfaceC5874e != null) {
            interfaceC5874e.mo27651a(c5872c, c5881l);
        }
    }

    /* renamed from: a */
    public final void m27657a() {
        for (C5881l c5881l : this.f41661d) {
            if (c5881l != null && !c5881l.f41671e.get()) {
                c5881l.f41671e.set(true);
            }
        }
        this.f41661d.clear();
    }

    /* renamed from: a */
    public static ResponseBody m27655a(Response response) {
        ResponseBody okhttp3Response_body = LiftoffMonetizeNetworkBridge.okhttp3Response_body(response);
        if (!"gzip".equalsIgnoreCase(Response.header$default(response, "Content-Encoding", null, 2, null)) || okhttp3Response_body == null) {
            return okhttp3Response_body;
        }
        return new RealResponseBody(Response.header$default(response, "Content-Type", null, 2, null), -1L, Okio.buffer(new GzipSource(LiftoffMonetizeNetworkBridge.retrofitExceptionCatchingRequestBody_source(okhttp3Response_body))));
    }
}

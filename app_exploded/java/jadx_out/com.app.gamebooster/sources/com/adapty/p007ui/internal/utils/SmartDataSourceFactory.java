package com.adapty.p007ui.internal.utils;

import android.content.Context;
import android.net.Uri;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C0455Gs;
import p000.C13157t00;
import p000.C8498yO;
import p000.InterfaceC0255Ds;
import p000.InterfaceC0826MJ;
import p000.InterfaceC0955OJ;
import p000.InterfaceC13416ud2;
import p000.S60;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/SmartDataSourceFactory;", "LMJ;", "Landroid/content/Context;", "context", "LDs;", "cache", "<init>", "(Landroid/content/Context;LDs;)V", "LOJ;", "createDataSource", "()LOJ;", "Landroid/content/Context;", "LyO;", "httpFactory", "LyO;", "LGs;", "cacheFactory", "LGs;", "adapty-ui-video_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SmartDataSourceFactory implements InterfaceC0826MJ {
    private final C0455Gs cacheFactory;
    private final Context context;
    private final C8498yO httpFactory;

    public SmartDataSourceFactory(Context context, InterfaceC0255Ds interfaceC0255Ds) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(interfaceC0255Ds, "cache");
        this.context = context;
        C8498yO c8498yO = new C8498yO();
        c8498yO.f61093d = true;
        this.httpFactory = c8498yO;
        C0455Gs c0455Gs = new C0455Gs();
        c0455Gs.f5317b = new S60();
        c0455Gs.f5316a = interfaceC0255Ds;
        c0455Gs.f5318c = c8498yO;
        c0455Gs.f5319d = 2;
        this.cacheFactory = c0455Gs;
    }

    @Override // p000.InterfaceC0826MJ
    public InterfaceC0955OJ createDataSource() {
        return new InterfaceC0955OJ() { // from class: com.adapty.ui.internal.utils.SmartDataSourceFactory$createDataSource$1
            private InterfaceC0955OJ actual;
            private final List<InterfaceC13416ud2> transferListeners = new ArrayList();

            @Override // p000.InterfaceC0955OJ
            public void addTransferListener(InterfaceC13416ud2 transferListener) {
                AbstractC10379bz0.m10865q(transferListener, "transferListener");
                this.transferListeners.add(transferListener);
            }

            @Override // p000.InterfaceC0955OJ
            public void close() {
                InterfaceC0955OJ interfaceC0955OJ = this.actual;
                if (interfaceC0955OJ != null) {
                    interfaceC0955OJ.close();
                }
            }

            @Override // p000.InterfaceC0955OJ
            public Map<String, List<String>> getResponseHeaders() {
                InterfaceC0955OJ interfaceC0955OJ = this.actual;
                Map<String, List<String>> responseHeaders = interfaceC0955OJ != null ? interfaceC0955OJ.getResponseHeaders() : null;
                return responseHeaders == null ? C13157t00.f57499a : responseHeaders;
            }

            @Override // p000.InterfaceC0955OJ
            public Uri getUri() {
                InterfaceC0955OJ interfaceC0955OJ = this.actual;
                if (interfaceC0955OJ != null) {
                    return interfaceC0955OJ.getUri();
                }
                return null;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x003d, code lost:
            
                if (r0.equals(com.safedk.android.analytics.brandsafety.creatives.C5614g.f40092e) == false) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:6:0x0020, code lost:
            
                if (r0.equals("https") == false) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x0040, code lost:
            
                r0 = r3.this$0.cacheFactory;
                r0 = r0.createDataSource();
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:11:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00a1 A[RETURN] */
            @Override // p000.InterfaceC0955OJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public long open(p000.C1221SJ r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "dataSpec"
                    p000.AbstractC10379bz0.m10865q(r4, r0)
                    android.net.Uri r0 = r4.f13780a
                    java.lang.String r1 = "dataSpec.uri"
                    p000.AbstractC10379bz0.m10864p(r0, r1)
                    java.lang.String r0 = r0.getScheme()
                    if (r0 == 0) goto L70
                    int r1 = r0.hashCode()
                    switch(r1) {
                        case -368816979: goto L5b;
                        case 3143036: goto L4b;
                        case 3213448: goto L37;
                        case 93121264: goto L23;
                        case 99617003: goto L1a;
                        default: goto L19;
                    }
                L19:
                    goto L70
                L1a:
                    java.lang.String r1 = "https"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L40
                    goto L70
                L23:
                    java.lang.String r1 = "asset"
                    boolean r0 = r0.equals(r1)
                    if (r0 == 0) goto L70
                    wi r0 = new wi
                    com.adapty.ui.internal.utils.SmartDataSourceFactory r1 = com.adapty.p007ui.internal.utils.SmartDataSourceFactory.this
                    android.content.Context r1 = com.adapty.p007ui.internal.utils.SmartDataSourceFactory.access$getContext$p(r1)
                    r0.<init>(r1)
                    goto L7a
                L37:
                    java.lang.String r1 = "http"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L40
                    goto L70
                L40:
                    com.adapty.ui.internal.utils.SmartDataSourceFactory r0 = com.adapty.p007ui.internal.utils.SmartDataSourceFactory.this
                    Gs r0 = com.adapty.p007ui.internal.utils.SmartDataSourceFactory.access$getCacheFactory$p(r0)
                    Hs r0 = r0.createDataSource()
                    goto L7a
                L4b:
                    java.lang.String r1 = "file"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L54
                    goto L70
                L54:
                    T60 r0 = new T60
                    r1 = 0
                    r0.<init>(r1)
                    goto L7a
                L5b:
                    java.lang.String r1 = "android.resource"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L64
                    goto L70
                L64:
                    ly1 r0 = new ly1
                    com.adapty.ui.internal.utils.SmartDataSourceFactory r1 = com.adapty.p007ui.internal.utils.SmartDataSourceFactory.this
                    android.content.Context r1 = com.adapty.p007ui.internal.utils.SmartDataSourceFactory.access$getContext$p(r1)
                    r0.<init>(r1)
                    goto L7a
                L70:
                    com.adapty.ui.internal.utils.SmartDataSourceFactory r0 = com.adapty.p007ui.internal.utils.SmartDataSourceFactory.this
                    Gs r0 = com.adapty.p007ui.internal.utils.SmartDataSourceFactory.access$getCacheFactory$p(r0)
                    Hs r0 = r0.createDataSource()
                L7a:
                    r3.actual = r0
                    java.util.List<ud2> r0 = r3.transferListeners
                    java.lang.Iterable r0 = (java.lang.Iterable) r0
                    java.util.Iterator r0 = r0.iterator()
                L84:
                    boolean r1 = r0.hasNext()
                    if (r1 == 0) goto L98
                    java.lang.Object r1 = r0.next()
                    ud2 r1 = (p000.InterfaceC13416ud2) r1
                    OJ r2 = r3.actual
                    if (r2 == 0) goto L84
                    r2.addTransferListener(r1)
                    goto L84
                L98:
                    OJ r0 = r3.actual
                    if (r0 == 0) goto La1
                    long r0 = r0.open(r4)
                    return r0
                La1:
                    r0 = -1
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.utils.SmartDataSourceFactory$createDataSource$1.open(SJ):long");
            }

            @Override // androidx.media3.common.DataReader
            public int read(byte[] buffer, int offset, int length) {
                AbstractC10379bz0.m10865q(buffer, "buffer");
                InterfaceC0955OJ interfaceC0955OJ = this.actual;
                if (interfaceC0955OJ != null) {
                    return interfaceC0955OJ.read(buffer, offset, length);
                }
                return -1;
            }
        };
    }
}

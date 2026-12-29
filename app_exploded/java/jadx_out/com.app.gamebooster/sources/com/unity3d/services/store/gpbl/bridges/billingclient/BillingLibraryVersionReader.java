package com.unity3d.services.store.gpbl.bridges.billingclient;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C10428cG1;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m32050d2 = {"Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;", "", "classLoader", "Ljava/lang/ClassLoader;", "<init>", "(Ljava/lang/ClassLoader;)V", "read", "", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BillingLibraryVersionReader {
    private static final String BILLING_CLIENT = "billing";
    private static final String BILLING_PROPERTIES = "billing.properties";
    private static final String CLIENT_KEY = "client";
    private static final String VERSION_KEY = "version";
    private final ClassLoader classLoader;
    private static final C10428cG1 VERSION_PATTERN = new C10428cG1("\\d+(\\.\\d+)*");

    /* JADX WARN: Multi-variable type inference failed */
    public BillingLibraryVersionReader() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        if (r3 != false) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [cG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String read() {
        /*
            r5 = this;
            r0 = 0
            java.lang.ClassLoader r1 = r5.classLoader     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            java.lang.String r2 = "billing.properties"
            java.util.Enumeration r1 = r1.getResources(r2)     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            java.util.ArrayList r1 = java.util.Collections.list(r1)     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = "list(...)"
            p000.AbstractC10379bz0.m10864p(r1, r2)     // Catch: java.lang.Throwable -> L17
            goto L1f
        L17:
            r1 = move-exception
            goto L1b
        L19:
            r1 = r0
            goto L1f
        L1b:
            iI1 r1 = p000.AbstractC13426uh0.m34972o(r1)
        L1f:
            boolean r2 = r1 instanceof p000.C11411iI1
            if (r2 == 0) goto L24
            r1 = r0
        L24:
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L29
            return r0
        L29:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L2f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L98
            java.lang.Object r2 = r1.next()
            java.net.URL r2 = (java.net.URL) r2
            java.util.Properties r3 = new java.util.Properties     // Catch: java.lang.Throwable -> L6d
            r3.<init>()     // Catch: java.lang.Throwable -> L6d
            java.io.InputStream r2 = r2.openStream()     // Catch: java.lang.Throwable -> L6d
            r3.load(r2)     // Catch: java.lang.Throwable -> L83
            p000.AbstractC8978Ga2.m2713q(r2, r0)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r2 = "version"
            java.lang.String r2 = r3.getProperty(r2)     // Catch: java.lang.Throwable -> L6d
            if (r2 == 0) goto L81
            java.lang.CharSequence r2 = p000.AbstractC13814x12.m35628n1(r2)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L6d
            if (r2 == 0) goto L81
            java.lang.String r4 = "client"
            java.lang.String r3 = r3.getProperty(r4)     // Catch: java.lang.Throwable -> L6d
            if (r3 == 0) goto L6f
            java.lang.CharSequence r3 = p000.AbstractC13814x12.m35628n1(r3)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L6d
            goto L70
        L6d:
            r2 = move-exception
            goto L8a
        L6f:
            r3 = r0
        L70:
            java.lang.String r4 = "billing"
            boolean r3 = p000.AbstractC10379bz0.m10859k(r3, r4)     // Catch: java.lang.Throwable -> L6d
            if (r3 == 0) goto L81
            cG1 r3 = com.unity3d.services.store.gpbl.bridges.billingclient.BillingLibraryVersionReader.VERSION_PATTERN     // Catch: java.lang.Throwable -> L6d
            boolean r3 = r3.m11017c(r2)     // Catch: java.lang.Throwable -> L6d
            if (r3 == 0) goto L81
            goto L8e
        L81:
            r2 = r0
            goto L8e
        L83:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L85
        L85:
            r4 = move-exception
            p000.AbstractC8978Ga2.m2713q(r2, r3)     // Catch: java.lang.Throwable -> L6d
            throw r4     // Catch: java.lang.Throwable -> L6d
        L8a:
            iI1 r2 = p000.AbstractC13426uh0.m34972o(r2)
        L8e:
            boolean r3 = r2 instanceof p000.C11411iI1
            if (r3 == 0) goto L93
            r2 = r0
        L93:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L2f
            r0 = r2
        L98:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.store.gpbl.bridges.billingclient.BillingLibraryVersionReader.read():java.lang.String");
    }

    public BillingLibraryVersionReader(ClassLoader classLoader) {
        this.classLoader = classLoader;
    }

    public /* synthetic */ BillingLibraryVersionReader(ClassLoader classLoader, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BillingLibraryVersionReader.class.getClassLoader() : classLoader);
    }
}

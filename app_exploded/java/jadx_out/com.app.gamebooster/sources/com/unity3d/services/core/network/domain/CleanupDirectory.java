package com.unity3d.services.core.network.domain;

import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC13386uQ1;
import p000.AbstractC8207tz;
import p000.B70;
import p000.C0307Eg;
import p000.C0840MX;
import p000.C12734qQ1;
import p000.C12994s00;
import p000.C14037yQ1;
import p000.C70;
import p000.U70;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m32050d2 = {"Lcom/unity3d/services/core/network/domain/CleanupDirectory;", "", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/ads/core/log/Logger;)V", "Ljava/io/File;", "directory", "", "sizeLimitMb", "", "ageLimitMs", "LTi2;", "invoke", "(Ljava/io/File;IJ)V", "Lcom/unity3d/ads/core/log/Logger;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CleanupDirectory {
    private final Logger logger;

    public CleanupDirectory(Logger logger) {
        AbstractC10379bz0.m10865q(logger, "logger");
        this.logger = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair invoke$lambda$3(Pair pair, File file) {
        AbstractC10379bz0.m10865q(pair, "<destruct>");
        AbstractC10379bz0.m10865q(file, "file");
        return new Pair(Long.valueOf(((Number) pair.f51157a).longValue() - file.length()), AbstractC8207tz.m34811g1((List) pair.f51158b, file));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.util.List] */
    public final void invoke(File directory, int sizeLimitMb, long ageLimitMs) {
        ?? r12;
        AbstractC10379bz0.m10865q(directory, "directory");
        if (!directory.exists() || !directory.isDirectory()) {
            this.logger.debug("Directory does not exist or is not a directory: " + directory + ", nothing to clean up.");
            return;
        }
        U70 m34892i0 = AbstractC13386uQ1.m34892i0(new B70(0, directory, C70.f1604a), CleanupDirectory$invoke$cachedFiles$1.INSTANCE);
        C0840MX c0840mx = new C0840MX(m34892i0);
        long j = 0;
        long j2 = 0;
        while (c0840mx.hasNext()) {
            j2 += ((File) c0840mx.next()).length();
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C0840MX c0840mx2 = new C0840MX(m34892i0);
        while (c0840mx2.hasNext()) {
            Object next = c0840mx2.next();
            if (((File) next).lastModified() + ageLimitMs < currentTimeMillis) {
                arrayList.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            j += ((File) it.next()).length();
        }
        long j3 = j2 - j;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).delete();
        }
        long j4 = sizeLimitMb * 1048576;
        if (j3 > j4) {
            Object obj = null;
            C12734qQ1 m10831N = AbstractC10379bz0.m10831N(new C14037yQ1(new Pair(Long.valueOf(j3), C12994s00.f56619a), new B70(2, AbstractC8207tz.m34787I0(arrayList2), new Comparator() { // from class: com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return AbstractC0492HP.m3133q(Long.valueOf(((File) t).lastModified()), Long.valueOf(((File) t2).lastModified()));
                }
            }), new C0307Eg(18), null));
            while (true) {
                if (!m10831N.hasNext()) {
                    break;
                }
                Object next2 = m10831N.next();
                if (((Number) ((Pair) next2).f51157a).longValue() <= j4) {
                    obj = next2;
                    break;
                }
            }
            Pair pair = (Pair) obj;
            if (pair != null && (r12 = (List) pair.f51158b) != 0) {
                arrayList2 = r12;
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                ((File) it3.next()).delete();
            }
        }
    }
}

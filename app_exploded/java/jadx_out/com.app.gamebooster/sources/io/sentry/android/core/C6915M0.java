package io.sentry.android.core;

import io.sentry.InterfaceC7262p0;
import io.sentry.android.core.anr.C6936a;
import java.io.File;
import java.util.Comparator;

/* renamed from: io.sentry.android.core.M0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C6915M0 implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f47747a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f47747a) {
            case 0:
                InterfaceC7262p0 interfaceC7262p0 = (InterfaceC7262p0) obj;
                InterfaceC7262p0 interfaceC7262p02 = (InterfaceC7262p0) obj2;
                if (interfaceC7262p0 == interfaceC7262p02) {
                    return 0;
                }
                int compareTo = interfaceC7262p0.mo31094x().compareTo(interfaceC7262p02.mo31094x());
                return compareTo != 0 ? compareTo : interfaceC7262p0.mo31090t().f48760b.m31148a().compareTo(interfaceC7262p02.mo31090t().f48760b.m31148a());
            case 1:
                return Float.compare((((C6936a) obj).f47887b + 1.0f) * r4.f47891f * r4.f47886a, (((C6936a) obj2).f47887b + 1.0f) * r5.f47891f * r5.f47886a);
            default:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
        }
    }
}

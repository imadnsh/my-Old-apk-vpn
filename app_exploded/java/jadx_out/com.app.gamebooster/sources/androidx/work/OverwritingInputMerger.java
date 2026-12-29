package androidx.work;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8968Fw0;
import p000.C0688KJ;
import p000.C8093sJ;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Landroidx/work/OverwritingInputMerger;", "LFw0;", "<init>", "()V", "work-runtime_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OverwritingInputMerger extends AbstractC8968Fw0 {
    @Override // p000.AbstractC8968Fw0
    /* renamed from: a */
    public final C8093sJ mo2465a(ArrayList arrayList) {
        C0688KJ c0688kj = new C0688KJ(1);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map unmodifiableMap = Collections.unmodifiableMap(((C8093sJ) it.next()).f56879a);
            AbstractC10379bz0.m10864p(unmodifiableMap, "input.keyValueMap");
            linkedHashMap.putAll(unmodifiableMap);
        }
        c0688kj.m4101c(linkedHashMap);
        return c0688kj.m4099a();
    }
}

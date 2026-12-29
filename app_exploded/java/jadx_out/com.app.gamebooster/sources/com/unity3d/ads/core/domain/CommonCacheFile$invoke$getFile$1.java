package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.CacheRepository;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.CommonCacheFile$invoke$getFile$1", m28806f = "CommonCacheFile.kt", m28807l = {36}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m32050d2 = {"<anonymous>", "Lcom/unity3d/ads/core/data/model/CacheResult;"}, m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CommonCacheFile$invoke$getFile$1 extends P32 implements Function1 {
    final /* synthetic */ JSONArray $headers;
    final /* synthetic */ int $intervalMs;
    final /* synthetic */ InterfaceC9040He0 $onProgress;
    final /* synthetic */ int $priority;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ CommonCacheFile this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonCacheFile$invoke$getFile$1(CommonCacheFile commonCacheFile, String str, JSONArray jSONArray, int i, int i2, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.this$0 = commonCacheFile;
        this.$url = str;
        this.$headers = jSONArray;
        this.$priority = i;
        this.$intervalMs = i2;
        this.$onProgress = interfaceC9040He0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new CommonCacheFile$invoke$getFile$1(this.this$0, this.$url, this.$headers, this.$priority, this.$intervalMs, this.$onProgress, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
        return ((CommonCacheFile$invoke$getFile$1) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CacheRepository cacheRepository;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        cacheRepository = this.this$0.cacheRepository;
        String str = this.$url;
        JSONArray jSONArray = this.$headers;
        int i2 = this.$priority;
        int i3 = this.$intervalMs;
        InterfaceC9040He0 interfaceC9040He0 = this.$onProgress;
        this.label = 1;
        Object file = cacheRepository.getFile(str, jSONArray, i2, i3, interfaceC9040He0, this);
        return file == enumC1281TG ? enumC1281TG : file;
    }
}

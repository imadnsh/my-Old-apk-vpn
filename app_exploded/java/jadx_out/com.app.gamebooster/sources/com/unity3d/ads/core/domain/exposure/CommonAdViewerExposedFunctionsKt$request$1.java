package com.unity3d.ads.core.domain.exposure;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.domain.ExecuteAdViewerRequest;
import com.unity3d.services.core.network.model.RequestType;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CommonAdViewerExposedFunctionsKt$request$1 implements ExposedFunction {
    final /* synthetic */ ExecuteAdViewerRequest $executeAdViewerRequest;
    final /* synthetic */ RequestType $type;

    public CommonAdViewerExposedFunctionsKt$request$1(ExecuteAdViewerRequest executeAdViewerRequest, RequestType requestType) {
        this.$executeAdViewerRequest = executeAdViewerRequest;
        this.$type = requestType;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:11:0x002b, B:12:0x0062, B:14:0x006c, B:15:0x007f, B:19:0x006f, B:21:0x0073), top: B:10:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:11:0x002b, B:12:0x0062, B:14:0x006c, B:15:0x007f, B:19:0x006f, B:21:0x0073), top: B:10:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object[] r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$request$1$invoke$1
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$request$1$invoke$1 r0 = (com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$request$1$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$request$1$invoke$1 r0 = new com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$request$1$invoke$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L2f
            goto L62
        L2f:
            r8 = move-exception
            goto La6
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            p000.AbstractC13426uh0.m34954S(r8)
            java.lang.Object r8 = p000.AbstractC7626li.m32303v0(r7)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.String"
            p000.AbstractC10379bz0.m10863o(r8, r2)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r2 = p000.AbstractC7626li.m32263A0(r3, r7)
            java.lang.String r2 = (java.lang.String) r2
            com.unity3d.ads.core.domain.ExecuteAdViewerRequest r4 = r6.$executeAdViewerRequest     // Catch: java.lang.Exception -> La2
            com.unity3d.services.core.network.model.RequestType r5 = r6.$type     // Catch: java.lang.Exception -> La2
            r0.L$0 = r8     // Catch: java.lang.Exception -> La2
            r0.L$1 = r2     // Catch: java.lang.Exception -> La2
            r0.label = r3     // Catch: java.lang.Exception -> La2
            java.lang.Object r7 = r4.invoke(r5, r7, r0)     // Catch: java.lang.Exception -> La2
            if (r7 != r1) goto L5f
            return r1
        L5f:
            r0 = r8
            r8 = r7
            r7 = r2
        L62:
            com.unity3d.services.core.network.model.HttpResponse r8 = (com.unity3d.services.core.network.model.HttpResponse) r8     // Catch: java.lang.Exception -> L2f
            java.lang.Object r1 = r8.getBody()     // Catch: java.lang.Exception -> L2f
            boolean r2 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> L2f
            if (r2 == 0) goto L6f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L2f
            goto L7f
        L6f:
            boolean r2 = r1 instanceof byte[]     // Catch: java.lang.Exception -> L2f
            if (r2 == 0) goto L7e
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Exception -> L2f
            byte[] r1 = (byte[]) r1     // Catch: java.lang.Exception -> L2f
            java.nio.charset.Charset r3 = p000.AbstractC6595fw.f45310a     // Catch: java.lang.Exception -> L2f
            r2.<init>(r1, r3)     // Catch: java.lang.Exception -> L2f
            r1 = r2
            goto L7f
        L7e:
            r1 = 0
        L7f:
            com.unity3d.ads.adplayer.model.OnWebRequestComplete r2 = new com.unity3d.ads.adplayer.model.OnWebRequestComplete     // Catch: java.lang.Exception -> L2f
            java.lang.String r3 = r8.getUrlString()     // Catch: java.lang.Exception -> L2f
            int r4 = r8.getStatusCode()     // Catch: java.lang.Exception -> L2f
            java.lang.Integer r5 = new java.lang.Integer     // Catch: java.lang.Exception -> L2f
            r5.<init>(r4)     // Catch: java.lang.Exception -> L2f
            java.util.Map r8 = r8.getHeaders()     // Catch: java.lang.Exception -> L2f
            org.json.JSONArray r8 = com.unity3d.services.core.network.mapper.HttpResponseHeaderToJSONArrayKt.toResponseHeadersMap(r8)     // Catch: java.lang.Exception -> L2f
            java.lang.Object[] r8 = new java.lang.Object[]{r0, r3, r1, r5, r8}     // Catch: java.lang.Exception -> L2f
            java.util.List r8 = p000.Uv2.m7484S(r8)     // Catch: java.lang.Exception -> L2f
            r2.<init>(r8)     // Catch: java.lang.Exception -> L2f
            return r2
        La2:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r2
        La6:
            com.unity3d.ads.adplayer.model.OnWebRequestFailed r1 = new com.unity3d.ads.adplayer.model.OnWebRequestFailed
            java.lang.String r8 = r8.getMessage()
            if (r8 != 0) goto Lb0
            java.lang.String r8 = ""
        Lb0:
            java.lang.String[] r7 = new java.lang.String[]{r0, r7, r8}
            java.util.List r7 = p000.Uv2.m7484S(r7)
            r1.<init>(r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$request$1.invoke(java.lang.Object[], yF):java.lang.Object");
    }
}

package com.unity3d.ads.core.domain;

import android.util.Base64;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.RequestType;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10949fW0;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.Uv2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidScreenshotUploader$invoke$2", m28806f = "AndroidScreenshotUploader.kt", m28807l = {50, 50}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "", "<anonymous>", "(LSG;)Ljava/lang/Object;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidScreenshotUploader$invoke$2 extends P32 implements Function2 {
    final /* synthetic */ byte[] $bytes;
    final /* synthetic */ String $contentType;
    final /* synthetic */ String $id;
    Object L$0;
    int label;
    final /* synthetic */ AndroidScreenshotUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidScreenshotUploader$invoke$2(AndroidScreenshotUploader androidScreenshotUploader, String str, byte[] bArr, String str2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidScreenshotUploader;
        this.$id = str;
        this.$bytes = bArr;
        this.$contentType = str2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidScreenshotUploader$invoke$2(this.this$0, this.$id, this.$bytes, this.$contentType, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidScreenshotUploader$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Logger logger;
        SessionRepository sessionRepository;
        SessionRepository sessionRepository2;
        HttpClientProvider httpClientProvider;
        Object invoke;
        HttpRequest httpRequest;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                sessionRepository = this.this$0.sessionRepository;
                String encodeToString = Base64.encodeToString(sessionRepository.getSessionToken().m35001r(), 2);
                sessionRepository2 = this.this$0.sessionRepository;
                HttpRequest httpRequest2 = new HttpRequest(sessionRepository2.getGatewayUrl(), "adviewer/screenshots/" + this.$id, RequestType.POST, this.$bytes, AbstractC10949fW0.m29437j0(new Pair("Content-Type", Uv2.m7483R(this.$contentType)), new Pair("uads_session_token", Uv2.m7483R(encodeToString))), null, null, this.$contentType, null, null, 10000, 10000, 10000, 0, false, null, null, 0, 254816, null);
                httpClientProvider = this.this$0.httpClientProvider;
                this.L$0 = httpRequest2;
                this.label = 1;
                invoke = httpClientProvider.invoke(this);
                if (invoke != enumC1281TG) {
                    httpRequest = httpRequest2;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                    return obj;
                }
                HttpRequest httpRequest3 = (HttpRequest) this.L$0;
                AbstractC13426uh0.m34954S(obj);
                httpRequest = httpRequest3;
                invoke = obj;
            }
            this.L$0 = null;
            this.label = 2;
            Object execute$default = HttpClient.DefaultImpls.execute$default((HttpClient) invoke, httpRequest, false, this, 2, null);
            return execute$default == enumC1281TG ? enumC1281TG : execute$default;
        } catch (Exception e) {
            logger = this.this$0.logger;
            logger.error("Screenshot upload failed for " + this.$id, e);
            return Ti2.f14964a;
        }
    }
}

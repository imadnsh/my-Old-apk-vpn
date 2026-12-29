package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C1079QA;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1012PA;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2", m28806f = "AndroidCacheRepository.kt", m28807l = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, Sdk.SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/core/data/model/CacheResult;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/core/data/model/CacheResult;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidCacheRepository$getFileFromRemote$2 extends P32 implements Function2 {
    final /* synthetic */ File $cacheDirectory;
    final /* synthetic */ String $url;
    Object L$0;
    int label;
    final /* synthetic */ AndroidCacheRepository this$0;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2$1", m28806f = "AndroidCacheRepository.kt", m28807l = {Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "<anonymous>", "()V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2$1 */
    public static final class C57481 extends P32 implements Function1 {
        final /* synthetic */ File $cacheDirectory;
        final /* synthetic */ InterfaceC1012PA $fileResult;
        final /* synthetic */ String $filename;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ AndroidCacheRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57481(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, InterfaceC1012PA interfaceC1012PA, InterfaceC8489yF interfaceC8489yF) {
            super(1, interfaceC8489yF);
            this.this$0 = androidCacheRepository;
            this.$cacheDirectory = file;
            this.$filename = str;
            this.$url = str2;
            this.$fileResult = interfaceC1012PA;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
            return new C57481(this.this$0, this.$cacheDirectory, this.$filename, this.$url, this.$fileResult, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
            return ((C57481) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            C57481 c57481;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                AndroidCacheRepository androidCacheRepository = this.this$0;
                File file = this.$cacheDirectory;
                String str = this.$filename;
                String str2 = this.$url;
                this.label = 1;
                c57481 = this;
                obj = AndroidCacheRepository.getRemoteFile$default(androidCacheRepository, file, str, str2, 0, 0, null, c57481, 48, null);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                c57481 = this;
            }
            ((C1079QA) c57481.$fileResult).m32623T((CacheResult) obj);
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidCacheRepository$getFileFromRemote$2(AndroidCacheRepository androidCacheRepository, String str, File file, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidCacheRepository;
        this.$url = str;
        this.$cacheDirectory = file;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidCacheRepository$getFileFromRemote$2(this.this$0, this.$url, this.$cacheDirectory, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidCacheRepository$getFileFromRemote$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        DownloadPriorityQueue downloadPriorityQueue;
        InterfaceC1012PA interfaceC1012PA;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            String filename = this.this$0.getFilename(this.$url);
            C1079QA m1075a = C90.m1075a();
            downloadPriorityQueue = this.this$0.downloadPriorityQueue;
            C57481 c57481 = new C57481(this.this$0, this.$cacheDirectory, filename, this.$url, m1075a, null);
            this.L$0 = m1075a;
            this.label = 1;
            if (downloadPriorityQueue.invoke(0, c57481, this) != enumC1281TG) {
                interfaceC1012PA = m1075a;
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        interfaceC1012PA = (InterfaceC1012PA) this.L$0;
        AbstractC13426uh0.m34954S(obj);
        this.L$0 = null;
        this.label = 2;
        Object m32633s = ((C1079QA) interfaceC1012PA).m32633s(this);
        return m32633s == enumC1281TG ? enumC1281TG : m32633s;
    }
}

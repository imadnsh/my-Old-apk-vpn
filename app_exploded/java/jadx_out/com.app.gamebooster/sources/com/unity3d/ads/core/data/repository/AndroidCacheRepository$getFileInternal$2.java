package com.unity3d.ads.core.data.repository;

import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1012PA;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2", m28806f = "AndroidCacheRepository.kt", m28807l = {102, 109, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/core/data/model/CacheResult;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/core/data/model/CacheResult;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidCacheRepository$getFileInternal$2 extends P32 implements Function2 {
    final /* synthetic */ File $cacheDirectory;
    final /* synthetic */ int $intervalMs;
    final /* synthetic */ InterfaceC9040He0 $onProgress;
    final /* synthetic */ int $priority;
    final /* synthetic */ String $url;
    Object L$0;
    int label;
    final /* synthetic */ AndroidCacheRepository this$0;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1", m28806f = "AndroidCacheRepository.kt", m28807l = {111, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "<anonymous>", "()V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1 */
    public static final class C57491 extends P32 implements Function1 {
        final /* synthetic */ File $cacheDirectory;
        final /* synthetic */ InterfaceC1012PA $fileResult;
        final /* synthetic */ String $filename;
        final /* synthetic */ int $intervalMs;
        final /* synthetic */ InterfaceC9040He0 $onProgress;
        final /* synthetic */ int $priority;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ AndroidCacheRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57491(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, int i, InterfaceC1012PA interfaceC1012PA, int i2, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
            super(1, interfaceC8489yF);
            this.this$0 = androidCacheRepository;
            this.$cacheDirectory = file;
            this.$filename = str;
            this.$url = str2;
            this.$priority = i;
            this.$fileResult = interfaceC1012PA;
            this.$intervalMs = i2;
            this.$onProgress = interfaceC9040He0;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
            return new C57491(this.this$0, this.$cacheDirectory, this.$filename, this.$url, this.$priority, this.$fileResult, this.$intervalMs, this.$onProgress, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
            return ((C57491) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x006c, code lost:
        
            if (r0 == r10) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
        
            return r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
        
            if (r0 == r10) goto L19;
         */
        @Override // p000.AbstractC7556km
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                TG r10 = p000.EnumC1281TG.f14601a
                int r0 = r13.label
                Ti2 r11 = p000.Ti2.f14964a
                r12 = 2
                r1 = 1
                if (r0 == 0) goto L20
                if (r0 == r1) goto L1b
                if (r0 != r12) goto L13
                p000.AbstractC13426uh0.m34954S(r14)
                r0 = r14
                goto L6f
            L13:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1b:
                p000.AbstractC13426uh0.m34954S(r14)
                r0 = r14
                goto L49
            L20:
                p000.AbstractC13426uh0.m34954S(r14)
                com.unity3d.ads.core.data.repository.AndroidCacheRepository r0 = r13.this$0
                com.unity3d.ads.core.data.datasource.CacheDataSource r0 = com.unity3d.ads.core.data.repository.AndroidCacheRepository.access$getLocalCacheDataSource$p(r0)
                java.io.File r2 = r13.$cacheDirectory
                r3 = r2
                java.lang.String r2 = r13.$filename
                r4 = r3
                java.lang.String r3 = r13.$url
                int r5 = r13.$priority
                r6 = r4
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r5)
                r13.label = r1
                r5 = 0
                r1 = r6
                r6 = 0
                r8 = 48
                r9 = 0
                r7 = r13
                java.lang.Object r0 = com.unity3d.ads.core.data.datasource.CacheDataSource.DefaultImpls.getFile$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L49
                goto L6e
            L49:
                com.unity3d.ads.core.data.model.CacheResult r0 = (com.unity3d.ads.core.data.model.CacheResult) r0
                boolean r1 = r0 instanceof com.unity3d.ads.core.data.model.CacheResult.Success
                if (r1 == 0) goto L57
                PA r1 = r13.$fileResult
                QA r1 = (p000.C1079QA) r1
                r1.m32623T(r0)
                return r11
            L57:
                com.unity3d.ads.core.data.repository.AndroidCacheRepository r0 = r13.this$0
                java.io.File r1 = r13.$cacheDirectory
                java.lang.String r2 = r13.$filename
                java.lang.String r3 = r13.$url
                int r4 = r13.$priority
                int r5 = r13.$intervalMs
                He0 r6 = r13.$onProgress
                r13.label = r12
                r7 = r13
                java.lang.Object r0 = com.unity3d.ads.core.data.repository.AndroidCacheRepository.access$getRemoteFile(r0, r1, r2, r3, r4, r5, r6, r7)
                if (r0 != r10) goto L6f
            L6e:
                return r10
            L6f:
                com.unity3d.ads.core.data.model.CacheResult r0 = (com.unity3d.ads.core.data.model.CacheResult) r0
                PA r1 = r13.$fileResult
                QA r1 = (p000.C1079QA) r1
                r1.m32623T(r0)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2.C57491.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidCacheRepository$getFileInternal$2(AndroidCacheRepository androidCacheRepository, String str, File file, int i, int i2, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidCacheRepository;
        this.$url = str;
        this.$cacheDirectory = file;
        this.$priority = i;
        this.$intervalMs = i2;
        this.$onProgress = interfaceC9040He0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidCacheRepository$getFileInternal$2(this.this$0, this.$url, this.$cacheDirectory, this.$priority, this.$intervalMs, this.$onProgress, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidCacheRepository$getFileInternal$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ad A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            r23 = this;
            r7 = r23
            TG r10 = p000.EnumC1281TG.f14601a
            int r0 = r7.label
            r11 = 3
            r12 = 2
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 == r1) goto L26
            if (r0 == r12) goto L1d
            if (r0 != r11) goto L15
            p000.AbstractC13426uh0.m34954S(r24)
            return r24
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1d:
            java.lang.Object r0 = r7.L$0
            PA r0 = (p000.InterfaceC1012PA) r0
            p000.AbstractC13426uh0.m34954S(r24)
            goto L9f
        L26:
            java.lang.Object r0 = r7.L$0
            java.lang.String r0 = (java.lang.String) r0
            p000.AbstractC13426uh0.m34954S(r24)
            r16 = r0
            r0 = r24
            goto L63
        L32:
            p000.AbstractC13426uh0.m34954S(r24)
            com.unity3d.ads.core.data.repository.AndroidCacheRepository r0 = r7.this$0
            java.lang.String r2 = r7.$url
            java.lang.String r2 = r0.getFilename(r2)
            com.unity3d.ads.core.data.repository.AndroidCacheRepository r0 = r7.this$0
            com.unity3d.ads.core.data.datasource.CacheDataSource r0 = com.unity3d.ads.core.data.repository.AndroidCacheRepository.access$getLocalCacheDataSource$p(r0)
            java.io.File r3 = r7.$cacheDirectory
            r4 = r3
            java.lang.String r3 = r7.$url
            int r5 = r7.$priority
            r6 = r4
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r5)
            r7.L$0 = r2
            r7.label = r1
            r5 = 0
            r1 = r6
            r6 = 0
            r8 = 48
            r9 = 0
            java.lang.Object r0 = com.unity3d.ads.core.data.datasource.CacheDataSource.DefaultImpls.getFile$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 != r10) goto L61
            goto Lac
        L61:
            r16 = r2
        L63:
            com.unity3d.ads.core.data.model.CacheResult r0 = (com.unity3d.ads.core.data.model.CacheResult) r0
            boolean r1 = r0 instanceof com.unity3d.ads.core.data.model.CacheResult.Success
            if (r1 == 0) goto L6a
            return r0
        L6a:
            QA r19 = p000.C90.m1075a()
            com.unity3d.ads.core.data.repository.AndroidCacheRepository r0 = r7.this$0
            com.unity3d.ads.core.domain.work.DownloadPriorityQueue r0 = com.unity3d.ads.core.data.repository.AndroidCacheRepository.access$getDownloadPriorityQueue$p(r0)
            int r1 = r7.$priority
            com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1 r13 = new com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1
            com.unity3d.ads.core.data.repository.AndroidCacheRepository r14 = r7.this$0
            java.io.File r15 = r7.$cacheDirectory
            java.lang.String r2 = r7.$url
            int r3 = r7.$intervalMs
            He0 r4 = r7.$onProgress
            r22 = 0
            r18 = r1
            r17 = r2
            r20 = r3
            r21 = r4
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r2 = r18
            r1 = r19
            r7.L$0 = r1
            r7.label = r12
            java.lang.Object r0 = r0.invoke(r2, r13, r7)
            if (r0 != r10) goto L9e
            goto Lac
        L9e:
            r0 = r1
        L9f:
            r1 = 0
            r7.L$0 = r1
            r7.label = r11
            QA r0 = (p000.C1079QA) r0
            java.lang.Object r0 = r0.m32633s(r7)
            if (r0 != r10) goto Lad
        Lac:
            return r10
        Lad:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

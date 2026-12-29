package com.unity3d.ads.core.data.datasource;

import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFileInternal$2", m28806f = "AndroidRemoteCacheDataSource.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.NATIVE_IMAGE_DOWNSAMPLED_VALUE, 79, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/core/data/model/CacheResult;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/core/data/model/CacheResult;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidRemoteCacheDataSource$getFileInternal$2 extends P32 implements Function2 {
    final /* synthetic */ File $cachePath;
    final /* synthetic */ String $fileName;
    final /* synthetic */ int $intervalMs;
    final /* synthetic */ InterfaceC9040He0 $onProgress;
    final /* synthetic */ Integer $priority;
    final /* synthetic */ String $url;
    int I$0;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ AndroidRemoteCacheDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidRemoteCacheDataSource$getFileInternal$2(String str, AndroidRemoteCacheDataSource androidRemoteCacheDataSource, File file, String str2, Integer num, int i, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$url = str;
        this.this$0 = androidRemoteCacheDataSource;
        this.$cachePath = file;
        this.$fileName = str2;
        this.$priority = num;
        this.$intervalMs = i;
        this.$onProgress = interfaceC9040He0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidRemoteCacheDataSource$getFileInternal$2 androidRemoteCacheDataSource$getFileInternal$2 = new AndroidRemoteCacheDataSource$getFileInternal$2(this.$url, this.this$0, this.$cachePath, this.$fileName, this.$priority, this.$intervalMs, this.$onProgress, interfaceC8489yF);
        androidRemoteCacheDataSource$getFileInternal$2.L$0 = obj;
        return androidRemoteCacheDataSource$getFileInternal$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidRemoteCacheDataSource$getFileInternal$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0571, code lost:
    
        if (r7.exists() != false) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0581, code lost:
    
        throw new java.lang.IllegalStateException("Could not delete Etag file after successful download");
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0591, code lost:
    
        r0 = p000.C11574jI1.m31478a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0595, code lost:
    
        if (r0 != null) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x05a0, code lost:
    
        return new com.unity3d.ads.core.data.model.CacheResult.Failure(com.unity3d.ads.core.data.model.CacheError.FILE_STATE_WRONG, com.unity3d.ads.core.data.model.CacheSource.REMOTE, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x05a1, code lost:
    
        r9 = r43.$url;
        r10 = r43.$fileName;
        r0 = r43.this$0.getFileExtensionFromUrl;
        r0 = r0.invoke(r43.$url);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x05b3, code lost:
    
        if (r0 == null) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x05b5, code lost:
    
        r12 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x05b9, code lost:
    
        r13 = r2.f16818a;
        r15 = r5.getProtocol();
        r0 = r43.$priority;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x05c2, code lost:
    
        if (r0 != null) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x05c4, code lost:
    
        r16 = r0.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x05d8, code lost:
    
        return new com.unity3d.ads.core.data.model.CacheResult.Success(new com.unity3d.ads.core.data.model.CachedFile(r9, r10, r11, r12, r13, r15, r16), com.unity3d.ads.core.data.model.CacheSource.REMOTE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x05cb, code lost:
    
        r16 = Integer.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x05b8, code lost:
    
        r12 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x058c, code lost:
    
        throw new java.lang.IllegalStateException("Could not rename temporary file to final file");
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0565, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x058d, code lost:
    
        r4 = p000.AbstractC13426uh0.m34972o(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0438, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0439, code lost:
    
        r29 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x043b, code lost:
    
        r11 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x043e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x043f, code lost:
    
        r28 = r6;
        r29 = r11;
        r6 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0446, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0447, code lost:
    
        r21 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0484, code lost:
    
        r29 = r11;
        r28 = r21;
        r6 = r22;
        r11 = r25;
        r21 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x048f, code lost:
    
        p000.AbstractC8978Ga2.m2713q(r8, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0492, code lost:
    
        p000.AbstractC8978Ga2.m2713q(r15, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0495, code lost:
    
        p000.AbstractC8978Ga2.m2713q(r6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0498, code lost:
    
        r0 = r19;
        r2 = r21;
        r1 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x04a2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x04a3, code lost:
    
        r5 = r11;
        r2 = r21;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x04aa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x04ab, code lost:
    
        r1 = r0;
        r8 = r6;
        r2 = r11;
        r10 = r21;
        r5 = r28;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x04b5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x04b6, code lost:
    
        r1 = r0;
        r8 = r6;
        r2 = r11;
        r10 = r21;
        r5 = r28;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x02b1, code lost:
    
        if (r8 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x038f, code lost:
    
        r27 = r10;
        r10 = new java.lang.Long(r25 + r2.f16818a);
        r5 = new java.lang.Long(r3);
        r1.L$0 = r9;
        r1.L$1 = r11;
        r1.L$2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x03a6, code lost:
    
        r6 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x03a8, code lost:
    
        r1.L$3 = r6;
        r1.L$4 = r2;
        r1.L$5 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x03ae, code lost:
    
        r21 = r2;
        r2 = r44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x03b2, code lost:
    
        r1.L$6 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x03b4, code lost:
    
        r28 = r6;
        r6 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x03b8, code lost:
    
        r1.L$7 = r6;
        r1.L$8 = r0;
        r1.L$9 = r13;
        r1.L$10 = r14;
        r1.L$11 = r15;
        r1.L$12 = r8;
        r22 = r0;
        r1.L$13 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x03ca, code lost:
    
        r29 = r11;
        r27 = r12;
        r11 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x03d0, code lost:
    
        r1.J$0 = r11;
        r1.J$1 = r3;
        r25 = r27;
        r0 = r24;
        r1.I$0 = r0;
        r1.label = 3;
        r5 = r2.invoke(r10, r5, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x03e3, code lost:
    
        r10 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x03e5, code lost:
    
        if (r5 != r10) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x03e8, code lost:
    
        r5 = r14;
        r14 = r22;
        r22 = r6;
        r6 = r0;
        r23 = r11;
        r12 = r27;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0430, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x050b, code lost:
    
        return new com.unity3d.ads.core.data.model.CacheResult.Failure(com.unity3d.ads.core.data.model.CacheError.NETWORK_ERROR, com.unity3d.ads.core.data.model.CacheSource.REMOTE, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0512, code lost:
    
        if (r5.getStatusCode() != 206) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x05e5, code lost:
    
        return new com.unity3d.ads.core.data.model.CacheResult.Failure(com.unity3d.ads.core.data.model.CacheError.NETWORK_ERROR, com.unity3d.ads.core.data.model.CacheSource.REMOTE, null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0545, code lost:
    
        r11 = new java.io.File(r43.$cachePath, r43.$fileName);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0554, code lost:
    
        if (r11.exists() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0564, code lost:
    
        throw new java.lang.IllegalStateException("Final file exists and could not be deleted before overwriting");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x056b, code lost:
    
        if (r1.renameTo(r11) != false) goto L206;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0484 A[EDGE_INSN: B:147:0x0484->B:148:0x0484 BREAK  A[LOOP:0: B:14:0x0364->B:144:0x0456], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x036d A[Catch: all -> 0x044a, TryCatch #8 {all -> 0x044a, blocks: (B:15:0x0364, B:17:0x036d, B:19:0x037e, B:24:0x038f), top: B:14:0x0364 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x050c  */
    /* JADX WARN: Type inference failed for: r11v37, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v27, types: [java.io.Closeable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x03e8 -> B:10:0x03f5). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r44) {
        /*
            Method dump skipped, instructions count: 1523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFileInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

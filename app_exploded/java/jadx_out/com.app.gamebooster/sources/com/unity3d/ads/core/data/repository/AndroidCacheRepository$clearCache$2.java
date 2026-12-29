package com.unity3d.ads.core.data.repository;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2", m28806f = "AndroidCacheRepository.kt", m28807l = {168}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidCacheRepository$clearCache$2 extends P32 implements Function2 {
    long J$0;
    boolean Z$0;
    int label;
    final /* synthetic */ AndroidCacheRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidCacheRepository$clearCache$2(AndroidCacheRepository androidCacheRepository, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidCacheRepository;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidCacheRepository$clearCache$2(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidCacheRepository$clearCache$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01ab A[Catch: Exception -> 0x019b, TryCatch #1 {Exception -> 0x019b, blocks: (B:35:0x0162, B:38:0x0173, B:40:0x017b, B:28:0x01bc, B:41:0x019d, B:42:0x01a2, B:20:0x01a3, B:22:0x01ab, B:24:0x01b1, B:26:0x01b4, B:32:0x01e2, B:33:0x01e7), top: B:34:0x0162 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01e2 A[Catch: Exception -> 0x019b, TryCatch #1 {Exception -> 0x019b, blocks: (B:35:0x0162, B:38:0x0173, B:40:0x017b, B:28:0x01bc, B:41:0x019d, B:42:0x01a2, B:20:0x01a3, B:22:0x01ab, B:24:0x01b1, B:26:0x01b4, B:32:0x01e2, B:33:0x01e7), top: B:34:0x0162 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

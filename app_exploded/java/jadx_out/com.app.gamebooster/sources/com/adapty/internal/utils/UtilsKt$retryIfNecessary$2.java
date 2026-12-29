package com.adapty.internal.utils;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.A90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9094Ie0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.utils.UtilsKt$retryIfNecessary$2", m28806f = "utils.kt", m28807l = {TelnetCommand.SUSP, TelnetCommand.EOR, TelnetCommand.f54357GA, 255}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LA90;", "", "error", "", "attempt", "", "<anonymous>", "(LA90;Ljava/lang/Throwable;J)Z"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UtilsKt$retryIfNecessary$2 extends P32 implements InterfaceC9094Ie0 {
    final /* synthetic */ Function1 $getDelay;
    final /* synthetic */ long $maxAttemptCount;
    int I$0;
    int I$1;
    /* synthetic */ long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$retryIfNecessary$2(long j, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(4, interfaceC8489yF);
        this.$maxAttemptCount = j;
        this.$getDelay = function1;
    }

    public final Object invoke(A90 a90, Throwable th, long j, InterfaceC8489yF interfaceC8489yF) {
        UtilsKt$retryIfNecessary$2 utilsKt$retryIfNecessary$2 = new UtilsKt$retryIfNecessary$2(this.$maxAttemptCount, this.$getDelay, interfaceC8489yF);
        utilsKt$retryIfNecessary$2.L$0 = a90;
        utilsKt$retryIfNecessary$2.L$1 = th;
        utilsKt$retryIfNecessary$2.J$0 = j;
        return utilsKt$retryIfNecessary$2.invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x014a, code lost:
    
        if (r3.waitForInternetConnectivity(r19) == r2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ca, code lost:
    
        if (p000.FB1.m2152Y(r3, r19) == r2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d6, code lost:
    
        if (p000.FB1.m2152Y(2000, r19) == r2) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0151  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.UtilsKt$retryIfNecessary$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // p000.InterfaceC9094Ie0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return invoke((A90) obj, (Throwable) obj2, ((Number) obj3).longValue(), (InterfaceC8489yF) obj4);
    }
}

package com.adapty.internal.utils;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.google.android.gms.ads.RequestConfiguration;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.utils.UtilsKt$recoverOnReachabilityError$1", m28806f = "utils.kt", m28807l = {205}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LA90;", "", "error", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UtilsKt$recoverOnReachabilityError$1 extends P32 implements InterfaceC9040He0 {
    final /* synthetic */ Function1 $nextValue;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$recoverOnReachabilityError$1(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.$nextValue = function1;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        UtilsKt$recoverOnReachabilityError$1 utilsKt$recoverOnReachabilityError$1 = new UtilsKt$recoverOnReachabilityError$1(this.$nextValue, interfaceC8489yF);
        utilsKt$recoverOnReachabilityError$1.L$0 = a90;
        utilsKt$recoverOnReachabilityError$1.L$1 = th;
        return utilsKt$recoverOnReachabilityError$1.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a90 = (A90) this.L$0;
            Throwable th = (Throwable) this.L$1;
            if (!(th instanceof TimeoutException)) {
                if (!(th instanceof AdaptyError)) {
                    throw th;
                }
                AdaptyError adaptyError = (AdaptyError) th;
                if (adaptyError.getAdaptyErrorCode() != AdaptyErrorCode.SERVER_ERROR && !(adaptyError.getOriginalError() instanceof IOException)) {
                    throw th;
                }
            }
            Object invoke = this.$nextValue.invoke(th);
            this.L$0 = null;
            this.label = 1;
            if (a90.emit(invoke, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}

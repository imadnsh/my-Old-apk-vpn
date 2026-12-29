package com.adapty.internal.domain;

import com.adapty.internal.utils.UtilsKt;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$6", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/ValidationResult;", "", "error", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PurchasesInteractor$syncUnsyncedValidateData$6 extends P32 implements InterfaceC9040He0 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PurchasesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchasesInteractor$syncUnsyncedValidateData$6(PurchasesInteractor purchasesInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.this$0 = purchasesInteractor;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        PurchasesInteractor$syncUnsyncedValidateData$6 purchasesInteractor$syncUnsyncedValidateData$6 = new PurchasesInteractor$syncUnsyncedValidateData$6(this.this$0, interfaceC8489yF);
        purchasesInteractor$syncUnsyncedValidateData$6.L$0 = th;
        return purchasesInteractor$syncUnsyncedValidateData$6.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC10122aQ1 interfaceC10122aQ1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        Throwable th = (Throwable) this.L$0;
        interfaceC10122aQ1 = this.this$0.syncValidateDataSemaphore;
        UtilsKt.releaseQuietly(interfaceC10122aQ1);
        throw th;
    }
}

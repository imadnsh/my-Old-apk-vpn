package com.adapty.internal.domain;

import com.adapty.internal.data.models.PurchaseResult;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC7640lu;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/internal/data/models/PurchaseResult;", "purchaseResult", "LTi2;", "invoke", "(Lcom/adapty/internal/data/models/PurchaseResult;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PurchasesInteractor$makePurchase$3$1 extends EI0 implements Function1 {
    final /* synthetic */ InterfaceC7640lu $continuation;

    @Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"", "it", "LTi2;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$makePurchase$3$1$1 */
    public static final class C21681 extends EI0 implements Function1 {
        public static final C21681 INSTANCE = new C21681();

        public C21681() {
            super(1);
        }

        public final void invoke(Throwable th) {
            AbstractC10379bz0.m10865q(th, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchasesInteractor$makePurchase$3$1(InterfaceC7640lu interfaceC7640lu) {
        super(1);
        this.$continuation = interfaceC7640lu;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((PurchaseResult) obj);
        return Ti2.f14964a;
    }

    public final void invoke(PurchaseResult purchaseResult) {
        AbstractC10379bz0.m10865q(purchaseResult, "purchaseResult");
        this.$continuation.mo30168f(purchaseResult, C21681.INSTANCE);
    }
}

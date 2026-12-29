package com.unity3d.ads.core.data.manager;

import com.unity3d.ads.core.data.model.exception.TransactionException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientAdapter;
import com.unity3d.services.store.gpbl.listeners.BillingInitializationListener;
import com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8978Ga2;
import p000.C11037g02;
import p000.C7770nu;
import p000.EnumC1281TG;
import p000.EnumC12927rd2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC7640lu;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.W31;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1", m28806f = "TransactionEventManager.kt", m28807l = {162}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TransactionEventManager$invoke$1 extends P32 implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ TransactionEventManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionEventManager$invoke$1(TransactionEventManager transactionEventManager, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = transactionEventManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(TransactionEventManager transactionEventManager, BillingResultBridge billingResultBridge, List list) {
        transactionEventManager.onPurchasesReceived(billingResultBridge, list, EnumC12927rd2.TRANSACTION_ORIGIN_HISTORICAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2(TransactionEventManager transactionEventManager, BillingResultBridge billingResultBridge, List list) {
        transactionEventManager.onPurchasesReceived(billingResultBridge, list, EnumC12927rd2.TRANSACTION_ORIGIN_HISTORICAL);
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new TransactionEventManager$invoke$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((TransactionEventManager$invoke$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Logger logger;
        BillingClientAdapter billingClientAdapter;
        BillingClientAdapter billingClientAdapter2;
        SessionRepository sessionRepository;
        BillingClientAdapter billingClientAdapter3;
        BillingClientAdapter billingClientAdapter4;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        try {
        } catch (Exception e) {
            logger = this.this$0.logger;
            logger.trace(TransactionEventManager.BILLING_SERVICE_UNAVAILABLE, e);
        }
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            billingClientAdapter = this.this$0.billingClientAdapter;
            if (!billingClientAdapter.isInitialized()) {
                final TransactionEventManager transactionEventManager = this.this$0;
                this.L$0 = transactionEventManager;
                this.label = 1;
                final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(this));
                c7770nu.m32863t();
                billingClientAdapter2 = transactionEventManager.billingClientAdapter;
                billingClientAdapter2.initialize(new BillingInitializationListener() { // from class: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1$1$1
                    private final W31 hasBeenResumed = AbstractC8978Ga2.m2690d(Boolean.FALSE);

                    private final void tryResume() {
                        C11037g02 c11037g02;
                        Object value;
                        Boolean bool;
                        if (InterfaceC7640lu.this.isActive()) {
                            W31 w31 = this.hasBeenResumed;
                            do {
                                c11037g02 = (C11037g02) w31;
                                value = c11037g02.getValue();
                                bool = (Boolean) value;
                                bool.getClass();
                            } while (!c11037g02.m29680i(value, Boolean.TRUE));
                            if (bool.booleanValue()) {
                                return;
                            }
                            InterfaceC7640lu.this.resumeWith(Ti2.f14964a);
                        }
                    }

                    private final void tryResumeWithException(Exception exception) {
                        C11037g02 c11037g02;
                        Object value;
                        Boolean bool;
                        if (InterfaceC7640lu.this.isActive()) {
                            W31 w31 = this.hasBeenResumed;
                            do {
                                c11037g02 = (C11037g02) w31;
                                value = c11037g02.getValue();
                                bool = (Boolean) value;
                                bool.getClass();
                            } while (!c11037g02.m29680i(value, Boolean.TRUE));
                            if (bool.booleanValue()) {
                                return;
                            }
                            InterfaceC7640lu.this.resumeWith(AbstractC13426uh0.m34972o(exception));
                        }
                    }

                    public final W31 getHasBeenResumed() {
                        return this.hasBeenResumed;
                    }

                    @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                    public void onBillingServiceDisconnected() {
                        tryResumeWithException(new TransactionException("Billing service disconnected"));
                    }

                    @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                    public void onBillingSetupFinished(BillingResultBridge billingResult) {
                        AbstractC10379bz0.m10865q(billingResult, "billingResult");
                        if (billingResult.getResponseCode() != BillingResultResponseCode.OK) {
                            tryResumeWithException(new TransactionException("Billing setup failed"));
                        } else {
                            tryResume();
                        }
                    }

                    @Override // com.unity3d.services.store.gpbl.listeners.BillingInitializationListener
                    public void onIsAlreadyInitialized() {
                        tryResume();
                    }

                    @Override // com.unity3d.services.store.gpbl.listeners.PurchaseUpdatedResponseListener
                    public void onPurchaseUpdated(BillingResultBridge billingResult, List<? extends PurchaseBridge> purchases) {
                        AbstractC10379bz0.m10865q(billingResult, "billingResult");
                        transactionEventManager.onPurchasesReceived(billingResult, purchases, EnumC12927rd2.TRANSACTION_ORIGIN_LIVE_UPDATE);
                    }
                });
                if (c7770nu.m32862s() == enumC1281TG) {
                    return enumC1281TG;
                }
            }
            return Ti2.f14964a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        sessionRepository = this.this$0.sessionRepository;
        if (sessionRepository.getNativeConfiguration().m29732z().m28698C()) {
            billingClientAdapter3 = this.this$0.billingClientAdapter;
            final TransactionEventManager transactionEventManager2 = this.this$0;
            final int i2 = 0;
            billingClientAdapter3.queryPurchasesAsync("inapp", new PurchasesResponseListener() { // from class: com.unity3d.ads.core.data.manager.a
                @Override // com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener
                public final void onPurchaseResponse(BillingResultBridge billingResultBridge, List list) {
                    switch (i2) {
                        case 0:
                            TransactionEventManager$invoke$1.invokeSuspend$lambda$1(transactionEventManager2, billingResultBridge, list);
                            break;
                        default:
                            TransactionEventManager$invoke$1.invokeSuspend$lambda$2(transactionEventManager2, billingResultBridge, list);
                            break;
                    }
                }
            });
            billingClientAdapter4 = this.this$0.billingClientAdapter;
            final TransactionEventManager transactionEventManager3 = this.this$0;
            final int i3 = 1;
            billingClientAdapter4.queryPurchasesAsync("subs", new PurchasesResponseListener() { // from class: com.unity3d.ads.core.data.manager.a
                @Override // com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener
                public final void onPurchaseResponse(BillingResultBridge billingResultBridge, List list) {
                    switch (i3) {
                        case 0:
                            TransactionEventManager$invoke$1.invokeSuspend$lambda$1(transactionEventManager3, billingResultBridge, list);
                            break;
                        default:
                            TransactionEventManager$invoke$1.invokeSuspend$lambda$2(transactionEventManager3, billingResultBridge, list);
                            break;
                    }
                }
            });
        }
        return Ti2.f14964a;
    }
}

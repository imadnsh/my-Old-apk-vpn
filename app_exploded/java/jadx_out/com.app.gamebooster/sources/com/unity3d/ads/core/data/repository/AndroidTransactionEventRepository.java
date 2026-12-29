package com.unity3d.ads.core.data.repository;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C12577pT1;
import p000.C12764qd2;
import p000.C13034sD1;
import p000.EnumC6392cr;
import p000.InterfaceC12085mT1;
import p000.S31;
import p000.U51;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidTransactionEventRepository;", "Lcom/unity3d/ads/core/data/repository/TransactionEventRepository;", "<init>", "()V", "Lqd2;", "transactionEventRequest", "LTi2;", "addTransactionEvent", "(Lqd2;)V", "LS31;", "_transactionEvents", "LS31;", "LmT1;", "transactionEvents", "LmT1;", "getTransactionEvents", "()LmT1;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidTransactionEventRepository implements TransactionEventRepository {
    private final S31 _transactionEvents;
    private final InterfaceC12085mT1 transactionEvents;

    public AndroidTransactionEventRepository() {
        C12577pT1 m7244c = U51.m7244c(10, 10, EnumC6392cr.f42843b);
        this._transactionEvents = m7244c;
        this.transactionEvents = new C13034sD1(m7244c);
    }

    @Override // com.unity3d.ads.core.data.repository.TransactionEventRepository
    public void addTransactionEvent(C12764qd2 transactionEventRequest) {
        AbstractC10379bz0.m10865q(transactionEventRequest, "transactionEventRequest");
        this._transactionEvents.mo6630b(transactionEventRequest);
    }

    @Override // com.unity3d.ads.core.data.repository.TransactionEventRepository
    public InterfaceC12085mT1 getTransactionEvents() {
        return this.transactionEvents;
    }
}

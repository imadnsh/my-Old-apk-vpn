package com.unity3d.ads.core.data.repository;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C12577pT1;
import p000.C13034sD1;
import p000.C13098sg1;
import p000.EnumC6392cr;
import p000.InterfaceC12085mT1;
import p000.S31;
import p000.U51;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;", "", "<init>", "()V", "Lsg1;", "operativeEventRequest", "LTi2;", "addOperativeEvent", "(Lsg1;)V", "LS31;", "_operativeEvents", "LS31;", "LmT1;", "operativeEvents", "LmT1;", "getOperativeEvents", "()LmT1;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OperativeEventRepository {
    private final S31 _operativeEvents;
    private final InterfaceC12085mT1 operativeEvents;

    public OperativeEventRepository() {
        C12577pT1 m7244c = U51.m7244c(10, 10, EnumC6392cr.f42843b);
        this._operativeEvents = m7244c;
        this.operativeEvents = new C13034sD1(m7244c);
    }

    public final void addOperativeEvent(C13098sg1 operativeEventRequest) {
        AbstractC10379bz0.m10865q(operativeEventRequest, "operativeEventRequest");
        this._operativeEvents.mo6630b(operativeEventRequest);
    }

    public final InterfaceC12085mT1 getOperativeEvents() {
        return this.operativeEvents;
    }
}

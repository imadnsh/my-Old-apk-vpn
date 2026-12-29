package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.C2608i5;
import com.applovin.impl.C2703o3;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class MaxAdapterParametersImpl implements MaxAdapterResponseParameters, MaxAdapterSignalCollectionParameters, MaxAdapterInitializationParameters {

    /* renamed from: a */
    private String f24806a;

    /* renamed from: b */
    private Map f24807b;

    /* renamed from: c */
    private Bundle f24808c;

    /* renamed from: d */
    private Bundle f24809d;

    /* renamed from: e */
    private Boolean f24810e;

    /* renamed from: f */
    private Boolean f24811f;

    /* renamed from: g */
    private String f24812g;

    /* renamed from: h */
    private boolean f24813h;

    /* renamed from: i */
    private String f24814i;

    /* renamed from: j */
    private String f24815j;

    /* renamed from: k */
    private long f24816k;

    /* renamed from: l */
    private MaxAdFormat f24817l;

    private MaxAdapterParametersImpl() {
    }

    /* renamed from: a */
    public static MaxAdapterParametersImpl m13060a(AbstractC2546c3 abstractC2546c3) {
        MaxAdapterParametersImpl m13062a = m13062a((C2703o3) abstractC2546c3);
        m13062a.f24814i = abstractC2546c3.m11935U();
        m13062a.f24815j = abstractC2546c3.m11920E();
        m13062a.f24816k = abstractC2546c3.m11919D();
        return m13062a;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters
    public MaxAdFormat getAdFormat() {
        return this.f24817l;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public String getAdUnitId() {
        return this.f24806a;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public long getBidExpirationMillis() {
        return this.f24816k;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getBidResponse() {
        return this.f24815j;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public String getConsentString() {
        return this.f24812g;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getCustomParameters() {
        return this.f24809d;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Map<String, Object> getLocalExtraParameters() {
        return this.f24807b;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getServerParameters() {
        return this.f24808c;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getThirdPartyAdPlacementId() {
        return this.f24814i;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Boolean hasUserConsent() {
        return this.f24810e;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Boolean isAgeRestrictedUser() {
        return null;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Boolean isDoNotSell() {
        return this.f24811f;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public boolean isTesting() {
        return this.f24813h;
    }

    /* renamed from: a */
    public static MaxAdapterParametersImpl m13061a(C2608i5 c2608i5, String str, MaxAdFormat maxAdFormat) {
        MaxAdapterParametersImpl m13062a = m13062a(c2608i5);
        m13062a.f24806a = str;
        m13062a.f24817l = maxAdFormat;
        return m13062a;
    }

    /* renamed from: a */
    public static MaxAdapterParametersImpl m13062a(C2703o3 c2703o3) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = new MaxAdapterParametersImpl();
        maxAdapterParametersImpl.f24806a = c2703o3.getAdUnitId();
        maxAdapterParametersImpl.f24810e = c2703o3.m13590n();
        maxAdapterParametersImpl.f24811f = c2703o3.m13591o();
        maxAdapterParametersImpl.f24812g = c2703o3.m13577d();
        maxAdapterParametersImpl.f24807b = c2703o3.m13586i();
        maxAdapterParametersImpl.f24808c = c2703o3.m13588l();
        maxAdapterParametersImpl.f24809d = c2703o3.m13581f();
        maxAdapterParametersImpl.f24813h = c2703o3.m13592p();
        return maxAdapterParametersImpl;
    }
}

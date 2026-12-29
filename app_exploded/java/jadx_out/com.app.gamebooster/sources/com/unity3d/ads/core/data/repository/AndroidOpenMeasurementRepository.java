package com.unity3d.ads.core.data.repository;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.model.OMData;
import com.unity3d.ads.core.data.model.OmidOptions;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC0138C5;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11920lS1;
import p000.AbstractC12333ny0;
import p000.AbstractC13263th0;
import p000.AbstractC8264us;
import p000.AbstractC8978Ga2;
import p000.C10341bm1;
import p000.C11037g02;
import p000.C13157t00;
import p000.C13972y00;
import p000.InterfaceC8489yF;
import p000.W31;

@Metadata(m32049d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ*\u0010 \u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\"\u0010#J \u0010&\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0096@¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020$2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u001c\u0010.\u001a\n -*\u0004\u0018\u00010,0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R&\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\n01008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R \u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020205008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020$008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00104R\u0014\u00109\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0016R$\u0010;\u001a\u00020$2\u0006\u0010:\u001a\u00020$8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006?"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidOpenMeasurementRepository;", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "LKG;", "mainDispatcher", "Lcom/unity3d/ads/core/data/manager/OmidManager;", "omidManager", "<init>", "(LKG;Lcom/unity3d/ads/core/data/manager/OmidManager;)V", "Lus;", "opportunityId", "LC5;", "adSession", "LTi2;", "addSession", "(Lus;LC5;)V", "sessionFinished", "(Lus;)V", "removeSession", "getSession", "(Lus;)LC5;", "Lcom/unity3d/ads/core/data/model/OMData;", "buildOmData", "()Lcom/unity3d/ads/core/data/model/OMData;", "Landroid/content/Context;", "context", "Lcom/unity3d/ads/core/data/model/OMResult;", "activateOM", "(Landroid/content/Context;LyF;)Ljava/lang/Object;", "Landroid/webkit/WebView;", "webView", "Lcom/unity3d/ads/core/data/model/OmidOptions;", "options", "startSession", "(Lus;Landroid/webkit/WebView;Lcom/unity3d/ads/core/data/model/OmidOptions;LyF;)Ljava/lang/Object;", "finishSession", "(Lus;LyF;)Ljava/lang/Object;", "", "signalLoaded", "impressionOccurred", "(Lus;ZLyF;)Ljava/lang/Object;", "hasSessionFinished", "(Lus;)Z", "LKG;", "Lcom/unity3d/ads/core/data/manager/OmidManager;", "Lbm1;", "kotlin.jvm.PlatformType", "partner", "Lbm1;", "LW31;", "", "", "activeSessions", "LW31;", "", "finishedSessions", "_isOMActive", "getOmData", "omData", "value", "isOMActive", "()Z", "setOMActive", "(Z)V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidOpenMeasurementRepository implements OpenMeasurementRepository {
    private final W31 _isOMActive;
    private final W31 activeSessions;
    private final W31 finishedSessions;
    private final AbstractC0685KG mainDispatcher;
    private final OmidManager omidManager;
    private final C10341bm1 partner;

    public AndroidOpenMeasurementRepository(AbstractC0685KG abstractC0685KG, OmidManager omidManager) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "mainDispatcher");
        AbstractC10379bz0.m10865q(omidManager, "omidManager");
        this.mainDispatcher = abstractC0685KG;
        this.omidManager = omidManager;
        if (TextUtils.isEmpty(UnityAdsConstants.OpenMeasurement.OM_PARTNER_NAME)) {
            throw new IllegalArgumentException("Name is null or empty");
        }
        if (TextUtils.isEmpty("4.22.0")) {
            throw new IllegalArgumentException("Version is null or empty");
        }
        this.partner = new C10341bm1();
        this.activeSessions = AbstractC8978Ga2.m2690d(C13157t00.f57499a);
        this.finishedSessions = AbstractC8978Ga2.m2690d(C13972y00.f60869a);
        this._isOMActive = AbstractC8978Ga2.m2690d(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addSession(AbstractC8264us opportunityId, AbstractC0138C5 adSession) {
        C11037g02 c11037g02;
        Object value;
        W31 w31 = this.activeSessions;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            opportunityId.getClass();
        } while (!c11037g02.m29680i(value, AbstractC10949fW0.m29442o0((Map) value, new Pair(opportunityId.m35002s(AbstractC12333ny0.f53668a), adSession))));
    }

    private final OMData buildOmData() {
        return new OMData(this.omidManager.getVersion(), UnityAdsConstants.OpenMeasurement.OM_PARTNER_NAME, "1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC0138C5 getSession(AbstractC8264us opportunityId) {
        Map map = (Map) ((C11037g02) this.activeSessions).getValue();
        opportunityId.getClass();
        return (AbstractC0138C5) map.get(opportunityId.m35002s(AbstractC12333ny0.f53668a));
    }

    private final void removeSession(AbstractC8264us opportunityId) {
        C11037g02 c11037g02;
        Object value;
        W31 w31 = this.activeSessions;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            opportunityId.getClass();
        } while (!c11037g02.m29680i(value, AbstractC10949fW0.m29438k0(opportunityId.m35002s(AbstractC12333ny0.f53668a), (Map) value)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionFinished(AbstractC8264us opportunityId) {
        C11037g02 c11037g02;
        Object value;
        W31 w31 = this.finishedSessions;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            opportunityId.getClass();
        } while (!c11037g02.m29680i(value, AbstractC11920lS1.m32221u0((Set) value, opportunityId.m35002s(AbstractC12333ny0.f53668a))));
        removeSession(opportunityId);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object activateOM(Context context, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(this.mainDispatcher, new AndroidOpenMeasurementRepository$activateOM$2(this, context, null), interfaceC8489yF);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object finishSession(AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(this.mainDispatcher, new AndroidOpenMeasurementRepository$finishSession$2(this, abstractC8264us, null), interfaceC8489yF);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public OMData getOmData() {
        return buildOmData();
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public boolean hasSessionFinished(AbstractC8264us opportunityId) {
        AbstractC10379bz0.m10865q(opportunityId, "opportunityId");
        return ((Set) ((C11037g02) this.finishedSessions).getValue()).contains(opportunityId.m35002s(AbstractC12333ny0.f53668a));
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object impressionOccurred(AbstractC8264us abstractC8264us, boolean z, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(this.mainDispatcher, new AndroidOpenMeasurementRepository$impressionOccurred$2(this, abstractC8264us, z, null), interfaceC8489yF);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public boolean isOMActive() {
        return ((Boolean) ((C11037g02) this._isOMActive).getValue()).booleanValue();
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public void setOMActive(boolean z) {
        C11037g02 c11037g02;
        Object value;
        W31 w31 = this._isOMActive;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            ((Boolean) value).getClass();
        } while (!c11037g02.m29680i(value, Boolean.valueOf(z)));
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object startSession(AbstractC8264us abstractC8264us, WebView webView, OmidOptions omidOptions, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(this.mainDispatcher, new AndroidOpenMeasurementRepository$startSession$2(this, abstractC8264us, omidOptions, webView, null), interfaceC8489yF);
    }
}

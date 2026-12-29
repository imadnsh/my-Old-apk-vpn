package com.unity3d.ads.adplayer;

import android.content.Context;
import com.unity3d.ads.adplayer.AndroidShowOptions;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.ads.adplayer.DisplayRecovererKt;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¨\u0006\f"}, m32050d2 = {"displayRecovererFactory", "Lcom/unity3d/ads/adplayer/DisplayRecovererFactory;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "focusRepository", "Lcom/unity3d/ads/core/data/repository/FocusRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "contextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "orientationRepository", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class DisplayRecovererKt {
    public static final DisplayRecovererFactory displayRecovererFactory(final SessionRepository sessionRepository, final FocusRepository focusRepository, final SendDiagnosticEvent sendDiagnosticEvent, final ApplicationContextProvider applicationContextProvider, final OrientationRepository orientationRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(focusRepository, "focusRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(orientationRepository, "orientationRepository");
        return new DisplayRecovererFactory() { // from class: MU
            @Override // com.unity3d.ads.adplayer.DisplayRecovererFactory
            public final DisplayRecoverer create(String str, AdObject adObject, AndroidShowOptions androidShowOptions, InterfaceC1218SG interfaceC1218SG) {
                DisplayRecoverer displayRecovererFactory$lambda$1;
                displayRecovererFactory$lambda$1 = DisplayRecovererKt.displayRecovererFactory$lambda$1(SessionRepository.this, applicationContextProvider, focusRepository, sendDiagnosticEvent, orientationRepository, str, adObject, androidShowOptions, interfaceC1218SG);
                return displayRecovererFactory$lambda$1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayRecoverer displayRecovererFactory$lambda$1(SessionRepository sessionRepository, ApplicationContextProvider applicationContextProvider, FocusRepository focusRepository, SendDiagnosticEvent sendDiagnosticEvent, OrientationRepository orientationRepository, String str, AdObject adObject, AndroidShowOptions androidShowOptions, InterfaceC1218SG interfaceC1218SG) {
        Context applicationContext;
        AbstractC10379bz0.m10865q(str, "opportunityId");
        AbstractC10379bz0.m10865q(androidShowOptions, "showOptions");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        if (!sessionRepository.getFeatureFlags().m28719w() || (applicationContext = applicationContextProvider.getApplicationContext()) == null) {
            return null;
        }
        DisplayRecoverer displayRecoverer = new DisplayRecoverer(str, adObject, sessionRepository, focusRepository, sendDiagnosticEvent, applicationContext, orientationRepository, androidShowOptions);
        displayRecoverer.start(interfaceC1218SG);
        return displayRecoverer;
    }
}

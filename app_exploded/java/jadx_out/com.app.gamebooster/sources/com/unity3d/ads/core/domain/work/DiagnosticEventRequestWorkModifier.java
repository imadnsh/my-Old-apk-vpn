package com.unity3d.ads.core.domain.work;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8272uz;
import p000.AbstractC9042Hf0;
import p000.C11475ij2;
import p000.C11638jj2;
import p000.C1170RX;
import p000.C11801kj2;
import p000.C12290nj2;
import p000.C13271tj2;
import p000.C7537kT;
import p000.C7740nT;
import p000.C7811oT;
import p000.C7891pT;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/work/DiagnosticEventRequestWorkModifier;", "", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "<init>", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "Lnj2;", "universalRequest", "invoke", "(Lnj2;)Lnj2;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DiagnosticEventRequestWorkModifier {
    private final SessionRepository sessionRepository;

    public DiagnosticEventRequestWorkModifier(SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        this.sessionRepository = sessionRepository;
    }

    public final C12290nj2 invoke(C12290nj2 universalRequest) {
        AbstractC10379bz0.m10865q(universalRequest, "universalRequest");
        AbstractC9042Hf0 m36801toBuilder = universalRequest.m36801toBuilder();
        AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
        C11475ij2 c11475ij2 = (C11475ij2) m36801toBuilder;
        C11801kj2 m30364b = c11475ij2.m30364b();
        AbstractC10379bz0.m10864p(m30364b, "getPayload(...)");
        AbstractC9042Hf0 m36801toBuilder2 = m30364b.m36801toBuilder();
        AbstractC10379bz0.m10864p(m36801toBuilder2, "toBuilder(...)");
        C11638jj2 c11638jj2 = (C11638jj2) m36801toBuilder2;
        C7891pT m31746b = c11638jj2.m31746b();
        AbstractC10379bz0.m10864p(m31746b, "getDiagnosticEventRequest(...)");
        AbstractC9042Hf0 m36801toBuilder3 = m31746b.m36801toBuilder();
        AbstractC10379bz0.m10864p(m36801toBuilder3, "toBuilder(...)");
        C7811oT c7811oT = (C7811oT) m36801toBuilder3;
        List m33001d = c7811oT.m33001d();
        AbstractC10379bz0.m10864p(m33001d, "getBatchList(...)");
        C1170RX c1170rx = new C1170RX(m33001d);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c1170rx, 10));
        Iterator it = c1170rx.iterator();
        while (true) {
            Iterator it2 = ((C13271tj2) it).f57958b;
            if (!it2.hasNext()) {
                AbstractC10379bz0.m10864p(c7811oT.m33001d(), "getBatchList(...)");
                c7811oT.m33000c();
                AbstractC10379bz0.m10864p(c7811oT.m33001d(), "getBatchList(...)");
                c7811oT.m32999b(arrayList);
                AbstractC3086e build = c7811oT.build();
                AbstractC10379bz0.m10864p(build, "build(...)");
                c11638jj2.m31752h((C7891pT) build);
                AbstractC3086e build2 = c11638jj2.build();
                AbstractC10379bz0.m10864p(build2, "build(...)");
                c11475ij2.m30366d((C11801kj2) build2);
                AbstractC3086e build3 = c11475ij2.build();
                AbstractC10379bz0.m10864p(build3, "build(...)");
                return (C12290nj2) build3;
            }
            AbstractC9042Hf0 m36801toBuilder4 = ((C7740nT) it2.next()).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder4, "toBuilder(...)");
            C7537kT c7537kT = (C7537kT) m36801toBuilder4;
            AbstractC10379bz0.m10864p(c7537kT.m31950c(), "getStringTagsMap(...)");
            String valueOf = String.valueOf(AbstractC10379bz0.m10859k(universalRequest.m32806i().m32524m(), this.sessionRepository.getSessionToken()));
            AbstractC10379bz0.m10865q(valueOf, "value");
            c7537kT.m31952e(valueOf);
            AbstractC3086e build4 = c7537kT.build();
            AbstractC10379bz0.m10864p(build4, "build(...)");
            arrayList.add((C7740nT) build4);
        }
    }
}

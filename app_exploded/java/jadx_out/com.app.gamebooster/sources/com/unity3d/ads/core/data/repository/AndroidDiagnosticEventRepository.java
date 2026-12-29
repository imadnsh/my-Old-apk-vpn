package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.unity3d.ads.core.utils.CoroutineTimer;
import com.unity3d.services.core.log.DeviceLog;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13386uQ1;
import p000.AbstractC1676ZI;
import p000.AbstractC8207tz;
import p000.AbstractC8978Ga2;
import p000.C0756LG;
import p000.C0952OG;
import p000.C10235b51;
import p000.C11037g02;
import p000.C12577pT1;
import p000.C12994s00;
import p000.C13034sD1;
import p000.C1399V7;
import p000.C7740nT;
import p000.C7826oi;
import p000.CallableC6414d9;
import p000.EnumC7960qT;
import p000.InterfaceC12085mT1;
import p000.InterfaceC1218SG;
import p000.Pd2;
import p000.S31;
import p000.Ti2;
import p000.U51;
import p000.U70;
import p000.W31;

@Metadata(m32049d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R8\u0010&\u001a&\u0012\f\u0012\n $*\u0004\u0018\u00010#0# $*\u0012\u0012\f\u0012\n $*\u0004\u0018\u00010#0#\u0018\u00010%0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R8\u0010(\u001a&\u0012\f\u0012\n $*\u0004\u0018\u00010#0# $*\u0012\u0012\f\u0012\n $*\u0004\u0018\u00010#0#\u0018\u00010%0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001eR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001eR \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001c0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R&\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001c0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidDiagnosticEventRepository;", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "Lcom/unity3d/ads/core/utils/CoroutineTimer;", "flushTimer", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "getDiagnosticEventRequest", "LKG;", "dispatcher", "<init>", "(Lcom/unity3d/ads/core/utils/CoroutineTimer;Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;LKG;)V", "LnT;", "diagnosticEvent", "LTi2;", "addDiagnosticEvent", "(LnT;)V", "flush", "()V", "clear", "Lb51;", "diagnosticsEventsConfiguration", "configure", "(Lb51;)V", "Lcom/unity3d/ads/core/utils/CoroutineTimer;", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "LSG;", "coroutineScope", "LSG;", "LW31;", "", "batch", "LW31;", "", "maxBatchSize", "I", "", "LqT;", "kotlin.jvm.PlatformType", "", "allowedEvents", "Ljava/util/Set;", "blockedEvents", "", "enabled", "configured", "LS31;", "_diagnosticEvents", "LS31;", "LmT1;", "diagnosticEvents", "LmT1;", "getDiagnosticEvents", "()LmT1;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidDiagnosticEventRepository implements DiagnosticEventRepository {
    private final S31 _diagnosticEvents;
    private final Set<EnumC7960qT> allowedEvents;
    private final W31 batch;
    private final Set<EnumC7960qT> blockedEvents;
    private final W31 configured;
    private final InterfaceC1218SG coroutineScope;
    private final InterfaceC12085mT1 diagnosticEvents;
    private final W31 enabled;
    private final CoroutineTimer flushTimer;
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;
    private int maxBatchSize;

    public AndroidDiagnosticEventRepository(CoroutineTimer coroutineTimer, GetDiagnosticEventRequest getDiagnosticEventRequest, AbstractC0685KG abstractC0685KG) {
        AbstractC10379bz0.m10865q(coroutineTimer, "flushTimer");
        AbstractC10379bz0.m10865q(getDiagnosticEventRequest, "getDiagnosticEventRequest");
        AbstractC10379bz0.m10865q(abstractC0685KG, "dispatcher");
        this.flushTimer = coroutineTimer;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
        this.coroutineScope = AbstractC1676ZI.m8913M(AbstractC1676ZI.m8913M(AbstractC1676ZI.m8923b(abstractC0685KG), new C0952OG("DiagnosticEventRepository")), new C5750x1b865e64(C0756LG.f8560a));
        this.batch = AbstractC8978Ga2.m2690d(C12994s00.f56619a);
        this.maxBatchSize = Integer.MAX_VALUE;
        this.allowedEvents = Collections.synchronizedSet(new LinkedHashSet());
        this.blockedEvents = Collections.synchronizedSet(new LinkedHashSet());
        Boolean bool = Boolean.FALSE;
        this.enabled = AbstractC8978Ga2.m2690d(bool);
        this.configured = AbstractC8978Ga2.m2690d(bool);
        C12577pT1 m7245d = U51.m7245d(100, 0, null, 6);
        this._diagnosticEvents = m7245d;
        this.diagnosticEvents = new C13034sD1(m7245d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 configure$lambda$9(AndroidDiagnosticEventRepository androidDiagnosticEventRepository) {
        androidDiagnosticEventRepository.flush();
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C7740nT flush$lambda$4(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, C7740nT c7740nT) {
        C7740nT invoke;
        if (c7740nT != null) {
            return c7740nT;
        }
        invoke = androidDiagnosticEventRepository.getDiagnosticEventRequest.invoke(EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_CUSTOM, "null_diagnostic_event", null, null, null, null, null, null, null, null, (r25 & 1024) != 0 ? null : null);
        return invoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean flush$lambda$5(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, C7740nT c7740nT) {
        AbstractC10379bz0.m10865q(c7740nT, "it");
        return androidDiagnosticEventRepository.allowedEvents.isEmpty() || androidDiagnosticEventRepository.allowedEvents.contains(c7740nT.m32721t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean flush$lambda$6(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, C7740nT c7740nT) {
        AbstractC10379bz0.m10865q(c7740nT, "it");
        return !androidDiagnosticEventRepository.blockedEvents.contains(c7740nT.m32721t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String flush$lambda$7(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, List list) {
        return "Unity Ads Sending diagnostic batch enabled: " + ((Boolean) ((C11037g02) androidDiagnosticEventRepository.enabled).getValue()).booleanValue() + " size: " + list.size() + " :: " + list;
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void addDiagnosticEvent(C7740nT diagnosticEvent) {
        C11037g02 c11037g02;
        Object value;
        C11037g02 c11037g022;
        Object value2;
        AbstractC10379bz0.m10865q(diagnosticEvent, "diagnosticEvent");
        if (!((Boolean) ((C11037g02) this.configured).getValue()).booleanValue()) {
            W31 w31 = this.batch;
            do {
                c11037g022 = (C11037g02) w31;
                value2 = c11037g022.getValue();
            } while (!c11037g022.m29680i(value2, AbstractC8207tz.m34811g1((List) value2, diagnosticEvent)));
            return;
        }
        if (((Boolean) ((C11037g02) this.enabled).getValue()).booleanValue()) {
            W31 w312 = this.batch;
            do {
                c11037g02 = (C11037g02) w312;
                value = c11037g02.getValue();
            } while (!c11037g02.m29680i(value, AbstractC8207tz.m34811g1((List) value, diagnosticEvent)));
            if (((List) ((C11037g02) this.batch).getValue()).size() >= this.maxBatchSize) {
                flush();
            }
        }
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void clear() {
        C11037g02 c11037g02;
        Object value;
        W31 w31 = this.batch;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, C12994s00.f56619a));
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void configure(C10235b51 diagnosticsEventsConfiguration) {
        AbstractC10379bz0.m10865q(diagnosticsEventsConfiguration, "diagnosticsEventsConfiguration");
        W31 w31 = this.configured;
        Boolean bool = Boolean.TRUE;
        C11037g02 c11037g02 = (C11037g02) w31;
        c11037g02.getClass();
        c11037g02.m29682k(null, bool);
        W31 w312 = this.enabled;
        Boolean valueOf = Boolean.valueOf(diagnosticsEventsConfiguration.m10551l());
        C11037g02 c11037g022 = (C11037g02) w312;
        c11037g022.getClass();
        c11037g022.m29682k(null, valueOf);
        if (!((Boolean) ((C11037g02) this.enabled).getValue()).booleanValue()) {
            clear();
            return;
        }
        this.maxBatchSize = diagnosticsEventsConfiguration.m10553n();
        this.allowedEvents.addAll(diagnosticsEventsConfiguration.m10549i());
        this.blockedEvents.addAll(diagnosticsEventsConfiguration.m10550j());
        this.flushTimer.start(0L, diagnosticsEventsConfiguration.m10552m(), new C1399V7(this, 5));
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void flush() {
        C11037g02 c11037g02;
        Object value;
        if (((Boolean) ((C11037g02) this.enabled).getValue()).booleanValue()) {
            W31 w31 = this.batch;
            do {
                c11037g02 = (C11037g02) w31;
                value = c11037g02.getValue();
            } while (!c11037g02.m29680i(value, C12994s00.f56619a));
            C7826oi m34787I0 = AbstractC8207tz.m34787I0((Iterable) value);
            final int i = 0;
            Pd2 m34898o0 = AbstractC13386uQ1.m34898o0(m34787I0, new Function1(this) { // from class: c9

                /* renamed from: b */
                public final /* synthetic */ AndroidDiagnosticEventRepository f22288b;

                {
                    this.f22288b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C7740nT flush$lambda$4;
                    boolean flush$lambda$5;
                    boolean flush$lambda$6;
                    switch (i) {
                        case 0:
                            flush$lambda$4 = AndroidDiagnosticEventRepository.flush$lambda$4(this.f22288b, (C7740nT) obj);
                            return flush$lambda$4;
                        case 1:
                            flush$lambda$5 = AndroidDiagnosticEventRepository.flush$lambda$5(this.f22288b, (C7740nT) obj);
                            return Boolean.valueOf(flush$lambda$5);
                        default:
                            flush$lambda$6 = AndroidDiagnosticEventRepository.flush$lambda$6(this.f22288b, (C7740nT) obj);
                            return Boolean.valueOf(flush$lambda$6);
                    }
                }
            });
            final int i2 = 1;
            U70 m34892i0 = AbstractC13386uQ1.m34892i0(m34898o0, new Function1(this) { // from class: c9

                /* renamed from: b */
                public final /* synthetic */ AndroidDiagnosticEventRepository f22288b;

                {
                    this.f22288b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C7740nT flush$lambda$4;
                    boolean flush$lambda$5;
                    boolean flush$lambda$6;
                    switch (i2) {
                        case 0:
                            flush$lambda$4 = AndroidDiagnosticEventRepository.flush$lambda$4(this.f22288b, (C7740nT) obj);
                            return flush$lambda$4;
                        case 1:
                            flush$lambda$5 = AndroidDiagnosticEventRepository.flush$lambda$5(this.f22288b, (C7740nT) obj);
                            return Boolean.valueOf(flush$lambda$5);
                        default:
                            flush$lambda$6 = AndroidDiagnosticEventRepository.flush$lambda$6(this.f22288b, (C7740nT) obj);
                            return Boolean.valueOf(flush$lambda$6);
                    }
                }
            });
            final int i3 = 2;
            List m34901r0 = AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34892i0(m34892i0, new Function1(this) { // from class: c9

                /* renamed from: b */
                public final /* synthetic */ AndroidDiagnosticEventRepository f22288b;

                {
                    this.f22288b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C7740nT flush$lambda$4;
                    boolean flush$lambda$5;
                    boolean flush$lambda$6;
                    switch (i3) {
                        case 0:
                            flush$lambda$4 = AndroidDiagnosticEventRepository.flush$lambda$4(this.f22288b, (C7740nT) obj);
                            return flush$lambda$4;
                        case 1:
                            flush$lambda$5 = AndroidDiagnosticEventRepository.flush$lambda$5(this.f22288b, (C7740nT) obj);
                            return Boolean.valueOf(flush$lambda$5);
                        default:
                            flush$lambda$6 = AndroidDiagnosticEventRepository.flush$lambda$6(this.f22288b, (C7740nT) obj);
                            return Boolean.valueOf(flush$lambda$6);
                    }
                }
            }));
            if (m34901r0.isEmpty()) {
                return;
            }
            DeviceLog.debug(new CallableC6414d9(0, this, m34901r0));
            AbstractC13263th0.m34687G(this.coroutineScope, null, null, new AndroidDiagnosticEventRepository$flush$2(this, m34901r0, null), 3);
        }
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public InterfaceC12085mT1 getDiagnosticEvents() {
        return this.diagnosticEvents;
    }
}

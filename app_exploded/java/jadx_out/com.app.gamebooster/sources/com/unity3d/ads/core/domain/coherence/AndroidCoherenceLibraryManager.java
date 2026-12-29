package com.unity3d.ads.core.domain.coherence;

import android.content.Context;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.coherence.C5800c;
import com.unity3d.coherence.C5802e;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.C13996y80;
import p000.C8765Cb2;
import p000.InterfaceC7709mz;
import p000.P11;

@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/coherence/AndroidCoherenceLibraryManager;", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "LTi2;", "initializeLibrary", "()V", "", "eventId", "", "getCommonAttributes", "(I)[B", "wasmModule", "initialize", "([B)V", "executeWasmData", "()[B", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/log/Logger;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "", "pipelineLock", "Ljava/lang/Object;", "Lmz;", "cachedPipeline", "Lmz;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidCoherenceLibraryManager implements CoherenceLibraryManager {
    private static final Companion Companion = new Companion(null);
    private static final int PRODUCT_ID = 1;
    private InterfaceC7709mz cachedPipeline;
    private final ApplicationContextProvider contextProvider;
    private final AtomicBoolean initialized;
    private final Logger logger;
    private final Object pipelineLock;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/coherence/AndroidCoherenceLibraryManager$Companion;", "", "<init>", "()V", "PRODUCT_ID", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AndroidCoherenceLibraryManager(ApplicationContextProvider applicationContextProvider, Logger logger, SendDiagnosticEvent sendDiagnosticEvent) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(logger, "logger");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.contextProvider = applicationContextProvider;
        this.logger = logger;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.initialized = new AtomicBoolean(false);
        this.pipelineLock = new Object();
    }

    private final void initializeLibrary() {
        if (this.initialized.get()) {
            return;
        }
        synchronized (this) {
            if (this.initialized.get()) {
                return;
            }
            Context applicationContext = this.contextProvider.getApplicationContext();
            if (applicationContext == null) {
                Logger.DefaultImpls.error$default(this.logger, "AndroidCoherenceLibraryManager: ApplicationContext not initialized", null, 2, null);
                return;
            }
            Context applicationContext2 = applicationContext.getApplicationContext();
            if (applicationContext2 != null) {
                applicationContext = applicationContext2;
            }
            long m5486a = P11.m5486a();
            if (C5800c.f41378d == null) {
                synchronized (C5800c.class) {
                    try {
                        if (C5800c.f41378d == null) {
                            C5800c.f41378d = new C5800c(applicationContext);
                        }
                    } finally {
                    }
                }
            }
            this.initialized.set(true);
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_init_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new C8765Cb2(m5486a))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.WONT, (Object) null);
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public byte[] executeWasmData() {
        InterfaceC7709mz interfaceC7709mz;
        synchronized (this.pipelineLock) {
            interfaceC7709mz = this.cachedPipeline;
        }
        if (interfaceC7709mz == null) {
            return new byte[0];
        }
        try {
            long m5486a = P11.m5486a();
            byte[] m27283c = ((C5802e) interfaceC7709mz).m27283c(new byte[0]);
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_execute_wasm_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new C8765Cb2(m5486a))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.WONT, (Object) null);
            return m27283c;
        } catch (Throwable th) {
            this.logger.error("CoherenceLibrary WASM execution failed", th);
            return null;
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public byte[] getCommonAttributes(int eventId) {
        try {
            initializeLibrary();
            C13996y80 c13996y80 = new C13996y80(eventId, 4);
            long m5486a = P11.m5486a();
            C5800c c5800c = C5800c.f41378d;
            if (c5800c == null) {
                throw new IllegalStateException("CoherenceLibrary not initialized — call CoherenceLibrary.init(CoherenceInitConfig) first");
            }
            byte[] m27282a = c5800c.f41379a.m27282a(c13996y80);
            if (m27282a == null) {
                return m27282a;
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_get_common_attributes_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new C8765Cb2(m5486a))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.WONT, (Object) null);
            return m27282a;
        } catch (Throwable th) {
            this.logger.error("CoherenceLibrary fetching payload failed", th);
            return null;
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public void initialize(byte[] wasmModule) {
        AbstractC10379bz0.m10865q(wasmModule, "wasmModule");
        try {
            initializeLibrary();
            if (wasmModule.length == 0) {
                return;
            }
            long m5486a = P11.m5486a();
            synchronized (this.pipelineLock) {
                InterfaceC7709mz interfaceC7709mz = this.cachedPipeline;
                if (interfaceC7709mz != null) {
                    ((C5802e) interfaceC7709mz).m27284e(wasmModule);
                } else {
                    byte[] bArr = (byte[]) wasmModule.clone();
                    C5800c c5800c = C5800c.f41378d;
                    if (c5800c == null) {
                        throw new IllegalStateException("CoherenceLibrary not initialized — call CoherenceLibrary.init(CoherenceInitConfig) first");
                    }
                    this.cachedPipeline = new C5802e(((C5800c) c5800c.f41380b.f14375b).f41381c, bArr);
                }
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_warm_wasm_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new C8765Cb2(m5486a))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.WONT, (Object) null);
        } catch (Throwable th) {
            this.logger.error("CoherenceLibrary WASM warm-up failed", th);
        }
    }
}

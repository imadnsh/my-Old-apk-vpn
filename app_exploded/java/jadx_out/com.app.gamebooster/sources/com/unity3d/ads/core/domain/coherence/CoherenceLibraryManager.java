package com.unity3d.ads.core.domain.coherence;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u0000 \r2\u00020\u0001:\u0001\rJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "", "", "eventId", "", "getCommonAttributes", "(I)[B", "wasmModule", "LTi2;", "initialize", "([B)V", "executeWasmData", "()[B", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface CoherenceLibraryManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int EVENT_ID_DEFAULT = 1;
    public static final int EVENT_ID_INITIALIZATION = 0;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager$Companion;", "", "<init>", "()V", "EVENT_ID_INITIALIZATION", "", "EVENT_ID_DEFAULT", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int EVENT_ID_DEFAULT = 1;
        public static final int EVENT_ID_INITIALIZATION = 0;

        private Companion() {
        }
    }

    byte[] executeWasmData();

    byte[] getCommonAttributes(int eventId);

    void initialize(byte[] wasmModule);
}

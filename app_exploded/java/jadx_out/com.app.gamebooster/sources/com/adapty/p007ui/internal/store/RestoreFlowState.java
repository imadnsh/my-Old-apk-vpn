package com.adapty.p007ui.internal.store;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/store/RestoreFlowState;", "", "Idle", "InProgress", "ObserverModeInitiated", "Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;", "Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;", "Lcom/adapty/ui/internal/store/RestoreFlowState$ObserverModeInitiated;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface RestoreFlowState {

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;", "Lcom/adapty/ui/internal/store/RestoreFlowState;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Idle implements RestoreFlowState {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;", "Lcom/adapty/ui/internal/store/RestoreFlowState;", "callbackId", "", "(Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class InProgress implements RestoreFlowState {
        public static final int $stable = 0;
        private final String callbackId;

        /* JADX WARN: Multi-variable type inference failed */
        public InProgress() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ InProgress copy$default(InProgress inProgress, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = inProgress.callbackId;
            }
            return inProgress.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        public final InProgress copy(String callbackId) {
            return new InProgress(callbackId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InProgress) && AbstractC10379bz0.m10859k(this.callbackId, ((InProgress) other).callbackId);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public int hashCode() {
            String str = this.callbackId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("InProgress(callbackId=", this.callbackId, ")");
        }

        public InProgress(String str) {
            this.callbackId = str;
        }

        public /* synthetic */ InProgress(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/RestoreFlowState$ObserverModeInitiated;", "Lcom/adapty/ui/internal/store/RestoreFlowState;", "callbackId", "", "(Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ObserverModeInitiated implements RestoreFlowState {
        public static final int $stable = 0;
        private final String callbackId;

        /* JADX WARN: Multi-variable type inference failed */
        public ObserverModeInitiated() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ObserverModeInitiated copy$default(ObserverModeInitiated observerModeInitiated, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = observerModeInitiated.callbackId;
            }
            return observerModeInitiated.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        public final ObserverModeInitiated copy(String callbackId) {
            return new ObserverModeInitiated(callbackId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ObserverModeInitiated) && AbstractC10379bz0.m10859k(this.callbackId, ((ObserverModeInitiated) other).callbackId);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public int hashCode() {
            String str = this.callbackId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("ObserverModeInitiated(callbackId=", this.callbackId, ")");
        }

        public ObserverModeInitiated(String str) {
            this.callbackId = str;
        }

        public /* synthetic */ ObserverModeInitiated(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }
}

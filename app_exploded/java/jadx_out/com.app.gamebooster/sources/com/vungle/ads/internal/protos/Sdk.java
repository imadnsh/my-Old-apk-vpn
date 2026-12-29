package com.vungle.ads.internal.protos;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import p000.AbstractC0265E1;
import p000.AbstractC0937O1;
import p000.AbstractC12333ny0;
import p000.AbstractC6466dz;
import p000.AbstractC8264us;
import p000.AbstractC9042Hf0;
import p000.C9258Lf0;
import p000.EnumC9690Tf0;
import p000.InterfaceC10050Zx0;
import p000.InterfaceC10220b01;
import p000.InterfaceC10540cy0;
import p000.InterfaceC10703dy0;
import p000.InterfaceC11844ky0;
import p000.InterfaceC9865Wl1;
import p000.W40;
import p000.ZZ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Sdk {

    /* renamed from: com.vungle.ads.internal.protos.Sdk$1 */
    public static /* synthetic */ class C62431 {

        /* renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        public static final /* synthetic */ int[] f42484xa1df5c61;

        static {
            int[] iArr = new int[EnumC9690Tf0.values().length];
            f42484xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42484xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42484xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42484xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f42484xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f42484xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f42484xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class MetricBatch extends AbstractC3086e implements MetricBatchOrBuilder {
        private static final MetricBatch DEFAULT_INSTANCE;
        public static final int METRICS_FIELD_NUMBER = 1;
        private static volatile InterfaceC9865Wl1 PARSER;
        private InterfaceC11844ky0 metrics_ = AbstractC3086e.emptyProtobufList();

        public static final class Builder extends AbstractC9042Hf0 implements MetricBatchOrBuilder {
            public /* synthetic */ Builder(C62431 c62431) {
                this();
            }

            public Builder addAllMetrics(Iterable<? extends SDKMetric> iterable) {
                copyOnWrite();
                ((MetricBatch) this.instance).addAllMetrics(iterable);
                return this;
            }

            public Builder addMetrics(SDKMetric sDKMetric) {
                copyOnWrite();
                ((MetricBatch) this.instance).addMetrics(sDKMetric);
                return this;
            }

            public Builder clearMetrics() {
                copyOnWrite();
                ((MetricBatch) this.instance).clearMetrics();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
            public SDKMetric getMetrics(int i) {
                return ((MetricBatch) this.instance).getMetrics(i);
            }

            @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
            public int getMetricsCount() {
                return ((MetricBatch) this.instance).getMetricsCount();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
            public List<SDKMetric> getMetricsList() {
                return Collections.unmodifiableList(((MetricBatch) this.instance).getMetricsList());
            }

            public Builder removeMetrics(int i) {
                copyOnWrite();
                ((MetricBatch) this.instance).removeMetrics(i);
                return this;
            }

            public Builder setMetrics(int i, SDKMetric sDKMetric) {
                copyOnWrite();
                ((MetricBatch) this.instance).setMetrics(i, sDKMetric);
                return this;
            }

            private Builder() {
                super(MetricBatch.DEFAULT_INSTANCE);
            }

            public Builder addMetrics(int i, SDKMetric sDKMetric) {
                copyOnWrite();
                ((MetricBatch) this.instance).addMetrics(i, sDKMetric);
                return this;
            }

            public Builder setMetrics(int i, SDKMetric.Builder builder) {
                copyOnWrite();
                ((MetricBatch) this.instance).setMetrics(i, (SDKMetric) builder.build());
                return this;
            }

            public Builder addMetrics(SDKMetric.Builder builder) {
                copyOnWrite();
                ((MetricBatch) this.instance).addMetrics((SDKMetric) builder.build());
                return this;
            }

            public Builder addMetrics(int i, SDKMetric.Builder builder) {
                copyOnWrite();
                ((MetricBatch) this.instance).addMetrics(i, (SDKMetric) builder.build());
                return this;
            }
        }

        static {
            MetricBatch metricBatch = new MetricBatch();
            DEFAULT_INSTANCE = metricBatch;
            AbstractC3086e.registerDefaultInstance(MetricBatch.class, metricBatch);
        }

        private MetricBatch() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllMetrics(Iterable<? extends SDKMetric> iterable) {
            ensureMetricsIsMutable();
            AbstractC0265E1.addAll((Iterable) iterable, (List) this.metrics_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMetrics(SDKMetric sDKMetric) {
            sDKMetric.getClass();
            ensureMetricsIsMutable();
            this.metrics_.add(sDKMetric);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMetrics() {
            this.metrics_ = AbstractC3086e.emptyProtobufList();
        }

        private void ensureMetricsIsMutable() {
            InterfaceC11844ky0 interfaceC11844ky0 = this.metrics_;
            if (((AbstractC0937O1) interfaceC11844ky0).f10598a) {
                return;
            }
            this.metrics_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }

        public static MetricBatch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static MetricBatch parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MetricBatch) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MetricBatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC9865Wl1 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMetrics(int i) {
            ensureMetricsIsMutable();
            this.metrics_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetrics(int i, SDKMetric sDKMetric) {
            sDKMetric.getClass();
            ensureMetricsIsMutable();
            this.metrics_.set(i, sDKMetric);
        }

        @Override // com.google.protobuf.AbstractC3086e
        public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
            InterfaceC9865Wl1 interfaceC9865Wl1;
            C62431 c62431 = null;
            switch (enumC9690Tf0.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"metrics_", SDKMetric.class});
                case 3:
                    return new MetricBatch();
                case 4:
                    return new Builder(c62431);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                    if (interfaceC9865Wl12 != null) {
                        return interfaceC9865Wl12;
                    }
                    synchronized (MetricBatch.class) {
                        try {
                            interfaceC9865Wl1 = PARSER;
                            if (interfaceC9865Wl1 == null) {
                                interfaceC9865Wl1 = new C9258Lf0();
                                PARSER = interfaceC9865Wl1;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return interfaceC9865Wl1;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
        public SDKMetric getMetrics(int i) {
            return (SDKMetric) this.metrics_.get(i);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
        public int getMetricsCount() {
            return this.metrics_.size();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
        public List<SDKMetric> getMetricsList() {
            return this.metrics_;
        }

        public SDKMetricOrBuilder getMetricsOrBuilder(int i) {
            return (SDKMetricOrBuilder) this.metrics_.get(i);
        }

        public List<? extends SDKMetricOrBuilder> getMetricsOrBuilderList() {
            return this.metrics_;
        }

        public static Builder newBuilder(MetricBatch metricBatch) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(metricBatch);
        }

        public static MetricBatch parseDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
            return (MetricBatch) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static MetricBatch parseFrom(ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer, w40);
        }

        public static MetricBatch parseFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMetrics(int i, SDKMetric sDKMetric) {
            sDKMetric.getClass();
            ensureMetricsIsMutable();
            this.metrics_.add(i, sDKMetric);
        }

        public static MetricBatch parseFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us, w40);
        }

        public static MetricBatch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MetricBatch parseFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr, w40);
        }

        public static MetricBatch parseFrom(InputStream inputStream) throws IOException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MetricBatch parseFrom(InputStream inputStream, W40 w40) throws IOException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static MetricBatch parseFrom(AbstractC6466dz abstractC6466dz) throws IOException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz);
        }

        public static MetricBatch parseFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
            return (MetricBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz, w40);
        }
    }

    public interface MetricBatchOrBuilder extends InterfaceC10220b01 {
        @Override // p000.InterfaceC10220b01
        /* synthetic */ ZZ0 getDefaultInstanceForType();

        SDKMetric getMetrics(int i);

        int getMetricsCount();

        List<SDKMetric> getMetricsList();

        /* synthetic */ boolean isInitialized();
    }

    public static final class SDKError extends AbstractC3086e implements SDKErrorOrBuilder {
        public static final int ADAPTERADFORMAT_FIELD_NUMBER = 26;
        public static final int ADLOADTYPE_FIELD_NUMBER = 25;
        public static final int ADSOURCE_FIELD_NUMBER = 16;
        public static final int ADSTATE_FIELD_NUMBER = 23;
        public static final int APPSTATE_FIELD_NUMBER = 17;
        public static final int AT_FIELD_NUMBER = 1;
        public static final int CONNECTIONTYPEDETAILANDROID_FIELD_NUMBER = 101;
        public static final int CONNECTIONTYPEDETAIL_FIELD_NUMBER = 10;
        public static final int CONNECTIONTYPE_FIELD_NUMBER = 9;
        public static final int CREATIVEID_FIELD_NUMBER = 12;
        private static final SDKError DEFAULT_INSTANCE;
        public static final int EVENTID_FIELD_NUMBER = 4;
        public static final int EXPERIMENTS_FIELD_NUMBER = 24;
        public static final int ISADOENABLED_FIELD_NUMBER = 20;
        public static final int ISADPODDING_FIELD_NUMBER = 22;
        public static final int ISHBPLACEMENT_FIELD_NUMBER = 14;
        public static final int ISLOWDATAMODEENABLED_FIELD_NUMBER = 201;
        public static final int ISPARTIALDOWNLOADENABLED_FIELD_NUMBER = 21;
        public static final int ISWEBVIEWPREWARMENABLED_FIELD_NUMBER = 27;
        public static final int MAKE_FIELD_NUMBER = 5;
        public static final int MEDIATIONNAME_FIELD_NUMBER = 18;
        public static final int MESSAGE_FIELD_NUMBER = 3;
        public static final int MODEL_FIELD_NUMBER = 6;
        public static final int OSVERSION_FIELD_NUMBER = 8;
        public static final int OS_FIELD_NUMBER = 7;
        private static volatile InterfaceC9865Wl1 PARSER = null;
        public static final int PLACEMENTREFERENCEID_FIELD_NUMBER = 11;
        public static final int PLACEMENTTYPE_FIELD_NUMBER = 15;
        public static final int REASON_FIELD_NUMBER = 2;
        public static final int SESSIONID_FIELD_NUMBER = 13;
        public static final int VMVERSION_FIELD_NUMBER = 19;
        private long adLoadType_;
        private long appState_;
        private long at_;
        private boolean isAdPodding_;
        private boolean isAdoEnabled_;
        private long isHbPlacement_;
        private boolean isLowDataModeEnabled_;
        private boolean isPartialDownloadEnabled_;
        private boolean isWebViewPrewarmEnabled_;
        private int reason_;
        private String message_ = "";
        private String eventId_ = "";
        private String make_ = "";
        private String model_ = "";
        private String os_ = "";
        private String osVersion_ = "";
        private String connectionType_ = "";
        private String connectionTypeDetail_ = "";
        private String placementReferenceId_ = "";
        private String creativeId_ = "";
        private String sessionId_ = "";
        private String placementType_ = "";
        private String adSource_ = "";
        private String mediationName_ = "";
        private String vmVersion_ = "";
        private String adState_ = "";
        private String experiments_ = "";
        private String adapterAdFormat_ = "";
        private String connectionTypeDetailAndroid_ = "";

        public static final class Builder extends AbstractC9042Hf0 implements SDKErrorOrBuilder {
            public /* synthetic */ Builder(C62431 c62431) {
                this();
            }

            public Builder clearAdLoadType() {
                copyOnWrite();
                ((SDKError) this.instance).clearAdLoadType();
                return this;
            }

            public Builder clearAdSource() {
                copyOnWrite();
                ((SDKError) this.instance).clearAdSource();
                return this;
            }

            public Builder clearAdState() {
                copyOnWrite();
                ((SDKError) this.instance).clearAdState();
                return this;
            }

            public Builder clearAdapterAdFormat() {
                copyOnWrite();
                ((SDKError) this.instance).clearAdapterAdFormat();
                return this;
            }

            public Builder clearAppState() {
                copyOnWrite();
                ((SDKError) this.instance).clearAppState();
                return this;
            }

            public Builder clearAt() {
                copyOnWrite();
                ((SDKError) this.instance).clearAt();
                return this;
            }

            public Builder clearConnectionType() {
                copyOnWrite();
                ((SDKError) this.instance).clearConnectionType();
                return this;
            }

            public Builder clearConnectionTypeDetail() {
                copyOnWrite();
                ((SDKError) this.instance).clearConnectionTypeDetail();
                return this;
            }

            public Builder clearConnectionTypeDetailAndroid() {
                copyOnWrite();
                ((SDKError) this.instance).clearConnectionTypeDetailAndroid();
                return this;
            }

            public Builder clearCreativeId() {
                copyOnWrite();
                ((SDKError) this.instance).clearCreativeId();
                return this;
            }

            public Builder clearEventId() {
                copyOnWrite();
                ((SDKError) this.instance).clearEventId();
                return this;
            }

            public Builder clearExperiments() {
                copyOnWrite();
                ((SDKError) this.instance).clearExperiments();
                return this;
            }

            public Builder clearIsAdPodding() {
                copyOnWrite();
                ((SDKError) this.instance).clearIsAdPodding();
                return this;
            }

            public Builder clearIsAdoEnabled() {
                copyOnWrite();
                ((SDKError) this.instance).clearIsAdoEnabled();
                return this;
            }

            public Builder clearIsHbPlacement() {
                copyOnWrite();
                ((SDKError) this.instance).clearIsHbPlacement();
                return this;
            }

            public Builder clearIsLowDataModeEnabled() {
                copyOnWrite();
                ((SDKError) this.instance).clearIsLowDataModeEnabled();
                return this;
            }

            public Builder clearIsPartialDownloadEnabled() {
                copyOnWrite();
                ((SDKError) this.instance).clearIsPartialDownloadEnabled();
                return this;
            }

            public Builder clearIsWebViewPrewarmEnabled() {
                copyOnWrite();
                ((SDKError) this.instance).clearIsWebViewPrewarmEnabled();
                return this;
            }

            public Builder clearMake() {
                copyOnWrite();
                ((SDKError) this.instance).clearMake();
                return this;
            }

            public Builder clearMediationName() {
                copyOnWrite();
                ((SDKError) this.instance).clearMediationName();
                return this;
            }

            public Builder clearMessage() {
                copyOnWrite();
                ((SDKError) this.instance).clearMessage();
                return this;
            }

            public Builder clearModel() {
                copyOnWrite();
                ((SDKError) this.instance).clearModel();
                return this;
            }

            public Builder clearOs() {
                copyOnWrite();
                ((SDKError) this.instance).clearOs();
                return this;
            }

            public Builder clearOsVersion() {
                copyOnWrite();
                ((SDKError) this.instance).clearOsVersion();
                return this;
            }

            public Builder clearPlacementReferenceId() {
                copyOnWrite();
                ((SDKError) this.instance).clearPlacementReferenceId();
                return this;
            }

            public Builder clearPlacementType() {
                copyOnWrite();
                ((SDKError) this.instance).clearPlacementType();
                return this;
            }

            public Builder clearReason() {
                copyOnWrite();
                ((SDKError) this.instance).clearReason();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((SDKError) this.instance).clearSessionId();
                return this;
            }

            public Builder clearVmVersion() {
                copyOnWrite();
                ((SDKError) this.instance).clearVmVersion();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getAdLoadType() {
                return ((SDKError) this.instance).getAdLoadType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getAdSource() {
                return ((SDKError) this.instance).getAdSource();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getAdSourceBytes() {
                return ((SDKError) this.instance).getAdSourceBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getAdState() {
                return ((SDKError) this.instance).getAdState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getAdStateBytes() {
                return ((SDKError) this.instance).getAdStateBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getAdapterAdFormat() {
                return ((SDKError) this.instance).getAdapterAdFormat();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getAdapterAdFormatBytes() {
                return ((SDKError) this.instance).getAdapterAdFormatBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getAppState() {
                return ((SDKError) this.instance).getAppState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getAt() {
                return ((SDKError) this.instance).getAt();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getConnectionType() {
                return ((SDKError) this.instance).getConnectionType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getConnectionTypeBytes() {
                return ((SDKError) this.instance).getConnectionTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getConnectionTypeDetail() {
                return ((SDKError) this.instance).getConnectionTypeDetail();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getConnectionTypeDetailAndroid() {
                return ((SDKError) this.instance).getConnectionTypeDetailAndroid();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getConnectionTypeDetailAndroidBytes() {
                return ((SDKError) this.instance).getConnectionTypeDetailAndroidBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getConnectionTypeDetailBytes() {
                return ((SDKError) this.instance).getConnectionTypeDetailBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getCreativeId() {
                return ((SDKError) this.instance).getCreativeId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getCreativeIdBytes() {
                return ((SDKError) this.instance).getCreativeIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getEventId() {
                return ((SDKError) this.instance).getEventId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getEventIdBytes() {
                return ((SDKError) this.instance).getEventIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getExperiments() {
                return ((SDKError) this.instance).getExperiments();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getExperimentsBytes() {
                return ((SDKError) this.instance).getExperimentsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsAdPodding() {
                return ((SDKError) this.instance).getIsAdPodding();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsAdoEnabled() {
                return ((SDKError) this.instance).getIsAdoEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getIsHbPlacement() {
                return ((SDKError) this.instance).getIsHbPlacement();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsLowDataModeEnabled() {
                return ((SDKError) this.instance).getIsLowDataModeEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsPartialDownloadEnabled() {
                return ((SDKError) this.instance).getIsPartialDownloadEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsWebViewPrewarmEnabled() {
                return ((SDKError) this.instance).getIsWebViewPrewarmEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getMake() {
                return ((SDKError) this.instance).getMake();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getMakeBytes() {
                return ((SDKError) this.instance).getMakeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getMediationName() {
                return ((SDKError) this.instance).getMediationName();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getMediationNameBytes() {
                return ((SDKError) this.instance).getMediationNameBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getMessage() {
                return ((SDKError) this.instance).getMessage();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getMessageBytes() {
                return ((SDKError) this.instance).getMessageBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getModel() {
                return ((SDKError) this.instance).getModel();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getModelBytes() {
                return ((SDKError) this.instance).getModelBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getOs() {
                return ((SDKError) this.instance).getOs();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getOsBytes() {
                return ((SDKError) this.instance).getOsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getOsVersion() {
                return ((SDKError) this.instance).getOsVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getOsVersionBytes() {
                return ((SDKError) this.instance).getOsVersionBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getPlacementReferenceId() {
                return ((SDKError) this.instance).getPlacementReferenceId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getPlacementReferenceIdBytes() {
                return ((SDKError) this.instance).getPlacementReferenceIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getPlacementType() {
                return ((SDKError) this.instance).getPlacementType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getPlacementTypeBytes() {
                return ((SDKError) this.instance).getPlacementTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public Reason getReason() {
                return ((SDKError) this.instance).getReason();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public int getReasonValue() {
                return ((SDKError) this.instance).getReasonValue();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getSessionId() {
                return ((SDKError) this.instance).getSessionId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getSessionIdBytes() {
                return ((SDKError) this.instance).getSessionIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getVmVersion() {
                return ((SDKError) this.instance).getVmVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public AbstractC8264us getVmVersionBytes() {
                return ((SDKError) this.instance).getVmVersionBytes();
            }

            public Builder setAdLoadType(long j) {
                copyOnWrite();
                ((SDKError) this.instance).setAdLoadType(j);
                return this;
            }

            public Builder setAdSource(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setAdSource(str);
                return this;
            }

            public Builder setAdSourceBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setAdSourceBytes(abstractC8264us);
                return this;
            }

            public Builder setAdState(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setAdState(str);
                return this;
            }

            public Builder setAdStateBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setAdStateBytes(abstractC8264us);
                return this;
            }

            public Builder setAdapterAdFormat(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setAdapterAdFormat(str);
                return this;
            }

            public Builder setAdapterAdFormatBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setAdapterAdFormatBytes(abstractC8264us);
                return this;
            }

            public Builder setAppState(long j) {
                copyOnWrite();
                ((SDKError) this.instance).setAppState(j);
                return this;
            }

            public Builder setAt(long j) {
                copyOnWrite();
                ((SDKError) this.instance).setAt(j);
                return this;
            }

            public Builder setConnectionType(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setConnectionType(str);
                return this;
            }

            public Builder setConnectionTypeBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setConnectionTypeBytes(abstractC8264us);
                return this;
            }

            public Builder setConnectionTypeDetail(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setConnectionTypeDetail(str);
                return this;
            }

            public Builder setConnectionTypeDetailAndroid(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setConnectionTypeDetailAndroid(str);
                return this;
            }

            public Builder setConnectionTypeDetailAndroidBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setConnectionTypeDetailAndroidBytes(abstractC8264us);
                return this;
            }

            public Builder setConnectionTypeDetailBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setConnectionTypeDetailBytes(abstractC8264us);
                return this;
            }

            public Builder setCreativeId(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setCreativeId(str);
                return this;
            }

            public Builder setCreativeIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setCreativeIdBytes(abstractC8264us);
                return this;
            }

            public Builder setEventId(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setEventId(str);
                return this;
            }

            public Builder setEventIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setEventIdBytes(abstractC8264us);
                return this;
            }

            public Builder setExperiments(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setExperiments(str);
                return this;
            }

            public Builder setExperimentsBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setExperimentsBytes(abstractC8264us);
                return this;
            }

            public Builder setIsAdPodding(boolean z) {
                copyOnWrite();
                ((SDKError) this.instance).setIsAdPodding(z);
                return this;
            }

            public Builder setIsAdoEnabled(boolean z) {
                copyOnWrite();
                ((SDKError) this.instance).setIsAdoEnabled(z);
                return this;
            }

            public Builder setIsHbPlacement(long j) {
                copyOnWrite();
                ((SDKError) this.instance).setIsHbPlacement(j);
                return this;
            }

            public Builder setIsLowDataModeEnabled(boolean z) {
                copyOnWrite();
                ((SDKError) this.instance).setIsLowDataModeEnabled(z);
                return this;
            }

            public Builder setIsPartialDownloadEnabled(boolean z) {
                copyOnWrite();
                ((SDKError) this.instance).setIsPartialDownloadEnabled(z);
                return this;
            }

            public Builder setIsWebViewPrewarmEnabled(boolean z) {
                copyOnWrite();
                ((SDKError) this.instance).setIsWebViewPrewarmEnabled(z);
                return this;
            }

            public Builder setMake(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setMake(str);
                return this;
            }

            public Builder setMakeBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setMakeBytes(abstractC8264us);
                return this;
            }

            public Builder setMediationName(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setMediationName(str);
                return this;
            }

            public Builder setMediationNameBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setMediationNameBytes(abstractC8264us);
                return this;
            }

            public Builder setMessage(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setMessage(str);
                return this;
            }

            public Builder setMessageBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setMessageBytes(abstractC8264us);
                return this;
            }

            public Builder setModel(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setModel(str);
                return this;
            }

            public Builder setModelBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setModelBytes(abstractC8264us);
                return this;
            }

            public Builder setOs(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setOs(str);
                return this;
            }

            public Builder setOsBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setOsBytes(abstractC8264us);
                return this;
            }

            public Builder setOsVersion(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setOsVersion(str);
                return this;
            }

            public Builder setOsVersionBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setOsVersionBytes(abstractC8264us);
                return this;
            }

            public Builder setPlacementReferenceId(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setPlacementReferenceId(str);
                return this;
            }

            public Builder setPlacementReferenceIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setPlacementReferenceIdBytes(abstractC8264us);
                return this;
            }

            public Builder setPlacementType(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setPlacementType(str);
                return this;
            }

            public Builder setPlacementTypeBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setPlacementTypeBytes(abstractC8264us);
                return this;
            }

            public Builder setReason(Reason reason) {
                copyOnWrite();
                ((SDKError) this.instance).setReason(reason);
                return this;
            }

            public Builder setReasonValue(int i) {
                copyOnWrite();
                ((SDKError) this.instance).setReasonValue(i);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setSessionIdBytes(abstractC8264us);
                return this;
            }

            public Builder setVmVersion(String str) {
                copyOnWrite();
                ((SDKError) this.instance).setVmVersion(str);
                return this;
            }

            public Builder setVmVersionBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKError) this.instance).setVmVersionBytes(abstractC8264us);
                return this;
            }

            private Builder() {
                super(SDKError.DEFAULT_INSTANCE);
            }
        }

        public enum Reason implements InterfaceC10050Zx0 {
            UNKNOWN_ERROR(0),
            INVALID_APP_ID(2),
            CURRENTLY_INITIALIZING(3),
            ALREADY_INITIALIZED(4),
            SDK_NOT_INITIALIZED(6),
            USER_AGENT_ERROR(7),
            API_REQUEST_ERROR(101),
            API_RESPONSE_DATA_ERROR(102),
            API_RESPONSE_DECODE_ERROR(103),
            API_FAILED_STATUS_CODE(104),
            INVALID_TEMPLATE_URL(105),
            INVALID_REQUEST_BUILDER_ERROR(INVALID_REQUEST_BUILDER_ERROR_VALUE),
            TEMPLATE_UNZIP_ERROR(109),
            INVALID_CTA_URL(110),
            INVALID_ASSET_URL(111),
            ASSET_REQUEST_ERROR(112),
            ASSET_RESPONSE_DATA_ERROR(113),
            ASSET_WRITE_ERROR(ASSET_WRITE_ERROR_VALUE),
            INVALID_INDEX_URL(INVALID_INDEX_URL_VALUE),
            GZIP_ENCODE_ERROR(GZIP_ENCODE_ERROR_VALUE),
            ASSET_FAILED_STATUS_CODE(ASSET_FAILED_STATUS_CODE_VALUE),
            PROTOBUF_SERIALIZATION_ERROR(PROTOBUF_SERIALIZATION_ERROR_VALUE),
            JSON_ENCODE_ERROR(119),
            TPAT_ERROR(TPAT_ERROR_VALUE),
            INVALID_ADS_ENDPOINT(INVALID_ADS_ENDPOINT_VALUE),
            INVALID_RI_ENDPOINT(123),
            INVALID_LOG_ERROR_ENDPOINT(INVALID_LOG_ERROR_ENDPOINT_VALUE),
            INVALID_METRICS_ENDPOINT(125),
            ASSET_FAILED_INSUFFICIENT_SPACE(126),
            ASSET_FAILED_MAX_SPACE_EXCEEDED(127),
            INVALID_TPAT_KEY(128),
            EMPTY_TPAT_ERROR(EMPTY_TPAT_ERROR_VALUE),
            MRAID_DOWNLOAD_JS_ERROR(MRAID_DOWNLOAD_JS_ERROR_VALUE),
            MRAID_JS_WRITE_FAILED(MRAID_JS_WRITE_FAILED_VALUE),
            OMSDK_DOWNLOAD_JS_ERROR(OMSDK_DOWNLOAD_JS_ERROR_VALUE),
            OMSDK_JS_WRITE_FAILED(OMSDK_JS_WRITE_FAILED_VALUE),
            STORE_REGION_CODE_ERROR(STORE_REGION_CODE_ERROR_VALUE),
            INVALID_CONFIG_RESPONSE(INVALID_CONFIG_RESPONSE_VALUE),
            PRIVACY_URL_ERROR(PRIVACY_URL_ERROR_VALUE),
            TPAT_RETRY_FAILED(TPAT_RETRY_FAILED_VALUE),
            CONFIG_REFRESH_FAILED(CONFIG_REFRESH_FAILED_VALUE),
            TEMPLATE_DOWNLOAD_ERROR(139),
            INVALID_EVENT_ID_ERROR(200),
            INVALID_PLACEMENT_ID(201),
            AD_CONSUMED(202),
            AD_IS_LOADING(203),
            AD_ALREADY_LOADED(204),
            AD_IS_PLAYING(205),
            AD_ALREADY_FAILED(206),
            PLACEMENT_AD_TYPE_MISMATCH(207),
            INVALID_BID_PAYLOAD(INVALID_BID_PAYLOAD_VALUE),
            INVALID_JSON_BID_PAYLOAD(INVALID_JSON_BID_PAYLOAD_VALUE),
            AD_NOT_LOADED(AD_NOT_LOADED_VALUE),
            PLACEMENT_SLEEP(212),
            INVALID_ADUNIT_BID_PAYLOAD(213),
            INVALID_GZIP_BID_PAYLOAD(214),
            AD_RESPONSE_EMPTY(215),
            AD_RESPONSE_INVALID_TEMPLATE_TYPE(AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE),
            AD_RESPONSE_TIMED_OUT(AD_RESPONSE_TIMED_OUT_VALUE),
            MRAID_JS_DOES_NOT_EXIST(MRAID_JS_DOES_NOT_EXIST_VALUE),
            MRAID_JS_COPY_FAILED(MRAID_JS_COPY_FAILED_VALUE),
            AD_RESPONSE_RETRY_AFTER(220),
            AD_LOAD_FAIL_RETRY_AFTER(221),
            INVALID_WATERFALL_PLACEMENT_ID(222),
            STALE_CACHED_RESPONSE(223),
            AD_LOAD_FAIL_EMPTY_BID_PAYLOAD(AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE),
            AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH(225),
            PRIVACY_ICON_FALLBACK_ERROR(226),
            INVALID_CSB_DATA(227),
            MRAID_ERROR(MRAID_ERROR_VALUE),
            INVALID_IFA_STATUS(INVALID_IFA_STATUS_VALUE),
            AD_EXPIRED(AD_EXPIRED_VALUE),
            MRAID_BRIDGE_ERROR(MRAID_BRIDGE_ERROR_VALUE),
            AD_EXPIRED_ON_PLAY(307),
            AD_WIN_NOTIFICATION_ERROR(308),
            ASSET_FAILED_TO_DELETE(ASSET_FAILED_TO_DELETE_VALUE),
            AD_HTML_FAILED_TO_LOAD(AD_HTML_FAILED_TO_LOAD_VALUE),
            MRAID_JS_CALL_EMPTY(MRAID_JS_CALL_EMPTY_VALUE),
            DEEPLINK_OPEN_FAILED(DEEPLINK_OPEN_FAILED_VALUE),
            EVALUATE_JAVASCRIPT_FAILED(EVALUATE_JAVASCRIPT_FAILED_VALUE),
            LINK_COMMAND_OPEN_FAILED(LINK_COMMAND_OPEN_FAILED_VALUE),
            JSON_PARAMS_ENCODE_ERROR(JSON_PARAMS_ENCODE_ERROR_VALUE),
            GENERATE_JSON_DATA_ERROR(GENERATE_JSON_DATA_ERROR_VALUE),
            AD_CLOSED_TEMPLATE_ERROR(AD_CLOSED_TEMPLATE_ERROR_VALUE),
            AD_CLOSED_MISSING_HEARTBEAT(AD_CLOSED_MISSING_HEARTBEAT_VALUE),
            SILENT_MODE_MONITOR_ERROR(SILENT_MODE_MONITOR_ERROR_VALUE),
            WEBVIEW_ERROR(WEBVIEW_ERROR_VALUE),
            BLACK_SCREEN_DETECTION_ERROR(BLACK_SCREEN_DETECTION_ERROR_VALUE),
            MRAID_UNRECOGNIZED_COMMAND(MRAID_UNRECOGNIZED_COMMAND_VALUE),
            EMBEDDED_BROWSER_INVALID_INDEX(EMBEDDED_BROWSER_INVALID_INDEX_VALUE),
            EMBEDDED_BROWSER_INVALID_LANDING_URL(EMBEDDED_BROWSER_INVALID_LANDING_URL_VALUE),
            EMBEDDED_BROWSER_PRESENTATION_FAILED(EMBEDDED_BROWSER_PRESENTATION_FAILED_VALUE),
            EMBEDDED_BROWSER_INVALID_STORE_RULE(EMBEDDED_BROWSER_INVALID_STORE_RULE_VALUE),
            EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED(EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED_VALUE),
            EMBEDDED_BROWSER_NAVIGATION_FAILED(EMBEDDED_BROWSER_NAVIGATION_FAILED_VALUE),
            CONCURRENT_PLAYBACK_UNSUPPORTED(400),
            BANNER_VIEW_INVALID_SIZE(500),
            NATIVE_ASSET_ERROR(600),
            NATIVE_VIDEO_PLAYBACK_ERROR(601),
            DNS_OVER_HTTP_FAILED(700),
            DOH_FETCH_FAILED(701),
            WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE(2000),
            WEB_VIEW_FAILED_NAVIGATION(2001),
            STORE_KIT_LOAD_ERROR(2002),
            OMSDK_COPY_ERROR(2003),
            STORE_OVERLAY_LOAD_ERROR(2004),
            REACHABILITY_INITIALIZATION_FAILED(2005),
            UNKNOWN_RADIO_ACCESS_TECHNOLOGY(2006),
            STORE_KIT_PRESENTATION_ERROR(2007),
            STORE_OVERLAY_PRESENTATION_ERROR(2008),
            INVALID_PLAY_PARAMETER(2009),
            STORE_OVERLAY_DISMISSAL_ERROR(2010),
            PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION(2011),
            APP_IMPRESSION_CREATION_FAILED(2012),
            HANDLE_TAP_FAILED(2013),
            HAPTIC_ENGINE_ERROR(2014),
            OUT_OF_MEMORY(3001),
            INLINE_INSTALL_ERROR(3002),
            VUNGLE_OIT_CREATION_ERROR(VUNGLE_OIT_CREATION_ERROR_VALUE),
            MEDIATION_ERROR(5000),
            AD_NO_FILL(AD_NO_FILL_VALUE),
            AD_LOAD_TOO_FREQUENTLY(AD_LOAD_TOO_FREQUENTLY_VALUE),
            AD_SERVER_ERROR(AD_SERVER_ERROR_VALUE),
            AD_PUBLISHER_MISMATCH(AD_PUBLISHER_MISMATCH_VALUE),
            AD_INTERNAL_INTEGRATION_ERROR(AD_INTERNAL_INTEGRATION_ERROR_VALUE),
            CONFIG_NOT_FOUND_ERROR(CONFIG_NOT_FOUND_ERROR_VALUE),
            UNRECOGNIZED(-1);

            public static final int AD_ALREADY_FAILED_VALUE = 206;
            public static final int AD_ALREADY_LOADED_VALUE = 204;

            @Deprecated
            public static final int AD_CLOSED_MISSING_HEARTBEAT_VALUE = 318;
            public static final int AD_CLOSED_TEMPLATE_ERROR_VALUE = 317;
            public static final int AD_CONSUMED_VALUE = 202;
            public static final int AD_EXPIRED_ON_PLAY_VALUE = 307;
            public static final int AD_EXPIRED_VALUE = 304;
            public static final int AD_HTML_FAILED_TO_LOAD_VALUE = 310;
            public static final int AD_INTERNAL_INTEGRATION_ERROR_VALUE = 30002;
            public static final int AD_IS_LOADING_VALUE = 203;
            public static final int AD_IS_PLAYING_VALUE = 205;
            public static final int AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE = 224;
            public static final int AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE = 225;
            public static final int AD_LOAD_FAIL_RETRY_AFTER_VALUE = 221;
            public static final int AD_LOAD_TOO_FREQUENTLY_VALUE = 10002;
            public static final int AD_NOT_LOADED_VALUE = 210;
            public static final int AD_NO_FILL_VALUE = 10001;
            public static final int AD_PUBLISHER_MISMATCH_VALUE = 30001;
            public static final int AD_RESPONSE_EMPTY_VALUE = 215;
            public static final int AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE = 216;
            public static final int AD_RESPONSE_RETRY_AFTER_VALUE = 220;
            public static final int AD_RESPONSE_TIMED_OUT_VALUE = 217;
            public static final int AD_SERVER_ERROR_VALUE = 20001;

            @Deprecated
            public static final int AD_WIN_NOTIFICATION_ERROR_VALUE = 308;

            @Deprecated
            public static final int ALREADY_INITIALIZED_VALUE = 4;
            public static final int API_FAILED_STATUS_CODE_VALUE = 104;
            public static final int API_REQUEST_ERROR_VALUE = 101;
            public static final int API_RESPONSE_DATA_ERROR_VALUE = 102;
            public static final int API_RESPONSE_DECODE_ERROR_VALUE = 103;
            public static final int APP_IMPRESSION_CREATION_FAILED_VALUE = 2012;
            public static final int ASSET_FAILED_INSUFFICIENT_SPACE_VALUE = 126;

            @Deprecated
            public static final int ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE = 127;

            @Deprecated
            public static final int ASSET_FAILED_STATUS_CODE_VALUE = 117;
            public static final int ASSET_FAILED_TO_DELETE_VALUE = 309;
            public static final int ASSET_REQUEST_ERROR_VALUE = 112;

            @Deprecated
            public static final int ASSET_RESPONSE_DATA_ERROR_VALUE = 113;
            public static final int ASSET_WRITE_ERROR_VALUE = 114;
            public static final int BANNER_VIEW_INVALID_SIZE_VALUE = 500;
            public static final int BLACK_SCREEN_DETECTION_ERROR_VALUE = 321;
            public static final int CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE = 400;
            public static final int CONFIG_NOT_FOUND_ERROR_VALUE = 30003;
            public static final int CONFIG_REFRESH_FAILED_VALUE = 138;

            @Deprecated
            public static final int CURRENTLY_INITIALIZING_VALUE = 3;
            public static final int DEEPLINK_OPEN_FAILED_VALUE = 312;
            public static final int DNS_OVER_HTTP_FAILED_VALUE = 700;
            public static final int DOH_FETCH_FAILED_VALUE = 701;
            public static final int EMBEDDED_BROWSER_INVALID_INDEX_VALUE = 323;
            public static final int EMBEDDED_BROWSER_INVALID_LANDING_URL_VALUE = 324;
            public static final int EMBEDDED_BROWSER_INVALID_STORE_RULE_VALUE = 326;
            public static final int EMBEDDED_BROWSER_NAVIGATION_FAILED_VALUE = 328;
            public static final int EMBEDDED_BROWSER_PRESENTATION_FAILED_VALUE = 325;
            public static final int EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED_VALUE = 327;
            public static final int EMPTY_TPAT_ERROR_VALUE = 129;
            public static final int EVALUATE_JAVASCRIPT_FAILED_VALUE = 313;
            public static final int GENERATE_JSON_DATA_ERROR_VALUE = 316;
            public static final int GZIP_ENCODE_ERROR_VALUE = 116;
            public static final int HANDLE_TAP_FAILED_VALUE = 2013;
            public static final int HAPTIC_ENGINE_ERROR_VALUE = 2014;
            public static final int INLINE_INSTALL_ERROR_VALUE = 3002;
            public static final int INVALID_ADS_ENDPOINT_VALUE = 122;
            public static final int INVALID_ADUNIT_BID_PAYLOAD_VALUE = 213;
            public static final int INVALID_APP_ID_VALUE = 2;
            public static final int INVALID_ASSET_URL_VALUE = 111;
            public static final int INVALID_BID_PAYLOAD_VALUE = 208;
            public static final int INVALID_CONFIG_RESPONSE_VALUE = 135;
            public static final int INVALID_CSB_DATA_VALUE = 227;
            public static final int INVALID_CTA_URL_VALUE = 110;
            public static final int INVALID_EVENT_ID_ERROR_VALUE = 200;
            public static final int INVALID_GZIP_BID_PAYLOAD_VALUE = 214;
            public static final int INVALID_IFA_STATUS_VALUE = 302;
            public static final int INVALID_INDEX_URL_VALUE = 115;
            public static final int INVALID_JSON_BID_PAYLOAD_VALUE = 209;
            public static final int INVALID_LOG_ERROR_ENDPOINT_VALUE = 124;
            public static final int INVALID_METRICS_ENDPOINT_VALUE = 125;
            public static final int INVALID_PLACEMENT_ID_VALUE = 201;
            public static final int INVALID_PLAY_PARAMETER_VALUE = 2009;
            public static final int INVALID_REQUEST_BUILDER_ERROR_VALUE = 106;
            public static final int INVALID_RI_ENDPOINT_VALUE = 123;
            public static final int INVALID_TEMPLATE_URL_VALUE = 105;
            public static final int INVALID_TPAT_KEY_VALUE = 128;

            @Deprecated
            public static final int INVALID_WATERFALL_PLACEMENT_ID_VALUE = 222;
            public static final int JSON_ENCODE_ERROR_VALUE = 119;
            public static final int JSON_PARAMS_ENCODE_ERROR_VALUE = 315;
            public static final int LINK_COMMAND_OPEN_FAILED_VALUE = 314;
            public static final int MEDIATION_ERROR_VALUE = 5000;
            public static final int MRAID_BRIDGE_ERROR_VALUE = 305;
            public static final int MRAID_DOWNLOAD_JS_ERROR_VALUE = 130;
            public static final int MRAID_ERROR_VALUE = 301;
            public static final int MRAID_JS_CALL_EMPTY_VALUE = 311;
            public static final int MRAID_JS_COPY_FAILED_VALUE = 219;
            public static final int MRAID_JS_DOES_NOT_EXIST_VALUE = 218;
            public static final int MRAID_JS_WRITE_FAILED_VALUE = 131;
            public static final int MRAID_UNRECOGNIZED_COMMAND_VALUE = 322;
            public static final int NATIVE_ASSET_ERROR_VALUE = 600;
            public static final int NATIVE_VIDEO_PLAYBACK_ERROR_VALUE = 601;
            public static final int OMSDK_COPY_ERROR_VALUE = 2003;
            public static final int OMSDK_DOWNLOAD_JS_ERROR_VALUE = 132;
            public static final int OMSDK_JS_WRITE_FAILED_VALUE = 133;
            public static final int OUT_OF_MEMORY_VALUE = 3001;
            public static final int PLACEMENT_AD_TYPE_MISMATCH_VALUE = 207;
            public static final int PLACEMENT_SLEEP_VALUE = 212;
            public static final int PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION_VALUE = 2011;
            public static final int PRIVACY_ICON_FALLBACK_ERROR_VALUE = 226;
            public static final int PRIVACY_URL_ERROR_VALUE = 136;
            public static final int PROTOBUF_SERIALIZATION_ERROR_VALUE = 118;
            public static final int REACHABILITY_INITIALIZATION_FAILED_VALUE = 2005;
            public static final int SDK_NOT_INITIALIZED_VALUE = 6;
            public static final int SILENT_MODE_MONITOR_ERROR_VALUE = 319;
            public static final int STALE_CACHED_RESPONSE_VALUE = 223;
            public static final int STORE_KIT_LOAD_ERROR_VALUE = 2002;
            public static final int STORE_KIT_PRESENTATION_ERROR_VALUE = 2007;
            public static final int STORE_OVERLAY_DISMISSAL_ERROR_VALUE = 2010;
            public static final int STORE_OVERLAY_LOAD_ERROR_VALUE = 2004;
            public static final int STORE_OVERLAY_PRESENTATION_ERROR_VALUE = 2008;
            public static final int STORE_REGION_CODE_ERROR_VALUE = 134;
            public static final int TEMPLATE_DOWNLOAD_ERROR_VALUE = 139;
            public static final int TEMPLATE_UNZIP_ERROR_VALUE = 109;
            public static final int TPAT_ERROR_VALUE = 121;
            public static final int TPAT_RETRY_FAILED_VALUE = 137;
            public static final int UNKNOWN_ERROR_VALUE = 0;
            public static final int UNKNOWN_RADIO_ACCESS_TECHNOLOGY_VALUE = 2006;
            public static final int USER_AGENT_ERROR_VALUE = 7;
            public static final int VUNGLE_OIT_CREATION_ERROR_VALUE = 4000;
            public static final int WEBVIEW_ERROR_VALUE = 320;
            public static final int WEB_VIEW_FAILED_NAVIGATION_VALUE = 2001;
            public static final int WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE_VALUE = 2000;
            private static final InterfaceC10540cy0 internalValueMap = new InterfaceC10540cy0() { // from class: com.vungle.ads.internal.protos.Sdk.SDKError.Reason.1
                public Reason findValueByNumber(int i) {
                    return Reason.forNumber(i);
                }
            };
            private final int value;

            public static final class ReasonVerifier implements InterfaceC10703dy0 {
                public static final InterfaceC10703dy0 INSTANCE = new ReasonVerifier();

                private ReasonVerifier() {
                }

                @Override // p000.InterfaceC10703dy0
                public boolean isInRange(int i) {
                    return Reason.forNumber(i) != null;
                }
            }

            Reason(int i) {
                this.value = i;
            }

            public static Reason forNumber(int i) {
                if (i == 2) {
                    return INVALID_APP_ID;
                }
                if (i == 3) {
                    return CURRENTLY_INITIALIZING;
                }
                if (i == 4) {
                    return ALREADY_INITIALIZED;
                }
                if (i == 6) {
                    return SDK_NOT_INITIALIZED;
                }
                if (i == 7) {
                    return USER_AGENT_ERROR;
                }
                if (i == 301) {
                    return MRAID_ERROR;
                }
                if (i == 302) {
                    return INVALID_IFA_STATUS;
                }
                if (i == 304) {
                    return AD_EXPIRED;
                }
                if (i == 305) {
                    return MRAID_BRIDGE_ERROR;
                }
                if (i == 0) {
                    return UNKNOWN_ERROR;
                }
                if (i == 400) {
                    return CONCURRENT_PLAYBACK_UNSUPPORTED;
                }
                if (i == 500) {
                    return BANNER_VIEW_INVALID_SIZE;
                }
                if (i == 4000) {
                    return VUNGLE_OIT_CREATION_ERROR;
                }
                if (i == 5000) {
                    return MEDIATION_ERROR;
                }
                if (i == 20001) {
                    return AD_SERVER_ERROR;
                }
                if (i == 600) {
                    return NATIVE_ASSET_ERROR;
                }
                if (i == 601) {
                    return NATIVE_VIDEO_PLAYBACK_ERROR;
                }
                if (i == 700) {
                    return DNS_OVER_HTTP_FAILED;
                }
                if (i == 701) {
                    return DOH_FETCH_FAILED;
                }
                if (i == 3001) {
                    return OUT_OF_MEMORY;
                }
                if (i == 3002) {
                    return INLINE_INSTALL_ERROR;
                }
                if (i == 10001) {
                    return AD_NO_FILL;
                }
                if (i == 10002) {
                    return AD_LOAD_TOO_FREQUENTLY;
                }
                switch (i) {
                    case 307:
                        return AD_EXPIRED_ON_PLAY;
                    case 308:
                        return AD_WIN_NOTIFICATION_ERROR;
                    case ASSET_FAILED_TO_DELETE_VALUE:
                        return ASSET_FAILED_TO_DELETE;
                    case AD_HTML_FAILED_TO_LOAD_VALUE:
                        return AD_HTML_FAILED_TO_LOAD;
                    case MRAID_JS_CALL_EMPTY_VALUE:
                        return MRAID_JS_CALL_EMPTY;
                    case DEEPLINK_OPEN_FAILED_VALUE:
                        return DEEPLINK_OPEN_FAILED;
                    case EVALUATE_JAVASCRIPT_FAILED_VALUE:
                        return EVALUATE_JAVASCRIPT_FAILED;
                    case LINK_COMMAND_OPEN_FAILED_VALUE:
                        return LINK_COMMAND_OPEN_FAILED;
                    case JSON_PARAMS_ENCODE_ERROR_VALUE:
                        return JSON_PARAMS_ENCODE_ERROR;
                    case GENERATE_JSON_DATA_ERROR_VALUE:
                        return GENERATE_JSON_DATA_ERROR;
                    case AD_CLOSED_TEMPLATE_ERROR_VALUE:
                        return AD_CLOSED_TEMPLATE_ERROR;
                    case AD_CLOSED_MISSING_HEARTBEAT_VALUE:
                        return AD_CLOSED_MISSING_HEARTBEAT;
                    case SILENT_MODE_MONITOR_ERROR_VALUE:
                        return SILENT_MODE_MONITOR_ERROR;
                    case WEBVIEW_ERROR_VALUE:
                        return WEBVIEW_ERROR;
                    case BLACK_SCREEN_DETECTION_ERROR_VALUE:
                        return BLACK_SCREEN_DETECTION_ERROR;
                    case MRAID_UNRECOGNIZED_COMMAND_VALUE:
                        return MRAID_UNRECOGNIZED_COMMAND;
                    case EMBEDDED_BROWSER_INVALID_INDEX_VALUE:
                        return EMBEDDED_BROWSER_INVALID_INDEX;
                    case EMBEDDED_BROWSER_INVALID_LANDING_URL_VALUE:
                        return EMBEDDED_BROWSER_INVALID_LANDING_URL;
                    case EMBEDDED_BROWSER_PRESENTATION_FAILED_VALUE:
                        return EMBEDDED_BROWSER_PRESENTATION_FAILED;
                    case EMBEDDED_BROWSER_INVALID_STORE_RULE_VALUE:
                        return EMBEDDED_BROWSER_INVALID_STORE_RULE;
                    case EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED_VALUE:
                        return EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED;
                    case EMBEDDED_BROWSER_NAVIGATION_FAILED_VALUE:
                        return EMBEDDED_BROWSER_NAVIGATION_FAILED;
                    default:
                        switch (i) {
                            case 2000:
                                return WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE;
                            case 2001:
                                return WEB_VIEW_FAILED_NAVIGATION;
                            case 2002:
                                return STORE_KIT_LOAD_ERROR;
                            case 2003:
                                return OMSDK_COPY_ERROR;
                            case 2004:
                                return STORE_OVERLAY_LOAD_ERROR;
                            case 2005:
                                return REACHABILITY_INITIALIZATION_FAILED;
                            case 2006:
                                return UNKNOWN_RADIO_ACCESS_TECHNOLOGY;
                            case 2007:
                                return STORE_KIT_PRESENTATION_ERROR;
                            case 2008:
                                return STORE_OVERLAY_PRESENTATION_ERROR;
                            case 2009:
                                return INVALID_PLAY_PARAMETER;
                            case 2010:
                                return STORE_OVERLAY_DISMISSAL_ERROR;
                            case 2011:
                                return PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION;
                            case 2012:
                                return APP_IMPRESSION_CREATION_FAILED;
                            case 2013:
                                return HANDLE_TAP_FAILED;
                            case 2014:
                                return HAPTIC_ENGINE_ERROR;
                            default:
                                switch (i) {
                                    case AD_PUBLISHER_MISMATCH_VALUE:
                                        return AD_PUBLISHER_MISMATCH;
                                    case AD_INTERNAL_INTEGRATION_ERROR_VALUE:
                                        return AD_INTERNAL_INTEGRATION_ERROR;
                                    case CONFIG_NOT_FOUND_ERROR_VALUE:
                                        return CONFIG_NOT_FOUND_ERROR;
                                    default:
                                        switch (i) {
                                            case 101:
                                                return API_REQUEST_ERROR;
                                            case 102:
                                                return API_RESPONSE_DATA_ERROR;
                                            case 103:
                                                return API_RESPONSE_DECODE_ERROR;
                                            case 104:
                                                return API_FAILED_STATUS_CODE;
                                            case 105:
                                                return INVALID_TEMPLATE_URL;
                                            case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                                                return INVALID_REQUEST_BUILDER_ERROR;
                                            default:
                                                switch (i) {
                                                    case 109:
                                                        return TEMPLATE_UNZIP_ERROR;
                                                    case 110:
                                                        return INVALID_CTA_URL;
                                                    case 111:
                                                        return INVALID_ASSET_URL;
                                                    case 112:
                                                        return ASSET_REQUEST_ERROR;
                                                    case 113:
                                                        return ASSET_RESPONSE_DATA_ERROR;
                                                    case ASSET_WRITE_ERROR_VALUE:
                                                        return ASSET_WRITE_ERROR;
                                                    case INVALID_INDEX_URL_VALUE:
                                                        return INVALID_INDEX_URL;
                                                    case GZIP_ENCODE_ERROR_VALUE:
                                                        return GZIP_ENCODE_ERROR;
                                                    case ASSET_FAILED_STATUS_CODE_VALUE:
                                                        return ASSET_FAILED_STATUS_CODE;
                                                    case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                                                        return PROTOBUF_SERIALIZATION_ERROR;
                                                    case 119:
                                                        return JSON_ENCODE_ERROR;
                                                    default:
                                                        switch (i) {
                                                            case TPAT_ERROR_VALUE:
                                                                return TPAT_ERROR;
                                                            case INVALID_ADS_ENDPOINT_VALUE:
                                                                return INVALID_ADS_ENDPOINT;
                                                            case 123:
                                                                return INVALID_RI_ENDPOINT;
                                                            case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                                                                return INVALID_LOG_ERROR_ENDPOINT;
                                                            case 125:
                                                                return INVALID_METRICS_ENDPOINT;
                                                            case 126:
                                                                return ASSET_FAILED_INSUFFICIENT_SPACE;
                                                            case 127:
                                                                return ASSET_FAILED_MAX_SPACE_EXCEEDED;
                                                            case 128:
                                                                return INVALID_TPAT_KEY;
                                                            case EMPTY_TPAT_ERROR_VALUE:
                                                                return EMPTY_TPAT_ERROR;
                                                            case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                                                                return MRAID_DOWNLOAD_JS_ERROR;
                                                            case MRAID_JS_WRITE_FAILED_VALUE:
                                                                return MRAID_JS_WRITE_FAILED;
                                                            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                                                                return OMSDK_DOWNLOAD_JS_ERROR;
                                                            case OMSDK_JS_WRITE_FAILED_VALUE:
                                                                return OMSDK_JS_WRITE_FAILED;
                                                            case STORE_REGION_CODE_ERROR_VALUE:
                                                                return STORE_REGION_CODE_ERROR;
                                                            case INVALID_CONFIG_RESPONSE_VALUE:
                                                                return INVALID_CONFIG_RESPONSE;
                                                            case PRIVACY_URL_ERROR_VALUE:
                                                                return PRIVACY_URL_ERROR;
                                                            case TPAT_RETRY_FAILED_VALUE:
                                                                return TPAT_RETRY_FAILED;
                                                            case CONFIG_REFRESH_FAILED_VALUE:
                                                                return CONFIG_REFRESH_FAILED;
                                                            case 139:
                                                                return TEMPLATE_DOWNLOAD_ERROR;
                                                            default:
                                                                switch (i) {
                                                                    case 200:
                                                                        return INVALID_EVENT_ID_ERROR;
                                                                    case 201:
                                                                        return INVALID_PLACEMENT_ID;
                                                                    case 202:
                                                                        return AD_CONSUMED;
                                                                    case 203:
                                                                        return AD_IS_LOADING;
                                                                    case 204:
                                                                        return AD_ALREADY_LOADED;
                                                                    case 205:
                                                                        return AD_IS_PLAYING;
                                                                    case 206:
                                                                        return AD_ALREADY_FAILED;
                                                                    case 207:
                                                                        return PLACEMENT_AD_TYPE_MISMATCH;
                                                                    case INVALID_BID_PAYLOAD_VALUE:
                                                                        return INVALID_BID_PAYLOAD;
                                                                    case INVALID_JSON_BID_PAYLOAD_VALUE:
                                                                        return INVALID_JSON_BID_PAYLOAD;
                                                                    case AD_NOT_LOADED_VALUE:
                                                                        return AD_NOT_LOADED;
                                                                    default:
                                                                        switch (i) {
                                                                            case 212:
                                                                                return PLACEMENT_SLEEP;
                                                                            case 213:
                                                                                return INVALID_ADUNIT_BID_PAYLOAD;
                                                                            case 214:
                                                                                return INVALID_GZIP_BID_PAYLOAD;
                                                                            case 215:
                                                                                return AD_RESPONSE_EMPTY;
                                                                            case AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE:
                                                                                return AD_RESPONSE_INVALID_TEMPLATE_TYPE;
                                                                            case AD_RESPONSE_TIMED_OUT_VALUE:
                                                                                return AD_RESPONSE_TIMED_OUT;
                                                                            case MRAID_JS_DOES_NOT_EXIST_VALUE:
                                                                                return MRAID_JS_DOES_NOT_EXIST;
                                                                            case MRAID_JS_COPY_FAILED_VALUE:
                                                                                return MRAID_JS_COPY_FAILED;
                                                                            case 220:
                                                                                return AD_RESPONSE_RETRY_AFTER;
                                                                            case 221:
                                                                                return AD_LOAD_FAIL_RETRY_AFTER;
                                                                            case 222:
                                                                                return INVALID_WATERFALL_PLACEMENT_ID;
                                                                            case 223:
                                                                                return STALE_CACHED_RESPONSE;
                                                                            case AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE:
                                                                                return AD_LOAD_FAIL_EMPTY_BID_PAYLOAD;
                                                                            case 225:
                                                                                return AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH;
                                                                            case 226:
                                                                                return PRIVACY_ICON_FALLBACK_ERROR;
                                                                            case 227:
                                                                                return INVALID_CSB_DATA;
                                                                            default:
                                                                                return null;
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
            }

            public static InterfaceC10540cy0 internalGetValueMap() {
                return internalValueMap;
            }

            public static InterfaceC10703dy0 internalGetVerifier() {
                return ReasonVerifier.INSTANCE;
            }

            @Override // p000.InterfaceC10050Zx0
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static Reason valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            SDKError sDKError = new SDKError();
            DEFAULT_INSTANCE = sDKError;
            AbstractC3086e.registerDefaultInstance(SDKError.class, sDKError);
        }

        private SDKError() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdLoadType() {
            this.adLoadType_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdSource() {
            this.adSource_ = getDefaultInstance().getAdSource();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdState() {
            this.adState_ = getDefaultInstance().getAdState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdapterAdFormat() {
            this.adapterAdFormat_ = getDefaultInstance().getAdapterAdFormat();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppState() {
            this.appState_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAt() {
            this.at_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionType() {
            this.connectionType_ = getDefaultInstance().getConnectionType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionTypeDetail() {
            this.connectionTypeDetail_ = getDefaultInstance().getConnectionTypeDetail();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionTypeDetailAndroid() {
            this.connectionTypeDetailAndroid_ = getDefaultInstance().getConnectionTypeDetailAndroid();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCreativeId() {
            this.creativeId_ = getDefaultInstance().getCreativeId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventId() {
            this.eventId_ = getDefaultInstance().getEventId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExperiments() {
            this.experiments_ = getDefaultInstance().getExperiments();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAdPodding() {
            this.isAdPodding_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAdoEnabled() {
            this.isAdoEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsHbPlacement() {
            this.isHbPlacement_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsLowDataModeEnabled() {
            this.isLowDataModeEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsPartialDownloadEnabled() {
            this.isPartialDownloadEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsWebViewPrewarmEnabled() {
            this.isWebViewPrewarmEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMake() {
            this.make_ = getDefaultInstance().getMake();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMediationName() {
            this.mediationName_ = getDefaultInstance().getMediationName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessage() {
            this.message_ = getDefaultInstance().getMessage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModel() {
            this.model_ = getDefaultInstance().getModel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOs() {
            this.os_ = getDefaultInstance().getOs();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOsVersion() {
            this.osVersion_ = getDefaultInstance().getOsVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlacementReferenceId() {
            this.placementReferenceId_ = getDefaultInstance().getPlacementReferenceId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlacementType() {
            this.placementType_ = getDefaultInstance().getPlacementType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReason() {
            this.reason_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVmVersion() {
            this.vmVersion_ = getDefaultInstance().getVmVersion();
        }

        public static SDKError getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKError parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKError) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKError parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC9865Wl1 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdLoadType(long j) {
            this.adLoadType_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdSource(String str) {
            str.getClass();
            this.adSource_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdSourceBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.adSource_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdState(String str) {
            str.getClass();
            this.adState_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdStateBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.adState_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdapterAdFormat(String str) {
            str.getClass();
            this.adapterAdFormat_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdapterAdFormatBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.adapterAdFormat_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppState(long j) {
            this.appState_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAt(long j) {
            this.at_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionType(String str) {
            str.getClass();
            this.connectionType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.connectionType_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetail(String str) {
            str.getClass();
            this.connectionTypeDetail_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetailAndroid(String str) {
            str.getClass();
            this.connectionTypeDetailAndroid_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetailAndroidBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.connectionTypeDetailAndroid_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetailBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.connectionTypeDetail_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeId(String str) {
            str.getClass();
            this.creativeId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.creativeId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventId(String str) {
            str.getClass();
            this.eventId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.eventId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExperiments(String str) {
            str.getClass();
            this.experiments_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExperimentsBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.experiments_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAdPodding(boolean z) {
            this.isAdPodding_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAdoEnabled(boolean z) {
            this.isAdoEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsHbPlacement(long j) {
            this.isHbPlacement_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsLowDataModeEnabled(boolean z) {
            this.isLowDataModeEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsPartialDownloadEnabled(boolean z) {
            this.isPartialDownloadEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsWebViewPrewarmEnabled(boolean z) {
            this.isWebViewPrewarmEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMake(String str) {
            str.getClass();
            this.make_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMakeBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.make_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediationName(String str) {
            str.getClass();
            this.mediationName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediationNameBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.mediationName_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessage(String str) {
            str.getClass();
            this.message_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.message_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModel(String str) {
            str.getClass();
            this.model_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModelBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.model_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOs(String str) {
            str.getClass();
            this.os_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.os_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsVersion(String str) {
            str.getClass();
            this.osVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsVersionBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.osVersion_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementReferenceId(String str) {
            str.getClass();
            this.placementReferenceId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementReferenceIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.placementReferenceId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementType(String str) {
            str.getClass();
            this.placementType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementTypeBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.placementType_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReason(Reason reason) {
            this.reason_ = reason.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReasonValue(int i) {
            this.reason_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.sessionId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVmVersion(String str) {
            str.getClass();
            this.vmVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVmVersionBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.vmVersion_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        @Override // com.google.protobuf.AbstractC3086e
        public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
            InterfaceC9865Wl1 interfaceC9865Wl1;
            C62431 c62431 = null;
            switch (enumC9690Tf0.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001d\u0000\u0000\u0001É\u001d\u0000\u0000\u0000\u0001\u0002\u0002\f\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000e\u0002\u000fȈ\u0010Ȉ\u0011\u0002\u0012Ȉ\u0013Ȉ\u0014\u0007\u0015\u0007\u0016\u0007\u0017Ȉ\u0018Ȉ\u0019\u0002\u001aȈ\u001b\u0007eȈÉ\u0007", new Object[]{"at_", "reason_", "message_", "eventId_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "sessionId_", "isHbPlacement_", "placementType_", "adSource_", "appState_", "mediationName_", "vmVersion_", "isAdoEnabled_", "isPartialDownloadEnabled_", "isAdPodding_", "adState_", "experiments_", "adLoadType_", "adapterAdFormat_", "isWebViewPrewarmEnabled_", "connectionTypeDetailAndroid_", "isLowDataModeEnabled_"});
                case 3:
                    return new SDKError();
                case 4:
                    return new Builder(c62431);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                    if (interfaceC9865Wl12 != null) {
                        return interfaceC9865Wl12;
                    }
                    synchronized (SDKError.class) {
                        try {
                            interfaceC9865Wl1 = PARSER;
                            if (interfaceC9865Wl1 == null) {
                                interfaceC9865Wl1 = new C9258Lf0();
                                PARSER = interfaceC9865Wl1;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return interfaceC9865Wl1;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getAdLoadType() {
            return this.adLoadType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getAdSource() {
            return this.adSource_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getAdSourceBytes() {
            return AbstractC8264us.m35000j(this.adSource_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getAdState() {
            return this.adState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getAdStateBytes() {
            return AbstractC8264us.m35000j(this.adState_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getAdapterAdFormat() {
            return this.adapterAdFormat_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getAdapterAdFormatBytes() {
            return AbstractC8264us.m35000j(this.adapterAdFormat_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getAppState() {
            return this.appState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getAt() {
            return this.at_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getConnectionType() {
            return this.connectionType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getConnectionTypeBytes() {
            return AbstractC8264us.m35000j(this.connectionType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getConnectionTypeDetail() {
            return this.connectionTypeDetail_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getConnectionTypeDetailAndroid() {
            return this.connectionTypeDetailAndroid_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getConnectionTypeDetailAndroidBytes() {
            return AbstractC8264us.m35000j(this.connectionTypeDetailAndroid_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getConnectionTypeDetailBytes() {
            return AbstractC8264us.m35000j(this.connectionTypeDetail_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getCreativeId() {
            return this.creativeId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getCreativeIdBytes() {
            return AbstractC8264us.m35000j(this.creativeId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getEventId() {
            return this.eventId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getEventIdBytes() {
            return AbstractC8264us.m35000j(this.eventId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getExperiments() {
            return this.experiments_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getExperimentsBytes() {
            return AbstractC8264us.m35000j(this.experiments_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsAdPodding() {
            return this.isAdPodding_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsAdoEnabled() {
            return this.isAdoEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getIsHbPlacement() {
            return this.isHbPlacement_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsLowDataModeEnabled() {
            return this.isLowDataModeEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsPartialDownloadEnabled() {
            return this.isPartialDownloadEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsWebViewPrewarmEnabled() {
            return this.isWebViewPrewarmEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getMake() {
            return this.make_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getMakeBytes() {
            return AbstractC8264us.m35000j(this.make_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getMediationName() {
            return this.mediationName_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getMediationNameBytes() {
            return AbstractC8264us.m35000j(this.mediationName_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getMessage() {
            return this.message_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getMessageBytes() {
            return AbstractC8264us.m35000j(this.message_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getModel() {
            return this.model_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getModelBytes() {
            return AbstractC8264us.m35000j(this.model_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getOs() {
            return this.os_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getOsBytes() {
            return AbstractC8264us.m35000j(this.os_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getOsVersionBytes() {
            return AbstractC8264us.m35000j(this.osVersion_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getPlacementReferenceId() {
            return this.placementReferenceId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getPlacementReferenceIdBytes() {
            return AbstractC8264us.m35000j(this.placementReferenceId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getPlacementType() {
            return this.placementType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getPlacementTypeBytes() {
            return AbstractC8264us.m35000j(this.placementType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public Reason getReason() {
            Reason forNumber = Reason.forNumber(this.reason_);
            return forNumber == null ? Reason.UNRECOGNIZED : forNumber;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public int getReasonValue() {
            return this.reason_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getSessionIdBytes() {
            return AbstractC8264us.m35000j(this.sessionId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getVmVersion() {
            return this.vmVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public AbstractC8264us getVmVersionBytes() {
            return AbstractC8264us.m35000j(this.vmVersion_);
        }

        public static Builder newBuilder(SDKError sDKError) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(sDKError);
        }

        public static SDKError parseDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
            return (SDKError) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static SDKError parseFrom(ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer, w40);
        }

        public static SDKError parseFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
        }

        public static SDKError parseFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us, w40);
        }

        public static SDKError parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKError parseFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr, w40);
        }

        public static SDKError parseFrom(InputStream inputStream) throws IOException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKError parseFrom(InputStream inputStream, W40 w40) throws IOException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static SDKError parseFrom(AbstractC6466dz abstractC6466dz) throws IOException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz);
        }

        public static SDKError parseFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
            return (SDKError) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz, w40);
        }
    }

    public static final class SDKErrorBatch extends AbstractC3086e implements SDKErrorBatchOrBuilder {
        private static final SDKErrorBatch DEFAULT_INSTANCE;
        public static final int ERRORS_FIELD_NUMBER = 1;
        private static volatile InterfaceC9865Wl1 PARSER;
        private InterfaceC11844ky0 errors_ = AbstractC3086e.emptyProtobufList();

        public static final class Builder extends AbstractC9042Hf0 implements SDKErrorBatchOrBuilder {
            public /* synthetic */ Builder(C62431 c62431) {
                this();
            }

            public Builder addAllErrors(Iterable<? extends SDKError> iterable) {
                copyOnWrite();
                ((SDKErrorBatch) this.instance).addAllErrors(iterable);
                return this;
            }

            public Builder addErrors(SDKError sDKError) {
                copyOnWrite();
                ((SDKErrorBatch) this.instance).addErrors(sDKError);
                return this;
            }

            public Builder clearErrors() {
                copyOnWrite();
                ((SDKErrorBatch) this.instance).clearErrors();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
            public SDKError getErrors(int i) {
                return ((SDKErrorBatch) this.instance).getErrors(i);
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
            public int getErrorsCount() {
                return ((SDKErrorBatch) this.instance).getErrorsCount();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
            public List<SDKError> getErrorsList() {
                return Collections.unmodifiableList(((SDKErrorBatch) this.instance).getErrorsList());
            }

            public Builder removeErrors(int i) {
                copyOnWrite();
                ((SDKErrorBatch) this.instance).removeErrors(i);
                return this;
            }

            public Builder setErrors(int i, SDKError sDKError) {
                copyOnWrite();
                ((SDKErrorBatch) this.instance).setErrors(i, sDKError);
                return this;
            }

            private Builder() {
                super(SDKErrorBatch.DEFAULT_INSTANCE);
            }

            public Builder addErrors(int i, SDKError sDKError) {
                copyOnWrite();
                ((SDKErrorBatch) this.instance).addErrors(i, sDKError);
                return this;
            }

            public Builder setErrors(int i, SDKError.Builder builder) {
                copyOnWrite();
                ((SDKErrorBatch) this.instance).setErrors(i, (SDKError) builder.build());
                return this;
            }

            public Builder addErrors(SDKError.Builder builder) {
                copyOnWrite();
                ((SDKErrorBatch) this.instance).addErrors((SDKError) builder.build());
                return this;
            }

            public Builder addErrors(int i, SDKError.Builder builder) {
                copyOnWrite();
                ((SDKErrorBatch) this.instance).addErrors(i, (SDKError) builder.build());
                return this;
            }
        }

        static {
            SDKErrorBatch sDKErrorBatch = new SDKErrorBatch();
            DEFAULT_INSTANCE = sDKErrorBatch;
            AbstractC3086e.registerDefaultInstance(SDKErrorBatch.class, sDKErrorBatch);
        }

        private SDKErrorBatch() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllErrors(Iterable<? extends SDKError> iterable) {
            ensureErrorsIsMutable();
            AbstractC0265E1.addAll((Iterable) iterable, (List) this.errors_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addErrors(SDKError sDKError) {
            sDKError.getClass();
            ensureErrorsIsMutable();
            this.errors_.add(sDKError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearErrors() {
            this.errors_ = AbstractC3086e.emptyProtobufList();
        }

        private void ensureErrorsIsMutable() {
            InterfaceC11844ky0 interfaceC11844ky0 = this.errors_;
            if (((AbstractC0937O1) interfaceC11844ky0).f10598a) {
                return;
            }
            this.errors_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }

        public static SDKErrorBatch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKErrorBatch parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKErrorBatch) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKErrorBatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC9865Wl1 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeErrors(int i) {
            ensureErrorsIsMutable();
            this.errors_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setErrors(int i, SDKError sDKError) {
            sDKError.getClass();
            ensureErrorsIsMutable();
            this.errors_.set(i, sDKError);
        }

        @Override // com.google.protobuf.AbstractC3086e
        public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
            InterfaceC9865Wl1 interfaceC9865Wl1;
            C62431 c62431 = null;
            switch (enumC9690Tf0.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"errors_", SDKError.class});
                case 3:
                    return new SDKErrorBatch();
                case 4:
                    return new Builder(c62431);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                    if (interfaceC9865Wl12 != null) {
                        return interfaceC9865Wl12;
                    }
                    synchronized (SDKErrorBatch.class) {
                        try {
                            interfaceC9865Wl1 = PARSER;
                            if (interfaceC9865Wl1 == null) {
                                interfaceC9865Wl1 = new C9258Lf0();
                                PARSER = interfaceC9865Wl1;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return interfaceC9865Wl1;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
        public SDKError getErrors(int i) {
            return (SDKError) this.errors_.get(i);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
        public int getErrorsCount() {
            return this.errors_.size();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
        public List<SDKError> getErrorsList() {
            return this.errors_;
        }

        public SDKErrorOrBuilder getErrorsOrBuilder(int i) {
            return (SDKErrorOrBuilder) this.errors_.get(i);
        }

        public List<? extends SDKErrorOrBuilder> getErrorsOrBuilderList() {
            return this.errors_;
        }

        public static Builder newBuilder(SDKErrorBatch sDKErrorBatch) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(sDKErrorBatch);
        }

        public static SDKErrorBatch parseDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
            return (SDKErrorBatch) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static SDKErrorBatch parseFrom(ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer, w40);
        }

        public static SDKErrorBatch parseFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addErrors(int i, SDKError sDKError) {
            sDKError.getClass();
            ensureErrorsIsMutable();
            this.errors_.add(i, sDKError);
        }

        public static SDKErrorBatch parseFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us, w40);
        }

        public static SDKErrorBatch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKErrorBatch parseFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr, w40);
        }

        public static SDKErrorBatch parseFrom(InputStream inputStream) throws IOException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKErrorBatch parseFrom(InputStream inputStream, W40 w40) throws IOException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static SDKErrorBatch parseFrom(AbstractC6466dz abstractC6466dz) throws IOException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz);
        }

        public static SDKErrorBatch parseFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
            return (SDKErrorBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz, w40);
        }
    }

    public interface SDKErrorBatchOrBuilder extends InterfaceC10220b01 {
        @Override // p000.InterfaceC10220b01
        /* synthetic */ ZZ0 getDefaultInstanceForType();

        SDKError getErrors(int i);

        int getErrorsCount();

        List<SDKError> getErrorsList();

        /* synthetic */ boolean isInitialized();
    }

    public interface SDKErrorOrBuilder extends InterfaceC10220b01 {
        long getAdLoadType();

        String getAdSource();

        AbstractC8264us getAdSourceBytes();

        String getAdState();

        AbstractC8264us getAdStateBytes();

        String getAdapterAdFormat();

        AbstractC8264us getAdapterAdFormatBytes();

        long getAppState();

        long getAt();

        String getConnectionType();

        AbstractC8264us getConnectionTypeBytes();

        String getConnectionTypeDetail();

        String getConnectionTypeDetailAndroid();

        AbstractC8264us getConnectionTypeDetailAndroidBytes();

        AbstractC8264us getConnectionTypeDetailBytes();

        String getCreativeId();

        AbstractC8264us getCreativeIdBytes();

        @Override // p000.InterfaceC10220b01
        /* synthetic */ ZZ0 getDefaultInstanceForType();

        String getEventId();

        AbstractC8264us getEventIdBytes();

        String getExperiments();

        AbstractC8264us getExperimentsBytes();

        boolean getIsAdPodding();

        boolean getIsAdoEnabled();

        long getIsHbPlacement();

        boolean getIsLowDataModeEnabled();

        boolean getIsPartialDownloadEnabled();

        boolean getIsWebViewPrewarmEnabled();

        String getMake();

        AbstractC8264us getMakeBytes();

        String getMediationName();

        AbstractC8264us getMediationNameBytes();

        String getMessage();

        AbstractC8264us getMessageBytes();

        String getModel();

        AbstractC8264us getModelBytes();

        String getOs();

        AbstractC8264us getOsBytes();

        String getOsVersion();

        AbstractC8264us getOsVersionBytes();

        String getPlacementReferenceId();

        AbstractC8264us getPlacementReferenceIdBytes();

        String getPlacementType();

        AbstractC8264us getPlacementTypeBytes();

        SDKError.Reason getReason();

        int getReasonValue();

        String getSessionId();

        AbstractC8264us getSessionIdBytes();

        String getVmVersion();

        AbstractC8264us getVmVersionBytes();

        /* synthetic */ boolean isInitialized();
    }

    public static final class SDKMetric extends AbstractC3086e implements SDKMetricOrBuilder {
        public static final int ADAPTERADFORMAT_FIELD_NUMBER = 26;
        public static final int ADLOADTYPE_FIELD_NUMBER = 25;
        public static final int ADSOURCE_FIELD_NUMBER = 16;
        public static final int ADSTATE_FIELD_NUMBER = 23;
        public static final int APPSTATE_FIELD_NUMBER = 18;
        public static final int CONNECTIONTYPEDETAIL_FIELD_NUMBER = 9;
        public static final int CONNECTIONTYPE_FIELD_NUMBER = 8;
        public static final int CREATIVEID_FIELD_NUMBER = 11;
        private static final SDKMetric DEFAULT_INSTANCE;
        public static final int EVENTID_FIELD_NUMBER = 12;
        public static final int EXPERIMENTS_FIELD_NUMBER = 24;
        public static final int ISADOENABLED_FIELD_NUMBER = 20;
        public static final int ISADPODDING_FIELD_NUMBER = 22;
        public static final int ISHBPLACEMENT_FIELD_NUMBER = 14;
        public static final int ISLOWDATAMODEENABLED_FIELD_NUMBER = 201;
        public static final int ISPARTIALDOWNLOADENABLED_FIELD_NUMBER = 21;
        public static final int ISWEBVIEWPREWARMENABLED_FIELD_NUMBER = 27;
        public static final int MAKE_FIELD_NUMBER = 4;
        public static final int MEDIATIONNAME_FIELD_NUMBER = 17;
        public static final int META_FIELD_NUMBER = 3;
        public static final int MODEL_FIELD_NUMBER = 5;
        public static final int OSVERSION_FIELD_NUMBER = 7;
        public static final int OS_FIELD_NUMBER = 6;
        private static volatile InterfaceC9865Wl1 PARSER = null;
        public static final int PLACEMENTREFERENCEID_FIELD_NUMBER = 10;
        public static final int PLACEMENTTYPE_FIELD_NUMBER = 15;
        public static final int SESSIONID_FIELD_NUMBER = 13;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int VALUE_FIELD_NUMBER = 2;
        public static final int VMVERSION_FIELD_NUMBER = 19;
        private long adLoadType_;
        private long appState_;
        private boolean isAdPodding_;
        private boolean isAdoEnabled_;
        private long isHbPlacement_;
        private boolean isLowDataModeEnabled_;
        private boolean isPartialDownloadEnabled_;
        private boolean isWebViewPrewarmEnabled_;
        private int type_;
        private long value_;
        private String meta_ = "";
        private String make_ = "";
        private String model_ = "";
        private String os_ = "";
        private String osVersion_ = "";
        private String connectionType_ = "";
        private String connectionTypeDetail_ = "";
        private String placementReferenceId_ = "";
        private String creativeId_ = "";
        private String eventId_ = "";
        private String sessionId_ = "";
        private String placementType_ = "";
        private String adSource_ = "";
        private String mediationName_ = "";
        private String vmVersion_ = "";
        private String adState_ = "";
        private String experiments_ = "";
        private String adapterAdFormat_ = "";

        public static final class Builder extends AbstractC9042Hf0 implements SDKMetricOrBuilder {
            public /* synthetic */ Builder(C62431 c62431) {
                this();
            }

            public Builder clearAdLoadType() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearAdLoadType();
                return this;
            }

            public Builder clearAdSource() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearAdSource();
                return this;
            }

            public Builder clearAdState() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearAdState();
                return this;
            }

            public Builder clearAdapterAdFormat() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearAdapterAdFormat();
                return this;
            }

            public Builder clearAppState() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearAppState();
                return this;
            }

            public Builder clearConnectionType() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearConnectionType();
                return this;
            }

            public Builder clearConnectionTypeDetail() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearConnectionTypeDetail();
                return this;
            }

            public Builder clearCreativeId() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearCreativeId();
                return this;
            }

            public Builder clearEventId() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearEventId();
                return this;
            }

            public Builder clearExperiments() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearExperiments();
                return this;
            }

            public Builder clearIsAdPodding() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearIsAdPodding();
                return this;
            }

            public Builder clearIsAdoEnabled() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearIsAdoEnabled();
                return this;
            }

            public Builder clearIsHbPlacement() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearIsHbPlacement();
                return this;
            }

            public Builder clearIsLowDataModeEnabled() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearIsLowDataModeEnabled();
                return this;
            }

            public Builder clearIsPartialDownloadEnabled() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearIsPartialDownloadEnabled();
                return this;
            }

            public Builder clearIsWebViewPrewarmEnabled() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearIsWebViewPrewarmEnabled();
                return this;
            }

            public Builder clearMake() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearMake();
                return this;
            }

            public Builder clearMediationName() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearMediationName();
                return this;
            }

            public Builder clearMeta() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearMeta();
                return this;
            }

            public Builder clearModel() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearModel();
                return this;
            }

            public Builder clearOs() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearOs();
                return this;
            }

            public Builder clearOsVersion() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearOsVersion();
                return this;
            }

            public Builder clearPlacementReferenceId() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearPlacementReferenceId();
                return this;
            }

            public Builder clearPlacementType() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearPlacementType();
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearSessionId();
                return this;
            }

            public Builder clearType() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearType();
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearValue();
                return this;
            }

            public Builder clearVmVersion() {
                copyOnWrite();
                ((SDKMetric) this.instance).clearVmVersion();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getAdLoadType() {
                return ((SDKMetric) this.instance).getAdLoadType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getAdSource() {
                return ((SDKMetric) this.instance).getAdSource();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getAdSourceBytes() {
                return ((SDKMetric) this.instance).getAdSourceBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getAdState() {
                return ((SDKMetric) this.instance).getAdState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getAdStateBytes() {
                return ((SDKMetric) this.instance).getAdStateBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getAdapterAdFormat() {
                return ((SDKMetric) this.instance).getAdapterAdFormat();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getAdapterAdFormatBytes() {
                return ((SDKMetric) this.instance).getAdapterAdFormatBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getAppState() {
                return ((SDKMetric) this.instance).getAppState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getConnectionType() {
                return ((SDKMetric) this.instance).getConnectionType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getConnectionTypeBytes() {
                return ((SDKMetric) this.instance).getConnectionTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getConnectionTypeDetail() {
                return ((SDKMetric) this.instance).getConnectionTypeDetail();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getConnectionTypeDetailBytes() {
                return ((SDKMetric) this.instance).getConnectionTypeDetailBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getCreativeId() {
                return ((SDKMetric) this.instance).getCreativeId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getCreativeIdBytes() {
                return ((SDKMetric) this.instance).getCreativeIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getEventId() {
                return ((SDKMetric) this.instance).getEventId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getEventIdBytes() {
                return ((SDKMetric) this.instance).getEventIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getExperiments() {
                return ((SDKMetric) this.instance).getExperiments();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getExperimentsBytes() {
                return ((SDKMetric) this.instance).getExperimentsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsAdPodding() {
                return ((SDKMetric) this.instance).getIsAdPodding();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsAdoEnabled() {
                return ((SDKMetric) this.instance).getIsAdoEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getIsHbPlacement() {
                return ((SDKMetric) this.instance).getIsHbPlacement();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsLowDataModeEnabled() {
                return ((SDKMetric) this.instance).getIsLowDataModeEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsPartialDownloadEnabled() {
                return ((SDKMetric) this.instance).getIsPartialDownloadEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsWebViewPrewarmEnabled() {
                return ((SDKMetric) this.instance).getIsWebViewPrewarmEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getMake() {
                return ((SDKMetric) this.instance).getMake();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getMakeBytes() {
                return ((SDKMetric) this.instance).getMakeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getMediationName() {
                return ((SDKMetric) this.instance).getMediationName();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getMediationNameBytes() {
                return ((SDKMetric) this.instance).getMediationNameBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getMeta() {
                return ((SDKMetric) this.instance).getMeta();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getMetaBytes() {
                return ((SDKMetric) this.instance).getMetaBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getModel() {
                return ((SDKMetric) this.instance).getModel();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getModelBytes() {
                return ((SDKMetric) this.instance).getModelBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getOs() {
                return ((SDKMetric) this.instance).getOs();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getOsBytes() {
                return ((SDKMetric) this.instance).getOsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getOsVersion() {
                return ((SDKMetric) this.instance).getOsVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getOsVersionBytes() {
                return ((SDKMetric) this.instance).getOsVersionBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getPlacementReferenceId() {
                return ((SDKMetric) this.instance).getPlacementReferenceId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getPlacementReferenceIdBytes() {
                return ((SDKMetric) this.instance).getPlacementReferenceIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getPlacementType() {
                return ((SDKMetric) this.instance).getPlacementType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getPlacementTypeBytes() {
                return ((SDKMetric) this.instance).getPlacementTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getSessionId() {
                return ((SDKMetric) this.instance).getSessionId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getSessionIdBytes() {
                return ((SDKMetric) this.instance).getSessionIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public SDKMetricType getType() {
                return ((SDKMetric) this.instance).getType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public int getTypeValue() {
                return ((SDKMetric) this.instance).getTypeValue();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getValue() {
                return ((SDKMetric) this.instance).getValue();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getVmVersion() {
                return ((SDKMetric) this.instance).getVmVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public AbstractC8264us getVmVersionBytes() {
                return ((SDKMetric) this.instance).getVmVersionBytes();
            }

            public Builder setAdLoadType(long j) {
                copyOnWrite();
                ((SDKMetric) this.instance).setAdLoadType(j);
                return this;
            }

            public Builder setAdSource(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setAdSource(str);
                return this;
            }

            public Builder setAdSourceBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setAdSourceBytes(abstractC8264us);
                return this;
            }

            public Builder setAdState(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setAdState(str);
                return this;
            }

            public Builder setAdStateBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setAdStateBytes(abstractC8264us);
                return this;
            }

            public Builder setAdapterAdFormat(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setAdapterAdFormat(str);
                return this;
            }

            public Builder setAdapterAdFormatBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setAdapterAdFormatBytes(abstractC8264us);
                return this;
            }

            public Builder setAppState(long j) {
                copyOnWrite();
                ((SDKMetric) this.instance).setAppState(j);
                return this;
            }

            public Builder setConnectionType(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setConnectionType(str);
                return this;
            }

            public Builder setConnectionTypeBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setConnectionTypeBytes(abstractC8264us);
                return this;
            }

            public Builder setConnectionTypeDetail(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setConnectionTypeDetail(str);
                return this;
            }

            public Builder setConnectionTypeDetailBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setConnectionTypeDetailBytes(abstractC8264us);
                return this;
            }

            public Builder setCreativeId(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setCreativeId(str);
                return this;
            }

            public Builder setCreativeIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setCreativeIdBytes(abstractC8264us);
                return this;
            }

            public Builder setEventId(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setEventId(str);
                return this;
            }

            public Builder setEventIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setEventIdBytes(abstractC8264us);
                return this;
            }

            public Builder setExperiments(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setExperiments(str);
                return this;
            }

            public Builder setExperimentsBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setExperimentsBytes(abstractC8264us);
                return this;
            }

            public Builder setIsAdPodding(boolean z) {
                copyOnWrite();
                ((SDKMetric) this.instance).setIsAdPodding(z);
                return this;
            }

            public Builder setIsAdoEnabled(boolean z) {
                copyOnWrite();
                ((SDKMetric) this.instance).setIsAdoEnabled(z);
                return this;
            }

            public Builder setIsHbPlacement(long j) {
                copyOnWrite();
                ((SDKMetric) this.instance).setIsHbPlacement(j);
                return this;
            }

            public Builder setIsLowDataModeEnabled(boolean z) {
                copyOnWrite();
                ((SDKMetric) this.instance).setIsLowDataModeEnabled(z);
                return this;
            }

            public Builder setIsPartialDownloadEnabled(boolean z) {
                copyOnWrite();
                ((SDKMetric) this.instance).setIsPartialDownloadEnabled(z);
                return this;
            }

            public Builder setIsWebViewPrewarmEnabled(boolean z) {
                copyOnWrite();
                ((SDKMetric) this.instance).setIsWebViewPrewarmEnabled(z);
                return this;
            }

            public Builder setMake(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setMake(str);
                return this;
            }

            public Builder setMakeBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setMakeBytes(abstractC8264us);
                return this;
            }

            public Builder setMediationName(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setMediationName(str);
                return this;
            }

            public Builder setMediationNameBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setMediationNameBytes(abstractC8264us);
                return this;
            }

            public Builder setMeta(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setMeta(str);
                return this;
            }

            public Builder setMetaBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setMetaBytes(abstractC8264us);
                return this;
            }

            public Builder setModel(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setModel(str);
                return this;
            }

            public Builder setModelBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setModelBytes(abstractC8264us);
                return this;
            }

            public Builder setOs(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setOs(str);
                return this;
            }

            public Builder setOsBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setOsBytes(abstractC8264us);
                return this;
            }

            public Builder setOsVersion(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setOsVersion(str);
                return this;
            }

            public Builder setOsVersionBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setOsVersionBytes(abstractC8264us);
                return this;
            }

            public Builder setPlacementReferenceId(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setPlacementReferenceId(str);
                return this;
            }

            public Builder setPlacementReferenceIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setPlacementReferenceIdBytes(abstractC8264us);
                return this;
            }

            public Builder setPlacementType(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setPlacementType(str);
                return this;
            }

            public Builder setPlacementTypeBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setPlacementTypeBytes(abstractC8264us);
                return this;
            }

            public Builder setSessionId(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setSessionId(str);
                return this;
            }

            public Builder setSessionIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setSessionIdBytes(abstractC8264us);
                return this;
            }

            public Builder setType(SDKMetricType sDKMetricType) {
                copyOnWrite();
                ((SDKMetric) this.instance).setType(sDKMetricType);
                return this;
            }

            public Builder setTypeValue(int i) {
                copyOnWrite();
                ((SDKMetric) this.instance).setTypeValue(i);
                return this;
            }

            public Builder setValue(long j) {
                copyOnWrite();
                ((SDKMetric) this.instance).setValue(j);
                return this;
            }

            public Builder setVmVersion(String str) {
                copyOnWrite();
                ((SDKMetric) this.instance).setVmVersion(str);
                return this;
            }

            public Builder setVmVersionBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((SDKMetric) this.instance).setVmVersionBytes(abstractC8264us);
                return this;
            }

            private Builder() {
                super(SDKMetric.DEFAULT_INSTANCE);
            }
        }

        public enum SDKMetricType implements InterfaceC10050Zx0 {
            UNKNOWN_METRIC_TYPE(0),
            AD_REQUEST_TO_RESPONSE_DURATION_MS(1),
            AD_RESPONSE_TO_SHOW_DURATION_MS(2),
            AD_SHOW_TO_DISPLAY_DURATION_MS(3),
            AD_DISPLAY_TO_CLICK_DURATION_MS(4),
            IOS_STORE_KIT_LOAD_TIME_MS(5),
            INIT_REQUEST_TO_RESPONSE_DURATION_MS(6),
            ASSET_DOWNLOAD_DURATION_MS(7),
            LOCAL_ASSETS_USED(8),
            REMOTE_ASSETS_USED(9),
            TEMPLATE_DOWNLOAD_DURATION_MS(10),
            AD_REQUEST_TO_CALLBACK_DURATION_MS(11),
            AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS(12),
            ASSET_FILE_SIZE(13),
            USER_AGENT_LOAD_DURATION_MS(14),
            TEMPLATE_ZIP_SIZE(15),
            CACHED_ASSETS_USED(16),
            LOAD_AD_API(17),
            TPAT_FIRED(18),
            TPAT_SUCCESS(19),
            WIN_NOTIF_FIRED(20),
            WIN_NOTIF_SUCCESS(21),
            AD_EXPIRED_BEFORE_PLAY(22),
            PLAY_AD_API(23),
            AD_LOAD_FAIL(24),
            VIEW_NOT_VISIBLE_ON_PLAY(25),
            MRAID_DOWNLOAD_JS_RETRY_SUCCESS(26),
            OMSDK_DOWNLOAD_JS_RETRY_SUCCESS(27),
            PRIVACY_URL_OPENED(28),
            NOTIFICATION_REDIRECT(29),
            AD_PLAY_RESET_ON_DEINIT(30),
            TEMPLATE_HTML_SIZE(31),
            CONFIG_LOADED_FROM_INIT(32),
            CONFIG_LOADED_FROM_AD_LOAD(33),
            CONFIG_LOADED_FROM_ADM_LOAD(34),
            AD_SHOW_TO_PRESENT_DURATION_MS(35),
            AD_SHOW_TO_FAIL_DURATION_MS(36),
            AD_PRESENT_TO_DISPLAY_DURATION_MS(37),
            BID_TOKEN_REQUESTED(38),
            BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS(39),
            BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS(40),
            AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS(41),
            AD_SHOW_TO_CLOSE_DURATION_MS(42),
            AD_LOAD_TO_CALLBACK_DURATION_MS(43),
            AD_LOAD_TO_CALLBACK_ADO_DURATION_MS(44),
            SDK_INIT_API(45),
            AD_START_EVENT(46),
            AD_CLICK_EVENT(47),
            AD_SHOW_TO_VALIDATION_DURATION_MS(48),
            AD_VALIDATION_TO_PRESENT_DURATION_MS(49),
            AD_LEAVE_APPLICATION(50),
            AD_REWARD_USER(51),
            AD_REQUIRED_DOWNLOAD_DURATION_MS(52),
            AD_OPTIONAL_DOWNLOAD_DURATION_MS(53),
            AD_BACKGROUND_BEFORE_IMPRESSION(54),
            AD_CLOSED_BEFORE_IMPRESSION(55),
            AD_VISIBILITY(56),
            INIT_TO_SUCCESS_CALLBACK_DURATION_MS(57),
            INIT_TO_FAIL_CALLBACK_DURATION_MS(58),
            AD_START_TO_BACKGROUND_DURATION_MS(59),
            ASSET_PARTIAL_DOWNLOAD_DURATION_MS(60),
            APP_BACKGROUND_DURING_AD_LOAD(61),
            DEPRECATED_API_USED(62),
            AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET(63),
            AD_PRELOAD_TO_READY_DURATION_MS(64),
            CONCURRENT_CACHED_WEBVIEW_COUNT(65),
            BLACK_SCREEN_IS_DETECTED(66),
            NATIVE_PLAY_ASSET_TYPE(67),
            NATIVE_VIDEO_PREPARE_DURATION_MS(68),
            NATIVE_AD_DISPLAY_DURATION(69),
            ASSET_DOWNLOAD_RETRY_STATUS(70),
            AD_VISIBLE_DURATION_MS(71),
            VM_TEMPLATE_CACHE_HIT(72),
            VM_TEMPLATE_PRE_DOWNLOAD_STATUS(73),
            CREATIVE_TRIGGERED_REDIRECT(74),
            BANNER_SIZE_NEGOTIATED(75),
            DNS_OVER_HTTP_FLOW(76),
            TEMP_PLACEMENT_BID_LOAD(77),
            NATIVE_IMAGE_DOWNSAMPLED(78),
            EMBEDDED_BROWSER_REQUEST(79),
            EMBEDDED_BROWSER_PRESENTED(80),
            EMBEDDED_BROWSER_FIRST_PAGE(81),
            EMBEDDED_BROWSER_STORE_PRESENTED(82),
            EMBEDDED_BROWSER_FALLBACK(83),
            EMBEDDED_BROWSER_SESSION_DURATION_MS(84),
            EMBEDDED_BROWSER_APP_OPENED(85),
            DEEPLINK_OPEN_ATTEMPTED(86),
            ILRD_SUBSCRIPTION_RESULT(87),
            ILRD_CALLBACK_RESULT(88),
            ILRD_DELIVERY_RESULT(89),
            AD_UNCLOSED_INIT_GAP_DURATION_MS(90),
            AD_UNPLAYED_AT_CLEANUP(91),
            NATIVE_AD_CREATIVE_SIZE(92),
            SKOVERLAY_PRESENTED_FOR_AD(2000),
            SAFARI_PRESENTED_FOR_AD(2001),
            STORE_KIT_PRESENTED_FOR_AD(2002),
            STORE_KIT_NOT_READY(2003),
            LAUNCH_STORE_KIT_REQUEST(2004),
            LAUNCH_SKOVERLAY_REQUEST(2005),
            LAUNCH_SAFARI_REQUEST(2006),
            IDFV_RESTRICTED(2007),
            NOTIFICATION_WAIT_FOR_CONNECTIVITY(2008),
            IDFV_VALUE_CHANGED(2009),
            AD_WILL_CLOSE(2010),
            APP_TERM_DURING_AD_BEFORE_IMPRESSION(2011),
            HANDLE_TAP_REQUEST(2012),
            HANDLE_TAP_SUCCESS(2013),
            MRAID_REDIRECT_USED(2014),
            HARDWARE_ACCELERATE_DISABLED(3001),
            BANNER_AUTO_REDIRECT(3002),
            BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL(3003),
            INLINE_INSTALL_STATUS(3004),
            EMBEDDED_BROWSER_DOWNLOAD_BLOCKED(3005),
            UNRECOGNIZED(-1);

            public static final int AD_BACKGROUND_BEFORE_IMPRESSION_VALUE = 54;
            public static final int AD_CLICK_EVENT_VALUE = 47;
            public static final int AD_CLOSED_BEFORE_IMPRESSION_VALUE = 55;
            public static final int AD_DISPLAY_TO_CLICK_DURATION_MS_VALUE = 4;

            @Deprecated
            public static final int AD_EXPIRED_BEFORE_PLAY_VALUE = 22;
            public static final int AD_LEAVE_APPLICATION_VALUE = 50;
            public static final int AD_LOAD_FAIL_VALUE = 24;
            public static final int AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE = 44;
            public static final int AD_LOAD_TO_CALLBACK_DURATION_MS_VALUE = 43;
            public static final int AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE = 41;
            public static final int AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE = 53;
            public static final int AD_PLAY_RESET_ON_DEINIT_VALUE = 30;
            public static final int AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE = 63;
            public static final int AD_PRELOAD_TO_READY_DURATION_MS_VALUE = 64;
            public static final int AD_PRESENT_TO_DISPLAY_DURATION_MS_VALUE = 37;
            public static final int AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS_VALUE = 12;
            public static final int AD_REQUEST_TO_CALLBACK_DURATION_MS_VALUE = 11;
            public static final int AD_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 1;
            public static final int AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE = 52;
            public static final int AD_RESPONSE_TO_SHOW_DURATION_MS_VALUE = 2;
            public static final int AD_REWARD_USER_VALUE = 51;
            public static final int AD_SHOW_TO_CLOSE_DURATION_MS_VALUE = 42;
            public static final int AD_SHOW_TO_DISPLAY_DURATION_MS_VALUE = 3;
            public static final int AD_SHOW_TO_FAIL_DURATION_MS_VALUE = 36;

            @Deprecated
            public static final int AD_SHOW_TO_PRESENT_DURATION_MS_VALUE = 35;
            public static final int AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE = 48;
            public static final int AD_START_EVENT_VALUE = 46;
            public static final int AD_START_TO_BACKGROUND_DURATION_MS_VALUE = 59;
            public static final int AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE = 90;
            public static final int AD_UNPLAYED_AT_CLEANUP_VALUE = 91;
            public static final int AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE = 49;
            public static final int AD_VISIBILITY_VALUE = 56;
            public static final int AD_VISIBLE_DURATION_MS_VALUE = 71;
            public static final int AD_WILL_CLOSE_VALUE = 2010;
            public static final int APP_BACKGROUND_DURING_AD_LOAD_VALUE = 61;
            public static final int APP_TERM_DURING_AD_BEFORE_IMPRESSION_VALUE = 2011;
            public static final int ASSET_DOWNLOAD_DURATION_MS_VALUE = 7;
            public static final int ASSET_DOWNLOAD_RETRY_STATUS_VALUE = 70;
            public static final int ASSET_FILE_SIZE_VALUE = 13;
            public static final int ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE = 60;
            public static final int BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL_VALUE = 3003;
            public static final int BANNER_AUTO_REDIRECT_VALUE = 3002;
            public static final int BANNER_SIZE_NEGOTIATED_VALUE = 75;
            public static final int BID_TOKEN_REQUESTED_VALUE = 38;
            public static final int BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE = 40;
            public static final int BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 39;
            public static final int BLACK_SCREEN_IS_DETECTED_VALUE = 66;
            public static final int CACHED_ASSETS_USED_VALUE = 16;
            public static final int CONCURRENT_CACHED_WEBVIEW_COUNT_VALUE = 65;
            public static final int CONFIG_LOADED_FROM_ADM_LOAD_VALUE = 34;
            public static final int CONFIG_LOADED_FROM_AD_LOAD_VALUE = 33;
            public static final int CONFIG_LOADED_FROM_INIT_VALUE = 32;
            public static final int CREATIVE_TRIGGERED_REDIRECT_VALUE = 74;
            public static final int DEEPLINK_OPEN_ATTEMPTED_VALUE = 86;
            public static final int DEPRECATED_API_USED_VALUE = 62;
            public static final int DNS_OVER_HTTP_FLOW_VALUE = 76;
            public static final int EMBEDDED_BROWSER_APP_OPENED_VALUE = 85;
            public static final int EMBEDDED_BROWSER_DOWNLOAD_BLOCKED_VALUE = 3005;
            public static final int EMBEDDED_BROWSER_FALLBACK_VALUE = 83;
            public static final int EMBEDDED_BROWSER_FIRST_PAGE_VALUE = 81;
            public static final int EMBEDDED_BROWSER_PRESENTED_VALUE = 80;
            public static final int EMBEDDED_BROWSER_REQUEST_VALUE = 79;
            public static final int EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE = 84;
            public static final int EMBEDDED_BROWSER_STORE_PRESENTED_VALUE = 82;
            public static final int HANDLE_TAP_REQUEST_VALUE = 2012;
            public static final int HANDLE_TAP_SUCCESS_VALUE = 2013;
            public static final int HARDWARE_ACCELERATE_DISABLED_VALUE = 3001;
            public static final int IDFV_RESTRICTED_VALUE = 2007;
            public static final int IDFV_VALUE_CHANGED_VALUE = 2009;
            public static final int ILRD_CALLBACK_RESULT_VALUE = 88;
            public static final int ILRD_DELIVERY_RESULT_VALUE = 89;
            public static final int ILRD_SUBSCRIPTION_RESULT_VALUE = 87;
            public static final int INIT_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 6;
            public static final int INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE = 58;
            public static final int INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE = 57;
            public static final int INLINE_INSTALL_STATUS_VALUE = 3004;
            public static final int IOS_STORE_KIT_LOAD_TIME_MS_VALUE = 5;
            public static final int LAUNCH_SAFARI_REQUEST_VALUE = 2006;
            public static final int LAUNCH_SKOVERLAY_REQUEST_VALUE = 2005;
            public static final int LAUNCH_STORE_KIT_REQUEST_VALUE = 2004;
            public static final int LOAD_AD_API_VALUE = 17;

            @Deprecated
            public static final int LOCAL_ASSETS_USED_VALUE = 8;
            public static final int MRAID_DOWNLOAD_JS_RETRY_SUCCESS_VALUE = 26;
            public static final int MRAID_REDIRECT_USED_VALUE = 2014;
            public static final int NATIVE_AD_CREATIVE_SIZE_VALUE = 92;
            public static final int NATIVE_AD_DISPLAY_DURATION_VALUE = 69;
            public static final int NATIVE_IMAGE_DOWNSAMPLED_VALUE = 78;
            public static final int NATIVE_PLAY_ASSET_TYPE_VALUE = 67;
            public static final int NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE = 68;
            public static final int NOTIFICATION_REDIRECT_VALUE = 29;
            public static final int NOTIFICATION_WAIT_FOR_CONNECTIVITY_VALUE = 2008;
            public static final int OMSDK_DOWNLOAD_JS_RETRY_SUCCESS_VALUE = 27;
            public static final int PLAY_AD_API_VALUE = 23;
            public static final int PRIVACY_URL_OPENED_VALUE = 28;

            @Deprecated
            public static final int REMOTE_ASSETS_USED_VALUE = 9;
            public static final int SAFARI_PRESENTED_FOR_AD_VALUE = 2001;
            public static final int SDK_INIT_API_VALUE = 45;
            public static final int SKOVERLAY_PRESENTED_FOR_AD_VALUE = 2000;
            public static final int STORE_KIT_NOT_READY_VALUE = 2003;
            public static final int STORE_KIT_PRESENTED_FOR_AD_VALUE = 2002;
            public static final int TEMPLATE_DOWNLOAD_DURATION_MS_VALUE = 10;
            public static final int TEMPLATE_HTML_SIZE_VALUE = 31;
            public static final int TEMPLATE_ZIP_SIZE_VALUE = 15;
            public static final int TEMP_PLACEMENT_BID_LOAD_VALUE = 77;
            public static final int TPAT_FIRED_VALUE = 18;
            public static final int TPAT_SUCCESS_VALUE = 19;
            public static final int UNKNOWN_METRIC_TYPE_VALUE = 0;
            public static final int USER_AGENT_LOAD_DURATION_MS_VALUE = 14;

            @Deprecated
            public static final int VIEW_NOT_VISIBLE_ON_PLAY_VALUE = 25;
            public static final int VM_TEMPLATE_CACHE_HIT_VALUE = 72;
            public static final int VM_TEMPLATE_PRE_DOWNLOAD_STATUS_VALUE = 73;
            public static final int WIN_NOTIF_FIRED_VALUE = 20;
            public static final int WIN_NOTIF_SUCCESS_VALUE = 21;
            private static final InterfaceC10540cy0 internalValueMap = new InterfaceC10540cy0() { // from class: com.vungle.ads.internal.protos.Sdk.SDKMetric.SDKMetricType.1
                public SDKMetricType findValueByNumber(int i) {
                    return SDKMetricType.forNumber(i);
                }
            };
            private final int value;

            public static final class SDKMetricTypeVerifier implements InterfaceC10703dy0 {
                public static final InterfaceC10703dy0 INSTANCE = new SDKMetricTypeVerifier();

                private SDKMetricTypeVerifier() {
                }

                @Override // p000.InterfaceC10703dy0
                public boolean isInRange(int i) {
                    return SDKMetricType.forNumber(i) != null;
                }
            }

            SDKMetricType(int i) {
                this.value = i;
            }

            public static SDKMetricType forNumber(int i) {
                switch (i) {
                    case 0:
                        return UNKNOWN_METRIC_TYPE;
                    case 1:
                        return AD_REQUEST_TO_RESPONSE_DURATION_MS;
                    case 2:
                        return AD_RESPONSE_TO_SHOW_DURATION_MS;
                    case 3:
                        return AD_SHOW_TO_DISPLAY_DURATION_MS;
                    case 4:
                        return AD_DISPLAY_TO_CLICK_DURATION_MS;
                    case 5:
                        return IOS_STORE_KIT_LOAD_TIME_MS;
                    case 6:
                        return INIT_REQUEST_TO_RESPONSE_DURATION_MS;
                    case 7:
                        return ASSET_DOWNLOAD_DURATION_MS;
                    case 8:
                        return LOCAL_ASSETS_USED;
                    case 9:
                        return REMOTE_ASSETS_USED;
                    case 10:
                        return TEMPLATE_DOWNLOAD_DURATION_MS;
                    case 11:
                        return AD_REQUEST_TO_CALLBACK_DURATION_MS;
                    case 12:
                        return AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS;
                    case 13:
                        return ASSET_FILE_SIZE;
                    case 14:
                        return USER_AGENT_LOAD_DURATION_MS;
                    case 15:
                        return TEMPLATE_ZIP_SIZE;
                    case 16:
                        return CACHED_ASSETS_USED;
                    case 17:
                        return LOAD_AD_API;
                    case 18:
                        return TPAT_FIRED;
                    case 19:
                        return TPAT_SUCCESS;
                    case 20:
                        return WIN_NOTIF_FIRED;
                    case 21:
                        return WIN_NOTIF_SUCCESS;
                    case 22:
                        return AD_EXPIRED_BEFORE_PLAY;
                    case 23:
                        return PLAY_AD_API;
                    case 24:
                        return AD_LOAD_FAIL;
                    case 25:
                        return VIEW_NOT_VISIBLE_ON_PLAY;
                    case 26:
                        return MRAID_DOWNLOAD_JS_RETRY_SUCCESS;
                    case 27:
                        return OMSDK_DOWNLOAD_JS_RETRY_SUCCESS;
                    case 28:
                        return PRIVACY_URL_OPENED;
                    case 29:
                        return NOTIFICATION_REDIRECT;
                    case 30:
                        return AD_PLAY_RESET_ON_DEINIT;
                    case 31:
                        return TEMPLATE_HTML_SIZE;
                    case 32:
                        return CONFIG_LOADED_FROM_INIT;
                    case 33:
                        return CONFIG_LOADED_FROM_AD_LOAD;
                    case 34:
                        return CONFIG_LOADED_FROM_ADM_LOAD;
                    case 35:
                        return AD_SHOW_TO_PRESENT_DURATION_MS;
                    case 36:
                        return AD_SHOW_TO_FAIL_DURATION_MS;
                    case 37:
                        return AD_PRESENT_TO_DISPLAY_DURATION_MS;
                    case 38:
                        return BID_TOKEN_REQUESTED;
                    case 39:
                        return BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS;
                    case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                        return BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS;
                    case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                        return AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS;
                    case 42:
                        return AD_SHOW_TO_CLOSE_DURATION_MS;
                    case 43:
                        return AD_LOAD_TO_CALLBACK_DURATION_MS;
                    case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                        return AD_LOAD_TO_CALLBACK_ADO_DURATION_MS;
                    case SDK_INIT_API_VALUE:
                        return SDK_INIT_API;
                    case AD_START_EVENT_VALUE:
                        return AD_START_EVENT;
                    case AD_CLICK_EVENT_VALUE:
                        return AD_CLICK_EVENT;
                    case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                        return AD_SHOW_TO_VALIDATION_DURATION_MS;
                    case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                        return AD_VALIDATION_TO_PRESENT_DURATION_MS;
                    case 50:
                        return AD_LEAVE_APPLICATION;
                    case AD_REWARD_USER_VALUE:
                        return AD_REWARD_USER;
                    case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                        return AD_REQUIRED_DOWNLOAD_DURATION_MS;
                    case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                        return AD_OPTIONAL_DOWNLOAD_DURATION_MS;
                    case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                        return AD_BACKGROUND_BEFORE_IMPRESSION;
                    case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                        return AD_CLOSED_BEFORE_IMPRESSION;
                    case AD_VISIBILITY_VALUE:
                        return AD_VISIBILITY;
                    case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                        return INIT_TO_SUCCESS_CALLBACK_DURATION_MS;
                    case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                        return INIT_TO_FAIL_CALLBACK_DURATION_MS;
                    case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                        return AD_START_TO_BACKGROUND_DURATION_MS;
                    case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                        return ASSET_PARTIAL_DOWNLOAD_DURATION_MS;
                    case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                        return APP_BACKGROUND_DURING_AD_LOAD;
                    case 62:
                        return DEPRECATED_API_USED;
                    case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                        return AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET;
                    case 64:
                        return AD_PRELOAD_TO_READY_DURATION_MS;
                    case 65:
                        return CONCURRENT_CACHED_WEBVIEW_COUNT;
                    case BLACK_SCREEN_IS_DETECTED_VALUE:
                        return BLACK_SCREEN_IS_DETECTED;
                    case NATIVE_PLAY_ASSET_TYPE_VALUE:
                        return NATIVE_PLAY_ASSET_TYPE;
                    case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                        return NATIVE_VIDEO_PREPARE_DURATION_MS;
                    case 69:
                        return NATIVE_AD_DISPLAY_DURATION;
                    case ASSET_DOWNLOAD_RETRY_STATUS_VALUE:
                        return ASSET_DOWNLOAD_RETRY_STATUS;
                    case AD_VISIBLE_DURATION_MS_VALUE:
                        return AD_VISIBLE_DURATION_MS;
                    case VM_TEMPLATE_CACHE_HIT_VALUE:
                        return VM_TEMPLATE_CACHE_HIT;
                    case VM_TEMPLATE_PRE_DOWNLOAD_STATUS_VALUE:
                        return VM_TEMPLATE_PRE_DOWNLOAD_STATUS;
                    case CREATIVE_TRIGGERED_REDIRECT_VALUE:
                        return CREATIVE_TRIGGERED_REDIRECT;
                    case BANNER_SIZE_NEGOTIATED_VALUE:
                        return BANNER_SIZE_NEGOTIATED;
                    case DNS_OVER_HTTP_FLOW_VALUE:
                        return DNS_OVER_HTTP_FLOW;
                    case TEMP_PLACEMENT_BID_LOAD_VALUE:
                        return TEMP_PLACEMENT_BID_LOAD;
                    case NATIVE_IMAGE_DOWNSAMPLED_VALUE:
                        return NATIVE_IMAGE_DOWNSAMPLED;
                    case 79:
                        return EMBEDDED_BROWSER_REQUEST;
                    case 80:
                        return EMBEDDED_BROWSER_PRESENTED;
                    case 81:
                        return EMBEDDED_BROWSER_FIRST_PAGE;
                    case EMBEDDED_BROWSER_STORE_PRESENTED_VALUE:
                        return EMBEDDED_BROWSER_STORE_PRESENTED;
                    case EMBEDDED_BROWSER_FALLBACK_VALUE:
                        return EMBEDDED_BROWSER_FALLBACK;
                    case EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE:
                        return EMBEDDED_BROWSER_SESSION_DURATION_MS;
                    case EMBEDDED_BROWSER_APP_OPENED_VALUE:
                        return EMBEDDED_BROWSER_APP_OPENED;
                    case DEEPLINK_OPEN_ATTEMPTED_VALUE:
                        return DEEPLINK_OPEN_ATTEMPTED;
                    case ILRD_SUBSCRIPTION_RESULT_VALUE:
                        return ILRD_SUBSCRIPTION_RESULT;
                    case ILRD_CALLBACK_RESULT_VALUE:
                        return ILRD_CALLBACK_RESULT;
                    case ILRD_DELIVERY_RESULT_VALUE:
                        return ILRD_DELIVERY_RESULT;
                    case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
                        return AD_UNCLOSED_INIT_GAP_DURATION_MS;
                    case AD_UNPLAYED_AT_CLEANUP_VALUE:
                        return AD_UNPLAYED_AT_CLEANUP;
                    case NATIVE_AD_CREATIVE_SIZE_VALUE:
                        return NATIVE_AD_CREATIVE_SIZE;
                    default:
                        switch (i) {
                            case 2000:
                                return SKOVERLAY_PRESENTED_FOR_AD;
                            case 2001:
                                return SAFARI_PRESENTED_FOR_AD;
                            case 2002:
                                return STORE_KIT_PRESENTED_FOR_AD;
                            case 2003:
                                return STORE_KIT_NOT_READY;
                            case 2004:
                                return LAUNCH_STORE_KIT_REQUEST;
                            case 2005:
                                return LAUNCH_SKOVERLAY_REQUEST;
                            case 2006:
                                return LAUNCH_SAFARI_REQUEST;
                            case 2007:
                                return IDFV_RESTRICTED;
                            case 2008:
                                return NOTIFICATION_WAIT_FOR_CONNECTIVITY;
                            case 2009:
                                return IDFV_VALUE_CHANGED;
                            case 2010:
                                return AD_WILL_CLOSE;
                            case 2011:
                                return APP_TERM_DURING_AD_BEFORE_IMPRESSION;
                            case 2012:
                                return HANDLE_TAP_REQUEST;
                            case 2013:
                                return HANDLE_TAP_SUCCESS;
                            case 2014:
                                return MRAID_REDIRECT_USED;
                            default:
                                switch (i) {
                                    case 3001:
                                        return HARDWARE_ACCELERATE_DISABLED;
                                    case 3002:
                                        return BANNER_AUTO_REDIRECT;
                                    case 3003:
                                        return BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL;
                                    case 3004:
                                        return INLINE_INSTALL_STATUS;
                                    case 3005:
                                        return EMBEDDED_BROWSER_DOWNLOAD_BLOCKED;
                                    default:
                                        return null;
                                }
                        }
                }
            }

            public static InterfaceC10540cy0 internalGetValueMap() {
                return internalValueMap;
            }

            public static InterfaceC10703dy0 internalGetVerifier() {
                return SDKMetricTypeVerifier.INSTANCE;
            }

            @Override // p000.InterfaceC10050Zx0
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static SDKMetricType valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            SDKMetric sDKMetric = new SDKMetric();
            DEFAULT_INSTANCE = sDKMetric;
            AbstractC3086e.registerDefaultInstance(SDKMetric.class, sDKMetric);
        }

        private SDKMetric() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdLoadType() {
            this.adLoadType_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdSource() {
            this.adSource_ = getDefaultInstance().getAdSource();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdState() {
            this.adState_ = getDefaultInstance().getAdState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdapterAdFormat() {
            this.adapterAdFormat_ = getDefaultInstance().getAdapterAdFormat();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppState() {
            this.appState_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionType() {
            this.connectionType_ = getDefaultInstance().getConnectionType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnectionTypeDetail() {
            this.connectionTypeDetail_ = getDefaultInstance().getConnectionTypeDetail();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCreativeId() {
            this.creativeId_ = getDefaultInstance().getCreativeId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventId() {
            this.eventId_ = getDefaultInstance().getEventId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExperiments() {
            this.experiments_ = getDefaultInstance().getExperiments();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAdPodding() {
            this.isAdPodding_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsAdoEnabled() {
            this.isAdoEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsHbPlacement() {
            this.isHbPlacement_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsLowDataModeEnabled() {
            this.isLowDataModeEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsPartialDownloadEnabled() {
            this.isPartialDownloadEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsWebViewPrewarmEnabled() {
            this.isWebViewPrewarmEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMake() {
            this.make_ = getDefaultInstance().getMake();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMediationName() {
            this.mediationName_ = getDefaultInstance().getMediationName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMeta() {
            this.meta_ = getDefaultInstance().getMeta();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModel() {
            this.model_ = getDefaultInstance().getModel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOs() {
            this.os_ = getDefaultInstance().getOs();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOsVersion() {
            this.osVersion_ = getDefaultInstance().getOsVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlacementReferenceId() {
            this.placementReferenceId_ = getDefaultInstance().getPlacementReferenceId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlacementType() {
            this.placementType_ = getDefaultInstance().getPlacementType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVmVersion() {
            this.vmVersion_ = getDefaultInstance().getVmVersion();
        }

        public static SDKMetric getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKMetric parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKMetric) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKMetric parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC9865Wl1 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdLoadType(long j) {
            this.adLoadType_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdSource(String str) {
            str.getClass();
            this.adSource_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdSourceBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.adSource_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdState(String str) {
            str.getClass();
            this.adState_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdStateBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.adState_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdapterAdFormat(String str) {
            str.getClass();
            this.adapterAdFormat_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdapterAdFormatBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.adapterAdFormat_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppState(long j) {
            this.appState_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionType(String str) {
            str.getClass();
            this.connectionType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.connectionType_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetail(String str) {
            str.getClass();
            this.connectionTypeDetail_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectionTypeDetailBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.connectionTypeDetail_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeId(String str) {
            str.getClass();
            this.creativeId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.creativeId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventId(String str) {
            str.getClass();
            this.eventId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.eventId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExperiments(String str) {
            str.getClass();
            this.experiments_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExperimentsBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.experiments_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAdPodding(boolean z) {
            this.isAdPodding_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsAdoEnabled(boolean z) {
            this.isAdoEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsHbPlacement(long j) {
            this.isHbPlacement_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsLowDataModeEnabled(boolean z) {
            this.isLowDataModeEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsPartialDownloadEnabled(boolean z) {
            this.isPartialDownloadEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsWebViewPrewarmEnabled(boolean z) {
            this.isWebViewPrewarmEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMake(String str) {
            str.getClass();
            this.make_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMakeBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.make_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediationName(String str) {
            str.getClass();
            this.mediationName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMediationNameBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.mediationName_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMeta(String str) {
            str.getClass();
            this.meta_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetaBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.meta_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModel(String str) {
            str.getClass();
            this.model_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModelBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.model_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOs(String str) {
            str.getClass();
            this.os_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.os_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsVersion(String str) {
            str.getClass();
            this.osVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsVersionBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.osVersion_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementReferenceId(String str) {
            str.getClass();
            this.placementReferenceId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementReferenceIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.placementReferenceId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementType(String str) {
            str.getClass();
            this.placementType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPlacementTypeBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.placementType_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.sessionId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(SDKMetricType sDKMetricType) {
            this.type_ = sDKMetricType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeValue(int i) {
            this.type_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(long j) {
            this.value_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVmVersion(String str) {
            str.getClass();
            this.vmVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVmVersionBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.vmVersion_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        @Override // com.google.protobuf.AbstractC3086e
        public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
            InterfaceC9865Wl1 interfaceC9865Wl1;
            C62431 c62431 = null;
            switch (enumC9690Tf0.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001c\u0000\u0000\u0001É\u001c\u0000\u0000\u0000\u0001\f\u0002\u0002\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000e\u0002\u000fȈ\u0010Ȉ\u0011Ȉ\u0012\u0002\u0013Ȉ\u0014\u0007\u0015\u0007\u0016\u0007\u0017Ȉ\u0018Ȉ\u0019\u0002\u001aȈ\u001b\u0007É\u0007", new Object[]{"type_", "value_", "meta_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "eventId_", "sessionId_", "isHbPlacement_", "placementType_", "adSource_", "mediationName_", "appState_", "vmVersion_", "isAdoEnabled_", "isPartialDownloadEnabled_", "isAdPodding_", "adState_", "experiments_", "adLoadType_", "adapterAdFormat_", "isWebViewPrewarmEnabled_", "isLowDataModeEnabled_"});
                case 3:
                    return new SDKMetric();
                case 4:
                    return new Builder(c62431);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                    if (interfaceC9865Wl12 != null) {
                        return interfaceC9865Wl12;
                    }
                    synchronized (SDKMetric.class) {
                        try {
                            interfaceC9865Wl1 = PARSER;
                            if (interfaceC9865Wl1 == null) {
                                interfaceC9865Wl1 = new C9258Lf0();
                                PARSER = interfaceC9865Wl1;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return interfaceC9865Wl1;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getAdLoadType() {
            return this.adLoadType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getAdSource() {
            return this.adSource_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getAdSourceBytes() {
            return AbstractC8264us.m35000j(this.adSource_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getAdState() {
            return this.adState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getAdStateBytes() {
            return AbstractC8264us.m35000j(this.adState_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getAdapterAdFormat() {
            return this.adapterAdFormat_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getAdapterAdFormatBytes() {
            return AbstractC8264us.m35000j(this.adapterAdFormat_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getAppState() {
            return this.appState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getConnectionType() {
            return this.connectionType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getConnectionTypeBytes() {
            return AbstractC8264us.m35000j(this.connectionType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getConnectionTypeDetail() {
            return this.connectionTypeDetail_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getConnectionTypeDetailBytes() {
            return AbstractC8264us.m35000j(this.connectionTypeDetail_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getCreativeId() {
            return this.creativeId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getCreativeIdBytes() {
            return AbstractC8264us.m35000j(this.creativeId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getEventId() {
            return this.eventId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getEventIdBytes() {
            return AbstractC8264us.m35000j(this.eventId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getExperiments() {
            return this.experiments_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getExperimentsBytes() {
            return AbstractC8264us.m35000j(this.experiments_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsAdPodding() {
            return this.isAdPodding_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsAdoEnabled() {
            return this.isAdoEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getIsHbPlacement() {
            return this.isHbPlacement_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsLowDataModeEnabled() {
            return this.isLowDataModeEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsPartialDownloadEnabled() {
            return this.isPartialDownloadEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsWebViewPrewarmEnabled() {
            return this.isWebViewPrewarmEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getMake() {
            return this.make_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getMakeBytes() {
            return AbstractC8264us.m35000j(this.make_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getMediationName() {
            return this.mediationName_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getMediationNameBytes() {
            return AbstractC8264us.m35000j(this.mediationName_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getMeta() {
            return this.meta_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getMetaBytes() {
            return AbstractC8264us.m35000j(this.meta_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getModel() {
            return this.model_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getModelBytes() {
            return AbstractC8264us.m35000j(this.model_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getOs() {
            return this.os_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getOsBytes() {
            return AbstractC8264us.m35000j(this.os_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getOsVersionBytes() {
            return AbstractC8264us.m35000j(this.osVersion_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getPlacementReferenceId() {
            return this.placementReferenceId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getPlacementReferenceIdBytes() {
            return AbstractC8264us.m35000j(this.placementReferenceId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getPlacementType() {
            return this.placementType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getPlacementTypeBytes() {
            return AbstractC8264us.m35000j(this.placementType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getSessionIdBytes() {
            return AbstractC8264us.m35000j(this.sessionId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public SDKMetricType getType() {
            SDKMetricType forNumber = SDKMetricType.forNumber(this.type_);
            return forNumber == null ? SDKMetricType.UNRECOGNIZED : forNumber;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getValue() {
            return this.value_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getVmVersion() {
            return this.vmVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public AbstractC8264us getVmVersionBytes() {
            return AbstractC8264us.m35000j(this.vmVersion_);
        }

        public static Builder newBuilder(SDKMetric sDKMetric) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(sDKMetric);
        }

        public static SDKMetric parseDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
            return (SDKMetric) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static SDKMetric parseFrom(ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer, w40);
        }

        public static SDKMetric parseFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
        }

        public static SDKMetric parseFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us, w40);
        }

        public static SDKMetric parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKMetric parseFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr, w40);
        }

        public static SDKMetric parseFrom(InputStream inputStream) throws IOException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKMetric parseFrom(InputStream inputStream, W40 w40) throws IOException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static SDKMetric parseFrom(AbstractC6466dz abstractC6466dz) throws IOException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz);
        }

        public static SDKMetric parseFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
            return (SDKMetric) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz, w40);
        }
    }

    public interface SDKMetricOrBuilder extends InterfaceC10220b01 {
        long getAdLoadType();

        String getAdSource();

        AbstractC8264us getAdSourceBytes();

        String getAdState();

        AbstractC8264us getAdStateBytes();

        String getAdapterAdFormat();

        AbstractC8264us getAdapterAdFormatBytes();

        long getAppState();

        String getConnectionType();

        AbstractC8264us getConnectionTypeBytes();

        String getConnectionTypeDetail();

        AbstractC8264us getConnectionTypeDetailBytes();

        String getCreativeId();

        AbstractC8264us getCreativeIdBytes();

        @Override // p000.InterfaceC10220b01
        /* synthetic */ ZZ0 getDefaultInstanceForType();

        String getEventId();

        AbstractC8264us getEventIdBytes();

        String getExperiments();

        AbstractC8264us getExperimentsBytes();

        boolean getIsAdPodding();

        boolean getIsAdoEnabled();

        long getIsHbPlacement();

        boolean getIsLowDataModeEnabled();

        boolean getIsPartialDownloadEnabled();

        boolean getIsWebViewPrewarmEnabled();

        String getMake();

        AbstractC8264us getMakeBytes();

        String getMediationName();

        AbstractC8264us getMediationNameBytes();

        String getMeta();

        AbstractC8264us getMetaBytes();

        String getModel();

        AbstractC8264us getModelBytes();

        String getOs();

        AbstractC8264us getOsBytes();

        String getOsVersion();

        AbstractC8264us getOsVersionBytes();

        String getPlacementReferenceId();

        AbstractC8264us getPlacementReferenceIdBytes();

        String getPlacementType();

        AbstractC8264us getPlacementTypeBytes();

        String getSessionId();

        AbstractC8264us getSessionIdBytes();

        SDKMetric.SDKMetricType getType();

        int getTypeValue();

        long getValue();

        String getVmVersion();

        AbstractC8264us getVmVersionBytes();

        /* synthetic */ boolean isInitialized();
    }

    private Sdk() {
    }

    public static void registerAllExtensions(W40 w40) {
    }
}

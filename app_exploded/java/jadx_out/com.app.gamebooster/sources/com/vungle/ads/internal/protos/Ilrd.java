package com.vungle.ads.internal.protos;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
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
import p000.InterfaceC10220b01;
import p000.InterfaceC11844ky0;
import p000.InterfaceC9865Wl1;
import p000.W40;
import p000.ZZ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Ilrd {

    /* renamed from: com.vungle.ads.internal.protos.Ilrd$1 */
    public static /* synthetic */ class C62421 {

        /* renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        public static final /* synthetic */ int[] f42483xa1df5c61;

        static {
            int[] iArr = new int[EnumC9690Tf0.values().length];
            f42483xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42483xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42483xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42483xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f42483xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f42483xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f42483xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class IlrdBatch extends AbstractC3086e implements IlrdBatchOrBuilder {
        public static final int APP_SET_ID_FIELD_NUMBER = 5;
        public static final int APP_SET_ID_SCOPE_FIELD_NUMBER = 6;
        private static final IlrdBatch DEFAULT_INSTANCE;
        public static final int EVENTS_FIELD_NUMBER = 1;
        public static final int GAID_FIELD_NUMBER = 4;
        public static final int IFA_FIELD_NUMBER = 3;
        public static final int OS_FIELD_NUMBER = 2;
        private static volatile InterfaceC9865Wl1 PARSER;
        private long appSetIdScope_;
        private InterfaceC11844ky0 events_ = AbstractC3086e.emptyProtobufList();
        private String os_ = "";
        private String ifa_ = "";
        private String gaid_ = "";
        private String appSetId_ = "";

        public static final class Builder extends AbstractC9042Hf0 implements IlrdBatchOrBuilder {
            public /* synthetic */ Builder(C62421 c62421) {
                this();
            }

            public Builder addAllEvents(Iterable<? extends IlrdEvent> iterable) {
                copyOnWrite();
                ((IlrdBatch) this.instance).addAllEvents(iterable);
                return this;
            }

            public Builder addEvents(IlrdEvent ilrdEvent) {
                copyOnWrite();
                ((IlrdBatch) this.instance).addEvents(ilrdEvent);
                return this;
            }

            public Builder clearAppSetId() {
                copyOnWrite();
                ((IlrdBatch) this.instance).clearAppSetId();
                return this;
            }

            public Builder clearAppSetIdScope() {
                copyOnWrite();
                ((IlrdBatch) this.instance).clearAppSetIdScope();
                return this;
            }

            public Builder clearEvents() {
                copyOnWrite();
                ((IlrdBatch) this.instance).clearEvents();
                return this;
            }

            public Builder clearGaid() {
                copyOnWrite();
                ((IlrdBatch) this.instance).clearGaid();
                return this;
            }

            public Builder clearIfa() {
                copyOnWrite();
                ((IlrdBatch) this.instance).clearIfa();
                return this;
            }

            public Builder clearOs() {
                copyOnWrite();
                ((IlrdBatch) this.instance).clearOs();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public String getAppSetId() {
                return ((IlrdBatch) this.instance).getAppSetId();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public AbstractC8264us getAppSetIdBytes() {
                return ((IlrdBatch) this.instance).getAppSetIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public long getAppSetIdScope() {
                return ((IlrdBatch) this.instance).getAppSetIdScope();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public IlrdEvent getEvents(int i) {
                return ((IlrdBatch) this.instance).getEvents(i);
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public int getEventsCount() {
                return ((IlrdBatch) this.instance).getEventsCount();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public List<IlrdEvent> getEventsList() {
                return Collections.unmodifiableList(((IlrdBatch) this.instance).getEventsList());
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public String getGaid() {
                return ((IlrdBatch) this.instance).getGaid();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public AbstractC8264us getGaidBytes() {
                return ((IlrdBatch) this.instance).getGaidBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public String getIfa() {
                return ((IlrdBatch) this.instance).getIfa();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public AbstractC8264us getIfaBytes() {
                return ((IlrdBatch) this.instance).getIfaBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public String getOs() {
                return ((IlrdBatch) this.instance).getOs();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
            public AbstractC8264us getOsBytes() {
                return ((IlrdBatch) this.instance).getOsBytes();
            }

            public Builder removeEvents(int i) {
                copyOnWrite();
                ((IlrdBatch) this.instance).removeEvents(i);
                return this;
            }

            public Builder setAppSetId(String str) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setAppSetId(str);
                return this;
            }

            public Builder setAppSetIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setAppSetIdBytes(abstractC8264us);
                return this;
            }

            public Builder setAppSetIdScope(long j) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setAppSetIdScope(j);
                return this;
            }

            public Builder setEvents(int i, IlrdEvent ilrdEvent) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setEvents(i, ilrdEvent);
                return this;
            }

            public Builder setGaid(String str) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setGaid(str);
                return this;
            }

            public Builder setGaidBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setGaidBytes(abstractC8264us);
                return this;
            }

            public Builder setIfa(String str) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setIfa(str);
                return this;
            }

            public Builder setIfaBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setIfaBytes(abstractC8264us);
                return this;
            }

            public Builder setOs(String str) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setOs(str);
                return this;
            }

            public Builder setOsBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setOsBytes(abstractC8264us);
                return this;
            }

            private Builder() {
                super(IlrdBatch.DEFAULT_INSTANCE);
            }

            public Builder addEvents(int i, IlrdEvent ilrdEvent) {
                copyOnWrite();
                ((IlrdBatch) this.instance).addEvents(i, ilrdEvent);
                return this;
            }

            public Builder setEvents(int i, IlrdEvent.Builder builder) {
                copyOnWrite();
                ((IlrdBatch) this.instance).setEvents(i, (IlrdEvent) builder.build());
                return this;
            }

            public Builder addEvents(IlrdEvent.Builder builder) {
                copyOnWrite();
                ((IlrdBatch) this.instance).addEvents((IlrdEvent) builder.build());
                return this;
            }

            public Builder addEvents(int i, IlrdEvent.Builder builder) {
                copyOnWrite();
                ((IlrdBatch) this.instance).addEvents(i, (IlrdEvent) builder.build());
                return this;
            }
        }

        static {
            IlrdBatch ilrdBatch = new IlrdBatch();
            DEFAULT_INSTANCE = ilrdBatch;
            AbstractC3086e.registerDefaultInstance(IlrdBatch.class, ilrdBatch);
        }

        private IlrdBatch() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllEvents(Iterable<? extends IlrdEvent> iterable) {
            ensureEventsIsMutable();
            AbstractC0265E1.addAll((Iterable) iterable, (List) this.events_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEvents(IlrdEvent ilrdEvent) {
            ilrdEvent.getClass();
            ensureEventsIsMutable();
            this.events_.add(ilrdEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppSetId() {
            this.appSetId_ = getDefaultInstance().getAppSetId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppSetIdScope() {
            this.appSetIdScope_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEvents() {
            this.events_ = AbstractC3086e.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGaid() {
            this.gaid_ = getDefaultInstance().getGaid();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIfa() {
            this.ifa_ = getDefaultInstance().getIfa();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOs() {
            this.os_ = getDefaultInstance().getOs();
        }

        private void ensureEventsIsMutable() {
            InterfaceC11844ky0 interfaceC11844ky0 = this.events_;
            if (((AbstractC0937O1) interfaceC11844ky0).f10598a) {
                return;
            }
            this.events_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }

        public static IlrdBatch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static IlrdBatch parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (IlrdBatch) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static IlrdBatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC9865Wl1 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeEvents(int i) {
            ensureEventsIsMutable();
            this.events_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppSetId(String str) {
            str.getClass();
            this.appSetId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppSetIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.appSetId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppSetIdScope(long j) {
            this.appSetIdScope_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEvents(int i, IlrdEvent ilrdEvent) {
            ilrdEvent.getClass();
            ensureEventsIsMutable();
            this.events_.set(i, ilrdEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGaid(String str) {
            str.getClass();
            this.gaid_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGaidBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.gaid_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIfa(String str) {
            str.getClass();
            this.ifa_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIfaBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.ifa_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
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

        @Override // com.google.protobuf.AbstractC3086e
        public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
            InterfaceC9865Wl1 interfaceC9865Wl1;
            C62421 c62421 = null;
            switch (enumC9690Tf0.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u0002", new Object[]{"events_", IlrdEvent.class, "os_", "ifa_", "gaid_", "appSetId_", "appSetIdScope_"});
                case 3:
                    return new IlrdBatch();
                case 4:
                    return new Builder(c62421);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                    if (interfaceC9865Wl12 != null) {
                        return interfaceC9865Wl12;
                    }
                    synchronized (IlrdBatch.class) {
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

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public String getAppSetId() {
            return this.appSetId_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public AbstractC8264us getAppSetIdBytes() {
            return AbstractC8264us.m35000j(this.appSetId_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public long getAppSetIdScope() {
            return this.appSetIdScope_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public IlrdEvent getEvents(int i) {
            return (IlrdEvent) this.events_.get(i);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public int getEventsCount() {
            return this.events_.size();
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public List<IlrdEvent> getEventsList() {
            return this.events_;
        }

        public IlrdEventOrBuilder getEventsOrBuilder(int i) {
            return (IlrdEventOrBuilder) this.events_.get(i);
        }

        public List<? extends IlrdEventOrBuilder> getEventsOrBuilderList() {
            return this.events_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public String getGaid() {
            return this.gaid_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public AbstractC8264us getGaidBytes() {
            return AbstractC8264us.m35000j(this.gaid_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public String getIfa() {
            return this.ifa_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public AbstractC8264us getIfaBytes() {
            return AbstractC8264us.m35000j(this.ifa_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public String getOs() {
            return this.os_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdBatchOrBuilder
        public AbstractC8264us getOsBytes() {
            return AbstractC8264us.m35000j(this.os_);
        }

        public static Builder newBuilder(IlrdBatch ilrdBatch) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(ilrdBatch);
        }

        public static IlrdBatch parseDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
            return (IlrdBatch) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static IlrdBatch parseFrom(ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer, w40);
        }

        public static IlrdBatch parseFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addEvents(int i, IlrdEvent ilrdEvent) {
            ilrdEvent.getClass();
            ensureEventsIsMutable();
            this.events_.add(i, ilrdEvent);
        }

        public static IlrdBatch parseFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us, w40);
        }

        public static IlrdBatch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static IlrdBatch parseFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr, w40);
        }

        public static IlrdBatch parseFrom(InputStream inputStream) throws IOException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static IlrdBatch parseFrom(InputStream inputStream, W40 w40) throws IOException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static IlrdBatch parseFrom(AbstractC6466dz abstractC6466dz) throws IOException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz);
        }

        public static IlrdBatch parseFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
            return (IlrdBatch) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz, w40);
        }
    }

    public interface IlrdBatchOrBuilder extends InterfaceC10220b01 {
        String getAppSetId();

        AbstractC8264us getAppSetIdBytes();

        long getAppSetIdScope();

        @Override // p000.InterfaceC10220b01
        /* synthetic */ ZZ0 getDefaultInstanceForType();

        IlrdEvent getEvents(int i);

        int getEventsCount();

        List<IlrdEvent> getEventsList();

        String getGaid();

        AbstractC8264us getGaidBytes();

        String getIfa();

        AbstractC8264us getIfaBytes();

        String getOs();

        AbstractC8264us getOsBytes();

        /* synthetic */ boolean isInitialized();
    }

    public static final class IlrdEvent extends AbstractC3086e implements IlrdEventOrBuilder {
        private static final IlrdEvent DEFAULT_INSTANCE;
        public static final int EVENT_UUID_FIELD_NUMBER = 1;
        public static final int LIFETIME_REVENUE_FIELD_NUMBER = 16;
        public static final int NETWORK_CREATIVE_ID_FIELD_NUMBER = 11;
        public static final int NETWORK_FIELD_NUMBER = 9;
        public static final int NETWORK_INSTANCE_NAME_FIELD_NUMBER = 12;
        public static final int NETWORK_PLACEMENT_FIELD_NUMBER = 10;
        private static volatile InterfaceC9865Wl1 PARSER = null;
        public static final int REVENUE_EVENT_FIELD_NUMBER = 15;
        public static final int REVENUE_PRECISION_FIELD_NUMBER = 14;
        public static final int REVENUE_USD_FIELD_NUMBER = 13;
        public static final int SOURCE_AD_FORMAT_FIELD_NUMBER = 6;
        public static final int SOURCE_AD_UNIT_ID_FIELD_NUMBER = 5;
        public static final int SOURCE_EVENT_ID_FIELD_NUMBER = 4;
        public static final int SOURCE_EXTRA_JSON_FIELD_NUMBER = 7;
        public static final int SOURCE_FIELD_NUMBER = 3;
        public static final int SOURCE_SDK_VERSION_FIELD_NUMBER = 8;
        public static final int TS_MS_FIELD_NUMBER = 2;
        private double lifetimeRevenue_;
        private double revenueUsd_;
        private long tsMs_;
        private String eventUuid_ = "";
        private String source_ = "";
        private String sourceEventId_ = "";
        private String sourceAdUnitId_ = "";
        private String sourceAdFormat_ = "";
        private String sourceExtraJson_ = "";
        private String sourceSdkVersion_ = "";
        private String network_ = "";
        private String networkPlacement_ = "";
        private String networkCreativeId_ = "";
        private String networkInstanceName_ = "";
        private String revenuePrecision_ = "";
        private String revenueEvent_ = "";

        public static final class Builder extends AbstractC9042Hf0 implements IlrdEventOrBuilder {
            public /* synthetic */ Builder(C62421 c62421) {
                this();
            }

            public Builder clearEventUuid() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearEventUuid();
                return this;
            }

            public Builder clearLifetimeRevenue() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearLifetimeRevenue();
                return this;
            }

            public Builder clearNetwork() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearNetwork();
                return this;
            }

            public Builder clearNetworkCreativeId() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearNetworkCreativeId();
                return this;
            }

            public Builder clearNetworkInstanceName() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearNetworkInstanceName();
                return this;
            }

            public Builder clearNetworkPlacement() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearNetworkPlacement();
                return this;
            }

            public Builder clearRevenueEvent() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearRevenueEvent();
                return this;
            }

            public Builder clearRevenuePrecision() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearRevenuePrecision();
                return this;
            }

            public Builder clearRevenueUsd() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearRevenueUsd();
                return this;
            }

            public Builder clearSource() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearSource();
                return this;
            }

            public Builder clearSourceAdFormat() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearSourceAdFormat();
                return this;
            }

            public Builder clearSourceAdUnitId() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearSourceAdUnitId();
                return this;
            }

            public Builder clearSourceEventId() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearSourceEventId();
                return this;
            }

            public Builder clearSourceExtraJson() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearSourceExtraJson();
                return this;
            }

            public Builder clearSourceSdkVersion() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearSourceSdkVersion();
                return this;
            }

            public Builder clearTsMs() {
                copyOnWrite();
                ((IlrdEvent) this.instance).clearTsMs();
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getEventUuid() {
                return ((IlrdEvent) this.instance).getEventUuid();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getEventUuidBytes() {
                return ((IlrdEvent) this.instance).getEventUuidBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public double getLifetimeRevenue() {
                return ((IlrdEvent) this.instance).getLifetimeRevenue();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getNetwork() {
                return ((IlrdEvent) this.instance).getNetwork();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getNetworkBytes() {
                return ((IlrdEvent) this.instance).getNetworkBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getNetworkCreativeId() {
                return ((IlrdEvent) this.instance).getNetworkCreativeId();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getNetworkCreativeIdBytes() {
                return ((IlrdEvent) this.instance).getNetworkCreativeIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getNetworkInstanceName() {
                return ((IlrdEvent) this.instance).getNetworkInstanceName();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getNetworkInstanceNameBytes() {
                return ((IlrdEvent) this.instance).getNetworkInstanceNameBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getNetworkPlacement() {
                return ((IlrdEvent) this.instance).getNetworkPlacement();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getNetworkPlacementBytes() {
                return ((IlrdEvent) this.instance).getNetworkPlacementBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getRevenueEvent() {
                return ((IlrdEvent) this.instance).getRevenueEvent();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getRevenueEventBytes() {
                return ((IlrdEvent) this.instance).getRevenueEventBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getRevenuePrecision() {
                return ((IlrdEvent) this.instance).getRevenuePrecision();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getRevenuePrecisionBytes() {
                return ((IlrdEvent) this.instance).getRevenuePrecisionBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public double getRevenueUsd() {
                return ((IlrdEvent) this.instance).getRevenueUsd();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getSource() {
                return ((IlrdEvent) this.instance).getSource();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getSourceAdFormat() {
                return ((IlrdEvent) this.instance).getSourceAdFormat();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getSourceAdFormatBytes() {
                return ((IlrdEvent) this.instance).getSourceAdFormatBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getSourceAdUnitId() {
                return ((IlrdEvent) this.instance).getSourceAdUnitId();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getSourceAdUnitIdBytes() {
                return ((IlrdEvent) this.instance).getSourceAdUnitIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getSourceBytes() {
                return ((IlrdEvent) this.instance).getSourceBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getSourceEventId() {
                return ((IlrdEvent) this.instance).getSourceEventId();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getSourceEventIdBytes() {
                return ((IlrdEvent) this.instance).getSourceEventIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getSourceExtraJson() {
                return ((IlrdEvent) this.instance).getSourceExtraJson();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getSourceExtraJsonBytes() {
                return ((IlrdEvent) this.instance).getSourceExtraJsonBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public String getSourceSdkVersion() {
                return ((IlrdEvent) this.instance).getSourceSdkVersion();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public AbstractC8264us getSourceSdkVersionBytes() {
                return ((IlrdEvent) this.instance).getSourceSdkVersionBytes();
            }

            @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
            public long getTsMs() {
                return ((IlrdEvent) this.instance).getTsMs();
            }

            public Builder setEventUuid(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setEventUuid(str);
                return this;
            }

            public Builder setEventUuidBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setEventUuidBytes(abstractC8264us);
                return this;
            }

            public Builder setLifetimeRevenue(double d) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setLifetimeRevenue(d);
                return this;
            }

            public Builder setNetwork(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setNetwork(str);
                return this;
            }

            public Builder setNetworkBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setNetworkBytes(abstractC8264us);
                return this;
            }

            public Builder setNetworkCreativeId(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setNetworkCreativeId(str);
                return this;
            }

            public Builder setNetworkCreativeIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setNetworkCreativeIdBytes(abstractC8264us);
                return this;
            }

            public Builder setNetworkInstanceName(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setNetworkInstanceName(str);
                return this;
            }

            public Builder setNetworkInstanceNameBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setNetworkInstanceNameBytes(abstractC8264us);
                return this;
            }

            public Builder setNetworkPlacement(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setNetworkPlacement(str);
                return this;
            }

            public Builder setNetworkPlacementBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setNetworkPlacementBytes(abstractC8264us);
                return this;
            }

            public Builder setRevenueEvent(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setRevenueEvent(str);
                return this;
            }

            public Builder setRevenueEventBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setRevenueEventBytes(abstractC8264us);
                return this;
            }

            public Builder setRevenuePrecision(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setRevenuePrecision(str);
                return this;
            }

            public Builder setRevenuePrecisionBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setRevenuePrecisionBytes(abstractC8264us);
                return this;
            }

            public Builder setRevenueUsd(double d) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setRevenueUsd(d);
                return this;
            }

            public Builder setSource(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSource(str);
                return this;
            }

            public Builder setSourceAdFormat(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceAdFormat(str);
                return this;
            }

            public Builder setSourceAdFormatBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceAdFormatBytes(abstractC8264us);
                return this;
            }

            public Builder setSourceAdUnitId(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceAdUnitId(str);
                return this;
            }

            public Builder setSourceAdUnitIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceAdUnitIdBytes(abstractC8264us);
                return this;
            }

            public Builder setSourceBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceBytes(abstractC8264us);
                return this;
            }

            public Builder setSourceEventId(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceEventId(str);
                return this;
            }

            public Builder setSourceEventIdBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceEventIdBytes(abstractC8264us);
                return this;
            }

            public Builder setSourceExtraJson(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceExtraJson(str);
                return this;
            }

            public Builder setSourceExtraJsonBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceExtraJsonBytes(abstractC8264us);
                return this;
            }

            public Builder setSourceSdkVersion(String str) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceSdkVersion(str);
                return this;
            }

            public Builder setSourceSdkVersionBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setSourceSdkVersionBytes(abstractC8264us);
                return this;
            }

            public Builder setTsMs(long j) {
                copyOnWrite();
                ((IlrdEvent) this.instance).setTsMs(j);
                return this;
            }

            private Builder() {
                super(IlrdEvent.DEFAULT_INSTANCE);
            }
        }

        static {
            IlrdEvent ilrdEvent = new IlrdEvent();
            DEFAULT_INSTANCE = ilrdEvent;
            AbstractC3086e.registerDefaultInstance(IlrdEvent.class, ilrdEvent);
        }

        private IlrdEvent() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventUuid() {
            this.eventUuid_ = getDefaultInstance().getEventUuid();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLifetimeRevenue() {
            this.lifetimeRevenue_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNetwork() {
            this.network_ = getDefaultInstance().getNetwork();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNetworkCreativeId() {
            this.networkCreativeId_ = getDefaultInstance().getNetworkCreativeId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNetworkInstanceName() {
            this.networkInstanceName_ = getDefaultInstance().getNetworkInstanceName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNetworkPlacement() {
            this.networkPlacement_ = getDefaultInstance().getNetworkPlacement();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRevenueEvent() {
            this.revenueEvent_ = getDefaultInstance().getRevenueEvent();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRevenuePrecision() {
            this.revenuePrecision_ = getDefaultInstance().getRevenuePrecision();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRevenueUsd() {
            this.revenueUsd_ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSource() {
            this.source_ = getDefaultInstance().getSource();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSourceAdFormat() {
            this.sourceAdFormat_ = getDefaultInstance().getSourceAdFormat();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSourceAdUnitId() {
            this.sourceAdUnitId_ = getDefaultInstance().getSourceAdUnitId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSourceEventId() {
            this.sourceEventId_ = getDefaultInstance().getSourceEventId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSourceExtraJson() {
            this.sourceExtraJson_ = getDefaultInstance().getSourceExtraJson();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSourceSdkVersion() {
            this.sourceSdkVersion_ = getDefaultInstance().getSourceSdkVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTsMs() {
            this.tsMs_ = 0L;
        }

        public static IlrdEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static IlrdEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (IlrdEvent) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static IlrdEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC9865Wl1 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventUuid(String str) {
            str.getClass();
            this.eventUuid_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventUuidBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.eventUuid_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLifetimeRevenue(double d) {
            this.lifetimeRevenue_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetwork(String str) {
            str.getClass();
            this.network_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetworkBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.network_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetworkCreativeId(String str) {
            str.getClass();
            this.networkCreativeId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetworkCreativeIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.networkCreativeId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetworkInstanceName(String str) {
            str.getClass();
            this.networkInstanceName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetworkInstanceNameBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.networkInstanceName_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetworkPlacement(String str) {
            str.getClass();
            this.networkPlacement_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetworkPlacementBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.networkPlacement_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRevenueEvent(String str) {
            str.getClass();
            this.revenueEvent_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRevenueEventBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.revenueEvent_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRevenuePrecision(String str) {
            str.getClass();
            this.revenuePrecision_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRevenuePrecisionBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.revenuePrecision_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRevenueUsd(double d) {
            this.revenueUsd_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSource(String str) {
            str.getClass();
            this.source_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceAdFormat(String str) {
            str.getClass();
            this.sourceAdFormat_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceAdFormatBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.sourceAdFormat_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceAdUnitId(String str) {
            str.getClass();
            this.sourceAdUnitId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceAdUnitIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.sourceAdUnitId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.source_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceEventId(String str) {
            str.getClass();
            this.sourceEventId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceEventIdBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.sourceEventId_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceExtraJson(String str) {
            str.getClass();
            this.sourceExtraJson_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceExtraJsonBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.sourceExtraJson_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceSdkVersion(String str) {
            str.getClass();
            this.sourceSdkVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSourceSdkVersionBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.sourceSdkVersion_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTsMs(long j) {
            this.tsMs_ = j;
        }

        @Override // com.google.protobuf.AbstractC3086e
        public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
            InterfaceC9865Wl1 interfaceC9865Wl1;
            C62421 c62421 = null;
            switch (enumC9690Tf0.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0010\u0000\u0000\u0001\u0010\u0010\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\r\u0000\u000eȈ\u000fȈ\u0010\u0000", new Object[]{"eventUuid_", "tsMs_", "source_", "sourceEventId_", "sourceAdUnitId_", "sourceAdFormat_", "sourceExtraJson_", "sourceSdkVersion_", "network_", "networkPlacement_", "networkCreativeId_", "networkInstanceName_", "revenueUsd_", "revenuePrecision_", "revenueEvent_", "lifetimeRevenue_"});
                case 3:
                    return new IlrdEvent();
                case 4:
                    return new Builder(c62421);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                    if (interfaceC9865Wl12 != null) {
                        return interfaceC9865Wl12;
                    }
                    synchronized (IlrdEvent.class) {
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

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getEventUuid() {
            return this.eventUuid_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getEventUuidBytes() {
            return AbstractC8264us.m35000j(this.eventUuid_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public double getLifetimeRevenue() {
            return this.lifetimeRevenue_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getNetwork() {
            return this.network_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getNetworkBytes() {
            return AbstractC8264us.m35000j(this.network_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getNetworkCreativeId() {
            return this.networkCreativeId_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getNetworkCreativeIdBytes() {
            return AbstractC8264us.m35000j(this.networkCreativeId_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getNetworkInstanceName() {
            return this.networkInstanceName_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getNetworkInstanceNameBytes() {
            return AbstractC8264us.m35000j(this.networkInstanceName_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getNetworkPlacement() {
            return this.networkPlacement_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getNetworkPlacementBytes() {
            return AbstractC8264us.m35000j(this.networkPlacement_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getRevenueEvent() {
            return this.revenueEvent_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getRevenueEventBytes() {
            return AbstractC8264us.m35000j(this.revenueEvent_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getRevenuePrecision() {
            return this.revenuePrecision_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getRevenuePrecisionBytes() {
            return AbstractC8264us.m35000j(this.revenuePrecision_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public double getRevenueUsd() {
            return this.revenueUsd_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getSource() {
            return this.source_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getSourceAdFormat() {
            return this.sourceAdFormat_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getSourceAdFormatBytes() {
            return AbstractC8264us.m35000j(this.sourceAdFormat_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getSourceAdUnitId() {
            return this.sourceAdUnitId_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getSourceAdUnitIdBytes() {
            return AbstractC8264us.m35000j(this.sourceAdUnitId_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getSourceBytes() {
            return AbstractC8264us.m35000j(this.source_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getSourceEventId() {
            return this.sourceEventId_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getSourceEventIdBytes() {
            return AbstractC8264us.m35000j(this.sourceEventId_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getSourceExtraJson() {
            return this.sourceExtraJson_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getSourceExtraJsonBytes() {
            return AbstractC8264us.m35000j(this.sourceExtraJson_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public String getSourceSdkVersion() {
            return this.sourceSdkVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public AbstractC8264us getSourceSdkVersionBytes() {
            return AbstractC8264us.m35000j(this.sourceSdkVersion_);
        }

        @Override // com.vungle.ads.internal.protos.Ilrd.IlrdEventOrBuilder
        public long getTsMs() {
            return this.tsMs_;
        }

        public static Builder newBuilder(IlrdEvent ilrdEvent) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(ilrdEvent);
        }

        public static IlrdEvent parseDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
            return (IlrdEvent) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static IlrdEvent parseFrom(ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer, w40);
        }

        public static IlrdEvent parseFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
        }

        public static IlrdEvent parseFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us, w40);
        }

        public static IlrdEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static IlrdEvent parseFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr, w40);
        }

        public static IlrdEvent parseFrom(InputStream inputStream) throws IOException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static IlrdEvent parseFrom(InputStream inputStream, W40 w40) throws IOException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static IlrdEvent parseFrom(AbstractC6466dz abstractC6466dz) throws IOException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz);
        }

        public static IlrdEvent parseFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
            return (IlrdEvent) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz, w40);
        }
    }

    public interface IlrdEventOrBuilder extends InterfaceC10220b01 {
        @Override // p000.InterfaceC10220b01
        /* synthetic */ ZZ0 getDefaultInstanceForType();

        String getEventUuid();

        AbstractC8264us getEventUuidBytes();

        double getLifetimeRevenue();

        String getNetwork();

        AbstractC8264us getNetworkBytes();

        String getNetworkCreativeId();

        AbstractC8264us getNetworkCreativeIdBytes();

        String getNetworkInstanceName();

        AbstractC8264us getNetworkInstanceNameBytes();

        String getNetworkPlacement();

        AbstractC8264us getNetworkPlacementBytes();

        String getRevenueEvent();

        AbstractC8264us getRevenueEventBytes();

        String getRevenuePrecision();

        AbstractC8264us getRevenuePrecisionBytes();

        double getRevenueUsd();

        String getSource();

        String getSourceAdFormat();

        AbstractC8264us getSourceAdFormatBytes();

        String getSourceAdUnitId();

        AbstractC8264us getSourceAdUnitIdBytes();

        AbstractC8264us getSourceBytes();

        String getSourceEventId();

        AbstractC8264us getSourceEventIdBytes();

        String getSourceExtraJson();

        AbstractC8264us getSourceExtraJsonBytes();

        String getSourceSdkVersion();

        AbstractC8264us getSourceSdkVersionBytes();

        long getTsMs();

        /* synthetic */ boolean isInitialized();
    }

    private Ilrd() {
    }

    public static void registerAllExtensions(W40 w40) {
    }
}

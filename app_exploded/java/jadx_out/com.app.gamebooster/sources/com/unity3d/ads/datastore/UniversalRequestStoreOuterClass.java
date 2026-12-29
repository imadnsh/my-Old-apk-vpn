package com.unity3d.ads.datastore;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import p000.AbstractC6466dz;
import p000.AbstractC8264us;
import p000.AbstractC9042Hf0;
import p000.Au2;
import p000.C9258Lf0;
import p000.EnumC9690Tf0;
import p000.InterfaceC10220b01;
import p000.InterfaceC9865Wl1;
import p000.KV0;
import p000.QV0;
import p000.W40;
import p000.ZZ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UniversalRequestStoreOuterClass {

    /* renamed from: com.unity3d.ads.datastore.UniversalRequestStoreOuterClass$1 */
    public static /* synthetic */ class C57961 {

        /* renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f41374xa1df5c61;

        static {
            int[] iArr = new int[EnumC9690Tf0.values().length];
            f41374xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41374xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41374xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41374xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41374xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41374xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41374xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class UniversalRequestStore extends AbstractC3086e implements UniversalRequestStoreOrBuilder {
        private static final UniversalRequestStore DEFAULT_INSTANCE;
        private static volatile InterfaceC9865Wl1 PARSER = null;
        public static final int UNIVERSAL_REQUEST_MAP_FIELD_NUMBER = 1;
        private QV0 universalRequestMap_ = QV0.f12502b;

        public static final class Builder extends AbstractC9042Hf0 implements UniversalRequestStoreOrBuilder {
            public /* synthetic */ Builder(C57961 c57961) {
                this();
            }

            public Builder clearUniversalRequestMap() {
                copyOnWrite();
                ((UniversalRequestStore) this.instance).getMutableUniversalRequestMapMap().clear();
                return this;
            }

            @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
            public boolean containsUniversalRequestMap(String str) {
                str.getClass();
                return ((UniversalRequestStore) this.instance).getUniversalRequestMapMap().containsKey(str);
            }

            @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
            @Deprecated
            public Map<String, AbstractC8264us> getUniversalRequestMap() {
                return getUniversalRequestMapMap();
            }

            @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
            public int getUniversalRequestMapCount() {
                return ((UniversalRequestStore) this.instance).getUniversalRequestMapMap().size();
            }

            @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
            public Map<String, AbstractC8264us> getUniversalRequestMapMap() {
                return Collections.unmodifiableMap(((UniversalRequestStore) this.instance).getUniversalRequestMapMap());
            }

            @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
            public AbstractC8264us getUniversalRequestMapOrDefault(String str, AbstractC8264us abstractC8264us) {
                str.getClass();
                Map<String, AbstractC8264us> universalRequestMapMap = ((UniversalRequestStore) this.instance).getUniversalRequestMapMap();
                return universalRequestMapMap.containsKey(str) ? universalRequestMapMap.get(str) : abstractC8264us;
            }

            @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
            public AbstractC8264us getUniversalRequestMapOrThrow(String str) {
                str.getClass();
                Map<String, AbstractC8264us> universalRequestMapMap = ((UniversalRequestStore) this.instance).getUniversalRequestMapMap();
                if (universalRequestMapMap.containsKey(str)) {
                    return universalRequestMapMap.get(str);
                }
                throw new IllegalArgumentException();
            }

            public Builder putAllUniversalRequestMap(Map<String, AbstractC8264us> map) {
                copyOnWrite();
                ((UniversalRequestStore) this.instance).getMutableUniversalRequestMapMap().putAll(map);
                return this;
            }

            public Builder putUniversalRequestMap(String str, AbstractC8264us abstractC8264us) {
                str.getClass();
                abstractC8264us.getClass();
                copyOnWrite();
                ((UniversalRequestStore) this.instance).getMutableUniversalRequestMapMap().put(str, abstractC8264us);
                return this;
            }

            public Builder removeUniversalRequestMap(String str) {
                str.getClass();
                copyOnWrite();
                ((UniversalRequestStore) this.instance).getMutableUniversalRequestMapMap().remove(str);
                return this;
            }

            private Builder() {
                super(UniversalRequestStore.DEFAULT_INSTANCE);
            }
        }

        public static final class UniversalRequestMapDefaultEntryHolder {
            static final KV0 defaultEntry = new KV0(Au2.f652c, Au2.f655f, AbstractC8264us.f58684b);

            private UniversalRequestMapDefaultEntryHolder() {
            }
        }

        static {
            UniversalRequestStore universalRequestStore = new UniversalRequestStore();
            DEFAULT_INSTANCE = universalRequestStore;
            AbstractC3086e.registerDefaultInstance(UniversalRequestStore.class, universalRequestStore);
        }

        private UniversalRequestStore() {
        }

        public static UniversalRequestStore getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, AbstractC8264us> getMutableUniversalRequestMapMap() {
            return internalGetMutableUniversalRequestMap();
        }

        private QV0 internalGetMutableUniversalRequestMap() {
            QV0 qv0 = this.universalRequestMap_;
            if (!qv0.f12503a) {
                this.universalRequestMap_ = qv0.m6048c();
            }
            return this.universalRequestMap_;
        }

        private QV0 internalGetUniversalRequestMap() {
            return this.universalRequestMap_;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static UniversalRequestStore parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (UniversalRequestStore) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UniversalRequestStore parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC9865Wl1 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
        public boolean containsUniversalRequestMap(String str) {
            str.getClass();
            return internalGetUniversalRequestMap().containsKey(str);
        }

        @Override // com.google.protobuf.AbstractC3086e
        public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
            InterfaceC9865Wl1 interfaceC9865Wl1;
            C57961 c57961 = null;
            switch (enumC9690Tf0.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"universalRequestMap_", UniversalRequestMapDefaultEntryHolder.defaultEntry});
                case 3:
                    return new UniversalRequestStore();
                case 4:
                    return new Builder(c57961);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                    if (interfaceC9865Wl12 != null) {
                        return interfaceC9865Wl12;
                    }
                    synchronized (UniversalRequestStore.class) {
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

        @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
        @Deprecated
        public Map<String, AbstractC8264us> getUniversalRequestMap() {
            return getUniversalRequestMapMap();
        }

        @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
        public int getUniversalRequestMapCount() {
            return internalGetUniversalRequestMap().size();
        }

        @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
        public Map<String, AbstractC8264us> getUniversalRequestMapMap() {
            return Collections.unmodifiableMap(internalGetUniversalRequestMap());
        }

        @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
        public AbstractC8264us getUniversalRequestMapOrDefault(String str, AbstractC8264us abstractC8264us) {
            str.getClass();
            QV0 internalGetUniversalRequestMap = internalGetUniversalRequestMap();
            return internalGetUniversalRequestMap.containsKey(str) ? (AbstractC8264us) internalGetUniversalRequestMap.get(str) : abstractC8264us;
        }

        @Override // com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStoreOrBuilder
        public AbstractC8264us getUniversalRequestMapOrThrow(String str) {
            str.getClass();
            QV0 internalGetUniversalRequestMap = internalGetUniversalRequestMap();
            if (internalGetUniversalRequestMap.containsKey(str)) {
                return (AbstractC8264us) internalGetUniversalRequestMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        public static Builder newBuilder(UniversalRequestStore universalRequestStore) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(universalRequestStore);
        }

        public static UniversalRequestStore parseDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
            return (UniversalRequestStore) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static UniversalRequestStore parseFrom(ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer, w40);
        }

        public static UniversalRequestStore parseFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
        }

        public static UniversalRequestStore parseFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us, w40);
        }

        public static UniversalRequestStore parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static UniversalRequestStore parseFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr, w40);
        }

        public static UniversalRequestStore parseFrom(InputStream inputStream) throws IOException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UniversalRequestStore parseFrom(InputStream inputStream, W40 w40) throws IOException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static UniversalRequestStore parseFrom(AbstractC6466dz abstractC6466dz) throws IOException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz);
        }

        public static UniversalRequestStore parseFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
            return (UniversalRequestStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz, w40);
        }
    }

    public interface UniversalRequestStoreOrBuilder extends InterfaceC10220b01 {
        boolean containsUniversalRequestMap(String str);

        @Override // p000.InterfaceC10220b01
        /* synthetic */ ZZ0 getDefaultInstanceForType();

        @Deprecated
        Map<String, AbstractC8264us> getUniversalRequestMap();

        int getUniversalRequestMapCount();

        Map<String, AbstractC8264us> getUniversalRequestMapMap();

        AbstractC8264us getUniversalRequestMapOrDefault(String str, AbstractC8264us abstractC8264us);

        AbstractC8264us getUniversalRequestMapOrThrow(String str);

        /* synthetic */ boolean isInitialized();
    }

    private UniversalRequestStoreOuterClass() {
    }

    public static void registerAllExtensions(W40 w40) {
    }
}

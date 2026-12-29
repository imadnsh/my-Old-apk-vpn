package com.unity3d.ads.datastore;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p000.AbstractC6466dz;
import p000.AbstractC8264us;
import p000.AbstractC9042Hf0;
import p000.C9258Lf0;
import p000.EnumC9690Tf0;
import p000.InterfaceC10220b01;
import p000.InterfaceC9865Wl1;
import p000.W40;
import p000.ZZ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ByteStringStoreOuterClass {

    /* renamed from: com.unity3d.ads.datastore.ByteStringStoreOuterClass$1 */
    public static /* synthetic */ class C57951 {

        /* renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f41373xa1df5c61;

        static {
            int[] iArr = new int[EnumC9690Tf0.values().length];
            f41373xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41373xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41373xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41373xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41373xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41373xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41373xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class ByteStringStore extends AbstractC3086e implements ByteStringStoreOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final ByteStringStore DEFAULT_INSTANCE;
        private static volatile InterfaceC9865Wl1 PARSER;
        private AbstractC8264us data_ = AbstractC8264us.f58684b;

        public static final class Builder extends AbstractC9042Hf0 implements ByteStringStoreOrBuilder {
            public /* synthetic */ Builder(C57951 c57951) {
                this();
            }

            public Builder clearData() {
                copyOnWrite();
                ((ByteStringStore) this.instance).clearData();
                return this;
            }

            @Override // com.unity3d.ads.datastore.ByteStringStoreOuterClass.ByteStringStoreOrBuilder
            public AbstractC8264us getData() {
                return ((ByteStringStore) this.instance).getData();
            }

            public Builder setData(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((ByteStringStore) this.instance).setData(abstractC8264us);
                return this;
            }

            private Builder() {
                super(ByteStringStore.DEFAULT_INSTANCE);
            }
        }

        static {
            ByteStringStore byteStringStore = new ByteStringStore();
            DEFAULT_INSTANCE = byteStringStore;
            AbstractC3086e.registerDefaultInstance(ByteStringStore.class, byteStringStore);
        }

        private ByteStringStore() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        public static ByteStringStore getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static ByteStringStore parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ByteStringStore) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ByteStringStore parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC9865Wl1 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(AbstractC8264us abstractC8264us) {
            abstractC8264us.getClass();
            this.data_ = abstractC8264us;
        }

        @Override // com.google.protobuf.AbstractC3086e
        public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
            InterfaceC9865Wl1 interfaceC9865Wl1;
            C57951 c57951 = null;
            switch (enumC9690Tf0.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"data_"});
                case 3:
                    return new ByteStringStore();
                case 4:
                    return new Builder(c57951);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                    if (interfaceC9865Wl12 != null) {
                        return interfaceC9865Wl12;
                    }
                    synchronized (ByteStringStore.class) {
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

        @Override // com.unity3d.ads.datastore.ByteStringStoreOuterClass.ByteStringStoreOrBuilder
        public AbstractC8264us getData() {
            return this.data_;
        }

        public static Builder newBuilder(ByteStringStore byteStringStore) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(byteStringStore);
        }

        public static ByteStringStore parseDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
            return (ByteStringStore) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static ByteStringStore parseFrom(ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer, w40);
        }

        public static ByteStringStore parseFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
        }

        public static ByteStringStore parseFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us, w40);
        }

        public static ByteStringStore parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ByteStringStore parseFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr, w40);
        }

        public static ByteStringStore parseFrom(InputStream inputStream) throws IOException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ByteStringStore parseFrom(InputStream inputStream, W40 w40) throws IOException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static ByteStringStore parseFrom(AbstractC6466dz abstractC6466dz) throws IOException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz);
        }

        public static ByteStringStore parseFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
            return (ByteStringStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz, w40);
        }
    }

    public interface ByteStringStoreOrBuilder extends InterfaceC10220b01 {
        AbstractC8264us getData();

        @Override // p000.InterfaceC10220b01
        /* synthetic */ ZZ0 getDefaultInstanceForType();

        /* synthetic */ boolean isInitialized();
    }

    private ByteStringStoreOuterClass() {
    }

    public static void registerAllExtensions(W40 w40) {
    }
}

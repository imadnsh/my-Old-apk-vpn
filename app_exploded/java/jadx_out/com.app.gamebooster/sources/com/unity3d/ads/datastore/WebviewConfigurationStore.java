package com.unity3d.ads.datastore;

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
public final class WebviewConfigurationStore {

    /* renamed from: com.unity3d.ads.datastore.WebviewConfigurationStore$1 */
    public static /* synthetic */ class C57971 {

        /* renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f41375xa1df5c61;

        static {
            int[] iArr = new int[EnumC9690Tf0.values().length];
            f41375xa1df5c61 = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41375xa1df5c61[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41375xa1df5c61[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41375xa1df5c61[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41375xa1df5c61[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41375xa1df5c61[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41375xa1df5c61[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class WebViewConfigurationStore extends AbstractC3086e implements WebViewConfigurationStoreOrBuilder {
        public static final int ADDITIONAL_FILES_FIELD_NUMBER = 3;
        private static final WebViewConfigurationStore DEFAULT_INSTANCE;
        public static final int ENTRY_POINT_FIELD_NUMBER = 2;
        private static volatile InterfaceC9865Wl1 PARSER = null;
        public static final int TYPE_FIELD_NUMBER = 4;
        public static final int VERSION_FIELD_NUMBER = 1;
        private int version_;
        private String entryPoint_ = "";
        private InterfaceC11844ky0 additionalFiles_ = AbstractC3086e.emptyProtobufList();
        private String type_ = "";

        public static final class Builder extends AbstractC9042Hf0 implements WebViewConfigurationStoreOrBuilder {
            public /* synthetic */ Builder(C57971 c57971) {
                this();
            }

            public Builder addAdditionalFiles(String str) {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).addAdditionalFiles(str);
                return this;
            }

            public Builder addAdditionalFilesBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).addAdditionalFilesBytes(abstractC8264us);
                return this;
            }

            public Builder addAllAdditionalFiles(Iterable<String> iterable) {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).addAllAdditionalFiles(iterable);
                return this;
            }

            public Builder clearAdditionalFiles() {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).clearAdditionalFiles();
                return this;
            }

            public Builder clearEntryPoint() {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).clearEntryPoint();
                return this;
            }

            public Builder clearType() {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).clearType();
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).clearVersion();
                return this;
            }

            @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
            public String getAdditionalFiles(int i) {
                return ((WebViewConfigurationStore) this.instance).getAdditionalFiles(i);
            }

            @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
            public AbstractC8264us getAdditionalFilesBytes(int i) {
                return ((WebViewConfigurationStore) this.instance).getAdditionalFilesBytes(i);
            }

            @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
            public int getAdditionalFilesCount() {
                return ((WebViewConfigurationStore) this.instance).getAdditionalFilesCount();
            }

            @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
            public List<String> getAdditionalFilesList() {
                return Collections.unmodifiableList(((WebViewConfigurationStore) this.instance).getAdditionalFilesList());
            }

            @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
            public String getEntryPoint() {
                return ((WebViewConfigurationStore) this.instance).getEntryPoint();
            }

            @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
            public AbstractC8264us getEntryPointBytes() {
                return ((WebViewConfigurationStore) this.instance).getEntryPointBytes();
            }

            @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
            public String getType() {
                return ((WebViewConfigurationStore) this.instance).getType();
            }

            @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
            public AbstractC8264us getTypeBytes() {
                return ((WebViewConfigurationStore) this.instance).getTypeBytes();
            }

            @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
            public int getVersion() {
                return ((WebViewConfigurationStore) this.instance).getVersion();
            }

            public Builder setAdditionalFiles(int i, String str) {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).setAdditionalFiles(i, str);
                return this;
            }

            public Builder setEntryPoint(String str) {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).setEntryPoint(str);
                return this;
            }

            public Builder setEntryPointBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).setEntryPointBytes(abstractC8264us);
                return this;
            }

            public Builder setType(String str) {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).setType(str);
                return this;
            }

            public Builder setTypeBytes(AbstractC8264us abstractC8264us) {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).setTypeBytes(abstractC8264us);
                return this;
            }

            public Builder setVersion(int i) {
                copyOnWrite();
                ((WebViewConfigurationStore) this.instance).setVersion(i);
                return this;
            }

            private Builder() {
                super(WebViewConfigurationStore.DEFAULT_INSTANCE);
            }
        }

        static {
            WebViewConfigurationStore webViewConfigurationStore = new WebViewConfigurationStore();
            DEFAULT_INSTANCE = webViewConfigurationStore;
            AbstractC3086e.registerDefaultInstance(WebViewConfigurationStore.class, webViewConfigurationStore);
        }

        private WebViewConfigurationStore() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAdditionalFiles(String str) {
            str.getClass();
            ensureAdditionalFilesIsMutable();
            this.additionalFiles_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAdditionalFilesBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            ensureAdditionalFilesIsMutable();
            InterfaceC11844ky0 interfaceC11844ky0 = this.additionalFiles_;
            abstractC8264us.getClass();
            interfaceC11844ky0.add(abstractC8264us.m35002s(AbstractC12333ny0.f53668a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAdditionalFiles(Iterable<String> iterable) {
            ensureAdditionalFilesIsMutable();
            AbstractC0265E1.addAll((Iterable) iterable, (List) this.additionalFiles_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdditionalFiles() {
            this.additionalFiles_ = AbstractC3086e.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEntryPoint() {
            this.entryPoint_ = getDefaultInstance().getEntryPoint();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = getDefaultInstance().getType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = 0;
        }

        private void ensureAdditionalFilesIsMutable() {
            InterfaceC11844ky0 interfaceC11844ky0 = this.additionalFiles_;
            if (((AbstractC0937O1) interfaceC11844ky0).f10598a) {
                return;
            }
            this.additionalFiles_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }

        public static WebViewConfigurationStore getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static WebViewConfigurationStore parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (WebViewConfigurationStore) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WebViewConfigurationStore parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC9865Wl1 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdditionalFiles(int i, String str) {
            str.getClass();
            ensureAdditionalFilesIsMutable();
            this.additionalFiles_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntryPoint(String str) {
            str.getClass();
            this.entryPoint_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEntryPointBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.entryPoint_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(String str) {
            str.getClass();
            this.type_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeBytes(AbstractC8264us abstractC8264us) {
            AbstractC0265E1.checkByteStringIsUtf8(abstractC8264us);
            abstractC8264us.getClass();
            this.type_ = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(int i) {
            this.version_ = i;
        }

        @Override // com.google.protobuf.AbstractC3086e
        public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
            InterfaceC9865Wl1 interfaceC9865Wl1;
            C57971 c57971 = null;
            switch (enumC9690Tf0.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ț\u0004Ȉ", new Object[]{"version_", "entryPoint_", "additionalFiles_", "type_"});
                case 3:
                    return new WebViewConfigurationStore();
                case 4:
                    return new Builder(c57971);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                    if (interfaceC9865Wl12 != null) {
                        return interfaceC9865Wl12;
                    }
                    synchronized (WebViewConfigurationStore.class) {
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

        @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
        public String getAdditionalFiles(int i) {
            return (String) this.additionalFiles_.get(i);
        }

        @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
        public AbstractC8264us getAdditionalFilesBytes(int i) {
            return AbstractC8264us.m35000j((String) this.additionalFiles_.get(i));
        }

        @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
        public int getAdditionalFilesCount() {
            return this.additionalFiles_.size();
        }

        @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
        public List<String> getAdditionalFilesList() {
            return this.additionalFiles_;
        }

        @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
        public String getEntryPoint() {
            return this.entryPoint_;
        }

        @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
        public AbstractC8264us getEntryPointBytes() {
            return AbstractC8264us.m35000j(this.entryPoint_);
        }

        @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
        public String getType() {
            return this.type_;
        }

        @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
        public AbstractC8264us getTypeBytes() {
            return AbstractC8264us.m35000j(this.type_);
        }

        @Override // com.unity3d.ads.datastore.WebviewConfigurationStore.WebViewConfigurationStoreOrBuilder
        public int getVersion() {
            return this.version_;
        }

        public static Builder newBuilder(WebViewConfigurationStore webViewConfigurationStore) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(webViewConfigurationStore);
        }

        public static WebViewConfigurationStore parseDelimitedFrom(InputStream inputStream, W40 w40) throws IOException {
            return (WebViewConfigurationStore) AbstractC3086e.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static WebViewConfigurationStore parseFrom(ByteBuffer byteBuffer, W40 w40) throws InvalidProtocolBufferException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, byteBuffer, w40);
        }

        public static WebViewConfigurationStore parseFrom(AbstractC8264us abstractC8264us) throws InvalidProtocolBufferException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
        }

        public static WebViewConfigurationStore parseFrom(AbstractC8264us abstractC8264us, W40 w40) throws InvalidProtocolBufferException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us, w40);
        }

        public static WebViewConfigurationStore parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WebViewConfigurationStore parseFrom(byte[] bArr, W40 w40) throws InvalidProtocolBufferException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr, w40);
        }

        public static WebViewConfigurationStore parseFrom(InputStream inputStream) throws IOException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WebViewConfigurationStore parseFrom(InputStream inputStream, W40 w40) throws IOException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, inputStream, w40);
        }

        public static WebViewConfigurationStore parseFrom(AbstractC6466dz abstractC6466dz) throws IOException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz);
        }

        public static WebViewConfigurationStore parseFrom(AbstractC6466dz abstractC6466dz, W40 w40) throws IOException {
            return (WebViewConfigurationStore) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC6466dz, w40);
        }
    }

    public interface WebViewConfigurationStoreOrBuilder extends InterfaceC10220b01 {
        String getAdditionalFiles(int i);

        AbstractC8264us getAdditionalFilesBytes(int i);

        int getAdditionalFilesCount();

        List<String> getAdditionalFilesList();

        @Override // p000.InterfaceC10220b01
        /* synthetic */ ZZ0 getDefaultInstanceForType();

        String getEntryPoint();

        AbstractC8264us getEntryPointBytes();

        String getType();

        AbstractC8264us getTypeBytes();

        int getVersion();

        /* synthetic */ boolean isInitialized();
    }

    private WebviewConfigurationStore() {
    }

    public static void registerAllExtensions(W40 w40) {
    }
}

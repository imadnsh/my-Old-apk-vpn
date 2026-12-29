package com.unity3d.ads.core.data.repository;

import android.content.Context;
import com.ironsource.C5087k6;
import com.unity3d.ads.core.data.datasource.CacheDataSource;
import com.unity3d.ads.core.data.model.CacheError;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.data.repository.AndroidCacheRepository;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetAssetFileName;
import com.unity3d.ads.core.domain.GetCacheDirectory;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.unity3d.services.core.properties.ApplicationContextProviderKt;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import kotlin.Lazy;
import kotlin.Metadata;
import org.json.JSONArray;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC1676ZI;
import p000.C0952OG;
import p000.C12859r91;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J^\u0010'\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2*\u0010%\u001a&\b\u0001\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010 H\u0096@¢\u0006\u0004\b'\u0010(J(\u0010,\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0096@¢\u0006\u0004\b,\u0010-J \u0010.\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b.\u0010/J\u0018\u00101\u001a\u00020&2\u0006\u00100\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020*2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\u00020*2\u0006\u00100\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b7\u00102J\u0015\u00108\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020#H\u0096@¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020!H\u0096@¢\u0006\u0004\b<\u0010;Jj\u0010?\u001a\u00020&2\u0006\u0010>\u001a\u00020=2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2,\b\u0002\u0010%\u001a&\b\u0001\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010 H\u0082@¢\u0006\u0004\b?\u0010@J \u0010A\u001a\u00020&2\u0006\u0010>\u001a\u00020=2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\bA\u0010BJh\u0010D\u001a\u00020&2\u0006\u0010>\u001a\u00020=2\u0006\u0010C\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2,\b\u0002\u0010%\u001a&\b\u0001\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010 H\u0082@¢\u0006\u0004\bD\u0010EJ\u0019\u0010G\u001a\u0004\u0018\u00010=2\u0006\u0010F\u001a\u00020\u0019H\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010MR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010MR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010NR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010OR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010PR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010QR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010RR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010SR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010TR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001d\u0010\\\u001a\u0004\u0018\u00010=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001d\u0010_\u001a\u0004\u0018\u00010=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010Y\u001a\u0004\b^\u0010[¨\u0006`"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;", "Lcom/unity3d/ads/core/data/repository/CacheRepository;", "LKG;", "ioDispatcher", "Lcom/unity3d/ads/core/domain/GetCacheDirectory;", "getCacheDirectory", "Lcom/unity3d/ads/core/data/datasource/CacheDataSource;", "localCacheDataSource", "remoteCacheDataSource", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/services/core/network/domain/CleanupDirectory;", "cleanupDirectory", "Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue;", "downloadPriorityQueue", "Lcom/unity3d/ads/core/domain/CreateFile;", "createFile", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/GetAssetFileName;", "getAssetFileName", "<init>", "(LKG;Lcom/unity3d/ads/core/domain/GetCacheDirectory;Lcom/unity3d/ads/core/data/datasource/CacheDataSource;Lcom/unity3d/ads/core/data/datasource/CacheDataSource;Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/services/core/network/domain/CleanupDirectory;Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue;Lcom/unity3d/ads/core/domain/CreateFile;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/GetAssetFileName;)V", "", "url", "Lorg/json/JSONArray;", "headers", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "intervalMs", "Lkotlin/Function3;", "", "LyF;", "LTi2;", "", "onProgress", "Lcom/unity3d/ads/core/data/model/CacheResult;", "getFile", "(Ljava/lang/String;Lorg/json/JSONArray;IILHe0;LyF;)Ljava/lang/Object;", "type", "", "forceRemote", "getWebviewFile", "(Ljava/lang/String;Ljava/lang/String;ZLyF;)Ljava/lang/Object;", "getWebviewFileFromDisk", "(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;", C5087k6.c.f35393b, "retrieveFile", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/model/CachedFile;", "cachedFile", "removeFile", "(Lcom/unity3d/ads/core/data/model/CachedFile;)Z", "doesFileExist", "getFilename", "(Ljava/lang/String;)Ljava/lang/String;", "clearCache", "(LyF;)Ljava/lang/Object;", "getCacheSize", "Ljava/io/File;", "cacheDirectory", "getFileInternal", "(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONArray;IILHe0;LyF;)Ljava/lang/Object;", "getFileFromRemote", "(Ljava/io/File;Ljava/lang/String;LyF;)Ljava/lang/Object;", "filename", "getRemoteFile", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;IILHe0;LyF;)Ljava/lang/Object;", "dirName", "initCacheDir", "(Ljava/lang/String;)Ljava/io/File;", "Lcom/unity3d/ads/core/data/model/CacheResult$Failure;", "cacheDirectoryNull", "()Lcom/unity3d/ads/core/data/model/CacheResult$Failure;", "Lcom/unity3d/ads/core/domain/GetCacheDirectory;", "Lcom/unity3d/ads/core/data/datasource/CacheDataSource;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/services/core/network/domain/CleanupDirectory;", "Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue;", "Lcom/unity3d/ads/core/domain/CreateFile;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/GetAssetFileName;", "LSG;", "scope", "LSG;", "cacheDir$delegate", "Lkotlin/Lazy;", "getCacheDir", "()Ljava/io/File;", "cacheDir", "webviewCacheDir$delegate", "getWebviewCacheDir", "webviewCacheDir", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidCacheRepository implements CacheRepository {

    /* renamed from: cacheDir$delegate, reason: from kotlin metadata */
    private final Lazy cacheDir;
    private final CleanupDirectory cleanupDirectory;
    private final ApplicationContextProvider contextProvider;
    private final CreateFile createFile;
    private final DownloadPriorityQueue downloadPriorityQueue;
    private final GetAssetFileName getAssetFileName;
    private final GetCacheDirectory getCacheDirectory;
    private final CacheDataSource localCacheDataSource;
    private final CacheDataSource remoteCacheDataSource;
    private final InterfaceC1218SG scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    /* renamed from: webviewCacheDir$delegate, reason: from kotlin metadata */
    private final Lazy webviewCacheDir;

    public AndroidCacheRepository(AbstractC0685KG abstractC0685KG, GetCacheDirectory getCacheDirectory, CacheDataSource cacheDataSource, CacheDataSource cacheDataSource2, ApplicationContextProvider applicationContextProvider, SessionRepository sessionRepository, CleanupDirectory cleanupDirectory, DownloadPriorityQueue downloadPriorityQueue, CreateFile createFile, SendDiagnosticEvent sendDiagnosticEvent, GetAssetFileName getAssetFileName) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "ioDispatcher");
        AbstractC10379bz0.m10865q(getCacheDirectory, "getCacheDirectory");
        AbstractC10379bz0.m10865q(cacheDataSource, "localCacheDataSource");
        AbstractC10379bz0.m10865q(cacheDataSource2, "remoteCacheDataSource");
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(cleanupDirectory, "cleanupDirectory");
        AbstractC10379bz0.m10865q(downloadPriorityQueue, "downloadPriorityQueue");
        AbstractC10379bz0.m10865q(createFile, "createFile");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(getAssetFileName, "getAssetFileName");
        this.getCacheDirectory = getCacheDirectory;
        this.localCacheDataSource = cacheDataSource;
        this.remoteCacheDataSource = cacheDataSource2;
        this.contextProvider = applicationContextProvider;
        this.sessionRepository = sessionRepository;
        this.cleanupDirectory = cleanupDirectory;
        this.downloadPriorityQueue = downloadPriorityQueue;
        this.createFile = createFile;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getAssetFileName = getAssetFileName;
        this.scope = AbstractC1676ZI.m8913M(AbstractC1676ZI.m8913M(AbstractC1676ZI.m8923b(abstractC0685KG), new C0952OG("CacheRepository")), C12859r91.f55981a);
        final int i = 0;
        this.cacheDir = ApplicationContextProviderKt.lazyOnceContextSet(applicationContextProvider, new InterfaceC13254te0(this) { // from class: c8

            /* renamed from: b */
            public final /* synthetic */ AndroidCacheRepository f22275b;

            {
                this.f22275b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                File cacheDir_delegate$lambda$0;
                File webviewCacheDir_delegate$lambda$1;
                switch (i) {
                    case 0:
                        cacheDir_delegate$lambda$0 = AndroidCacheRepository.cacheDir_delegate$lambda$0(this.f22275b);
                        return cacheDir_delegate$lambda$0;
                    default:
                        webviewCacheDir_delegate$lambda$1 = AndroidCacheRepository.webviewCacheDir_delegate$lambda$1(this.f22275b);
                        return webviewCacheDir_delegate$lambda$1;
                }
            }
        });
        final int i2 = 1;
        this.webviewCacheDir = ApplicationContextProviderKt.lazyOnceContextSet(applicationContextProvider, new InterfaceC13254te0(this) { // from class: c8

            /* renamed from: b */
            public final /* synthetic */ AndroidCacheRepository f22275b;

            {
                this.f22275b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                File cacheDir_delegate$lambda$0;
                File webviewCacheDir_delegate$lambda$1;
                switch (i2) {
                    case 0:
                        cacheDir_delegate$lambda$0 = AndroidCacheRepository.cacheDir_delegate$lambda$0(this.f22275b);
                        return cacheDir_delegate$lambda$0;
                    default:
                        webviewCacheDir_delegate$lambda$1 = AndroidCacheRepository.webviewCacheDir_delegate$lambda$1(this.f22275b);
                        return webviewCacheDir_delegate$lambda$1;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File cacheDir_delegate$lambda$0(AndroidCacheRepository androidCacheRepository) {
        return androidCacheRepository.initCacheDir(UnityAdsConstants.DefaultUrls.CACHE_DIR_NAME);
    }

    private final CacheResult.Failure cacheDirectoryNull() {
        return new CacheResult.Failure(CacheError.CACHE_DIRECTORY_NULL, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getCacheDir() {
        return (File) this.cacheDir.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileFromRemote(File file, String str, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(this.scope.getCoroutineContext(), new AndroidCacheRepository$getFileFromRemote$2(this, str, file, null), interfaceC8489yF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileInternal(File file, String str, JSONArray jSONArray, int i, int i2, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(this.scope.getCoroutineContext(), new AndroidCacheRepository$getFileInternal$2(this, str, file, i, i2, interfaceC9040He0, null), interfaceC8489yF);
    }

    public static /* synthetic */ Object getFileInternal$default(AndroidCacheRepository androidCacheRepository, File file, String str, JSONArray jSONArray, int i, int i2, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            interfaceC9040He0 = null;
        }
        return androidCacheRepository.getFileInternal(file, str, jSONArray, i, i4, interfaceC9040He0, interfaceC8489yF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|8|(1:(1:11)(2:20|21))(3:22|23|(1:25))|12|13|(1:18)(2:15|16)))|32|6|7|8|(0)(0)|12|13|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x002b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
    
        r0 = p000.AbstractC13426uh0.m34972o(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getRemoteFile(java.io.File r11, java.lang.String r12, java.lang.String r13, int r14, int r15, p000.InterfaceC9040He0 r16, p000.InterfaceC8489yF r17) {
        /*
            r10 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.unity3d.ads.core.data.repository.AndroidCacheRepository$getRemoteFile$1
            if (r1 == 0) goto L16
            r1 = r0
            com.unity3d.ads.core.data.repository.AndroidCacheRepository$getRemoteFile$1 r1 = (com.unity3d.ads.core.data.repository.AndroidCacheRepository$getRemoteFile$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r9 = r1
            goto L1c
        L16:
            com.unity3d.ads.core.data.repository.AndroidCacheRepository$getRemoteFile$1 r1 = new com.unity3d.ads.core.data.repository.AndroidCacheRepository$getRemoteFile$1
            r1.<init>(r10, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r9.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r9.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            p000.AbstractC13426uh0.m34954S(r0)     // Catch: java.lang.Throwable -> L2b java.util.concurrent.CancellationException -> L2e
            goto L58
        L2b:
            r0 = move-exception
            r11 = r0
            goto L54
        L2e:
            r0 = move-exception
            r11 = r0
            goto L69
        L31:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L39:
            p000.AbstractC13426uh0.m34954S(r0)
            com.unity3d.ads.core.data.datasource.CacheDataSource r2 = access$getRemoteCacheDataSource$p(r10)     // Catch: java.lang.Throwable -> L2b java.util.concurrent.CancellationException -> L2e
            java.lang.Integer r6 = new java.lang.Integer     // Catch: java.lang.Throwable -> L2b java.util.concurrent.CancellationException -> L2e
            r6.<init>(r14)     // Catch: java.lang.Throwable -> L2b java.util.concurrent.CancellationException -> L2e
            r9.label = r3     // Catch: java.lang.Throwable -> L2b java.util.concurrent.CancellationException -> L2e
            r3 = r11
            r4 = r12
            r5 = r13
            r7 = r15
            r8 = r16
            java.lang.Object r0 = r2.getFile(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L2b java.util.concurrent.CancellationException -> L2e
            if (r0 != r1) goto L58
            return r1
        L54:
            iI1 r0 = p000.AbstractC13426uh0.m34972o(r11)
        L58:
            java.lang.Throwable r11 = p000.C11574jI1.m31478a(r0)
            if (r11 != 0) goto L5f
            goto L68
        L5f:
            com.unity3d.ads.core.data.model.CacheResult$Failure r0 = new com.unity3d.ads.core.data.model.CacheResult$Failure
            com.unity3d.ads.core.data.model.CacheError r12 = com.unity3d.ads.core.data.model.CacheError.NETWORK_ERROR
            com.unity3d.ads.core.data.model.CacheSource r13 = com.unity3d.ads.core.data.model.CacheSource.REMOTE
            r0.<init>(r12, r13, r11)
        L68:
            return r0
        L69:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidCacheRepository.getRemoteFile(java.io.File, java.lang.String, java.lang.String, int, int, He0, yF):java.lang.Object");
    }

    public static /* synthetic */ Object getRemoteFile$default(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, int i, int i2, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            interfaceC9040He0 = null;
        }
        return androidCacheRepository.getRemoteFile(file, str, str2, i, i4, interfaceC9040He0, interfaceC8489yF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getWebviewCacheDir() {
        return (File) this.webviewCacheDir.getValue();
    }

    private final File initCacheDir(String dirName) {
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        File filesDir = this.sessionRepository.getFeatureFlags().m28700E() ? applicationContext.getFilesDir() : applicationContext.getCacheDir();
        GetCacheDirectory getCacheDirectory = this.getCacheDirectory;
        AbstractC10379bz0.m10862n(filesDir);
        File invoke = getCacheDirectory.invoke(filesDir, dirName);
        invoke.mkdirs();
        return invoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File webviewCacheDir_delegate$lambda$1(AndroidCacheRepository androidCacheRepository) {
        return androidCacheRepository.initCacheDir(UnityAdsConstants.DefaultUrls.CACHE_WEBVIEW_DIR_NAME);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object clearCache(InterfaceC8489yF interfaceC8489yF) {
        Object m34711c0 = AbstractC13263th0.m34711c0(this.scope.getCoroutineContext(), new AndroidCacheRepository$clearCache$2(this, null), interfaceC8489yF);
        return m34711c0 == EnumC1281TG.f14601a ? m34711c0 : Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doesFileExist(java.lang.String r5, p000.InterfaceC8489yF r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.unity3d.ads.core.data.repository.AndroidCacheRepository$doesFileExist$1
            if (r0 == 0) goto L13
            r0 = r6
            com.unity3d.ads.core.data.repository.AndroidCacheRepository$doesFileExist$1 r0 = (com.unity3d.ads.core.data.repository.AndroidCacheRepository$doesFileExist$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.repository.AndroidCacheRepository$doesFileExist$1 r0 = new com.unity3d.ads.core.data.repository.AndroidCacheRepository$doesFileExist$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r6)
            goto L3b
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r6)
            r0.label = r3
            java.lang.Object r6 = r4.retrieveFile(r5, r0)
            if (r6 != r1) goto L3b
            return r1
        L3b:
            boolean r5 = r6 instanceof com.unity3d.ads.core.data.model.CacheResult.Success
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidCacheRepository.doesFileExist(java.lang.String, yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getCacheSize(InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(this.scope.getCoroutineContext(), new AndroidCacheRepository$getCacheSize$2(this, null), interfaceC8489yF);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getFile(String str, JSONArray jSONArray, int i, int i2, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
        File cacheDir = getCacheDir();
        return cacheDir == null ? cacheDirectoryNull() : getFileInternal(cacheDir, str, jSONArray, i, i2, interfaceC9040He0, interfaceC8489yF);
    }

    public final String getFilename(String url) {
        AbstractC10379bz0.m10865q(url, "url");
        return this.getAssetFileName.invoke(url);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getWebviewFile(String str, String str2, boolean z, InterfaceC8489yF interfaceC8489yF) {
        File webviewCacheDir = getWebviewCacheDir();
        if (webviewCacheDir == null) {
            return cacheDirectoryNull();
        }
        File invoke = this.createFile.invoke(webviewCacheDir, str2);
        invoke.mkdirs();
        return z ? getFileFromRemote(invoke, str, interfaceC8489yF) : getFileInternal$default(this, invoke, str, null, 0, 0, null, interfaceC8489yF, 48, null);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getWebviewFileFromDisk(String str, String str2, InterfaceC8489yF interfaceC8489yF) {
        File webviewCacheDir = getWebviewCacheDir();
        if (webviewCacheDir == null) {
            return cacheDirectoryNull();
        }
        return CacheDataSource.DefaultImpls.getFile$default(this.localCacheDataSource, this.createFile.invoke(webviewCacheDir, str2), getFilename(str), str, new Integer(0), 0, null, interfaceC8489yF, 48, null);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public boolean removeFile(CachedFile cachedFile) {
        AbstractC10379bz0.m10865q(cachedFile, "cachedFile");
        File file = cachedFile.getFile();
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            file = null;
        }
        if (file != null) {
            return file.delete();
        }
        return false;
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object retrieveFile(String str, InterfaceC8489yF interfaceC8489yF) {
        File cacheDir = getCacheDir();
        return cacheDir == null ? cacheDirectoryNull() : CacheDataSource.DefaultImpls.getFile$default(this.localCacheDataSource, cacheDir, str, null, null, 0, null, interfaceC8489yF, 60, null);
    }
}

package p000;

import android.content.Context;
import android.content.Intent;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.FileDataSource$FileDataSourceException;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidContentTypeException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.UdpDataSource$UdpDataSourceException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$WriteException;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import com.applovin.impl.AbstractActivityC2583g0;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2692n2;
import com.applovin.impl.C2832v2;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter;
import com.applovin.mediation.adapters.GoogleMediationAdapter;
import com.applovin.mediation.adapters.UnityAdsMediationAdapter;
import com.applovin.reactnative.AppLovinMAXModuleImpl;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.facebook.react.bridge.Promise;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.EnhancedIntentService;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.swmansion.reanimated.ReanimatedModule;
import com.unity3d.ads.IUnityAdsTokenListener;
import expo.modules.kotlin.jni.JNIFunctionBody;
import io.sentry.C6819J0;
import io.sentry.C6827L0;
import io.sentry.C7161d3;
import io.sentry.InterfaceC6795D0;
import io.sentry.InterfaceC6804F1;
import io.sentry.InterfaceC7168f0;
import io.sentry.InterfaceC7317r0;
import io.sentry.android.core.ActivityLifecycleIntegration;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: zg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8585zg implements AppLovinSdk.SdkInitializationListener, Continuation, ListenerSet.IterationFinishedEvent, ListenerSet.Event, InterfaceC13009s50, InterfaceC7606lQ, OnCompleteListener, OnUserEarnedRewardListener, InterfaceC8396wt, JNIFunctionBody, InterfaceC10988fk1, Bh2, InterfaceC14025yK1, InterfaceC11049g42, IUnityAdsTokenListener, InterfaceC13171t42, InterfaceC9418Oe0, AbstractViewOnClickListenerC2841w2.a, InterfaceC6795D0, InterfaceC6804F1 {

    /* renamed from: a */
    public final /* synthetic */ int f61925a;

    /* renamed from: b */
    public final /* synthetic */ Object f61926b;

    /* renamed from: c */
    public final /* synthetic */ Object f61927c;

    public /* synthetic */ C8585zg(int i, Object obj, Object obj2) {
        this.f61925a = i;
        this.f61926b = obj;
        this.f61927c = obj2;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
    /* renamed from: a */
    public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
        ((AbstractActivityC2583g0) this.f61926b).m12310a((List) this.f61927c, c2692n2, c2832v2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9 A[Catch: all -> 0x013f, TryCatch #0 {all -> 0x013f, blocks: (B:33:0x00b3, B:35:0x00b9, B:37:0x00c9, B:39:0x00d5), top: B:32:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    @Override // p000.InterfaceC14025yK1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8585zg.apply(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf A[Catch: all -> 0x00c9, TryCatch #7 {all -> 0x00c9, blocks: (B:27:0x00a7, B:28:0x00d7, B:29:0x00d9, B:39:0x00ee, B:54:0x00b8, B:56:0x00bf, B:59:0x00c8, B:58:0x00c2, B:51:0x00cc, B:31:0x00da, B:32:0x00e1), top: B:26:0x00a7, outer: #2, inners: #9, #11, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c2 A[Catch: all -> 0x00c9, TryCatch #7 {all -> 0x00c9, blocks: (B:27:0x00a7, B:28:0x00d7, B:29:0x00d9, B:39:0x00ee, B:54:0x00b8, B:56:0x00bf, B:59:0x00c8, B:58:0x00c2, B:51:0x00cc, B:31:0x00da, B:32:0x00e1), top: B:26:0x00a7, outer: #2, inners: #9, #11, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0135  */
    @Override // p000.InterfaceC8396wt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object attachCompleter(p000.C8265ut r13) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8585zg.attachCompleter(ut):java.lang.Object");
    }

    @Override // p000.InterfaceC10988fk1
    /* renamed from: c */
    public void mo5151c(boolean z) {
        ReactHostImpl reactHostImpl = (ReactHostImpl) this.f61926b;
        C13340u62 c13340u62 = (C13340u62) this.f61927c;
        AtomicInteger atomicInteger = ReactHostImpl.f26802A;
        reactHostImpl.m16225h("isMetroRunning()", "Async result = " + z);
        c13340u62.m34852e(Boolean.valueOf(z));
    }

    @Override // p000.Bh2
    /* renamed from: d */
    public void mo717d(N61 n61) {
        ((ReanimatedModule) this.f61926b).lambda$willDispatchViewUpdates$5((ArrayList) this.f61927c, n61);
    }

    @Override // p000.InterfaceC13009s50
    /* renamed from: e */
    public InterfaceC12354o50[] mo3197e() {
        C6626gP c6626gP = (C6626gP) this.f61926b;
        Format format = (Format) this.f61927c;
        return new InterfaceC12354o50[]{c6626gP.f45576c.m6378c(format) ? new T22(c6626gP.f45576c.m6376a(format), format) : new C6561fP(format)};
    }

    @Override // p000.InterfaceC13171t42
    public Object execute() {
        switch (this.f61925a) {
            case 23:
                C14250zk2 c14250zk2 = (C14250zk2) this.f61926b;
                Iterable iterable = (Iterable) this.f61927c;
                AK1 ak1 = (AK1) c14250zk2.f62001c;
                ak1.getClass();
                if (iterable.iterator().hasNext()) {
                    ak1.m150c().compileStatement("DELETE FROM events WHERE _id in " + AK1.m147A(iterable)).execute();
                    break;
                }
                break;
            default:
                C14250zk2 c14250zk22 = (C14250zk2) this.f61926b;
                for (Map.Entry entry : ((HashMap) this.f61927c).entrySet()) {
                    ((AK1) c14250zk22.f62007i).m153i(((Integer) entry.getValue()).intValue(), VR0.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // io.sentry.InterfaceC6804F1
    /* renamed from: f */
    public void mo8131f(InterfaceC7317r0 interfaceC7317r0) {
        int i = this.f61925a;
        Object obj = this.f61927c;
        Object obj2 = this.f61926b;
        switch (i) {
            case 28:
                C7161d3 c7161d3 = (C7161d3) obj2;
                InterfaceC7168f0 interfaceC7168f0 = (InterfaceC7168f0) obj;
                c7161d3.getClass();
                if (interfaceC7317r0 == c7161d3) {
                    interfaceC7168f0.mo30458E();
                    break;
                }
                break;
            default:
                InterfaceC7317r0 interfaceC7317r02 = (InterfaceC7317r0) obj2;
                InterfaceC7168f0 interfaceC7168f02 = (InterfaceC7168f0) obj;
                int i2 = ActivityLifecycleIntegration.f47641v;
                if (interfaceC7317r0 == interfaceC7317r02) {
                    interfaceC7168f02.mo30458E();
                    break;
                }
                break;
        }
    }

    @Override // io.sentry.InterfaceC6795D0
    /* renamed from: g */
    public Object mo30427g() {
        C6819J0 c6819j0 = (C6819J0) this.f61926b;
        C6827L0 c6827l0 = (C6827L0) this.f61927c;
        c6819j0.getClass();
        double nextDouble = c6827l0.nextDouble();
        int i = (int) nextDouble;
        return ((double) i) == nextDouble ? Integer.valueOf(i) : Double.valueOf(nextDouble);
    }

    @Override // expo.modules.kotlin.jni.JNIFunctionBody
    public Object invoke(Object[] objArr) {
        C13789wt1 c13789wt1 = (C13789wt1) this.f61926b;
        C6709hg c6709hg = (C6709hg) this.f61927c;
        AbstractC10379bz0.m10865q(objArr, "args");
        C12845r42 c12845r42 = c13789wt1.f60007b;
        return Y81.m8445p(2, c12845r42.f55933h.invoke(AbstractC6707he.m30079b(c12845r42, objArr, c6709hg)));
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((EnhancedIntentService) this.f61926b).lambda$onStartCommand$1((Intent) this.f61927c, task);
    }

    @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
    public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
        ((AppLovinMAXModuleImpl) this.f61926b).lambda$initialize$0((Promise) this.f61927c, appLovinSdkConfiguration);
    }

    @Override // com.unity3d.ads.IUnityAdsTokenListener
    public void onUnityAdsTokenReady(String str) {
        ((UnityAdsMediationAdapter) this.f61926b).lambda$collectSignal$0((MaxSignalCollectionListener) this.f61927c, str);
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
        switch (this.f61925a) {
            case 11:
                ((GoogleAdManagerMediationAdapter) this.f61926b).lambda$showRewardedAd$0((String) this.f61927c, rewardItem);
                break;
            default:
                ((GoogleMediationAdapter) this.f61926b).lambda$showRewardedAd$1((String) this.f61927c, rewardItem);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Task lambda$fetchIfCacheExpiredAndNotThrottled$3;
        Task lambda$fetchNowWithTypeAndAttemptNumber$1;
        Task lambda$beginRealtimeHttpStream$1;
        switch (this.f61925a) {
            case 2:
                lambda$fetchIfCacheExpiredAndNotThrottled$3 = ((ConfigFetchHandler) this.f61926b).lambda$fetchIfCacheExpiredAndNotThrottled$3((Date) this.f61927c, task);
                return lambda$fetchIfCacheExpiredAndNotThrottled$3;
            case 3:
                lambda$fetchNowWithTypeAndAttemptNumber$1 = ((ConfigFetchHandler) this.f61926b).lambda$fetchNowWithTypeAndAttemptNumber$1((HashMap) this.f61927c, task);
                return lambda$fetchNowWithTypeAndAttemptNumber$1;
            default:
                lambda$beginRealtimeHttpStream$1 = ((ConfigRealtimeHttpClient) this.f61926b).lambda$beginRealtimeHttpStream$1((Task) this.f61927c, task);
                return lambda$beginRealtimeHttpStream$1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0080  */
    @Override // p000.InterfaceC7606lQ
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.C11081gG1 mo10649a(int r17, androidx.media3.common.TrackGroup r18, int[] r19) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8585zg.mo10649a(int, androidx.media3.common.TrackGroup, int[]):gG1");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        C8189ti c8189ti;
        int i8;
        int i9;
        PlaybackErrorEvent.Builder timeSinceCreatedMillis;
        PlaybackErrorEvent.Builder errorCode;
        PlaybackErrorEvent.Builder subErrorCode;
        PlaybackErrorEvent.Builder exception;
        PlaybackErrorEvent build;
        int i10;
        int i11;
        C0473H9 c0473h9;
        int i12;
        int i13;
        boolean z2;
        int i14;
        boolean z3;
        C11768kY0 c11768kY0;
        PlaybackStateEvent.Builder state;
        PlaybackStateEvent.Builder timeSinceCreatedMillis2;
        PlaybackStateEvent build2;
        NetworkEvent.Builder networkType;
        NetworkEvent.Builder timeSinceCreatedMillis3;
        NetworkEvent build3;
        Format format;
        int i15;
        int i16;
        DrmInitData drmInitData;
        int i17;
        C1483WM c1483wm = (C1483WM) this.f61926b;
        Player player = (Player) this.f61927c;
        InterfaceC0943O7 interfaceC0943O7 = (InterfaceC0943O7) obj;
        SparseArray sparseArray = c1483wm.f16871e;
        SparseArray sparseArray2 = new SparseArray(flagSet.size());
        for (int i18 = 0; i18 < flagSet.size(); i18++) {
            int i19 = flagSet.get(i18);
            sparseArray2.append(i19, (C0877N7) Assertions.checkNotNull((C0877N7) sparseArray.get(i19)));
        }
        C11768kY0 c11768kY02 = (C11768kY0) interfaceC0943O7;
        c11768kY02.getClass();
        if (flagSet.size() == 0) {
            return;
        }
        int i20 = 0;
        while (true) {
            boolean z4 = true;
            if (i20 >= flagSet.size()) {
                break;
            }
            int i21 = flagSet.get(i20);
            C0877N7 c0877n7 = (C0877N7) Assertions.checkNotNull((C0877N7) sparseArray2.get(i21));
            if (i21 == 0) {
                C8099sP c8099sP = c11768kY02.f50951b;
                synchronized (c8099sP) {
                    try {
                        Assertions.checkNotNull(c8099sP.f56973d);
                        Timeline timeline = c8099sP.f56974e;
                        c8099sP.f56974e = c0877n7.f9912b;
                        Iterator it = c8099sP.f56972c.values().iterator();
                        while (it.hasNext()) {
                            C8022rP c8022rP = (C8022rP) it.next();
                            if (c8022rP.m33811b(timeline, c8099sP.f56974e) && !c8022rP.m33810a(c0877n7)) {
                            }
                            it.remove();
                            if (c8022rP.f56115e) {
                                if (c8022rP.f56111a.equals(c8099sP.f56975f)) {
                                    c8099sP.m34224a(c8022rP);
                                }
                                c8099sP.f56973d.m32007d(c0877n7, c8022rP.f56111a);
                            }
                        }
                        c8099sP.m34227d(c0877n7);
                    } finally {
                    }
                }
            } else if (i21 == 11) {
                C8099sP c8099sP2 = c11768kY02.f50951b;
                int i22 = c11768kY02.f50960k;
                synchronized (c8099sP2) {
                    try {
                        Assertions.checkNotNull(c8099sP2.f56973d);
                        if (i22 != 0) {
                            z4 = false;
                        }
                        Iterator it2 = c8099sP2.f56972c.values().iterator();
                        while (it2.hasNext()) {
                            C8022rP c8022rP2 = (C8022rP) it2.next();
                            if (c8022rP2.m33810a(c0877n7)) {
                                it2.remove();
                                if (c8022rP2.f56115e) {
                                    boolean equals = c8022rP2.f56111a.equals(c8099sP2.f56975f);
                                    if (z4 && equals) {
                                        boolean z5 = c8022rP2.f56116f;
                                    }
                                    if (equals) {
                                        c8099sP2.m34224a(c8022rP2);
                                    }
                                    c8099sP2.f56973d.m32007d(c0877n7, c8022rP2.f56111a);
                                }
                            }
                        }
                        c8099sP2.m34227d(c0877n7);
                    } finally {
                    }
                }
            } else {
                c11768kY02.f50951b.m34228e(c0877n7);
            }
            i20++;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (flagSet.contains(0)) {
            C0877N7 c0877n72 = (C0877N7) Assertions.checkNotNull((C0877N7) sparseArray2.get(0));
            if (c11768kY02.f50959j != null) {
                c11768kY02.m32006c(c0877n72.f9912b, c0877n72.f9914d);
            }
        }
        if (flagSet.contains(2) && c11768kY02.f50959j != null) {
            C11663js0 listIterator = player.getCurrentTracks().getGroups().listIterator(0);
            loop4: while (true) {
                if (!listIterator.hasNext()) {
                    drmInitData = null;
                    break;
                }
                Tracks.Group group = (Tracks.Group) listIterator.next();
                for (int i23 = 0; i23 < group.length; i23++) {
                    if (group.isTrackSelected(i23) && (drmInitData = group.getTrackFormat(i23).drmInitData) != null) {
                        break loop4;
                    }
                }
            }
            if (drmInitData != null) {
                PlaybackMetrics.Builder m30327i = AbstractC11442iY0.m30327i(Util.castNonNull(c11768kY02.f50959j));
                int i24 = 0;
                while (true) {
                    if (i24 >= drmInitData.schemeDataCount) {
                        i17 = 1;
                        break;
                    }
                    UUID uuid = drmInitData.get(i24).uuid;
                    if (uuid.equals(C1848C.WIDEVINE_UUID)) {
                        i17 = 3;
                        break;
                    } else if (uuid.equals(C1848C.PLAYREADY_UUID)) {
                        i17 = 2;
                        break;
                    } else {
                        if (uuid.equals(C1848C.CLEARKEY_UUID)) {
                            i17 = 6;
                            break;
                        }
                        i24++;
                    }
                }
                m30327i.setDrmType(i17);
            }
        }
        if (flagSet.contains(1011)) {
            c11768kY02.f50975z++;
        }
        PlaybackException playbackException = c11768kY02.f50963n;
        if (playbackException == null) {
            i10 = 1;
            i4 = 4;
            i7 = 13;
            i2 = 8;
            i3 = 7;
            i5 = 9;
            i6 = 6;
        } else {
            Context context = c11768kY02.f50950a;
            boolean z6 = c11768kY02.f50971v == 4;
            if (playbackException.errorCode == 1001) {
                c8189ti = new C8189ti(20, 0);
            } else {
                if (playbackException instanceof ExoPlaybackException) {
                    ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
                    z = exoPlaybackException.f21189a == 1;
                    i = exoPlaybackException.f21193e;
                } else {
                    i = 0;
                    z = false;
                }
                Throwable th = (Throwable) Assertions.checkNotNull(playbackException.getCause());
                if (th instanceof IOException) {
                    if (th instanceof HttpDataSource$InvalidResponseCodeException) {
                        c8189ti = new C8189ti(5, ((HttpDataSource$InvalidResponseCodeException) th).f21181d);
                    } else {
                        if (!(th instanceof HttpDataSource$InvalidContentTypeException) && !(th instanceof ParserException)) {
                            boolean z7 = th instanceof HttpDataSource$HttpDataSourceException;
                            if (!z7 && !(th instanceof UdpDataSource$UdpDataSourceException)) {
                                if (playbackException.errorCode == 1002) {
                                    c8189ti = new C8189ti(21, 0);
                                } else if (th instanceof DrmSession$DrmSessionException) {
                                    Throwable th2 = (Throwable) Assertions.checkNotNull(th.getCause());
                                    int i25 = Util.SDK_INT;
                                    if (i25 >= 21 && (th2 instanceof MediaDrm.MediaDrmStateException)) {
                                        int errorCodeFromPlatformDiagnosticsInfo = Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
                                        switch (Util.getErrorCodeForMediaDrmErrorCode(errorCodeFromPlatformDiagnosticsInfo)) {
                                            case PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED /* 6002 */:
                                                i9 = 24;
                                                break;
                                            case PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR /* 6003 */:
                                                i9 = 28;
                                                break;
                                            case PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED /* 6004 */:
                                                i9 = 25;
                                                break;
                                            case PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION /* 6005 */:
                                                i9 = 26;
                                                break;
                                            default:
                                                i9 = 27;
                                                break;
                                        }
                                        c8189ti = new C8189ti(i9, errorCodeFromPlatformDiagnosticsInfo);
                                    } else if (i25 >= 23 && (th2 instanceof MediaDrmResetException)) {
                                        c8189ti = new C8189ti(27, 0);
                                    } else if (th2 instanceof NotProvisionedException) {
                                        c8189ti = new C8189ti(24, 0);
                                    } else if (th2 instanceof DeniedByServerException) {
                                        c8189ti = new C8189ti(29, 0);
                                    } else if (th2 instanceof UnsupportedDrmException) {
                                        c8189ti = new C8189ti(23, 0);
                                    } else if (th2 instanceof DefaultDrmSessionManager$MissingSchemeDataException) {
                                        c8189ti = new C8189ti(28, 0);
                                    } else {
                                        c8189ti = new C8189ti(30, 0);
                                    }
                                } else if ((th instanceof FileDataSource$FileDataSourceException) && (th.getCause() instanceof FileNotFoundException)) {
                                    Throwable cause = ((Throwable) Assertions.checkNotNull(th.getCause())).getCause();
                                    if (Util.SDK_INT >= 21 && (cause instanceof ErrnoException) && ((ErrnoException) cause).errno == OsConstants.EACCES) {
                                        c8189ti = new C8189ti(32, 0);
                                    } else {
                                        c8189ti = new C8189ti(31, 0);
                                    }
                                } else {
                                    i8 = 9;
                                    c8189ti = new C8189ti(9, 0);
                                }
                            } else {
                                i8 = 9;
                                if (NetworkTypeObserver.getInstance(context).getNetworkType() == 1) {
                                    c8189ti = new C8189ti(3, 0);
                                } else {
                                    Throwable cause2 = th.getCause();
                                    if (cause2 instanceof UnknownHostException) {
                                        c8189ti = new C8189ti(6, 0);
                                        i5 = 9;
                                        i6 = 6;
                                        i7 = 13;
                                        i2 = 8;
                                        i3 = 7;
                                    } else if (cause2 instanceof SocketTimeoutException) {
                                        c8189ti = new C8189ti(7, 0);
                                        i5 = 9;
                                        i3 = 7;
                                        i6 = 6;
                                        i7 = 13;
                                        i2 = 8;
                                    } else if (z7 && ((HttpDataSource$HttpDataSourceException) th).f21180c == 1) {
                                        c8189ti = new C8189ti(4, 0);
                                        i5 = 9;
                                        i4 = 4;
                                        i3 = 7;
                                        i6 = 6;
                                        i7 = 13;
                                        i2 = 8;
                                        PlaybackSession playbackSession = c11768kY02.f50952c;
                                        timeSinceCreatedMillis = AbstractC11605jY0.m31597f().setTimeSinceCreatedMillis(elapsedRealtime - c11768kY02.f50953d);
                                        errorCode = timeSinceCreatedMillis.setErrorCode(c8189ti.f57946a);
                                        subErrorCode = errorCode.setSubErrorCode(c8189ti.f57947b);
                                        exception = subErrorCode.setException(playbackException);
                                        build = exception.build();
                                        playbackSession.reportPlaybackErrorEvent(build);
                                        i10 = 1;
                                        c11768kY02.f50949A = true;
                                        c11768kY02.f50963n = null;
                                    } else {
                                        c8189ti = new C8189ti(8, 0);
                                        i5 = 9;
                                        i4 = 4;
                                        i3 = 7;
                                        i6 = 6;
                                        i2 = 8;
                                    }
                                    i4 = 4;
                                    PlaybackSession playbackSession2 = c11768kY02.f50952c;
                                    timeSinceCreatedMillis = AbstractC11605jY0.m31597f().setTimeSinceCreatedMillis(elapsedRealtime - c11768kY02.f50953d);
                                    errorCode = timeSinceCreatedMillis.setErrorCode(c8189ti.f57946a);
                                    subErrorCode = errorCode.setSubErrorCode(c8189ti.f57947b);
                                    exception = subErrorCode.setException(playbackException);
                                    build = exception.build();
                                    playbackSession2.reportPlaybackErrorEvent(build);
                                    i10 = 1;
                                    c11768kY02.f50949A = true;
                                    c11768kY02.f50963n = null;
                                }
                            }
                            i5 = i8;
                            i7 = 13;
                            i2 = 8;
                            i3 = 7;
                            i4 = 4;
                            i6 = 6;
                            PlaybackSession playbackSession22 = c11768kY02.f50952c;
                            timeSinceCreatedMillis = AbstractC11605jY0.m31597f().setTimeSinceCreatedMillis(elapsedRealtime - c11768kY02.f50953d);
                            errorCode = timeSinceCreatedMillis.setErrorCode(c8189ti.f57946a);
                            subErrorCode = errorCode.setSubErrorCode(c8189ti.f57947b);
                            exception = subErrorCode.setException(playbackException);
                            build = exception.build();
                            playbackSession22.reportPlaybackErrorEvent(build);
                            i10 = 1;
                            c11768kY02.f50949A = true;
                            c11768kY02.f50963n = null;
                        } else {
                            i2 = 8;
                            c8189ti = new C8189ti(z6 ? 10 : 11, 0);
                            i5 = 9;
                            i4 = 4;
                            i3 = 7;
                            i6 = 6;
                        }
                        i7 = 13;
                        PlaybackSession playbackSession222 = c11768kY02.f50952c;
                        timeSinceCreatedMillis = AbstractC11605jY0.m31597f().setTimeSinceCreatedMillis(elapsedRealtime - c11768kY02.f50953d);
                        errorCode = timeSinceCreatedMillis.setErrorCode(c8189ti.f57946a);
                        subErrorCode = errorCode.setSubErrorCode(c8189ti.f57947b);
                        exception = subErrorCode.setException(playbackException);
                        build = exception.build();
                        playbackSession222.reportPlaybackErrorEvent(build);
                        i10 = 1;
                        c11768kY02.f50949A = true;
                        c11768kY02.f50963n = null;
                    }
                } else {
                    int i26 = 24;
                    i2 = 8;
                    i3 = 7;
                    i4 = 4;
                    i5 = 9;
                    i6 = 6;
                    if (z && (i == 0 || i == 1)) {
                        c8189ti = new C8189ti(35, 0);
                    } else if (z && i == 3) {
                        c8189ti = new C8189ti(15, 0);
                    } else if (z && i == 2) {
                        c8189ti = new C8189ti(23, 0);
                    } else {
                        if (th instanceof MediaCodecRenderer$DecoderInitializationException) {
                            i7 = 13;
                            c8189ti = new C8189ti(13, Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaCodecRenderer$DecoderInitializationException) th).f21243d));
                        } else {
                            i7 = 13;
                            if (th instanceof MediaCodecDecoderException) {
                                c8189ti = new C8189ti(14, ((MediaCodecDecoderException) th).f21239a);
                            } else if (th instanceof OutOfMemoryError) {
                                c8189ti = new C8189ti(14, 0);
                            } else if (th instanceof AudioSink$InitializationException) {
                                c8189ti = new C8189ti(17, ((AudioSink$InitializationException) th).f21200a);
                            } else if (th instanceof AudioSink$WriteException) {
                                c8189ti = new C8189ti(18, ((AudioSink$WriteException) th).f21202a);
                            } else if (th instanceof MediaCodec.CryptoException) {
                                int errorCode2 = ((MediaCodec.CryptoException) th).getErrorCode();
                                switch (Util.getErrorCodeForMediaDrmErrorCode(errorCode2)) {
                                    case PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED /* 6002 */:
                                        break;
                                    case PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR /* 6003 */:
                                        i26 = 28;
                                        break;
                                    case PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED /* 6004 */:
                                        i26 = 25;
                                        break;
                                    case PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION /* 6005 */:
                                        i26 = 26;
                                        break;
                                    default:
                                        i26 = 27;
                                        break;
                                }
                                c8189ti = new C8189ti(i26, errorCode2);
                            } else {
                                c8189ti = new C8189ti(22, 0);
                            }
                        }
                        PlaybackSession playbackSession2222 = c11768kY02.f50952c;
                        timeSinceCreatedMillis = AbstractC11605jY0.m31597f().setTimeSinceCreatedMillis(elapsedRealtime - c11768kY02.f50953d);
                        errorCode = timeSinceCreatedMillis.setErrorCode(c8189ti.f57946a);
                        subErrorCode = errorCode.setSubErrorCode(c8189ti.f57947b);
                        exception = subErrorCode.setException(playbackException);
                        build = exception.build();
                        playbackSession2222.reportPlaybackErrorEvent(build);
                        i10 = 1;
                        c11768kY02.f50949A = true;
                        c11768kY02.f50963n = null;
                    }
                    i7 = 13;
                    PlaybackSession playbackSession22222 = c11768kY02.f50952c;
                    timeSinceCreatedMillis = AbstractC11605jY0.m31597f().setTimeSinceCreatedMillis(elapsedRealtime - c11768kY02.f50953d);
                    errorCode = timeSinceCreatedMillis.setErrorCode(c8189ti.f57946a);
                    subErrorCode = errorCode.setSubErrorCode(c8189ti.f57947b);
                    exception = subErrorCode.setException(playbackException);
                    build = exception.build();
                    playbackSession22222.reportPlaybackErrorEvent(build);
                    i10 = 1;
                    c11768kY02.f50949A = true;
                    c11768kY02.f50963n = null;
                }
            }
            i7 = 13;
            i2 = 8;
            i3 = 7;
            i4 = 4;
            i5 = 9;
            i6 = 6;
            PlaybackSession playbackSession222222 = c11768kY02.f50952c;
            timeSinceCreatedMillis = AbstractC11605jY0.m31597f().setTimeSinceCreatedMillis(elapsedRealtime - c11768kY02.f50953d);
            errorCode = timeSinceCreatedMillis.setErrorCode(c8189ti.f57946a);
            subErrorCode = errorCode.setSubErrorCode(c8189ti.f57947b);
            exception = subErrorCode.setException(playbackException);
            build = exception.build();
            playbackSession222222.reportPlaybackErrorEvent(build);
            i10 = 1;
            c11768kY02.f50949A = true;
            c11768kY02.f50963n = null;
        }
        if (flagSet.contains(2)) {
            Tracks currentTracks = player.getCurrentTracks();
            boolean isTypeSelected = currentTracks.isTypeSelected(2);
            boolean isTypeSelected2 = currentTracks.isTypeSelected(i10);
            boolean isTypeSelected3 = currentTracks.isTypeSelected(3);
            if (isTypeSelected || isTypeSelected2 || isTypeSelected3) {
                if (isTypeSelected) {
                    i12 = 3;
                    i11 = i4;
                    format = null;
                } else {
                    format = null;
                    if (Util.areEqual(c11768kY02.f50967r, null)) {
                        i12 = 3;
                        i11 = i4;
                    } else {
                        if (c11768kY02.f50967r == null) {
                            i15 = 3;
                            i16 = 1;
                        } else {
                            i15 = 3;
                            i16 = 0;
                        }
                        c11768kY02.f50967r = null;
                        i11 = i4;
                        i12 = i15;
                        c11768kY02.m32008e(1, elapsedRealtime, null, i16);
                    }
                }
                if (!isTypeSelected2 && !Util.areEqual(c11768kY02.f50968s, format)) {
                    int i27 = c11768kY02.f50968s == null ? 1 : 0;
                    c11768kY02.f50968s = format;
                    c11768kY02.m32008e(0, elapsedRealtime, format, i27);
                }
                if (!isTypeSelected3 && !Util.areEqual(c11768kY02.f50969t, format)) {
                    int i28 = c11768kY02.f50969t == null ? 1 : 0;
                    c11768kY02.f50969t = format;
                    c11768kY02.m32008e(2, elapsedRealtime, format, i28);
                }
                c0473h9 = format;
            } else {
                i12 = 3;
                i11 = i4;
                c0473h9 = 0;
            }
        } else {
            i11 = i4;
            c0473h9 = 0;
            i12 = 3;
        }
        if (c11768kY02.m32004a(c11768kY02.f50964o)) {
            C0473H9 c0473h92 = c11768kY02.f50964o;
            Format format2 = (Format) c0473h92.f5504c;
            if (format2.height != -1) {
                int i29 = c0473h92.f5503b;
                if (!Util.areEqual(c11768kY02.f50967r, format2)) {
                    int i30 = (c11768kY02.f50967r == null && i29 == 0) ? 1 : i29;
                    c11768kY02.f50967r = format2;
                    c11768kY02.m32008e(1, elapsedRealtime, format2, i30);
                }
                c11768kY02.f50964o = c0473h9;
            }
        }
        if (c11768kY02.m32004a(c11768kY02.f50965p)) {
            C0473H9 c0473h93 = c11768kY02.f50965p;
            Format format3 = (Format) c0473h93.f5504c;
            int i31 = c0473h93.f5503b;
            if (!Util.areEqual(c11768kY02.f50968s, format3)) {
                int i32 = (c11768kY02.f50968s == null && i31 == 0) ? 1 : i31;
                c11768kY02.f50968s = format3;
                c11768kY02.m32008e(0, elapsedRealtime, format3, i32);
            }
            c11768kY02.f50965p = c0473h9;
        }
        if (c11768kY02.m32004a(c11768kY02.f50966q)) {
            C0473H9 c0473h94 = c11768kY02.f50966q;
            Format format4 = (Format) c0473h94.f5504c;
            int i33 = c0473h94.f5503b;
            if (!Util.areEqual(c11768kY02.f50969t, format4)) {
                int i34 = (c11768kY02.f50969t == null && i33 == 0) ? 1 : i33;
                c11768kY02.f50969t = format4;
                c11768kY02.m32008e(2, elapsedRealtime, format4, i34);
            }
            c11768kY02.f50966q = c0473h9;
        }
        switch (NetworkTypeObserver.getInstance(c11768kY02.f50950a).getNetworkType()) {
            case 0:
                i13 = 0;
                break;
            case 1:
                i13 = i5;
                break;
            case 2:
                i13 = 2;
                break;
            case 3:
                i13 = i11;
                break;
            case 4:
                i13 = 5;
                break;
            case 5:
                i13 = i6;
                break;
            case 6:
            case 8:
            default:
                i13 = 1;
                break;
            case 7:
                i13 = i12;
                break;
            case 9:
                i13 = i2;
                break;
            case 10:
                i13 = i3;
                break;
        }
        if (i13 != c11768kY02.f50962m) {
            c11768kY02.f50962m = i13;
            PlaybackSession playbackSession3 = c11768kY02.f50952c;
            networkType = AbstractC11605jY0.m31596e().setNetworkType(i13);
            timeSinceCreatedMillis3 = networkType.setTimeSinceCreatedMillis(elapsedRealtime - c11768kY02.f50953d);
            build3 = timeSinceCreatedMillis3.build();
            playbackSession3.reportNetworkEvent(build3);
        }
        if (player.getPlaybackState() != 2) {
            z2 = false;
            c11768kY02.f50970u = false;
        } else {
            z2 = false;
        }
        if (player.getPlayerError() == null) {
            c11768kY02.f50972w = z2;
            i14 = 10;
        } else {
            i14 = 10;
            if (flagSet.contains(10)) {
                c11768kY02.f50972w = true;
            }
        }
        int playbackState = player.getPlaybackState();
        if (c11768kY02.f50970u) {
            z3 = true;
            i11 = 5;
        } else {
            if (c11768kY02.f50972w) {
                i11 = i7;
            } else if (playbackState == i11) {
                z3 = true;
                i11 = 11;
            } else if (playbackState == 2) {
                int i35 = c11768kY02.f50961l;
                if (i35 == 0 || i35 == 2 || i35 == 12) {
                    i11 = 2;
                } else if (player.getPlayWhenReady()) {
                    i11 = player.getPlaybackSuppressionReason() != 0 ? i14 : i6;
                } else {
                    i11 = i3;
                }
            } else if (playbackState == i12) {
                if (player.getPlayWhenReady()) {
                    i11 = player.getPlaybackSuppressionReason() != 0 ? i5 : i12;
                }
            } else {
                z3 = true;
                i11 = (playbackState != 1 || c11768kY02.f50961l == 0) ? c11768kY02.f50961l : 12;
            }
            z3 = true;
        }
        if (c11768kY02.f50961l != i11) {
            c11768kY02.f50961l = i11;
            c11768kY02.f50949A = z3;
            PlaybackSession playbackSession4 = c11768kY02.f50952c;
            state = AbstractC11605jY0.m31600i().setState(c11768kY02.f50961l);
            timeSinceCreatedMillis2 = state.setTimeSinceCreatedMillis(elapsedRealtime - c11768kY02.f50953d);
            build2 = timeSinceCreatedMillis2.build();
            playbackSession4.reportPlaybackStateEvent(build2);
        }
        if (flagSet.contains(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED)) {
            C8099sP c8099sP3 = c11768kY02.f50951b;
            C0877N7 c0877n73 = (C0877N7) Assertions.checkNotNull((C0877N7) sparseArray2.get(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED));
            synchronized (c8099sP3) {
                try {
                    String str = c8099sP3.f56975f;
                    if (str != null) {
                        c8099sP3.m34224a((C8022rP) Assertions.checkNotNull((C8022rP) c8099sP3.f56972c.get(str)));
                    }
                    Iterator it3 = c8099sP3.f56972c.values().iterator();
                    while (it3.hasNext()) {
                        C8022rP c8022rP3 = (C8022rP) it3.next();
                        it3.remove();
                        if (c8022rP3.f56115e && (c11768kY0 = c8099sP3.f56973d) != null) {
                            c11768kY0.m32007d(c0877n73, c8022rP3.f56111a);
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        C0877N7 c0877n7 = (C0877N7) this.f61926b;
        C11279hY0 c11279hY0 = (C11279hY0) this.f61927c;
        C11768kY0 c11768kY0 = (C11768kY0) ((InterfaceC0943O7) obj);
        c11768kY0.getClass();
        C12912rY0 c12912rY0 = c0877n7.f9914d;
        if (c12912rY0 == null) {
            return;
        }
        C0473H9 c0473h9 = new C0473H9((Format) Assertions.checkNotNull(c11279hY0.f46347c), c11279hY0.f46348d, c11768kY0.f50951b.m34226c(c0877n7.f9912b, (C12912rY0) Assertions.checkNotNull(c12912rY0)), 8);
        int i = c11279hY0.f46346b;
        if (i != 0) {
            if (i == 1) {
                c11768kY0.f50965p = c0473h9;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                c11768kY0.f50966q = c0473h9;
                return;
            }
        }
        c11768kY0.f50964o = c0473h9;
    }
}

package p000;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Process;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.p004ui.PlayerView;
import com.app.gamebooster.turbomodule.deviceinfo.NativeDeviceInfoModule;
import com.app.gamebooster.turbomodule.logging.NativeLoggingModule;
import com.app.gamebooster.turbomodule.platform.NativePlatformModule;
import com.app.gamebooster.turbomodule.ramcleaner.NativeRamCleanerModule;
import com.facebook.react.bridge.BridgeReactContext;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.ironsource.C3566P9;
import com.ironsource.C3601R9;
import com.ironsource.C4955da;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.reactnativegooglesignin.RNGoogleSigninModule;
import com.swmansion.reanimated.ReanimatedModule;
import com.unity3d.ads.RewardedAd;
import com.unity3d.ads.RewardedShowListener;
import io.invertase.firebase.analytics.NativeRNFBTurboAnalytics;
import io.invertase.firebase.utils.NativeRNFBTurboUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: c01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC10383c01 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22208a;

    /* renamed from: b */
    public final /* synthetic */ Object f22209b;

    /* renamed from: c */
    public final /* synthetic */ Object f22210c;

    public /* synthetic */ RunnableC10383c01(int i, Object obj, Object obj2) {
        this.f22208a = i;
        this.f22209b = obj;
        this.f22210c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0082, code lost:
    
        if (r0.f11396j != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0087, code lost:
    
        r0.m5549d();
        r0.f11396j = false;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m10892a() {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC10383c01.m10892a():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22208a) {
            case 0:
                MessageQueueThreadImpl.callOnQueue$lambda$0((SimpleSettableFuture) this.f22209b, (Callable) this.f22210c);
                return;
            case 1:
                C13734wb0 c13734wb0 = (C13734wb0) this.f22209b;
                String[] strArr = (String[]) this.f22210c;
                AbstractC10379bz0.m10865q(c13734wb0, "this$0");
                AbstractC10379bz0.m10865q(strArr, "$tables");
                C12336nz0 c12336nz0 = (C12336nz0) c13734wb0.f59801c;
                String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
                c12336nz0.getClass();
                AbstractC10379bz0.m10865q(strArr2, "tables");
                synchronized (c12336nz0.f53680j) {
                    Iterator it = c12336nz0.f53680j.iterator();
                    while (true) {
                        C10275bL1 c10275bL1 = (C10275bL1) it;
                        if (c10275bL1.hasNext()) {
                            Map.Entry entry = (Map.Entry) c10275bL1.next();
                            AbstractC10379bz0.m10864p(entry, "(observer, wrapper)");
                            L21 l21 = (L21) entry.getKey();
                            l21.getClass();
                        }
                    }
                }
                return;
            case 2:
                ((L41) this.f22209b).m4252k((AbstractC10552d20) this.f22210c);
                return;
            case 3:
                NativeDeviceInfoModule.getHardwareId$lambda$1((NativeDeviceInfoModule) this.f22209b, (Promise) this.f22210c);
                return;
            case 4:
                NativeLoggingModule.prepareLogFile$lambda$2((ArrayList) this.f22209b, (Promise) this.f22210c);
                return;
            case 5:
                ((NativePlatformModule) this.f22209b).dispatchReactReload((InterfaceC9029Gz1) this.f22210c, true);
                return;
            case 6:
                NativePlatformModule.isAppAvailableInPlayStoreAndroid$lambda$9((String) this.f22209b, (Promise) this.f22210c);
                return;
            case 7:
                ((NativePlatformModule) this.f22209b).dispatchReactReload((ReactHostImpl) this.f22210c, false);
                return;
            case 8:
                NativeRNFBTurboAnalytics.lambda$getSessionId$4((AtomicBoolean) this.f22209b, (Promise) this.f22210c);
                return;
            case 9:
                ((NativeRNFBTurboUtils) this.f22209b).lambda$androidMakePlayServicesAvailable$1((Promise) this.f22210c);
                return;
            case 10:
                NativeRamCleanerModule.getAndroidInstalledApps$lambda$11((NativeRamCleanerModule) this.f22209b, (Promise) this.f22210c);
                return;
            case 11:
                ((NetworkTypeObserver) this.f22209b).lambda$register$0((NetworkTypeObserver.Listener) this.f22210c);
                return;
            case 12:
                ((C11262hP1) ((InterfaceC11425iP1) this.f22209b)).m30057g((C12111me1) this.f22210c, Ti2.f14964a);
                return;
            case 13:
                C3566P9.m19319a((C3566P9) this.f22209b, (IronSourceError) this.f22210c);
                return;
            case 14:
                PlayerView.m10232a((PlayerView) this.f22209b, (Bitmap) this.f22210c);
                return;
            case 15:
                AA0 aa0 = (AA0) this.f22209b;
                Runnable runnable = (Runnable) this.f22210c;
                AbstractC10379bz0.m10865q(aa0, "this$0");
                AbstractC10379bz0.m10865q(runnable, "$runnable");
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused) {
                }
                runnable.run();
                return;
            case 16:
                C12971rs1 c12971rs1 = (C12971rs1) this.f22209b;
                Tu2 tu2 = (Tu2) this.f22210c;
                synchronized (c12971rs1.f56509k) {
                    try {
                        Iterator it2 = c12971rs1.f56508j.iterator();
                        while (it2.hasNext()) {
                            ((N20) it2.next()).mo441a(tu2, false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 17:
                C10362bt1 c10362bt1 = (C10362bt1) this.f22209b;
                VO1 vo1 = (VO1) this.f22210c;
                c10362bt1.f22089A = c10362bt1.f22121s == null ? vo1 : new C6649gl(C1848C.TIME_UNSET);
                c10362bt1.f22090B = vo1.mo385k();
                boolean z = !c10362bt1.f22096H && vo1.mo385k() == C1848C.TIME_UNSET;
                c10362bt1.f22091C = z;
                c10362bt1.f22092D = z ? 7 : 1;
                if (c10362bt1.f22125w) {
                    c10362bt1.f22109g.m29214w(c10362bt1.f22090B, vo1.mo384g(), c10362bt1.f22091C);
                    return;
                } else {
                    c10362bt1.m10754y();
                    return;
                }
            case 18:
                C3601R9.m19480a((C3601R9) this.f22209b, (IronSourceError) this.f22210c);
                return;
            case 19:
                C3601R9.m19479a((C3601R9) this.f22209b, (C4955da) this.f22210c);
                return;
            case 20:
                C12494ow1 c12494ow1 = (C12494ow1) this.f22209b;
                String str = (String) this.f22210c;
                C12657pw1 c12657pw1 = c12494ow1.f54433a;
                c12657pw1.m33452c(str, c12657pw1.getUrl());
                return;
            case 21:
                ((RNGoogleSigninModule) this.f22209b).lambda$signIn$2((Activity) this.f22210c);
                return;
            case 22:
                C12207nA1 c12207nA1 = (C12207nA1) this.f22209b;
                C11197gz2 c11197gz2 = (C11197gz2) this.f22210c;
                ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_END);
                synchronized (c12207nA1.f52990t) {
                    while (c12207nA1.f52990t.booleanValue()) {
                        try {
                            c12207nA1.f52990t.wait();
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
                c12207nA1.f52989s = true;
                try {
                    Process.setThreadPriority(-4);
                    ReactMarker.logMarker(ReactMarkerConstants.VM_INIT);
                    BridgeReactContext m32601c = c12207nA1.m32601c(((JavaScriptExecutorFactory) c11197gz2.f45979b).create(), (JSBundleLoader) c11197gz2.f45980c);
                    try {
                        c12207nA1.f52974d = null;
                        ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_START);
                        RunnableC10740eA1 runnableC10740eA1 = new RunnableC10740eA1(c12207nA1, 1);
                        m32601c.runOnNativeModulesQueueThread(new RunnableC10383c01(23, c12207nA1, m32601c));
                        UiThreadUtil.runOnUiThread(runnableC10740eA1);
                        return;
                    } catch (Exception e) {
                        c12207nA1.f52979i.handleException(e);
                        return;
                    }
                } catch (Exception e2) {
                    c12207nA1.f52989s = false;
                    c12207nA1.f52974d = null;
                    c12207nA1.f52979i.handleException(e2);
                    return;
                }
            case 23:
                C12207nA1 c12207nA12 = (C12207nA1) this.f22209b;
                try {
                    c12207nA12.m32609m((BridgeReactContext) this.f22210c);
                    return;
                } catch (Exception e3) {
                    c12207nA12.f52979i.handleException(e3);
                    return;
                }
            case 24:
                m10892a();
                return;
            case 25:
                ((ReanimatedModule) this.f22209b).lambda$initialize$2((UIManager) this.f22210c);
                return;
            case 26:
                ((ReanimatedModule) this.f22209b).lambda$initialize$4((ReactApplicationContext) this.f22210c);
                return;
            case 27:
                AbstractC10216az0.m10503K((InterfaceC14273zs1) this.f22209b, (ConfigUpdate) this.f22210c);
                return;
            case 28:
                ((AbstractC13100sh0) this.f22209b).mo5669Q((Typeface) this.f22210c);
                return;
            default:
                RewardedAd.show$lambda$1((RewardedShowListener) this.f22209b, (RewardedAd) this.f22210c);
                return;
        }
    }
}

package p000;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Util;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C3612S2;
import com.ironsource.C3637T9;
import com.ironsource.C3638Ta;
import com.ironsource.C3679Vf;
import com.ironsource.InterfaceC3626Sg;
import com.ironsource.InterfaceC5410wg;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.speedchecker.android.sdk.SpeedcheckerSDK;
import com.swmansion.reanimated.layoutReanimation.SharedTransitionManager;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.RewardedOffersAd;
import com.unity3d.ads.RewardedOffersShowListener;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.services.ads.UnityAdsImplementation;
import com.unity3d.services.core.properties.SdkProperties;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class QI1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f12386a;

    /* renamed from: b */
    public final /* synthetic */ Object f12387b;

    /* renamed from: c */
    public final /* synthetic */ Object f12388c;

    public /* synthetic */ QI1(int i, Object obj, Object obj2) {
        this.f12386a = i;
        this.f12387b = obj;
        this.f12388c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        switch (this.f12386a) {
            case 0:
                RewardedOffersAd.show$lambda$1((RewardedOffersShowListener) this.f12387b, (RewardedOffersAd) this.f12388c);
                return;
            case 1:
                C3612S2.m19552a((C3612S2) this.f12387b, (Map) this.f12388c);
                return;
            case 2:
                C3612S2.m19553a((Throwable) this.f12387b, (C3612S2) this.f12388c);
                return;
            case 3:
                C3612S2.m19551a((C3612S2) this.f12387b, (InterfaceC3626Sg) this.f12388c);
                return;
            case 4:
                SdkProperties.lambda$notifyInitializationFailed$1((InitializationListener) this.f12387b, (String) this.f12388c);
                return;
            case 5:
                SdkProperties.lambda$notifyInitializationFailed$2((IUnityAdsInitializationListener) this.f12387b, (String) this.f12388c);
                return;
            case 6:
                ((SharedTransitionManager) this.f12387b).lambda$finishSharedAnimation$1((ViewParent) this.f12388c);
                return;
            case 7:
                ((SimpleBasePlayer) this.f12387b).lambda$updateStateForPendingOperation$62((ListenableFuture) this.f12388c);
                return;
            case 8:
                SpeedcheckerSDK.lambda$init$0((Context) this.f12387b, (Location) this.f12388c);
                return;
            case 9:
                C11606jY1 c11606jY1 = (C11606jY1) this.f12387b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.f12388c;
                SurfaceTexture surfaceTexture2 = c11606jY1.f50092g;
                Surface surface = c11606jY1.f50093h;
                Surface surface2 = new Surface(surfaceTexture);
                c11606jY1.f50092g = surfaceTexture;
                c11606jY1.f50093h = surface2;
                Iterator it = c11606jY1.f50086a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC11443iY1) it.next()).onVideoSurfaceCreated(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 10:
                QU1 qu1 = (QU1) this.f12387b;
                C12742qU1 c12742qU1 = (C12742qU1) this.f12388c;
                AbstractC10379bz0.m10865q(qu1, "$splashScreenViewProvider");
                AbstractC10379bz0.m10865q(c12742qU1, "$finalListener");
                ((C11250hJ1) qu1.f12499a).mo30029i().bringToFront();
                c12742qU1.m33537c(qu1);
                return;
            case 11:
                QU1 qu12 = (QU1) this.f12387b;
                ViewGroup viewGroup = (ViewGroup) this.f12388c;
                if (Build.VERSION.SDK_INT < 31) {
                    ((C11250hJ1) qu12.f12499a).mo30031k();
                    return;
                } else {
                    AbstractC9277Lo1.m4539t(viewGroup).remove();
                    return;
                }
            case 12:
                J02 j02 = (J02) this.f12387b;
                String str = (String) this.f12388c;
                Wt2 m3718a = j02.m3718a();
                if (m3718a != null) {
                    m3718a.m8034b(str.equals("dark-content"));
                    return;
                }
                return;
            case 13:
                C3637T9.m19721a((C9188Jy0) this.f12387b, (C3637T9) this.f12388c);
                return;
            case 14:
                C3637T9.m19722a((IronSourceError) this.f12387b, (C3637T9) this.f12388c);
                return;
            case 15:
                C3638Ta.m19732a((C12235nN0) this.f12387b, (C3638Ta) this.f12388c);
                return;
            case 16:
                C3638Ta.m19730a((C3638Ta) this.f12387b, (LevelPlayImpressionDataListener) this.f12388c);
                return;
            case 17:
                C3638Ta.m19731a((C3638Ta) this.f12387b, (InterfaceC12727qN0) this.f12388c);
                return;
            case 18:
                ((C12522p52) this.f12387b).setIcon((Drawable) this.f12388c);
                return;
            case 19:
                Callable callable = (Callable) this.f12387b;
                C13340u62 c13340u62 = (C13340u62) this.f12388c;
                C12525p62 c12525p62 = new C12525p62(c13340u62, 0);
                try {
                    C12851r62 c12851r62 = (C12851r62) callable.call();
                    synchronized (c12851r62.f55955a) {
                        try {
                            synchronized (c12851r62.f55955a) {
                                z = c12851r62.f55956b;
                            }
                            if (z) {
                                c12525p62.mo3716a(c12851r62);
                            } else {
                                c12851r62.f55960f.add(c12525p62);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (CancellationException unused) {
                    c13340u62.m34850c();
                    return;
                } catch (Exception e) {
                    c13340u62.m34851d(e);
                    return;
                }
            case 20:
                C8508yU c8508yU = (C8508yU) this.f12387b;
                RZ1 rz1 = (RZ1) this.f12388c;
                AbstractC10379bz0.m10865q(c8508yU, "this$0");
                AbstractC10379bz0.m10865q(rz1, "$token");
                ((C11254hL1) c8508yU.f61170c).m30044g(rz1, 3);
                return;
            case 21:
                Runnable runnable = (Runnable) this.f12387b;
                DQ1 dq1 = (DQ1) this.f12388c;
                AbstractC10379bz0.m10865q(runnable, "$command");
                AbstractC10379bz0.m10865q(dq1, "this$0");
                try {
                    runnable.run();
                    return;
                } finally {
                    dq1.m1509a();
                }
            case 22:
                UnityAdsImplementation.lambda$load$0((IUnityAdsLoadListener) this.f12387b, (String) this.f12388c);
                return;
            case 23:
                Util.lambda$transformFutureAsync$1((C12083mS1) this.f12387b, (ListenableFuture) this.f12388c);
                return;
            case 24:
                byte[] bArr = (byte[]) this.f12387b;
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = (ParcelFileDescriptor.AutoCloseOutputStream) this.f12388c;
                try {
                    try {
                        autoCloseOutputStream.write(bArr);
                        autoCloseOutputStream.flush();
                    } finally {
                        try {
                            autoCloseOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                } catch (IOException e2) {
                    AbstractC6925S.m30752i("JavaScriptEngineUtils", "Writing to outputStream failed", e2);
                }
                try {
                    return;
                } catch (IOException unused3) {
                    return;
                }
            case 25:
                UtilsKt.log$lambda$12((AdaptyLogLevel) this.f12387b, (InterfaceC13254te0) this.f12388c);
                return;
            case 26:
                C3679Vf.m19990a((InterfaceC5410wg) this.f12387b, (AbstractRunnableC4983a) this.f12388c);
                return;
            case 27:
                C11250hJ1 c11250hJ1 = (C11250hJ1) this.f12387b;
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) c11250hJ1.f46216b)).onVideoSizeChanged((VideoSize) this.f12388c);
                return;
            case 28:
                C11250hJ1 c11250hJ12 = (C11250hJ1) this.f12387b;
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) c11250hJ12.f46216b)).onVideoCodecError((Exception) this.f12388c);
                return;
            default:
                C11250hJ1 c11250hJ13 = (C11250hJ1) this.f12387b;
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) c11250hJ13.f46216b)).onVideoDecoderReleased((String) this.f12388c);
                return;
        }
    }
}

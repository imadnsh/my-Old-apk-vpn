package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import com.unity3d.services.UnityAdsConstants;
import javax.inject.Provider;

/* renamed from: HT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0496HT implements InterfaceC8242uX, InterfaceC0905NY, Continuation, InterfaceC8092sI, LibraryVersionComponent.VersionExtractor, SuccessContinuation, InterfaceC13009s50, InterfaceC0268E4, InterfaceC8722Bh0, InterfaceC14266zq0, InterfaceC9605Rq1, Provider {

    /* renamed from: a */
    public final /* synthetic */ int f5800a;

    public /* synthetic */ C0496HT(int i) {
        this.f5800a = i;
    }

    @Override // p000.InterfaceC14266zq0
    /* renamed from: a */
    public boolean mo3195a(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    @Override // p000.InterfaceC9605Rq1
    /* renamed from: apply */
    public boolean mo36879apply(Object obj) {
        AbstractC10379bz0.m10865q((InterfaceC0993Os) obj, "it");
        return true;
    }

    @Override // p000.InterfaceC0905NY
    /* renamed from: c */
    public float mo3196c(float f) {
        float f2;
        float f3;
        switch (this.f5800a) {
            case 3:
                if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                if (f == 1.0f) {
                    return 1.0f;
                }
                float f4 = f * 10.0f;
                return (float) (Math.sin((f4 - 10.75f) * 2.0943951023931953d) * (-((float) Math.pow(2.0f, f4 - 10.0f))));
            case 4:
                if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                if (f == 1.0f) {
                    return 1.0f;
                }
                return (float) ((Math.sin(((f * 10.0f) - 0.75f) * 2.0943951023931953d) * ((float) Math.pow(2.0f, (-10.0f) * f))) + 1.0f);
            case 5:
                if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                if (f == 1.0f) {
                    return 1.0f;
                }
                if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT > f || f > 0.5f) {
                    return ((float) ((Math.sin(((f * 20.0f) - 11.125f) * 1.3962634015954636d) * ((float) Math.pow(r8, ((-20.0f) * f) + 10.0f))) / 2.0f)) + 1.0f;
                }
                float f5 = f * 20.0f;
                return (float) ((-(Math.sin((f5 - 11.125f) * 1.3962634015954636d) * ((float) Math.pow(r0, f5 - 10.0f)))) / 2.0f);
            case 6:
                if (f < 0.36363637f) {
                    return 7.5625f * f * f;
                }
                if (f < 0.72727275f) {
                    float f6 = f - 0.54545456f;
                    f2 = 7.5625f * f6 * f6;
                    f3 = 0.75f;
                } else if (f < 0.90909094f) {
                    float f7 = f - 0.8181818f;
                    f2 = 7.5625f * f7 * f7;
                    f3 = 0.9375f;
                } else {
                    float f8 = f - 0.95454544f;
                    f2 = 7.5625f * f8 * f8;
                    f3 = 0.984375f;
                }
                return f2 + f3;
            case 7:
                return 1 - AbstractC0970OY.f10941g.mo3196c(1.0f - f);
            case 8:
                C0496HT c0496ht = AbstractC0970OY.f10941g;
                if (f < 0.5d) {
                    return (1 - c0496ht.mo3196c(1.0f - (f * 2.0f))) / 2.0f;
                }
                return (c0496ht.mo3196c((f * 2.0f) - 1.0f) + 1) / 2.0f;
            default:
                return f;
        }
    }

    @Override // p000.InterfaceC13009s50
    /* renamed from: e */
    public InterfaceC12354o50[] mo3197e() {
        switch (this.f5800a) {
            case 20:
                return new InterfaceC12354o50[]{new D80()};
            case 21:
                return new InterfaceC12354o50[]{new C8868Ea0()};
            default:
                return new InterfaceC12354o50[]{new C9362Nd0(32, C1162RP.f13097b)};
        }
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        String lambda$getComponents$0;
        String lambda$getComponents$1;
        String lambda$getComponents$2;
        String lambda$getComponents$3;
        Context context = (Context) obj;
        switch (this.f5800a) {
            case 13:
                lambda$getComponents$0 = FirebaseCommonRegistrar.lambda$getComponents$0(context);
                return lambda$getComponents$0;
            case 14:
                lambda$getComponents$1 = FirebaseCommonRegistrar.lambda$getComponents$1(context);
                return lambda$getComponents$1;
            case 15:
                lambda$getComponents$2 = FirebaseCommonRegistrar.lambda$getComponents$2(context);
                return lambda$getComponents$2;
            default:
                lambda$getComponents$3 = FirebaseCommonRegistrar.lambda$getComponents$3(context);
                return lambda$getComponents$3;
        }
    }

    @Override // p000.InterfaceC8722Bh0, javax.inject.Provider
    public Object get() {
        switch (this.f5800a) {
            case 24:
                if (Build.VERSION.SDK_INT == 34) {
                    Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
                    Bitmap copy = createBitmap.copy(Bitmap.Config.HARDWARE, false);
                    createBitmap.recycle();
                    r2 = copy == null;
                    if (Log.isLoggable("GainmapWorkaroundCalc", 2)) {
                        Log.v("GainmapWorkaroundCalc", "calculateNeedsGainmapDecodeWorkaround=" + r2);
                    }
                    if (copy != null) {
                        copy.recycle();
                    }
                }
                return Boolean.valueOf(r2);
            case 28:
                return new ReactHorizontalScrollContainerViewManager();
            default:
                return new ReactProgressBarViewManager();
        }
    }

    @Override // p000.InterfaceC0268E4
    public void onActivityResult(Object obj) {
        FullScreenWebViewDisplay.startForResult$lambda$12((C0204D4) obj);
    }

    @Override // p000.InterfaceC8242uX
    public void release() {
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Task lambda$fetch$3;
        Task lambda$setDefaultsWithStringsMapAsync$7;
        Task lambda$fetch$4;
        switch (this.f5800a) {
            case 17:
                lambda$fetch$3 = FirebaseRemoteConfig.lambda$fetch$3((ConfigFetchHandler.FetchResponse) obj);
                return lambda$fetch$3;
            case 18:
                lambda$setDefaultsWithStringsMapAsync$7 = FirebaseRemoteConfig.lambda$setDefaultsWithStringsMapAsync$7((ConfigContainer) obj);
                return lambda$setDefaultsWithStringsMapAsync$7;
            default:
                lambda$fetch$4 = FirebaseRemoteConfig.lambda$fetch$4((ConfigFetchHandler.FetchResponse) obj);
                return lambda$fetch$4;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Integer lambda$startMessagingService$1;
        Integer lambda$bindToMessagingService$3;
        switch (this.f5800a) {
            case 10:
                lambda$startMessagingService$1 = FcmBroadcastProcessor.lambda$startMessagingService$1(task);
                return lambda$startMessagingService$1;
            default:
                lambda$bindToMessagingService$3 = FcmBroadcastProcessor.lambda$bindToMessagingService$3(task);
                return lambda$bindToMessagingService$3;
        }
    }
}

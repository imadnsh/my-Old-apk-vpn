package p000;

import android.widget.FrameLayout;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactContext;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;

/* renamed from: Cz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC8813Cz1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f2345a;

    /* renamed from: b */
    public boolean f2346b = false;

    /* renamed from: c */
    public int f2347c = 0;

    /* renamed from: d */
    public final /* synthetic */ FrameLayout f2348d;

    public /* synthetic */ RunnableC8813Cz1(FrameLayout frameLayout, int i) {
        this.f2345a = i;
        this.f2348d = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeAnimatedModule nativeAnimatedModule;
        NativeAnimatedModule nativeAnimatedModule2;
        int i = this.f2345a;
        FrameLayout frameLayout = this.f2348d;
        switch (i) {
            case 0:
                ViewGroupOnHierarchyChangeListenerC8867Dz1 viewGroupOnHierarchyChangeListenerC8867Dz1 = (ViewGroupOnHierarchyChangeListenerC8867Dz1) frameLayout;
                if (!viewGroupOnHierarchyChangeListenerC8867Dz1.f3065f) {
                    AbstractC10256bC1.m10628l(viewGroupOnHierarchyChangeListenerC8867Dz1);
                    int i2 = this.f2347c + 1;
                    this.f2347c = i2;
                    if (i2 < 3) {
                        if (viewGroupOnHierarchyChangeListenerC8867Dz1.f3069j && !this.f2346b) {
                            this.f2346b = true;
                            viewGroupOnHierarchyChangeListenerC8867Dz1.m1684g(0);
                        }
                        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                        viewGroupOnHierarchyChangeListenerC8867Dz1.postOnAnimationDelayed(this, 20L);
                        break;
                    } else {
                        viewGroupOnHierarchyChangeListenerC8867Dz1.f3070k = null;
                        if (viewGroupOnHierarchyChangeListenerC8867Dz1.f3073n) {
                            AbstractC10256bC1.m10619c(viewGroupOnHierarchyChangeListenerC8867Dz1, EnumC13543vN1.f59028f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        }
                        ReactContext reactContext = (ReactContext) viewGroupOnHierarchyChangeListenerC8867Dz1.getContext();
                        if (reactContext != null && (nativeAnimatedModule = (NativeAnimatedModule) reactContext.getNativeModule(NativeAnimatedModule.class)) != null) {
                            nativeAnimatedModule.userDrivenScrollEnded(viewGroupOnHierarchyChangeListenerC8867Dz1.getId());
                            break;
                        }
                    }
                } else {
                    viewGroupOnHierarchyChangeListenerC8867Dz1.f3065f = false;
                    this.f2347c = 0;
                    WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                    viewGroupOnHierarchyChangeListenerC8867Dz1.postOnAnimationDelayed(this, 20L);
                    break;
                }
                break;
            default:
                KB1 kb1 = (KB1) frameLayout;
                if (!kb1.f7746f) {
                    AbstractC10256bC1.m10628l(kb1);
                    int i3 = this.f2347c + 1;
                    this.f2347c = i3;
                    if (i3 < 3) {
                        if (kb1.f7750j && !this.f2346b) {
                            this.f2346b = true;
                            kb1.m4086f(0);
                        }
                        WeakHashMap weakHashMap3 = AbstractC13935xn2.f60606a;
                        kb1.postOnAnimationDelayed(this, 20L);
                        break;
                    } else {
                        kb1.f7751k = null;
                        if (kb1.f7754n) {
                            AbstractC10256bC1.m10619c(kb1, EnumC13543vN1.f59028f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        }
                        ReactContext reactContext2 = (ReactContext) kb1.getContext();
                        if (reactContext2 != null && (nativeAnimatedModule2 = (NativeAnimatedModule) reactContext2.getNativeModule(NativeAnimatedModule.class)) != null) {
                            nativeAnimatedModule2.userDrivenScrollEnded(kb1.getId());
                            break;
                        }
                    }
                } else {
                    kb1.f7746f = false;
                    this.f2347c = 0;
                    WeakHashMap weakHashMap4 = AbstractC13935xn2.f60606a;
                    kb1.postOnAnimationDelayed(this, 20L);
                    break;
                }
                break;
        }
    }
}

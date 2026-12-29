package p000;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.media3.common.AudioAttributes;
import com.applovin.impl.C2739r2;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.sdk.C2780j;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.applovin.reactnative.AppLovinMAXAdView;
import com.facebook.react.bridge.Promise;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.qmdeve.blurview.base.BaseBlurView;
import com.qmdeve.blurview.base.BaseBlurViewGroup;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntConsumer;

/* renamed from: Ae */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0042Ae implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f378a;

    /* renamed from: b */
    public final /* synthetic */ int f379b;

    /* renamed from: c */
    public final /* synthetic */ Object f380c;

    public /* synthetic */ RunnableC0042Ae(int i, Object obj, int i2) {
        this.f378a = i2;
        this.f379b = i;
        this.f380c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioAttributes audioAttributes;
        Activity currentActivity;
        Window window;
        int i = this.f378a;
        int i2 = this.f379b;
        Object obj = this.f380c;
        switch (i) {
            case 0:
                ((IntConsumer) obj).accept(i2);
                break;
            case 1:
                AppLovinMAXAdView.destroyNativeUIComponentAdView(i2, (Promise) obj);
                break;
            case 2:
                C0852Mj c0852Mj = ((C0721Kj) obj).f8146b;
                if (i2 != -3 && i2 != -2) {
                    if (i2 == -1) {
                        InterfaceC0787Lj interfaceC0787Lj = c0852Mj.f9575c;
                        if (interfaceC0787Lj != null) {
                            interfaceC0787Lj.executePlayerCommand(-1);
                        }
                        c0852Mj.m4768a();
                        c0852Mj.m4770c(1);
                        break;
                    } else if (i2 == 1) {
                        c0852Mj.m4770c(2);
                        InterfaceC0787Lj interfaceC0787Lj2 = c0852Mj.f9575c;
                        if (interfaceC0787Lj2 != null) {
                            interfaceC0787Lj2.executePlayerCommand(1);
                            break;
                        }
                    } else {
                        GD0.m2535q(i2, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i2 != -2 && ((audioAttributes = c0852Mj.f9576d) == null || audioAttributes.contentType != 1)) {
                    c0852Mj.m4770c(4);
                    break;
                } else {
                    InterfaceC0787Lj interfaceC0787Lj3 = c0852Mj.f9575c;
                    if (interfaceC0787Lj3 != null) {
                        interfaceC0787Lj3.executePlayerCommand(0);
                    }
                    c0852Mj.m4770c(3);
                    break;
                }
                break;
            case 3:
                ((BaseBlurView) obj).lambda$performPixelCopyBlur$2(i2);
                break;
            case 4:
                ((BaseBlurViewGroup) obj).lambda$performPixelCopyBlur$0(i2);
                break;
            case 5:
                C6558fM c6558fM = (C6558fM) obj;
                c6558fM.f44906b.remove(Integer.valueOf(i2));
                c6558fM.f44907c.remove(Integer.valueOf(i2));
                c6558fM.invalidate();
                break;
            case 6:
                C12876rG0 c12876rG0 = (C12876rG0) obj;
                if (AbstractC12586pY0.m33292t(c12876rG0.f56033a) != i2 && (currentActivity = c12876rG0.f56033a.getCurrentActivity()) != null && (window = currentActivity.getWindow()) != null) {
                    window.setSoftInputMode(i2);
                    break;
                }
                break;
            case 7:
                int[] iArr = MaterialButton.f27032N;
                ((MaterialButton) obj).setIconSize(i2);
                break;
            case 8:
                ((MaxAdPlacer) obj).m15920a(i2);
                break;
            case 9:
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                ReactInstance reactInstance = (ReactInstance) ((WeakReference) obj).get();
                if (reactInstance != null) {
                    reactInstance.m16238f(i2);
                    break;
                }
                break;
            case 10:
                AbstractC13263th0.m34725r("pre_rootView.onAttachedToReactInstance", i2);
                EB1 eb1 = (EB1) ((AB1) obj);
                eb1.getClass();
                eb1.f3207h = new C9892Wz0(eb1);
                if (ReactFeatureFlags.dispatchPointerEvents) {
                    eb1.f3208i = new C9676Sz0(eb1);
                    break;
                }
                break;
            case 11:
                ((AbstractC13100sh0) obj).mo5668P(i2);
                break;
            case 12:
                ((BottomSheetBehavior) obj).f27018m = i2;
                break;
            case 13:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                WeakReference weakReference = sideSheetBehavior.f27158p;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null) {
                    sideSheetBehavior.m16450u(view, i2, false);
                    break;
                }
                break;
            case 14:
                ((C2508a) obj).m11614a(i2);
                break;
            case 15:
                ((C2780j.a) obj).mo14543a(i2);
                break;
            default:
                ((C2739r2) obj).m13940a(i2);
                break;
        }
    }

    public /* synthetic */ RunnableC0042Ae(Object obj, int i, int i2) {
        this.f378a = i2;
        this.f380c = obj;
        this.f379b = i;
    }
}

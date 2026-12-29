package p000;

import android.app.Activity;
import android.provider.Settings;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.media3.common.util.Util;
import com.applovin.impl.AbstractC2755s8;
import com.applovin.impl.C2731q4;
import com.applovin.impl.adview.C2508a;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.ironsource.C3296A9;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7710n implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f52853a;

    /* renamed from: b */
    public final /* synthetic */ boolean f52854b;

    /* renamed from: c */
    public final /* synthetic */ Object f52855c;

    public /* synthetic */ RunnableC7710n(Object obj, boolean z, int i) {
        this.f52853a = i;
        this.f52855c = obj;
        this.f52854b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9522Qc0 c9522Qc0;
        switch (this.f52853a) {
            case 0:
                C3296A9.m17600a((C3296A9) this.f52855c, this.f52854b);
                return;
            case 1:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) ((C10251bA2) this.f52855c).f21692b)).onSkipSilenceEnabledChanged(this.f52854b);
                return;
            case 2:
                boolean z = this.f52854b;
                C0495HS c0495hs = (C0495HS) this.f52855c;
                WindowManager windowManager = (WindowManager) c0495hs.f5794b;
                if (z) {
                    C9522Qc0 c9522Qc02 = (C9522Qc0) c0495hs.f5795c;
                    ReactContext reactContext = (ReactContext) c0495hs.f5793a;
                    if (c9522Qc02 == null) {
                        if (!Settings.canDrawOverlays(reactContext)) {
                            AbstractC13498v50.m35056b("ReactNative", "Wait for overlay permission to be set");
                            return;
                        } else {
                            c0495hs.f5795c = new C9522Qc0(reactContext);
                            windowManager.addView((C9522Qc0) c0495hs.f5795c, new WindowManager.LayoutParams(-1, -1, 2038, 24, -3));
                            return;
                        }
                    }
                }
                if (z || (c9522Qc0 = (C9522Qc0) c0495hs.f5795c) == null) {
                    return;
                }
                c9522Qc0.removeAllViews();
                windowManager.removeView((C9522Qc0) c0495hs.f5795c);
                c0495hs.f5795c = null;
                return;
            case 3:
                JavaTimerManager javaTimerManager = (JavaTimerManager) this.f52855c;
                boolean z2 = this.f52854b;
                synchronized (javaTimerManager.f26791f) {
                    try {
                        if (z2) {
                            if (!javaTimerManager.f26799n) {
                                javaTimerManager.f26788c.m8776b(EnumC9945Xy1.f18158e, javaTimerManager.f26796k);
                                javaTimerManager.f26799n = true;
                            }
                        } else if (javaTimerManager.f26799n) {
                            javaTimerManager.f26788c.m8778d(EnumC9945Xy1.f18158e, javaTimerManager.f26796k);
                            javaTimerManager.f26799n = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 4:
                boolean z3 = this.f52854b;
                EditText editText = (EditText) this.f52855c;
                if (z3) {
                    return;
                }
                editText.clearFocus();
                return;
            case 5:
                C0941O5 c0941o5 = (C0941O5) this.f52855c;
                boolean z4 = this.f52854b;
                C12207nA1 c12207nA1 = (C12207nA1) c0941o5.f10640b;
                InterfaceC0096BS interfaceC0096BS = c12207nA1.f52979i;
                if (z4) {
                    interfaceC0096BS.mo622u();
                    return;
                }
                if (interfaceC0096BS.mo624w() && !c12207nA1.f52996z) {
                    AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.onJSBundleLoadedFromServer()");
                    JSBundleLoader createCachedBundleFromNetworkLoader = JSBundleLoader.createCachedBundleFromNetworkLoader(interfaceC0096BS.mo613l(), interfaceC0096BS.mo602a());
                    JavaScriptExecutorFactory javaScriptExecutorFactory = c12207nA1.f52975e;
                    AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
                    UiThreadUtil.assertOnUiThread();
                    C11197gz2 c11197gz2 = new C11197gz2(javaScriptExecutorFactory, createCachedBundleFromNetworkLoader);
                    if (c12207nA1.f52974d == null) {
                        c12207nA1.m32608l(c11197gz2);
                        return;
                    } else {
                        c12207nA1.f52973c = c11197gz2;
                        return;
                    }
                }
                AbstractC13498v50.m35056b(C12207nA1.f52970A, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()");
                AbstractC10379bz0.m10865q(AbstractC11196gz1.f45972a, "tag");
                JavaScriptExecutorFactory javaScriptExecutorFactory2 = c12207nA1.f52975e;
                JSBundleLoader jSBundleLoader = c12207nA1.f52976f;
                AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
                UiThreadUtil.assertOnUiThread();
                C11197gz2 c11197gz22 = new C11197gz2(javaScriptExecutorFactory2, jSBundleLoader);
                if (c12207nA1.f52974d == null) {
                    c12207nA1.m32608l(c11197gz22);
                    return;
                } else {
                    c12207nA1.f52973c = c11197gz22;
                    return;
                }
            case 6:
                boolean z5 = this.f52854b;
                RM1 rm1 = (RM1) this.f52855c;
                if (z5) {
                    rm1.m6349i(PM1.f11523a, rm1);
                    rm1.m6350j(1.0f, false);
                    return;
                } else {
                    rm1.m6349i(PM1.f11524b, rm1);
                    rm1.m6350j(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false);
                    return;
                }
            case 7:
                boolean z6 = this.f52854b;
                Wt2 wt2 = (Wt2) this.f52855c;
                if (z6) {
                    wt2.m8033a(1);
                    return;
                } else {
                    wt2.m8035c(1);
                    return;
                }
            case 8:
                boolean z7 = this.f52854b;
                J02 j02 = (J02) this.f52855c;
                if (z7) {
                    Wt2 m3718a = j02.m3718a();
                    if (m3718a != null) {
                        m3718a.m8033a(1);
                        return;
                    }
                    return;
                }
                Wt2 m3718a2 = j02.m3718a();
                if (m3718a2 != null) {
                    m3718a2.m8035c(1);
                    return;
                }
                return;
            case 9:
                StatusBarModule.setHidden$lambda$1((Activity) this.f52855c, this.f52854b);
                return;
            case 10:
                ((WindowsInsetsManager) this.f52855c).lambda$updateWindowDecor$0(this.f52854b);
                return;
            case 11:
                ((C2508a) this.f52855c).m11634b(this.f52854b);
                return;
            case 12:
                ((C2731q4) this.f52855c).m13797a(this.f52854b);
                return;
            default:
                AbstractC2755s8.m14142a((WebView) this.f52855c, this.f52854b);
                return;
        }
    }

    public /* synthetic */ RunnableC7710n(boolean z, Object obj, int i) {
        this.f52853a = i;
        this.f52854b = z;
        this.f52855c = obj;
    }
}

package p000;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.C1814g;
import com.adapty.internal.crossplatform.p005ui.FlowView;
import com.adapty.internal.utils.LifecycleManager;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.google.firebase.installations.FirebaseInstallations;
import com.ironsource.C3442Ib;
import com.ironsource.C5133mb;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.zip.ZipInputStream;

/* renamed from: PP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1027PP implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f11555a;

    /* renamed from: b */
    public final /* synthetic */ Object f11556b;

    public /* synthetic */ RunnableC1027PP(Object obj, int i) {
        this.f11555a = i;
        this.f11556b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11555a) {
            case 0:
                C1814g c1814g = (C1814g) this.f11556b;
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "Transition for all operations has completed");
                }
                Iterator it = c1814g.f20988c.iterator();
                while (it.hasNext()) {
                    ((C1094QP) it.next()).f20987a.m9795c(c1814g);
                }
                return;
            case 1:
                ((C1616YP) this.f11556b).m8603d(false);
                return;
            case 2:
                DevLoadingModule.hide$lambda$1((DevLoadingModule) this.f11556b);
                return;
            case 3:
                DevMenuModule.reload$lambda$0((DevMenuModule) this.f11556b);
                return;
            case 4:
                DevSettingsModule.reload$lambda$0((DevSettingsModule) this.f11556b);
                return;
            case 5:
                DeviceEventManagerModule.invokeDefaultBackPressRunnable$lambda$0((InterfaceC7955qO) this.f11556b);
                return;
            case 6:
                ((CU1) this.f11556b).f1940a = false;
                return;
            case 7:
                C1102QX c1102qx = (C1102QX) this.f11556b;
                boolean isPopupShowing = c1102qx.f12512h.isPopupShowing();
                c1102qx.m6055t(isPopupShowing);
                c1102qx.f12517m = isPopupShowing;
                return;
            case 8:
                TC1 tc1 = (TC1) this.f11556b;
                if (tc1 == null) {
                    return;
                }
                ViewParent parent = tc1.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup == null) {
                    return;
                }
                viewGroup.removeView(tc1);
                return;
            case 9:
                C10878f20 c10878f20 = (C10878f20) this.f11556b;
                UiThreadUtil.assertOnUiThread();
                c10878f20.f44589j.f43767c = true;
                return;
            case 10:
                ChoreographerFrameCallbackC10715e20 choreographerFrameCallbackC10715e20 = (ChoreographerFrameCallbackC10715e20) this.f11556b;
                if (choreographerFrameCallbackC10715e20.f43766b) {
                    return;
                }
                choreographerFrameCallbackC10715e20.f43766b = true;
                C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
                if (c9999Yy1 == null) {
                    throw new IllegalStateException("ReactChoreographer needs to be initialized.");
                }
                c9999Yy1.m8776b(EnumC9945Xy1.f18157d, ((C10878f20) choreographerFrameCallbackC10715e20.f43768d).f44589j);
                return;
            case 11:
                ChoreographerFrameCallbackC10715e20 choreographerFrameCallbackC10715e202 = (ChoreographerFrameCallbackC10715e20) this.f11556b;
                if (choreographerFrameCallbackC10715e202.f43766b) {
                    return;
                }
                choreographerFrameCallbackC10715e202.f43766b = true;
                C9999Yy1 c9999Yy12 = C9999Yy1.f18936f;
                if (c9999Yy12 == null) {
                    throw new IllegalStateException("ReactChoreographer needs to be initialized.");
                }
                c9999Yy12.m8776b(EnumC9945Xy1.f18157d, ((A50) choreographerFrameCallbackC10715e202.f43768d).f55e);
                return;
            case 12:
                ((FirebaseInstallations) this.f11556b).lambda$getId$1();
                return;
            case 13:
                ((C10736e90) this.f11556b).m31720m();
                return;
            case 14:
                FlowView.doOnRequestLayout$lambda$1((FlowView) this.f11556b);
                return;
            case 15:
                C9735Ub0 c9735Ub0 = (C9735Ub0) this.f11556b;
                synchronized (c9735Ub0.f15587d) {
                    try {
                        if (c9735Ub0.f15591h == null) {
                            return;
                        }
                        try {
                            C12922rc0 m7361c = c9735Ub0.m7361c();
                            int i = m7361c.f56253f;
                            if (i == 2) {
                                synchronized (c9735Ub0.f15587d) {
                                }
                            }
                            if (i != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                            }
                            try {
                                int i2 = Lc2.f8789a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                V81 v81 = c9735Ub0.f15586c;
                                Context context = c9735Ub0.f15584a;
                                v81.getClass();
                                C12922rc0[] c12922rc0Arr = {m7361c};
                                AbstractC0000A abstractC0000A = AbstractC10490ch2.f22711a;
                                AbstractC13263th0.m34717h("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface mo15x0 = AbstractC10490ch2.f22711a.mo15x0(context, c12922rc0Arr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer m34155I = AbstractC13032sC2.m34155I(c9735Ub0.f15584a, m7361c.f56248a);
                                    if (m34155I == null || mo15x0 == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        C1320Ts c1320Ts = new C1320Ts(mo15x0, AbstractC12586pY0.m33260C(m34155I));
                                        Trace.endSection();
                                        synchronized (c9735Ub0.f15587d) {
                                            try {
                                                AbstractC10369bv2 abstractC10369bv2 = c9735Ub0.f15591h;
                                                if (abstractC10369bv2 != null) {
                                                    abstractC10369bv2.mo3833F(c1320Ts);
                                                }
                                            } finally {
                                            }
                                        }
                                        c9735Ub0.m7360b();
                                        return;
                                    } finally {
                                        int i3 = Lc2.f8789a;
                                    }
                                } finally {
                                    Trace.endSection();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (Throwable th2) {
                            synchronized (c9735Ub0.f15587d) {
                                try {
                                    AbstractC10369bv2 abstractC10369bv22 = c9735Ub0.f15591h;
                                    if (abstractC10369bv22 != null) {
                                        abstractC10369bv22.mo3832E(th2);
                                    }
                                    c9735Ub0.m7360b();
                                    return;
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
            case 16:
                Iterator it2 = ((AbstractC1831x) this.f11556b).f21057n.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC11781kd0) it2.next()).getClass();
                }
                return;
            case 17:
                ((K71) this.f11556b).m3993u();
                return;
            case 18:
                ((C10990fl0) this.f11556b).m29621J();
                return;
            case 19:
                C3442Ib.m18627b((Class) this.f11556b);
                return;
            case 20:
                C3442Ib.m18617a((InterfaceC13053sN0) null, (C5133mb) this.f11556b);
                return;
            case 21:
                ((CA0) this.f11556b).m1119i();
                return;
            case 22:
                ((Callback) this.f11556b).invoke(Boolean.TRUE);
                return;
            case 23:
                LevelPlayNativeAd.m22479a((LevelPlayNativeAd) this.f11556b);
                return;
            case 24:
                LifecycleManager.init$lambda$0((LifecycleManager) this.f11556b);
                return;
            case 25:
                ((BT0) this.f11556b).mo4104a(false);
                return;
            case 26:
                AbstractC11644jl2.m31760b((InputStream) this.f11556b);
                return;
            case 27:
                AbstractC11644jl2.m31760b((ZipInputStream) this.f11556b);
                return;
            case 28:
                IU0 iu0 = (IU0) this.f11556b;
                Semaphore semaphore = iu0.f6395O;
                C0819MC c0819mc = iu0.f6415q;
                if (c0819mc == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    c0819mc.mo4678r(iu0.f6400b.m6727a());
                } catch (InterruptedException unused) {
                } catch (Throwable th3) {
                    semaphore.release();
                    throw th3;
                }
                semaphore.release();
                return;
            default:
                ((QU0) this.f11556b).m6041c();
                return;
        }
    }
}

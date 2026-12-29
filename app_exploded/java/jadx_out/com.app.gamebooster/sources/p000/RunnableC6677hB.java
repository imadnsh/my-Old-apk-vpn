package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.util.Pair;
import androidx.javascriptengine.JavaScriptException;
import androidx.javascriptengine.common.LengthLimitExceededException;
import androidx.media3.common.util.ListenerSet;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.facebook.react.modules.toast.ToastModule;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ironsource.C5074jc;
import com.ironsource.InterfaceC3523N2;
import com.unity3d.ads.InitializationListener;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.util.C6350i;
import com.vungle.ads.internal.util.C6351j;
import java.io.IOException;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: hB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC6677hB implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f46150a;

    /* renamed from: b */
    public final /* synthetic */ Object f46151b;

    /* renamed from: c */
    public final /* synthetic */ int f46152c;

    /* renamed from: d */
    public final /* synthetic */ Object f46153d;

    public /* synthetic */ RunnableC6677hB(Object obj, int i, Object obj2, int i2) {
        this.f46150a = i2;
        this.f46151b = obj;
        this.f46152c = i;
        this.f46153d = obj2;
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, sX] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46150a) {
            case 0:
                C6743iB c6743iB = (C6743iB) this.f46151b;
                Object obj = ((C0332F4) this.f46153d).f3952a;
                String str = (String) c6743iB.f13613a.get(Integer.valueOf(this.f46152c));
                if (str == null) {
                    return;
                }
                C0940O4 c0940o4 = (C0940O4) c6743iB.f13617e.get(str);
                if ((c0940o4 != null ? c0940o4.f10625a : null) == null) {
                    c6743iB.f13619g.remove(str);
                    c6743iB.f13618f.put(str, obj);
                    return;
                }
                InterfaceC0268E4 interfaceC0268E4 = c0940o4.f10625a;
                AbstractC10379bz0.m10863o(interfaceC0268E4, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                if (c6743iB.f13616d.remove(str)) {
                    interfaceC0268E4.onActivityResult(obj);
                    return;
                }
                return;
            case 1:
                C6743iB c6743iB2 = (C6743iB) this.f46151b;
                IntentSender.SendIntentException sendIntentException = (IntentSender.SendIntentException) this.f46153d;
                AbstractC10379bz0.m10865q(c6743iB2, "this$0");
                AbstractC10379bz0.m10865q(sendIntentException, "$e");
                c6743iB2.m6633a(this.f46152c, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                return;
            case 2:
                ((InterfaceC8853Ds1) ((C2018cT) this.f46151b).f22509c).mo1667f(this.f46152c, this.f46153d);
                return;
            case 3:
                C8030rX c8030rX = (C8030rX) this.f46151b;
                this.f46153d.mo7131e(c8030rX.f56191a, c8030rX.f56192b, this.f46152c);
                return;
            case 4:
                BinderC13806wz0 binderC13806wz0 = (BinderC13806wz0) this.f46151b;
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) this.f46153d;
                C8265ut c8265ut = binderC13806wz0.f60056a;
                C1306Te c1306Te = binderC13806wz0.f60057b;
                try {
                    c1306Te.m7045f(c8265ut, this.f46152c, AbstractC9028Gz0.m2865W(assetFileDescriptor, c1306Te.f14873a, true));
                    return;
                } catch (LengthLimitExceededException unused) {
                    throw new AssertionError("unreachable");
                } catch (IOException e) {
                    e = e;
                    c8265ut.m35006b(new JavaScriptException("Retrieving error failed: " + e.getMessage()));
                    return;
                } catch (UnsupportedOperationException e2) {
                    e = e2;
                    c8265ut.m35006b(new JavaScriptException("Retrieving error failed: " + e.getMessage()));
                    return;
                }
            case 5:
                ListenerSet.lambda$queueEvent$0((CopyOnWriteArraySet) this.f46151b, this.f46152c, (ListenerSet.Event) this.f46153d);
                return;
            case 6:
                ((MaxAdPlacer) this.f46151b).m15921a(this.f46152c, (Collection) this.f46153d);
                return;
            case 7:
                C10251bA2 c10251bA2 = (C10251bA2) this.f46151b;
                Pair pair = (Pair) this.f46153d;
                ((C1483WM) ((GY0) c10251bA2.f21692b).f5061h).mo7131e(((Integer) pair.first).intValue(), (C12912rY0) pair.second, this.f46152c);
                return;
            case 8:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f46151b;
                DM1 dm1 = (DM1) this.f46153d;
                int i = this.f46152c;
                bottomSheetBehavior.f27018m = i;
                dm1.layout(dm1.getLeft(), dm1.getBottom() - i, dm1.getRight(), dm1.getBottom());
                return;
            case 9:
                SdkProperties.lambda$notifyInitializationFailed$3((InitializationListener) this.f46151b, this.f46152c, (String) this.f46153d);
                return;
            case 10:
                ToastModule.show$lambda$0((ToastModule) this.f46151b, (String) this.f46153d, this.f46152c);
                return;
            case 11:
                C6350i.m28521a((C6351j) this.f46151b, (Bitmap) this.f46153d, this.f46152c);
                return;
            case 12:
                C5074jc.a.m22119a((InterfaceC3523N2) this.f46151b, this.f46152c, (String) this.f46153d);
                return;
            case 13:
                AbstractC2850x2.m15598b((AppLovinPostbackListener) this.f46151b, (String) this.f46153d, this.f46152c);
                return;
            default:
                AbstractC2850x2.m15592b((AppLovinAdRewardListener) this.f46151b, (AppLovinAd) this.f46153d, this.f46152c);
                return;
        }
    }

    public /* synthetic */ RunnableC6677hB(Object obj, Object obj2, int i, int i2) {
        this.f46150a = i2;
        this.f46151b = obj;
        this.f46153d = obj2;
        this.f46152c = i;
    }
}

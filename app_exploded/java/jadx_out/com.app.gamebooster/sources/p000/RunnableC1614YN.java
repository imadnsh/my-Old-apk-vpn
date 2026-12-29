package p000;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.C1806E;
import androidx.fragment.app.C1814g;
import androidx.javascriptengine.EvaluationResultSizeLimitExceededException;
import androidx.javascriptengine.JavaScriptException;
import androidx.javascriptengine.common.LengthLimitExceededException;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import com.adapty.p007ui.internal.p008ui.FlowViewModel;
import com.adapty.p007ui.internal.store.Message;
import com.applovin.impl.C2586g3;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.mediation.MaxAd;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.messaging.ImageDownload;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3327C4;
import com.ironsource.C3378F1;
import com.ironsource.C3442Ib;
import com.ironsource.C3450J1;
import com.ironsource.C3463Je;
import com.ironsource.C3526N5;
import com.ironsource.C4957dc;
import com.ironsource.C5399w5;
import com.ironsource.EnumC3404G9;
import com.ironsource.EnumC3544O5;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.InterstitialAd;
import com.unity3d.ads.InterstitialShowListener;
import com.unity3d.ironsourceads.internal.services.InlineStoreActivity;
import com.vungle.ads.internal.persistence.FilePreferences;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* renamed from: YN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1614YN implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18510a;

    /* renamed from: b */
    public final /* synthetic */ Object f18511b;

    /* renamed from: c */
    public final /* synthetic */ Object f18512c;

    public /* synthetic */ RunnableC1614YN(int i, Object obj, Object obj2) {
        this.f18510a = i;
        this.f18511b = obj;
        this.f18512c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f18510a;
        Object obj = this.f18512c;
        Object obj2 = this.f18511b;
        switch (i) {
            case 0:
                C1681ZN c1681zn = (C1681ZN) obj2;
                Format format = (Format) obj;
                C1748aO c1748aO = c1681zn.f19231d;
                if (c1748aO.f20021p != 0 && !c1681zn.f19230c) {
                    c1681zn.f19229b = c1748aO.m9255e((Looper) Assertions.checkNotNull(c1748aO.f20025t), c1681zn.f19228a, format, false);
                    c1748aO.f20019n.add(c1681zn);
                    break;
                }
                break;
            case 1:
                C8365wO c8365wO = (C8365wO) obj2;
                c8365wO.f59704i = false;
                c8365wO.m35388f((Uri) obj);
                break;
            case 2:
                AbstractC8930Fd0.m2311j((View) obj2, (Rect) obj);
                break;
            case 3:
                ViewGroup viewGroup = (ViewGroup) obj;
                AbstractC10379bz0.m10865q(viewGroup, "$container");
                Iterator it = ((C1814g) obj2).f20988c.iterator();
                while (it.hasNext()) {
                    C1806E c1806e = ((C1094QP) it.next()).f20987a;
                    View view = c1806e.f20950c.getView();
                    if (view != null) {
                        AbstractC9327Mm1.m4794a(c1806e.f20948a, view, viewGroup);
                    }
                }
                break;
            case 4:
                DevLoadingModule.showMessage$lambda$0((DevLoadingModule) obj2, (String) obj);
                break;
            case 5:
                DebugServerException debugServerException = (DebugServerException) obj2;
                ((AbstractC0622JS) obj).m3800F(debugServerException.getMessage(), debugServerException);
                break;
            case 6:
                C3378F1.m18278a((C3378F1) obj2, (C3450J1) obj);
                break;
            case 7:
                FilePreferences.m28184a((File) obj2, (HashMap) obj);
                break;
            case 8:
                FlowViewModel.dispatch$lambda$0((FlowViewModel) obj2, (Message) obj);
                break;
            case 9:
                ((EditText) obj2).removeTextChangedListener((TextWatcher) obj);
                break;
            case 10:
                ((C7770nu) obj2).m32855C((C12780qj0) obj);
                break;
            case 11:
                ((C8365wO) ((C13109sk0) ((C9268Lk0) obj2).f8895c.f7670b).f57181b.f60339d.get(((C12946rk0) obj).f56415m)).m35387d(true);
                break;
            case 12:
                C3442Ib.m18615a((C3463Je) obj2, (InterfaceC13053sN0) null, (C3463Je) obj);
                break;
            case 13:
                C3442Ib.a.m18642a(null, (C5399w5) obj2, (C3463Je) obj);
                break;
            case 14:
                ((ImageDownload) obj2).lambda$start$0((TaskCompletionSource) obj);
                break;
            case 15:
                ((ImageView) obj2).setImageBitmap((Bitmap) obj);
                break;
            case 16:
                Map map = (Map) obj2;
                EnumC3544O5 enumC3544O5 = (EnumC3544O5) obj;
                int i2 = InlineStoreActivity.f41393c;
                try {
                    HashMap hashMap = map != null ? new HashMap(map) : new HashMap();
                    String str = "strategy:" + EnumC3404G9.f28526c.m18428c();
                    Object obj3 = hashMap.get(IronSourceConstants.EVENTS_EXT1);
                    if (!(obj3 instanceof String) || TextUtils.isEmpty((String) obj3)) {
                        hashMap.put(IronSourceConstants.EVENTS_EXT1, str);
                    } else {
                        hashMap.put(IronSourceConstants.EVENTS_EXT1, str + "," + obj3);
                    }
                    C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(enumC3544O5, new JSONObject(hashMap)));
                    break;
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    return;
                }
                break;
            case 17:
                InterstitialAd.show$lambda$1((InterstitialShowListener) obj2, (InterstitialAd) obj);
                break;
            case 18:
                IronSourceThreadManager.m21671a((Runnable) obj2, (CountDownLatch) obj);
                break;
            case 19:
                ((InterfaceC0082BE) obj2).accept((C0383Fr) obj);
                break;
            case 20:
                BinderC13806wz0 binderC13806wz0 = (BinderC13806wz0) obj2;
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                C1306Te c1306Te = binderC13806wz0.f60057b;
                C8265ut c8265ut = binderC13806wz0.f60056a;
                try {
                    c8265ut.m35005a(AbstractC9028Gz0.m2865W(assetFileDescriptor, c1306Te.f14873a, false));
                    break;
                } catch (LengthLimitExceededException e2) {
                    if (e2.getMessage() != null) {
                        c8265ut.m35006b(new EvaluationResultSizeLimitExceededException(e2.getMessage()));
                        return;
                    } else {
                        c8265ut.m35006b(new EvaluationResultSizeLimitExceededException());
                        return;
                    }
                } catch (IOException e3) {
                    e = e3;
                    c8265ut.m35006b(new JavaScriptException("Retrieving result failed: " + e.getMessage()));
                    return;
                } catch (UnsupportedOperationException e4) {
                    e = e4;
                    c8265ut.m35006b(new JavaScriptException("Retrieving result failed: " + e.getMessage()));
                    return;
                }
            case 21:
                ((Context) obj2).unbindService((BA0) obj);
                break;
            case 22:
                int i3 = JobInfoSchedulerService.f26907a;
                ((JobInfoSchedulerService) obj2).jobFinished((JobParameters) obj, false);
                break;
            case 23:
                C10754eG0 c10754eG0 = (C10754eG0) obj2;
                C13464ut2 c13464ut2 = (C13464ut2) obj;
                double m29028c = c10754eG0.m29028c(null);
                C2024cZ c2024cZ = c10754eG0.f43981a;
                S92 s92 = c10754eG0.f43983c;
                c10754eG0.f43988h = c10754eG0.m29030e();
                c10754eG0.f43987g = m29028c;
                HashSet hashSet = c10754eG0.f43993m;
                if (!hashSet.contains(c13464ut2)) {
                    c10754eG0.m29027b();
                    T92.m6943b(s92, "KeyboardController::".concat(!c10754eG0.f43988h ? "keyboardDidHide" : "keyboardDidShow"), c10754eG0.m29029d(m29028c));
                    T92.m6942a(s92, c2024cZ.getId(), new IG0(c10754eG0.f43985e, c2024cZ.getId(), IG0.f6253h, m29028c, !c10754eG0.f43988h ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : 1.0d, c10754eG0.f43990j, c10754eG0.f43991k));
                    c10754eG0.f43990j = 0;
                    T92.m6944c(s92, c2024cZ.getId());
                    break;
                } else {
                    c10754eG0.f43990j = 0;
                    c10754eG0.f43992l = null;
                    hashSet.remove(c13464ut2);
                    break;
                }
            case 24:
                LevelPlayNativeAd.m22482a((LevelPlayNativeAd) obj2, (IronSourceError) obj);
                break;
            case 25:
                MaterialButton materialButton = (MaterialButton) obj2;
                int[] iArr = MaterialButton.f27032N;
                ((Runnable) obj).run();
                LinearLayout.LayoutParams layoutParams = materialButton.f27037C;
                if (layoutParams != null) {
                    materialButton.setLayoutParams(layoutParams);
                    materialButton.f27037C = null;
                    materialButton.f27070z = -2.14748365E9f;
                }
                materialButton.requestLayout();
                break;
            case 26:
                ((MaxFullscreenAdImpl) obj2).m13174a((Long) obj);
                break;
            case 27:
                ((MaxFullscreenAdImpl.C2663b) obj2).m13222a((MaxAd) obj);
                break;
            case 28:
                ((MaxFullscreenAdImpl.C2663b) obj2).m13219a((C2586g3) obj);
                break;
            default:
                ((MediationServiceImpl.C2656b) obj2).m13107a((MaxAd) obj);
                break;
        }
    }

    public /* synthetic */ RunnableC1614YN(AbstractC8930Fd0 abstractC8930Fd0, View view, Rect rect) {
        this.f18510a = 2;
        this.f18511b = view;
        this.f18512c = rect;
    }
}

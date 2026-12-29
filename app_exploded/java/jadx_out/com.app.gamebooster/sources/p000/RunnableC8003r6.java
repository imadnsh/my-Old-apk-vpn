package p000;

import android.content.Context;
import android.os.Handler;
import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.AdjustInstance;
import com.adjust.sdk.AdjustThirdPartySharingResult;
import com.adjust.sdk.OnAdidReadListener;
import com.adjust.sdk.OnAttributionReadListener;
import com.adjust.sdk.OnThirdPartySharingSettingsReadListener;
import com.adjust.sdk.SharedPreferencesManager;
import com.adjust.sdk.Util;
import com.app.gamebooster.SoftrouterService;
import com.app.gamebooster.features.overlay.OverlayService;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: r6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC8003r6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f55941a;

    /* renamed from: b */
    public final /* synthetic */ Object f55942b;

    /* renamed from: c */
    public final /* synthetic */ long f55943c;

    /* renamed from: d */
    public final /* synthetic */ Object f55944d;

    /* renamed from: e */
    public final /* synthetic */ Object f55945e;

    public /* synthetic */ RunnableC8003r6(AdjustInstance adjustInstance, Context context, Object obj, long j, int i) {
        this.f55941a = i;
        this.f55944d = adjustInstance;
        this.f55942b = context;
        this.f55945e = obj;
        this.f55943c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object m34972o;
        int i = this.f55941a;
        boolean z = false;
        Object obj = this.f55942b;
        Object obj2 = this.f55944d;
        long j = this.f55943c;
        Object obj3 = this.f55945e;
        switch (i) {
            case 0:
                Context context = (Context) obj;
                AdjustThirdPartySharingResult thirdPartySharingResult = SharedPreferencesManager.getDefaultInstance(context).getThirdPartySharingResult();
                if (thirdPartySharingResult == null) {
                    arrayList = ((AdjustInstance) obj2).cachedThirdPartySharingTimeoutCallbacks;
                    ActivityHandler.queueGetThirdPartySharingSettingsWithTimeout(j, (OnThirdPartySharingSettingsReadListener) obj3, arrayList, context);
                    break;
                } else {
                    new Handler(context.getMainLooper()).post(new RunnableC12605pf0(this, z, thirdPartySharingResult, 18));
                    break;
                }
            case 1:
                Context context2 = (Context) obj;
                String adidFromActivityStateFile = Util.getAdidFromActivityStateFile(context2);
                if (adidFromActivityStateFile == null) {
                    arrayList2 = ((AdjustInstance) obj2).cachedAdidReadTimeoutCallbacks;
                    ActivityHandler.queueGetAdidWithTimeout(j, (OnAdidReadListener) obj3, arrayList2, context2);
                    break;
                } else {
                    new Handler(context2.getMainLooper()).post(new RunnableC12605pf0(this, z, adidFromActivityStateFile, 19));
                    break;
                }
            case 2:
                Context context3 = (Context) obj;
                AdjustAttribution attributionFromAttributionFile = Util.getAttributionFromAttributionFile(context3);
                if (attributionFromAttributionFile == null) {
                    arrayList3 = ((AdjustInstance) obj2).cachedAttributionReadTimeoutCallbacks;
                    ActivityHandler.queueGetAttributionWithTimeout(j, (OnAttributionReadListener) obj3, arrayList3, context3);
                    break;
                } else {
                    new Handler(context3.getMainLooper()).post(new RunnableC12605pf0(this, z, attributionFromAttributionFile, 20));
                    break;
                }
            default:
                OverlayService overlayService = (OverlayService) obj3;
                try {
                    m34972o = Integer.valueOf(SoftrouterService.isSoftrouterStarted());
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                if (m34972o instanceof C11411iI1) {
                    m34972o = 1;
                }
                if (((Number) m34972o).intValue() == 0) {
                    ((InterfaceC13254te0) obj).invoke();
                    int i2 = OverlayService.f26618t;
                    overlayService.m16031f();
                    overlayService.stopSelf();
                    break;
                } else if (System.currentTimeMillis() - j < 8000) {
                    overlayService.f26634q.postDelayed(this, 500L);
                    break;
                } else {
                    ((Function1) obj2).invoke("Could not end connection. Try again.");
                    break;
                }
        }
    }

    public RunnableC8003r6(InterfaceC13254te0 interfaceC13254te0, OverlayService overlayService, long j, Function1 function1) {
        this.f55941a = 3;
        this.f55942b = interfaceC13254te0;
        this.f55945e = overlayService;
        this.f55943c = j;
        this.f55944d = function1;
    }
}

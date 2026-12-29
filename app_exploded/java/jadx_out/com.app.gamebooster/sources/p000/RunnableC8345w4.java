package p000;

import com.adjust.sdk.AdjustThirdPartySharingResult;
import com.adjust.sdk.AdjustTimeoutCallback;
import com.adjust.sdk.OnThirdPartySharingSettingsReadListener;
import com.adjust.sdk.scheduler.TimerOnce;
import java.util.ArrayList;

/* renamed from: w4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC8345w4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f59502a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f59503b;

    /* renamed from: c */
    public final /* synthetic */ AdjustThirdPartySharingResult f59504c;

    public /* synthetic */ RunnableC8345w4(ArrayList arrayList, AdjustThirdPartySharingResult adjustThirdPartySharingResult, int i) {
        this.f59502a = i;
        this.f59503b = arrayList;
        this.f59504c = adjustThirdPartySharingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f59502a) {
            case 0:
                ArrayList arrayList = this.f59503b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    AdjustTimeoutCallback adjustTimeoutCallback = (AdjustTimeoutCallback) obj;
                    if (adjustTimeoutCallback != null) {
                        TimerOnce timeoutTimer = adjustTimeoutCallback.getTimeoutTimer();
                        if (timeoutTimer != null) {
                            timeoutTimer.cancel();
                        }
                        OnThirdPartySharingSettingsReadListener onThirdPartySharingSettingsReadListener = adjustTimeoutCallback.getOnThirdPartySharingSettingsReadListener();
                        if (onThirdPartySharingSettingsReadListener != null) {
                            onThirdPartySharingSettingsReadListener.onThirdPartySharingSettingsRead(this.f59504c);
                        }
                        adjustTimeoutCallback.setOnThirdPartySharingSettingsReadListener(null);
                    }
                }
                break;
            default:
                ArrayList arrayList2 = this.f59503b;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    AdjustTimeoutCallback adjustTimeoutCallback2 = (AdjustTimeoutCallback) obj2;
                    if (adjustTimeoutCallback2 != null) {
                        TimerOnce timeoutTimer2 = adjustTimeoutCallback2.getTimeoutTimer();
                        if (timeoutTimer2 != null) {
                            timeoutTimer2.cancel();
                        }
                        OnThirdPartySharingSettingsReadListener onThirdPartySharingSettingsReadListener2 = adjustTimeoutCallback2.getOnThirdPartySharingSettingsReadListener();
                        if (onThirdPartySharingSettingsReadListener2 != null) {
                            onThirdPartySharingSettingsReadListener2.onThirdPartySharingSettingsRead(this.f59504c);
                        }
                        adjustTimeoutCallback2.setOnThirdPartySharingSettingsReadListener(null);
                    }
                }
                break;
        }
    }
}

package p000;

import com.adjust.sdk.AdjustTimeoutCallback;
import com.adjust.sdk.OnAdidReadListener;
import com.adjust.sdk.scheduler.TimerOnce;
import java.util.ArrayList;

/* renamed from: s4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC8078s4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f56684a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f56685b;

    /* renamed from: c */
    public final /* synthetic */ String f56686c;

    public /* synthetic */ RunnableC8078s4(int i, String str, ArrayList arrayList) {
        this.f56684a = i;
        this.f56685b = arrayList;
        this.f56686c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f56684a) {
            case 0:
                ArrayList arrayList = this.f56685b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    OnAdidReadListener onAdidReadListener = (OnAdidReadListener) obj;
                    if (onAdidReadListener != null) {
                        onAdidReadListener.onAdidRead(this.f56686c);
                    }
                }
                break;
            case 1:
                ArrayList arrayList2 = this.f56685b;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    AdjustTimeoutCallback adjustTimeoutCallback = (AdjustTimeoutCallback) obj2;
                    if (adjustTimeoutCallback != null) {
                        TimerOnce timeoutTimer = adjustTimeoutCallback.getTimeoutTimer();
                        if (timeoutTimer != null) {
                            timeoutTimer.cancel();
                        }
                        OnAdidReadListener onAdidReadListener2 = adjustTimeoutCallback.getOnAdidReadListener();
                        if (onAdidReadListener2 != null) {
                            onAdidReadListener2.onAdidRead(this.f56686c);
                        }
                        adjustTimeoutCallback.setOnAdidReadListener(null);
                    }
                }
                break;
            case 2:
                ArrayList arrayList3 = this.f56685b;
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    OnAdidReadListener onAdidReadListener3 = (OnAdidReadListener) obj3;
                    if (onAdidReadListener3 != null) {
                        onAdidReadListener3.onAdidRead(this.f56686c);
                    }
                }
                break;
            default:
                ArrayList arrayList4 = this.f56685b;
                int size4 = arrayList4.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    AdjustTimeoutCallback adjustTimeoutCallback2 = (AdjustTimeoutCallback) obj4;
                    if (adjustTimeoutCallback2 != null) {
                        TimerOnce timeoutTimer2 = adjustTimeoutCallback2.getTimeoutTimer();
                        if (timeoutTimer2 != null) {
                            timeoutTimer2.cancel();
                        }
                        OnAdidReadListener onAdidReadListener4 = adjustTimeoutCallback2.getOnAdidReadListener();
                        if (onAdidReadListener4 != null) {
                            onAdidReadListener4.onAdidRead(this.f56686c);
                        }
                        adjustTimeoutCallback2.setOnAdidReadListener(null);
                    }
                }
                break;
        }
    }
}

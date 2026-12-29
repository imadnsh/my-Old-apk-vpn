package p000;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import android.view.View;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.ArrayDeque;
import java.util.Random;

/* renamed from: cl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class ChoreographerFrameCallbackC10501cl1 implements Choreographer.FrameCallback {

    /* renamed from: a */
    public final /* synthetic */ int f22759a;

    /* renamed from: b */
    public final /* synthetic */ Object f22760b;

    public /* synthetic */ ChoreographerFrameCallbackC10501cl1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f22759a = 1;
        this.f22760b = context;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.f22759a) {
            case 0:
                Go2 go2 = (Go2) this.f22760b;
                go2.post(new RunnableC12416oV0(go2, 14));
                AbstractC0677K8.f7690s = null;
                return;
            case 1:
                (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC7937q6((Context) this.f22760b, 2), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 2:
                C9999Yy1 c9999Yy1 = (C9999Yy1) this.f22760b;
                synchronized (c9999Yy1.f18938b) {
                    try {
                        c9999Yy1.f18940d = false;
                        int length = c9999Yy1.f18938b.length;
                        for (int i = 0; i < length; i++) {
                            ArrayDeque arrayDeque = c9999Yy1.f18938b[i];
                            int size = arrayDeque.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) arrayDeque.pollFirst();
                                if (frameCallback != null) {
                                    frameCallback.doFrame(j);
                                    c9999Yy1.f18939c--;
                                } else {
                                    AbstractC13498v50.m35062h("ReactNative", "Tried to execute non-existent frame callback");
                                }
                            }
                        }
                        c9999Yy1.m8775a();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52 = (ViewOnLayoutChangeListenerC11541j52) this.f22760b;
                viewOnLayoutChangeListenerC11541j52.f49777k = false;
                viewOnLayoutChangeListenerC11541j52.measure(View.MeasureSpec.makeMeasureSpec(viewOnLayoutChangeListenerC11541j52.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(viewOnLayoutChangeListenerC11541j52.getHeight(), 1073741824));
                viewOnLayoutChangeListenerC11541j52.layout(viewOnLayoutChangeListenerC11541j52.getLeft(), viewOnLayoutChangeListenerC11541j52.getTop(), viewOnLayoutChangeListenerC11541j52.getRight(), viewOnLayoutChangeListenerC11541j52.getBottom());
                return;
        }
    }

    public /* synthetic */ ChoreographerFrameCallbackC10501cl1(Object obj, int i) {
        this.f22759a = i;
        this.f22760b = obj;
    }
}

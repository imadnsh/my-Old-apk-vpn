package p000;

import androidx.media3.common.util.Util;
import com.qmdeve.blurview.BlurNative;
import java.io.Serializable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class ThreadFactoryC2001cD implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ int f22313a;

    /* renamed from: b */
    public final /* synthetic */ Serializable f22314b;

    public /* synthetic */ ThreadFactoryC2001cD(int i, Serializable serializable) {
        this.f22313a = i;
        this.f22314b = serializable;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread lambda$newSingleThreadExecutor$3;
        Thread lambda$newSingleThreadScheduledExecutor$4;
        Thread lambda$static$1;
        switch (this.f22313a) {
            case 0:
                Thread thread = new Thread(runnable, (String) this.f22314b);
                thread.setPriority(10);
                return thread;
            case 1:
                lambda$newSingleThreadExecutor$3 = Util.lambda$newSingleThreadExecutor$3((String) this.f22314b, runnable);
                return lambda$newSingleThreadExecutor$3;
            case 2:
                lambda$newSingleThreadScheduledExecutor$4 = Util.lambda$newSingleThreadScheduledExecutor$4((String) this.f22314b, runnable);
                return lambda$newSingleThreadScheduledExecutor$4;
            default:
                lambda$static$1 = BlurNative.lambda$static$1((AtomicInteger) this.f22314b, runnable);
                return lambda$static$1;
        }
    }
}

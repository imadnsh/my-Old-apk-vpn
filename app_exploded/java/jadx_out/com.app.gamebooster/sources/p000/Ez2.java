package p000;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ez2 implements InterfaceC0907NZ {

    /* renamed from: b */
    public static final Ez2 f3890b = new Ez2();

    /* renamed from: a */
    public Context f3891a;

    @Override // p000.InterfaceC0907NZ
    /* renamed from: a */
    public void mo2046a(AbstractC10369bv2 abstractC10369bv2) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC2001cD(0, "EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0400G7(this, abstractC10369bv2, threadPoolExecutor, 15));
    }
}

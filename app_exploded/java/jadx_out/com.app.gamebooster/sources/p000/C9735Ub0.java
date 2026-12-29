package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: Ub0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9735Ub0 implements InterfaceC0907NZ {

    /* renamed from: a */
    public final Context f15584a;

    /* renamed from: b */
    public final C9681Tb0 f15585b;

    /* renamed from: c */
    public final V81 f15586c;

    /* renamed from: d */
    public final Object f15587d = new Object();

    /* renamed from: e */
    public Handler f15588e;

    /* renamed from: f */
    public ThreadPoolExecutor f15589f;

    /* renamed from: g */
    public ThreadPoolExecutor f15590g;

    /* renamed from: h */
    public AbstractC10369bv2 f15591h;

    public C9735Ub0(Context context, C9681Tb0 c9681Tb0) {
        AbstractC12776qh2.m33656q(context, "Context cannot be null");
        this.f15584a = context.getApplicationContext();
        this.f15585b = c9681Tb0;
        this.f15586c = C9789Vb0.f16357d;
    }

    @Override // p000.InterfaceC0907NZ
    /* renamed from: a */
    public final void mo2046a(AbstractC10369bv2 abstractC10369bv2) {
        synchronized (this.f15587d) {
            this.f15591h = abstractC10369bv2;
        }
        synchronized (this.f15587d) {
            try {
                if (this.f15591h == null) {
                    return;
                }
                if (this.f15589f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC2001cD(0, "emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f15590g = threadPoolExecutor;
                    this.f15589f = threadPoolExecutor;
                }
                this.f15589f.execute(new RunnableC1027PP(this, 15));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m7360b() {
        synchronized (this.f15587d) {
            try {
                this.f15591h = null;
                Handler handler = this.f15588e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f15588e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f15590g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f15589f = null;
                this.f15590g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final C12922rc0 m7361c() {
        try {
            V81 v81 = this.f15586c;
            Context context = this.f15584a;
            C9681Tb0 c9681Tb0 = this.f15585b;
            v81.getClass();
            Object[] objArr = {c9681Tb0};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            C12759qc0 m6745a = AbstractC9627Sb0.m6745a(context, Collections.unmodifiableList(arrayList));
            int i = m6745a.f55692a;
            if (i != 0) {
                throw new RuntimeException(GD0.m2526h(i, "fetchFonts failed (", ")"));
            }
            C12922rc0[] c12922rc0Arr = (C12922rc0[]) m6745a.f55693b.get(0);
            if (c12922rc0Arr == null || c12922rc0Arr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c12922rc0Arr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}

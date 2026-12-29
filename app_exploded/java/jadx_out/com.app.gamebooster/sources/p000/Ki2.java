package p000;

import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Ki2 implements LifecycleEventListener {

    /* renamed from: a */
    public final ReactApplicationContext f8139a;

    /* renamed from: b */
    public final C11599jV0 f8140b;

    /* renamed from: c */
    public final Handler f8141c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public final RunnableC10740eA1 f8142d = new RunnableC10740eA1(this, 26);

    /* renamed from: e */
    public C1465W4 f8143e;

    /* renamed from: f */
    public Integer f8144f;

    public Ki2(ReactApplicationContext reactApplicationContext, C11599jV0 c11599jV0) {
        this.f8139a = reactApplicationContext;
        this.f8140b = c11599jV0;
    }

    /* renamed from: a */
    public final void m4169a() {
        int m7228A = U51.m7228A(this.f8139a);
        Integer num = this.f8144f;
        if (num != null && num.intValue() == m7228A) {
            return;
        }
        this.f8144f = Integer.valueOf(m7228A);
        this.f8140b.invoke(Integer.valueOf(m7228A));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        this.f8141c.removeCallbacks(this.f8142d);
        m4169a();
    }
}

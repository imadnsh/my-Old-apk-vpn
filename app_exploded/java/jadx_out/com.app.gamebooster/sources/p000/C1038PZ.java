package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.DefaultLifecycleObserver;

/* renamed from: PZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1038PZ implements DefaultLifecycleObserver {

    /* renamed from: a */
    public final /* synthetic */ HN0 f11656a;

    public C1038PZ(EmojiCompatInitializer emojiCompatInitializer, HN0 hn0) {
        this.f11656a = hn0;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(XN0 xn0) {
        (Build.VERSION.SDK_INT >= 28 ? AbstractC6418dD.m28799a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC1172RZ(0), 500L);
        this.f11656a.mo3079b(this);
    }
}

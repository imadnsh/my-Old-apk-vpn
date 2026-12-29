package p000;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.ProcessLifecycleOwner;

/* renamed from: ks1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11827ks1 extends AbstractC11524j00 {
    final /* synthetic */ ProcessLifecycleOwner this$0;

    /* renamed from: ks1$a */
    public static final class C7563a extends AbstractC11524j00 {
        final /* synthetic */ ProcessLifecycleOwner this$0;

        public C7563a(ProcessLifecycleOwner processLifecycleOwner) {
            this.this$0 = processLifecycleOwner;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
            this.this$0.m10056a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
            ProcessLifecycleOwner processLifecycleOwner = this.this$0;
            int i = processLifecycleOwner.f21153a + 1;
            processLifecycleOwner.f21153a = i;
            if (i == 1 && processLifecycleOwner.f21156d) {
                processLifecycleOwner.f21158f.m8953e(EN0.ON_START);
                processLifecycleOwner.f21156d = false;
            }
        }
    }

    public C11827ks1(ProcessLifecycleOwner processLifecycleOwner) {
        this.this$0 = processLifecycleOwner;
    }

    @Override // p000.AbstractC11524j00, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC10379bz0.m10865q(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i = FragmentC11246hH1.f46206b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            AbstractC10379bz0.m10863o(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((FragmentC11246hH1) findFragmentByTag).f46207a = this.this$0.f21160h;
        }
    }

    @Override // p000.AbstractC11524j00, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i = processLifecycleOwner.f21154b - 1;
        processLifecycleOwner.f21154b = i;
        if (i == 0) {
            Handler handler = processLifecycleOwner.f21157e;
            AbstractC10379bz0.m10862n(handler);
            handler.postDelayed(processLifecycleOwner.f21159g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC0572Ig.m3644v(activity, new C7563a(this.this$0));
    }

    @Override // p000.AbstractC11524j00, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i = processLifecycleOwner.f21153a - 1;
        processLifecycleOwner.f21153a = i;
        if (i == 0 && processLifecycleOwner.f21155c) {
            processLifecycleOwner.f21158f.m8953e(EN0.ON_STOP);
            processLifecycleOwner.f21156d = true;
        }
    }
}

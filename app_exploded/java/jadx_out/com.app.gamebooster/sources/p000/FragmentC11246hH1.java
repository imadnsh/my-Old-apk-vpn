package p000;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m32050d2 = {"LhH1;", "Landroid/app/Fragment;", "<init>", "()V", "ty2", "a", "fH1", "lifecycle-runtime_release"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: hH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class FragmentC11246hH1 extends Fragment {

    /* renamed from: b */
    public static final /* synthetic */ int f46206b = 0;

    /* renamed from: a */
    public C13316ty2 f46207a;

    /* renamed from: hH1$a */
    public static final class C6684a implements Application.ActivityLifecycleCallbacks {
        public static final C11083gH1 Companion = new C11083gH1();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            AbstractC10379bz0.m10865q(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new C6684a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            AbstractC10379bz0.m10865q(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            AbstractC10379bz0.m10865q(activity, "activity");
            int i = FragmentC11246hH1.f46206b;
            AbstractC10920fH1.m29416a(activity, EN0.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
            int i = FragmentC11246hH1.f46206b;
            AbstractC10920fH1.m29416a(activity, EN0.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
            int i = FragmentC11246hH1.f46206b;
            AbstractC10920fH1.m29416a(activity, EN0.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
            int i = FragmentC11246hH1.f46206b;
            AbstractC10920fH1.m29416a(activity, EN0.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
            int i = FragmentC11246hH1.f46206b;
            AbstractC10920fH1.m29416a(activity, EN0.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
            int i = FragmentC11246hH1.f46206b;
            AbstractC10920fH1.m29416a(activity, EN0.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            AbstractC10379bz0.m10865q(activity, "activity");
            AbstractC10379bz0.m10865q(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AbstractC10379bz0.m10865q(activity, "activity");
        }
    }

    /* renamed from: a */
    public final void m29991a(EN0 en0) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            AbstractC10379bz0.m10864p(activity, "getActivity(...)");
            AbstractC10920fH1.m29416a(activity, en0);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m29991a(EN0.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m29991a(EN0.ON_DESTROY);
        this.f46207a = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m29991a(EN0.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C13316ty2 c13316ty2 = this.f46207a;
        if (c13316ty2 != null) {
            ((ProcessLifecycleOwner) c13316ty2.f58126a).m10056a();
        }
        m29991a(EN0.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C13316ty2 c13316ty2 = this.f46207a;
        if (c13316ty2 != null) {
            ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) c13316ty2.f58126a;
            int i = processLifecycleOwner.f21153a + 1;
            processLifecycleOwner.f21153a = i;
            if (i == 1 && processLifecycleOwner.f21156d) {
                processLifecycleOwner.f21158f.m8953e(EN0.ON_START);
                processLifecycleOwner.f21156d = false;
            }
        }
        m29991a(EN0.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m29991a(EN0.ON_STOP);
    }
}

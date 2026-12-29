package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C0495HS;
import p000.C11827ks1;
import p000.C12994s00;
import p000.EN0;
import p000.InterfaceC12327nw0;
import p000.LN0;
import p000.MN0;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lnw0;", "LXN0;", "<init>", "()V", "lifecycle-process_release"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ProcessLifecycleInitializer implements InterfaceC12327nw0 {
    @Override // p000.InterfaceC12327nw0
    public final Object create(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        C0495HS m3153F = C0495HS.m3153F(context);
        AbstractC10379bz0.m10864p(m3153F, "getInstance(...)");
        if (!((HashSet) m3153F.f5794b).contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!MN0.f9305a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            AbstractC10379bz0.m10863o(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new LN0());
        }
        ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f21152i;
        processLifecycleOwner.getClass();
        processLifecycleOwner.f21157e = new Handler();
        processLifecycleOwner.f21158f.m8953e(EN0.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC10379bz0.m10863o(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C11827ks1(processLifecycleOwner));
        return processLifecycleOwner;
    }

    @Override // p000.InterfaceC12327nw0
    public final List dependencies() {
        return C12994s00.f56619a;
    }
}

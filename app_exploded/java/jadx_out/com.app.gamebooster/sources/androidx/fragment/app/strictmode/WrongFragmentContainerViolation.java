package androidx.fragment.app.strictmode;

import android.view.ViewGroup;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Landroidx/fragment/app/strictmode/WrongFragmentContainerViolation;", "Landroidx/fragment/app/strictmode/Violation;", "fragment_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class WrongFragmentContainerViolation extends Violation {

    /* renamed from: b */
    public final ViewGroup f21022b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrongFragmentContainerViolation(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, ViewGroup viewGroup) {
        super(abstractComponentCallbacksC1822o, "Attempting to add fragment " + abstractComponentCallbacksC1822o + " to container " + viewGroup + " which is not a FragmentContainerView");
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, "fragment");
        this.f21022b = viewGroup;
    }
}

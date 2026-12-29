package p000;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: lZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11934lZ1 extends AbstractComponentCallbacksC1822o {

    /* renamed from: a */
    public final C11119gZ1 f51645a;

    /* renamed from: b */
    public C9229Kr1 f51646b;

    /* renamed from: c */
    public boolean f51647c;

    public C11934lZ1(C11119gZ1 c11119gZ1) {
        AbstractC10379bz0.m10865q(c11119gZ1, "stackScreen");
        this.f51645a = c11119gZ1;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f51646b = new C9229Kr1(this, this.f51645a);
        C9741Ud1 onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        C9229Kr1 c9229Kr1 = this.f51646b;
        if (c9229Kr1 == null) {
            throw new IllegalStateException("[RNScreens] Attempt to require nullish OnBackPressedCallback");
        }
        onBackPressedDispatcher.getClass();
        onBackPressedDispatcher.m7370b(c9229Kr1);
        setAllowEnterTransitionOverlap(true);
        setAllowReturnTransitionOverlap(true);
        setEnterTransition(new NV1(5));
        setExitTransition(new NV1(3));
        setReturnTransition(new NV1(5));
        setReenterTransition(new NV1(3));
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC10379bz0.m10865q(layoutInflater, "inflater");
        return this.f51645a;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onDestroy() {
        super.onDestroy();
        C11119gZ1 c11119gZ1 = this.f51645a;
        if (c11119gZ1.getActivityMode() == EnumC10793eZ1.f44235b) {
            c11119gZ1.setNativelyDismissed$react_native_screens_release(true);
        }
        C11771kZ1 eventEmitter$react_native_screens_release = c11119gZ1.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) eventEmitter$react_native_screens_release.f57989c).mo85g(new C11608jZ1(LV1.m4349E((ReactContext) eventEmitter$react_native_screens_release.f57988b), eventEmitter$react_native_screens_release.f57987a, c11119gZ1.f45654c));
        C9229Kr1 c9229Kr1 = this.f51646b;
        if (c9229Kr1 == null) {
            throw new IllegalStateException("[RNScreens] Attempt to require nullish OnBackPressedCallback");
        }
        c9229Kr1.remove();
        this.f51646b = null;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onViewCreated(View view, Bundle bundle) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onViewCreated(view, bundle);
        XN0 viewLifecycleOwner = getViewLifecycleOwner();
        AbstractC10379bz0.m10864p(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C11119gZ1 c11119gZ1 = this.f51645a;
        c11119gZ1.getClass();
        new C11077gE1(viewLifecycleOwner.getLifecycle(), c11119gZ1.getEventEmitter$react_native_screens_release());
    }
}

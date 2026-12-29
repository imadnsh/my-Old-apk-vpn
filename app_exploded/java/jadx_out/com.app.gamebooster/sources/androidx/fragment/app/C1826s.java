package androidx.fragment.app;

import android.view.View;
import android.view.Window;
import p000.AbstractC10476cd0;
import p000.AbstractC1206S4;
import p000.C13286to2;
import p000.C9741Ud1;
import p000.EL1;
import p000.HL1;
import p000.HN0;
import p000.InterfaceC0082BE;
import p000.InterfaceC10970fe1;
import p000.InterfaceC11133ge1;
import p000.InterfaceC12439oe1;
import p000.InterfaceC1269T4;
import p000.InterfaceC12762qd0;
import p000.InterfaceC12914rZ0;
import p000.InterfaceC13449uo2;
import p000.InterfaceC9795Vd1;
import p000.InterfaceC9903Xd1;
import p000.JZ0;

/* renamed from: androidx.fragment.app.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1826s extends AbstractC10476cd0 implements InterfaceC9903Xd1, InterfaceC12439oe1, InterfaceC10970fe1, InterfaceC11133ge1, InterfaceC13449uo2, InterfaceC9795Vd1, InterfaceC1269T4, HL1, InterfaceC12762qd0, InterfaceC12914rZ0 {

    /* renamed from: e */
    public final /* synthetic */ FragmentActivity f21019e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1826s(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f21019e = fragmentActivity;
    }

    @Override // p000.InterfaceC12762qd0
    /* renamed from: a */
    public final void mo9837a(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        this.f21019e.onAttachFragment(abstractComponentCallbacksC1822o);
    }

    @Override // p000.InterfaceC12914rZ0
    public final void addMenuProvider(JZ0 jz0) {
        this.f21019e.addMenuProvider(jz0);
    }

    @Override // p000.InterfaceC9903Xd1
    public final void addOnConfigurationChangedListener(InterfaceC0082BE interfaceC0082BE) {
        this.f21019e.addOnConfigurationChangedListener(interfaceC0082BE);
    }

    @Override // p000.InterfaceC10970fe1
    public final void addOnMultiWindowModeChangedListener(InterfaceC0082BE interfaceC0082BE) {
        this.f21019e.addOnMultiWindowModeChangedListener(interfaceC0082BE);
    }

    @Override // p000.InterfaceC11133ge1
    public final void addOnPictureInPictureModeChangedListener(InterfaceC0082BE interfaceC0082BE) {
        this.f21019e.addOnPictureInPictureModeChangedListener(interfaceC0082BE);
    }

    @Override // p000.InterfaceC12439oe1
    public final void addOnTrimMemoryListener(InterfaceC0082BE interfaceC0082BE) {
        this.f21019e.addOnTrimMemoryListener(interfaceC0082BE);
    }

    @Override // p000.AbstractC10150ad0
    /* renamed from: b */
    public final View mo9302b(int i) {
        return this.f21019e.findViewById(i);
    }

    @Override // p000.AbstractC10150ad0
    /* renamed from: c */
    public final boolean mo9303c() {
        Window window = this.f21019e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // p000.InterfaceC1269T4
    public final AbstractC1206S4 getActivityResultRegistry() {
        return this.f21019e.getActivityResultRegistry();
    }

    @Override // p000.XN0
    public final HN0 getLifecycle() {
        return this.f21019e.mFragmentLifecycleRegistry;
    }

    @Override // p000.InterfaceC9795Vd1
    public final C9741Ud1 getOnBackPressedDispatcher() {
        return this.f21019e.getOnBackPressedDispatcher();
    }

    @Override // p000.HL1
    public final EL1 getSavedStateRegistry() {
        return this.f21019e.getSavedStateRegistry();
    }

    @Override // p000.InterfaceC13449uo2
    public final C13286to2 getViewModelStore() {
        return this.f21019e.getViewModelStore();
    }

    @Override // p000.InterfaceC12914rZ0
    public final void removeMenuProvider(JZ0 jz0) {
        this.f21019e.removeMenuProvider(jz0);
    }

    @Override // p000.InterfaceC9903Xd1
    public final void removeOnConfigurationChangedListener(InterfaceC0082BE interfaceC0082BE) {
        this.f21019e.removeOnConfigurationChangedListener(interfaceC0082BE);
    }

    @Override // p000.InterfaceC10970fe1
    public final void removeOnMultiWindowModeChangedListener(InterfaceC0082BE interfaceC0082BE) {
        this.f21019e.removeOnMultiWindowModeChangedListener(interfaceC0082BE);
    }

    @Override // p000.InterfaceC11133ge1
    public final void removeOnPictureInPictureModeChangedListener(InterfaceC0082BE interfaceC0082BE) {
        this.f21019e.removeOnPictureInPictureModeChangedListener(interfaceC0082BE);
    }

    @Override // p000.InterfaceC12439oe1
    public final void removeOnTrimMemoryListener(InterfaceC0082BE interfaceC0082BE) {
        this.f21019e.removeOnTrimMemoryListener(interfaceC0082BE);
    }
}

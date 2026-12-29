package p000;

import android.util.Log;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: Kr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9229Kr1 extends AbstractC9309Md1 implements PN0, InterfaceC9283Lr1 {

    /* renamed from: a */
    public final C11119gZ1 f8236a;

    /* renamed from: b */
    public boolean f8237b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9229Kr1(C11934lZ1 c11934lZ1, C11119gZ1 c11119gZ1) {
        super(false);
        AbstractC10379bz0.m10865q(c11119gZ1, "screen");
        this.f8236a = c11119gZ1;
        this.f8237b = false;
        c11934lZ1.getLifecycle().mo3078a(this);
    }

    /* renamed from: a */
    public final void m4201a() {
        boolean z = false;
        if (this.f8237b) {
            C11119gZ1 c11119gZ1 = this.f8236a;
            if (((Boolean) c11119gZ1.f45653b.getValue(c11119gZ1, C11119gZ1.f45651i[0])).booleanValue()) {
                z = true;
            }
        }
        setEnabled(z);
    }

    @Override // p000.AbstractC9309Md1
    public final void handleOnBackPressed() {
        C11119gZ1 c11119gZ1 = this.f8236a;
        Log.i("RNScreens", "PreventNativeDismissCallback called for screen " + c11119gZ1.getScreenKey());
        C11771kZ1 eventEmitter$react_native_screens_release = c11119gZ1.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) eventEmitter$react_native_screens_release.f57989c).mo85g(new C11445iZ1(LV1.m4349E((ReactContext) eventEmitter$react_native_screens_release.f57988b), "topNativeDismissPrevented", eventEmitter$react_native_screens_release.f57987a, "onNativeDismissPrevented"));
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        int i = AbstractC9175Jr1.f7471a[en0.ordinal()];
        C11119gZ1 c11119gZ1 = this.f8236a;
        if (i == 1) {
            c11119gZ1.m29798x782099e8(this);
            return;
        }
        if (i == 2) {
            m4201a();
            return;
        }
        if (i == 3) {
            setEnabled(false);
        } else {
            if (i != 4) {
                return;
            }
            xn0.getLifecycle().mo3079b(this);
            c11119gZ1.m29798x782099e8(null);
        }
    }
}

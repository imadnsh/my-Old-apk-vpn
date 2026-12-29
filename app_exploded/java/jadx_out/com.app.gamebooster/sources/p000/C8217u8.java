package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: u8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8217u8 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f58213i;

    /* renamed from: j */
    public final /* synthetic */ AndroidComposeView f58214j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8217u8(AndroidComposeView androidComposeView, int i) {
        super(0);
        this.f58213i = i;
        this.f58214j = androidComposeView;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int actionMasked;
        C7656m8 c7656m8;
        switch (this.f58213i) {
            case 0:
                AndroidComposeView androidComposeView = this.f58214j;
                MotionEvent motionEvent = androidComposeView.f20769u0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    androidComposeView.f20771v0 = SystemClock.uptimeMillis();
                    androidComposeView.post(androidComposeView.f20696A0);
                }
                return Ti2.f14964a;
            default:
                c7656m8 = this.f58214j.get_viewTreeOwners();
                return c7656m8;
        }
    }
}

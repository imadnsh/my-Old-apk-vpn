package p000;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* renamed from: kN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7530kN extends AudioTrack$StreamEventCallback {

    /* renamed from: a */
    public final /* synthetic */ C7603lN f50790a;

    public C7530kN(C7603lN c7603lN) {
        this.f50790a = c7603lN;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        C7671mN c7671mN;
        K71 k71;
        SG1 sg1;
        if (audioTrack.equals(this.f50790a.f51523c.f52436w) && (k71 = (c7671mN = this.f50790a.f51523c).f52432s) != null && c7671mN.f52400Y && (sg1 = ((LX0) k71.f7670b).f15492F) != null) {
            sg1.onWakeup();
        }
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        if (audioTrack.equals(this.f50790a.f51523c.f52436w)) {
            this.f50790a.f51523c.f52399X = true;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        C7671mN c7671mN;
        K71 k71;
        SG1 sg1;
        if (audioTrack.equals(this.f50790a.f51523c.f52436w) && (k71 = (c7671mN = this.f50790a.f51523c).f52432s) != null && c7671mN.f52400Y && (sg1 = ((LX0) k71.f7670b).f15492F) != null) {
            sg1.onWakeup();
        }
    }
}

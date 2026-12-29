package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import p000.C10900f91;
import p000.ChoreographerFrameCallbackC10501cl1;
import p000.InterfaceC12327nw0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class ProfileInstallerInitializer implements InterfaceC12327nw0 {
    @Override // p000.InterfaceC12327nw0
    public final Object create(Context context) {
        Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC10501cl1(this, context.getApplicationContext()));
        return new C10900f91();
    }

    @Override // p000.InterfaceC12327nw0
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}

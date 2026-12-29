package org.reactnative.maskedview;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import p000.C11350hw1;
import p000.InterfaceC13680wB1;
import p000.S92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class RNCMaskedViewManager extends ViewGroupManager<C11350hw1> {
    private static final String REACT_CLASS = "RNCMaskedView";

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @InterfaceC13680wB1(name = "androidRenderingMode")
    public void setAndroidRenderingMode(C11350hw1 c11350hw1, String str) {
        if (str != null) {
            c11350hw1.setRenderingMode(str);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C11350hw1 createViewInstance(S92 s92) {
        C11350hw1 c11350hw1 = new C11350hw1(s92);
        c11350hw1.f46710a = null;
        c11350hw1.f46711b = false;
        c11350hw1.f46714e = 2;
        c11350hw1.f46712c = new Paint(1);
        c11350hw1.f46713d = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        return c11350hw1;
    }
}

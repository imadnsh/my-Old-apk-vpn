package com.ironsource.adqualitysdk.sdk.p016i;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ἲ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4620 implements InterfaceC3858k1 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4533 f33557;

    public C4620(C4533 c4533) {
        this.f33557 = c4533;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3858k1
    /* renamed from: ﾇ */
    public final void mo20512(View view) {
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3858k1
    /* renamed from: ﾒ */
    public final void mo20513(View view) {
        boolean z;
        C4869 m21078 = C4869.m21078();
        synchronized (m21078) {
            z = m21078.f34412;
        }
        if (z) {
            this.f33557.m20876();
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getContext() instanceof Activity) {
                ViewGroup viewGroup2 = (ViewGroup) ((Activity) viewGroup.getContext()).findViewById(R.id.content);
                this.f33557.getClass();
                if (viewGroup2 != null) {
                    ViewGroup viewGroup3 = viewGroup2;
                    while (true) {
                        if (viewGroup2 != null) {
                            ViewParent parent = viewGroup2.getParent();
                            if (parent != viewGroup) {
                                if (!(parent instanceof ViewGroup)) {
                                    break;
                                }
                                viewGroup3 = viewGroup2;
                                viewGroup2 = (ViewGroup) parent;
                            } else if (viewGroup3 != viewGroup2) {
                                viewGroup = viewGroup3;
                            }
                        } else {
                            break;
                        }
                    }
                    viewGroup = viewGroup2;
                }
            }
            C4533 c4533 = this.f33557;
            c4533.getClass();
            C4533.m20875(c4533, viewGroup, new ViewOnLayoutChangeListenerC4602(c4533, viewGroup));
        }
    }
}

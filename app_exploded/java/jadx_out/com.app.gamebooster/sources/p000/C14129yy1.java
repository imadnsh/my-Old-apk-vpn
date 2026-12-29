package p000;

import android.app.Activity;
import android.os.Bundle;

/* renamed from: yy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14129yy1 extends C11359hz1 {

    /* renamed from: i */
    public final /* synthetic */ int f61526i = 1;

    /* renamed from: j */
    public final /* synthetic */ C14291zy1 f61527j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14129yy1(C14291zy1 c14291zy1, Activity activity, UA1 ua1, Bundle bundle, boolean z) {
        super(activity, ua1, bundle, z);
        this.f61527j = c14291zy1;
    }

    @Override // p000.C11359hz1
    /* renamed from: a */
    public final EB1 mo30153a() {
        switch (this.f61526i) {
            case 0:
                EB1 createRootView = this.f61527j.createRootView();
                if (createRootView == null) {
                    break;
                }
                break;
            default:
                EB1 createRootView2 = ((C9513Py1) this.f61527j).createRootView();
                if (createRootView2 == null) {
                    break;
                }
                break;
        }
        return super.mo30153a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14129yy1(Bundle bundle, C9513Py1 c9513Py1, Activity activity, UA1 ua1, boolean z) {
        super(activity, ua1, bundle, z);
        this.f61527j = c9513Py1;
    }
}

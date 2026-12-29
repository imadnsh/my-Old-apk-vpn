package p000;

import android.view.View;
import android.widget.Magnifier;

/* renamed from: zo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14261zo1 implements InterfaceC13937xo1 {

    /* renamed from: b */
    public static final C14261zo1 f62034b = new C14261zo1(0);

    /* renamed from: c */
    public static final C14261zo1 f62035c = new C14261zo1(1);

    /* renamed from: a */
    public final /* synthetic */ int f62036a;

    public /* synthetic */ C14261zo1(int i) {
        this.f62036a = i;
    }

    @Override // p000.InterfaceC13937xo1
    /* renamed from: a */
    public final InterfaceC13774wo1 mo35860a(View view, InterfaceC2015cR interfaceC2015cR) {
        switch (this.f62036a) {
            case 0:
                return new C14099yo1(new Magnifier(view));
            default:
                return new C8683Ao1(new Magnifier(view));
        }
    }

    @Override // p000.InterfaceC13937xo1
    /* renamed from: b */
    public final boolean mo35861b() {
        switch (this.f62036a) {
            case 0:
                return false;
            default:
                return true;
        }
    }
}

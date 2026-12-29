package p000;

import com.facebook.react.bridge.Callback;
import com.facebook.react.uimanager.NoSuchNativeViewException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Vh2 implements InterfaceC10167ai2 {

    /* renamed from: a */
    public final /* synthetic */ int f16445a;

    /* renamed from: b */
    public final int f16446b;

    /* renamed from: c */
    public final Callback f16447c;

    /* renamed from: d */
    public final /* synthetic */ C10820ei2 f16448d;

    public /* synthetic */ Vh2(C10820ei2 c10820ei2, int i, Callback callback, int i2) {
        this.f16445a = i2;
        this.f16448d = c10820ei2;
        this.f16446b = i;
        this.f16447c = callback;
    }

    @Override // p000.InterfaceC10167ai2
    public final void execute() {
        switch (this.f16445a) {
            case 0:
                Callback callback = this.f16447c;
                C10820ei2 c10820ei2 = this.f16448d;
                try {
                    c10820ei2.f44313b.measureInWindow(this.f16446b, c10820ei2.f44312a);
                    callback.invoke(Float.valueOf(AbstractC13263th0.m34702W(r1[0])), Float.valueOf(AbstractC13263th0.m34702W(r1[1])), Float.valueOf(AbstractC13263th0.m34702W(r1[2])), Float.valueOf(AbstractC13263th0.m34702W(r1[3])));
                    break;
                } catch (NoSuchNativeViewException unused) {
                    callback.invoke(new Object[0]);
                    return;
                }
            default:
                Callback callback2 = this.f16447c;
                C10820ei2 c10820ei22 = this.f16448d;
                try {
                    c10820ei22.f44313b.measure(this.f16446b, c10820ei22.f44312a);
                    callback2.invoke(0, 0, Float.valueOf(AbstractC13263th0.m34702W(r3[2])), Float.valueOf(AbstractC13263th0.m34702W(r3[3])), Float.valueOf(AbstractC13263th0.m34702W(r3[0])), Float.valueOf(AbstractC13263th0.m34702W(r3[1])));
                    break;
                } catch (NoSuchNativeViewException unused2) {
                    callback2.invoke(new Object[0]);
                }
        }
    }
}

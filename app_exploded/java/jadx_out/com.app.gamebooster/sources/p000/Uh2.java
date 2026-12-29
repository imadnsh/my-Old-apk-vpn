package p000;

import com.facebook.react.bridge.Callback;
import com.facebook.react.uimanager.IllegalViewOperationException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Uh2 implements InterfaceC10167ai2 {

    /* renamed from: a */
    public final int f15653a;

    /* renamed from: b */
    public final float f15654b;

    /* renamed from: c */
    public final float f15655c;

    /* renamed from: d */
    public final Callback f15656d;

    /* renamed from: e */
    public final /* synthetic */ C10820ei2 f15657e;

    public Uh2(C10820ei2 c10820ei2, int i, float f, float f2, Callback callback) {
        this.f15657e = c10820ei2;
        this.f15653a = i;
        this.f15654b = f;
        this.f15655c = f2;
        this.f15656d = callback;
    }

    @Override // p000.InterfaceC10167ai2
    public final void execute() {
        int i = this.f15653a;
        Callback callback = this.f15656d;
        C10820ei2 c10820ei2 = this.f15657e;
        try {
            N61 n61 = c10820ei2.f44313b;
            N61 n612 = c10820ei2.f44313b;
            int[] iArr = c10820ei2.f44312a;
            n61.measure(i, iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            int findTargetTagForTouch = n612.findTargetTagForTouch(i, this.f15654b, this.f15655c);
            try {
                n612.measure(findTargetTagForTouch, iArr);
                callback.invoke(Integer.valueOf(findTargetTagForTouch), Float.valueOf(AbstractC13263th0.m34702W(iArr[0] - f)), Float.valueOf(AbstractC13263th0.m34702W(iArr[1] - f2)), Float.valueOf(AbstractC13263th0.m34702W(iArr[2])), Float.valueOf(AbstractC13263th0.m34702W(iArr[3])));
            } catch (IllegalViewOperationException unused) {
                callback.invoke(new Object[0]);
            }
        } catch (IllegalViewOperationException unused2) {
            callback.invoke(new Object[0]);
        }
    }
}

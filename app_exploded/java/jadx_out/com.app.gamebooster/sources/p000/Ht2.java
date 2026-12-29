package p000;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class Ht2 extends Gt2 {
    public Ht2(Qt2 qt2, WindowInsets windowInsets) {
        super(qt2, windowInsets);
    }

    @Override // p000.Mt2
    /* renamed from: a */
    public Qt2 mo3331a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.f4611c.consumeDisplayCutout();
        return Qt2.m6113g(null, consumeDisplayCutout);
    }

    @Override // p000.Ft2, p000.Mt2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ht2)) {
            return false;
        }
        Ht2 ht2 = (Ht2) obj;
        return Objects.equals(this.f4611c, ht2.f4611c) && Objects.equals(this.f4615g, ht2.f4615g) && Ft2.m2438C(this.f4616h, ht2.f4616h);
    }

    @Override // p000.Mt2
    /* renamed from: f */
    public C0706KU mo3332f() {
        DisplayCutout displayCutout;
        displayCutout = this.f4611c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0706KU(displayCutout);
    }

    @Override // p000.Mt2
    public int hashCode() {
        return this.f4611c.hashCode();
    }

    public Ht2(Qt2 qt2, Ht2 ht2) {
        super(qt2, ht2);
    }
}

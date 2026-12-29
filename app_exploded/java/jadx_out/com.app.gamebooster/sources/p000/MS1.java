package p000;

import java.util.Arrays;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MS1 implements InterfaceC1604YE {

    /* renamed from: a */
    public final String f9361a;

    /* renamed from: b */
    public final List f9362b;

    /* renamed from: c */
    public final boolean f9363c;

    public MS1(String str, List list, boolean z) {
        this.f9361a = str;
        this.f9362b = list;
        this.f9363c = z;
    }

    @Override // p000.InterfaceC1604YE
    /* renamed from: a */
    public final InterfaceC0278EE mo4126a(IU0 iu0, C13393uU0 c13393uU0, AbstractC8526ym abstractC8526ym) {
        return new C0821ME(iu0, abstractC8526ym, this, c13393uU0);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f9361a + "' Shapes: " + Arrays.toString(this.f9362b.toArray()) + '}';
    }
}

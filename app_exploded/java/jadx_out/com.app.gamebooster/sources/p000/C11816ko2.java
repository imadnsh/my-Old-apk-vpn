package p000;

import android.content.Context;
import java.lang.reflect.Method;

/* renamed from: ko2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11816ko2 extends AbstractC11979lo2 {

    /* renamed from: i */
    public final float f51156i;

    public C11816ko2(InterfaceC13680wB1 interfaceC13680wB1, Method method, float f) {
        super(interfaceC13680wB1, "number", method);
        this.f51156i = f;
    }

    @Override // p000.AbstractC11979lo2
    /* renamed from: a */
    public final Object mo29842a(Context context, Object obj) {
        return Float.valueOf(obj == null ? this.f51156i : ((Double) obj).floatValue());
    }

    public C11816ko2(InterfaceC13843xB1 interfaceC13843xB1, Method method, int i, float f) {
        super(interfaceC13843xB1, "number", method, i);
        this.f51156i = f;
    }
}

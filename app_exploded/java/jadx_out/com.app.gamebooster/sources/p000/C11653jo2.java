package p000;

import android.content.Context;
import java.lang.reflect.Method;

/* renamed from: jo2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11653jo2 extends AbstractC11979lo2 {

    /* renamed from: i */
    public final double f50380i;

    public C11653jo2(InterfaceC13680wB1 interfaceC13680wB1, Method method, double d) {
        super(interfaceC13680wB1, "number", method);
        this.f50380i = d;
    }

    @Override // p000.AbstractC11979lo2
    /* renamed from: a */
    public final Object mo29842a(Context context, Object obj) {
        return Double.valueOf(obj == null ? this.f50380i : ((Double) obj).doubleValue());
    }

    public C11653jo2(InterfaceC13843xB1 interfaceC13843xB1, Method method, int i, double d) {
        super(interfaceC13843xB1, "number", method, i);
        this.f50380i = d;
    }
}

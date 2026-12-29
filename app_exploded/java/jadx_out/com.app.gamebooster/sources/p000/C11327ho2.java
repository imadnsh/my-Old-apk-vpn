package p000;

import android.content.Context;
import java.lang.reflect.Method;

/* renamed from: ho2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11327ho2 extends AbstractC11979lo2 {

    /* renamed from: i */
    public final boolean f46611i;

    public C11327ho2(InterfaceC13680wB1 interfaceC13680wB1, Method method, boolean z) {
        super(interfaceC13680wB1, "boolean", method);
        this.f46611i = z;
    }

    @Override // p000.AbstractC11979lo2
    /* renamed from: a */
    public final Object mo29842a(Context context, Object obj) {
        return obj == null ? this.f46611i : ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
    }
}

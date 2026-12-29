package p000;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import java.lang.reflect.Method;

/* renamed from: io2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11490io2 extends AbstractC11979lo2 {

    /* renamed from: i */
    public final /* synthetic */ int f49541i;

    /* renamed from: j */
    public final int f49542j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11490io2(InterfaceC13680wB1 interfaceC13680wB1, Method method, int i, int i2) {
        super(interfaceC13680wB1, "mixed", method);
        this.f49541i = i2;
        switch (i2) {
            case 1:
                super(interfaceC13680wB1, "number", method);
                this.f49542j = i;
                break;
            default:
                this.f49542j = i;
                break;
        }
    }

    @Override // p000.AbstractC11979lo2
    /* renamed from: a */
    public final Object mo29842a(Context context, Object obj) {
        switch (this.f49541i) {
            case 0:
                return obj == null ? Integer.valueOf(this.f49542j) : ColorPropConverter.getColor(obj, context);
            default:
                return Integer.valueOf(obj == null ? this.f49542j : ((Double) obj).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11490io2(InterfaceC13843xB1 interfaceC13843xB1, Method method, int i, int i2, int i3) {
        super(interfaceC13843xB1, "mixed", method, i);
        this.f49541i = i3;
        switch (i3) {
            case 1:
                super(interfaceC13843xB1, "number", method, i);
                this.f49542j = i2;
                break;
            default:
                this.f49542j = i2;
                break;
        }
    }
}

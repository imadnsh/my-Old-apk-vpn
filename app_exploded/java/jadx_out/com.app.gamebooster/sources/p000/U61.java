package p000;

import android.content.Context;
import com.app.gamebooster.turbomodule.widget.NativeWidgetModule;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U61 extends AbstractC0017AF {

    /* renamed from: f */
    public Context f15197f;

    /* renamed from: g */
    public /* synthetic */ Object f15198g;

    /* renamed from: h */
    public final /* synthetic */ NativeWidgetModule f15199h;

    /* renamed from: i */
    public int f15200i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U61(NativeWidgetModule nativeWidgetModule, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f15199h = nativeWidgetModule;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object refreshAllWidgets;
        this.f15198g = obj;
        this.f15200i |= Integer.MIN_VALUE;
        refreshAllWidgets = this.f15199h.refreshAllWidgets(null, this);
        return refreshAllWidgets;
    }
}

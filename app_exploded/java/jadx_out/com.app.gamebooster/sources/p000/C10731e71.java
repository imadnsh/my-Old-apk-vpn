package p000;

import android.content.Context;
import android.view.SubMenu;

/* renamed from: e71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10731e71 extends MenuC12588pZ0 {

    /* renamed from: A */
    public final int f43839A;

    /* renamed from: z */
    public final Class f43840z;

    public C10731e71(Context context, Class cls, int i) {
        super(context);
        this.f43840z = cls;
        this.f43839A = i;
    }

    @Override // p000.MenuC12588pZ0
    /* renamed from: a */
    public final C13566vZ0 mo28999a(int i, int i2, int i3, CharSequence charSequence) {
        int size = this.f54891f.size() + 1;
        int i4 = this.f43839A;
        if (size > i4) {
            String simpleName = this.f43840z.getSimpleName();
            throw new IllegalArgumentException(AbstractC0804Lz.m4595l(simpleName, "#getMaxItemCount()", AbstractC8323vk.m35206q("Maximum number of items supported by ", simpleName, " is ", i4, ". Limit can be checked with ")));
        }
        m33312w();
        C13566vZ0 mo28999a = super.mo28999a(i, i2, i3, charSequence);
        m33311v();
        return mo28999a;
    }

    @Override // p000.MenuC12588pZ0, android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f43840z.getSimpleName().concat(" does not support submenus"));
    }
}

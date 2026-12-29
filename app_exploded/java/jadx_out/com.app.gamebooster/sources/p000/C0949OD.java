package p000;

import android.content.Context;
import java.util.List;

/* renamed from: OD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0949OD implements InterfaceC13314ty0, InterfaceC0753LD {

    /* renamed from: a */
    public final Context f10726a;

    /* renamed from: b */
    public final int f10727b;

    /* renamed from: c */
    public final String f10728c;

    public C0949OD(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f10726a = context;
        Integer valueOf = Integer.valueOf(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        this.f10727b = (valueOf.intValue() <= 0 ? null : valueOf) != null ? (int) (context.getResources().getDimensionPixelSize(r0.intValue()) / (context.getResources().getDisplayMetrics().densityDpi / 160.0f)) : 0;
        this.f10728c = AbstractC8432xM.m35719e("toString(...)");
    }

    @Override // p000.InterfaceC13314ty0
    /* renamed from: a */
    public final List mo4162a() {
        return Uv2.m7483R(InterfaceC0753LD.class);
    }
}

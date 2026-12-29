package p000;

import android.view.DragEvent;
import android.view.View;

/* renamed from: m9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ViewOnDragListenerC7657m9 implements View.OnDragListener, InterfaceC0771LV {

    /* renamed from: a */
    public final C0902NV f52152a;

    /* renamed from: b */
    public final C6646gi f52153b;

    /* renamed from: c */
    public final C7589l9 f52154c;

    public ViewOnDragListenerC7657m9() {
        C0902NV c0902nv = new C0902NV();
        c0902nv.f10195c = 0L;
        this.f52152a = c0902nv;
        this.f52153b = new C6646gi(0);
        this.f52154c = new C7589l9(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        Ow2 ow2 = new Ow2(dragEvent);
        int action = dragEvent.getAction();
        C6646gi c6646gi = this.f52153b;
        C0902NV c0902nv = this.f52152a;
        switch (action) {
            case 1:
                TE1 te1 = new TE1();
                C0838MV c0838mv = new C0838MV(ow2, c0902nv, te1);
                if (c0838mv.invoke(c0902nv) == EnumC14070ye2.f61311a) {
                    AbstractC9028Gz0.m2878e0(c0902nv, c0838mv);
                }
                boolean z = te1.f14597a;
                c6646gi.getClass();
                C1505Wh c1505Wh = new C1505Wh(c6646gi);
                while (c1505Wh.hasNext()) {
                    ((C0902NV) c1505Wh.next()).m4990v0(ow2);
                }
                break;
            case 2:
                c0902nv.m4989u0(ow2);
                break;
            case 4:
                C8150t7 c8150t7 = new C8150t7(ow2, 19);
                if (c8150t7.invoke(c0902nv) == EnumC14070ye2.f61311a) {
                    AbstractC9028Gz0.m2878e0(c0902nv, c8150t7);
                }
                c6646gi.clear();
                break;
            case 5:
                c0902nv.m4987s0(ow2);
                break;
            case 6:
                c0902nv.m4988t0(ow2);
                break;
        }
        return false;
    }
}

package p000;

import java.util.Iterator;
import java.util.Map;

/* renamed from: Nf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC9366Nf0 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public K60 f10366b = K60.f7656c;

    /* renamed from: c */
    public boolean f10367c;

    /* renamed from: d */
    public final void m5020d(AbstractC9420Of0 abstractC9420Of0) {
        C12419oW1 c12419oW1;
        if (!this.f10367c) {
            this.f10366b = this.f10366b.clone();
            this.f10367c = true;
        }
        K60 k60 = this.f10366b;
        K60 k602 = abstractC9420Of0.f11040a;
        k60.getClass();
        int i = 0;
        while (true) {
            c12419oW1 = k602.f7657a;
            if (i >= c12419oW1.f54038b.size()) {
                break;
            }
            k60.m3973g((Map.Entry) c12419oW1.f54038b.get(i));
            i++;
        }
        Iterator it = c12419oW1.m33010c().iterator();
        while (it.hasNext()) {
            k60.m3973g((Map.Entry) it.next());
        }
    }
}

package p000;

import com.ironsource.C5126m4;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* renamed from: Dc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8821Dc1 implements InterfaceC12770qf2 {

    /* renamed from: a */
    public final /* synthetic */ int f2787a;

    /* renamed from: b */
    public final /* synthetic */ Object f2788b;

    public /* synthetic */ C8821Dc1(Object obj, int i) {
        this.f2787a = i;
        this.f2788b = obj;
    }

    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        switch (this.f2787a) {
            case 0:
                if (rg2.getRawType() == Number.class) {
                    return (C9588Ri0) this.f2788b;
                }
                return null;
            case 1:
                if (rg2.getRawType() == Object.class) {
                    return new C9955Yc1(c9696Ti0, (EnumC10965fc2) this.f2788b);
                }
                return null;
            default:
                Class rawType = rg2.getRawType();
                if (rawType == Calendar.class || rawType == GregorianCalendar.class) {
                    return (If2) this.f2788b;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f2787a) {
            case 2:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((If2) this.f2788b) + C5126m4.j.f36039e;
            default:
                return super.toString();
        }
    }
}

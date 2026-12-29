package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IH0 {

    /* renamed from: a */
    public final /* synthetic */ int f6267a;

    /* renamed from: b */
    public final String f6268b;

    /* renamed from: c */
    public final ArrayList f6269c;

    public IH0(String str, int i) {
        this.f6267a = i;
        switch (i) {
            case 1:
                this.f6268b = str;
                this.f6269c = new ArrayList();
                break;
            default:
                AbstractC10379bz0.m10865q(str, "name");
                this.f6268b = str;
                this.f6269c = new ArrayList(0);
                InterfaceC11036g01.f45334a.getClass();
                List m29273a = C10873f01.m29273a();
                new ArrayList();
                Iterator it = m29273a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC11036g01) it.next()).getClass();
                }
                break;
        }
    }

    /* renamed from: a */
    public IH0 m3441a(Object obj, String str) {
        AbstractC10379bz0.m10865q(obj, "value");
        this.f6269c.add(str + ": " + obj.toString());
        return this;
    }

    /* renamed from: b */
    public void m3442b() {
        AbstractC11621je0.m31682i(this.f6268b.concat(""));
    }

    public String toString() {
        switch (this.f6267a) {
            case 0:
                return this.f6268b;
            default:
                return super.toString();
        }
    }
}

package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: kR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C7534kR implements InterfaceC6628gR {

    /* renamed from: d */
    public final Ws2 f50840d;

    /* renamed from: f */
    public int f50842f;

    /* renamed from: g */
    public int f50843g;

    /* renamed from: a */
    public Ws2 f50837a = null;

    /* renamed from: b */
    public boolean f50838b = false;

    /* renamed from: c */
    public boolean f50839c = false;

    /* renamed from: e */
    public int f50841e = 1;

    /* renamed from: h */
    public int f50844h = 1;

    /* renamed from: i */
    public C0965OT f50845i = null;

    /* renamed from: j */
    public boolean f50846j = false;

    /* renamed from: k */
    public final ArrayList f50847k = new ArrayList();

    /* renamed from: l */
    public final ArrayList f50848l = new ArrayList();

    public C7534kR(Ws2 ws2) {
        this.f50840d = ws2;
    }

    @Override // p000.InterfaceC6628gR
    /* renamed from: a */
    public final void mo4183a(InterfaceC6628gR interfaceC6628gR) {
        ArrayList arrayList = this.f50848l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C7534kR) it.next()).f50846j) {
                return;
            }
        }
        this.f50839c = true;
        Ws2 ws2 = this.f50837a;
        if (ws2 != null) {
            ws2.mo4183a(this);
        }
        if (this.f50838b) {
            this.f50840d.mo4183a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        C7534kR c7534kR = null;
        int i = 0;
        while (it2.hasNext()) {
            C7534kR c7534kR2 = (C7534kR) it2.next();
            if (!(c7534kR2 instanceof C0965OT)) {
                i++;
                c7534kR = c7534kR2;
            }
        }
        if (c7534kR != null && i == 1 && c7534kR.f50846j) {
            C0965OT c0965ot = this.f50845i;
            if (c0965ot != null) {
                if (!c0965ot.f50846j) {
                    return;
                } else {
                    this.f50842f = this.f50844h * c0965ot.f50843g;
                }
            }
            mo5207d(c7534kR.f50843g + this.f50842f);
        }
        Ws2 ws22 = this.f50837a;
        if (ws22 != null) {
            ws22.mo4183a(this);
        }
    }

    /* renamed from: b */
    public final void m31919b(Ws2 ws2) {
        this.f50847k.add(ws2);
        if (this.f50846j) {
            ws2.mo4183a(ws2);
        }
    }

    /* renamed from: c */
    public final void m31920c() {
        this.f50848l.clear();
        this.f50847k.clear();
        this.f50846j = false;
        this.f50843g = 0;
        this.f50839c = false;
        this.f50838b = false;
    }

    /* renamed from: d */
    public void mo5207d(int i) {
        if (this.f50846j) {
            return;
        }
        this.f50846j = true;
        this.f50843g = i;
        Iterator it = this.f50847k.iterator();
        while (it.hasNext()) {
            InterfaceC6628gR interfaceC6628gR = (InterfaceC6628gR) it.next();
            interfaceC6628gR.mo4183a(interfaceC6628gR);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f50840d.f17223b.f52251h0);
        sb.append(":");
        switch (this.f50841e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.f50846j ? Integer.valueOf(this.f50843g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f50848l.size());
        sb.append(":d=");
        sb.append(this.f50847k.size());
        sb.append(">");
        return sb.toString();
    }
}

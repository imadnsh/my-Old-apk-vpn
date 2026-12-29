package p000;

import java.util.List;
import java.util.Locale;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KI0 {

    /* renamed from: a */
    public final List f7819a;

    /* renamed from: b */
    public final C13393uU0 f7820b;

    /* renamed from: c */
    public final String f7821c;

    /* renamed from: d */
    public final long f7822d;

    /* renamed from: e */
    public final int f7823e;

    /* renamed from: f */
    public final long f7824f;

    /* renamed from: g */
    public final String f7825g;

    /* renamed from: h */
    public final List f7826h;

    /* renamed from: i */
    public final C1302Tb f7827i;

    /* renamed from: j */
    public final int f7828j;

    /* renamed from: k */
    public final int f7829k;

    /* renamed from: l */
    public final int f7830l;

    /* renamed from: m */
    public final float f7831m;

    /* renamed from: n */
    public final float f7832n;

    /* renamed from: o */
    public final float f7833o;

    /* renamed from: p */
    public final float f7834p;

    /* renamed from: q */
    public final C0909Nb f7835q;

    /* renamed from: r */
    public final C10251bA2 f7836r;

    /* renamed from: s */
    public final C0974Ob f7837s;

    /* renamed from: t */
    public final List f7838t;

    /* renamed from: u */
    public final int f7839u;

    /* renamed from: v */
    public final boolean f7840v;

    /* renamed from: w */
    public final C13893xZ1 f7841w;

    /* renamed from: x */
    public final C8097sN f7842x;

    /* renamed from: y */
    public final int f7843y;

    public KI0(List list, C13393uU0 c13393uU0, String str, long j, int i, long j2, String str2, List list2, C1302Tb c1302Tb, int i2, int i3, int i4, float f, float f2, float f3, float f4, C0909Nb c0909Nb, C10251bA2 c10251bA2, List list3, int i5, C0974Ob c0974Ob, boolean z, C13893xZ1 c13893xZ1, C8097sN c8097sN, int i6) {
        this.f7819a = list;
        this.f7820b = c13393uU0;
        this.f7821c = str;
        this.f7822d = j;
        this.f7823e = i;
        this.f7824f = j2;
        this.f7825g = str2;
        this.f7826h = list2;
        this.f7827i = c1302Tb;
        this.f7828j = i2;
        this.f7829k = i3;
        this.f7830l = i4;
        this.f7831m = f;
        this.f7832n = f2;
        this.f7833o = f3;
        this.f7834p = f4;
        this.f7835q = c0909Nb;
        this.f7836r = c10251bA2;
        this.f7838t = list3;
        this.f7839u = i5;
        this.f7837s = c0974Ob;
        this.f7840v = z;
        this.f7841w = c13893xZ1;
        this.f7842x = c8097sN;
        this.f7843y = i6;
    }

    /* renamed from: a */
    public final String m4098a(String str) {
        int i;
        StringBuilder m35205p = AbstractC8323vk.m35205p(str);
        m35205p.append(this.f7821c);
        m35205p.append(IOUtils.LINE_SEPARATOR_UNIX);
        long j = this.f7824f;
        C13393uU0 c13393uU0 = this.f7820b;
        KI0 ki0 = (KI0) c13393uU0.f58474i.m6720b(j);
        if (ki0 != null) {
            m35205p.append("\t\tParents: ");
            m35205p.append(ki0.f7821c);
            for (KI0 ki02 = (KI0) c13393uU0.f58474i.m6720b(ki0.f7824f); ki02 != null; ki02 = (KI0) c13393uU0.f58474i.m6720b(ki02.f7824f)) {
                m35205p.append("->");
                m35205p.append(ki02.f7821c);
            }
            m35205p.append(str);
            m35205p.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        List list = this.f7826h;
        if (!list.isEmpty()) {
            m35205p.append(str);
            m35205p.append("\tMasks: ");
            m35205p.append(list.size());
            m35205p.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        int i2 = this.f7828j;
        if (i2 != 0 && (i = this.f7829k) != 0) {
            m35205p.append(str);
            m35205p.append("\tBackground: ");
            m35205p.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(this.f7830l)));
        }
        List list2 = this.f7819a;
        if (!list2.isEmpty()) {
            m35205p.append(str);
            m35205p.append("\tShapes:\n");
            for (Object obj : list2) {
                m35205p.append(str);
                m35205p.append("\t\t");
                m35205p.append(obj);
                m35205p.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        return m35205p.toString();
    }

    public final String toString() {
        return m4098a("");
    }
}

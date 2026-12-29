package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: ud */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8248ud implements Appendable {

    /* renamed from: a */
    public final StringBuilder f58565a;

    /* renamed from: b */
    public final ArrayList f58566b;

    /* renamed from: c */
    public final ArrayList f58567c;

    public C8248ud() {
        this.f58565a = new StringBuilder(16);
        this.f58566b = new ArrayList();
        this.f58567c = new ArrayList();
        new ArrayList();
    }

    /* renamed from: a */
    public final void m34930a(C8380wd c8380wd) {
        StringBuilder sb = this.f58565a;
        int length = sb.length();
        sb.append(c8380wd.f59823b);
        List list = c8380wd.f59822a;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C8315vd c8315vd = (C8315vd) list.get(i);
                Object obj = c8315vd.f59219a;
                this.f58567c.add(new C8184td(c8315vd.f59222d, c8315vd.f59220b + length, c8315vd.f59221c + length, obj));
            }
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C8380wd) {
            m34930a((C8380wd) charSequence);
            return this;
        }
        this.f58565a.append(charSequence);
        return this;
    }

    /* renamed from: b */
    public final void m34931b() {
        ArrayList arrayList = this.f58566b;
        if (arrayList.isEmpty()) {
            AbstractC13308tw0.m34769c("Nothing to pop.");
        }
        ((C8184td) arrayList.remove(arrayList.size() - 1)).f57861c = this.f58565a.length();
    }

    /* renamed from: c */
    public final void m34932c(int i) {
        ArrayList arrayList = this.f58566b;
        if (i >= arrayList.size()) {
            AbstractC13308tw0.m34769c(i + " should be less than " + arrayList.size());
        }
        while (arrayList.size() - 1 >= i) {
            m34931b();
        }
    }

    /* renamed from: d */
    public final int m34933d(JO0 jo0) {
        C8184td c8184td = new C8184td(jo0, this.f58565a.length(), 0, 12);
        this.f58566b.add(c8184td);
        this.f58567c.add(c8184td);
        return r5.size() - 1;
    }

    /* renamed from: e */
    public final C8380wd m34934e() {
        StringBuilder sb = this.f58565a;
        String sb2 = sb.toString();
        ArrayList arrayList = this.f58567c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(((C8184td) arrayList.get(i)).m34667a(sb.length()));
        }
        return new C8380wd(sb2, arrayList2);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        boolean z = charSequence instanceof C8380wd;
        StringBuilder sb = this.f58565a;
        if (z) {
            C8380wd c8380wd = (C8380wd) charSequence;
            int length = sb.length();
            sb.append((CharSequence) c8380wd.f59823b, i, i2);
            List m35810a = AbstractC8449xd.m35810a(c8380wd, i, i2, null);
            if (m35810a != null) {
                int size = m35810a.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C8315vd c8315vd = (C8315vd) m35810a.get(i3);
                    Object obj = c8315vd.f59219a;
                    this.f58567c.add(new C8184td(c8315vd.f59222d, c8315vd.f59220b + length, c8315vd.f59221c + length, obj));
                }
            }
            return this;
        }
        sb.append(charSequence, i, i2);
        return this;
    }

    public C8248ud(C8380wd c8380wd) {
        this();
        m34930a(c8380wd);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.f58565a.append(c);
        return this;
    }
}

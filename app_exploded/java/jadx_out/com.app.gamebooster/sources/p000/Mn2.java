package p000;

import androidx.recyclerview.widget.AbstractC1905q;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Mn2 {

    /* renamed from: a */
    public final C10456cU1 f9635a = new C10456cU1(0);

    /* renamed from: b */
    public final ST0 f9636b = new ST0((Object) null);

    /* renamed from: a */
    public final void m4820a(AbstractC1905q abstractC1905q, C13851xE1 c13851xE1) {
        C10456cU1 c10456cU1 = this.f9635a;
        Kn2 kn2 = (Kn2) c10456cU1.get(abstractC1905q);
        if (kn2 == null) {
            kn2 = Kn2.m4189a();
            c10456cU1.put(abstractC1905q, kn2);
        }
        kn2.f8199c = c13851xE1;
        kn2.f8197a |= 8;
    }

    /* renamed from: b */
    public final C13851xE1 m4821b(AbstractC1905q abstractC1905q, int i) {
        Kn2 kn2;
        C13851xE1 c13851xE1;
        C10456cU1 c10456cU1 = this.f9635a;
        int m11052d = c10456cU1.m11052d(abstractC1905q);
        if (m11052d >= 0 && (kn2 = (Kn2) c10456cU1.m11055j(m11052d)) != null) {
            int i2 = kn2.f8197a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                kn2.f8197a = i3;
                if (i == 4) {
                    c13851xE1 = kn2.f8198b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c13851xE1 = kn2.f8199c;
                }
                if ((i3 & 12) == 0) {
                    c10456cU1.mo7767h(m11052d);
                    kn2.f8197a = 0;
                    kn2.f8198b = null;
                    kn2.f8199c = null;
                    Kn2.f8196d.mo3939a(kn2);
                }
                return c13851xE1;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final void m4822c(AbstractC1905q abstractC1905q) {
        Kn2 kn2 = (Kn2) this.f9635a.get(abstractC1905q);
        if (kn2 == null) {
            return;
        }
        kn2.f8197a &= -2;
    }

    /* renamed from: d */
    public final void m4823d(AbstractC1905q abstractC1905q) {
        ST0 st0 = this.f9636b;
        int m6725g = st0.m6725g() - 1;
        while (true) {
            if (m6725g < 0) {
                break;
            }
            if (abstractC1905q == st0.m6726h(m6725g)) {
                Object[] objArr = st0.f13906c;
                Object obj = objArr[m6725g];
                Object obj2 = AbstractC13263th0.f57917c;
                if (obj != obj2) {
                    objArr[m6725g] = obj2;
                    st0.f13904a = true;
                }
            } else {
                m6725g--;
            }
        }
        Kn2 kn2 = (Kn2) this.f9635a.remove(abstractC1905q);
        if (kn2 != null) {
            kn2.f8197a = 0;
            kn2.f8198b = null;
            kn2.f8199c = null;
            Kn2.f8196d.mo3939a(kn2);
        }
    }
}

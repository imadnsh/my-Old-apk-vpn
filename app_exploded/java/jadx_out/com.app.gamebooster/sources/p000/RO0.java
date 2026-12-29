package p000;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RO0 extends AbstractMap implements Serializable {

    /* renamed from: i */
    public static final C12101mb0 f13079i = new C12101mb0(19);

    /* renamed from: b */
    public final boolean f13081b;

    /* renamed from: c */
    public QO0 f13082c;

    /* renamed from: f */
    public final QO0 f13085f;

    /* renamed from: g */
    public PO0 f13086g;

    /* renamed from: h */
    public PO0 f13087h;

    /* renamed from: d */
    public int f13083d = 0;

    /* renamed from: e */
    public int f13084e = 0;

    /* renamed from: a */
    public final Comparator f13080a = f13079i;

    public RO0(boolean z) {
        this.f13081b = z;
        this.f13085f = new QO0(z);
    }

    /* renamed from: a */
    public final QO0 m6370a(Object obj, boolean z) {
        int i;
        QO0 qo0;
        QO0 qo02 = this.f13082c;
        C12101mb0 c12101mb0 = f13079i;
        Comparator comparator = this.f13080a;
        if (qo02 != null) {
            Comparable comparable = comparator == c12101mb0 ? (Comparable) obj : null;
            while (true) {
                Object obj2 = qo02.f12442f;
                i = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (i == 0) {
                    return qo02;
                }
                QO0 qo03 = i < 0 ? qo02.f12438b : qo02.f12439c;
                if (qo03 == null) {
                    break;
                }
                qo02 = qo03;
            }
        } else {
            i = 0;
        }
        QO0 qo04 = qo02;
        if (!z) {
            return null;
        }
        QO0 qo05 = this.f13085f;
        if (qo04 != null) {
            qo0 = new QO0(this.f13081b, qo04, obj, qo05, qo05.f12441e);
            if (i < 0) {
                qo04.f12438b = qo0;
            } else {
                qo04.f12439c = qo0;
            }
            m6371b(qo04, true);
        } else {
            if (comparator == c12101mb0 && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            qo0 = new QO0(this.f13081b, qo04, obj, qo05, qo05.f12441e);
            this.f13082c = qo0;
        }
        this.f13083d++;
        this.f13084e++;
        return qo0;
    }

    /* renamed from: b */
    public final void m6371b(QO0 qo0, boolean z) {
        while (qo0 != null) {
            QO0 qo02 = qo0.f12438b;
            QO0 qo03 = qo0.f12439c;
            int i = qo02 != null ? qo02.f12445i : 0;
            int i2 = qo03 != null ? qo03.f12445i : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                QO0 qo04 = qo03.f12438b;
                QO0 qo05 = qo03.f12439c;
                int i4 = (qo04 != null ? qo04.f12445i : 0) - (qo05 != null ? qo05.f12445i : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    m6374e(qo0);
                } else {
                    m6375f(qo03);
                    m6374e(qo0);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                QO0 qo06 = qo02.f12438b;
                QO0 qo07 = qo02.f12439c;
                int i5 = (qo06 != null ? qo06.f12445i : 0) - (qo07 != null ? qo07.f12445i : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    m6375f(qo0);
                } else {
                    m6374e(qo02);
                    m6375f(qo0);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                qo0.f12445i = i + 1;
                if (z) {
                    return;
                }
            } else {
                qo0.f12445i = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            qo0 = qo0.f12437a;
        }
    }

    /* renamed from: c */
    public final void m6372c(QO0 qo0, boolean z) {
        QO0 qo02;
        QO0 qo03;
        int i;
        if (z) {
            QO0 qo04 = qo0.f12441e;
            qo04.f12440d = qo0.f12440d;
            qo0.f12440d.f12441e = qo04;
        }
        QO0 qo05 = qo0.f12438b;
        QO0 qo06 = qo0.f12439c;
        QO0 qo07 = qo0.f12437a;
        int i2 = 0;
        if (qo05 == null || qo06 == null) {
            if (qo05 != null) {
                m6373d(qo0, qo05);
                qo0.f12438b = null;
            } else if (qo06 != null) {
                m6373d(qo0, qo06);
                qo0.f12439c = null;
            } else {
                m6373d(qo0, null);
            }
            m6371b(qo07, false);
            this.f13083d--;
            this.f13084e++;
            return;
        }
        if (qo05.f12445i > qo06.f12445i) {
            QO0 qo08 = qo05.f12439c;
            while (true) {
                QO0 qo09 = qo08;
                qo03 = qo05;
                qo05 = qo09;
                if (qo05 == null) {
                    break;
                } else {
                    qo08 = qo05.f12439c;
                }
            }
        } else {
            QO0 qo010 = qo06.f12438b;
            while (true) {
                qo02 = qo06;
                qo06 = qo010;
                if (qo06 == null) {
                    break;
                } else {
                    qo010 = qo06.f12438b;
                }
            }
            qo03 = qo02;
        }
        m6372c(qo03, false);
        QO0 qo011 = qo0.f12438b;
        if (qo011 != null) {
            i = qo011.f12445i;
            qo03.f12438b = qo011;
            qo011.f12437a = qo03;
            qo0.f12438b = null;
        } else {
            i = 0;
        }
        QO0 qo012 = qo0.f12439c;
        if (qo012 != null) {
            i2 = qo012.f12445i;
            qo03.f12439c = qo012;
            qo012.f12437a = qo03;
            qo0.f12439c = null;
        }
        qo03.f12445i = Math.max(i, i2) + 1;
        m6373d(qo0, qo03);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f13082c = null;
        this.f13083d = 0;
        this.f13084e++;
        QO0 qo0 = this.f13085f;
        qo0.f12441e = qo0;
        qo0.f12440d = qo0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        QO0 qo0 = null;
        if (obj != null) {
            try {
                qo0 = m6370a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return qo0 != null;
    }

    /* renamed from: d */
    public final void m6373d(QO0 qo0, QO0 qo02) {
        QO0 qo03 = qo0.f12437a;
        qo0.f12437a = null;
        if (qo02 != null) {
            qo02.f12437a = qo03;
        }
        if (qo03 == null) {
            this.f13082c = qo02;
        } else if (qo03.f12438b == qo0) {
            qo03.f12438b = qo02;
        } else {
            qo03.f12439c = qo02;
        }
    }

    /* renamed from: e */
    public final void m6374e(QO0 qo0) {
        QO0 qo02 = qo0.f12438b;
        QO0 qo03 = qo0.f12439c;
        QO0 qo04 = qo03.f12438b;
        QO0 qo05 = qo03.f12439c;
        qo0.f12439c = qo04;
        if (qo04 != null) {
            qo04.f12437a = qo0;
        }
        m6373d(qo0, qo03);
        qo03.f12438b = qo0;
        qo0.f12437a = qo03;
        int max = Math.max(qo02 != null ? qo02.f12445i : 0, qo04 != null ? qo04.f12445i : 0) + 1;
        qo0.f12445i = max;
        qo03.f12445i = Math.max(max, qo05 != null ? qo05.f12445i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        PO0 po0 = this.f13086g;
        if (po0 != null) {
            return po0;
        }
        PO0 po02 = new PO0(this, 0);
        this.f13086g = po02;
        return po02;
    }

    /* renamed from: f */
    public final void m6375f(QO0 qo0) {
        QO0 qo02 = qo0.f12438b;
        QO0 qo03 = qo0.f12439c;
        QO0 qo04 = qo02.f12438b;
        QO0 qo05 = qo02.f12439c;
        qo0.f12438b = qo05;
        if (qo05 != null) {
            qo05.f12437a = qo0;
        }
        m6373d(qo0, qo02);
        qo02.f12439c = qo0;
        qo0.f12437a = qo02;
        int max = Math.max(qo03 != null ? qo03.f12445i : 0, qo05 != null ? qo05.f12445i : 0) + 1;
        qo0.f12445i = max;
        qo02.f12445i = Math.max(max, qo04 != null ? qo04.f12445i : 0) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L9
            r1 = 0
            QO0 r3 = r2.m6370a(r3, r1)     // Catch: java.lang.ClassCastException -> L9
            goto La
        L9:
            r3 = r0
        La:
            if (r3 == 0) goto Lf
            java.lang.Object r3 = r3.f12444h
            return r3
        Lf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RO0.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        PO0 po0 = this.f13087h;
        if (po0 != null) {
            return po0;
        }
        PO0 po02 = new PO0(this, 1);
        this.f13087h = po02;
        return po02;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f13081b) {
            throw new NullPointerException("value == null");
        }
        QO0 m6370a = m6370a(obj, true);
        Object obj3 = m6370a.f12444h;
        m6370a.f12444h = obj2;
        return obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object remove(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L9
            r1 = 0
            QO0 r3 = r2.m6370a(r3, r1)     // Catch: java.lang.ClassCastException -> L9
            goto La
        L9:
            r3 = r0
        La:
            if (r3 == 0) goto L10
            r1 = 1
            r2.m6372c(r3, r1)
        L10:
            if (r3 == 0) goto L15
            java.lang.Object r3 = r3.f12444h
            return r3
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RO0.remove(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f13083d;
    }
}

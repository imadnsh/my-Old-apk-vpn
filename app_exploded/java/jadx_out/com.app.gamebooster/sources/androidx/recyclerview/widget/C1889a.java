package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import p000.C1074Q5;
import p000.Q71;

/* renamed from: androidx.recyclerview.widget.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1889a {

    /* renamed from: d */
    public final C1897i f21370d;

    /* renamed from: a */
    public final Pools$SimplePool f21367a = new Pools$SimplePool(30);

    /* renamed from: b */
    public final ArrayList f21368b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f21369c = new ArrayList();

    /* renamed from: f */
    public int f21372f = 0;

    /* renamed from: e */
    public final Q71 f21371e = new Q71(this);

    public C1889a(C1897i c1897i) {
        this.f21370d = c1897i;
    }

    /* renamed from: a */
    public final boolean m10361a(int i) {
        ArrayList arrayList = this.f21369c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1074Q5 c1074q5 = (C1074Q5) arrayList.get(i2);
            int i3 = c1074q5.f12226a;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = c1074q5.f12227b;
                    int i5 = c1074q5.f12229d + i4;
                    while (i4 < i5) {
                        if (m10366f(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (m10366f(c1074q5.f12229d, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public final void m10362b() {
        ArrayList arrayList = this.f21369c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.f21370d.m10396a((C1074Q5) arrayList.get(i));
        }
        m10371k(arrayList);
        this.f21372f = 0;
    }

    /* renamed from: c */
    public final void m10363c() {
        m10362b();
        ArrayList arrayList = this.f21368b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1074Q5 c1074q5 = (C1074Q5) arrayList.get(i);
            int i2 = c1074q5.f12226a;
            C1897i c1897i = this.f21370d;
            if (i2 == 1) {
                c1897i.m10396a(c1074q5);
                int i3 = c1074q5.f12227b;
                int i4 = c1074q5.f12229d;
                RecyclerView recyclerView = c1897i.f21437a;
                recyclerView.offsetPositionRecordsForInsert(i3, i4);
                recyclerView.mItemsAddedOrRemoved = true;
            } else if (i2 == 2) {
                c1897i.m10396a(c1074q5);
                int i5 = c1074q5.f12227b;
                int i6 = c1074q5.f12229d;
                RecyclerView recyclerView2 = c1897i.f21437a;
                recyclerView2.offsetPositionRecordsForRemove(i5, i6, true);
                recyclerView2.mItemsAddedOrRemoved = true;
                recyclerView2.mState.f6976c += i6;
            } else if (i2 == 4) {
                c1897i.m10396a(c1074q5);
                int i7 = c1074q5.f12227b;
                int i8 = c1074q5.f12229d;
                Object obj = c1074q5.f12228c;
                RecyclerView recyclerView3 = c1897i.f21437a;
                recyclerView3.viewRangeUpdate(i7, i8, obj);
                recyclerView3.mItemsChanged = true;
            } else if (i2 == 8) {
                c1897i.m10396a(c1074q5);
                int i9 = c1074q5.f12227b;
                int i10 = c1074q5.f12229d;
                RecyclerView recyclerView4 = c1897i.f21437a;
                recyclerView4.offsetPositionRecordsForMove(i9, i10);
                recyclerView4.mItemsAddedOrRemoved = true;
            }
        }
        m10371k(arrayList);
        this.f21372f = 0;
    }

    /* renamed from: d */
    public final void m10364d(C1074Q5 c1074q5) {
        int i;
        int i2 = c1074q5.f12226a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m10372l = m10372l(c1074q5.f12227b, i2);
        int i3 = c1074q5.f12227b;
        int i4 = c1074q5.f12226a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c1074q5);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < c1074q5.f12229d; i6++) {
            int m10372l2 = m10372l((i * i6) + c1074q5.f12227b, c1074q5.f12226a);
            int i7 = c1074q5.f12226a;
            if (i7 == 2 ? m10372l2 != m10372l : !(i7 == 4 && m10372l2 == m10372l + 1)) {
                C1074Q5 m10368h = m10368h(i7, m10372l, i5, c1074q5.f12228c);
                m10365e(m10368h, i3);
                m10368h.f12228c = null;
                this.f21367a.mo3939a(m10368h);
                if (c1074q5.f12226a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                m10372l = m10372l2;
            } else {
                i5++;
            }
        }
        Object obj = c1074q5.f12228c;
        c1074q5.f12228c = null;
        this.f21367a.mo3939a(c1074q5);
        if (i5 > 0) {
            C1074Q5 m10368h2 = m10368h(c1074q5.f12226a, m10372l, i5, obj);
            m10365e(m10368h2, i3);
            m10368h2.f12228c = null;
            this.f21367a.mo3939a(m10368h2);
        }
    }

    /* renamed from: e */
    public final void m10365e(C1074Q5 c1074q5, int i) {
        C1897i c1897i = this.f21370d;
        c1897i.m10396a(c1074q5);
        RecyclerView recyclerView = c1897i.f21437a;
        int i2 = c1074q5.f12226a;
        if (i2 != 2) {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            recyclerView.viewRangeUpdate(i, c1074q5.f12229d, c1074q5.f12228c);
            recyclerView.mItemsChanged = true;
            return;
        }
        int i3 = c1074q5.f12229d;
        recyclerView.offsetPositionRecordsForRemove(i, i3, true);
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.f6976c += i3;
    }

    /* renamed from: f */
    public final int m10366f(int i, int i2) {
        ArrayList arrayList = this.f21369c;
        int size = arrayList.size();
        while (i2 < size) {
            C1074Q5 c1074q5 = (C1074Q5) arrayList.get(i2);
            int i3 = c1074q5.f12226a;
            if (i3 == 8) {
                int i4 = c1074q5.f12227b;
                if (i4 == i) {
                    i = c1074q5.f12229d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (c1074q5.f12229d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = c1074q5.f12227b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = c1074q5.f12229d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += c1074q5.f12229d;
                }
            }
            i2++;
        }
        return i;
    }

    /* renamed from: g */
    public final boolean m10367g() {
        return this.f21368b.size() > 0;
    }

    /* renamed from: h */
    public final C1074Q5 m10368h(int i, int i2, int i3, Object obj) {
        C1074Q5 c1074q5 = (C1074Q5) this.f21367a.mo3940b();
        if (c1074q5 != null) {
            c1074q5.f12226a = i;
            c1074q5.f12227b = i2;
            c1074q5.f12229d = i3;
            c1074q5.f12228c = obj;
            return c1074q5;
        }
        C1074Q5 c1074q52 = new C1074Q5();
        c1074q52.f12226a = i;
        c1074q52.f12227b = i2;
        c1074q52.f12229d = i3;
        c1074q52.f12228c = obj;
        return c1074q52;
    }

    /* renamed from: i */
    public final void m10369i(C1074Q5 c1074q5) {
        this.f21369c.add(c1074q5);
        int i = c1074q5.f12226a;
        C1897i c1897i = this.f21370d;
        if (i == 1) {
            int i2 = c1074q5.f12227b;
            int i3 = c1074q5.f12229d;
            RecyclerView recyclerView = c1897i.f21437a;
            recyclerView.offsetPositionRecordsForInsert(i2, i3);
            recyclerView.mItemsAddedOrRemoved = true;
            return;
        }
        if (i == 2) {
            int i4 = c1074q5.f12227b;
            int i5 = c1074q5.f12229d;
            RecyclerView recyclerView2 = c1897i.f21437a;
            recyclerView2.offsetPositionRecordsForRemove(i4, i5, false);
            recyclerView2.mItemsAddedOrRemoved = true;
            return;
        }
        if (i == 4) {
            int i6 = c1074q5.f12227b;
            int i7 = c1074q5.f12229d;
            Object obj = c1074q5.f12228c;
            RecyclerView recyclerView3 = c1897i.f21437a;
            recyclerView3.viewRangeUpdate(i6, i7, obj);
            recyclerView3.mItemsChanged = true;
            return;
        }
        if (i != 8) {
            throw new IllegalArgumentException("Unknown update op type for " + c1074q5);
        }
        int i8 = c1074q5.f12227b;
        int i9 = c1074q5.f12229d;
        RecyclerView recyclerView4 = c1897i.f21437a;
        recyclerView4.offsetPositionRecordsForMove(i8, i9);
        recyclerView4.mItemsAddedOrRemoved = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0113 A[SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m10370j() {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C1889a.m10370j():void");
    }

    /* renamed from: k */
    public final void m10371k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1074Q5 c1074q5 = (C1074Q5) arrayList.get(i);
            c1074q5.f12228c = null;
            this.f21367a.mo3939a(c1074q5);
        }
        arrayList.clear();
    }

    /* renamed from: l */
    public final int m10372l(int i, int i2) {
        int i3;
        int i4;
        ArrayList arrayList = this.f21369c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1074Q5 c1074q5 = (C1074Q5) arrayList.get(size);
            int i5 = c1074q5.f12226a;
            if (i5 == 8) {
                int i6 = c1074q5.f12227b;
                int i7 = c1074q5.f12229d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            c1074q5.f12227b = i6 + 1;
                            c1074q5.f12229d = i7 + 1;
                        } else if (i2 == 2) {
                            c1074q5.f12227b = i6 - 1;
                            c1074q5.f12229d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        c1074q5.f12229d = i7 + 1;
                    } else if (i2 == 2) {
                        c1074q5.f12229d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        c1074q5.f12227b = i6 + 1;
                    } else if (i2 == 2) {
                        c1074q5.f12227b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = c1074q5.f12227b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= c1074q5.f12229d;
                    } else if (i5 == 2) {
                        i += c1074q5.f12229d;
                    }
                } else if (i2 == 1) {
                    c1074q5.f12227b = i8 + 1;
                } else if (i2 == 2) {
                    c1074q5.f12227b = i8 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C1074Q5 c1074q52 = (C1074Q5) arrayList.get(size2);
            if (c1074q52.f12226a == 8) {
                int i9 = c1074q52.f12229d;
                if (i9 == c1074q52.f12227b || i9 < 0) {
                    arrayList.remove(size2);
                    c1074q52.f12228c = null;
                    this.f21367a.mo3939a(c1074q52);
                }
            } else if (c1074q52.f12229d <= 0) {
                arrayList.remove(size2);
                c1074q52.f12228c = null;
                this.f21367a.mo3939a(c1074q52);
            }
        }
        return i;
    }
}

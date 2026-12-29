package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* renamed from: bv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1983bv implements P22 {

    /* renamed from: a */
    public final ArrayDeque f22139a = new ArrayDeque();

    /* renamed from: b */
    public final ArrayDeque f22140b;

    /* renamed from: c */
    public final PriorityQueue f22141c;

    /* renamed from: d */
    public C1716Zu f22142d;

    /* renamed from: e */
    public long f22143e;

    /* renamed from: f */
    public long f22144f;

    /* renamed from: g */
    public long f22145g;

    public AbstractC1983bv() {
        for (int i = 0; i < 10; i++) {
            this.f22139a.add(new C1716Zu(1));
        }
        this.f22140b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.f22140b;
            C7647m c7647m = new C7647m(this, 7);
            C1918av c1918av = new C1918av();
            c1918av.f21576h = c7647m;
            arrayDeque.add(c1918av);
        }
        this.f22141c = new PriorityQueue();
        this.f22145g = C1848C.TIME_UNSET;
    }

    @Override // p000.P22
    /* renamed from: a */
    public final void mo5517a(long j) {
        this.f22143e = j;
    }

    @Override // p000.InterfaceC0489HM
    /* renamed from: c */
    public final void mo3062c(U22 u22) {
        Assertions.checkArgument(u22 == this.f22142d);
        C1716Zu c1716Zu = (C1716Zu) u22;
        long j = this.f22145g;
        if (j == C1848C.TIME_UNSET || c1716Zu.f7067g >= j) {
            long j2 = this.f22144f;
            this.f22144f = 1 + j2;
            c1716Zu.f19680k = j2;
            this.f22141c.add(c1716Zu);
        } else {
            c1716Zu.mo3790t();
            this.f22139a.add(c1716Zu);
        }
        this.f22142d = null;
    }

    @Override // p000.InterfaceC0489HM
    /* renamed from: d */
    public final void mo3063d(long j) {
        this.f22145g = j;
    }

    @Override // p000.InterfaceC0489HM
    /* renamed from: e */
    public final Object mo3064e() {
        Assertions.checkState(this.f22142d == null);
        ArrayDeque arrayDeque = this.f22139a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        C1716Zu c1716Zu = (C1716Zu) arrayDeque.pollFirst();
        this.f22142d = c1716Zu;
        return c1716Zu;
    }

    /* renamed from: f */
    public abstract C6397cv mo7447f();

    @Override // p000.InterfaceC0489HM
    public void flush() {
        ArrayDeque arrayDeque;
        this.f22144f = 0L;
        this.f22143e = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.f22141c;
            boolean isEmpty = priorityQueue.isEmpty();
            arrayDeque = this.f22139a;
            if (isEmpty) {
                break;
            }
            C1716Zu c1716Zu = (C1716Zu) Util.castNonNull((C1716Zu) priorityQueue.poll());
            c1716Zu.mo3790t();
            arrayDeque.add(c1716Zu);
        }
        C1716Zu c1716Zu2 = this.f22142d;
        if (c1716Zu2 != null) {
            c1716Zu2.mo3790t();
            arrayDeque.add(c1716Zu2);
            this.f22142d = null;
        }
    }

    /* renamed from: g */
    public abstract void mo7448g(C1716Zu c1716Zu);

    @Override // p000.InterfaceC0489HM
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C1918av mo3061b() {
        ArrayDeque arrayDeque = this.f22140b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            PriorityQueue priorityQueue = this.f22141c;
            if (priorityQueue.isEmpty() || ((C1716Zu) Util.castNonNull((C1716Zu) priorityQueue.peek())).f7067g > this.f22143e) {
                return null;
            }
            C1716Zu c1716Zu = (C1716Zu) Util.castNonNull((C1716Zu) priorityQueue.poll());
            boolean m7988i = c1716Zu.m7988i(4);
            ArrayDeque arrayDeque2 = this.f22139a;
            if (m7988i) {
                C1918av c1918av = (C1918av) Util.castNonNull((C1918av) arrayDeque.pollFirst());
                c1918av.m7985e(4);
                c1716Zu.mo3790t();
                arrayDeque2.add(c1716Zu);
                return c1918av;
            }
            mo7448g(c1716Zu);
            if (mo7450i()) {
                C6397cv mo7447f = mo7447f();
                C1918av c1918av2 = (C1918av) Util.castNonNull((C1918av) arrayDeque.pollFirst());
                long j = c1716Zu.f7067g;
                c1918av2.f7874c = j;
                c1918av2.f21573e = mo7447f;
                c1918av2.f21574f = j;
                c1716Zu.mo3790t();
                arrayDeque2.add(c1716Zu);
                return c1918av2;
            }
            c1716Zu.mo3790t();
            arrayDeque2.add(c1716Zu);
        }
    }

    /* renamed from: i */
    public abstract boolean mo7450i();

    @Override // p000.InterfaceC0489HM
    public void release() {
    }
}

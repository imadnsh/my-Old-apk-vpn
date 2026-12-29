package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: Wh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1505Wh implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public int f17120a;

    /* renamed from: b */
    public int f17121b;

    /* renamed from: c */
    public boolean f17122c;

    /* renamed from: d */
    public final /* synthetic */ int f17123d;

    /* renamed from: e */
    public final /* synthetic */ Object f17124e;

    public C1505Wh(int i) {
        this.f17120a = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17121b < this.f17120a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object m11054f;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f17121b;
        switch (this.f17123d) {
            case 0:
                m11054f = ((C1969bi) this.f17124e).m11054f(i);
                break;
            case 1:
                m11054f = ((C1969bi) this.f17124e).m11055j(i);
                break;
            default:
                m11054f = ((C6646gi) this.f17124e).f45771b[i];
                break;
        }
        this.f17121b++;
        this.f17122c = true;
        return m11054f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f17122c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i = this.f17121b - 1;
        this.f17121b = i;
        switch (this.f17123d) {
            case 0:
                ((C1969bi) this.f17124e).mo7767h(i);
                break;
            case 1:
                ((C1969bi) this.f17124e).mo7767h(i);
                break;
            default:
                ((C6646gi) this.f17124e).m29811a(i);
                break;
        }
        this.f17120a--;
        this.f17122c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1505Wh(C6646gi c6646gi) {
        this(c6646gi.f45772c);
        this.f17123d = 2;
        this.f17124e = c6646gi;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1505Wh(C1969bi c1969bi, int i) {
        this(c1969bi.f22544c);
        this.f17123d = i;
        switch (i) {
            case 1:
                this.f17124e = c1969bi;
                this(c1969bi.f22544c);
                break;
            default:
                this.f17124e = c1969bi;
                break;
        }
    }
}

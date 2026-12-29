package p000;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OO0 implements Iterator {

    /* renamed from: a */
    public QO0 f10871a;

    /* renamed from: b */
    public QO0 f10872b = null;

    /* renamed from: c */
    public int f10873c;

    /* renamed from: d */
    public final /* synthetic */ RO0 f10874d;

    /* renamed from: e */
    public final /* synthetic */ int f10875e;

    public OO0(RO0 ro0, int i) {
        this.f10875e = i;
        this.f10874d = ro0;
        this.f10871a = ro0.f13085f.f12440d;
        this.f10873c = ro0.f13084e;
    }

    /* renamed from: a */
    public final Object m5197a() {
        return m5198b();
    }

    /* renamed from: b */
    public final QO0 m5198b() {
        QO0 qo0 = this.f10871a;
        RO0 ro0 = this.f10874d;
        if (qo0 == ro0.f13085f) {
            throw new NoSuchElementException();
        }
        if (ro0.f13084e != this.f10873c) {
            throw new ConcurrentModificationException();
        }
        this.f10871a = qo0.f12440d;
        this.f10872b = qo0;
        return qo0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10871a != this.f10874d.f13085f;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f10875e) {
            case 1:
                return m5198b().f12442f;
            default:
                return m5197a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        QO0 qo0 = this.f10872b;
        if (qo0 == null) {
            throw new IllegalStateException();
        }
        RO0 ro0 = this.f10874d;
        ro0.m6372c(qo0, true);
        this.f10872b = null;
        this.f10873c = ro0.f13084e;
    }
}

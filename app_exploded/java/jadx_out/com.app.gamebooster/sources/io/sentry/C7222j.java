package io.sentry;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* renamed from: io.sentry.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7222j extends AbstractCollection implements Queue, Serializable {

    /* renamed from: a */
    public final transient Object[] f48823a;

    /* renamed from: b */
    public transient int f48824b = 0;

    /* renamed from: c */
    public transient int f48825c = 0;

    /* renamed from: d */
    public transient boolean f48826d = false;

    /* renamed from: e */
    public final int f48827e;

    public C7222j(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        Object[] objArr = new Object[i];
        this.f48823a = objArr;
        this.f48827e = objArr.length;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public final boolean add(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Attempted to add null object to queue");
        }
        int size = size();
        int i = this.f48827e;
        if (size == i) {
            remove();
        }
        int i2 = this.f48825c;
        int i3 = i2 + 1;
        this.f48825c = i3;
        this.f48823a[i2] = obj;
        if (i3 >= i) {
            this.f48825c = 0;
        }
        if (this.f48825c == this.f48824b) {
            this.f48826d = true;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f48826d = false;
        this.f48824b = 0;
        this.f48825c = 0;
        Arrays.fill(this.f48823a, (Object) null);
    }

    @Override // java.util.Queue
    public final Object element() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        return peek();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C7198i(this);
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        add(obj);
        return true;
    }

    @Override // java.util.Queue
    public final Object peek() {
        if (isEmpty()) {
            return null;
        }
        return this.f48823a[this.f48824b];
    }

    @Override // java.util.Queue
    public final Object poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    @Override // java.util.Queue
    public final Object remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        int i = this.f48824b;
        Object[] objArr = this.f48823a;
        Object obj = objArr[i];
        if (obj != null) {
            int i2 = i + 1;
            this.f48824b = i2;
            objArr[i] = null;
            if (i2 >= this.f48827e) {
                this.f48824b = 0;
            }
            this.f48826d = false;
        }
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = this.f48825c;
        int i2 = this.f48824b;
        int i3 = this.f48827e;
        if (i < i2) {
            return (i3 - i2) + i;
        }
        if (i != i2) {
            return i - i2;
        }
        if (this.f48826d) {
            return i3;
        }
        return 0;
    }
}

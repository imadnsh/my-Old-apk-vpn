package io.sentry;

import io.sentry.util.C7385a;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;

/* renamed from: io.sentry.m3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7246m3 implements Queue, Collection, Serializable {

    /* renamed from: a */
    public final C7222j f48879a;

    /* renamed from: b */
    public final C7385a f48880b = new C7385a();

    public C7246m3(C7222j c7222j) {
        this.f48879a = c7222j;
    }

    @Override // java.util.Queue, java.util.Collection
    public final boolean add(Object obj) {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean add = this.f48879a.add(obj);
            c7385a.close();
            return add;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean addAll = this.f48879a.addAll(collection);
            c7385a.close();
            return addAll;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            this.f48879a.clear();
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean contains = this.f48879a.contains(obj);
            c7385a.close();
            return contains;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean containsAll = this.f48879a.containsAll(collection);
            c7385a.close();
            return containsAll;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public final Object element() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            Object element = this.f48879a.element();
            c7385a.close();
            return element;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean equals = this.f48879a.equals(obj);
            c7385a.close();
            return equals;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final int hashCode() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            int hashCode = this.f48879a.hashCode();
            c7385a.close();
            return hashCode;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean isEmpty = this.f48879a.isEmpty();
            c7385a.close();
            return isEmpty;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f48879a.iterator();
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean offer = this.f48879a.offer(obj);
            c7385a.close();
            return offer;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public final Object peek() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            Object peek = this.f48879a.peek();
            c7385a.close();
            return peek;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public final Object poll() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            Object poll = this.f48879a.poll();
            c7385a.close();
            return poll;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Queue
    public final Object remove() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            Object remove = this.f48879a.remove();
            c7385a.close();
            return remove;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean removeAll = this.f48879a.removeAll(collection);
            c7385a.close();
            return removeAll;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean retainAll = this.f48879a.retainAll(collection);
            c7385a.close();
            return retainAll;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final int size() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            int size = this.f48879a.size();
            c7385a.close();
            return size;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            Object[] array = this.f48879a.toArray();
            c7385a.close();
            return array;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final String toString() {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            String obj = this.f48879a.toString();
            c7385a.close();
            return obj;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            boolean remove = this.f48879a.remove(obj);
            c7385a.close();
            return remove;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C7385a c7385a = this.f48880b;
        c7385a.m31259c();
        try {
            Object[] array = this.f48879a.toArray(objArr);
            c7385a.close();
            return array;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}

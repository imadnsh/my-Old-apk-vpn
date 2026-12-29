package p000;

import java.util.ArrayDeque;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S01 {

    /* renamed from: b */
    public static final ArrayDeque f13585b;

    /* renamed from: a */
    public Object f13586a;

    static {
        char[] cArr = AbstractC10992fl2.f45181a;
        f13585b = new ArrayDeque(0);
    }

    /* renamed from: a */
    public static S01 m6565a(Object obj) {
        S01 s01;
        ArrayDeque arrayDeque = f13585b;
        synchronized (arrayDeque) {
            s01 = (S01) arrayDeque.poll();
        }
        if (s01 == null) {
            s01 = new S01();
        }
        s01.f13586a = obj;
        return s01;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof S01)) {
            return false;
        }
        S01 s01 = (S01) obj;
        s01.getClass();
        return this.f13586a.equals(s01.f13586a);
    }

    public final int hashCode() {
        return this.f13586a.hashCode();
    }
}

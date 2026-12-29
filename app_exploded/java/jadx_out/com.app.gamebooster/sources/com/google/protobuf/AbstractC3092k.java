package com.google.protobuf;

/* renamed from: com.google.protobuf.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC3092k {
    /* renamed from: a */
    public abstract C3093l mo16813a(Object obj);

    /* renamed from: b */
    public final boolean m16814b(int i, C3085d c3085d, Object obj) {
        int i2 = c3085d.f27424b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            c3085d.m16723w(0);
            ((C3093l) obj).m16820f(i3 << 3, Long.valueOf(c3085d.f27423a.mo16672r()));
            return true;
        }
        if (i4 == 1) {
            c3085d.m16723w(1);
            ((C3093l) obj).m16820f((i3 << 3) | 1, Long.valueOf(c3085d.f27423a.mo16669o()));
            return true;
        }
        if (i4 == 2) {
            ((C3093l) obj).m16820f((i3 << 3) | 2, c3085d.m16705e());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw InvalidProtocolBufferException.m16644c();
            }
            c3085d.m16723w(5);
            ((C3093l) obj).m16820f(5 | (i3 << 3), Integer.valueOf(c3085d.f27423a.mo16668n()));
            return true;
        }
        C3093l c3093l = new C3093l();
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c3085d.m16701a() != Integer.MAX_VALUE && m16814b(i7, c3085d, c3093l)) {
        }
        if (i6 != c3085d.f27424b) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
        if (c3093l.f27454e) {
            c3093l.f27454e = false;
        }
        ((C3093l) obj).m16820f(i5 | 3, c3093l);
        return true;
    }
}

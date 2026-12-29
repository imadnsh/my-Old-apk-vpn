package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: Yt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9989Yt1 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public final /* synthetic */ int f18883b;

    /* renamed from: c */
    public int f18884c;

    /* renamed from: d */
    public List f18885d;

    public /* synthetic */ C9989Yt1(int i) {
        this.f18883b = i;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        switch (this.f18883b) {
            case 0:
                C10043Zt1 m8710d = m8710d();
                if (m8710d.isInitialized()) {
                    return m8710d;
                }
                throw new UninitializedMessageException();
            case 1:
                C13792wu1 m8711e = m8711e();
                if (m8711e.isInitialized()) {
                    return m8711e;
                }
                throw new UninitializedMessageException();
            case 2:
                C9505Pu1 m8713g = m8713g();
                m8713g.isInitialized();
                return m8713g;
            default:
                C13955xu1 m8712f = m8712f();
                m8712f.isInitialized();
                return m8712f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007d  */
    @Override // p000.AbstractC9096If0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC9096If0 mo124b(p000.C6534ez r3, p000.X40 r4) {
        /*
            r2 = this;
            int r0 = r2.f18883b
            switch(r0) {
                case 0: goto L62;
                case 1: goto L43;
                case 2: goto L24;
                default: goto L5;
            }
        L5:
            r4 = 0
            tD0 r0 = p000.C13955xu1.f60735f     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r0.getClass()     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            xu1 r0 = new xu1     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r2.m8716j(r0)
            return r2
        L14:
            r3 = move-exception
            goto L1e
        L16:
            r3 = move-exception
            D1 r0 = r3.f51159a     // Catch: java.lang.Throwable -> L14
            xu1 r0 = (p000.C13955xu1) r0     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r3 = move-exception
            r4 = r0
        L1e:
            if (r4 == 0) goto L23
            r2.m8716j(r4)
        L23:
            throw r3
        L24:
            r0 = 0
            tD0 r1 = p000.C9505Pu1.f12030f     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            r1.getClass()     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            Pu1 r1 = new Pu1     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            r2.m8717k(r1)
            return r2
        L33:
            r3 = move-exception
            goto L3d
        L35:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> L33
            Pu1 r4 = (p000.C9505Pu1) r4     // Catch: java.lang.Throwable -> L33
            throw r3     // Catch: java.lang.Throwable -> L3b
        L3b:
            r3 = move-exception
            r0 = r4
        L3d:
            if (r0 == 0) goto L42
            r2.m8717k(r0)
        L42:
            throw r3
        L43:
            r0 = 0
            tD0 r1 = p000.C13792wu1.f60010f     // Catch: java.lang.Throwable -> L52 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L54
            r1.getClass()     // Catch: java.lang.Throwable -> L52 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L54
            wu1 r1 = new wu1     // Catch: java.lang.Throwable -> L52 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L54
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L52 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L54
            r2.m8715i(r1)
            return r2
        L52:
            r3 = move-exception
            goto L5c
        L54:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> L52
            wu1 r4 = (p000.C13792wu1) r4     // Catch: java.lang.Throwable -> L52
            throw r3     // Catch: java.lang.Throwable -> L5a
        L5a:
            r3 = move-exception
            r0 = r4
        L5c:
            if (r0 == 0) goto L61
            r2.m8715i(r0)
        L61:
            throw r3
        L62:
            r0 = 0
            tD0 r1 = p000.C10043Zt1.f19665f     // Catch: java.lang.Throwable -> L71 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L73
            r1.getClass()     // Catch: java.lang.Throwable -> L71 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L73
            Zt1 r1 = new Zt1     // Catch: java.lang.Throwable -> L71 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L73
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L71 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L73
            r2.m8714h(r1)
            return r2
        L71:
            r3 = move-exception
            goto L7b
        L73:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> L71
            Zt1 r4 = (p000.C10043Zt1) r4     // Catch: java.lang.Throwable -> L71
            throw r3     // Catch: java.lang.Throwable -> L79
        L79:
            r3 = move-exception
            r0 = r4
        L7b:
            if (r0 == 0) goto L80
            r2.m8714h(r0)
        L80:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9989Yt1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        switch (this.f18883b) {
            case 0:
                m8714h((C10043Zt1) abstractC9744Uf0);
                break;
            case 1:
                m8715i((C13792wu1) abstractC9744Uf0);
                break;
            case 2:
                m8717k((C9505Pu1) abstractC9744Uf0);
                break;
            default:
                m8716j((C13955xu1) abstractC9744Uf0);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f18883b) {
            case 0:
                C9989Yt1 c9989Yt1 = new C9989Yt1(0);
                c9989Yt1.f18885d = Collections.EMPTY_LIST;
                c9989Yt1.m8714h(m8710d());
                return c9989Yt1;
            case 1:
                C9989Yt1 c9989Yt12 = new C9989Yt1(1);
                c9989Yt12.f18885d = Collections.EMPTY_LIST;
                c9989Yt12.m8715i(m8711e());
                return c9989Yt12;
            case 2:
                C9989Yt1 c9989Yt13 = new C9989Yt1(2);
                c9989Yt13.f18885d = Collections.EMPTY_LIST;
                c9989Yt13.m8717k(m8713g());
                return c9989Yt13;
            default:
                C9989Yt1 c9989Yt14 = new C9989Yt1(3);
                c9989Yt14.f18885d = HM0.f5668b;
                c9989Yt14.m8716j(m8712f());
                return c9989Yt14;
        }
    }

    /* renamed from: d */
    public C10043Zt1 m8710d() {
        C10043Zt1 c10043Zt1 = new C10043Zt1(this);
        if ((this.f18884c & 1) == 1) {
            this.f18885d = Collections.unmodifiableList(this.f18885d);
            this.f18884c &= -2;
        }
        c10043Zt1.f19667b = this.f18885d;
        return c10043Zt1;
    }

    /* renamed from: e */
    public C13792wu1 m8711e() {
        C13792wu1 c13792wu1 = new C13792wu1(this);
        if ((this.f18884c & 1) == 1) {
            this.f18885d = Collections.unmodifiableList(this.f18885d);
            this.f18884c &= -2;
        }
        c13792wu1.f60012b = this.f18885d;
        return c13792wu1;
    }

    /* renamed from: f */
    public C13955xu1 m8712f() {
        C13955xu1 c13955xu1 = new C13955xu1(this);
        if ((this.f18884c & 1) == 1) {
            this.f18885d = ((LM0) this.f18885d).mo3068e();
            this.f18884c &= -2;
        }
        c13955xu1.f60737b = (LM0) this.f18885d;
        return c13955xu1;
    }

    /* renamed from: g */
    public C9505Pu1 m8713g() {
        C9505Pu1 c9505Pu1 = new C9505Pu1(this);
        if ((this.f18884c & 1) == 1) {
            this.f18885d = Collections.unmodifiableList(this.f18885d);
            this.f18884c &= -2;
        }
        c9505Pu1.f12032b = this.f18885d;
        return c9505Pu1;
    }

    /* renamed from: h */
    public void m8714h(C10043Zt1 c10043Zt1) {
        if (c10043Zt1 == C10043Zt1.f19664e) {
            return;
        }
        if (!c10043Zt1.f19667b.isEmpty()) {
            if (this.f18885d.isEmpty()) {
                this.f18885d = c10043Zt1.f19667b;
                this.f18884c &= -2;
            } else {
                if ((this.f18884c & 1) != 1) {
                    this.f18885d = new ArrayList(this.f18885d);
                    this.f18884c |= 1;
                }
                this.f18885d.addAll(c10043Zt1.f19667b);
            }
        }
        this.f6518a = this.f6518a.m35228b(c10043Zt1.f19666a);
    }

    /* renamed from: i */
    public void m8715i(C13792wu1 c13792wu1) {
        if (c13792wu1 == C13792wu1.f60009e) {
            return;
        }
        if (!c13792wu1.f60012b.isEmpty()) {
            if (this.f18885d.isEmpty()) {
                this.f18885d = c13792wu1.f60012b;
                this.f18884c &= -2;
            } else {
                if ((this.f18884c & 1) != 1) {
                    this.f18885d = new ArrayList(this.f18885d);
                    this.f18884c |= 1;
                }
                this.f18885d.addAll(c13792wu1.f60012b);
            }
        }
        this.f6518a = this.f6518a.m35228b(c13792wu1.f60011a);
    }

    /* renamed from: j */
    public void m8716j(C13955xu1 c13955xu1) {
        if (c13955xu1 == C13955xu1.f60734e) {
            return;
        }
        if (!c13955xu1.f60737b.isEmpty()) {
            if (((LM0) this.f18885d).isEmpty()) {
                this.f18885d = c13955xu1.f60737b;
                this.f18884c &= -2;
            } else {
                if ((this.f18884c & 1) != 1) {
                    this.f18885d = new HM0((LM0) this.f18885d);
                    this.f18884c |= 1;
                }
                ((LM0) this.f18885d).addAll(c13955xu1.f60737b);
            }
        }
        this.f6518a = this.f6518a.m35228b(c13955xu1.f60736a);
    }

    /* renamed from: k */
    public void m8717k(C9505Pu1 c9505Pu1) {
        if (c9505Pu1 == C9505Pu1.f12029e) {
            return;
        }
        if (!c9505Pu1.f12032b.isEmpty()) {
            if (this.f18885d.isEmpty()) {
                this.f18885d = c9505Pu1.f12032b;
                this.f18884c &= -2;
            } else {
                if ((this.f18884c & 1) != 1) {
                    this.f18885d = new ArrayList(this.f18885d);
                    this.f18884c |= 1;
                }
                this.f18885d.addAll(c9505Pu1.f12032b);
            }
        }
        this.f6518a = this.f6518a.m35228b(c9505Pu1.f12031a);
    }
}

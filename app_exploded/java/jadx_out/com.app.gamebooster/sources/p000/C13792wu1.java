package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: wu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13792wu1 extends AbstractC9744Uf0 {

    /* renamed from: e */
    public static final C13792wu1 f60009e;

    /* renamed from: f */
    public static final C13196tD0 f60010f = new C13196tD0(19);

    /* renamed from: a */
    public final AbstractC8331vs f60011a;

    /* renamed from: b */
    public List f60012b;

    /* renamed from: c */
    public byte f60013c;

    /* renamed from: d */
    public int f60014d;

    static {
        C13792wu1 c13792wu1 = new C13792wu1();
        f60009e = c13792wu1;
        c13792wu1.f60012b = Collections.EMPTY_LIST;
    }

    public C13792wu1() {
        this.f60013c = (byte) -1;
        this.f60014d = -1;
        this.f60011a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f60014d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f60012b.size(); i3++) {
            i2 += C1774aj.m9317h(1, (AbstractC0200D1) this.f60012b.get(i3));
        }
        int size = this.f60011a.size() + i2;
        this.f60014d = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        C9989Yt1 c9989Yt1 = new C9989Yt1(1);
        c9989Yt1.f18885d = Collections.EMPTY_LIST;
        return c9989Yt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C9989Yt1 c9989Yt1 = new C9989Yt1(1);
        c9989Yt1.f18885d = Collections.EMPTY_LIST;
        c9989Yt1.m8715i(this);
        return c9989Yt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        for (int i = 0; i < this.f60012b.size(); i++) {
            c1774aj.m9325C(1, (AbstractC0200D1) this.f60012b.get(i));
        }
        c1774aj.m9328F(this.f60011a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f60013c;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.f60012b.size(); i++) {
            if (!((C13629vu1) this.f60012b.get(i)).isInitialized()) {
                this.f60013c = (byte) 0;
                return false;
            }
        }
        this.f60013c = (byte) 1;
        return true;
    }

    public C13792wu1(C6534ez c6534ez, X40 x40) {
        this.f60013c = (byte) -1;
        this.f60014d = -1;
        this.f60012b = Collections.EMPTY_LIST;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n != 10) {
                            if (!c6534ez.m29270q(m29267n, m9322u)) {
                            }
                        } else {
                            if (!z2) {
                                this.f60012b = new ArrayList();
                                z2 = true;
                            }
                            this.f60012b.add(c6534ez.m29260g(C13629vu1.f59395i, x40));
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (z2) {
                        this.f60012b = Collections.unmodifiableList(this.f60012b);
                    }
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f60011a = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f60011a = c8200ts.m34760g();
                    throw th;
                }
            } catch (InvalidProtocolBufferException e) {
                e.f51159a = this;
                throw e;
            } catch (IOException e2) {
                InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                invalidProtocolBufferException.f51159a = this;
                throw invalidProtocolBufferException;
            }
        }
        if (z2) {
            this.f60012b = Collections.unmodifiableList(this.f60012b);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f60011a = c8200ts.m34760g();
            throw th3;
        }
        this.f60011a = c8200ts.m34760g();
    }

    public C13792wu1(C9989Yt1 c9989Yt1) {
        this.f60013c = (byte) -1;
        this.f60014d = -1;
        this.f60011a = c9989Yt1.f6518a;
    }
}

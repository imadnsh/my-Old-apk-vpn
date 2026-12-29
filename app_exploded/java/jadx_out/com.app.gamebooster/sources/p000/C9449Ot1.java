package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Ot1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9449Ot1 extends AbstractC9744Uf0 {

    /* renamed from: p */
    public static final C9449Ot1 f11193p;

    /* renamed from: q */
    public static final C13196tD0 f11194q = new C13196tD0(7);

    /* renamed from: a */
    public final AbstractC8331vs f11195a;

    /* renamed from: b */
    public int f11196b;

    /* renamed from: c */
    public EnumC9395Nt1 f11197c;

    /* renamed from: d */
    public long f11198d;

    /* renamed from: e */
    public float f11199e;

    /* renamed from: f */
    public double f11200f;

    /* renamed from: g */
    public int f11201g;

    /* renamed from: h */
    public int f11202h;

    /* renamed from: i */
    public int f11203i;

    /* renamed from: j */
    public C9611Rt1 f11204j;

    /* renamed from: k */
    public List f11205k;

    /* renamed from: l */
    public int f11206l;

    /* renamed from: m */
    public int f11207m;

    /* renamed from: n */
    public byte f11208n;

    /* renamed from: o */
    public int f11209o;

    static {
        C9449Ot1 c9449Ot1 = new C9449Ot1();
        f11193p = c9449Ot1;
        c9449Ot1.m5427g();
    }

    public C9449Ot1() {
        this.f11208n = (byte) -1;
        this.f11209o = -1;
        this.f11195a = AbstractC8331vs.f59375a;
    }

    /* renamed from: h */
    public static C9341Mt1 m5426h(C9449Ot1 c9449Ot1) {
        C9341Mt1 m4835e = C9341Mt1.m4835e();
        m4835e.m4837f(c9449Ot1);
        return m4835e;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f11209o;
        if (i != -1) {
            return i;
        }
        int m9314e = (this.f11196b & 1) == 1 ? C1774aj.m9314e(1, this.f11197c.f10525a) : 0;
        if ((this.f11196b & 2) == 2) {
            long j = this.f11198d;
            m9314e += C1774aj.m9320k((j >> 63) ^ (j << 1)) + C1774aj.m9321l(2);
        }
        if ((this.f11196b & 4) == 4) {
            m9314e += C1774aj.m9321l(3) + 4;
        }
        if ((this.f11196b & 8) == 8) {
            m9314e += C1774aj.m9321l(4) + 8;
        }
        if ((this.f11196b & 16) == 16) {
            m9314e += C1774aj.m9315f(5, this.f11201g);
        }
        if ((this.f11196b & 32) == 32) {
            m9314e += C1774aj.m9315f(6, this.f11202h);
        }
        if ((this.f11196b & 64) == 64) {
            m9314e += C1774aj.m9315f(7, this.f11203i);
        }
        if ((this.f11196b & 128) == 128) {
            m9314e += C1774aj.m9317h(8, this.f11204j);
        }
        for (int i2 = 0; i2 < this.f11205k.size(); i2++) {
            m9314e += C1774aj.m9317h(9, (AbstractC0200D1) this.f11205k.get(i2));
        }
        if ((this.f11196b & 512) == 512) {
            m9314e += C1774aj.m9315f(10, this.f11207m);
        }
        if ((this.f11196b & 256) == 256) {
            m9314e += C1774aj.m9315f(11, this.f11206l);
        }
        int size = this.f11195a.size() + m9314e;
        this.f11209o = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C9341Mt1.m4835e();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        return m5426h(this);
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f11196b & 1) == 1) {
            c1774aj.m9348z(1, this.f11197c.f10525a);
        }
        if ((this.f11196b & 2) == 2) {
            long j = this.f11198d;
            c1774aj.m9334L(2, 0);
            c1774aj.m9333K((j >> 63) ^ (j << 1));
        }
        if ((this.f11196b & 4) == 4) {
            float f = this.f11199e;
            c1774aj.m9334L(3, 5);
            c1774aj.m9330H(Float.floatToRawIntBits(f));
        }
        if ((this.f11196b & 8) == 8) {
            double d = this.f11200f;
            c1774aj.m9334L(4, 1);
            c1774aj.m9331I(Double.doubleToRawLongBits(d));
        }
        if ((this.f11196b & 16) == 16) {
            c1774aj.m9323A(5, this.f11201g);
        }
        if ((this.f11196b & 32) == 32) {
            c1774aj.m9323A(6, this.f11202h);
        }
        if ((this.f11196b & 64) == 64) {
            c1774aj.m9323A(7, this.f11203i);
        }
        if ((this.f11196b & 128) == 128) {
            c1774aj.m9325C(8, this.f11204j);
        }
        for (int i = 0; i < this.f11205k.size(); i++) {
            c1774aj.m9325C(9, (AbstractC0200D1) this.f11205k.get(i));
        }
        if ((this.f11196b & 512) == 512) {
            c1774aj.m9323A(10, this.f11207m);
        }
        if ((this.f11196b & 256) == 256) {
            c1774aj.m9323A(11, this.f11206l);
        }
        c1774aj.m9328F(this.f11195a);
    }

    /* renamed from: g */
    public final void m5427g() {
        this.f11197c = EnumC9395Nt1.BYTE;
        this.f11198d = 0L;
        this.f11199e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f11200f = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f11201g = 0;
        this.f11202h = 0;
        this.f11203i = 0;
        this.f11204j = C9611Rt1.f13425g;
        this.f11205k = Collections.EMPTY_LIST;
        this.f11206l = 0;
        this.f11207m = 0;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f11208n;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.f11196b & 128) == 128 && !this.f11204j.isInitialized()) {
            this.f11208n = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.f11205k.size(); i++) {
            if (!((C9449Ot1) this.f11205k.get(i)).isInitialized()) {
                this.f11208n = (byte) 0;
                return false;
            }
        }
        this.f11208n = (byte) 1;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public C9449Ot1(C6534ez c6534ez, X40 x40) {
        C9557Qt1 c9557Qt1;
        this.f11208n = (byte) -1;
        this.f11209o = -1;
        m5427g();
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        char c = 0;
        while (true) {
            ?? r5 = 256;
            if (!z) {
                try {
                    try {
                        int m29267n = c6534ez.m29267n();
                        switch (m29267n) {
                            case 0:
                                z = true;
                            case 8:
                                int m29264k = c6534ez.m29264k();
                                EnumC9395Nt1 m5053a = EnumC9395Nt1.m5053a(m29264k);
                                if (m5053a == null) {
                                    m9322u.m9332J(m29267n);
                                    m9322u.m9332J(m29264k);
                                } else {
                                    this.f11196b |= 1;
                                    this.f11197c = m5053a;
                                }
                            case 16:
                                this.f11196b |= 2;
                                long m29265l = c6534ez.m29265l();
                                this.f11198d = (-(m29265l & 1)) ^ (m29265l >>> 1);
                            case 29:
                                this.f11196b |= 4;
                                this.f11199e = Float.intBitsToFloat(c6534ez.m29262i());
                            case 33:
                                this.f11196b |= 8;
                                this.f11200f = Double.longBitsToDouble(c6534ez.m29263j());
                            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                                this.f11196b |= 16;
                                this.f11201g = c6534ez.m29264k();
                            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                                this.f11196b |= 32;
                                this.f11202h = c6534ez.m29264k();
                            case AD_VISIBILITY_VALUE:
                                this.f11196b |= 64;
                                this.f11203i = c6534ez.m29264k();
                            case BLACK_SCREEN_IS_DETECTED_VALUE:
                                if ((this.f11196b & 128) == 128) {
                                    C9611Rt1 c9611Rt1 = this.f11204j;
                                    c9611Rt1.getClass();
                                    c9557Qt1 = new C9557Qt1(0);
                                    c9557Qt1.f12761d = Collections.EMPTY_LIST;
                                    c9557Qt1.m6110g(c9611Rt1);
                                } else {
                                    c9557Qt1 = null;
                                }
                                C9611Rt1 c9611Rt12 = (C9611Rt1) c6534ez.m29260g(C9611Rt1.f13426h, x40);
                                this.f11204j = c9611Rt12;
                                if (c9557Qt1 != null) {
                                    c9557Qt1.m6110g(c9611Rt12);
                                    this.f11204j = c9557Qt1.m6108d();
                                }
                                this.f11196b |= 128;
                            case CREATIVE_TRIGGERED_REDIRECT_VALUE:
                                if ((c & 256) != 256) {
                                    this.f11205k = new ArrayList();
                                    c = 256;
                                }
                                this.f11205k.add(c6534ez.m29260g(f11194q, x40));
                            case 80:
                                this.f11196b |= 512;
                                this.f11207m = c6534ez.m29264k();
                            case ILRD_CALLBACK_RESULT_VALUE:
                                this.f11196b |= 256;
                                this.f11206l = c6534ez.m29264k();
                            default:
                                r5 = c6534ez.m29270q(m29267n, m9322u);
                                if (r5 == 0) {
                                    z = true;
                                }
                        }
                    } catch (Throwable th) {
                        if ((c & 256) == r5) {
                            this.f11205k = Collections.unmodifiableList(this.f11205k);
                        }
                        try {
                            m9322u.m9336m();
                        } catch (IOException unused) {
                        } catch (Throwable th2) {
                            this.f11195a = c8200ts.m34760g();
                            throw th2;
                        }
                        this.f11195a = c8200ts.m34760g();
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
            } else {
                if ((c & 256) == 256) {
                    this.f11205k = Collections.unmodifiableList(this.f11205k);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused2) {
                } catch (Throwable th3) {
                    this.f11195a = c8200ts.m34760g();
                    throw th3;
                }
                this.f11195a = c8200ts.m34760g();
                return;
            }
        }
    }

    public C9449Ot1(C9341Mt1 c9341Mt1) {
        this.f11208n = (byte) -1;
        this.f11209o = -1;
        this.f11195a = c9341Mt1.f6518a;
    }
}

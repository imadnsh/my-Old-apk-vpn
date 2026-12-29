package p000;

import com.google.firebase.messaging.Constants;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KP1 implements YP1, Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public final O31 f7900a;

    /* renamed from: b */
    public C10296bW0 f7901b;

    /* renamed from: c */
    public boolean f7902c;

    /* renamed from: d */
    public boolean f7903d;

    public KP1() {
        long[] jArr = XL1.f17624a;
        this.f7900a = new O31();
    }

    @Override // p000.YP1
    /* renamed from: a */
    public final void mo100a(XP1 xp1, Object obj) {
        boolean z = obj instanceof C8543z2;
        O31 o31 = this.f7900a;
        if (z && o31.m5131c(xp1)) {
            Object m5135g = o31.m5135g(xp1);
            AbstractC10379bz0.m10863o(m5135g, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            C8543z2 c8543z2 = (C8543z2) m5135g;
            C8543z2 c8543z22 = (C8543z2) obj;
            String str = c8543z22.f61602a;
            if (str == null) {
                str = c8543z2.f61602a;
            }
            InterfaceC8986Ge0 interfaceC8986Ge0 = c8543z22.f61603b;
            if (interfaceC8986Ge0 == null) {
                interfaceC8986Ge0 = c8543z2.f61603b;
            }
            o31.m5141m(xp1, new C8543z2(str, interfaceC8986Ge0));
        } else {
            o31.m5141m(xp1, obj);
        }
        xp1.getClass();
    }

    /* renamed from: b */
    public final KP1 m4116b() {
        KP1 kp1 = new KP1();
        kp1.f7902c = this.f7902c;
        kp1.f7903d = this.f7903d;
        O31 o31 = kp1.f7900a;
        o31.getClass();
        O31 o312 = this.f7900a;
        AbstractC10379bz0.m10865q(o312, Constants.MessagePayloadKeys.FROM);
        Object[] objArr = o312.f10619b;
        Object[] objArr2 = o312.f10620c;
        long[] jArr = o312.f10618a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            o31.m5141m(objArr[i4], objArr2[i4]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return kp1;
    }

    /* renamed from: d */
    public final Object m4117d(XP1 xp1) {
        Object m5135g = this.f7900a.m5135g(xp1);
        if (m5135g != null) {
            return m5135g;
        }
        throw new IllegalStateException("Key not present: " + xp1 + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KP1)) {
            return false;
        }
        KP1 kp1 = (KP1) obj;
        return AbstractC10379bz0.m10859k(this.f7900a, kp1.f7900a) && this.f7902c == kp1.f7902c && this.f7903d == kp1.f7903d;
    }

    /* renamed from: f */
    public final void m4118f(KP1 kp1) {
        O31 o31 = kp1.f7900a;
        Object[] objArr = o31.f10619b;
        Object[] objArr2 = o31.f10620c;
        long[] jArr = o31.f10618a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        XP1 xp1 = (XP1) obj;
                        O31 o312 = this.f7900a;
                        Object m5135g = o312.m5135g(xp1);
                        AbstractC10379bz0.m10863o(xp1, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object invoke = xp1.f17646b.invoke(m5135g, obj2);
                        if (invoke != null) {
                            o312.m5141m(xp1, invoke);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f7903d) + AbstractC13186t92.m34587e(this.f7900a.hashCode() * 31, 31, this.f7902c);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C10296bW0 c10296bW0 = this.f7901b;
        if (c10296bW0 == null) {
            O31 o31 = this.f7900a;
            o31.getClass();
            C10296bW0 c10296bW02 = new C10296bW0(o31);
            this.f7901b = c10296bW02;
            c10296bW0 = c10296bW02;
        }
        return ((C12834r10) c10296bW0.entrySet()).iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f7902c) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f7903d) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        O31 o31 = this.f7900a;
        Object[] objArr = o31.f10619b;
        Object[] objArr2 = o31.f10620c;
        long[] jArr = o31.f10618a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((XP1) obj).f17645a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return AbstractC10075a61.m9127A0(this) + "{ " + ((Object) sb) + " }";
    }
}

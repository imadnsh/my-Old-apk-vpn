package p000;

import androidx.media3.common.C1848C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;

/* renamed from: jW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11602jW1 {

    /* renamed from: a */
    public final C11113gW1 f50044a;

    /* renamed from: b */
    public int[] f50045b;

    /* renamed from: c */
    public Object[] f50046c;

    /* renamed from: d */
    public ArrayList f50047d;

    /* renamed from: e */
    public HashMap f50048e;

    /* renamed from: f */
    public C12515p31 f50049f;

    /* renamed from: g */
    public int f50050g;

    /* renamed from: h */
    public int f50051h;

    /* renamed from: i */
    public int f50052i;

    /* renamed from: j */
    public int f50053j;

    /* renamed from: k */
    public int f50054k;

    /* renamed from: l */
    public int f50055l;

    /* renamed from: m */
    public int f50056m;

    /* renamed from: n */
    public int f50057n;

    /* renamed from: o */
    public int f50058o;

    /* renamed from: p */
    public final C9078Hx0 f50059p;

    /* renamed from: q */
    public final C9078Hx0 f50060q;

    /* renamed from: r */
    public final C9078Hx0 f50061r;

    /* renamed from: s */
    public C12515p31 f50062s;

    /* renamed from: t */
    public int f50063t;

    /* renamed from: u */
    public int f50064u;

    /* renamed from: v */
    public int f50065v;

    /* renamed from: w */
    public boolean f50066w;

    /* renamed from: x */
    public C12349o31 f50067x;

    public C11602jW1(C11113gW1 c11113gW1) {
        this.f50044a = c11113gW1;
        int[] iArr = c11113gW1.f45627a;
        this.f50045b = iArr;
        Object[] objArr = c11113gW1.f45629c;
        this.f50046c = objArr;
        this.f50047d = c11113gW1.f45635i;
        this.f50048e = c11113gW1.f45636j;
        this.f50049f = c11113gW1.f45637k;
        int i = c11113gW1.f45628b;
        this.f50050g = i;
        this.f50051h = (iArr.length / 5) - i;
        int i2 = c11113gW1.f45630d;
        this.f50054k = i2;
        this.f50055l = objArr.length - i2;
        this.f50056m = i;
        this.f50059p = new C9078Hx0();
        this.f50060q = new C9078Hx0();
        this.f50061r = new C9078Hx0();
        this.f50064u = i;
        this.f50065v = -1;
    }

    /* renamed from: i */
    public static int m31539i(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    /* renamed from: z */
    public static void m31540z(C11602jW1 c11602jW1) {
        int i = c11602jW1.f50065v;
        int m31578r = c11602jW1.m31578r(i);
        int[] iArr = c11602jW1.f50045b;
        int i2 = (m31578r * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & C1848C.BUFFER_FLAG_FIRST_SAMPLE) != 0) {
            return;
        }
        int i4 = (i3 & (-134217729)) | C1848C.BUFFER_FLAG_FIRST_SAMPLE;
        iArr[i2] = i4;
        if ((67108864 & i4) != 0) {
            return;
        }
        c11602jW1.m31560T(c11602jW1.m31545E(i, iArr));
    }

    /* renamed from: A */
    public final void m31541A(C11113gW1 c11113gW1, int i) {
        if (this.f50057n <= 0) {
            AbstractC6613gC.m29747a("Check failed");
        }
        if (i == 0 && this.f50063t == 0 && this.f50044a.f45628b == 0) {
            int[] iArr = c11113gW1.f45627a;
            int i2 = iArr[(i * 5) + 3];
            int i3 = c11113gW1.f45628b;
            if (i2 == i3) {
                int[] iArr2 = this.f50045b;
                Object[] objArr = this.f50046c;
                ArrayList arrayList = this.f50047d;
                HashMap hashMap = this.f50048e;
                C12515p31 c12515p31 = this.f50049f;
                Object[] objArr2 = c11113gW1.f45629c;
                int i4 = c11113gW1.f45630d;
                HashMap hashMap2 = c11113gW1.f45636j;
                C12515p31 c12515p312 = c11113gW1.f45637k;
                this.f50045b = iArr;
                this.f50046c = objArr2;
                this.f50047d = c11113gW1.f45635i;
                this.f50050g = i3;
                this.f50051h = (iArr.length / 5) - i3;
                this.f50054k = i4;
                this.f50055l = objArr2.length - i4;
                this.f50056m = i3;
                this.f50048e = hashMap2;
                this.f50049f = c12515p312;
                c11113gW1.f45627a = iArr2;
                c11113gW1.f45628b = 0;
                c11113gW1.f45629c = objArr;
                c11113gW1.f45630d = 0;
                c11113gW1.f45635i = arrayList;
                c11113gW1.f45636j = hashMap;
                c11113gW1.f45637k = c12515p31;
                return;
            }
        }
        C11602jW1 m29792f = c11113gW1.m29792f();
        try {
            AbstractC1609YI.m8542x(m29792f, i, this, true, true, false);
            m29792f.m31566e(true);
        } catch (Throwable th) {
            m29792f.m31566e(false);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        r2 = r8.f50045b;
        r3 = r9 * 5;
        r4 = r0 * 5;
        r5 = r1 * 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r9 >= r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        p000.AbstractC7626li.m32288g0(r4 + r3, r3, r5, r2, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        p000.AbstractC7626li.m32288g0(r5, r5 + r4, r3 + r4, r2, r2);
     */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31542B(int r9) {
        /*
            r8 = this;
            int r0 = r8.f50051h
            int r1 = r8.f50050g
            if (r1 == r9) goto Lad
            java.util.ArrayList r2 = r8.f50047d
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L5b
            int r2 = r8.f50051h
            int r3 = r8.m31575o()
            int r3 = r3 - r2
            if (r1 >= r9) goto L39
            java.util.ArrayList r2 = r8.f50047d
            int r2 = p000.AbstractC11439iW1.m30310b(r2, r1, r3)
        L1d:
            java.util.ArrayList r4 = r8.f50047d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList r4 = r8.f50047d
            java.lang.Object r4 = r4.get(r2)
            P7 r4 = (p000.C1009P7) r4
            int r5 = r4.f11348a
            if (r5 >= 0) goto L5b
            int r5 = r5 + r3
            if (r5 >= r9) goto L5b
            r4.f11348a = r5
            int r2 = r2 + 1
            goto L1d
        L39:
            java.util.ArrayList r2 = r8.f50047d
            int r2 = p000.AbstractC11439iW1.m30310b(r2, r9, r3)
        L3f:
            java.util.ArrayList r4 = r8.f50047d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList r4 = r8.f50047d
            java.lang.Object r4 = r4.get(r2)
            P7 r4 = (p000.C1009P7) r4
            int r5 = r4.f11348a
            if (r5 < 0) goto L5b
            int r5 = r3 - r5
            int r5 = -r5
            r4.f11348a = r5
            int r2 = r2 + 1
            goto L3f
        L5b:
            if (r0 <= 0) goto L72
            int[] r2 = r8.f50045b
            int r3 = r9 * 5
            int r4 = r0 * 5
            int r5 = r1 * 5
            if (r9 >= r1) goto L6c
            int r4 = r4 + r3
            p000.AbstractC7626li.m32288g0(r4, r3, r5, r2, r2)
            goto L72
        L6c:
            int r6 = r5 + r4
            int r3 = r3 + r4
            p000.AbstractC7626li.m32288g0(r5, r6, r3, r2, r2)
        L72:
            if (r9 >= r1) goto L76
            int r1 = r9 + r0
        L76:
            int r2 = r8.m31575o()
            if (r1 >= r2) goto L7d
            goto L82
        L7d:
            java.lang.String r3 = "Check failed"
            p000.AbstractC6613gC.m29747a(r3)
        L82:
            if (r1 >= r2) goto Lad
            int[] r3 = r8.f50045b
            int r4 = r1 * 5
            int r4 = r4 + 2
            r3 = r3[r4]
            r5 = -2
            if (r3 <= r5) goto L91
            r6 = r3
            goto L97
        L91:
            int r6 = r8.m31576p()
            int r6 = r6 + r3
            int r6 = r6 - r5
        L97:
            if (r6 >= r9) goto L9a
            goto La1
        L9a:
            int r7 = r8.m31576p()
            int r7 = r7 - r6
            int r7 = r7 - r5
            int r6 = -r7
        La1:
            if (r6 == r3) goto La7
            int[] r3 = r8.f50045b
            r3[r4] = r6
        La7:
            int r1 = r1 + 1
            if (r1 != r9) goto L82
            int r1 = r1 + r0
            goto L82
        Lad:
            r8.f50050g = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11602jW1.m31542B(int):void");
    }

    /* renamed from: C */
    public final void m31543C(int i, int i2) {
        int i3 = this.f50055l;
        int i4 = this.f50054k;
        int i5 = this.f50056m;
        if (i4 != i) {
            Object[] objArr = this.f50046c;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
        }
        int min = Math.min(i2 + 1, m31576p());
        if (i5 != min) {
            int length = this.f50046c.length - i3;
            if (min < i5) {
                int m31578r = m31578r(min);
                int m31578r2 = m31578r(i5);
                int i7 = this.f50050g;
                while (m31578r < m31578r2) {
                    int i8 = (m31578r * 5) + 4;
                    int i9 = this.f50045b[i8];
                    if (!(i9 >= 0)) {
                        AbstractC6613gC.m29747a("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f50045b[i8] = -((length - i9) + 1);
                    m31578r++;
                    if (m31578r == i7) {
                        m31578r += this.f50051h;
                    }
                }
            } else {
                int m31578r3 = m31578r(i5);
                int m31578r4 = m31578r(min);
                while (m31578r3 < m31578r4) {
                    int i10 = (m31578r3 * 5) + 4;
                    int i11 = this.f50045b[i10];
                    if (!(i11 < 0)) {
                        AbstractC6613gC.m29747a("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f50045b[i10] = i11 + length + 1;
                    m31578r3++;
                    if (m31578r3 == this.f50050g) {
                        m31578r3 += this.f50051h;
                    }
                }
            }
            this.f50056m = min;
        }
        this.f50054k = i;
    }

    /* renamed from: D */
    public final Object m31544D(int i) {
        int m31578r = m31578r(i);
        int[] iArr = this.f50045b;
        if ((iArr[(m31578r * 5) + 1] & 1073741824) != 0) {
            return this.f50046c[m31569h(m31568g(m31578r, iArr))];
        }
        return null;
    }

    /* renamed from: E */
    public final int m31545E(int i, int[] iArr) {
        int i2 = iArr[(m31578r(i) * 5) + 2];
        return i2 > -2 ? i2 : (m31576p() + i2) - (-2);
    }

    /* renamed from: F */
    public final Object m31546F(Object obj) {
        if (this.f50057n > 0) {
            m31584x(1, this.f50065v);
        }
        Object[] objArr = this.f50046c;
        int i = this.f50052i;
        this.f50052i = i + 1;
        Object obj2 = objArr[m31569h(i)];
        if (this.f50052i > this.f50053j) {
            AbstractC6613gC.m29747a("Writing to an invalid slot");
        }
        this.f50046c[m31569h(this.f50052i - 1)] = obj;
        return obj2;
    }

    /* renamed from: G */
    public final void m31547G() {
        int i;
        C12349o31 c12349o31 = this.f50067x;
        if (c12349o31 != null) {
            while (c12349o31.f53714b != 0) {
                int m34169W = AbstractC13032sC2.m34169W(c12349o31);
                int m31578r = m31578r(m34169W);
                int i2 = m34169W + 1;
                int m31581u = m31581u(m34169W) + m34169W;
                while (true) {
                    if (i2 >= m31581u) {
                        i = 0;
                        break;
                    } else {
                        if ((this.f50045b[(m31578r(i2) * 5) + 1] & 201326592) != 0) {
                            i = 1;
                            break;
                        }
                        i2 += m31581u(i2);
                    }
                }
                int[] iArr = this.f50045b;
                int i3 = (m31578r * 5) + 1;
                int i4 = iArr[i3];
                if (((67108864 & i4) != 0 ? 1 : 0) != i) {
                    iArr[i3] = (i << 26) | ((-67108865) & i4);
                    int m31545E = m31545E(m34169W, iArr);
                    if (m31545E >= 0) {
                        AbstractC13032sC2.m34183g(c12349o31, m31545E);
                    }
                }
            }
        }
    }

    /* renamed from: H */
    public final boolean m31548H() {
        if (!(this.f50057n == 0)) {
            AbstractC6613gC.m29747a("Cannot remove group while inserting");
        }
        int i = this.f50063t;
        int i2 = this.f50052i;
        int m31568g = m31568g(m31578r(i), this.f50045b);
        int m31552L = m31552L();
        m31555O(this.f50065v);
        C12349o31 c12349o31 = this.f50067x;
        if (c12349o31 != null) {
            while (true) {
                int i3 = c12349o31.f53714b;
                if (i3 == 0) {
                    break;
                }
                if (i3 == 0) {
                    FB1.m2135H0("IntList is empty.");
                    throw null;
                }
                if (c12349o31.f53713a[0] < i) {
                    break;
                }
                AbstractC13032sC2.m34169W(c12349o31);
            }
        }
        boolean m31549I = m31549I(i, this.f50063t - i);
        m31550J(m31568g, this.f50052i - m31568g, i - 1);
        this.f50063t = i;
        this.f50052i = i2;
        this.f50058o -= m31552L;
        return m31549I;
    }

    /* renamed from: I */
    public final boolean m31549I(int i, int i2) {
        if (i2 > 0) {
            ArrayList arrayList = this.f50047d;
            m31542B(i);
            if (!arrayList.isEmpty()) {
                HashMap hashMap = this.f50048e;
                int i3 = i + i2;
                int m30310b = AbstractC11439iW1.m30310b(this.f50047d, i3, m31575o() - this.f50051h);
                if (m30310b >= this.f50047d.size()) {
                    m30310b--;
                }
                int i4 = m30310b + 1;
                int i5 = 0;
                while (m30310b >= 0) {
                    C1009P7 c1009p7 = (C1009P7) this.f50047d.get(m30310b);
                    int m31564c = m31564c(c1009p7);
                    if (m31564c < i) {
                        break;
                    }
                    if (m31564c < i3) {
                        c1009p7.f11348a = Integer.MIN_VALUE;
                        if (hashMap != null) {
                        }
                        if (i5 == 0) {
                            i5 = m30310b + 1;
                        }
                        i4 = m30310b;
                    }
                    m30310b--;
                }
                r0 = i4 < i5;
                if (r0) {
                    this.f50047d.subList(i4, i5).clear();
                }
            }
            this.f50050g = i;
            this.f50051h += i2;
            int i6 = this.f50056m;
            if (i6 > i) {
                this.f50056m = Math.max(i, i6 - i2);
            }
            int i7 = this.f50064u;
            if (i7 >= this.f50050g) {
                this.f50064u = i7 - i2;
            }
            int i8 = this.f50065v;
            if (i8 >= 0 && (this.f50045b[(m31578r(i8) * 5) + 1] & 67108864) != 0) {
                m31560T(i8);
            }
        }
        return r0;
    }

    /* renamed from: J */
    public final void m31550J(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.f50055l;
            int i5 = i + i2;
            m31543C(i5, i3);
            this.f50054k = i;
            this.f50055l = i4 + i2;
            AbstractC7626li.m32298q0(i, i5, null, this.f50046c);
            int i6 = this.f50053j;
            if (i6 >= i) {
                this.f50053j = i6 - i2;
            }
        }
    }

    /* renamed from: K */
    public final Object m31551K(int i, int i2, Object obj) {
        int m31554N = m31554N(m31578r(i), this.f50045b);
        int m31568g = m31568g(m31578r(i + 1), this.f50045b);
        int i3 = m31554N + i2;
        if (i3 < m31554N || i3 >= m31568g) {
            AbstractC6613gC.m29747a("Write to an invalid slot index " + i2 + " for group " + i);
        }
        int m31569h = m31569h(i3);
        Object[] objArr = this.f50046c;
        Object obj2 = objArr[m31569h];
        objArr[m31569h] = obj;
        return obj2;
    }

    /* renamed from: L */
    public final int m31552L() {
        int m31578r = m31578r(this.f50063t);
        int m30309a = AbstractC11439iW1.m30309a(m31578r, this.f50045b) + this.f50063t;
        this.f50063t = m30309a;
        this.f50052i = m31568g(m31578r(m30309a), this.f50045b);
        int i = this.f50045b[(m31578r * 5) + 1];
        if ((1073741824 & i) != 0) {
            return 1;
        }
        return i & 67108863;
    }

    /* renamed from: M */
    public final void m31553M() {
        int i = this.f50064u;
        this.f50063t = i;
        this.f50052i = m31568g(m31578r(i), this.f50045b);
    }

    /* renamed from: N */
    public final int m31554N(int i, int[] iArr) {
        if (i >= m31575o()) {
            return this.f50046c.length - this.f50055l;
        }
        int m30311c = AbstractC11439iW1.m30311c(i, iArr);
        return m30311c < 0 ? (this.f50046c.length - this.f50055l) + m30311c + 1 : m30311c;
    }

    /* renamed from: O */
    public final AbstractC9372Ni0 m31555O(int i) {
        C1009P7 m31558R;
        HashMap hashMap = this.f50048e;
        if (hashMap == null || (m31558R = m31558R(i)) == null) {
            return null;
        }
        return (AbstractC9372Ni0) hashMap.get(m31558R);
    }

    /* renamed from: P */
    public final void m31556P() {
        if (this.f50057n != 0) {
            AbstractC6613gC.m29747a("Key must be supplied when inserting");
        }
        Z81 z81 = C1472WB.f16785a;
        m31557Q(z81, false, z81, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    public final void m31557Q(Object obj, boolean z, Object obj2, int i) {
        int i2;
        int i3 = this.f50065v;
        Object[] objArr = this.f50057n > 0;
        this.f50061r.m3384c(this.f50058o);
        Z81 z81 = C1472WB.f16785a;
        if (objArr == true) {
            int i4 = this.f50063t;
            int m31568g = m31568g(m31578r(i4), this.f50045b);
            m31583w(1);
            this.f50052i = m31568g;
            this.f50053j = m31568g;
            int m31578r = m31578r(i4);
            int i5 = obj != z81 ? 1 : 0;
            int i6 = (z || obj2 == z81) ? 0 : 1;
            int m31539i = m31539i(m31568g, this.f50054k, this.f50055l, this.f50046c.length);
            if (m31539i >= 0 && this.f50056m < i4) {
                m31539i = -(((this.f50046c.length - this.f50055l) - m31539i) + 1);
            }
            int[] iArr = this.f50045b;
            int i7 = this.f50065v;
            int i8 = m31578r * 5;
            iArr[i8] = i;
            iArr[i8 + 1] = ((z ? 1 : 0) << 30) | (i5 << 29) | (i6 << 28);
            iArr[i8 + 2] = i7;
            iArr[i8 + 3] = 0;
            iArr[i8 + 4] = m31539i;
            int i9 = (z ? 1 : 0) + i5 + i6;
            if (i9 > 0) {
                m31584x(i9, i4);
                Object[] objArr2 = this.f50046c;
                int i10 = this.f50052i;
                if (z) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                if (i5 != 0) {
                    objArr2[i10] = obj;
                    i10++;
                }
                if (i6 != 0) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                this.f50052i = i10;
            }
            this.f50058o = 0;
            i2 = i4 + 1;
            this.f50065v = i4;
            this.f50063t = i2;
            if (i3 >= 0) {
                m31555O(i3);
            }
        } else {
            this.f50059p.m3384c(i3);
            this.f50060q.m3384c((m31575o() - this.f50051h) - this.f50064u);
            int i11 = this.f50063t;
            int m31578r2 = m31578r(i11);
            if (!AbstractC10379bz0.m10859k(obj2, z81)) {
                if (z) {
                    m31561U(this.f50063t, obj2);
                } else {
                    m31559S(obj2);
                }
            }
            this.f50052i = m31554N(m31578r2, this.f50045b);
            this.f50053j = m31568g(m31578r(this.f50063t + 1), this.f50045b);
            int[] iArr2 = this.f50045b;
            int i12 = m31578r2 * 5;
            this.f50058o = iArr2[i12 + 1] & 67108863;
            this.f50065v = i11;
            this.f50063t = i11 + 1;
            i2 = i11 + iArr2[i12 + 3];
        }
        this.f50064u = i2;
    }

    /* renamed from: R */
    public final C1009P7 m31558R(int i) {
        ArrayList arrayList;
        int m30313e;
        if (i < 0 || i >= m31576p() || (m30313e = AbstractC11439iW1.m30313e((arrayList = this.f50047d), i, m31576p())) < 0) {
            return null;
        }
        return (C1009P7) arrayList.get(m30313e);
    }

    /* renamed from: S */
    public final void m31559S(Object obj) {
        int m31578r = m31578r(this.f50063t);
        int i = (m31578r * 5) + 1;
        if ((this.f50045b[i] & 268435456) == 0) {
            AbstractC6613gC.m29747a("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.f50046c;
        int[] iArr = this.f50045b;
        objArr[m31569h(Integer.bitCount(iArr[i] >> 29) + m31568g(m31578r, iArr))] = obj;
    }

    /* renamed from: T */
    public final void m31560T(int i) {
        if (i >= 0) {
            C12349o31 c12349o31 = this.f50067x;
            if (c12349o31 == null) {
                c12349o31 = new C12349o31();
                this.f50067x = c12349o31;
            }
            AbstractC13032sC2.m34183g(c12349o31, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if ((r1[(r0 * 5) + 1] & 1073741824) != 0) goto L8;
     */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31561U(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.m31578r(r5)
            int[] r1 = r4.f50045b
            int r2 = r1.length
            if (r0 >= r2) goto L15
            int r2 = r0 * 5
            r3 = 1
            int r2 = r2 + r3
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto L15
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L2e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Updating the node of a group at "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " that was not created with as a node group"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            p000.AbstractC6613gC.m29747a(r5)
        L2e:
            java.lang.Object[] r5 = r4.f50046c
            int[] r1 = r4.f50045b
            int r0 = r4.m31568g(r0, r1)
            int r0 = r4.m31569h(r0)
            r5[r0] = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11602jW1.m31561U(int, java.lang.Object):void");
    }

    /* renamed from: a */
    public final void m31562a(int i) {
        boolean z = false;
        if (!(i >= 0)) {
            AbstractC6613gC.m29747a("Cannot seek backwards");
        }
        if (!(this.f50057n <= 0)) {
            AbstractC9119Iq1.m3679b("Cannot call seek() while inserting");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.f50063t + i;
        if (i2 >= this.f50065v && i2 <= this.f50064u) {
            z = true;
        }
        if (!z) {
            AbstractC6613gC.m29747a("Cannot seek outside the current group (" + this.f50065v + '-' + this.f50064u + ')');
        }
        this.f50063t = i2;
        int m31568g = m31568g(m31578r(i2), this.f50045b);
        this.f50052i = m31568g;
        this.f50053j = m31568g;
    }

    /* renamed from: b */
    public final C1009P7 m31563b(int i) {
        ArrayList arrayList = this.f50047d;
        int m30313e = AbstractC11439iW1.m30313e(arrayList, i, m31576p());
        if (m30313e >= 0) {
            return (C1009P7) arrayList.get(m30313e);
        }
        if (i > this.f50050g) {
            i = -(m31576p() - i);
        }
        C1009P7 c1009p7 = new C1009P7(i);
        arrayList.add(-(m30313e + 1), c1009p7);
        return c1009p7;
    }

    /* renamed from: c */
    public final int m31564c(C1009P7 c1009p7) {
        int i = c1009p7.f11348a;
        return i < 0 ? m31576p() + i : i;
    }

    /* renamed from: d */
    public final void m31565d() {
        int i = this.f50057n;
        this.f50057n = i + 1;
        if (i == 0) {
            this.f50060q.m3384c((m31575o() - this.f50051h) - this.f50064u);
        }
    }

    /* renamed from: e */
    public final void m31566e(boolean z) {
        this.f50066w = true;
        if (z && this.f50059p.f6110b == 0) {
            m31542B(m31576p());
            m31543C(this.f50046c.length - this.f50055l, this.f50050g);
            int i = this.f50054k;
            Arrays.fill(this.f50046c, i, this.f50055l + i, (Object) null);
            m31547G();
        }
        int[] iArr = this.f50045b;
        int i2 = this.f50050g;
        Object[] objArr = this.f50046c;
        int i3 = this.f50054k;
        ArrayList arrayList = this.f50047d;
        HashMap hashMap = this.f50048e;
        C12515p31 c12515p31 = this.f50049f;
        C11113gW1 c11113gW1 = this.f50044a;
        if (!c11113gW1.f45633g) {
            AbstractC9119Iq1.m3678a("Unexpected writer close()");
        }
        c11113gW1.f45633g = false;
        c11113gW1.f45627a = iArr;
        c11113gW1.f45628b = i2;
        c11113gW1.f45629c = objArr;
        c11113gW1.f45630d = i3;
        c11113gW1.f45635i = arrayList;
        c11113gW1.f45636j = hashMap;
        c11113gW1.f45637k = c12515p31;
    }

    /* renamed from: f */
    public final int m31567f(int i) {
        return m31568g(m31578r(i), this.f50045b);
    }

    /* renamed from: g */
    public final int m31568g(int i, int[] iArr) {
        if (i >= m31575o()) {
            return this.f50046c.length - this.f50055l;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.f50046c.length - this.f50055l) + i2 + 1 : i2;
    }

    /* renamed from: h */
    public final int m31569h(int i) {
        return (this.f50055l * (i < this.f50054k ? 0 : 1)) + i;
    }

    /* renamed from: j */
    public final void m31570j() {
        E31 e31;
        boolean z = this.f50057n > 0;
        int i = this.f50063t;
        int i2 = this.f50064u;
        int i3 = this.f50065v;
        int m31578r = m31578r(i3);
        int i4 = this.f50058o;
        int i5 = i - i3;
        int i6 = m31578r * 5;
        int i7 = i6 + 1;
        boolean z2 = (this.f50045b[i7] & 1073741824) != 0;
        C9078Hx0 c9078Hx0 = this.f50061r;
        if (z) {
            C12515p31 c12515p31 = this.f50062s;
            if (c12515p31 != null && (e31 = (E31) c12515p31.m35548b(i3)) != null) {
                Object[] objArr = e31.f3111a;
                int i8 = e31.f3112b;
                for (int i9 = 0; i9 < i8; i9++) {
                    m31546F(objArr[i9]);
                }
            }
            int[] iArr = this.f50045b;
            iArr[i6 + 3] = i5;
            AbstractC11439iW1.m30312d(m31578r, i4, iArr);
            int m3383b = c9078Hx0.m3383b();
            if (z2) {
                i4 = 1;
            }
            this.f50058o = m3383b + i4;
            int m31545E = m31545E(i3, this.f50045b);
            this.f50065v = m31545E;
            int m31576p = m31545E < 0 ? m31576p() : m31578r(m31545E + 1);
            int m31568g = m31576p >= 0 ? m31568g(m31576p, this.f50045b) : 0;
            this.f50052i = m31568g;
            this.f50053j = m31568g;
            return;
        }
        if (i != i2) {
            AbstractC6613gC.m29747a("Expected to be at the end of a group");
        }
        int[] iArr2 = this.f50045b;
        int i10 = i6 + 3;
        int i11 = iArr2[i10];
        int i12 = iArr2[i7] & 67108863;
        iArr2[i10] = i5;
        AbstractC11439iW1.m30312d(m31578r, i4, iArr2);
        int m3383b2 = this.f50059p.m3383b();
        this.f50064u = (m31575o() - this.f50051h) - this.f50060q.m3383b();
        this.f50065v = m3383b2;
        int m31545E2 = m31545E(i3, this.f50045b);
        int m3383b3 = c9078Hx0.m3383b();
        this.f50058o = m3383b3;
        if (m31545E2 == m3383b2) {
            this.f50058o = m3383b3 + (z2 ? 0 : i4 - i12);
            return;
        }
        int i13 = i5 - i11;
        int i14 = z2 ? 0 : i4 - i12;
        if (i13 != 0 || i14 != 0) {
            while (m31545E2 != 0 && m31545E2 != m3383b2 && (i14 != 0 || i13 != 0)) {
                int m31578r2 = m31578r(m31545E2);
                if (i13 != 0) {
                    int[] iArr3 = this.f50045b;
                    int i15 = (m31578r2 * 5) + 3;
                    iArr3[i15] = iArr3[i15] + i13;
                }
                if (i14 != 0) {
                    int[] iArr4 = this.f50045b;
                    AbstractC11439iW1.m30312d(m31578r2, (iArr4[(m31578r2 * 5) + 1] & 67108863) + i14, iArr4);
                }
                int[] iArr5 = this.f50045b;
                if ((iArr5[(m31578r2 * 5) + 1] & 1073741824) != 0) {
                    i14 = 0;
                }
                m31545E2 = m31545E(m31545E2, iArr5);
            }
        }
        this.f50058o += i14;
    }

    /* renamed from: k */
    public final void m31571k() {
        if (this.f50057n <= 0) {
            AbstractC9119Iq1.m3679b("Unbalanced begin/end insert");
        }
        int i = this.f50057n - 1;
        this.f50057n = i;
        if (i == 0) {
            if (this.f50061r.f6110b != this.f50059p.f6110b) {
                AbstractC6613gC.m29747a("startGroup/endGroup mismatch while inserting");
            }
            this.f50064u = (m31575o() - this.f50051h) - this.f50060q.m3383b();
        }
    }

    /* renamed from: l */
    public final void m31572l(int i) {
        boolean z = false;
        if (!(this.f50057n <= 0)) {
            AbstractC6613gC.m29747a("Cannot call ensureStarted() while inserting");
        }
        int i2 = this.f50065v;
        if (i2 != i) {
            if (i >= i2 && i < this.f50064u) {
                z = true;
            }
            if (!z) {
                AbstractC6613gC.m29747a("Started group at " + i + " must be a subgroup of the group at " + i2);
            }
            int i3 = this.f50063t;
            int i4 = this.f50052i;
            int i5 = this.f50053j;
            this.f50063t = i;
            m31556P();
            this.f50063t = i3;
            this.f50052i = i4;
            this.f50053j = i5;
        }
    }

    /* renamed from: m */
    public final void m31573m(int i, int i2, int i3) {
        if (i >= this.f50050g) {
            i = -((m31576p() - i) + 2);
        }
        while (i3 < i2) {
            this.f50045b[(m31578r(i3) * 5) + 2] = i;
            int i4 = this.f50045b[(m31578r(i3) * 5) + 3] + i3;
            m31573m(i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    /* renamed from: n */
    public final void m31574n(Function2 function2, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        Function2 function22 = function2;
        int m31545E = m31545E(i, this.f50045b);
        int m31576p = m31576p();
        int m31581u = m31581u(i) + i;
        int i6 = i;
        C12678q31 c12678q31 = null;
        C12349o31 c12349o31 = null;
        loop0: while (i6 < m31581u) {
            int m31567f = m31567f(i6);
            int i7 = i6 + 1;
            int m31567f2 = m31567f(i7);
            while (m31567f < m31567f2) {
                Object obj = this.f50046c[m31569h(m31567f)];
                if (!(obj instanceof C13692wG1) || (i5 = ((C13692wG1) obj).f59621b) < 0) {
                    i4 = m31545E;
                    function22.invoke(Integer.valueOf(m31567f), obj);
                } else {
                    int m31581u2 = m31581u(i6) + i6;
                    int i8 = i7;
                    int i9 = 0;
                    while (i8 < m31581u2 && i9 < i5) {
                        int m31578r = m31578r(i8);
                        int i10 = m31545E;
                        int[] iArr = this.f50045b;
                        int i11 = m31578r * 5;
                        i8 = iArr[i11 + 3] + i8;
                        if (i8 < m31581u2 && (iArr[i11 + 1] & C1848C.BUFFER_FLAG_LAST_SAMPLE) == 0) {
                            i9++;
                        }
                        m31545E = i10;
                    }
                    i4 = m31545E;
                    if (c12678q31 == null) {
                        int[] iArr2 = AbstractC8970Fx0.f4654a;
                        c12678q31 = new C12678q31();
                    }
                    if (c12349o31 == null) {
                        c12349o31 = new C12349o31();
                    }
                    c12678q31.m33468a(i8);
                    c12349o31.m32900a(i8);
                    c12349o31.m32900a(m31567f);
                }
                m31567f++;
                m31545E = i4;
            }
            int i12 = m31545E;
            m31545E = i7 < m31576p ? m31545E(i7, this.f50045b) : -1;
            if (m31545E != i6) {
                int i13 = i12;
                while (true) {
                    if (c12349o31 == null || c12678q31 == null || !c12678q31.m33472e(i6)) {
                        i2 = m31576p;
                    } else {
                        int i14 = c12349o31.f53714b;
                        int i15 = i14 / 2;
                        int i16 = 0;
                        int i17 = 0;
                        while (i16 < i15) {
                            int i18 = i16 * 2;
                            int i19 = m31576p;
                            int m32902c = c12349o31.m32902c(i18);
                            if (m32902c == i6) {
                                int m32902c2 = c12349o31.m32902c(i18 + 1);
                                function22.invoke(Integer.valueOf(m32902c2), this.f50046c[m31569h(m32902c2)]);
                            } else if (i18 != i17) {
                                int i20 = i17 + 1;
                                c12349o31.m32905f(i17, m32902c);
                                i17 += 2;
                                c12349o31.m32905f(i20, c12349o31.m32902c(i18 + 1));
                            } else {
                                i17 += 2;
                            }
                            i16++;
                            function22 = function2;
                            m31576p = i19;
                        }
                        i2 = m31576p;
                        if (i17 != i14) {
                            if (i17 < 0 || i17 > (i3 = c12349o31.f53714b) || i14 < 0 || i14 > i3) {
                                break loop0;
                            }
                            if (i14 < i17) {
                                FB1.m2131F0("The end index must be < start index");
                                throw null;
                            }
                            if (i14 != i17) {
                                if (i14 < i3) {
                                    int[] iArr3 = c12349o31.f53713a;
                                    AbstractC7626li.m32288g0(i17, i14, i3, iArr3, iArr3);
                                }
                                c12349o31.f53714b -= i14 - i17;
                            }
                        }
                    }
                    if (i6 != i && i13 != m31545E) {
                        i6 = i13;
                        m31576p = i2;
                        i13 = m31545E(i13, this.f50045b);
                        function22 = function2;
                    }
                }
                FB1.m2133G0("Index must be between 0 and size");
                throw null;
            }
            i2 = m31576p;
            function22 = function2;
            i6 = i7;
            m31576p = i2;
        }
    }

    /* renamed from: o */
    public final int m31575o() {
        return this.f50045b.length / 5;
    }

    /* renamed from: p */
    public final int m31576p() {
        return m31575o() - this.f50051h;
    }

    /* renamed from: q */
    public final Object m31577q(int i) {
        int m31578r = m31578r(i);
        int[] iArr = this.f50045b;
        int i2 = (m31578r * 5) + 1;
        if ((iArr[i2] & 268435456) == 0) {
            return C1472WB.f16785a;
        }
        return this.f50046c[Integer.bitCount(iArr[i2] >> 29) + m31568g(m31578r, iArr)];
    }

    /* renamed from: r */
    public final int m31578r(int i) {
        return (this.f50051h * (i < this.f50050g ? 0 : 1)) + i;
    }

    /* renamed from: s */
    public final int m31579s(int i) {
        return this.f50045b[m31578r(i) * 5];
    }

    /* renamed from: t */
    public final Object m31580t(int i) {
        int m31578r = m31578r(i);
        int[] iArr = this.f50045b;
        int i2 = m31578r * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) == 0) {
            return null;
        }
        return this.f50046c[Integer.bitCount(i3 >> 30) + iArr[i2 + 4]];
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f50063t + " end=" + this.f50064u + " size = " + m31576p() + " gap=" + this.f50050g + '-' + (this.f50050g + this.f50051h) + ')';
    }

    /* renamed from: u */
    public final int m31581u(int i) {
        return AbstractC11439iW1.m30309a(m31578r(i), this.f50045b);
    }

    /* renamed from: v */
    public final boolean m31582v(int i, int i2) {
        int m31575o;
        int m31581u;
        if (i2 == this.f50065v) {
            m31575o = this.f50064u;
        } else {
            C9078Hx0 c9078Hx0 = this.f50059p;
            if (i2 > c9078Hx0.m3382a(0)) {
                m31581u = m31581u(i2);
            } else {
                int[] iArr = c9078Hx0.f6109a;
                int min = Math.min(iArr.length, c9078Hx0.f6110b);
                int i3 = 0;
                while (true) {
                    if (i3 >= min) {
                        i3 = -1;
                        break;
                    }
                    if (iArr[i3] == i2) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    m31581u = m31581u(i2);
                } else {
                    m31575o = (m31575o() - this.f50051h) - this.f50060q.f6109a[i3];
                }
            }
            m31575o = m31581u + i2;
        }
        return i > i2 && i < m31575o;
    }

    /* renamed from: w */
    public final void m31583w(int i) {
        if (i > 0) {
            int i2 = this.f50063t;
            m31542B(i2);
            int i3 = this.f50050g;
            int i4 = this.f50051h;
            int[] iArr = this.f50045b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[max * 5];
                int i6 = max - i5;
                AbstractC7626li.m32288g0(0, 0, i3 * 5, iArr, iArr2);
                AbstractC7626li.m32288g0((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.f50045b = iArr2;
                i4 = i6;
            }
            int i7 = this.f50064u;
            if (i7 >= i3) {
                this.f50064u = i7 + i;
            }
            int i8 = i3 + i;
            this.f50050g = i8;
            this.f50051h = i4 - i;
            int m31539i = m31539i(i5 > 0 ? m31567f(i2 + i) : 0, this.f50056m >= i3 ? this.f50054k : 0, this.f50055l, this.f50046c.length);
            for (int i9 = i3; i9 < i8; i9++) {
                this.f50045b[(i9 * 5) + 4] = m31539i;
            }
            int i10 = this.f50056m;
            if (i10 >= i3) {
                this.f50056m = i10 + i;
            }
        }
    }

    /* renamed from: x */
    public final void m31584x(int i, int i2) {
        if (i > 0) {
            m31543C(this.f50052i, i2);
            int i3 = this.f50054k;
            int i4 = this.f50055l;
            if (i4 < i) {
                Object[] objArr = this.f50046c;
                int length = objArr.length;
                int i5 = length - i4;
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[max];
                for (int i6 = 0; i6 < max; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = max - i5;
                int i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(objArr, i8, objArr2, i3 + i7, length - i8);
                this.f50046c = objArr2;
                i4 = i7;
            }
            int i9 = this.f50053j;
            if (i9 >= i3) {
                this.f50053j = i9 + i;
            }
            this.f50054k = i3 + i;
            this.f50055l = i4 - i;
        }
    }

    /* renamed from: y */
    public final boolean m31585y(int i) {
        return (this.f50045b[(m31578r(i) * 5) + 1] & 1073741824) != 0;
    }
}

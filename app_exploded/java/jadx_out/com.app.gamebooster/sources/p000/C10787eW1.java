package p000;

import java.util.ArrayList;
import java.util.Collections;

/* renamed from: eW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10787eW1 {

    /* renamed from: h */
    public static final C8579za f44159h = new C8579za(20);

    /* renamed from: i */
    public static final C8579za f44160i = new C8579za(21);

    /* renamed from: a */
    public final int f44161a;

    /* renamed from: e */
    public int f44165e;

    /* renamed from: f */
    public int f44166f;

    /* renamed from: g */
    public int f44167g;

    /* renamed from: c */
    public final C10624dW1[] f44163c = new C10624dW1[5];

    /* renamed from: b */
    public final ArrayList f44162b = new ArrayList();

    /* renamed from: d */
    public int f44164d = -1;

    public C10787eW1(int i) {
        this.f44161a = i;
    }

    /* renamed from: a */
    public final void m29132a(float f, int i) {
        C10624dW1 c10624dW1;
        int i2 = this.f44164d;
        ArrayList arrayList = this.f44162b;
        if (i2 != 1) {
            Collections.sort(arrayList, f44159h);
            this.f44164d = 1;
        }
        int i3 = this.f44167g;
        C10624dW1[] c10624dW1Arr = this.f44163c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f44167g = i4;
            c10624dW1 = c10624dW1Arr[i4];
        } else {
            c10624dW1 = new C10624dW1();
        }
        int i5 = this.f44165e;
        this.f44165e = i5 + 1;
        c10624dW1.f43410a = i5;
        c10624dW1.f43411b = i;
        c10624dW1.f43412c = f;
        arrayList.add(c10624dW1);
        this.f44166f += i;
        while (true) {
            int i6 = this.f44166f;
            int i7 = this.f44161a;
            if (i6 <= i7) {
                return;
            }
            int i8 = i6 - i7;
            C10624dW1 c10624dW12 = (C10624dW1) arrayList.get(0);
            int i9 = c10624dW12.f43411b;
            if (i9 <= i8) {
                this.f44166f -= i9;
                arrayList.remove(0);
                int i10 = this.f44167g;
                if (i10 < 5) {
                    this.f44167g = i10 + 1;
                    c10624dW1Arr[i10] = c10624dW12;
                }
            } else {
                c10624dW12.f43411b = i9 - i8;
                this.f44166f -= i8;
            }
        }
    }

    /* renamed from: b */
    public final float m29133b() {
        int i = this.f44164d;
        ArrayList arrayList = this.f44162b;
        if (i != 0) {
            Collections.sort(arrayList, f44160i);
            this.f44164d = 0;
        }
        float f = 0.5f * this.f44166f;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C10624dW1 c10624dW1 = (C10624dW1) arrayList.get(i3);
            i2 += c10624dW1.f43411b;
            if (i2 >= f) {
                return c10624dW1.f43412c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((C10624dW1) AbstractC8323vk.m35196g(1, arrayList)).f43412c;
    }
}

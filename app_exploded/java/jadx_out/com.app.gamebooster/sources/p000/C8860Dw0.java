package p000;

import java.io.Serializable;

/* renamed from: Dw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8860Dw0 {

    /* renamed from: a */
    public final /* synthetic */ int f3017a;

    /* renamed from: b */
    public final C10174al0 f3018b;

    /* renamed from: c */
    public final C10174al0 f3019c;

    /* renamed from: d */
    public final C10174al0 f3020d;

    /* renamed from: e */
    public final C10174al0 f3021e;

    /* renamed from: f */
    public final Serializable f3022f;

    public C8860Dw0(String str) {
        this.f3017a = 1;
        this.f3022f = str;
        this.f3018b = new C10174al0(null, 1);
        this.f3019c = new C10174al0(null, 0);
        this.f3020d = new C10174al0(null, 1);
        this.f3021e = new C10174al0(null, 0);
    }

    /* renamed from: a */
    public final C10174al0 m1673a() {
        switch (this.f3017a) {
        }
        return this.f3021e;
    }

    /* renamed from: b */
    public final C10174al0 m1674b() {
        switch (this.f3017a) {
        }
        return this.f3018b;
    }

    /* renamed from: c */
    public final C10174al0 m1675c() {
        switch (this.f3017a) {
        }
        return this.f3020d;
    }

    /* renamed from: d */
    public final C10174al0 m1676d() {
        switch (this.f3017a) {
        }
        return this.f3019c;
    }

    public final String toString() {
        switch (this.f3017a) {
            case 0:
                return AbstractC7626li.m32268F0((C8860Dw0[]) this.f3022f, null, "innermostOf(", ")", null, 57);
            default:
                String str = (String) this.f3022f;
                return str != null ? AbstractC9327Mm1.m4803j(')', "RectRulers(", str) : super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8860Dw0(C8860Dw0[] c8860Dw0Arr) {
        this.f3017a = 0;
        this.f3022f = c8860Dw0Arr;
        int length = c8860Dw0Arr.length;
        C10174al0[] c10174al0Arr = new C10174al0[length];
        for (int i = 0; i < length; i++) {
            c10174al0Arr[i] = ((C8860Dw0[]) this.f3022f)[i].m1674b();
        }
        this.f3018b = new C10174al0(new Im2(c10174al0Arr, 0), 1);
        int length2 = ((C8860Dw0[]) this.f3022f).length;
        C10174al0[] c10174al0Arr2 = new C10174al0[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            c10174al0Arr2[i2] = ((C8860Dw0[]) this.f3022f)[i2].m1676d();
        }
        this.f3019c = new C10174al0(new C10024Zk0(c10174al0Arr2, 0), 0);
        int length3 = ((C8860Dw0[]) this.f3022f).length;
        C10174al0[] c10174al0Arr3 = new C10174al0[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            c10174al0Arr3[i3] = ((C8860Dw0[]) this.f3022f)[i3].m1675c();
        }
        this.f3020d = new C10174al0(new Im2(c10174al0Arr3, 1), 1);
        int length4 = ((C8860Dw0[]) this.f3022f).length;
        C10174al0[] c10174al0Arr4 = new C10174al0[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            c10174al0Arr4[i4] = ((C8860Dw0[]) this.f3022f)[i4].m1673a();
        }
        this.f3021e = new C10174al0(new C10024Zk0(c10174al0Arr4, 1), 0);
    }
}

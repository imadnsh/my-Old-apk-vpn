package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: dG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10591dG0 {

    /* renamed from: g */
    public static final C10591dG0 f43265g = new C10591dG0(null, null, null, null, null, null);

    /* renamed from: a */
    public final Function1 f43266a;

    /* renamed from: b */
    public final Function1 f43267b;

    /* renamed from: c */
    public final Function1 f43268c;

    /* renamed from: d */
    public final Function1 f43269d;

    /* renamed from: e */
    public final Function1 f43270e;

    /* renamed from: f */
    public final Function1 f43271f;

    public C10591dG0(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16) {
        this.f43266a = function1;
        this.f43267b = function12;
        this.f43268c = function13;
        this.f43269d = function14;
        this.f43270e = function15;
        this.f43271f = function16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10591dG0)) {
            return false;
        }
        C10591dG0 c10591dG0 = (C10591dG0) obj;
        return this.f43266a == c10591dG0.f43266a && this.f43267b == c10591dG0.f43267b && this.f43268c == c10591dG0.f43268c && this.f43269d == c10591dG0.f43269d && this.f43270e == c10591dG0.f43270e && this.f43271f == c10591dG0.f43271f;
    }

    public final int hashCode() {
        Function1 function1 = this.f43266a;
        int hashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function12 = this.f43267b;
        int hashCode2 = (hashCode + (function12 != null ? function12.hashCode() : 0)) * 31;
        Function1 function13 = this.f43268c;
        int hashCode3 = (hashCode2 + (function13 != null ? function13.hashCode() : 0)) * 31;
        Function1 function14 = this.f43269d;
        int hashCode4 = (hashCode3 + (function14 != null ? function14.hashCode() : 0)) * 31;
        Function1 function15 = this.f43270e;
        int hashCode5 = (hashCode4 + (function15 != null ? function15.hashCode() : 0)) * 31;
        Function1 function16 = this.f43271f;
        return hashCode5 + (function16 != null ? function16.hashCode() : 0);
    }
}

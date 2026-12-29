package p000;

import java.util.ArrayList;

/* renamed from: v72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13506v72 {

    /* renamed from: b */
    public static final C13506v72 f58855b = new C13506v72(0);

    /* renamed from: c */
    public static final C13506v72 f58856c = new C13506v72(1);

    /* renamed from: d */
    public static final C13506v72 f58857d = new C13506v72(2);

    /* renamed from: a */
    public final int f58858a;

    public C13506v72(int i) {
        this.f58858a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13506v72) {
            return this.f58858a == ((C13506v72) obj).f58858a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f58858a;
    }

    public final String toString() {
        int i = this.f58858a;
        if (i == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return GD0.m2531m(new StringBuilder("TextDecoration["), AbstractC13220tP0.m34641a(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}

package p000;

import java.util.HashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class NZ0 implements InterfaceC1604YE {

    /* renamed from: a */
    public final int f10256a;

    /* renamed from: b */
    public final boolean f10257b;

    public NZ0(String str, int i, boolean z) {
        this.f10256a = i;
        this.f10257b = z;
    }

    @Override // p000.InterfaceC1604YE
    /* renamed from: a */
    public final InterfaceC0278EE mo4126a(IU0 iu0, C13393uU0 c13393uU0, AbstractC8526ym abstractC8526ym) {
        if (((HashSet) iu0.f6412n.f7670b).contains(JU0.f7178a)) {
            return new OZ0(this);
        }
        AS0.m177b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MergePaths{mode=");
        int i = this.f10256a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "EXCLUDE_INTERSECTIONS" : "INTERSECT" : "SUBTRACT" : "ADD" : "MERGE");
        sb.append('}');
        return sb.toString();
    }
}

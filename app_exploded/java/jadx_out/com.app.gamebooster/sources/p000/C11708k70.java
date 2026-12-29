package p000;

import java.io.File;
import java.util.List;

/* renamed from: k70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11708k70 {

    /* renamed from: a */
    public final File f50610a;

    /* renamed from: b */
    public final Object f50611b;

    public C11708k70(File file, List list) {
        this.f50610a = file;
        this.f50611b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11708k70)) {
            return false;
        }
        C11708k70 c11708k70 = (C11708k70) obj;
        return this.f50610a.equals(c11708k70.f50610a) && this.f50611b.equals(c11708k70.f50611b);
    }

    public final int hashCode() {
        return this.f50611b.hashCode() + (this.f50610a.hashCode() * 31);
    }

    public final String toString() {
        return "FilePathComponents(root=" + this.f50610a + ", segments=" + this.f50611b + ')';
    }
}

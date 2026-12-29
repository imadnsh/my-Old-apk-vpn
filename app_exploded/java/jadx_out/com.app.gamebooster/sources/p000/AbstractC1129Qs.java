package p000;

import com.ironsource.C5126m4;
import java.io.File;

/* renamed from: Qs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1129Qs implements Comparable {

    /* renamed from: a */
    public final String f12735a;

    /* renamed from: b */
    public final long f12736b;

    /* renamed from: c */
    public final long f12737c;

    /* renamed from: d */
    public final boolean f12738d;

    /* renamed from: e */
    public final File f12739e;

    /* renamed from: f */
    public final long f12740f;

    public AbstractC1129Qs(String str, long j, long j2, long j3, File file) {
        this.f12735a = str;
        this.f12736b = j;
        this.f12737c = j2;
        this.f12738d = file != null;
        this.f12739e = file;
        this.f12740f = j3;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC1129Qs abstractC1129Qs) {
        String str = abstractC1129Qs.f12735a;
        String str2 = this.f12735a;
        if (!str2.equals(str)) {
            return str2.compareTo(abstractC1129Qs.f12735a);
        }
        long j = this.f12736b - abstractC1129Qs.f12736b;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
        sb.append(this.f12736b);
        sb.append(", ");
        return GD0.m2527i(this.f12737c, C5126m4.j.f36039e, sb);
    }
}

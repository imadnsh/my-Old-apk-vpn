package p000;

import android.net.Uri;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Assertions;
import com.ironsource.C3335Cc;
import com.ironsource.C5126m4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: SJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1221SJ {

    /* renamed from: j */
    public static final /* synthetic */ int f13779j = 0;

    /* renamed from: a */
    public final Uri f13780a;

    /* renamed from: b */
    public final long f13781b;

    /* renamed from: c */
    public final int f13782c;

    /* renamed from: d */
    public final byte[] f13783d;

    /* renamed from: e */
    public final Map f13784e;

    /* renamed from: f */
    public final long f13785f;

    /* renamed from: g */
    public final long f13786g;

    /* renamed from: h */
    public final String f13787h;

    /* renamed from: i */
    public final int f13788i;

    static {
        MediaLibraryInfo.registerModule("media3.datasource");
    }

    public C1221SJ(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2) {
        Assertions.checkArgument(j + j2 >= 0);
        Assertions.checkArgument(j2 >= 0);
        Assertions.checkArgument(j3 > 0 || j3 == -1);
        this.f13780a = (Uri) Assertions.checkNotNull(uri);
        this.f13781b = j;
        this.f13782c = i;
        this.f13783d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f13784e = Collections.unmodifiableMap(new HashMap(map));
        this.f13785f = j2;
        this.f13786g = j3;
        this.f13787h = str;
        this.f13788i = i2;
    }

    /* renamed from: a */
    public final C1156RJ m6675a() {
        C1156RJ c1156rj = new C1156RJ();
        c1156rj.f13025a = this.f13780a;
        c1156rj.f13026b = this.f13781b;
        c1156rj.f13027c = this.f13782c;
        c1156rj.f13028d = this.f13783d;
        c1156rj.f13029e = this.f13784e;
        c1156rj.f13030f = this.f13785f;
        c1156rj.f13031g = this.f13786g;
        c1156rj.f13032h = this.f13787h;
        c1156rj.f13033i = this.f13788i;
        return c1156rj;
    }

    /* renamed from: b */
    public final C1221SJ m6676b(long j, long j2) {
        if (j == 0 && this.f13786g == j2) {
            return this;
        }
        return new C1221SJ(this.f13780a, this.f13781b, this.f13782c, this.f13783d, this.f13784e, this.f13785f + j, j2, this.f13787h, this.f13788i);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        int i = this.f13782c;
        if (i == 1) {
            str = C3335Cc.f28222a;
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.f13780a);
        sb.append(", ");
        sb.append(this.f13785f);
        sb.append(", ");
        sb.append(this.f13786g);
        sb.append(", ");
        sb.append(this.f13787h);
        sb.append(", ");
        return AbstractC0804Lz.m4590g(this.f13788i, C5126m4.j.f36039e, sb);
    }
}

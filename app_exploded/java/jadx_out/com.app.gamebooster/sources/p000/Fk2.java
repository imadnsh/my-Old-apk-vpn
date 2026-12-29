package p000;

import android.net.Uri;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Fk2 implements V01 {

    /* renamed from: b */
    public static final Set f4498b = Collections.unmodifiableSet(new HashSet(Arrays.asList(C5614g.f40092e, "https")));

    /* renamed from: a */
    public final V01 f4499a;

    public Fk2(V01 v01) {
        this.f4499a = v01;
    }

    @Override // p000.V01
    /* renamed from: a */
    public final boolean mo296a(Object obj) {
        return f4498b.contains(((Uri) obj).getScheme());
    }

    @Override // p000.V01
    /* renamed from: b */
    public final U01 mo297b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        return this.f4499a.mo297b(new C8776Ch0(((Uri) obj).toString()), i, i2, c8721Bg1);
    }
}

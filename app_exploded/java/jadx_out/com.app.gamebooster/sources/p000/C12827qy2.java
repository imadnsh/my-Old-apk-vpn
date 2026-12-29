package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.ironsource.C5126m4;
import com.safedk.android.utils.C5668j;
import java.util.ArrayList;
import java.util.List;

/* renamed from: qy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C12827qy2 {

    /* renamed from: a */
    @JQ1("probe_info")
    private Mx2 f55867a;

    /* renamed from: b */
    @JQ1("server_hostname")
    private String f55868b;

    /* renamed from: c */
    @JQ1("resolved_ip")
    private String f55869c;

    /* renamed from: d */
    @JQ1(C5126m4.i.f35966g0)
    private long f55870d;

    /* renamed from: e */
    @JQ1("completed")
    private long f55871e;

    /* renamed from: f */
    @JQ1(C5668j.f41191c)
    private Jw2 f55872f;

    /* renamed from: g */
    @JQ1("messages")
    private List<String> f55873g = null;

    /* renamed from: h */
    @JQ1("pings")
    private List<String> f55874h = null;

    /* renamed from: i */
    @JQ1(BackendInternalErrorDeserializer.ERRORS)
    private C12498ox2 f55875i;

    /* renamed from: j */
    @JQ1("user_city")
    private String f55876j;

    /* renamed from: a */
    public final List m33732a() {
        return this.f55873g;
    }

    /* renamed from: b */
    public final void m33733b(long j) {
        this.f55870d = j;
    }

    /* renamed from: c */
    public final void m33734c(Jw2 jw2) {
        this.f55872f = jw2;
    }

    /* renamed from: d */
    public final void m33735d(C12498ox2 c12498ox2) {
        this.f55875i = c12498ox2;
    }

    /* renamed from: e */
    public final void m33736e(Mx2 mx2) {
        this.f55867a = mx2;
    }

    /* renamed from: f */
    public final void m33737f(String str) {
        this.f55868b = str;
    }

    /* renamed from: g */
    public final void m33738g(ArrayList arrayList) {
        this.f55873g = arrayList;
    }

    /* renamed from: h */
    public final List m33739h() {
        return this.f55874h;
    }

    /* renamed from: i */
    public final void m33740i(long j) {
        this.f55871e = j;
    }

    /* renamed from: j */
    public final void m33741j(String str) {
        this.f55869c = str;
    }

    /* renamed from: k */
    public final void m33742k(ArrayList arrayList) {
        this.f55874h = arrayList;
    }

    /* renamed from: l */
    public final void m33743l(String str) {
        this.f55876j = str;
    }
}

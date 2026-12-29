package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* renamed from: pt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12647pt0 {

    /* renamed from: a */
    public final InterfaceC11817kp0 f55160a;

    /* renamed from: b */
    public long f55161b;

    /* renamed from: c */
    public int f55162c;

    /* renamed from: d */
    public final int f55163d;

    /* renamed from: e */
    public final long f55164e;

    /* renamed from: f */
    public final boolean f55165f;

    /* renamed from: pt0$a */
    public static final class C7920a {
        public /* synthetic */ C7920a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7920a() {
        }
    }

    static {
        new C7920a(null);
    }

    public C12647pt0(InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f55160a = interfaceC11817kp0;
        this.f55161b = -1L;
        this.f55163d = 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSInAppMessageDisplayStats{lastDisplayTime=");
        sb.append(this.f55161b);
        sb.append(", displayQuantity=");
        sb.append(this.f55162c);
        sb.append(", displayLimit=");
        sb.append(this.f55163d);
        sb.append(", displayDelay=");
        return AbstractC8432xM.m35721g(sb, this.f55164e, '}');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12647pt0(int i, long j, InterfaceC11817kp0 interfaceC11817kp0) {
        this(interfaceC11817kp0);
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "time");
        this.f55162c = i;
        this.f55161b = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12647pt0(JSONObject jSONObject, InterfaceC11817kp0 interfaceC11817kp0) {
        this(interfaceC11817kp0);
        AbstractC10379bz0.m10865q(jSONObject, "json");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "time");
        this.f55165f = true;
        Object obj = jSONObject.get("limit");
        Object obj2 = jSONObject.get("delay");
        if (obj instanceof Integer) {
            this.f55163d = ((Number) obj).intValue();
        }
        if (obj2 instanceof Long) {
            this.f55164e = ((Number) obj2).longValue();
        } else if (obj2 instanceof Integer) {
            this.f55164e = ((Number) obj2).intValue();
        }
    }
}

package p000;

import java.util.List;
import java.util.Objects;

/* renamed from: Rb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9573Rb0 {

    /* renamed from: a */
    public String f13225a;

    /* renamed from: b */
    public String f13226b;

    /* renamed from: c */
    public List f13227c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9573Rb0)) {
            return false;
        }
        C9573Rb0 c9573Rb0 = (C9573Rb0) obj;
        return Objects.equals(this.f13225a, c9573Rb0.f13225a) && Objects.equals(this.f13226b, c9573Rb0.f13226b) && Objects.equals(this.f13227c, c9573Rb0.f13227c);
    }

    public final int hashCode() {
        return Objects.hash(this.f13225a, this.f13226b, this.f13227c);
    }
}

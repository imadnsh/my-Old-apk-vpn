package p000;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* renamed from: rg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12934rg0 {

    /* renamed from: a */
    public final List f56315a;

    /* renamed from: b */
    public final Object f56316b;

    public C12934rg0(List list, List list2) {
        AbstractC10379bz0.m10865q(list, "topics");
        this.f56315a = list;
        this.f56316b = list2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12934rg0)) {
            return false;
        }
        List list = this.f56315a;
        int size = list.size();
        C12934rg0 c12934rg0 = (C12934rg0) obj;
        List list2 = c12934rg0.f56315a;
        ?? r3 = c12934rg0.f56316b;
        if (size != list2.size()) {
            return false;
        }
        ?? r1 = this.f56316b;
        return r1.size() == r3.size() && new HashSet(list).equals(new HashSet(c12934rg0.f56315a)) && new HashSet((Collection) r1).equals(new HashSet((Collection) r3));
    }

    public final int hashCode() {
        return Objects.hash(this.f56315a, this.f56316b);
    }

    public final String toString() {
        return "GetTopicsResponse: Topics=" + this.f56315a + ", EncryptedTopics=" + this.f56316b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12934rg0(List list) {
        this(list, C12994s00.f56619a);
        AbstractC10379bz0.m10865q(list, "topics");
    }
}

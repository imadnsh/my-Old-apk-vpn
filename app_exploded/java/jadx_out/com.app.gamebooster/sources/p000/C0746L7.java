package p000;

import java.util.Map;

/* renamed from: L7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0746L7 {

    /* renamed from: a */
    public final String f8436a;

    /* renamed from: b */
    public final String f8437b;

    /* renamed from: c */
    public final String f8438c;

    /* renamed from: d */
    public final String f8439d;

    /* renamed from: e */
    public final Map f8440e;

    public C0746L7(String str, String str2, String str3, String str4, Map map) {
        this.f8436a = str;
        this.f8437b = str2;
        this.f8438c = str3;
        this.f8439d = str4;
        this.f8440e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0746L7)) {
            return false;
        }
        C0746L7 c0746l7 = (C0746L7) obj;
        return AbstractC10379bz0.m10859k(this.f8436a, c0746l7.f8436a) && AbstractC10379bz0.m10859k(this.f8437b, c0746l7.f8437b) && AbstractC10379bz0.m10859k(this.f8438c, c0746l7.f8438c) && AbstractC10379bz0.m10859k(this.f8439d, c0746l7.f8439d) && AbstractC10379bz0.m10859k(this.f8440e, c0746l7.f8440e);
    }

    public final int hashCode() {
        String str = this.f8436a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f8437b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f8438c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f8439d;
        return this.f8440e.hashCode() + ((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder m34593k = AbstractC13186t92.m34593k("Event(eventPayload=", this.f8436a, ", firebaseEventName=", this.f8437b, ", adjustEventToken=");
        AbstractC8323vk.m35210u(m34593k, this.f8438c, ", onceKey=", this.f8439d, ", props=");
        m34593k.append(this.f8440e);
        m34593k.append(")");
        return m34593k.toString();
    }
}

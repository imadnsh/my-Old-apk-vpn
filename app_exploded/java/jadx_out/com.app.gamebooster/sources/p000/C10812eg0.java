package p000;

/* renamed from: eg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10812eg0 implements Cloneable {

    /* renamed from: a */
    public C10084a91 f44301a;

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C10812eg0 clone() {
        try {
            return (C10812eg0) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public final boolean m29176b(Object obj) {
        if (obj instanceof C10812eg0) {
            return AbstractC10992fl2.m29624b(this.f44301a, ((C10812eg0) obj).f44301a);
        }
        return false;
    }

    /* renamed from: c */
    public final int m29177c() {
        C10084a91 c10084a91 = this.f44301a;
        if (c10084a91 != null) {
            return c10084a91.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C10812eg0) && m29176b(obj);
    }

    public final int hashCode() {
        return m29177c();
    }
}

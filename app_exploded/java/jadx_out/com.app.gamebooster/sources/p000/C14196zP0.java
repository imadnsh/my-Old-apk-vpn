package p000;

/* renamed from: zP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14196zP0 extends AP0 {

    /* renamed from: a */
    public final C8093sJ f61817a;

    public C14196zP0(C8093sJ c8093sJ) {
        this.f61817a = c8093sJ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C14196zP0.class != obj.getClass()) {
            return false;
        }
        return this.f61817a.equals(((C14196zP0) obj).f61817a);
    }

    public final int hashCode() {
        return this.f61817a.hashCode() + (C14196zP0.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.f61817a + '}';
    }
}

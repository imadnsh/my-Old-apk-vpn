package p000;

import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IQ0 {

    /* renamed from: a */
    public final Locale f6358a;

    public IQ0(Locale locale) {
        this.f6358a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IQ0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC10379bz0.m10859k(this.f6358a.toLanguageTag(), ((IQ0) obj).f6358a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f6358a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f6358a.toLanguageTag();
    }
}

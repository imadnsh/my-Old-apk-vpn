package io.sentry.internal.gestures;

import android.view.View;
import io.sentry.util.AbstractC7386b;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* renamed from: io.sentry.internal.gestures.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7215b {

    /* renamed from: a */
    public final WeakReference f48807a;

    /* renamed from: b */
    public final String f48808b;

    /* renamed from: c */
    public final String f48809c;

    /* renamed from: d */
    public final String f48810d = "old_view_system";

    public C7215b(View view, String str, String str2) {
        this.f48807a = new WeakReference(view);
        this.f48808b = str;
        this.f48809c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7215b.class != obj.getClass()) {
            return false;
        }
        C7215b c7215b = (C7215b) obj;
        return AbstractC7386b.m31268i(this.f48808b, c7215b.f48808b) && AbstractC7386b.m31268i(this.f48809c, c7215b.f48809c) && AbstractC7386b.m31268i(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f48807a, this.f48809c, null});
    }
}

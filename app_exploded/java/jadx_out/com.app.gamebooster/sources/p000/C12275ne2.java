package p000;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.p027io.IOUtils;

/* renamed from: ne2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12275ne2 {

    /* renamed from: b */
    public final View f53355b;

    /* renamed from: a */
    public final HashMap f53354a = new HashMap();

    /* renamed from: c */
    public final ArrayList f53356c = new ArrayList();

    public C12275ne2(View view) {
        this.f53355b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12275ne2)) {
            return false;
        }
        C12275ne2 c12275ne2 = (C12275ne2) obj;
        return this.f53355b == c12275ne2.f53355b && this.f53354a.equals(c12275ne2.f53354a);
    }

    public final int hashCode() {
        return this.f53354a.hashCode() + (this.f53355b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder m4816w = AbstractC9327Mm1.m4816w("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        m4816w.append(this.f53355b);
        m4816w.append(IOUtils.LINE_SEPARATOR_UNIX);
        String m4593j = AbstractC0804Lz.m4593j(m4816w.toString(), "    values:");
        HashMap hashMap = this.f53354a;
        for (String str : hashMap.keySet()) {
            m4593j = m4593j + "    " + str + ": " + hashMap.get(str) + IOUtils.LINE_SEPARATOR_UNIX;
        }
        return m4593j;
    }
}

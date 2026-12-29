package com.adjust.sdk.sig;

import java.util.Iterator;

/* renamed from: com.adjust.sdk.sig.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC2434o extends AbstractC2469w {
    /* renamed from: a */
    public static String m11413a(Iterable iterable, String str, String str2, InterfaceC2450r0 interfaceC2450r0) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str);
        Iterator it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            if (interfaceC2450r0 != null) {
                sb.append((CharSequence) interfaceC2450r0.mo11147a(next));
            } else {
                if (next != null ? next instanceof CharSequence : true) {
                    sb.append((CharSequence) next);
                } else if (next instanceof Character) {
                    sb.append(((Character) next).charValue());
                } else {
                    sb.append((CharSequence) next.toString());
                }
            }
        }
        sb.append((CharSequence) str2);
        return sb.toString();
    }
}

package p000;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;

/* renamed from: eo2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10838eo2 {

    /* renamed from: a */
    public C13650w11 f44414a;

    /* renamed from: b */
    public final Tn2 f44415b;

    /* renamed from: c */
    public final String f44416c;

    public C10838eo2(C13650w11 c13650w11, Tn2 tn2, String str) {
        AbstractC10379bz0.m10865q(tn2, "definition");
        this.f44414a = c13650w11;
        this.f44415b = tn2;
        this.f44416c = str;
    }

    /* renamed from: a */
    public final String m29202a() {
        String str = this.f44416c;
        return str == null ? AbstractC8323vk.m35212w(this.f44414a.f59470b.f55264a, "_", this.f44415b.f14988a) : str;
    }

    /* renamed from: b */
    public final void m29203b(View view) {
        CodedException unexpectedException;
        CodedException codedException;
        Tn2 tn2 = this.f44415b;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        try {
            tn2.getClass();
        } catch (Throwable th) {
            if ((view instanceof Z10) || (view instanceof I10)) {
                return;
            }
            if (th instanceof CodedException) {
                codedException = (CodedException) th;
            } else {
                if (th instanceof expo.modules.core.errors.CodedException) {
                    expo.modules.core.errors.CodedException codedException2 = (expo.modules.core.errors.CodedException) th;
                    unexpectedException = new CodedException(codedException2.mo29222a(), codedException2.getMessage(), codedException2.getCause());
                } else {
                    unexpectedException = new UnexpectedException(th);
                }
                codedException = unexpectedException;
            }
            AbstractC1217SF.f13761a.m6923p("❌ '" + view + "' wasn't able to destroy itself", codedException);
            tn2.getClass();
            Tn2.m7099a(view, codedException);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0050 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051 A[Catch: all -> 0x0058, DONT_GENERATE, FINALLY_INSNS, TryCatch #1 {all -> 0x0058, blocks: (B:18:0x0042, B:20:0x0046, B:26:0x0051, B:28:0x0055, B:29:0x007f, B:30:0x005a, B:32:0x005e, B:34:0x0079), top: B:17:0x0042 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList m29204c(android.view.View r10, com.facebook.react.bridge.ReadableMap r11) {
        /*
            r9 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r10, r0)
            Tn2 r0 = r9.f44415b
            java.util.Map r0 = r0.f14991d
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.facebook.react.bridge.ReadableMapKeySetIterator r2 = r11.keySetIterator()
        L12:
            boolean r3 = r2.hasNextKey()
            if (r3 == 0) goto Lae
            java.lang.String r3 = r2.nextKey()
            java.lang.Object r4 = r0.get(r3)
            bD r4 = (p000.C1937bD) r4
            if (r4 == 0) goto L12
            com.facebook.react.bridge.Dynamic r5 = r11.getDynamic(r3)     // Catch: java.lang.Throwable -> L41
            w11 r6 = r9.f44414a     // Catch: java.lang.Throwable -> L41
            n11 r6 = r6.f59469a     // Catch: java.lang.Throwable -> L41
            qK1 r6 = r6.f52875a     // Catch: java.lang.Throwable -> L41
            if (r6 == 0) goto L39
            java.lang.ref.WeakReference r6 = r6.f55443b     // Catch: java.lang.Throwable -> L41
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L41
            hg r6 = (p000.C6709hg) r6     // Catch: java.lang.Throwable -> L41
            goto L3a
        L39:
            r6 = 0
        L3a:
            r4.m10630a(r5, r10, r6)     // Catch: java.lang.Throwable -> L41
        L3d:
            r1.add(r3)
            goto L12
        L41:
            r4 = move-exception
            boolean r5 = r10 instanceof p000.Z10     // Catch: java.lang.Throwable -> L58
            if (r5 != 0) goto L4d
            boolean r5 = r10 instanceof p000.I10     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L4b
            goto L4d
        L4b:
            r5 = 0
            goto L4e
        L4d:
            r5 = 1
        L4e:
            if (r5 == 0) goto L51
            goto L3d
        L51:
            boolean r5 = r4 instanceof expo.modules.kotlin.exception.CodedException     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            expo.modules.kotlin.exception.CodedException r4 = (expo.modules.kotlin.exception.CodedException) r4     // Catch: java.lang.Throwable -> L58
            goto L7f
        L58:
            r10 = move-exception
            goto Laa
        L5a:
            boolean r5 = r4 instanceof expo.modules.core.errors.CodedException     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L79
            expo.modules.kotlin.exception.CodedException r5 = new expo.modules.kotlin.exception.CodedException     // Catch: java.lang.Throwable -> L58
            r6 = r4
            expo.modules.core.errors.CodedException r6 = (expo.modules.core.errors.CodedException) r6     // Catch: java.lang.Throwable -> L58
            java.lang.String r6 = r6.mo29222a()     // Catch: java.lang.Throwable -> L58
            r7 = r4
            expo.modules.core.errors.CodedException r7 = (expo.modules.core.errors.CodedException) r7     // Catch: java.lang.Throwable -> L58
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L58
            expo.modules.core.errors.CodedException r4 = (expo.modules.core.errors.CodedException) r4     // Catch: java.lang.Throwable -> L58
            java.lang.Throwable r4 = r4.getCause()     // Catch: java.lang.Throwable -> L58
            r5.<init>(r6, r7, r4)     // Catch: java.lang.Throwable -> L58
        L77:
            r4 = r5
            goto L7f
        L79:
            expo.modules.kotlin.exception.UnexpectedException r5 = new expo.modules.kotlin.exception.UnexpectedException     // Catch: java.lang.Throwable -> L58
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L58
            goto L77
        L7f:
            T41 r5 = p000.AbstractC1217SF.f13761a     // Catch: java.lang.Throwable -> L58
            java.lang.String r6 = r9.m29202a()     // Catch: java.lang.Throwable -> L58
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L58
            r7.<init>()     // Catch: java.lang.Throwable -> L58
            java.lang.String r8 = "❌ Cannot set the '"
            r7.append(r8)     // Catch: java.lang.Throwable -> L58
            r7.append(r6)     // Catch: java.lang.Throwable -> L58
            java.lang.String r6 = "' prop on the '"
            r7.append(r6)     // Catch: java.lang.Throwable -> L58
            r7.append(r10)     // Catch: java.lang.Throwable -> L58
            java.lang.String r6 = "'"
            r7.append(r6)     // Catch: java.lang.Throwable -> L58
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Throwable -> L58
            r5.m6923p(r6, r4)     // Catch: java.lang.Throwable -> L58
            p000.Tn2.m7099a(r10, r4)     // Catch: java.lang.Throwable -> L58
            goto L3d
        Laa:
            r1.add(r3)
            throw r10
        Lae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10838eo2.m29204c(android.view.View, com.facebook.react.bridge.ReadableMap):java.util.ArrayList");
    }
}

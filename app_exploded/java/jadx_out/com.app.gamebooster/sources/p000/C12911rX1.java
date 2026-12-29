package p000;

import android.content.Context;
import org.apache.commons.p027io.IOUtils;

/* renamed from: rX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C12911rX1 extends C13074sX1 {
    /* renamed from: a */
    public static C12911rX1 m33835a(String str, Context context, AbstractC13237tX1[] abstractC13237tX1Arr) {
        StringBuilder m4597n = AbstractC0804Lz.m4597n("couldn't find DSO to load: ", str, "\n\texisting SO sources: ");
        for (int i = 0; i < abstractC13237tX1Arr.length; i++) {
            m4597n.append("\n\t\tSoSource ");
            m4597n.append(i);
            m4597n.append(": ");
            m4597n.append(abstractC13237tX1Arr[i].toString());
        }
        if (context != null) {
            m4597n.append("\n\tNative lib dir: ");
            m4597n.append(context.getApplicationInfo().nativeLibraryDir);
            m4597n.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return new C12911rX1(str, m4597n.toString());
    }
}

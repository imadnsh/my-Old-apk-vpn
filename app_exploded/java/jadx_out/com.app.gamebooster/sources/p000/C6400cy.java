package p000;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.apache.commons.p027io.IOUtils;

/* renamed from: cy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6400cy {

    /* renamed from: a */
    public final String f42954a;

    /* renamed from: b */
    public final HashMap f42955b = new HashMap();

    public C6400cy(String str) {
        this.f42954a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    public final File m28624a(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        AbstractC10379bz0.m10862n(encodedPath);
        int m35596H0 = AbstractC13814x12.m35596H0(encodedPath, IOUtils.DIR_SEPARATOR_UNIX, 1, 4);
        String substring = encodedPath.substring(1, m35596H0);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        String decode = Uri.decode(substring);
        String substring2 = encodedPath.substring(m35596H0 + 1);
        AbstractC10379bz0.m10864p(substring2, "substring(...)");
        String decode2 = Uri.decode(substring2);
        AbstractC10379bz0.m10864p(decode2, "decode(...)");
        File file = (File) this.f42955b.get(decode);
        if (file == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4807n(uri, "Unable to find configured root for "));
        }
        File file2 = new File(file, decode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            AbstractC10379bz0.m10862n(canonicalFile);
            C11708k70 m1341p0 = Cg2.m1341p0(canonicalFile);
            ?? r2 = m1341p0.f50611b;
            C11708k70 m1341p02 = Cg2.m1341p0(file);
            ?? r3 = m1341p02.f50611b;
            boolean equals = m1341p0.f50610a.equals(m1341p02.f50610a);
            boolean z = false;
            if (equals && r2.size() >= r3.size()) {
                z = r2.subList(0, r3.size()).equals(r3);
            }
            if (z) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            throw new IllegalArgumentException(AbstractC8432xM.m35718d(file2, "Failed to resolve canonical path for "));
        }
    }
}

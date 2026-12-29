package p000;

import org.apache.commons.p027io.IOUtils;

/* renamed from: zc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14224zc0 {

    /* renamed from: d */
    public static final C14224zc0 f61901d = new C14224zc0("", "", false);

    /* renamed from: e */
    public static final C14224zc0 f61902e = new C14224zc0(IOUtils.LINE_SEPARATOR_UNIX, "  ", true);

    /* renamed from: a */
    public final String f61903a;

    /* renamed from: b */
    public final String f61904b;

    /* renamed from: c */
    public final boolean f61905c;

    public C14224zc0(String str, String str2, boolean z) {
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f61903a = str;
        this.f61904b = str2;
        this.f61905c = z;
    }
}

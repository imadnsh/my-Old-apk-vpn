package p000;

import java.sql.Date;
import java.sql.Timestamp;
import p000.NY1;
import p000.OY1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class SY1 {

    /* renamed from: a */
    public static final boolean f13969a;

    /* renamed from: b */
    public static final RY1 f13970b;

    /* renamed from: c */
    public static final RY1 f13971c;

    /* renamed from: d */
    public static final NY1.C0906a f13972d;

    /* renamed from: e */
    public static final OY1.C0971a f13973e;

    /* renamed from: f */
    public static final PY1 f13974f;

    static {
        boolean z;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        f13969a = z;
        if (z) {
            f13970b = new RY1(Date.class, 0);
            f13971c = new RY1(Timestamp.class, 1);
            f13972d = NY1.f10254b;
            f13973e = OY1.f10952b;
            f13974f = QY1.f12527b;
            return;
        }
        f13970b = null;
        f13971c = null;
        f13972d = null;
        f13973e = null;
        f13974f = null;
    }
}

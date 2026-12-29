package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class R10 {

    /* renamed from: b */
    public static final R10 f12853b;

    /* renamed from: c */
    public static final R10 f12854c;

    /* renamed from: d */
    public static final R10 f12855d;

    /* renamed from: e */
    public static final R10 f12856e;

    /* renamed from: f */
    public static final R10 f12857f;

    /* renamed from: g */
    public static final /* synthetic */ R10[] f12858g;

    /* renamed from: a */
    public final String f12859a;

    static {
        R10 r10 = new R10("CAPTURED_TYPE_SCOPE", 0, "No member resolution should be done on captured type, it used only during constraint system resolution");
        f12853b = r10;
        R10 r102 = new R10("INTEGER_LITERAL_TYPE_SCOPE", 1, "Scope for integer literal type (%s)");
        f12854c = r102;
        R10 r103 = new R10("ERASED_RECEIVER_TYPE_SCOPE", 2, "Error scope for erased receiver type");
        R10 r104 = new R10("SCOPE_FOR_ABBREVIATION_TYPE", 3, "Scope for abbreviation %s");
        f12855d = r104;
        R10 r105 = new R10("STUB_TYPE_SCOPE", 4, "Scope for stub type %s");
        R10 r106 = new R10("NON_CLASSIFIER_SUPER_TYPE_SCOPE", 5, "A scope for common supertype which is not a normal classifier");
        R10 r107 = new R10("ERROR_TYPE_SCOPE", 6, "Scope for error type %s");
        f12856e = r107;
        R10 r108 = new R10("UNSUPPORTED_TYPE_SCOPE", 7, "Scope for unsupported type %s");
        R10 r109 = new R10("SCOPE_FOR_ERROR_CLASS", 8, "Error scope for class %s with arguments: %s");
        f12857f = r109;
        R10[] r10Arr = {r10, r102, r103, r104, r105, r106, r107, r108, r109, new R10("SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE", 9, "Error resolution candidate for call %s")};
        f12858g = r10Arr;
        LV1.m4405s(r10Arr);
    }

    public R10(String str, int i, String str2) {
        this.f12859a = str2;
    }

    public static R10 valueOf(String str) {
        return (R10) Enum.valueOf(R10.class, str);
    }

    public static R10[] values() {
        return (R10[]) f12858g.clone();
    }
}

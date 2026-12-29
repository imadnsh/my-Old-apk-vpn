package p000;

import android.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: m72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC12036m72 {

    /* renamed from: b */
    public static final /* synthetic */ EnumC12036m72[] f52138b;

    /* renamed from: a */
    public final Object f52139a;

    static {
        EnumC12036m72[] enumC12036m72Arr = {new EnumC12036m72("Cut", 0, R.string.cut, R.attr.actionModeCutDrawable, AbstractC0677K8.f7685n), new EnumC12036m72("Copy", 1, R.string.copy, R.attr.actionModeCopyDrawable, AbstractC0677K8.f7686o), new EnumC12036m72("Paste", 2, R.string.paste, R.attr.actionModePasteDrawable, AbstractC0677K8.f7687p), new EnumC12036m72("SelectAll", 3, R.string.selectAll, R.attr.actionModeSelectAllDrawable, AbstractC0677K8.f7688q), new EnumC12036m72("Autofill", 4, R.string.autofill, 0, AbstractC0677K8.f7689r)};
        f52138b = enumC12036m72Arr;
        LV1.m4405s(enumC12036m72Arr);
    }

    public EnumC12036m72(String str, int i, int i2, int i3, Object obj) {
        this.f52139a = obj;
    }

    public static EnumC12036m72 valueOf(String str) {
        return (EnumC12036m72) Enum.valueOf(EnumC12036m72.class, str);
    }

    public static EnumC12036m72[] values() {
        return (EnumC12036m72[]) f52138b.clone();
    }
}

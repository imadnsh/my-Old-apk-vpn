package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Az0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC8704Az0 implements Iterator {

    /* renamed from: a */
    public static final EnumC8704Az0 f728a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC8704Az0[] f729b;

    static {
        EnumC8704Az0 enumC8704Az0 = new EnumC8704Az0("INSTANCE", 0);
        f728a = enumC8704Az0;
        f729b = new EnumC8704Az0[]{enumC8704Az0};
    }

    public static EnumC8704Az0 valueOf(String str) {
        return (EnumC8704Az0) Enum.valueOf(EnumC8704Az0.class, str);
    }

    public static EnumC8704Az0[] values() {
        return (EnumC8704Az0[]) f729b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Cg2.m1291D(false, "no calls to next() since the last call to remove()");
    }
}

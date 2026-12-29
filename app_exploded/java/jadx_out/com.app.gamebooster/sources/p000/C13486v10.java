package p000;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.Serializable;
import kotlin.enums.EnumEntries;

/* renamed from: v10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13486v10 extends AbstractC7581l1 implements EnumEntries, Serializable {

    /* renamed from: a */
    public final Enum[] f58777a;

    public C13486v10(Enum[] enumArr) {
        AbstractC10379bz0.m10865q(enumArr, RemoteConfigConstants.ResponseFieldKey.ENTRIES);
        this.f58777a = enumArr;
    }

    @Override // p000.AbstractC7580l0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r4 = (Enum) obj;
        AbstractC10379bz0.m10865q(r4, "element");
        return ((Enum) AbstractC7626li.m32263A0(r4.ordinal(), this.f58777a)) == r4;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        Enum[] enumArr = this.f58777a;
        int length = enumArr.length;
        c6667h1.getClass();
        C6667h1.m29974b(i, length);
        return enumArr[i];
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        return this.f58777a.length;
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r4 = (Enum) obj;
        AbstractC10379bz0.m10865q(r4, "element");
        int ordinal = r4.ordinal();
        if (((Enum) AbstractC7626li.m32263A0(ordinal, this.f58777a)) == r4) {
            return ordinal;
        }
        return -1;
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r4 = (Enum) obj;
        AbstractC10379bz0.m10865q(r4, "element");
        int ordinal = r4.ordinal();
        if (((Enum) AbstractC7626li.m32263A0(ordinal, this.f58777a)) == r4) {
            return ordinal;
        }
        return -1;
    }
}

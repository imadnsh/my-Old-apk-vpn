package com.adjust.sdk.sig;

import java.io.Serializable;
import p000.GD0;

/* renamed from: com.adjust.sdk.sig.f0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2390f0 extends AbstractC2379d implements Serializable {

    /* renamed from: a */
    public final Enum[] f22987a;

    public C2390f0(Enum[] enumArr) {
        this.f22987a = enumArr;
    }

    @Override // com.adjust.sdk.sig.AbstractC2379d
    /* renamed from: a */
    public final int mo11385a() {
        return this.f22987a.length;
    }

    @Override // com.adjust.sdk.sig.AbstractC2379d, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        Enum[] enumArr = this.f22987a;
        int ordinal = r5.ordinal();
        return ((ordinal < 0 || ordinal >= enumArr.length) ? null : enumArr[ordinal]) == r5;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.f22987a;
        int length = enumArr.length;
        if (i < 0 || i >= length) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", length, ", size: "));
        }
        return enumArr[i];
    }

    @Override // com.adjust.sdk.sig.AbstractC2379d, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        int ordinal = r5.ordinal();
        Enum[] enumArr = this.f22987a;
        if (((ordinal < 0 || ordinal >= enumArr.length) ? null : enumArr[ordinal]) == r5) {
            return ordinal;
        }
        return -1;
    }

    @Override // com.adjust.sdk.sig.AbstractC2379d, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        int ordinal = r5.ordinal();
        Enum[] enumArr = this.f22987a;
        if (((ordinal < 0 || ordinal >= enumArr.length) ? null : enumArr[ordinal]) == r5) {
            return ordinal;
        }
        return -1;
    }
}

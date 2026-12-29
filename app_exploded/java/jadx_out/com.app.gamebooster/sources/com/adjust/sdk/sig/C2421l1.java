package com.adjust.sdk.sig;

import p000.AbstractC0804Lz;

/* renamed from: com.adjust.sdk.sig.l1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2421l1 {

    /* renamed from: a */
    public final boolean f23013a;

    /* renamed from: b */
    public final boolean f23014b;

    /* renamed from: c */
    public final int f23015c;

    public C2421l1(boolean z, boolean z2, int i) {
        this.f23013a = z;
        this.f23014b = z2;
        this.f23015c = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonConfiguration(encodeDefaults=");
        sb.append(this.f23013a);
        sb.append(", ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=");
        sb.append(this.f23014b);
        sb.append(", prettyPrintIndent='    ', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='type', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=");
        int i = this.f23015c;
        return AbstractC0804Lz.m4595l(i != 1 ? i != 2 ? i != 3 ? "null" : "POLYMORPHIC" : "ALL_JSON_OBJECTS" : "NONE", ", exceptionsWithDebugInfo=true)", sb);
    }
}

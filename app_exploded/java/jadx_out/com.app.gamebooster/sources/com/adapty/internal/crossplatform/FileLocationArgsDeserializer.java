package com.adapty.internal.crossplatform;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.LB0;
import p000.MB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/FileLocationArgsDeserializer;", "LMB0;", "Lcom/adapty/internal/crossplatform/FileLocationArgs;", "<init>", "()V", "LPB0;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/crossplatform/FileLocationArgs;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class FileLocationArgsDeserializer implements MB0 {
    @Override // p000.MB0
    public FileLocationArgs deserialize(PB0 json, Type typeOfT, LB0 context) {
        Object obj;
        Object obj2;
        AbstractC10379bz0.m10865q(json, "json");
        AbstractC10379bz0.m10865q(typeOfT, "typeOfT");
        AbstractC10379bz0.m10865q(context, "context");
        C11071gC0 c11071gC0 = json instanceof C11071gC0 ? (C11071gC0) json : null;
        if (c11071gC0 != null) {
            try {
                String mo5561n = c11071gC0.m29756w("asset_id").mo5561n();
                int length = mo5561n.length();
                obj = mo5561n;
                if (length <= 0) {
                    obj = null;
                }
            } catch (Throwable th) {
                obj = AbstractC13426uh0.m34972o(th);
            }
            boolean z = obj instanceof C11411iI1;
            Object obj3 = obj;
            if (z) {
                obj3 = null;
            }
            String str = (String) obj3;
            if (str != null) {
                return new FileLocationArgs(str);
            }
            try {
                String mo5561n2 = c11071gC0.m29756w("path").mo5561n();
                int length2 = mo5561n2.length();
                obj2 = mo5561n2;
                if (length2 <= 0) {
                    obj2 = null;
                }
            } catch (Throwable th2) {
                obj2 = AbstractC13426uh0.m34972o(th2);
            }
            boolean z2 = obj2 instanceof C11411iI1;
            Object obj4 = obj2;
            if (z2) {
                obj4 = null;
            }
            String str2 = (String) obj4;
            if (str2 != null) {
                return new FileLocationArgs(str2);
            }
        }
        return null;
    }
}

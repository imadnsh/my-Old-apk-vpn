package com.adapty.internal.crossplatform;

import android.net.Uri;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.GU1;
import p000.InterfaceC12867rC0;
import p000.InterfaceC13030sC0;
import p000.LB0;
import p000.MB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AndroidUriAdapter;", "LsC0;", "Landroid/net/Uri;", "LMB0;", "<init>", "()V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "LrC0;", "context", "LPB0;", "serialize", "(Landroid/net/Uri;Ljava/lang/reflect/Type;LrC0;)LPB0;", "json", "typeOfT", "LLB0;", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Landroid/net/Uri;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidUriAdapter implements InterfaceC13030sC0, MB0 {
    @Override // p000.MB0
    public Uri deserialize(PB0 json, Type typeOfT, LB0 context) {
        AbstractC10379bz0.m10865q(json, "json");
        AbstractC10379bz0.m10865q(typeOfT, "typeOfT");
        AbstractC10379bz0.m10865q(context, "context");
        Uri parse = Uri.parse(json.mo5561n());
        AbstractC10379bz0.m10864p(parse, "parse(json.asString)");
        return parse;
    }

    @Override // p000.InterfaceC13030sC0
    public PB0 serialize(Uri src, Type typeOfSrc, InterfaceC12867rC0 context) {
        AbstractC10379bz0.m10865q(src, "src");
        AbstractC10379bz0.m10865q(typeOfSrc, "typeOfSrc");
        AbstractC10379bz0.m10865q(context, "context");
        PB0 m2633c = ((GU1) context).m2633c(src.toString());
        AbstractC10379bz0.m10864p(m2633c, "context.serialize(src.toString())");
        return m2633c;
    }
}

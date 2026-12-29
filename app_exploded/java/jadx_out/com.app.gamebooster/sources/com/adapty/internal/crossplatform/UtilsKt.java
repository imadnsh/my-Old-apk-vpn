package com.adapty.internal.crossplatform;

import android.util.Base64;
import com.adjust.sdk.Constants;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.C11071gC0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b0\n*\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0011\u001a\u00020\u0010*\u00020\b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0014\u001a\u00020\u0010*\u00020\b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0017\u001a\u00020\u0010*\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u0019\u001a\u00020\u0010*\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001b\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m32050d2 = {"", "fromBase64", "(Ljava/lang/String;)Ljava/lang/String;", "toBase64", "className", "Ljava/lang/Class;", "getClassForNameOrNull", "(Ljava/lang/String;)Ljava/lang/Class;", "LgC0;", "property", "Lkotlin/Pair;", "LPB0;", "kotlin.jvm.PlatformType", "removeNode", "(LgC0;Ljava/lang/String;)Lkotlin/Pair;", "node", "LTi2;", "addNodeIfNotEmpty", "(LgC0;Lkotlin/Pair;)V", "fallback", "addNode", "(LgC0;Lkotlin/Pair;LPB0;)V", "targetJsonObject", "moveNodeIfExists", "(LgC0;LgC0;Ljava/lang/String;)V", "moveNode", "(LgC0;LgC0;Ljava/lang/String;LPB0;)V", "CLASS_KEY", "Ljava/lang/String;", "crossplatform_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class UtilsKt {
    public static final String CLASS_KEY = "class";

    public static final void addNode(C11071gC0 c11071gC0, Pair<String, ? extends PB0> pair, PB0 pb0) {
        AbstractC10379bz0.m10865q(c11071gC0, "<this>");
        AbstractC10379bz0.m10865q(pair, "node");
        AbstractC10379bz0.m10865q(pb0, "fallback");
        String str = (String) pair.f51157a;
        PB0 pb02 = (PB0) pair.f51158b;
        if (pb02 != null) {
            pb0 = pb02;
        }
        c11071gC0.m29749o(str, pb0);
    }

    public static final void addNodeIfNotEmpty(C11071gC0 c11071gC0, Pair<String, ? extends PB0> pair) {
        AbstractC10379bz0.m10865q(c11071gC0, "<this>");
        AbstractC10379bz0.m10865q(pair, "node");
        PB0 pb0 = (PB0) pair.f51158b;
        if (pb0 != null) {
            c11071gC0.m29749o((String) pair.f51157a, pb0);
        }
    }

    public static final String fromBase64(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        byte[] decode = Base64.decode(str, 0);
        AbstractC10379bz0.m10864p(decode, "decode(this, Base64.DEFAULT)");
        Charset forName = Charset.forName(Constants.ENCODING);
        AbstractC10379bz0.m10864p(forName, "forName(charsetName)");
        return new String(decode, forName);
    }

    public static final Class<?> getClassForNameOrNull(String str) {
        AbstractC10379bz0.m10865q(str, "className");
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final void moveNode(C11071gC0 c11071gC0, C11071gC0 c11071gC02, String str, PB0 pb0) {
        AbstractC10379bz0.m10865q(c11071gC0, "<this>");
        AbstractC10379bz0.m10865q(c11071gC02, "targetJsonObject");
        AbstractC10379bz0.m10865q(str, "property");
        AbstractC10379bz0.m10865q(pb0, "fallback");
        addNode(c11071gC02, removeNode(c11071gC0, str), pb0);
    }

    public static final void moveNodeIfExists(C11071gC0 c11071gC0, C11071gC0 c11071gC02, String str) {
        AbstractC10379bz0.m10865q(c11071gC0, "<this>");
        AbstractC10379bz0.m10865q(c11071gC02, "targetJsonObject");
        AbstractC10379bz0.m10865q(str, "property");
        addNodeIfNotEmpty(c11071gC02, removeNode(c11071gC0, str));
    }

    public static final Pair<String, PB0> removeNode(C11071gC0 c11071gC0, String str) {
        AbstractC10379bz0.m10865q(c11071gC0, "<this>");
        AbstractC10379bz0.m10865q(str, "property");
        return new Pair<>(str, c11071gC0.m29757x(str));
    }

    public static final String toBase64(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        Charset forName = Charset.forName(Constants.ENCODING);
        AbstractC10379bz0.m10864p(forName, "forName(charsetName)");
        byte[] bytes = str.getBytes(forName);
        AbstractC10379bz0.m10864p(bytes, "this as java.lang.String).getBytes(charset)");
        String encodeToString = Base64.encodeToString(bytes, 0);
        AbstractC10379bz0.m10864p(encodeToString, "encodeToString(this.toBy…UTF-8\")), Base64.DEFAULT)");
        return encodeToString;
    }
}

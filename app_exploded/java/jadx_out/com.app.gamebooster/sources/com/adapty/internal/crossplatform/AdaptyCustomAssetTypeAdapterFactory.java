package com.adapty.internal.crossplatform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.util.Base64;
import com.adapty.p007ui.AdaptyCustomAsset;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.AbstractC13426uh0;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C9696Ti0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\u0007*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f\"\u0004\b\u0000\u0010\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"¨\u0006$"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;", "Lqf2;", "Lcom/adapty/internal/crossplatform/FileLocationTransformer;", "transformFileLocation", "<init>", "(Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V", "LgC0;", "", "key", "getStringOrNull", "(LgC0;Ljava/lang/String;)Ljava/lang/String;", "", "getFloatOrNull", "(LgC0;Ljava/lang/String;)Ljava/lang/Float;", "Landroid/graphics/Bitmap;", "asBitmapOrNull", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "", "asColorOrNull", "(Ljava/lang/String;)Ljava/lang/Integer;", "colorString", "extractColor", "(Ljava/lang/String;)I", "rgbaColorString", "rgbaToArgbStr", "(Ljava/lang/String;)Ljava/lang/String;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi0;", "gson", "LRg2;", "type", "Lpf2;", "create", "(LTi0;LRg2;)Lpf2;", "Lcom/adapty/internal/crossplatform/FileLocationTransformer;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyCustomAssetTypeAdapterFactory implements InterfaceC12770qf2 {
    public static final int INVALID_COLOR = -1;
    public static final String POINTS = "points";
    public static final String TYPE = "type";
    public static final String VALUE = "value";
    public static final String VALUES = "values";
    private final FileLocationTransformer transformFileLocation;

    public AdaptyCustomAssetTypeAdapterFactory(FileLocationTransformer fileLocationTransformer) {
        AbstractC10379bz0.m10865q(fileLocationTransformer, "transformFileLocation");
        this.transformFileLocation = fileLocationTransformer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap asBitmapOrNull(String str) {
        Object m34972o;
        try {
            byte[] decode = Base64.decode(str, 0);
            m34972o = BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        return (Bitmap) m34972o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer asColorOrNull(String str) {
        Integer valueOf = Integer.valueOf(extractColor(str));
        if (valueOf.intValue() != -1) {
            return valueOf;
        }
        return null;
    }

    private final int extractColor(String colorString) {
        Object m34972o;
        try {
            if (colorString.length() == 9) {
                colorString = rgbaToArgbStr(colorString);
            }
            m34972o = Integer.valueOf(Color.parseColor(colorString));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        Integer num = (Integer) m34972o;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Float getFloatOrNull(C11071gC0 c11071gC0, String str) {
        Object m34972o;
        try {
            m34972o = c11071gC0.m29756w(str).mo5560m();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        Number number = (Number) m34972o;
        if (number != null) {
            return Float.valueOf(number.floatValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getStringOrNull(C11071gC0 c11071gC0, String str) {
        Object m34972o;
        try {
            m34972o = c11071gC0.m29756w(str).mo5561n();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        return (String) m34972o;
    }

    private final String rgbaToArgbStr(String rgbaColorString) {
        char[] charArray = rgbaColorString.toCharArray();
        AbstractC10379bz0.m10864p(charArray, "this as java.lang.String).toCharArray()");
        char c = charArray[7];
        char c2 = charArray[8];
        for (int i = 8; 2 < i; i--) {
            charArray[i] = charArray[i - 2];
        }
        charArray[1] = c;
        charArray[2] = c2;
        return new String(charArray);
    }

    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(final C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        if (!AdaptyCustomAsset.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC12607pf2 m7077g = gson.m7077g(PB0.class);
        AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory$create$result$1
            /* JADX WARN: Code restructure failed: missing block: B:121:0x01ba, code lost:
            
                r13 = r12.this$0.getStringOrNull(r13, "value");
             */
            /* JADX WARN: Code restructure failed: missing block: B:123:0x01c2, code lost:
            
                r13 = r12.this$0.asColorOrNull(r13);
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
            
                r4 = r2.asColorOrNull(r4);
             */
            /* JADX WARN: Code restructure failed: missing block: B:55:0x00bc, code lost:
            
                r0 = r12.this$0.getFloatOrNull(r13, "x0");
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
            
                r0 = r12.this$0.getStringOrNull(r13, "type");
             */
            @Override // p000.AbstractC12607pf2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.adapty.p007ui.AdaptyCustomAsset read(p000.C12541pC0 r13) {
                /*
                    Method dump skipped, instructions count: 488
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory$create$result$1.read(pC0):com.adapty.ui.AdaptyCustomAsset");
            }

            @Override // p000.AbstractC12607pf2
            public void write(HC0 out, AdaptyCustomAsset value) {
                AbstractC10379bz0.m10865q(out, "out");
                AbstractC10379bz0.m10865q(value, "value");
                out.mo1836i();
            }
        }.nullSafe();
        AbstractC10379bz0.m10863o(nullSafe, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory.create>");
        return nullSafe;
    }
}

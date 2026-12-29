package com.adapty.p007ui.internal.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a?\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u0010\u001a;\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u000b\u0010\u0014\u001a5\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000b\u0010\u0015\u001a)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000b\u0010\u0018\u001a1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000b\u0010\u001a\u001a1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000b\u0010\u001c\u001a1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000b\u0010 \u001a#\u0010#\u001a\u00020\"*\u00020!2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010'\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, m32050d2 = {"Landroid/content/Context;", "context", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "image", "", "boundsW", "boundsH", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;", "scaleType", "Landroid/graphics/Bitmap;", "getBitmap", "(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;IILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;)Landroid/graphics/Bitmap;", "Lkotlin/Pair;", "getImageNaturalSize", "(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lkotlin/Pair;", "(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;)Lkotlin/Pair;", "reqDim", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;", "dim", "(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;ILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;)Landroid/graphics/Bitmap;", "(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;ILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;)Landroid/graphics/Bitmap;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Base64Str;", "source", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Base64Str;ILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;)Landroid/graphics/Bitmap;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Uri;", "(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Uri;ILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;)Landroid/graphics/Bitmap;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;", "(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;ILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;)Landroid/graphics/Bitmap;", "Lkotlin/Function0;", "Ljava/io/InputStream;", "createInputStream", "(Lte0;ILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;)Landroid/graphics/Bitmap;", "Landroid/graphics/BitmapFactory$Options;", "LTi2;", "updateInSampleSize", "(Landroid/graphics/BitmapFactory$Options;ILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;)V", "initialDimValue", "reqDimValue", "calculateInSampleSize", "(II)I", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BitmapKt {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AdaptyUI.FlowConfiguration.Asset.Image.ScaleType.values().length];
            try {
                iArr[AdaptyUI.FlowConfiguration.Asset.Image.ScaleType.FIT_MAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptyUI.FlowConfiguration.Asset.Image.ScaleType.FIT_MIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AdaptyUI.FlowConfiguration.Asset.Image.Dimension.values().length];
            try {
                iArr2[AdaptyUI.FlowConfiguration.Asset.Image.Dimension.WIDTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AdaptyUI.FlowConfiguration.Asset.Image.Dimension.HEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final int calculateInSampleSize(int i, int i2) {
        int i3 = 1;
        if (i > i2) {
            while ((i / 2) / i3 >= i2) {
                i3 *= 2;
            }
        }
        return i3;
    }

    public static final Bitmap getBitmap(Context context, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite, int i, int i2, AdaptyUI.FlowConfiguration.Asset.Image.ScaleType scaleType) {
        AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(composite, "image");
        AbstractC10379bz0.m10865q(scaleType, "scaleType");
        int i3 = WhenMappings.$EnumSwitchMapping$0[scaleType.ordinal()];
        int i4 = 1;
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i4 = -1;
        }
        if ((i - i2) * i4 > 0) {
            dimension = AdaptyUI.FlowConfiguration.Asset.Image.Dimension.WIDTH;
        } else {
            dimension = AdaptyUI.FlowConfiguration.Asset.Image.Dimension.HEIGHT;
            i = i2;
        }
        return getBitmap(context, composite, i, dimension);
    }

    public static /* synthetic */ Bitmap getBitmap$default(Context context, AdaptyUI.FlowConfiguration.Asset.Composite composite, int i, AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            dimension = AdaptyUI.FlowConfiguration.Asset.Image.Dimension.WIDTH;
        }
        return getBitmap(context, (AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image>) composite, i, dimension);
    }

    public static final Pair<Integer, Integer> getImageNaturalSize(Context context, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite) {
        Object m34972o;
        Object m34972o2;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(composite, "image");
        try {
            m34972o = getImageNaturalSize(context, composite.getMain());
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        Pair<Integer, Integer> pair = (Pair) m34972o;
        if (pair != null) {
            return pair;
        }
        AdaptyUI.FlowConfiguration.Asset.Image fallback = composite.getFallback();
        if (fallback == null) {
            return null;
        }
        try {
            m34972o2 = getImageNaturalSize(context, fallback);
        } catch (Throwable th2) {
            m34972o2 = AbstractC13426uh0.m34972o(th2);
        }
        return (Pair) (m34972o2 instanceof C11411iI1 ? null : m34972o2);
    }

    private static final void updateInSampleSize(BitmapFactory.Options options, int i, AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension) {
        int i2;
        int i3 = WhenMappings.$EnumSwitchMapping$1[dimension.ordinal()];
        if (i3 == 1) {
            i2 = options.outWidth;
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = options.outHeight;
        }
        options.inSampleSize = calculateInSampleSize(i2, i);
    }

    public static /* synthetic */ Bitmap getBitmap$default(Context context, AdaptyUI.FlowConfiguration.Asset.Image image, int i, AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            dimension = AdaptyUI.FlowConfiguration.Asset.Image.Dimension.WIDTH;
        }
        return getBitmap(context, image, i, dimension);
    }

    public static final Bitmap getBitmap(Context context, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite, int i, AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension) {
        Object m34972o;
        Object m34972o2;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(composite, "image");
        AbstractC10379bz0.m10865q(dimension, "dim");
        try {
            m34972o = getBitmap(context, composite.getMain(), i, dimension);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            UtilsKt.log(AdaptyLogLevel.ERROR, new BitmapKt$getBitmap$2$1(m31478a));
            AdaptyUI.FlowConfiguration.Asset.Image fallback = composite.getFallback();
            m34972o = null;
            if (fallback != null) {
                try {
                    m34972o2 = getBitmap(context, fallback, i, dimension);
                } catch (Throwable th2) {
                    m34972o2 = AbstractC13426uh0.m34972o(th2);
                }
                Throwable m31478a2 = C11574jI1.m31478a(m34972o2);
                if (m31478a2 == null) {
                    m34972o = m34972o2;
                } else {
                    UtilsKt.log(AdaptyLogLevel.ERROR, new BitmapKt$getBitmap$2$3$1(m31478a2));
                }
                m34972o = (Bitmap) m34972o;
            }
        }
        return (Bitmap) m34972o;
    }

    private static final Pair<Integer, Integer> getImageNaturalSize(Context context, AdaptyUI.FlowConfiguration.Asset.Image image) {
        Object m34972o;
        InputStream open;
        Object m34972o2;
        AdaptyUI.FlowConfiguration.Asset.Image.Source source = image.getSource();
        if (source instanceof AdaptyUI.FlowConfiguration.Asset.Image.Source.Base64Str) {
            if (((AdaptyUI.FlowConfiguration.Asset.Image.Source.Base64Str) source).getImageBase64() != null) {
                try {
                    m34972o2 = Base64.decode(((AdaptyUI.FlowConfiguration.Asset.Image.Source.Base64Str) source).getImageBase64(), 0);
                } catch (Throwable th) {
                    m34972o2 = AbstractC13426uh0.m34972o(th);
                }
                if (m34972o2 instanceof C11411iI1) {
                    m34972o2 = null;
                }
                byte[] bArr = (byte[]) m34972o2;
                if (bArr != null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    int i = options.outWidth;
                    if (i <= 0 || options.outHeight <= 0) {
                        return null;
                    }
                    return new Pair<>(Integer.valueOf(i), Integer.valueOf(options.outHeight));
                }
            }
        } else if (source instanceof AdaptyUI.FlowConfiguration.Asset.Image.Source.Bitmap) {
            Bitmap bitmap = ((AdaptyUI.FlowConfiguration.Asset.Image.Source.Bitmap) source).getBitmap();
            if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                return new Pair<>(Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
            }
        } else {
            if (source instanceof AdaptyUI.FlowConfiguration.Asset.Image.Source.AndroidAsset) {
                try {
                    AssetManager assets = context.getAssets();
                    if (assets == null || (open = assets.open(((AdaptyUI.FlowConfiguration.Asset.Image.Source.AndroidAsset) source).getPath())) == null) {
                        m34972o = null;
                    } else {
                        try {
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeStream(open, null, options2);
                            int i2 = options2.outWidth;
                            m34972o = (i2 <= 0 || options2.outHeight <= 0) ? null : new Pair(Integer.valueOf(i2), Integer.valueOf(options2.outHeight));
                            open.close();
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    m34972o = AbstractC13426uh0.m34972o(th2);
                }
                return (Pair) (m34972o instanceof C11411iI1 ? null : m34972o);
            }
            if (!(source instanceof AdaptyUI.FlowConfiguration.Asset.Image.Source.Uri)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return null;
    }

    private static final Bitmap getBitmap(Context context, AdaptyUI.FlowConfiguration.Asset.Image image, int i, AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension) {
        AdaptyUI.FlowConfiguration.Asset.Image.Source source = image.getSource();
        if (source instanceof AdaptyUI.FlowConfiguration.Asset.Image.Source.Base64Str) {
            return getBitmap((AdaptyUI.FlowConfiguration.Asset.Image.Source.Base64Str) source, i, dimension);
        }
        if (source instanceof AdaptyUI.FlowConfiguration.Asset.Image.Source.Bitmap) {
            return ((AdaptyUI.FlowConfiguration.Asset.Image.Source.Bitmap) source).getBitmap();
        }
        if (source instanceof AdaptyUI.FlowConfiguration.Asset.Image.Source.Uri) {
            return getBitmap(context, (AdaptyUI.FlowConfiguration.Asset.Image.Source.Uri) source, i, dimension);
        }
        if (source instanceof AdaptyUI.FlowConfiguration.Asset.Image.Source.AndroidAsset) {
            return getBitmap(context, (AdaptyUI.FlowConfiguration.Asset.Image.Source.AndroidAsset) source, i, dimension);
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final Bitmap getBitmap(AdaptyUI.FlowConfiguration.Asset.Image.Source.Base64Str base64Str, int i, AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension) {
        Object m34972o;
        if (base64Str.getImageBase64() == null) {
            return null;
        }
        try {
            m34972o = Base64.decode(base64Str.getImageBase64(), 0);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            UtilsKt.log(AdaptyLogLevel.ERROR, new BitmapKt$getBitmap$byteArray$2$1(m31478a));
            return null;
        }
        byte[] bArr = (byte[]) m34972o;
        if (i <= 0) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        updateInSampleSize(options, i, dimension);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }

    private static final Bitmap getBitmap(Context context, AdaptyUI.FlowConfiguration.Asset.Image.Source.Uri uri, int i, AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension) {
        return getBitmap(new BitmapKt$getBitmap$3(context, uri), i, dimension);
    }

    private static final Bitmap getBitmap(Context context, AdaptyUI.FlowConfiguration.Asset.Image.Source.AndroidAsset androidAsset, int i, AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension) {
        return getBitmap(new BitmapKt$getBitmap$4(context, androidAsset), i, dimension);
    }

    private static final Bitmap getBitmap(InterfaceC13254te0 interfaceC13254te0, int i, AdaptyUI.FlowConfiguration.Asset.Image.Dimension dimension) {
        InputStream inputStream;
        if (i <= 0 && (inputStream = (InputStream) interfaceC13254te0.invoke()) != null) {
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
                inputStream.close();
                return decodeStream;
            } finally {
            }
        } else {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            inputStream = (InputStream) interfaceC13254te0.invoke();
            if (inputStream != null) {
                try {
                    BitmapFactory.decodeStream(inputStream, null, options);
                    inputStream.close();
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            updateInSampleSize(options, i, dimension);
            options.inJustDecodeBounds = false;
            inputStream = (InputStream) interfaceC13254te0.invoke();
            if (inputStream == null) {
                return null;
            }
            try {
                Bitmap decodeStream2 = BitmapFactory.decodeStream(inputStream, null, options);
                inputStream.close();
                return decodeStream2;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }
}

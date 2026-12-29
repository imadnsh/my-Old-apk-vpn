package com.facebook.react.bridge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.util.TypedValue;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10432cI1;
import p000.AbstractC13498v50;
import p000.AbstractC13814x12;
import p000.E12;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J!\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J!\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0013J\"\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000fH\u0007J!\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\u0018\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m32050d2 = {"Lcom/facebook/react/bridge/ColorPropConverter;", "", "<init>", "()V", "supportWideGamut", "", "JSON_KEY", "", "PREFIX_RESOURCE", "PREFIX_ATTR", "PACKAGE_DELIMITER", "PATH_DELIMITER", "ATTR", "ATTR_SEGMENT", "getColorInteger", "", "value", "context", "Landroid/content/Context;", "(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;", "getColorInstance", "Landroid/graphics/Color;", "getColor", "defaultInt", "resolveResourcePath", "resourcePath", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "resolveResource", "resolveThemeAttribute", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ColorPropConverter {
    private static final String ATTR = "attr";
    private static final String ATTR_SEGMENT = "attr/";
    public static final ColorPropConverter INSTANCE = new ColorPropConverter();
    private static final String JSON_KEY = "resource_paths";
    private static final String PACKAGE_DELIMITER = ":";
    private static final String PATH_DELIMITER = "/";
    private static final String PREFIX_ATTR = "?";
    private static final String PREFIX_RESOURCE = "@";

    private ColorPropConverter() {
    }

    public static final Integer getColor(Object value, Context context) {
        Color colorInstance;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            if (INSTANCE.supportWideGamut() && (colorInstance = getColorInstance(value, context)) != null) {
                return Integer.valueOf(colorInstance.toArgb());
            }
        } catch (JSApplicationCausedNativeException e) {
            AbstractC13498v50.m35076v(e, "Error extracting color from WideGamut", new Object[0]);
        }
        return INSTANCE.getColorInteger(value, context);
    }

    public static final Color getColorInstance(Object value, Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        if (value == null) {
            return null;
        }
        ColorPropConverter colorPropConverter = INSTANCE;
        if (colorPropConverter.supportWideGamut() && (value instanceof Double)) {
            return Color.valueOf((int) ((Number) value).doubleValue());
        }
        if (!(value instanceof ReadableMap)) {
            throw new JSApplicationCausedNativeException("ColorValue: the value must be a number or Object.");
        }
        if (colorPropConverter.supportWideGamut()) {
            ReadableMap readableMap = (ReadableMap) value;
            if (readableMap.hasKey("space")) {
                ColorSpace colorSpace = ColorSpace.get(AbstractC10379bz0.m10859k(readableMap.getString("space"), "display-p3") ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
                AbstractC10379bz0.m10864p(colorSpace, "get(...)");
                return Color.valueOf(Color.pack((float) readableMap.getDouble(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ), (float) readableMap.getDouble("g"), (float) readableMap.getDouble(FutureC5932b.f41786b), (float) readableMap.getDouble("a"), colorSpace));
            }
        }
        ReadableArray array = ((ReadableMap) value).getArray(JSON_KEY);
        if (array == null) {
            throw new JSApplicationCausedNativeException("ColorValue: The `resource_paths` must be an array of color resource path strings.");
        }
        int size = array.size();
        for (int i = 0; i < size; i++) {
            Integer resolveResourcePath = resolveResourcePath(context, array.getString(i));
            if (INSTANCE.supportWideGamut() && resolveResourcePath != null) {
                return Color.valueOf(resolveResourcePath.intValue());
            }
        }
        throw new JSApplicationCausedNativeException("ColorValue: None of the paths in the `resource_paths` array resolved to a color resource.");
    }

    private final Integer getColorInteger(Object value, Context context) {
        if (value == null) {
            return null;
        }
        if (value instanceof Double) {
            return Integer.valueOf((int) ((Number) value).doubleValue());
        }
        if (context == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (!(value instanceof ReadableMap)) {
            throw new JSApplicationCausedNativeException("ColorValue: the value must be a number or Object.");
        }
        ReadableMap readableMap = (ReadableMap) value;
        if (readableMap.hasKey("space")) {
            float f = (float) readableMap.getDouble(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
            float f2 = 255;
            return Integer.valueOf(Color.argb((int) (((float) readableMap.getDouble("a")) * f2), (int) (f * f2), (int) (((float) readableMap.getDouble("g")) * f2), (int) (((float) readableMap.getDouble(FutureC5932b.f41786b)) * f2)));
        }
        ReadableArray array = readableMap.getArray(JSON_KEY);
        if (array == null) {
            throw new JSApplicationCausedNativeException("ColorValue: The `resource_paths` must be an array of color resource path strings.");
        }
        int size = array.size();
        for (int i = 0; i < size; i++) {
            Integer resolveResourcePath = resolveResourcePath(context, array.getString(i));
            if (resolveResourcePath != null) {
                return resolveResourcePath;
            }
        }
        throw new JSApplicationCausedNativeException("ColorValue: None of the paths in the `resource_paths` array resolved to a color resource.");
    }

    private final int resolveResource(Context context, String resourcePath) {
        List m35612X0 = AbstractC13814x12.m35612X0(resourcePath, new String[]{PACKAGE_DELIMITER}, 6);
        String packageName = context.getPackageName();
        if (m35612X0.size() > 1) {
            packageName = (String) m35612X0.get(0);
            resourcePath = (String) m35612X0.get(1);
        }
        List m35612X02 = AbstractC13814x12.m35612X0(resourcePath, new String[]{PATH_DELIMITER}, 6);
        String str = (String) m35612X02.get(0);
        int identifier = context.getResources().getIdentifier((String) m35612X02.get(1), str, packageName);
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
        return resources.getColor(identifier, theme);
    }

    public static final Integer resolveResourcePath(Context context, String resourcePath) {
        AbstractC10379bz0.m10865q(context, "context");
        if (resourcePath == null || resourcePath.length() == 0) {
            return null;
        }
        boolean m1735v0 = E12.m1735v0(resourcePath, PREFIX_RESOURCE, false);
        boolean m1735v02 = E12.m1735v0(resourcePath, PREFIX_ATTR, false);
        String substring = resourcePath.substring(1);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        try {
            if (m1735v0) {
                return Integer.valueOf(INSTANCE.resolveResource(context, substring));
            }
            if (m1735v02) {
                return Integer.valueOf(INSTANCE.resolveThemeAttribute(context, substring));
            }
            return null;
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    private final int resolveThemeAttribute(Context context, String resourcePath) {
        String m1732s0 = E12.m1732s0(resourcePath, ATTR_SEGMENT, "");
        List m35612X0 = AbstractC13814x12.m35612X0(m1732s0, new String[]{PACKAGE_DELIMITER}, 6);
        String packageName = context.getPackageName();
        if (m35612X0.size() > 1) {
            packageName = (String) m35612X0.get(0);
            m1732s0 = (String) m35612X0.get(1);
        }
        int identifier = context.getResources().getIdentifier(m1732s0, ATTR, packageName);
        if (identifier == 0) {
            identifier = context.getResources().getIdentifier(m1732s0, ATTR, "android");
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(identifier, typedValue, true)) {
            return typedValue.data;
        }
        throw new Resources.NotFoundException();
    }

    private final boolean supportWideGamut() {
        return true;
    }

    public static final int getColor(Object value, Context context, int defaultInt) {
        AbstractC10379bz0.m10865q(context, "context");
        try {
            Integer color = getColor(value, context);
            return color != null ? color.intValue() : defaultInt;
        } catch (JSApplicationCausedNativeException e) {
            AbstractC13498v50.m35076v(e, "Error converting ColorValue", new Object[0]);
            return defaultInt;
        }
    }
}

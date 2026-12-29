package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableMap;
import com.ironsource.C5126m4;

/* renamed from: kz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11848kz1 {

    /* renamed from: a */
    public static final TypedValue f51295a = new TypedValue();

    /* renamed from: a */
    public static final Drawable m32117a(Context context, ReadableMap readableMap) {
        int color;
        String string = readableMap.getString("type");
        boolean equals = "ThemeAttrAndroid".equals(string);
        TypedValue typedValue = f51295a;
        if (!equals) {
            if (!"RippleAndroid".equals(string)) {
                throw new JSApplicationIllegalArgumentException(AbstractC8323vk.m35202m("Invalid type for android drawable: ", string));
            }
            if (readableMap.hasKey(C5126m4.i.f35949V) && !readableMap.isNull(C5126m4.i.f35949V)) {
                color = readableMap.getInt(C5126m4.i.f35949V);
            } else {
                if (!context.getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
                    throw new JSApplicationIllegalArgumentException("Attribute colorControlHighlight couldn't be resolved into a drawable");
                }
                color = context.getResources().getColor(typedValue.resourceId, context.getTheme());
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{color}), null, (readableMap.hasKey("borderless") && !readableMap.isNull("borderless") && readableMap.getBoolean("borderless")) ? null : new ColorDrawable(-1));
            if (readableMap.hasKey("rippleRadius")) {
                rippleDrawable.setRadius((int) AbstractC13263th0.m34703X((float) readableMap.getDouble("rippleRadius")));
            }
            return rippleDrawable;
        }
        String string2 = readableMap.getString("attribute");
        if (string2 == null) {
            throw new JSApplicationIllegalArgumentException("JS description missing 'attribute' field");
        }
        int identifier = "selectableItemBackground".equals(string2) ? R.attr.selectableItemBackground : "selectableItemBackgroundBorderless".equals(string2) ? R.attr.selectableItemBackgroundBorderless : context.getResources().getIdentifier(string2, "attr", "android");
        if (context.getTheme().resolveAttribute(identifier, typedValue, true)) {
            Drawable drawable = context.getResources().getDrawable(typedValue.resourceId, context.getTheme());
            if (readableMap.hasKey("rippleRadius") && (drawable instanceof RippleDrawable)) {
                ((RippleDrawable) drawable).setRadius((int) AbstractC13263th0.m34703X((float) readableMap.getDouble("rippleRadius")));
            }
            return drawable;
        }
        throw new JSApplicationIllegalArgumentException("Attribute " + string2 + " with id " + identifier + " couldn't be resolved into a drawable");
    }
}

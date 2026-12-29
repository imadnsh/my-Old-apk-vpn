package com.qmdeve.blurview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.qmdeve.blurview.util.MenuUtils;
import com.qmdeve.blurview.util.Utils;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC0804Lz;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class TabView {
    private Context mContext;
    private Drawable mIcon;
    private float mIconSize;
    private int mIndex;
    private MenuUtils.MenuItem mMenuItem;
    private final Rect mTextBounds = new Rect();

    public TabView(Context context, MenuUtils.MenuItem menuItem, int i, float f) {
        this.mContext = context;
        this.mMenuItem = menuItem;
        this.mIndex = i;
        this.mIconSize = f;
        if (menuItem.getIcon() != null && !menuItem.getIcon().isEmpty()) {
            this.mIcon = loadIcon(menuItem.getIcon());
        }
        if (this.mIcon == null) {
            this.mIcon = createPlaceholderIcon();
        }
    }

    private int calculateContentHeight(int i, boolean z, boolean z2, float f) {
        if (z && z2) {
            Paint paint = new Paint();
            paint.setTextSize(f);
            paint.getTextBounds(this.mMenuItem.getTitle(), 0, this.mMenuItem.getTitle().length(), this.mTextBounds);
            return (int) (Utils.dp2px(this.mContext.getResources(), 4.0f) + this.mIconSize + this.mTextBounds.height());
        }
        if (z) {
            return (int) this.mIconSize;
        }
        if (!z2) {
            return i;
        }
        Paint paint2 = new Paint();
        paint2.setTextSize(f);
        paint2.getTextBounds(this.mMenuItem.getTitle(), 0, this.mMenuItem.getTitle().length(), this.mTextBounds);
        return this.mTextBounds.height();
    }

    private Drawable createPlaceholderIcon() {
        ColorDrawable colorDrawable = new ColorDrawable(-3355444);
        float f = this.mIconSize;
        colorDrawable.setBounds(0, 0, (int) f, (int) f);
        return colorDrawable;
    }

    private void drawIconAndText(Canvas canvas, int i, int i2, int i3, int i4, int i5, float f, boolean z) {
        float f2 = this.mIconSize;
        int m4587d = AbstractC0804Lz.m4587d(i3, (int) f2, 2, i);
        Drawable drawable = this.mIcon;
        if (drawable != null) {
            drawable.setBounds(m4587d, i2, ((int) f2) + m4587d, ((int) f2) + i2);
            this.mIcon.mutate();
            this.mIcon.setColorFilter(i5, PorterDuff.Mode.SRC_IN);
            this.mIcon.draw(canvas);
            this.mIcon.clearColorFilter();
        }
        Paint paint = new Paint(1);
        paint.setColor(i5);
        paint.setTextSize(f);
        paint.setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.getTextBounds(this.mMenuItem.getTitle(), 0, this.mMenuItem.getTitle().length(), this.mTextBounds);
        canvas.drawText(this.mMenuItem.getTitle(), (i3 / 2.0f) + i, TypedValue.applyDimension(1, 4.0f, this.mContext.getResources().getDisplayMetrics()) + this.mTextBounds.height() + i2 + ((int) this.mIconSize), paint);
    }

    private void drawIconOnly(Canvas canvas, int i, int i2, int i3, int i4, int i5) {
        float f = this.mIconSize;
        int m4587d = AbstractC0804Lz.m4587d(i3, (int) f, 2, i);
        int m4587d2 = AbstractC0804Lz.m4587d(i4, (int) f, 2, i2);
        Drawable drawable = this.mIcon;
        if (drawable != null) {
            drawable.setBounds(m4587d, m4587d2, ((int) f) + m4587d, ((int) f) + m4587d2);
            this.mIcon.mutate();
            this.mIcon.setColorFilter(i5, PorterDuff.Mode.SRC_IN);
            this.mIcon.draw(canvas);
            this.mIcon.clearColorFilter();
        }
    }

    private void drawTextOnly(Canvas canvas, int i, int i2, int i3, int i4, int i5, float f, boolean z) {
        Paint paint = new Paint(1);
        paint.setColor(i5);
        paint.setTextSize(f);
        paint.setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.getTextBounds(this.mMenuItem.getTitle(), 0, this.mMenuItem.getTitle().length(), this.mTextBounds);
        canvas.drawText(this.mMenuItem.getTitle(), (i3 / 2.0f) + i, (this.mTextBounds.height() / 2.0f) + (i4 / 2.0f) + i2, paint);
    }

    private boolean hasIcon() {
        return (this.mMenuItem.getIcon() == null || this.mMenuItem.getIcon().isEmpty() || this.mIcon == null) ? false : true;
    }

    private boolean hasTitle() {
        return (this.mMenuItem.getTitle() == null || this.mMenuItem.getTitle().isEmpty()) ? false : true;
    }

    private Drawable loadIcon(String str) {
        try {
            if (str.startsWith("?")) {
                try {
                    int parseInt = Integer.parseInt(str.substring(1));
                    TypedValue typedValue = new TypedValue();
                    if (this.mContext.getTheme().resolveAttribute(parseInt, typedValue, true)) {
                        return this.mContext.getDrawable(typedValue.resourceId);
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
            int identifier = this.mContext.getResources().getIdentifier(str, "drawable", this.mContext.getPackageName());
            if (identifier != 0) {
                return this.mContext.getDrawable(identifier);
            }
            int identifier2 = this.mContext.getResources().getIdentifier(str, "mipmap", this.mContext.getPackageName());
            if (identifier2 != 0) {
                return this.mContext.getDrawable(identifier2);
            }
            return null;
        } catch (Exception e2) {
            AbstractC8432xM.m35734t("Error loading icon: ", str, "BlurBottomNavigation", e2);
            return null;
        }
    }

    public boolean contains(float f, float f2, int i, int i2, int i3) {
        int i4 = i2 / i;
        int i5 = this.mIndex * i4;
        return f >= ((float) i5) && f <= ((float) (i4 + i5)) && f2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f2 <= ((float) i3);
    }

    public void draw(Canvas canvas, int i, int i2, int i3, int i4, boolean z, int i5, int i6, float f, boolean z2) {
        if (!z) {
            i5 = i6;
        }
        boolean hasIcon = hasIcon();
        boolean hasTitle = hasTitle();
        int calculateContentHeight = calculateContentHeight(i4, hasIcon, hasTitle, f);
        int m4587d = AbstractC0804Lz.m4587d(i4, calculateContentHeight, 2, i2);
        if (hasIcon && hasTitle) {
            drawIconAndText(canvas, i, m4587d, i3, calculateContentHeight, i5, f, z2);
        } else if (hasIcon) {
            drawIconOnly(canvas, i, m4587d, i3, calculateContentHeight, i5);
        } else if (hasTitle) {
            drawTextOnly(canvas, i, m4587d, i3, calculateContentHeight, i5, f, z2);
        }
    }
}

package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import p000.AbstractC10535cw1;
import p000.C12555pI1;
import p000.C13566vZ0;
import p000.KZ0;
import p000.MenuC12588pZ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ListMenuItemView extends LinearLayout implements KZ0, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a */
    public C13566vZ0 f20399a;

    /* renamed from: b */
    public ImageView f20400b;

    /* renamed from: c */
    public RadioButton f20401c;

    /* renamed from: d */
    public TextView f20402d;

    /* renamed from: e */
    public CheckBox f20403e;

    /* renamed from: f */
    public TextView f20404f;

    /* renamed from: g */
    public ImageView f20405g;

    /* renamed from: h */
    public ImageView f20406h;

    /* renamed from: i */
    public LinearLayout f20407i;

    /* renamed from: j */
    public final Drawable f20408j;

    /* renamed from: k */
    public final int f20409k;

    /* renamed from: l */
    public final Context f20410l;

    /* renamed from: m */
    public boolean f20411m;

    /* renamed from: n */
    public final Drawable f20412n;

    /* renamed from: o */
    public final boolean f20413o;

    /* renamed from: p */
    public LayoutInflater f20414p;

    /* renamed from: q */
    public boolean f20415q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C12555pI1 m33194n = C12555pI1.m33194n(2130969451, 0, getContext(), attributeSet, AbstractC10535cw1.f42936r);
        this.f20408j = m33194n.m33197h(5);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        this.f20409k = typedArray.getResourceId(1, -1);
        this.f20411m = typedArray.getBoolean(7, false);
        this.f20410l = context;
        this.f20412n = m33194n.m33197h(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, 2130969067, 0);
        this.f20413o = obtainStyledAttributes.hasValue(0);
        m33194n.m33204p();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f20414p == null) {
            this.f20414p = LayoutInflater.from(getContext());
        }
        return this.f20414p;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f20405g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f20406h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f20406h.getLayoutParams();
        rect.top = this.f20406h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0121  */
    @Override // p000.KZ0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo4152b(p000.C13566vZ0 r11) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.mo4152b(vZ0):void");
    }

    @Override // p000.KZ0
    public C13566vZ0 getItemData() {
        return this.f20399a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f20408j);
        TextView textView = (TextView) findViewById(2131362615);
        this.f20402d = textView;
        int i = this.f20409k;
        if (i != -1) {
            textView.setTextAppearance(this.f20410l, i);
        }
        this.f20404f = (TextView) findViewById(2131362528);
        ImageView imageView = (ImageView) findViewById(2131362572);
        this.f20405g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f20412n);
        }
        this.f20406h = (ImageView) findViewById(2131362242);
        this.f20407i = (LinearLayout) findViewById(2131362086);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f20400b != null && this.f20411m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f20400b.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.f20401c == null && this.f20403e == null) {
            return;
        }
        if ((this.f20399a.f59138x & 4) != 0) {
            if (this.f20401c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(2131558417, (ViewGroup) this, false);
                this.f20401c = radioButton;
                LinearLayout linearLayout = this.f20407i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f20401c;
            view = this.f20403e;
        } else {
            if (this.f20403e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(2131558414, (ViewGroup) this, false);
                this.f20403e = checkBox;
                LinearLayout linearLayout2 = this.f20407i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f20403e;
            view = this.f20401c;
        }
        if (z) {
            compoundButton.setChecked(this.f20399a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f20403e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f20401c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.f20399a.f59138x & 4) != 0) {
            if (this.f20401c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(2131558417, (ViewGroup) this, false);
                this.f20401c = radioButton;
                LinearLayout linearLayout = this.f20407i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f20401c;
        } else {
            if (this.f20403e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(2131558414, (ViewGroup) this, false);
                this.f20403e = checkBox;
                LinearLayout linearLayout2 = this.f20407i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f20403e;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f20415q = z;
        this.f20411m = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f20406h;
        if (imageView != null) {
            imageView.setVisibility((this.f20413o || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        MenuC12588pZ0 menuC12588pZ0 = this.f20399a.f59128n;
        boolean z = this.f20415q;
        if (z || this.f20411m) {
            ImageView imageView = this.f20400b;
            if (imageView == null && drawable == null && !this.f20411m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(2131558415, (ViewGroup) this, false);
                this.f20400b = imageView2;
                LinearLayout linearLayout = this.f20407i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f20411m) {
                this.f20400b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f20400b;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f20400b.getVisibility() != 0) {
                this.f20400b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f20402d.getVisibility() != 8) {
                this.f20402d.setVisibility(8);
            }
        } else {
            this.f20402d.setText(charSequence);
            if (this.f20402d.getVisibility() != 0) {
                this.f20402d.setVisibility(0);
            }
        }
    }
}

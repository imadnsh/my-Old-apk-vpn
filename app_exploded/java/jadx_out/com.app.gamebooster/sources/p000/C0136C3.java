package p000;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: C3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0136C3 implements InterfaceMenuItemC13331u32 {

    /* renamed from: a */
    public CharSequence f1553a;

    /* renamed from: b */
    public CharSequence f1554b;

    /* renamed from: c */
    public Intent f1555c;

    /* renamed from: d */
    public char f1556d;

    /* renamed from: e */
    public int f1557e;

    /* renamed from: f */
    public char f1558f;

    /* renamed from: g */
    public int f1559g;

    /* renamed from: h */
    public Drawable f1560h;

    /* renamed from: i */
    public Context f1561i;

    /* renamed from: j */
    public CharSequence f1562j;

    /* renamed from: k */
    public CharSequence f1563k;

    /* renamed from: l */
    public ColorStateList f1564l;

    /* renamed from: m */
    public PorterDuff.Mode f1565m;

    /* renamed from: n */
    public boolean f1566n;

    /* renamed from: o */
    public boolean f1567o;

    /* renamed from: p */
    public int f1568p;

    @Override // p000.InterfaceMenuItemC13331u32
    /* renamed from: a */
    public final InterfaceMenuItemC13331u32 mo1000a(ActionProviderVisibilityListenerC13729wZ0 actionProviderVisibilityListenerC13729wZ0) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.InterfaceMenuItemC13331u32
    /* renamed from: b */
    public final ActionProviderVisibilityListenerC13729wZ0 mo1001b() {
        return null;
    }

    /* renamed from: c */
    public final void m1002c() {
        Drawable drawable = this.f1560h;
        if (drawable != null) {
            if (this.f1566n || this.f1567o) {
                this.f1560h = drawable;
                Drawable mutate = drawable.mutate();
                this.f1560h = mutate;
                if (this.f1566n) {
                    mutate.setTintList(this.f1564l);
                }
                if (this.f1567o) {
                    this.f1560h.setTintMode(this.f1565m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f1559g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f1558f;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f1562j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f1560h;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f1564l;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f1565m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f1555c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f1557e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f1556d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f1553a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1554b;
        return charSequence != null ? charSequence : this.f1553a;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f1563k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f1568p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f1568p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f1568p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f1568p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.f1558f = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.f1568p = (z ? 1 : 0) | (this.f1568p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.f1568p = (z ? 2 : 0) | (this.f1568p & (-3));
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final InterfaceMenuItemC13331u32 setContentDescription(CharSequence charSequence) {
        this.f1562j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.f1568p = (z ? 16 : 0) | (this.f1568p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f1560h = drawable;
        m1002c();
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1564l = colorStateList;
        this.f1566n = true;
        m1002c();
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1565m = mode;
        this.f1567o = true;
        m1002c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f1555c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.f1556d = c;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f1556d = c;
        this.f1558f = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f1553a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1554b = charSequence;
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final InterfaceMenuItemC13331u32 setTooltipText(CharSequence charSequence) {
        this.f1563k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        this.f1568p = (this.f1568p & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        this.f1558f = Character.toLowerCase(c);
        this.f1559g = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f1562j = charSequence;
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        this.f1556d = c;
        this.f1557e = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        this.f1553a = this.f1561i.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f1563k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f1560h = this.f1561i.getDrawable(i);
        m1002c();
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f1556d = c;
        this.f1557e = KeyEvent.normalizeMetaState(i);
        this.f1558f = Character.toLowerCase(c2);
        this.f1559g = KeyEvent.normalizeMetaState(i2);
        return this;
    }
}

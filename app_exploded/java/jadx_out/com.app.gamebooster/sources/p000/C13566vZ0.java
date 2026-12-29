package p000;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* renamed from: vZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13566vZ0 implements InterfaceMenuItemC13331u32 {

    /* renamed from: A */
    public ActionProviderVisibilityListenerC13729wZ0 f59112A;

    /* renamed from: B */
    public MenuItem.OnActionExpandListener f59113B;

    /* renamed from: a */
    public final int f59115a;

    /* renamed from: b */
    public final int f59116b;

    /* renamed from: c */
    public final int f59117c;

    /* renamed from: d */
    public final int f59118d;

    /* renamed from: e */
    public CharSequence f59119e;

    /* renamed from: f */
    public CharSequence f59120f;

    /* renamed from: g */
    public Intent f59121g;

    /* renamed from: h */
    public char f59122h;

    /* renamed from: j */
    public char f59124j;

    /* renamed from: l */
    public Drawable f59126l;

    /* renamed from: n */
    public final MenuC12588pZ0 f59128n;

    /* renamed from: o */
    public T12 f59129o;

    /* renamed from: p */
    public MenuItem.OnMenuItemClickListener f59130p;

    /* renamed from: q */
    public CharSequence f59131q;

    /* renamed from: r */
    public CharSequence f59132r;

    /* renamed from: y */
    public int f59139y;

    /* renamed from: z */
    public View f59140z;

    /* renamed from: i */
    public int f59123i = 4096;

    /* renamed from: k */
    public int f59125k = 4096;

    /* renamed from: m */
    public int f59127m = 0;

    /* renamed from: s */
    public ColorStateList f59133s = null;

    /* renamed from: t */
    public PorterDuff.Mode f59134t = null;

    /* renamed from: u */
    public boolean f59135u = false;

    /* renamed from: v */
    public boolean f59136v = false;

    /* renamed from: w */
    public boolean f59137w = false;

    /* renamed from: x */
    public int f59138x = 16;

    /* renamed from: C */
    public boolean f59114C = false;

    public C13566vZ0(MenuC12588pZ0 menuC12588pZ0, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f59128n = menuC12588pZ0;
        this.f59115a = i2;
        this.f59116b = i;
        this.f59117c = i3;
        this.f59118d = i4;
        this.f59119e = charSequence;
        this.f59139y = i5;
    }

    /* renamed from: c */
    public static void m35143c(StringBuilder sb, String str, int i, int i2) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // p000.InterfaceMenuItemC13331u32
    /* renamed from: a */
    public final InterfaceMenuItemC13331u32 mo1000a(ActionProviderVisibilityListenerC13729wZ0 actionProviderVisibilityListenerC13729wZ0) {
        this.f59140z = null;
        this.f59112A = actionProviderVisibilityListenerC13729wZ0;
        this.f59128n.m33305p(true);
        ActionProviderVisibilityListenerC13729wZ0 actionProviderVisibilityListenerC13729wZ02 = this.f59112A;
        if (actionProviderVisibilityListenerC13729wZ02 != null) {
            actionProviderVisibilityListenerC13729wZ02.f59775a = new C0941O5(this, 21);
            actionProviderVisibilityListenerC13729wZ02.f59776b.setVisibilityListener(actionProviderVisibilityListenerC13729wZ02);
        }
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32
    /* renamed from: b */
    public final ActionProviderVisibilityListenerC13729wZ0 mo1001b() {
        return this.f59112A;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f59139y & 8) == 0) {
            return false;
        }
        if (this.f59140z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f59113B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f59128n.mo6896d(this);
        }
        return false;
    }

    /* renamed from: d */
    public final Drawable m35144d(Drawable drawable) {
        if (drawable != null && this.f59137w && (this.f59135u || this.f59136v)) {
            drawable = drawable.mutate();
            if (this.f59135u) {
                drawable.setTintList(this.f59133s);
            }
            if (this.f59136v) {
                drawable.setTintMode(this.f59134t);
            }
            this.f59137w = false;
        }
        return drawable;
    }

    /* renamed from: e */
    public final boolean m35145e() {
        ActionProviderVisibilityListenerC13729wZ0 actionProviderVisibilityListenerC13729wZ0;
        if ((this.f59139y & 8) != 0) {
            if (this.f59140z == null && (actionProviderVisibilityListenerC13729wZ0 = this.f59112A) != null) {
                this.f59140z = actionProviderVisibilityListenerC13729wZ0.f59776b.onCreateActionView(this);
            }
            if (this.f59140z != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m35145e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f59113B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f59128n.mo6898f(this);
        }
        return false;
    }

    /* renamed from: f */
    public final void m35146f(boolean z) {
        if (z) {
            this.f59138x |= 32;
        } else {
            this.f59138x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f59140z;
        if (view != null) {
            return view;
        }
        ActionProviderVisibilityListenerC13729wZ0 actionProviderVisibilityListenerC13729wZ0 = this.f59112A;
        if (actionProviderVisibilityListenerC13729wZ0 == null) {
            return null;
        }
        View onCreateActionView = actionProviderVisibilityListenerC13729wZ0.f59776b.onCreateActionView(this);
        this.f59140z = onCreateActionView;
        return onCreateActionView;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f59125k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f59124j;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f59131q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f59116b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f59126l;
        if (drawable != null) {
            return m35144d(drawable);
        }
        int i = this.f59127m;
        if (i == 0) {
            return null;
        }
        Drawable m33386y = AbstractC12602pe0.m33386y(i, this.f59128n.f54886a);
        this.f59127m = 0;
        this.f59126l = m33386y;
        return m35144d(m33386y);
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f59133s;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f59134t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f59121g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f59115a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f59123i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f59122h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f59117c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f59129o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f59119e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f59120f;
        return charSequence != null ? charSequence : this.f59119e;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f59132r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f59129o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f59114C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f59138x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f59138x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f59138x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ActionProviderVisibilityListenerC13729wZ0 actionProviderVisibilityListenerC13729wZ0 = this.f59112A;
        return (actionProviderVisibilityListenerC13729wZ0 == null || !actionProviderVisibilityListenerC13729wZ0.f59776b.overridesItemVisibility()) ? (this.f59138x & 8) == 0 : (this.f59138x & 8) == 0 && this.f59112A.f59776b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.f59140z = view;
        this.f59112A = null;
        if (view != null && view.getId() == -1 && (i = this.f59115a) > 0) {
            view.setId(i);
        }
        MenuC12588pZ0 menuC12588pZ0 = this.f59128n;
        menuC12588pZ0.f54896k = true;
        menuC12588pZ0.m33305p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.f59124j == c) {
            return this;
        }
        this.f59124j = Character.toLowerCase(c);
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i = this.f59138x;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.f59138x = i2;
        if (i != i2) {
            this.f59128n.m33305p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i = this.f59138x;
        if ((i & 4) == 0) {
            int i2 = (i & (-3)) | (z ? 2 : 0);
            this.f59138x = i2;
            if (i != i2) {
                this.f59128n.m33305p(false);
            }
            return this;
        }
        MenuC12588pZ0 menuC12588pZ0 = this.f59128n;
        ArrayList arrayList = menuC12588pZ0.f54891f;
        int size = arrayList.size();
        menuC12588pZ0.m33312w();
        for (int i3 = 0; i3 < size; i3++) {
            C13566vZ0 c13566vZ0 = (C13566vZ0) arrayList.get(i3);
            if (c13566vZ0.f59116b == this.f59116b && (c13566vZ0.f59138x & 4) != 0 && c13566vZ0.isCheckable()) {
                boolean z2 = c13566vZ0 == this;
                int i4 = c13566vZ0.f59138x;
                int i5 = (z2 ? 2 : 0) | (i4 & (-3));
                c13566vZ0.f59138x = i5;
                if (i4 != i5) {
                    c13566vZ0.f59128n.m33305p(false);
                }
            }
        }
        menuC12588pZ0.m33311v();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        if (z) {
            this.f59138x |= 16;
        } else {
            this.f59138x &= -17;
        }
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f59127m = 0;
        this.f59126l = drawable;
        this.f59137w = true;
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f59133s = colorStateList;
        this.f59135u = true;
        this.f59137w = true;
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f59134t = mode;
        this.f59136v = true;
        this.f59137w = true;
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f59121g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.f59122h == c) {
            return this;
        }
        this.f59122h = c;
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f59113B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f59130p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f59122h = c;
        this.f59124j = Character.toLowerCase(c2);
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f59139y = i;
        MenuC12588pZ0 menuC12588pZ0 = this.f59128n;
        menuC12588pZ0.f54896k = true;
        menuC12588pZ0.m33305p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f59119e = charSequence;
        this.f59128n.m33305p(false);
        T12 t12 = this.f59129o;
        if (t12 != null) {
            t12.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f59120f = charSequence;
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i = this.f59138x;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.f59138x = i2;
        if (i != i2) {
            MenuC12588pZ0 menuC12588pZ0 = this.f59128n;
            menuC12588pZ0.f54893h = true;
            menuC12588pZ0.m33305p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f59119e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final InterfaceMenuItemC13331u32 setContentDescription(CharSequence charSequence) {
        this.f59131q = charSequence;
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final InterfaceMenuItemC13331u32 setTooltipText(CharSequence charSequence) {
        this.f59132r = charSequence;
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f59124j == c && this.f59125k == i) {
            return this;
        }
        this.f59124j = Character.toLowerCase(c);
        this.f59125k = KeyEvent.normalizeMetaState(i);
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.f59122h == c && this.f59123i == i) {
            return this;
        }
        this.f59122h = c;
        this.f59123i = KeyEvent.normalizeMetaState(i);
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // p000.InterfaceMenuItemC13331u32, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f59122h = c;
        this.f59123i = KeyEvent.normalizeMetaState(i);
        this.f59124j = Character.toLowerCase(c2);
        this.f59125k = KeyEvent.normalizeMetaState(i2);
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f59126l = null;
        this.f59127m = i;
        this.f59137w = true;
        this.f59128n.m33305p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.f59128n.f54886a.getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        int i2;
        Context context = this.f59128n.f54886a;
        View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.f59140z = inflate;
        this.f59112A = null;
        if (inflate != null && inflate.getId() == -1 && (i2 = this.f59115a) > 0) {
            inflate.setId(i2);
        }
        MenuC12588pZ0 menuC12588pZ0 = this.f59128n;
        menuC12588pZ0.f54896k = true;
        menuC12588pZ0.m33305p(true);
        return this;
    }
}

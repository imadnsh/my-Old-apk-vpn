package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: t32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13168t32 extends MenuInflater {

    /* renamed from: e */
    public static final Class[] f57525e;

    /* renamed from: f */
    public static final Class[] f57526f;

    /* renamed from: a */
    public final Object[] f57527a;

    /* renamed from: b */
    public final Object[] f57528b;

    /* renamed from: c */
    public final Context f57529c;

    /* renamed from: d */
    public Object f57530d;

    static {
        Class[] clsArr = {Context.class};
        f57525e = clsArr;
        f57526f = clsArr;
    }

    public C13168t32(Context context) {
        super(context);
        this.f57529c = context;
        Object[] objArr = {context};
        this.f57527a = objArr;
        this.f57528b = objArr;
    }

    /* renamed from: a */
    public static Object m34551a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m34551a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* renamed from: b */
    public final void m34552b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        int i;
        XmlPullParser xmlPullParser2;
        ColorStateList colorStateList;
        int resourceId;
        C13005s32 c13005s32 = new C13005s32(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        xmlPullParser2 = xmlPullParser;
                        z2 = false;
                        str = null;
                        eventType = xmlPullParser2.next();
                        i = 2;
                        z = z;
                        z2 = z2;
                    } else if (name2.equals("group")) {
                        c13005s32.f56659b = 0;
                        c13005s32.f56660c = 0;
                        c13005s32.f56661d = 0;
                        c13005s32.f56662e = 0;
                        c13005s32.f56663f = true;
                        c13005s32.f56664g = true;
                    } else if (name2.equals("item")) {
                        if (!c13005s32.f56665h) {
                            ActionProviderVisibilityListenerC13729wZ0 actionProviderVisibilityListenerC13729wZ0 = c13005s32.f56683z;
                            if (actionProviderVisibilityListenerC13729wZ0 == null || !actionProviderVisibilityListenerC13729wZ0.f59776b.hasSubMenu()) {
                                c13005s32.f56665h = true;
                                c13005s32.m34047b(c13005s32.f56658a.add(c13005s32.f56659b, c13005s32.f56666i, c13005s32.f56667j, c13005s32.f56668k));
                            } else {
                                c13005s32.f56665h = true;
                                c13005s32.m34047b(c13005s32.f56658a.addSubMenu(c13005s32.f56659b, c13005s32.f56666i, c13005s32.f56667j, c13005s32.f56668k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        xmlPullParser2 = xmlPullParser;
                        z = true;
                    }
                }
                xmlPullParser2 = xmlPullParser;
                z = z;
            } else {
                if (!z2) {
                    String name3 = xmlPullParser.getName();
                    if (name3.equals("group")) {
                        TypedArray obtainStyledAttributes = this.f57529c.obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42934p);
                        c13005s32.f56659b = obtainStyledAttributes.getResourceId(1, 0);
                        c13005s32.f56660c = obtainStyledAttributes.getInt(3, 0);
                        c13005s32.f56661d = obtainStyledAttributes.getInt(4, 0);
                        c13005s32.f56662e = obtainStyledAttributes.getInt(5, 0);
                        c13005s32.f56663f = obtainStyledAttributes.getBoolean(i, true);
                        c13005s32.f56664g = obtainStyledAttributes.getBoolean(0, true);
                        obtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            int[] iArr = AbstractC10535cw1.f42935q;
                            Context context = this.f57529c;
                            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr);
                            c13005s32.f56666i = obtainStyledAttributes2.getResourceId(i, 0);
                            c13005s32.f56667j = (obtainStyledAttributes2.getInt(6, c13005s32.f56661d) & 65535) | (obtainStyledAttributes2.getInt(5, c13005s32.f56660c) & (-65536));
                            c13005s32.f56668k = obtainStyledAttributes2.getText(7);
                            c13005s32.f56669l = obtainStyledAttributes2.getText(8);
                            c13005s32.f56670m = obtainStyledAttributes2.getResourceId(0, 0);
                            String string = obtainStyledAttributes2.getString(9);
                            c13005s32.f56671n = string == null ? (char) 0 : string.charAt(0);
                            c13005s32.f56672o = obtainStyledAttributes2.getInt(16, 4096);
                            String string2 = obtainStyledAttributes2.getString(10);
                            c13005s32.f56673p = string2 == null ? (char) 0 : string2.charAt(0);
                            c13005s32.f56674q = obtainStyledAttributes2.getInt(20, 4096);
                            if (obtainStyledAttributes2.hasValue(11)) {
                                c13005s32.f56675r = obtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c13005s32.f56675r = c13005s32.f56662e;
                            }
                            c13005s32.f56676s = obtainStyledAttributes2.getBoolean(3, false);
                            c13005s32.f56677t = obtainStyledAttributes2.getBoolean(4, c13005s32.f56663f);
                            c13005s32.f56678u = obtainStyledAttributes2.getBoolean(1, c13005s32.f56664g);
                            c13005s32.f56679v = obtainStyledAttributes2.getInt(21, -1);
                            c13005s32.f56682y = obtainStyledAttributes2.getString(12);
                            c13005s32.f56680w = obtainStyledAttributes2.getResourceId(13, 0);
                            c13005s32.f56681x = obtainStyledAttributes2.getString(15);
                            String string3 = obtainStyledAttributes2.getString(14);
                            boolean z3 = string3 != null;
                            if (z3 && c13005s32.f56680w == 0 && c13005s32.f56681x == null) {
                                c13005s32.f56683z = (ActionProviderVisibilityListenerC13729wZ0) c13005s32.m34046a(string3, f57526f, this.f57528b);
                            } else {
                                if (z3) {
                                    AbstractC6925S.m30769z("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                c13005s32.f56683z = null;
                            }
                            c13005s32.f56653A = obtainStyledAttributes2.getText(17);
                            c13005s32.f56654B = obtainStyledAttributes2.getText(22);
                            if (obtainStyledAttributes2.hasValue(19)) {
                                c13005s32.f56656D = AbstractC1493WW.m7954c(obtainStyledAttributes2.getInt(19, -1), c13005s32.f56656D);
                            } else {
                                c13005s32.f56656D = null;
                            }
                            if (obtainStyledAttributes2.hasValue(18)) {
                                if (!obtainStyledAttributes2.hasValue(18) || (resourceId = obtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC6490eM.m29040I(resourceId, context)) == null) {
                                    colorStateList = obtainStyledAttributes2.getColorStateList(18);
                                }
                                c13005s32.f56655C = colorStateList;
                            } else {
                                c13005s32.f56655C = null;
                            }
                            obtainStyledAttributes2.recycle();
                            c13005s32.f56665h = false;
                            xmlPullParser2 = xmlPullParser;
                        } else if (name3.equals("menu")) {
                            c13005s32.f56665h = true;
                            SubMenu addSubMenu = c13005s32.f56658a.addSubMenu(c13005s32.f56659b, c13005s32.f56666i, c13005s32.f56667j, c13005s32.f56668k);
                            c13005s32.m34047b(addSubMenu.getItem());
                            xmlPullParser2 = xmlPullParser;
                            m34552b(xmlPullParser2, attributeSet, addSubMenu);
                        } else {
                            xmlPullParser2 = xmlPullParser;
                            str = name3;
                            z2 = true;
                        }
                        eventType = xmlPullParser2.next();
                        i = 2;
                        z = z;
                        z2 = z2;
                    }
                }
                xmlPullParser2 = xmlPullParser;
                z = z;
            }
            eventType = xmlPullParser2.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof MenuC12588pZ0)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z = false;
        try {
            try {
                xmlResourceParser = this.f57529c.getResources().getLayout(i);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof MenuC12588pZ0) {
                    MenuC12588pZ0 menuC12588pZ0 = (MenuC12588pZ0) menu;
                    if (!menuC12588pZ0.f54901p) {
                        menuC12588pZ0.m33312w();
                        z = true;
                    }
                }
                m34552b(xmlResourceParser, asAttributeSet, menu);
                if (z) {
                    ((MenuC12588pZ0) menu).m33311v();
                }
                xmlResourceParser.close();
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (z) {
                ((MenuC12588pZ0) menu).m33311v();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}

package p000;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.media3.common.MimeTypes;
import cl.json.NativeRNShareSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: fU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6567fU extends AbstractC10622dV1 {

    /* renamed from: f */
    public final /* synthetic */ int f44994f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6567fU(ReactApplicationContext reactApplicationContext, int i) {
        super(reactApplicationContext);
        this.f44994f = i;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: a */
    public String mo29431a() {
        switch (this.f44994f) {
            case 11:
                return "com.snap.mushroom.MainActivity";
            default:
                return super.mo29431a();
        }
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: b */
    public final String mo29432b() {
        switch (this.f44994f) {
        }
        return null;
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: c */
    public final String mo29433c() {
        switch (this.f44994f) {
            case 0:
                return "com.discord";
            case 1:
                return "com.google.android.gm";
            case 2:
                return "com.facebook.pages.app";
            case 3:
                return "com.facebook.katana";
            case 4:
                return "com.facebook.katana";
            case 5:
                return "com.google.android.apps.plus";
            case 6:
                return "com.instagram.android";
            case 7:
                return "com.instagram.android";
            case 8:
                return "com.linkedin.android";
            case 9:
                return "com.facebook.orca";
            case 10:
                return "com.pinterest";
            case 11:
                return "com.snapchat.android";
            case 12:
                return "org.telegram.messenger";
            case 13:
                return "com.twitter.android";
            case 14:
                return "com.viber.voip";
            case 15:
                return "com.whatsapp.w4b";
            default:
                return "com.whatsapp";
        }
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: d */
    public final String mo29434d() {
        switch (this.f44994f) {
            case 0:
                return "https://play.google.com/store/apps/details?id=com.discord";
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return "market://details?id=com.facebook.katana";
            case 5:
                return "market://details?id=com.google.android.apps.plus";
            case 6:
                return "https://play.google.com/store/apps/details?id=com.instagram.android";
            case 7:
                return "https://play.google.com/store/apps/details?id=com.instagram.android";
            case 8:
                return "market://details?id=com.linkedin.android";
            case 9:
                return "market://details?id=com.facebook.orca";
            case 10:
                return "market://details?id=com.pinterest";
            case 11:
                return "market://details?id=com.snapchat.android";
            case 12:
                return "market://details?id=org.telegram.messenger";
            case 13:
                return null;
            case 14:
                return "market://details?id=com.viber.voip";
            case 15:
                return "market://details?id=com.whatsapp.w4b";
            default:
                return "market://details?id=com.whatsapp";
        }
    }

    @Override // p000.AbstractC10622dV1, p000.AbstractC7457jE
    /* renamed from: f */
    public final void mo28824f(ReadableMap readableMap) {
        String str;
        switch (this.f44994f) {
            case 0:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 1:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 2:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 3:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 4:
                super.mo28824f(readableMap);
                if (!AbstractC7457jE.m31452e(readableMap, RemoteConfigConstants.RequestFieldKey.APP_ID)) {
                    throw new IllegalArgumentException("appId was not provided.");
                }
                if (!AbstractC7457jE.m31452e(readableMap, "backgroundImage") && !AbstractC7457jE.m31452e(readableMap, "backgroundVideo") && !AbstractC7457jE.m31452e(readableMap, "stickerImage")) {
                    throw new IllegalArgumentException("Invalid background or sticker assets provided.");
                }
                Activity currentActivity = ((ReactApplicationContext) this.f49882a).getCurrentActivity();
                if (currentActivity == null) {
                    C11707k62.m31843a("Something went wrong");
                } else {
                    ((Intent) this.f49883b).putExtra("com.facebook.platform.extra.APPLICATION_ID", readableMap.getString(RemoteConfigConstants.RequestFieldKey.APP_ID));
                    ((Intent) this.f49883b).putExtra("bottom_background_color", "#906df4");
                    ((Intent) this.f49883b).putExtra("top_background_color", "#837DF4");
                    if (AbstractC7457jE.m31452e(readableMap, "attributionURL")) {
                        ((Intent) this.f49883b).putExtra("content_url", readableMap.getString("attributionURL"));
                    }
                    if (AbstractC7457jE.m31452e(readableMap, "backgroundTopColor")) {
                        ((Intent) this.f49883b).putExtra("top_background_color", readableMap.getString("backgroundTopColor"));
                    }
                    if (AbstractC7457jE.m31452e(readableMap, "backgroundBottomColor")) {
                        ((Intent) this.f49883b).putExtra("bottom_background_color", readableMap.getString("backgroundBottomColor"));
                    }
                    Boolean bool = Boolean.FALSE;
                    if (AbstractC7457jE.m31452e(readableMap, "useInternalStorage")) {
                        bool = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
                    }
                    Boolean bool2 = bool;
                    boolean z = AbstractC7457jE.m31452e(readableMap, "backgroundImage") || AbstractC7457jE.m31452e(readableMap, "backgroundVideo");
                    if (z) {
                        Xx2 xx2 = new Xx2(AbstractC7457jE.m31452e(readableMap, "backgroundImage") ? readableMap.getString("backgroundImage") : AbstractC7457jE.m31452e(readableMap, "backgroundVideo") ? readableMap.getString("backgroundVideo") : "", MimeTypes.IMAGE_JPEG, AppStateModule.APP_STATE_BACKGROUND, bool2, (ReactApplicationContext) this.f49882a);
                        Intent intent = (Intent) this.f49883b;
                        Uri m8334O = xx2.m8334O();
                        String str2 = (String) xx2.f18151d;
                        if (str2 == null) {
                            str2 = "*/*";
                        }
                        intent.setDataAndType(m8334O, str2);
                        ((Intent) this.f49883b).setFlags(1);
                    }
                    if (AbstractC7457jE.m31452e(readableMap, "stickerImage")) {
                        Xx2 xx22 = new Xx2(readableMap.getString("stickerImage"), MimeTypes.IMAGE_PNG, "sticker", bool2, (ReactApplicationContext) this.f49882a);
                        if (!z) {
                            ((Intent) this.f49883b).setType("image/*");
                        }
                        ((Intent) this.f49883b).putExtra("interactive_asset_uri", xx22.m8334O());
                        currentActivity.grantUriPermission("com.facebook.katana", xx22.m8334O(), 1);
                    }
                }
                m28825k(readableMap);
                return;
            case 5:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 6:
                super.mo28824f(readableMap);
                if (!AbstractC7457jE.m31452e(readableMap, "type")) {
                    AbstractC6925S.m30751h(NativeRNShareSpec.NAME, "No type provided");
                    return;
                }
                String string = readableMap.getString("type");
                if (string.startsWith("text")) {
                    ((Intent) this.f49883b).setPackage("com.instagram.android");
                    ((Intent) this.f49883b).setType("text/plain");
                    ((Intent) this.f49883b).setAction("android.intent.action.SEND");
                    m28825k(null);
                    return;
                }
                if (!AbstractC7457jE.m31452e(readableMap, "url")) {
                    AbstractC6925S.m30751h(NativeRNShareSpec.NAME, "No url provided");
                    return;
                }
                String string2 = readableMap.getString("url");
                if (string2.startsWith("instagram://")) {
                    Uri parse = Uri.parse(string2);
                    ((Intent) this.f49883b).setAction("android.intent.action.VIEW");
                    ((Intent) this.f49883b).setData(parse);
                    m28825k(null);
                    return;
                }
                String[] split = string.split("/");
                String str3 = split[split.length - 1];
                boolean startsWith = string.startsWith("image");
                String str4 = (String) this.f49884c;
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f49882a;
                Boolean valueOf = Boolean.valueOf(AbstractC7457jE.m31452e((ReadableMap) this.f49886e, "useInternalStorage") && ((ReadableMap) this.f49886e).getBoolean("useInternalStorage"));
                Uri m8334O2 = (startsWith ? new Xx2(string2, AbstractC8323vk.m35202m("image/", str3), "image", valueOf, (ReactApplicationContext) this.f49882a) : new Xx2(string2, AbstractC8323vk.m35202m("video/", str3), "video", valueOf, (ReactApplicationContext) this.f49882a)).m8334O();
                Intent intent2 = new Intent("android.intent.action.SEND");
                if (startsWith) {
                    intent2.setType("image/*");
                } else {
                    intent2.setType("video/*");
                }
                intent2.putExtra("android.intent.extra.STREAM", m8334O2);
                intent2.setPackage("com.instagram.android");
                Intent intent3 = new Intent("com.instagram.share.ADD_TO_STORY");
                intent3.setDataAndType(m8334O2, str3);
                intent3.addFlags(1);
                intent3.setPackage("com.instagram.android");
                Intent createChooser = Intent.createChooser(intent2, str4);
                createChooser.addFlags(268435456);
                createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent3});
                reactApplicationContext.getCurrentActivity().grantUriPermission("com.instagram.android", m8334O2, 1);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(reactApplicationContext, createChooser);
                WritableMap createMap = Arguments.createMap();
                createMap.putBoolean("success", true);
                createMap.putString("message", ((Intent) this.f49883b).getPackage());
                C11707k62.m31844b(createMap);
                return;
            case 7:
                super.mo28824f(readableMap);
                if (!AbstractC7457jE.m31452e(readableMap, "backgroundImage") && !AbstractC7457jE.m31452e(readableMap, "backgroundVideo") && !AbstractC7457jE.m31452e(readableMap, "stickerImage")) {
                    throw new IllegalArgumentException("Invalid background or sticker assets provided.");
                }
                Activity currentActivity2 = ((ReactApplicationContext) this.f49882a).getCurrentActivity();
                if (currentActivity2 == null) {
                    C11707k62.m31843a("Something went wrong");
                } else {
                    ((Intent) this.f49883b).putExtra("source_application", readableMap.getString(RemoteConfigConstants.RequestFieldKey.APP_ID));
                    ((Intent) this.f49883b).putExtra("bottom_background_color", "#906df4");
                    ((Intent) this.f49883b).putExtra("top_background_color", "#837DF4");
                    if (AbstractC7457jE.m31452e(readableMap, "attributionURL")) {
                        ((Intent) this.f49883b).putExtra("content_url", readableMap.getString("attributionURL"));
                    }
                    if (AbstractC7457jE.m31452e(readableMap, "backgroundTopColor")) {
                        ((Intent) this.f49883b).putExtra("top_background_color", readableMap.getString("backgroundTopColor"));
                    }
                    if (AbstractC7457jE.m31452e(readableMap, "backgroundBottomColor")) {
                        ((Intent) this.f49883b).putExtra("bottom_background_color", readableMap.getString("backgroundBottomColor"));
                    }
                    Boolean bool3 = Boolean.FALSE;
                    if (AbstractC7457jE.m31452e(readableMap, "useInternalStorage")) {
                        bool3 = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
                    }
                    Boolean bool4 = bool3;
                    if (AbstractC7457jE.m31452e(readableMap, "linkUrl")) {
                        ((Intent) this.f49883b).putExtra("link_url", readableMap.getString("linkUrl"));
                    }
                    if (AbstractC7457jE.m31452e(readableMap, "linkText")) {
                        ((Intent) this.f49883b).putExtra("link_text", readableMap.getString("linkText"));
                    }
                    boolean z2 = AbstractC7457jE.m31452e(readableMap, "backgroundImage") || AbstractC7457jE.m31452e(readableMap, "backgroundVideo");
                    if (z2) {
                        boolean m31452e = AbstractC7457jE.m31452e(readableMap, "backgroundImage");
                        String str5 = MimeTypes.IMAGE_JPEG;
                        if (m31452e) {
                            str = readableMap.getString("backgroundImage");
                        } else if (AbstractC7457jE.m31452e(readableMap, "backgroundVideo")) {
                            str = readableMap.getString("backgroundVideo");
                            str5 = "video/*";
                        } else {
                            str = "";
                        }
                        Xx2 xx23 = new Xx2(str, str5, AppStateModule.APP_STATE_BACKGROUND, bool4, (ReactApplicationContext) this.f49882a);
                        Intent intent4 = (Intent) this.f49883b;
                        Uri m8334O3 = xx23.m8334O();
                        String str6 = (String) xx23.f18151d;
                        if (str6 == null) {
                            str6 = "*/*";
                        }
                        intent4.setDataAndType(m8334O3, str6);
                        ((Intent) this.f49883b).setFlags(1);
                    }
                    if (AbstractC7457jE.m31452e(readableMap, "stickerImage")) {
                        Xx2 xx24 = new Xx2(readableMap.getString("stickerImage"), MimeTypes.IMAGE_PNG, "sticker", bool4, (ReactApplicationContext) this.f49882a);
                        if (!z2) {
                            ((Intent) this.f49883b).setType("image/*");
                        }
                        ((Intent) this.f49883b).putExtra("interactive_asset_uri", xx24.m8334O());
                        currentActivity2.grantUriPermission("com.instagram.android", xx24.m8334O(), 1);
                    }
                }
                m28825k(readableMap);
                return;
            case 8:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 9:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 10:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 11:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 12:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 13:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 14:
                super.mo28824f(readableMap);
                m28825k(null);
                return;
            case 15:
                super.mo28824f(readableMap);
                if (readableMap.hasKey("whatsAppNumber")) {
                    try {
                        ((Intent) this.f49883b).setComponent(new ComponentName("com.whatsapp.w4b", "com.whatsapp.Conversation"));
                        m28825k(null);
                        Thread.sleep(10L);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                ((Intent) this.f49883b).setComponent(null);
                m28825k(null);
                return;
            default:
                super.mo28824f(readableMap);
                if (readableMap.hasKey("whatsAppNumber")) {
                    try {
                        ((Intent) this.f49883b).setComponent(new ComponentName("com.whatsapp", "com.whatsapp.Conversation"));
                        m28825k(null);
                        Thread.sleep(10L);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                ((Intent) this.f49883b).setComponent(null);
                m28825k(null);
                return;
        }
    }
}

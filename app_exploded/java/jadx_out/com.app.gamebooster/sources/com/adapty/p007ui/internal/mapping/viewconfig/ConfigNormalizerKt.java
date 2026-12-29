package com.adapty.p007ui.internal.mapping.viewconfig;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.internal.data.cache.CacheKeysKt;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.internal.p008ui.element.TimerElementKt;
import com.adapty.p007ui.internal.utils.ConstsKt;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C3415H2;
import com.ironsource.C5126m4;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC13814x12;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.Cg2;
import p000.E12;
import p000.GD0;
import p000.GV0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000N\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\u001a%\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\t\u001a \u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u00030\b2\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0097\u0001\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u00032\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u00032$\u0010\f\u001a \u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u00030\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aw\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022$\u0010\f\u001a \u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u00030\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00002\u000e\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\n\u001a7\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00002\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\n\u001a3\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00002\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\n\u001aA\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00002\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001aQ\u0010\u001f\u001a\u00020\u00012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a/\u0010\"\u001a\u0004\u0018\u00010\u00012\u0006\u0010!\u001a\u00020\u00012\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010%\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u0001H\u0002¢\u0006\u0004\b%\u0010&\u001a7\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u00032\u0006\u0010'\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0002¢\u0006\u0004\b(\u0010)\u001a!\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003H\u0002¢\u0006\u0004\b*\u0010+\u001a!\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b0\u00101\u001a\u0019\u00103\u001a\u0002022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b3\u00104\u001a\u0019\u00105\u001a\u0002022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b5\u00104\u001a\u0019\u00106\u001a\u0002022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b6\u00104\u001a'\u00109\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001082\u0006\u00107\u001a\u00020\u0001H\u0002¢\u0006\u0004\b9\u0010:\"\u0014\u0010;\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b;\u0010<\"\u0014\u0010=\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b=\u0010<\"\u0014\u0010>\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b>\u0010<\"\u0014\u0010?\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010<\"\u0014\u0010@\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010<\"\u0014\u0010A\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010<\"\u0014\u0010B\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010<\"\u0014\u0010C\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010<\"\u0014\u0010D\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bD\u0010<\"\u0014\u0010E\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010<\"\u0014\u0010F\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010<\"\u0014\u0010G\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010<\"\u0014\u0010H\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010<\"\u0014\u0010I\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010<\"\u0014\u0010J\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010<\"\u0014\u0010K\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010<\"\u0014\u0010L\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u0010<\"\u0014\u0010M\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010<\"\u0014\u0010N\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010<\"\u0014\u0010O\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bO\u0010<\"\u0014\u0010P\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bP\u0010<\"\u0014\u0010Q\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bQ\u0010<\"\u0014\u0010R\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bR\u0010<\"\u0014\u0010S\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bS\u0010<\"\u0014\u0010T\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bT\u0010<\"\u0014\u0010U\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010<\"\u0014\u0010V\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bV\u0010<\"\u0014\u0010W\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bW\u0010<\"\u0014\u0010X\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bX\u0010<\"\u0014\u0010Y\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bY\u0010<\"\u0014\u0010Z\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bZ\u0010<\"\u0014\u0010[\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b[\u0010<\"\u0014\u0010\\\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\\\u0010<\"\u0014\u0010]\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b]\u0010<\"\u0014\u0010^\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010<\" \u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`\" \u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010`¨\u0006b"}, m32050d2 = {"", "", "", "Lcom/adapty/ui/internal/mapping/viewconfig/JsonObject;", "Lcom/adapty/ui/internal/mapping/viewconfig/NormalizedConfig;", "normalizeViewConfig", "(Ljava/util/Map;)Lcom/adapty/ui/internal/mapping/viewconfig/NormalizedConfig;", "config", "", "extractTemplates", "(Ljava/util/Map;)Ljava/util/Map;", "node", ConfigNormalizerKt.TEMPLATES, "", "initialSectionIndices", "legacyTimerScripts", "", "bottomSheetKeys", "transformOldFormatToNew", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;)Ljava/util/Map;", "transformNode", "(Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;)Ljava/lang/Object;", "transition", "convertFadeTransition", "selectedCondition", "transformSelectedCondition", AdaptyImmutableMapTypeAdapterFactory.MAP, "transformProductStringId", "action", "transformAction", "(Ljava/util/Map;Ljava/util/Set;)Ljava/util/Map;", "buildLegacyScript", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/lang/String;", "id", "buildLegacySetTimerScript", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "value", "escapeJsString", "(Ljava/lang/String;)Ljava/lang/String;", "defaultBackground", "buildLegacyNavigators", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Map;", "generateBottomSheetNavigator", "()Ljava/util/Map;", "endTime", "", "isUtc", "", "parseLegacyEndTimeToUnixMs", "(Ljava/lang/String;Z)Ljava/lang/Long;", "LTi2;", "rewriteLegacyTimerTagsInPlace", "(Ljava/lang/Object;)V", "rewriteLegacyAppearanceInPlace", "rewriteFlexAutoSizeDefaultsInPlace", "tag", "Lkotlin/Pair;", "legacyTimerTagToConverter", "(Ljava/lang/String;)Lkotlin/Pair;", "FORMAT", "Ljava/lang/String;", "STYLES", "SCREENS", "TEMPLATES", "NAVIGATORS", "DEFAULT", "LEGACY_BOTTOM_SHEET", "SCRIPTS", "CONTENT", "TYPE", "FUNC", "PARAMS", "ELEMENT_ID", "SELECTED_CONDITION", "IS_SELECTED", "REFERENCE_TYPE", "BUTTON_TYPE", "SECTION_TYPE", "PRODUCT_TYPE", "TOGGLE_TYPE", "ROW_TYPE", "COLUMN_TYPE", "LEGACY_BUTTON_TYPE", "LEGACY_ROW_TYPE", "LEGACY_COLUMN_TYPE", "GRID_ITEM_TYPE", "ITEMS", "VALUE", "SECTION_ID", "ON_INDEX", "OFF_INDEX", "TEMPLATE_REF_PREFIX", CacheKeysKt.PRODUCTS, "SELECTED", "LEGACY_SCRIPT", "ACTION_TYPE_TO_FUNC", "Ljava/util/Map;", "PARAM_KEY_MAPPING", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ConfigNormalizerKt {
    private static final String BUTTON_TYPE = "button";
    private static final String COLUMN_TYPE = "column";
    private static final String CONTENT = "content";
    private static final String DEFAULT = "default";
    private static final String ELEMENT_ID = "element_id";
    public static final String FORMAT = "format";
    private static final String FUNC = "func";
    private static final String GRID_ITEM_TYPE = "grid_item";
    private static final String IS_SELECTED = "is_selected";
    private static final String ITEMS = "items";
    private static final String LEGACY_BOTTOM_SHEET = "legacy-bottom-sheet";
    private static final String LEGACY_BUTTON_TYPE = "legacy_button";
    private static final String LEGACY_COLUMN_TYPE = "legacy_column";
    private static final String LEGACY_ROW_TYPE = "legacy_row";
    private static final String LEGACY_SCRIPT = "class Legacy {}\nLegacy.productGroup = Object.create(null);\nLegacy.sections = Object.create(null);\nLegacy.selectProduct = function ({ productId, groupId }) {\n    Legacy.productGroup[groupId] = productId;\n    SDK.onSelectProduct({ productId: productId });\n};\nLegacy.unselectProduct = function ({ groupId }) {\n    delete Legacy.productGroup[groupId];\n};\nLegacy.purchaseSelectedProduct = function ({ groupId }) {\n    const productId = Legacy.productGroup[groupId];\n    if (!productId) { return; }\n    SDK.purchaseProduct({ productId: productId });\n};\nLegacy.webPurchaseSelectedProduct = function ({ groupId, openIn }) {\n    const productId = Legacy.productGroup[groupId];\n    if (!productId) { return; }\n    SDK.webPurchaseProduct({ productId: productId, openIn: openIn });\n};\nLegacy.switchSection = function ({ sectionId, index }) {\n    Legacy.sections[sectionId] = index;\n};";
    private static final String NAVIGATORS = "navigators";
    private static final String OFF_INDEX = "off_index";
    private static final String ON_INDEX = "on_index";
    private static final String PARAMS = "params";
    private static final String PRODUCTS = "products";
    private static final String PRODUCT_TYPE = "product";
    private static final String REFERENCE_TYPE = "reference";
    private static final String ROW_TYPE = "row";
    public static final String SCREENS = "screens";
    private static final String SCRIPTS = "scripts";
    private static final String SECTION_TYPE = "section";
    private static final String SELECTED = "selected";
    private static final String SELECTED_CONDITION = "selected_condition";
    public static final String STYLES = "styles";
    private static final String TEMPLATES = "templates";
    private static final String TEMPLATE_REF_PREFIX = "#";
    private static final String TOGGLE_TYPE = "toggle";
    private static final String TYPE = "type";
    private static final String VALUE = "value";
    private static final Map<String, String> ACTION_TYPE_TO_FUNC = AbstractC10949fW0.m29437j0(new Pair(AdaptyUIActionTypeAdapterFactory.TYPE_OPEN_URL, "SDK.openUrl"), new Pair(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM, "SDK.userCustomAction"), new Pair("select_product", "Legacy.selectProduct"), new Pair("unselect_product", "Legacy.unselectProduct"), new Pair("purchase_product", "SDK.purchaseProduct"), new Pair("web_purchase_product", "SDK.webPurchaseProduct"), new Pair("purchase_selected_product", "Legacy.purchaseSelectedProduct"), new Pair("web_purchase_selected_product", "Legacy.webPurchaseSelectedProduct"), new Pair("restore", "SDK.restorePurchases"), new Pair("open_screen", "SDK.openScreen"), new Pair("close_screen", "SDK.closeScreen"), new Pair("switch", "Legacy.switchSection"), new Pair(AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "SDK.closeAll"));
    private static final String SECTION_ID = "section_id";
    private static final Map<String, String> PARAM_KEY_MAPPING = AbstractC10949fW0.m29437j0(new Pair("url", "url"), new Pair("open_in", "openIn"), new Pair("custom_id", "userCustomId"), new Pair("product_id", InAppPurchaseMetaData.KEY_PRODUCT_ID), new Pair(FirebaseAnalytics.Param.GROUP_ID, "groupId"), new Pair("screen_id", "screenId"), new Pair("navigator_id", "navigatorId"), new Pair(SECTION_ID, "sectionId"), new Pair(FirebaseAnalytics.Param.INDEX, FirebaseAnalytics.Param.INDEX));

    private static final Map<String, Object> buildLegacyNavigators(String str, Set<String> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GV0 gv0 = new GV0();
        gv0.put(AppStateModule.APP_STATE_BACKGROUND, str);
        gv0.put(C3415H2.f28560u, 0);
        gv0.put("content", AbstractC11112gW0.m29787f0(new Pair("type", "screen_holder")));
        linkedHashMap.put("default", gv0.m2639b());
        if (!set.isEmpty()) {
            linkedHashMap.putAll(generateBottomSheetNavigator());
        }
        return linkedHashMap;
    }

    private static final String buildLegacyScript(Map<String, ? extends Object> map, Map<String, Integer> map2, Map<String, String> map3) {
        Map map4;
        String str;
        String m34802X0;
        String str2;
        Object obj = map.get("products");
        if (!(obj instanceof Map)) {
            obj = null;
        }
        Map map5 = (Map) obj;
        if (map5 != null) {
            Object obj2 = map5.get(SELECTED);
            if (!(obj2 instanceof Map)) {
                obj2 = null;
            }
            map4 = (Map) obj2;
        } else {
            map4 = null;
        }
        if (map4 == null || map4.isEmpty()) {
            str = "";
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map4.entrySet()) {
                String str3 = (String) entry.getKey();
                Object value = entry.getValue();
                if (!(value instanceof String)) {
                    str2 = null;
                } else if (linkedHashSet.add(value)) {
                    str2 = "Legacy.selectProduct({ productId: \"" + value + "\", groupId: \"" + str3 + "\" });";
                } else {
                    str2 = "Legacy.productGroup[\"" + str3 + "\"] = \"" + value + "\";";
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            str = AbstractC8207tz.m34802X0(arrayList, IOUtils.LINE_SEPARATOR_UNIX, null, null, null, 62);
        }
        if (map2.isEmpty()) {
            m34802X0 = "";
        } else {
            ArrayList arrayList2 = new ArrayList(map2.size());
            for (Map.Entry<String, Integer> entry2 : map2.entrySet()) {
                arrayList2.add("Legacy.sections[\"" + entry2.getKey() + "\"] = " + entry2.getValue().intValue() + ";");
            }
            m34802X0 = AbstractC8207tz.m34802X0(arrayList2, IOUtils.LINE_SEPARATOR_UNIX, null, null, null, 62);
        }
        String m34802X02 = map3.isEmpty() ? "" : AbstractC8207tz.m34802X0(map3.values(), IOUtils.LINE_SEPARATOR_UNIX, null, null, null, 62);
        if (str.length() <= 0) {
            str = null;
        }
        if (m34802X0.length() <= 0) {
            m34802X0 = null;
        }
        String m34802X03 = AbstractC8207tz.m34802X0(AbstractC7626li.m32302u0(new String[]{str, m34802X0, m34802X02.length() > 0 ? m34802X02 : null, "SDK.openScreen({ instanceId: \"default\", type: \"default\", transitionId: \"on_appear\" });"}), "\n\n", null, null, null, 62);
        return m34802X03.length() == 0 ? LEGACY_SCRIPT : AbstractC8323vk.m35212w(LEGACY_SCRIPT, "\n\n", m34802X03);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0075, code lost:
    
        if (r0.equals("end_at_local_time") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        r8 = r8.get("end_time");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
    
        if ((r8 instanceof java.lang.String) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
    
        r8 = (java.lang.String) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008f, code lost:
    
        if (r8 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        r8 = parseLegacyEndTimeToUnixMs(r8, r0.equals("end_at_utc_time"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009a, code lost:
    
        if (r8 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
    
        return "SDK.setTimer({\"id\":\"" + r7 + "\",\"endAt\":" + r8.longValue() + "});";
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ba, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if (r0.equals("end_at_utc_time") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
    
        if (r0.equals("start_at_first_appear") == false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String buildLegacySetTimerScript(java.lang.String r7, java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.viewconfig.ConfigNormalizerKt.buildLegacySetTimerScript(java.lang.String, java.util.Map):java.lang.String");
    }

    private static final Map<String, Object> convertFadeTransition(Map<?, ?> map) {
        if (!AbstractC10379bz0.m10859k(map.get("type"), "fade")) {
            return null;
        }
        GV0 gv0 = new GV0();
        gv0.put("type", "opacity");
        Object obj = map.get("duration");
        if (obj != null) {
            gv0.put("duration", obj);
        }
        Object obj2 = map.get("start_delay");
        if (obj2 != null) {
            gv0.put("start_delay", obj2);
        }
        Object obj3 = map.get("interpolator");
        if (obj3 != null) {
            gv0.put("interpolator", obj3);
        }
        gv0.put("opacity", AbstractC10949fW0.m29437j0(new Pair("start", 0), new Pair("end", 1)));
        return gv0.m2639b();
    }

    private static final String escapeJsString(String str) {
        return E12.m1732s0(E12.m1732s0(str, "\\", "\\\\"), "\"", "\\\"");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x001d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> extractTemplates(java.util.Map<java.lang.String, ? extends java.lang.Object> r5) {
        /*
            java.lang.String r0 = "templates"
            java.lang.Object r5 = r5.get(r0)
            boolean r0 = r5 instanceof java.util.Map
            r1 = 0
            if (r0 != 0) goto Lc
            r5 = r1
        Lc:
            java.util.Map r5 = (java.util.Map) r5
            if (r5 == 0) goto L66
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L1d:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L5d
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            boolean r4 = r2 instanceof java.util.Map
            if (r4 == 0) goto L56
            if (r2 == 0) goto L3c
            java.util.Map r2 = (java.util.Map) r2
            goto L3d
        L3c:
            r2 = r1
        L3d:
            if (r2 == 0) goto L4d
            java.lang.String r4 = "content"
            java.lang.Object r2 = r2.get(r4)
            boolean r4 = r2 instanceof java.util.Map
            if (r4 != 0) goto L4a
            r2 = r1
        L4a:
            java.util.Map r2 = (java.util.Map) r2
            goto L4e
        L4d:
            r2 = r1
        L4e:
            if (r2 == 0) goto L56
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r2)
            goto L57
        L56:
            r4 = r1
        L57:
            if (r4 == 0) goto L1d
            r0.add(r4)
            goto L1d
        L5d:
            java.util.Map r5 = p000.AbstractC10949fW0.m29447t0(r0)
            java.util.LinkedHashMap r5 = p000.AbstractC10949fW0.m29450w0(r5)
            return r5
        L66:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.viewconfig.ConfigNormalizerKt.extractTemplates(java.util.Map):java.util.Map");
    }

    private static final Map<String, Object> generateBottomSheetNavigator() {
        Pair pair = new Pair(AppStateModule.APP_STATE_BACKGROUND, "#00000066");
        Pair pair2 = new Pair(C3415H2.f28560u, 100);
        Pair pair3 = new Pair("default_screen_actions", AbstractC10949fW0.m29437j0(new Pair("on_outside_tap", AbstractC10949fW0.m29437j0(new Pair(FUNC, "SDK.closeScreen"), new Pair("scope", "global"), new Pair("params", AbstractC10949fW0.m29437j0(new Pair("navigatorId", LEGACY_BOTTOM_SHEET), new Pair("transitionId", "on_disappear"))))), new Pair("on_device_back", AbstractC10949fW0.m29437j0(new Pair(FUNC, "SDK.closeScreen"), new Pair("scope", "global"), new Pair("params", AbstractC10949fW0.m29437j0(new Pair("navigatorId", LEGACY_BOTTOM_SHEET), new Pair("transitionId", "on_disappear")))))));
        Pair pair4 = new Pair("type", "box");
        Boolean bool = Boolean.TRUE;
        return AbstractC11112gW0.m29787f0(new Pair(LEGACY_BOTTOM_SHEET, AbstractC10949fW0.m29437j0(pair, pair2, pair3, new Pair("content", AbstractC10949fW0.m29437j0(pair4, new Pair("width", AbstractC11112gW0.m29787f0(new Pair("fill_max", bool))), new Pair("height", AbstractC11112gW0.m29787f0(new Pair("fill_max", bool))), new Pair("h_align", "center"), new Pair("v_align", "bottom"), new Pair("content", AbstractC0804Lz.m4599p("type", "screen_holder")))), new Pair("appearances", AbstractC10949fW0.m29437j0(new Pair("on_appear", AbstractC10949fW0.m29437j0(new Pair(AppStateModule.APP_STATE_BACKGROUND, AbstractC10949fW0.m29437j0(new Pair("type", AppStateModule.APP_STATE_BACKGROUND), new Pair("duration", 250), new Pair("interpolator", "ease_out"), new Pair(C5126m4.i.f35949V, AbstractC10949fW0.m29437j0(new Pair("start", "#00000000"), new Pair("end", "#00000066"))))), new Pair("content", Uv2.m7483R(AbstractC10949fW0.m29437j0(new Pair("type", "offset"), new Pair("duration", Integer.valueOf(FTPReply.FILE_ACTION_PENDING)), new Pair("interpolator", "ease_out"), new Pair("offset", AbstractC10949fW0.m29437j0(new Pair("start", AbstractC10949fW0.m29437j0(new Pair("x", 0), new Pair("y", AbstractC11112gW0.m29787f0(new Pair("screen", Double.valueOf(1.0d)))))), new Pair("end", AbstractC10949fW0.m29437j0(new Pair("x", 0), new Pair("y", 0)))))))))), new Pair("on_disappear", AbstractC10949fW0.m29437j0(new Pair(AppStateModule.APP_STATE_BACKGROUND, AbstractC10949fW0.m29437j0(new Pair("type", AppStateModule.APP_STATE_BACKGROUND), new Pair("duration", 200), new Pair("interpolator", "ease_in"), new Pair(C5126m4.i.f35949V, AbstractC10949fW0.m29437j0(new Pair("start", "#00000066"), new Pair("end", "#00000000"))))), new Pair("content", Uv2.m7483R(AbstractC10949fW0.m29437j0(new Pair("type", "offset"), new Pair("duration", 250), new Pair("interpolator", "ease_in"), new Pair("offset", AbstractC10949fW0.m29437j0(new Pair("start", AbstractC10949fW0.m29437j0(new Pair("x", 0), new Pair("y", 0))), new Pair("end", AbstractC10949fW0.m29437j0(new Pair("x", 0), new Pair("y", AbstractC11112gW0.m29787f0(new Pair("screen", Double.valueOf(1.0d))))))))))))))))));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    private static final Pair<String, String> legacyTimerTagToConverter(String str) {
        Integer m1736w0;
        Pair<String, String> pair;
        switch (str.hashCode()) {
            case -1453824551:
                if (str.equals("TIMER_SSS")) {
                    return new Pair<>("milliseconds", null);
                }
                break;
            case -1293823558:
                if (str.equals("TIMER_SS")) {
                    return new Pair<>("centiseconds", null);
                }
                break;
            case -1293822886:
                if (str.equals("TIMER_hh")) {
                    return new Pair<>("hours", "%02d");
                }
                break;
            case -1293822726:
                if (str.equals("TIMER_mm")) {
                    return new Pair<>("minutes", "%02d");
                }
                break;
            case -1293822534:
                if (str.equals("TIMER_ss")) {
                    return new Pair<>("seconds", "%02d");
                }
                break;
            case -595925575:
                if (str.equals("TIMER_S")) {
                    return new Pair<>("deciseconds", null);
                }
                break;
            case -595925554:
                if (str.equals("TIMER_h")) {
                    return new Pair<>("hours", "%01d");
                }
                break;
            case -595925549:
                if (str.equals("TIMER_m")) {
                    return new Pair<>("minutes", "%01d");
                }
                break;
            case -595925543:
                if (str.equals("TIMER_s")) {
                    return new Pair<>("seconds", "%01d");
                }
                break;
        }
        for (Pair pair2 : Uv2.m7484S(new Pair("TIMER_Total_Days_", "total_days"), new Pair("TIMER_Total_Hours_", "total_hours"), new Pair("TIMER_Total_Minutes_", "total_minutes"), new Pair("TIMER_Total_Seconds_", "total_seconds"), new Pair("TIMER_Total_Milliseconds_", "total_milliseconds"))) {
            String str2 = (String) pair2.f51157a;
            String str3 = (String) pair2.f51158b;
            if (E12.m1735v0(str, str2, false) && (m1736w0 = E12.m1736w0(AbstractC13814x12.m35606R0(str, str2))) != null) {
                int intValue = m1736w0.intValue();
                pair = new Pair<>(str3, intValue > 0 ? GD0.m2526h(intValue, "%0", "d") : "%d");
            } else {
                pair = null;
            }
            if (pair != null) {
                return pair;
            }
        }
        return null;
    }

    public static final NormalizedConfig normalizeViewConfig(Map<String, ? extends Object> map) {
        Map<String, Map<String, Object>> linkedHashMap;
        Map<String, Object> transformOldFormatToNew;
        Map<String, Object> buildLegacyNavigators;
        String buildLegacyScript;
        Map<String, Map<String, Object>> map2;
        Map<String, Object> map3;
        String str;
        Map map4;
        Object obj;
        AbstractC10379bz0.m10865q(map, "<this>");
        rewriteLegacyTimerTagsInPlace(map);
        rewriteLegacyAppearanceInPlace(map);
        rewriteFlexAutoSizeDefaultsInPlace(map);
        Object obj2 = map.get("format");
        Map map5 = null;
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        if (str2 == null) {
            str2 = "5.0.0";
        }
        if (ConstsKt.isSameOrNewerVersionThan(str2, "5.0.0")) {
            linkedHashMap = extractTemplates(map);
            Object obj3 = map.get(SCREENS);
            if (!(obj3 instanceof Map)) {
                obj3 = null;
            }
            transformOldFormatToNew = (Map) obj3;
            if (transformOldFormatToNew == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "screens in ViewConfiguration should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj4 = map.get(NAVIGATORS);
            if (!(obj4 instanceof Map)) {
                obj4 = null;
            }
            buildLegacyNavigators = (Map) obj4;
            Object obj5 = map.get(SCRIPTS);
            if (!(obj5 instanceof Iterable)) {
                obj5 = null;
            }
            Iterable iterable = (Iterable) obj5;
            if (iterable != null) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    Object obj6 = ((Map) obj).get("type");
                    if (!(obj6 instanceof String)) {
                        obj6 = null;
                    }
                    String str3 = (String) obj6;
                    if (str3 == null || str3.equals("js")) {
                        break;
                    }
                }
                map4 = (Map) obj;
            } else {
                map4 = null;
            }
            if (map4 == null) {
                buildLegacyScript = "";
            } else {
                Object obj7 = map4.get("content");
                if (!(obj7 instanceof String)) {
                    obj7 = null;
                }
                buildLegacyScript = (String) obj7;
                if (buildLegacyScript == null) {
                    throw LibraryGroupInternalsKt.adaptyError$default(null, "\"js\" script in ViewConfiguration should contain content for v5.0.0+", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
            }
        } else {
            linkedHashMap = new LinkedHashMap<>();
            Object obj8 = map.get(STYLES);
            if (!(obj8 instanceof Map)) {
                obj8 = null;
            }
            Map map6 = (Map) obj8;
            if (map6 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "styles in ViewConfiguration should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj9 = map.get("template_id");
            if (!(obj9 instanceof String)) {
                obj9 = null;
            }
            String str4 = (String) obj9;
            if (str4 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "template_id in ViewConfiguration should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            if (str4.equals("basic")) {
                str4 = "hero";
            }
            Set keySet = map6.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj10 : keySet) {
                if (!AbstractC10379bz0.m10859k((String) obj10, "default")) {
                    arrayList.add(obj10);
                }
            }
            Set m34829y1 = AbstractC8207tz.m34829y1(arrayList);
            Map m1334m = Cg2.m1334m(map);
            Object obj11 = m1334m.get("initial_section_indices");
            if (obj11 == null) {
                obj11 = new LinkedHashMap();
                m1334m.put("initial_section_indices", obj11);
            }
            Map m1334m2 = Cg2.m1334m(obj11);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            transformOldFormatToNew = transformOldFormatToNew(map6, linkedHashMap, m1334m2, linkedHashMap2, m34829y1);
            Object obj12 = transformOldFormatToNew.get("default");
            Map map7 = Cg2.m1314b0(obj12) ? (Map) obj12 : null;
            Object remove = map7 != null ? map7.remove(AppStateModule.APP_STATE_BACKGROUND) : null;
            String str5 = remove instanceof String ? (String) remove : null;
            if (str5 == null) {
                str5 = "#000000FF";
            }
            for (Map.Entry<String, Object> entry : transformOldFormatToNew.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                Map map8 = Cg2.m1314b0(value) ? (Map) value : map5;
                if (map8 != null) {
                    if (!map8.containsKey("layout_behaviour")) {
                        map8.put("layout_behaviour", m34829y1.contains(key) ? "default" : str4);
                    }
                    map8.remove(AppStateModule.APP_STATE_BACKGROUND);
                    Object obj13 = map8.get("overlay");
                    Map map9 = obj13 instanceof Map ? (Map) obj13 : null;
                    if (map9 != null) {
                        map2 = linkedHashMap;
                        map3 = transformOldFormatToNew;
                        str = str4;
                        map8.put("overlay", Uv2.m7483R(AbstractC10949fW0.m29437j0(new Pair("h_align", "center"), new Pair("v_align", "center"), new Pair("content", map9))));
                        linkedHashMap = map2;
                        transformOldFormatToNew = map3;
                        str4 = str;
                        map5 = null;
                    }
                }
                map2 = linkedHashMap;
                map3 = transformOldFormatToNew;
                str = str4;
                linkedHashMap = map2;
                transformOldFormatToNew = map3;
                str4 = str;
                map5 = null;
            }
            buildLegacyNavigators = buildLegacyNavigators(str5, m34829y1);
            buildLegacyScript = buildLegacyScript(map, m1334m2, linkedHashMap2);
        }
        return new NormalizedConfig(transformOldFormatToNew, buildLegacyNavigators, linkedHashMap, buildLegacyScript);
    }

    public static final Long parseLegacyEndTimeToUnixMs(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "endTime");
        try {
            List m35612X0 = AbstractC13814x12.m35612X0(str, new String[]{" "}, 6);
            String str2 = (String) m35612X0.get(0);
            String str3 = (String) m35612X0.get(1);
            List m35612X02 = AbstractC13814x12.m35612X0(str2, new String[]{"-"}, 6);
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m35612X02, 10));
            Iterator it = m35612X02.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            int intValue = ((Number) arrayList.get(0)).intValue();
            int intValue2 = ((Number) arrayList.get(1)).intValue();
            int intValue3 = ((Number) arrayList.get(2)).intValue();
            List m35612X03 = AbstractC13814x12.m35612X0(str3, new String[]{":"}, 6);
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(m35612X03, 10));
            Iterator it2 = m35612X03.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
            }
            int intValue4 = ((Number) arrayList2.get(0)).intValue();
            int intValue5 = ((Number) arrayList2.get(1)).intValue();
            int intValue6 = ((Number) arrayList2.get(2)).intValue();
            Calendar calendar = Calendar.getInstance(z ? TimeZone.getTimeZone("UTC") : TimeZone.getDefault());
            calendar.set(1, intValue);
            calendar.set(2, intValue2 - 1);
            calendar.set(5, intValue3);
            calendar.set(11, intValue4);
            calendar.set(12, intValue5);
            calendar.set(13, intValue6);
            calendar.set(14, 0);
            return Long.valueOf(calendar.getTimeInMillis());
        } catch (Exception unused) {
            return null;
        }
    }

    private static final void rewriteFlexAutoSizeDefaultsInPlace(Object obj) {
        if (!Cg2.m1314b0(obj)) {
            if (obj instanceof List) {
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    rewriteFlexAutoSizeDefaultsInPlace(it.next());
                }
                return;
            } else {
                if (obj instanceof Iterable) {
                    Iterator it2 = ((Iterable) obj).iterator();
                    while (it2.hasNext()) {
                        rewriteFlexAutoSizeDefaultsInPlace(it2.next());
                    }
                    return;
                }
                return;
            }
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        Map m1334m = Cg2.m1334m(obj);
        Object obj2 = m1334m.get("type");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (AbstractC10379bz0.m10859k(str, ROW_TYPE)) {
            if (!m1334m.containsKey("width")) {
                m1334m.put("width", "fill");
            }
        } else if (AbstractC10379bz0.m10859k(str, COLUMN_TYPE) && !m1334m.containsKey("height")) {
            m1334m.put("height", "fill");
        }
        Iterator it3 = m1334m.values().iterator();
        while (it3.hasNext()) {
            rewriteFlexAutoSizeDefaultsInPlace(it3.next());
        }
    }

    private static final void rewriteLegacyAppearanceInPlace(Object obj) {
        if (!Cg2.m1314b0(obj)) {
            if (obj instanceof List) {
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    rewriteLegacyAppearanceInPlace(it.next());
                }
                return;
            } else {
                if (obj instanceof Iterable) {
                    Iterator it2 = ((Iterable) obj).iterator();
                    while (it2.hasNext()) {
                        rewriteLegacyAppearanceInPlace(it2.next());
                    }
                    return;
                }
                return;
            }
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        Map m1334m = Cg2.m1334m(obj);
        if (!m1334m.containsKey("event_handlers")) {
            Object obj2 = m1334m.get("on_appear");
            List list = null;
            List list2 = obj2 instanceof List ? (List) obj2 : null;
            Object obj3 = m1334m.get("transition_in");
            if (list2 != null) {
                List m34825u1 = AbstractC8207tz.m34825u1(list2);
                if (!m34825u1.isEmpty()) {
                    list = m34825u1;
                }
            } else if (obj3 instanceof Map) {
                Map<String, Object> convertFadeTransition = convertFadeTransition((Map) obj3);
                if (convertFadeTransition != null) {
                    list = Uv2.m7483R(convertFadeTransition);
                }
            } else if (obj3 instanceof List) {
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : (Iterable) obj3) {
                    Map map = obj4 instanceof Map ? (Map) obj4 : null;
                    Map<String, Object> convertFadeTransition2 = map != null ? convertFadeTransition(map) : null;
                    if (convertFadeTransition2 != null) {
                        arrayList.add(convertFadeTransition2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    list = arrayList;
                }
            }
            if (list != null) {
                m1334m.put("event_handlers", Uv2.m7483R(AbstractC10949fW0.m29437j0(new Pair("triggers", Uv2.m7483R(AbstractC11112gW0.m29787f0(new Pair("events", Uv2.m7483R("on_will_appear"))))), new Pair("animations", list))));
                if (list2 != null) {
                    m1334m.remove("on_appear");
                }
                if (obj3 != null) {
                    m1334m.remove("transition_in");
                }
            }
        }
        Iterator it3 = m1334m.values().iterator();
        while (it3.hasNext()) {
            rewriteLegacyAppearanceInPlace(it3.next());
        }
    }

    private static final void rewriteLegacyTimerTagsInPlace(Object obj) {
        Pair<String, String> legacyTimerTagToConverter;
        if (!Cg2.m1314b0(obj)) {
            if (obj instanceof List) {
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    rewriteLegacyTimerTagsInPlace(it.next());
                }
                return;
            } else {
                if (obj instanceof Iterable) {
                    Iterator it2 = ((Iterable) obj).iterator();
                    while (it2.hasNext()) {
                        rewriteLegacyTimerTagsInPlace(it2.next());
                    }
                    return;
                }
                return;
            }
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
        Map m1334m = Cg2.m1334m(obj);
        Object obj2 = m1334m.get("tag");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str != null) {
            String str2 = E12.m1735v0(str, "TIMER_", false) ? str : null;
            if (str2 != null && (legacyTimerTagToConverter = legacyTimerTagToConverter(str2)) != null) {
                String str3 = (String) legacyTimerTagToConverter.f51157a;
                String str4 = (String) legacyTimerTagToConverter.f51158b;
                m1334m.put("tag", TimerElementKt.TIMER_TAG);
                m1334m.put("converter", str3);
                if (str4 != null) {
                    m1334m.put("format", str4);
                }
            }
        }
        Iterator it3 = m1334m.values().iterator();
        while (it3.hasNext()) {
            rewriteLegacyTimerTagsInPlace(it3.next());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0178, code lost:
    
        if (((java.lang.Boolean) r2).booleanValue() != false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.util.Map<java.lang.String, java.lang.Object> transformAction(java.util.Map<java.lang.String, ? extends java.lang.Object> r10, java.util.Set<java.lang.String> r11) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.viewconfig.ConfigNormalizerKt.transformAction(java.util.Map, java.util.Set):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.lang.Object transformNode(java.lang.Object r19, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r20, java.util.Map<java.lang.String, java.lang.Integer> r21, java.util.Map<java.lang.String, java.lang.String> r22, java.util.Set<java.lang.String> r23) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.viewconfig.ConfigNormalizerKt.transformNode(java.lang.Object, java.util.Map, java.util.Map, java.util.Map, java.util.Set):java.lang.Object");
    }

    private static final Map<String, Object> transformOldFormatToNew(Map<String, ? extends Object> map, Map<String, Map<String, Object>> map2, Map<String, Integer> map3, Map<String, String> map4, Set<String> set) {
        Object transformNode = transformNode(map, map2, map3, map4, set);
        AbstractC10379bz0.m10863o(transformNode, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>{ com.adapty.ui.internal.mapping.viewconfig.ViewConfigurationMapperKt.JsonObject }");
        return (Map) transformNode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        if (r2 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r4 == 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.util.Map<java.lang.String, java.lang.Object> transformProductStringId(java.util.Map<java.lang.String, ? extends java.lang.Object> r5) {
        /*
            java.lang.String r0 = "id"
            java.lang.Object r0 = r5.get(r0)
            boolean r1 = r0 instanceof java.lang.String
            r2 = 0
            if (r1 == 0) goto Le
            java.lang.String r0 = (java.lang.String) r0
            goto Lf
        Le:
            r0 = r2
        Lf:
            java.lang.String r1 = "suffix"
            java.lang.Object r3 = r5.get(r1)
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto L1c
            java.lang.String r3 = (java.lang.String) r3
            goto L1d
        L1c:
            r3 = r2
        L1d:
            if (r0 == 0) goto L25
            int r4 = r0.length()
            if (r4 != 0) goto L60
        L25:
            java.lang.String r0 = "group_id"
            java.lang.Object r5 = r5.get(r0)
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L32
            java.lang.String r5 = (java.lang.String) r5
            goto L33
        L32:
            r5 = r2
        L33:
            if (r5 == 0) goto L3e
            int r0 = r5.length()
            if (r0 <= 0) goto L3c
            r2 = r5
        L3c:
            if (r2 != 0) goto L40
        L3e:
            java.lang.String r2 = "group_A"
        L40:
            java.lang.String r5 = "Legacy.productGroup["
            java.lang.String r0 = "]"
            java.lang.String r5 = p000.AbstractC8323vk.m35203n(r5, r2, r0)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r2 = "var"
            r0.<init>(r2, r5)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r2 = "scope"
            java.lang.String r4 = "global"
            r5.<init>(r2, r4)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r0, r5}
            java.util.Map r0 = p000.AbstractC10949fW0.m29437j0(r5)
        L60:
            GV0 r5 = new GV0
            r5.<init>()
            java.lang.String r2 = "product"
            r5.put(r2, r0)
            if (r3 == 0) goto L6f
            r5.put(r1, r3)
        L6f:
            GV0 r5 = r5.m2639b()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.viewconfig.ConfigNormalizerKt.transformProductStringId(java.util.Map):java.util.Map");
    }

    private static final Map<String, Object> transformSelectedCondition(Map<String, ? extends Object> map) {
        Object obj = map.get("type");
        if (AbstractC10379bz0.m10859k(obj, "selected_section")) {
            Object obj2 = map.get(SECTION_ID);
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'section_id' for a 'selected_section' condition", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj3 = map.get(FirebaseAnalytics.Param.INDEX);
            Number number = obj3 instanceof Number ? (Number) obj3 : null;
            if (number != null) {
                return AbstractC10949fW0.m29437j0(new Pair("var", "Legacy.sections.".concat(str)), new Pair("converter", "is_equal"), new Pair("converter_params", Integer.valueOf(number.intValue())), new Pair("scope", "global"));
            }
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'index' for a 'selected_section' condition", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        if (!AbstractC10379bz0.m10859k(obj, "selected_product")) {
            return null;
        }
        Object obj4 = map.get("product_id");
        String str2 = obj4 instanceof String ? (String) obj4 : null;
        if (str2 == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'product_id' for a 'selected_product' condition", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj5 = map.get(FirebaseAnalytics.Param.GROUP_ID);
        String str3 = obj5 instanceof String ? (String) obj5 : null;
        if (str3 == null) {
            str3 = ConstsKt.DEFAULT_PRODUCT_GROUP;
        }
        return AbstractC10949fW0.m29437j0(new Pair("var", "Legacy.productGroup.".concat(str3)), new Pair("converter", "is_equal"), new Pair("converter_params", str2), new Pair("scope", "global"));
    }
}

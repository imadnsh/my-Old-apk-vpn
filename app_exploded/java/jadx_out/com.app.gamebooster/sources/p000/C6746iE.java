package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5609l;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: iE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6746iE {

    /* renamed from: d */
    public static final int[] f46998d = {0, 4, 8};

    /* renamed from: e */
    public static final SparseIntArray f46999e;

    /* renamed from: f */
    public static final SparseIntArray f47000f;

    /* renamed from: a */
    public final HashMap f47001a = new HashMap();

    /* renamed from: b */
    public final boolean f47002b = true;

    /* renamed from: c */
    public final HashMap f47003c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f46999e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f47000f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 85);
        sparseIntArray.append(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    /* renamed from: c */
    public static int[] m30258c(C1973bm c1973bm, String str) {
        int i;
        String[] split = str.split(",");
        Context context = c1973bm.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < split.length) {
            String trim = split[i2].trim();
            Object obj = null;
            try {
                i = AbstractC9453Ov1.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0 && c1973bm.isInEditMode() && (c1973bm.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) c1973bm.getParent();
                if (trim != null) {
                    HashMap hashMap = constraintLayout.f20796m;
                    if (hashMap != null && hashMap.containsKey(trim)) {
                        obj = constraintLayout.f20796m.get(trim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    i = ((Integer) obj).intValue();
                }
            }
            iArr[i3] = i;
            i2++;
            i3++;
        }
        return i3 != split.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    /* renamed from: d */
    public static C6419dE m30259d(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        C6419dE c6419dE = new C6419dE();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? AbstractC9777Uv1.f15861c : AbstractC9777Uv1.f15859a);
        String[] strArr = AbstractC10379bz0.f22179a;
        C6615gE c6615gE = c6419dE.f43244b;
        C6680hE c6680hE = c6419dE.f43247e;
        C6550fE c6550fE = c6419dE.f43245c;
        C6482eE c6482eE = c6419dE.f43246d;
        int[] iArr = f46998d;
        SparseIntArray sparseIntArray = f46999e;
        if (z) {
            C2002cE c2002cE = new C2002cE();
            c2002cE.f22316a = new int[10];
            c2002cE.f22317b = new int[10];
            c2002cE.f22318c = 0;
            c2002cE.f22319d = new int[10];
            c2002cE.f22320e = new float[10];
            c2002cE.f22321f = 0;
            c2002cE.f22322g = new int[5];
            c2002cE.f22323h = new String[5];
            c2002cE.f22324i = 0;
            c2002cE.f22325j = new int[4];
            c2002cE.f22326k = new boolean[4];
            c2002cE.f22327l = 0;
            c6550fE.getClass();
            c6482eE.getClass();
            c6680hE.getClass();
            int i3 = 0;
            for (int indexCount = obtainStyledAttributes.getIndexCount(); i3 < indexCount; indexCount = i2) {
                int index = obtainStyledAttributes.getIndex(i3);
                int i4 = i3;
                switch (f47000f.get(index)) {
                    case 2:
                        i2 = indexCount;
                        c2002cE.m11006b(2, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43903I));
                        continue;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    case ILRD_CALLBACK_RESULT_VALUE:
                    case ILRD_DELIVERY_RESULT_VALUE:
                    case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
                    case AD_UNPLAYED_AT_CLEANUP_VALUE:
                    case NATIVE_AD_CREATIVE_SIZE_VALUE:
                    default:
                        StringBuilder sb = new StringBuilder("Unknown attribute 0x");
                        i2 = indexCount;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        AbstractC6925S.m30769z("ConstraintSet", sb.toString());
                        break;
                    case 5:
                        i2 = indexCount;
                        c2002cE.m11007c(5, obtainStyledAttributes.getString(index));
                        continue;
                    case 6:
                        i2 = indexCount;
                        c2002cE.m11006b(6, obtainStyledAttributes.getDimensionPixelOffset(index, c6482eE.f43897C));
                        break;
                    case 7:
                        i2 = indexCount;
                        c2002cE.m11006b(7, obtainStyledAttributes.getDimensionPixelOffset(index, c6482eE.f43898D));
                        break;
                    case 8:
                        i2 = indexCount;
                        c2002cE.m11006b(8, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43904J));
                        break;
                    case 11:
                        i2 = indexCount;
                        c2002cE.m11006b(11, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43910P));
                        break;
                    case 12:
                        i2 = indexCount;
                        c2002cE.m11006b(12, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43911Q));
                        break;
                    case 13:
                        i2 = indexCount;
                        c2002cE.m11006b(13, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43907M));
                        break;
                    case 14:
                        i2 = indexCount;
                        c2002cE.m11006b(14, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43909O));
                        break;
                    case 15:
                        i2 = indexCount;
                        c2002cE.m11006b(15, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43912R));
                        break;
                    case 16:
                        i2 = indexCount;
                        c2002cE.m11006b(16, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43908N));
                        break;
                    case 17:
                        i2 = indexCount;
                        c2002cE.m11006b(17, obtainStyledAttributes.getDimensionPixelOffset(index, c6482eE.f43927d));
                        break;
                    case 18:
                        i2 = indexCount;
                        c2002cE.m11006b(18, obtainStyledAttributes.getDimensionPixelOffset(index, c6482eE.f43929e));
                        break;
                    case 19:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6482eE.f43931f), 19);
                        break;
                    case 20:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6482eE.f43958w), 20);
                        break;
                    case 21:
                        i2 = indexCount;
                        c2002cE.m11006b(21, obtainStyledAttributes.getLayoutDimension(index, c6482eE.f43925c));
                        break;
                    case 22:
                        i2 = indexCount;
                        c2002cE.m11006b(22, iArr[obtainStyledAttributes.getInt(index, c6615gE.f45447a)]);
                        break;
                    case 23:
                        i2 = indexCount;
                        c2002cE.m11006b(23, obtainStyledAttributes.getLayoutDimension(index, c6482eE.f43923b));
                        break;
                    case 24:
                        i2 = indexCount;
                        c2002cE.m11006b(24, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43900F));
                        break;
                    case 27:
                        i2 = indexCount;
                        c2002cE.m11006b(27, obtainStyledAttributes.getInt(index, c6482eE.f43899E));
                        break;
                    case 28:
                        i2 = indexCount;
                        c2002cE.m11006b(28, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43901G));
                        break;
                    case 31:
                        i2 = indexCount;
                        c2002cE.m11006b(31, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43905K));
                        break;
                    case 34:
                        i2 = indexCount;
                        c2002cE.m11006b(34, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43902H));
                        break;
                    case 37:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6482eE.f43959x), 37);
                        break;
                    case 38:
                        i2 = indexCount;
                        int resourceId = obtainStyledAttributes.getResourceId(index, c6419dE.f43243a);
                        c6419dE.f43243a = resourceId;
                        c2002cE.m11006b(38, resourceId);
                        break;
                    case 39:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6482eE.f43915U), 39);
                        break;
                    case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6482eE.f43914T), 40);
                        break;
                    case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(41, obtainStyledAttributes.getInt(index, c6482eE.f43916V));
                        break;
                    case 42:
                        i2 = indexCount;
                        c2002cE.m11006b(42, obtainStyledAttributes.getInt(index, c6482eE.f43917W));
                        break;
                    case 43:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6615gE.f45449c), 43);
                        break;
                    case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11008d(44, true);
                        c2002cE.m11005a(obtainStyledAttributes.getDimension(index, c6680hE.f46184m), 44);
                        break;
                    case SDK_INIT_API_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6680hE.f46173b), 45);
                        break;
                    case AD_START_EVENT_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6680hE.f46174c), 46);
                        break;
                    case AD_CLICK_EVENT_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6680hE.f46175d), 47);
                        break;
                    case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6680hE.f46176e), 48);
                        break;
                    case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getDimension(index, c6680hE.f46177f), 49);
                        break;
                    case 50:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getDimension(index, c6680hE.f46178g), 50);
                        break;
                    case AD_REWARD_USER_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getDimension(index, c6680hE.f46180i), 51);
                        break;
                    case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getDimension(index, c6680hE.f46181j), 52);
                        break;
                    case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getDimension(index, c6680hE.f46182k), 53);
                        break;
                    case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(54, obtainStyledAttributes.getInt(index, c6482eE.f43918X));
                        break;
                    case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(55, obtainStyledAttributes.getInt(index, c6482eE.f43919Y));
                        break;
                    case AD_VISIBILITY_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(56, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43920Z));
                        break;
                    case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(57, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43922a0));
                        break;
                    case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(58, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43924b0));
                        break;
                    case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(59, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43926c0));
                        break;
                    case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6680hE.f46172a), 60);
                        break;
                    case 62:
                        i2 = indexCount;
                        c2002cE.m11006b(62, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43895A));
                        break;
                    case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6482eE.f43896B), 63);
                        break;
                    case 64:
                        i2 = indexCount;
                        c2002cE.m11006b(64, m30260f(obtainStyledAttributes, index, c6550fE.f44826a));
                        break;
                    case 65:
                        i2 = indexCount;
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            c2002cE.m11007c(65, obtainStyledAttributes.getString(index));
                            break;
                        } else {
                            c2002cE.m11007c(65, strArr[obtainStyledAttributes.getInteger(index, 0)]);
                            break;
                        }
                    case BLACK_SCREEN_IS_DETECTED_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(66, obtainStyledAttributes.getInt(index, 0));
                        break;
                    case NATIVE_PLAY_ASSET_TYPE_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6550fE.f44830e), 67);
                        break;
                    case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6615gE.f45450d), 68);
                        break;
                    case 69:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, 1.0f), 69);
                        break;
                    case ASSET_DOWNLOAD_RETRY_STATUS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, 1.0f), 70);
                        break;
                    case AD_VISIBLE_DURATION_MS_VALUE:
                        i2 = indexCount;
                        AbstractC6925S.m30751h("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case VM_TEMPLATE_CACHE_HIT_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(72, obtainStyledAttributes.getInt(index, c6482eE.f43932f0));
                        break;
                    case VM_TEMPLATE_PRE_DOWNLOAD_STATUS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(73, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43934g0));
                        break;
                    case CREATIVE_TRIGGERED_REDIRECT_VALUE:
                        i2 = indexCount;
                        c2002cE.m11007c(74, obtainStyledAttributes.getString(index));
                        break;
                    case BANNER_SIZE_NEGOTIATED_VALUE:
                        i2 = indexCount;
                        c2002cE.m11008d(75, obtainStyledAttributes.getBoolean(index, c6482eE.f43948n0));
                        break;
                    case DNS_OVER_HTTP_FLOW_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(76, obtainStyledAttributes.getInt(index, c6550fE.f44828c));
                        break;
                    case TEMP_PLACEMENT_BID_LOAD_VALUE:
                        i2 = indexCount;
                        c2002cE.m11007c(77, obtainStyledAttributes.getString(index));
                        break;
                    case NATIVE_IMAGE_DOWNSAMPLED_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(78, obtainStyledAttributes.getInt(index, c6615gE.f45448b));
                        break;
                    case 79:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6550fE.f44829d), 79);
                        break;
                    case 80:
                        i2 = indexCount;
                        c2002cE.m11008d(80, obtainStyledAttributes.getBoolean(index, c6482eE.f43944l0));
                        break;
                    case 81:
                        i2 = indexCount;
                        c2002cE.m11008d(81, obtainStyledAttributes.getBoolean(index, c6482eE.f43946m0));
                        break;
                    case EMBEDDED_BROWSER_STORE_PRESENTED_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(82, obtainStyledAttributes.getInteger(index, c6550fE.f44827b));
                        break;
                    case EMBEDDED_BROWSER_FALLBACK_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(83, m30260f(obtainStyledAttributes, index, c6680hE.f46179h));
                        break;
                    case EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE:
                        i2 = indexCount;
                        c2002cE.m11006b(84, obtainStyledAttributes.getInteger(index, c6550fE.f44832g));
                        break;
                    case EMBEDDED_BROWSER_APP_OPENED_VALUE:
                        i2 = indexCount;
                        c2002cE.m11005a(obtainStyledAttributes.getFloat(index, c6550fE.f44831f), 85);
                        break;
                    case DEEPLINK_OPEN_ATTEMPTED_VALUE:
                        i2 = indexCount;
                        int i5 = obtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                            c6550fE.f44834i = resourceId2;
                            c2002cE.m11006b(89, resourceId2);
                            if (c6550fE.f44834i != -1) {
                                c2002cE.m11006b(88, -2);
                                break;
                            }
                        } else if (i5 == 3) {
                            String string = obtainStyledAttributes.getString(index);
                            c6550fE.f44833h = string;
                            c2002cE.m11007c(90, string);
                            if (c6550fE.f44833h.indexOf("/") > 0) {
                                int resourceId3 = obtainStyledAttributes.getResourceId(index, -1);
                                c6550fE.f44834i = resourceId3;
                                c2002cE.m11006b(89, resourceId3);
                                c2002cE.m11006b(88, -2);
                                break;
                            } else {
                                c2002cE.m11006b(88, -1);
                                break;
                            }
                        } else {
                            c2002cE.m11006b(88, obtainStyledAttributes.getInteger(index, c6550fE.f44834i));
                            break;
                        }
                        break;
                    case ILRD_SUBSCRIPTION_RESULT_VALUE:
                        i2 = indexCount;
                        AbstractC6925S.m30769z("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        i2 = indexCount;
                        c2002cE.m11006b(93, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43906L));
                        break;
                    case C5609l.f39863f /* 94 */:
                        i2 = indexCount;
                        c2002cE.m11006b(94, obtainStyledAttributes.getDimensionPixelSize(index, c6482eE.f43913S));
                        break;
                    case 95:
                        i2 = indexCount;
                        m30261g(c2002cE, obtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i2 = indexCount;
                        m30261g(c2002cE, obtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i2 = indexCount;
                        c2002cE.m11006b(97, obtainStyledAttributes.getInt(index, c6482eE.f43950o0));
                        break;
                    case 98:
                        i2 = indexCount;
                        int i6 = AbstractC10063a21.f19779q;
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            c6419dE.f43243a = obtainStyledAttributes.getResourceId(index, c6419dE.f43243a);
                            break;
                        }
                    case 99:
                        i2 = indexCount;
                        c2002cE.m11008d(99, obtainStyledAttributes.getBoolean(index, c6482eE.f43933g));
                        break;
                }
                i3 = i4 + 1;
            }
        } else {
            int i7 = 0;
            for (int indexCount2 = obtainStyledAttributes.getIndexCount(); i7 < indexCount2; indexCount2 = i) {
                int index2 = obtainStyledAttributes.getIndex(i7);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        c6550fE.getClass();
                        c6482eE.getClass();
                        c6680hE.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        c6482eE.f43951p = m30260f(obtainStyledAttributes, index2, c6482eE.f43951p);
                        continue;
                    case 2:
                        i = indexCount2;
                        c6482eE.f43903I = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43903I);
                        continue;
                    case 3:
                        i = indexCount2;
                        c6482eE.f43949o = m30260f(obtainStyledAttributes, index2, c6482eE.f43949o);
                        continue;
                    case 4:
                        i = indexCount2;
                        c6482eE.f43947n = m30260f(obtainStyledAttributes, index2, c6482eE.f43947n);
                        continue;
                    case 5:
                        i = indexCount2;
                        c6482eE.f43960y = obtainStyledAttributes.getString(index2);
                        continue;
                    case 6:
                        i = indexCount2;
                        c6482eE.f43897C = obtainStyledAttributes.getDimensionPixelOffset(index2, c6482eE.f43897C);
                        continue;
                    case 7:
                        i = indexCount2;
                        c6482eE.f43898D = obtainStyledAttributes.getDimensionPixelOffset(index2, c6482eE.f43898D);
                        continue;
                    case 8:
                        i = indexCount2;
                        c6482eE.f43904J = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43904J);
                        continue;
                    case 9:
                        i = indexCount2;
                        c6482eE.f43957v = m30260f(obtainStyledAttributes, index2, c6482eE.f43957v);
                        continue;
                    case 10:
                        i = indexCount2;
                        c6482eE.f43956u = m30260f(obtainStyledAttributes, index2, c6482eE.f43956u);
                        continue;
                    case 11:
                        i = indexCount2;
                        c6482eE.f43910P = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43910P);
                        continue;
                    case 12:
                        i = indexCount2;
                        c6482eE.f43911Q = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43911Q);
                        continue;
                    case 13:
                        i = indexCount2;
                        c6482eE.f43907M = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43907M);
                        continue;
                    case 14:
                        i = indexCount2;
                        c6482eE.f43909O = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43909O);
                        continue;
                    case 15:
                        i = indexCount2;
                        c6482eE.f43912R = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43912R);
                        continue;
                    case 16:
                        i = indexCount2;
                        c6482eE.f43908N = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43908N);
                        continue;
                    case 17:
                        i = indexCount2;
                        c6482eE.f43927d = obtainStyledAttributes.getDimensionPixelOffset(index2, c6482eE.f43927d);
                        continue;
                    case 18:
                        i = indexCount2;
                        c6482eE.f43929e = obtainStyledAttributes.getDimensionPixelOffset(index2, c6482eE.f43929e);
                        continue;
                    case 19:
                        i = indexCount2;
                        c6482eE.f43931f = obtainStyledAttributes.getFloat(index2, c6482eE.f43931f);
                        continue;
                    case 20:
                        i = indexCount2;
                        c6482eE.f43958w = obtainStyledAttributes.getFloat(index2, c6482eE.f43958w);
                        continue;
                    case 21:
                        i = indexCount2;
                        c6482eE.f43925c = obtainStyledAttributes.getLayoutDimension(index2, c6482eE.f43925c);
                        continue;
                    case 22:
                        i = indexCount2;
                        int i8 = obtainStyledAttributes.getInt(index2, c6615gE.f45447a);
                        c6615gE.f45447a = i8;
                        c6615gE.f45447a = iArr[i8];
                        continue;
                    case 23:
                        i = indexCount2;
                        c6482eE.f43923b = obtainStyledAttributes.getLayoutDimension(index2, c6482eE.f43923b);
                        continue;
                    case 24:
                        i = indexCount2;
                        c6482eE.f43900F = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43900F);
                        continue;
                    case 25:
                        i = indexCount2;
                        c6482eE.f43935h = m30260f(obtainStyledAttributes, index2, c6482eE.f43935h);
                        continue;
                    case 26:
                        i = indexCount2;
                        c6482eE.f43937i = m30260f(obtainStyledAttributes, index2, c6482eE.f43937i);
                        continue;
                    case 27:
                        i = indexCount2;
                        c6482eE.f43899E = obtainStyledAttributes.getInt(index2, c6482eE.f43899E);
                        continue;
                    case 28:
                        i = indexCount2;
                        c6482eE.f43901G = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43901G);
                        continue;
                    case 29:
                        i = indexCount2;
                        c6482eE.f43939j = m30260f(obtainStyledAttributes, index2, c6482eE.f43939j);
                        continue;
                    case 30:
                        i = indexCount2;
                        c6482eE.f43941k = m30260f(obtainStyledAttributes, index2, c6482eE.f43941k);
                        continue;
                    case 31:
                        i = indexCount2;
                        c6482eE.f43905K = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43905K);
                        continue;
                    case 32:
                        i = indexCount2;
                        c6482eE.f43954s = m30260f(obtainStyledAttributes, index2, c6482eE.f43954s);
                        continue;
                    case 33:
                        i = indexCount2;
                        c6482eE.f43955t = m30260f(obtainStyledAttributes, index2, c6482eE.f43955t);
                        continue;
                    case 34:
                        i = indexCount2;
                        c6482eE.f43902H = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43902H);
                        continue;
                    case 35:
                        i = indexCount2;
                        c6482eE.f43945m = m30260f(obtainStyledAttributes, index2, c6482eE.f43945m);
                        continue;
                    case 36:
                        i = indexCount2;
                        c6482eE.f43943l = m30260f(obtainStyledAttributes, index2, c6482eE.f43943l);
                        continue;
                    case 37:
                        i = indexCount2;
                        c6482eE.f43959x = obtainStyledAttributes.getFloat(index2, c6482eE.f43959x);
                        continue;
                    case 38:
                        i = indexCount2;
                        c6419dE.f43243a = obtainStyledAttributes.getResourceId(index2, c6419dE.f43243a);
                        continue;
                    case 39:
                        i = indexCount2;
                        c6482eE.f43915U = obtainStyledAttributes.getFloat(index2, c6482eE.f43915U);
                        continue;
                    case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6482eE.f43914T = obtainStyledAttributes.getFloat(index2, c6482eE.f43914T);
                        continue;
                    case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6482eE.f43916V = obtainStyledAttributes.getInt(index2, c6482eE.f43916V);
                        continue;
                    case 42:
                        i = indexCount2;
                        c6482eE.f43917W = obtainStyledAttributes.getInt(index2, c6482eE.f43917W);
                        continue;
                    case 43:
                        i = indexCount2;
                        c6615gE.f45449c = obtainStyledAttributes.getFloat(index2, c6615gE.f45449c);
                        continue;
                    case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6680hE.f46183l = true;
                        c6680hE.f46184m = obtainStyledAttributes.getDimension(index2, c6680hE.f46184m);
                        continue;
                    case SDK_INIT_API_VALUE:
                        i = indexCount2;
                        c6680hE.f46173b = obtainStyledAttributes.getFloat(index2, c6680hE.f46173b);
                        continue;
                    case AD_START_EVENT_VALUE:
                        i = indexCount2;
                        c6680hE.f46174c = obtainStyledAttributes.getFloat(index2, c6680hE.f46174c);
                        continue;
                    case AD_CLICK_EVENT_VALUE:
                        i = indexCount2;
                        c6680hE.f46175d = obtainStyledAttributes.getFloat(index2, c6680hE.f46175d);
                        continue;
                    case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6680hE.f46176e = obtainStyledAttributes.getFloat(index2, c6680hE.f46176e);
                        continue;
                    case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6680hE.f46177f = obtainStyledAttributes.getDimension(index2, c6680hE.f46177f);
                        continue;
                    case 50:
                        i = indexCount2;
                        c6680hE.f46178g = obtainStyledAttributes.getDimension(index2, c6680hE.f46178g);
                        continue;
                    case AD_REWARD_USER_VALUE:
                        i = indexCount2;
                        c6680hE.f46180i = obtainStyledAttributes.getDimension(index2, c6680hE.f46180i);
                        continue;
                    case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6680hE.f46181j = obtainStyledAttributes.getDimension(index2, c6680hE.f46181j);
                        continue;
                    case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6680hE.f46182k = obtainStyledAttributes.getDimension(index2, c6680hE.f46182k);
                        continue;
                    case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                        i = indexCount2;
                        c6482eE.f43918X = obtainStyledAttributes.getInt(index2, c6482eE.f43918X);
                        continue;
                    case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                        i = indexCount2;
                        c6482eE.f43919Y = obtainStyledAttributes.getInt(index2, c6482eE.f43919Y);
                        continue;
                    case AD_VISIBILITY_VALUE:
                        i = indexCount2;
                        c6482eE.f43920Z = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43920Z);
                        continue;
                    case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6482eE.f43922a0 = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43922a0);
                        continue;
                    case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6482eE.f43924b0 = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43924b0);
                        continue;
                    case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6482eE.f43926c0 = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43926c0);
                        continue;
                    case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6680hE.f46172a = obtainStyledAttributes.getFloat(index2, c6680hE.f46172a);
                        continue;
                    case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                        i = indexCount2;
                        c6482eE.f43961z = m30260f(obtainStyledAttributes, index2, c6482eE.f43961z);
                        continue;
                    case 62:
                        i = indexCount2;
                        c6482eE.f43895A = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43895A);
                        continue;
                    case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                        i = indexCount2;
                        c6482eE.f43896B = obtainStyledAttributes.getFloat(index2, c6482eE.f43896B);
                        continue;
                    case 64:
                        i = indexCount2;
                        c6550fE.f44826a = m30260f(obtainStyledAttributes, index2, c6550fE.f44826a);
                        continue;
                    case 65:
                        i = indexCount2;
                        if (obtainStyledAttributes.peekValue(index2).type == 3) {
                            obtainStyledAttributes.getString(index2);
                            c6550fE.getClass();
                            break;
                        } else {
                            String str = strArr[obtainStyledAttributes.getInteger(index2, 0)];
                            c6550fE.getClass();
                            break;
                        }
                    case BLACK_SCREEN_IS_DETECTED_VALUE:
                        i = indexCount2;
                        obtainStyledAttributes.getInt(index2, 0);
                        c6550fE.getClass();
                        continue;
                    case NATIVE_PLAY_ASSET_TYPE_VALUE:
                        i = indexCount2;
                        c6550fE.f44830e = obtainStyledAttributes.getFloat(index2, c6550fE.f44830e);
                        break;
                    case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6615gE.f45450d = obtainStyledAttributes.getFloat(index2, c6615gE.f45450d);
                        break;
                    case 69:
                        i = indexCount2;
                        c6482eE.f43928d0 = obtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case ASSET_DOWNLOAD_RETRY_STATUS_VALUE:
                        i = indexCount2;
                        c6482eE.f43930e0 = obtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case AD_VISIBLE_DURATION_MS_VALUE:
                        i = indexCount2;
                        AbstractC6925S.m30751h("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case VM_TEMPLATE_CACHE_HIT_VALUE:
                        i = indexCount2;
                        c6482eE.f43932f0 = obtainStyledAttributes.getInt(index2, c6482eE.f43932f0);
                        break;
                    case VM_TEMPLATE_PRE_DOWNLOAD_STATUS_VALUE:
                        i = indexCount2;
                        c6482eE.f43934g0 = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43934g0);
                        break;
                    case CREATIVE_TRIGGERED_REDIRECT_VALUE:
                        i = indexCount2;
                        c6482eE.f43940j0 = obtainStyledAttributes.getString(index2);
                        break;
                    case BANNER_SIZE_NEGOTIATED_VALUE:
                        i = indexCount2;
                        c6482eE.f43948n0 = obtainStyledAttributes.getBoolean(index2, c6482eE.f43948n0);
                        break;
                    case DNS_OVER_HTTP_FLOW_VALUE:
                        i = indexCount2;
                        c6550fE.f44828c = obtainStyledAttributes.getInt(index2, c6550fE.f44828c);
                        break;
                    case TEMP_PLACEMENT_BID_LOAD_VALUE:
                        i = indexCount2;
                        c6482eE.f43942k0 = obtainStyledAttributes.getString(index2);
                        break;
                    case NATIVE_IMAGE_DOWNSAMPLED_VALUE:
                        i = indexCount2;
                        c6615gE.f45448b = obtainStyledAttributes.getInt(index2, c6615gE.f45448b);
                        break;
                    case 79:
                        i = indexCount2;
                        c6550fE.f44829d = obtainStyledAttributes.getFloat(index2, c6550fE.f44829d);
                        break;
                    case 80:
                        i = indexCount2;
                        c6482eE.f43944l0 = obtainStyledAttributes.getBoolean(index2, c6482eE.f43944l0);
                        break;
                    case 81:
                        i = indexCount2;
                        c6482eE.f43946m0 = obtainStyledAttributes.getBoolean(index2, c6482eE.f43946m0);
                        break;
                    case EMBEDDED_BROWSER_STORE_PRESENTED_VALUE:
                        i = indexCount2;
                        c6550fE.f44827b = obtainStyledAttributes.getInteger(index2, c6550fE.f44827b);
                        break;
                    case EMBEDDED_BROWSER_FALLBACK_VALUE:
                        i = indexCount2;
                        c6680hE.f46179h = m30260f(obtainStyledAttributes, index2, c6680hE.f46179h);
                        break;
                    case EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE:
                        i = indexCount2;
                        c6550fE.f44832g = obtainStyledAttributes.getInteger(index2, c6550fE.f44832g);
                        break;
                    case EMBEDDED_BROWSER_APP_OPENED_VALUE:
                        i = indexCount2;
                        c6550fE.f44831f = obtainStyledAttributes.getFloat(index2, c6550fE.f44831f);
                        break;
                    case DEEPLINK_OPEN_ATTEMPTED_VALUE:
                        i = indexCount2;
                        int i9 = obtainStyledAttributes.peekValue(index2).type;
                        if (i9 == 1) {
                            c6550fE.f44834i = obtainStyledAttributes.getResourceId(index2, -1);
                            break;
                        } else if (i9 == 3) {
                            String string2 = obtainStyledAttributes.getString(index2);
                            c6550fE.f44833h = string2;
                            if (string2.indexOf("/") > 0) {
                                c6550fE.f44834i = obtainStyledAttributes.getResourceId(index2, -1);
                                break;
                            }
                        } else {
                            obtainStyledAttributes.getInteger(index2, c6550fE.f44834i);
                            break;
                        }
                        break;
                    case ILRD_SUBSCRIPTION_RESULT_VALUE:
                        i = indexCount2;
                        AbstractC6925S.m30769z("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case ILRD_CALLBACK_RESULT_VALUE:
                    case ILRD_DELIVERY_RESULT_VALUE:
                    case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i = indexCount2;
                        sb2.append(Integer.toHexString(index2));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index2));
                        AbstractC6925S.m30769z("ConstraintSet", sb2.toString());
                        break;
                    case AD_UNPLAYED_AT_CLEANUP_VALUE:
                        i = indexCount2;
                        c6482eE.f43952q = m30260f(obtainStyledAttributes, index2, c6482eE.f43952q);
                        break;
                    case NATIVE_AD_CREATIVE_SIZE_VALUE:
                        i = indexCount2;
                        c6482eE.f43953r = m30260f(obtainStyledAttributes, index2, c6482eE.f43953r);
                        break;
                    case 93:
                        i = indexCount2;
                        c6482eE.f43906L = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43906L);
                        break;
                    case C5609l.f39863f /* 94 */:
                        i = indexCount2;
                        c6482eE.f43913S = obtainStyledAttributes.getDimensionPixelSize(index2, c6482eE.f43913S);
                        break;
                    case 95:
                        i = indexCount2;
                        m30261g(c6482eE, obtainStyledAttributes, index2, 0);
                        continue;
                    case 96:
                        i = indexCount2;
                        m30261g(c6482eE, obtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i = indexCount2;
                        c6482eE.f43950o0 = obtainStyledAttributes.getInt(index2, c6482eE.f43950o0);
                        break;
                }
                i7++;
            }
            if (c6482eE.f43940j0 != null) {
                c6482eE.f43938i0 = null;
            }
        }
        obtainStyledAttributes.recycle();
        return c6419dE;
    }

    /* renamed from: f */
    public static int m30260f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m30261g(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6746iE.m30261g(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    /* renamed from: h */
    public static void m30262h(C1603YD c1603yd, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i = -1;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                i = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : -1;
                r2 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                    String substring2 = str.substring(r2);
                    if (substring2.length() > 0) {
                        Float.parseFloat(substring2);
                    }
                } else {
                    String substring3 = str.substring(r2, indexOf2);
                    String substring4 = str.substring(indexOf2 + 1);
                    if (substring3.length() > 0 && substring4.length() > 0) {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && parseFloat2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            if (i == 1) {
                                Math.abs(parseFloat2 / parseFloat);
                            } else {
                                Math.abs(parseFloat / parseFloat2);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c1603yd.f18356G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final void m30263a(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i;
        HashMap hashMap;
        String str;
        C6746iE c6746iE = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap2 = c6746iE.f47003c;
        HashSet hashSet2 = new HashSet(hashMap2.keySet());
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!hashMap2.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    str = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    str = "UNKNOWN";
                }
                sb.append(str);
                AbstractC6925S.m30769z("ConstraintSet", sb.toString());
            } else {
                if (c6746iE.f47002b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (hashMap2.containsKey(Integer.valueOf(id))) {
                        hashSet2.remove(Integer.valueOf(id));
                        C6419dE c6419dE = (C6419dE) hashMap2.get(Integer.valueOf(id));
                        if (c6419dE != null) {
                            C6615gE c6615gE = c6419dE.f43244b;
                            C6482eE c6482eE = c6419dE.f43246d;
                            C6680hE c6680hE = c6419dE.f43247e;
                            if (childAt instanceof C1973bm) {
                                c6482eE.f43936h0 = 1;
                                C1973bm c1973bm = (C1973bm) childAt;
                                c1973bm.setId(id);
                                c1973bm.setType(c6482eE.f43932f0);
                                c1973bm.setMargin(c6482eE.f43934g0);
                                c1973bm.setAllowsGoneWidget(c6482eE.f43948n0);
                                int[] iArr = c6482eE.f43938i0;
                                if (iArr != null) {
                                    c1973bm.setReferencedIds(iArr);
                                } else {
                                    String str2 = c6482eE.f43940j0;
                                    if (str2 != null) {
                                        int[] m30258c = m30258c(c1973bm, str2);
                                        c6482eE.f43938i0 = m30258c;
                                        c1973bm.setReferencedIds(m30258c);
                                    }
                                }
                            }
                            C1603YD c1603yd = (C1603YD) childAt.getLayoutParams();
                            c1603yd.m8479a();
                            c6419dE.m28800a(c1603yd);
                            HashMap hashMap3 = c6419dE.f43248f;
                            Class<?> cls = childAt.getClass();
                            for (String str3 : hashMap3.keySet()) {
                                C1215SD c1215sd = (C1215SD) hashMap3.get(str3);
                                HashSet hashSet3 = hashSet2;
                                String m35202m = !c1215sd.f13743a ? AbstractC8323vk.m35202m("set", str3) : str3;
                                int i3 = i2;
                                try {
                                    int m4582A = AbstractC0804Lz.m4582A(c1215sd.f13744b);
                                    Class cls2 = Float.TYPE;
                                    Class cls3 = Integer.TYPE;
                                    switch (m4582A) {
                                        case 0:
                                            hashMap = hashMap3;
                                            cls.getMethod(m35202m, cls3).invoke(childAt, Integer.valueOf(c1215sd.f13745c));
                                            break;
                                        case 1:
                                            hashMap = hashMap3;
                                            cls.getMethod(m35202m, cls2).invoke(childAt, Float.valueOf(c1215sd.f13746d));
                                            break;
                                        case 2:
                                            hashMap = hashMap3;
                                            cls.getMethod(m35202m, cls3).invoke(childAt, Integer.valueOf(c1215sd.f13749g));
                                            break;
                                        case 3:
                                            Method method = cls.getMethod(m35202m, Drawable.class);
                                            hashMap = hashMap3;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(c1215sd.f13749g);
                                                method.invoke(childAt, colorDrawable);
                                            } catch (IllegalAccessException e) {
                                                e = e;
                                                StringBuilder m4597n = AbstractC0804Lz.m4597n(" Custom Attribute \"", str3, "\" not found on ");
                                                m4597n.append(cls.getName());
                                                AbstractC6925S.m30752i("TransitionLayout", m4597n.toString(), e);
                                                hashSet2 = hashSet3;
                                                i2 = i3;
                                                hashMap3 = hashMap;
                                            } catch (NoSuchMethodException e2) {
                                                e = e2;
                                                AbstractC6925S.m30752i("TransitionLayout", cls.getName() + " must have a method " + m35202m, e);
                                                hashSet2 = hashSet3;
                                                i2 = i3;
                                                hashMap3 = hashMap;
                                            } catch (InvocationTargetException e3) {
                                                e = e3;
                                                StringBuilder m4597n2 = AbstractC0804Lz.m4597n(" Custom Attribute \"", str3, "\" not found on ");
                                                m4597n2.append(cls.getName());
                                                AbstractC6925S.m30752i("TransitionLayout", m4597n2.toString(), e);
                                                hashSet2 = hashSet3;
                                                i2 = i3;
                                                hashMap3 = hashMap;
                                            }
                                        case 4:
                                            cls.getMethod(m35202m, CharSequence.class).invoke(childAt, c1215sd.f13747e);
                                            hashMap = hashMap3;
                                            break;
                                        case 5:
                                            cls.getMethod(m35202m, Boolean.TYPE).invoke(childAt, Boolean.valueOf(c1215sd.f13748f));
                                            hashMap = hashMap3;
                                            break;
                                        case 6:
                                            cls.getMethod(m35202m, cls2).invoke(childAt, Float.valueOf(c1215sd.f13746d));
                                            hashMap = hashMap3;
                                            break;
                                        case 7:
                                            cls.getMethod(m35202m, cls3).invoke(childAt, Integer.valueOf(c1215sd.f13745c));
                                            hashMap = hashMap3;
                                            break;
                                        default:
                                            hashMap = hashMap3;
                                            break;
                                    }
                                } catch (IllegalAccessException e4) {
                                    e = e4;
                                    hashMap = hashMap3;
                                } catch (NoSuchMethodException e5) {
                                    e = e5;
                                    hashMap = hashMap3;
                                } catch (InvocationTargetException e6) {
                                    e = e6;
                                    hashMap = hashMap3;
                                }
                                hashSet2 = hashSet3;
                                i2 = i3;
                                hashMap3 = hashMap;
                            }
                            hashSet = hashSet2;
                            i = i2;
                            childAt.setLayoutParams(c1603yd);
                            if (c6615gE.f45448b == 0) {
                                childAt.setVisibility(c6615gE.f45447a);
                            }
                            childAt.setAlpha(c6615gE.f45449c);
                            childAt.setRotation(c6680hE.f46172a);
                            childAt.setRotationX(c6680hE.f46173b);
                            childAt.setRotationY(c6680hE.f46174c);
                            childAt.setScaleX(c6680hE.f46175d);
                            childAt.setScaleY(c6680hE.f46176e);
                            if (c6680hE.f46179h != -1) {
                                if (((View) childAt.getParent()).findViewById(c6680hE.f46179h) != null) {
                                    float bottom = (r0.getBottom() + r0.getTop()) / 2.0f;
                                    float right = (r0.getRight() + r0.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(right - childAt.getLeft());
                                        childAt.setPivotY(bottom - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(c6680hE.f46177f)) {
                                    childAt.setPivotX(c6680hE.f46177f);
                                }
                                if (!Float.isNaN(c6680hE.f46178g)) {
                                    childAt.setPivotY(c6680hE.f46178g);
                                }
                            }
                            childAt.setTranslationX(c6680hE.f46180i);
                            childAt.setTranslationY(c6680hE.f46181j);
                            childAt.setTranslationZ(c6680hE.f46182k);
                            if (c6680hE.f46183l) {
                                childAt.setElevation(c6680hE.f46184m);
                            }
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i2;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                    i2 = i + 1;
                    c6746iE = this;
                    hashSet2 = hashSet;
                }
            }
            hashSet = hashSet2;
            i = i2;
            i2 = i + 1;
            c6746iE = this;
            hashSet2 = hashSet;
        }
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            C6419dE c6419dE2 = (C6419dE) hashMap2.get(num);
            if (c6419dE2 != null) {
                C6482eE c6482eE2 = c6419dE2.f43246d;
                if (c6482eE2.f43936h0 == 1) {
                    Context context = constraintLayout.getContext();
                    C1973bm c1973bm2 = new C1973bm(context);
                    c1973bm2.f16794a = new int[32];
                    c1973bm2.f16800g = new HashMap();
                    c1973bm2.f16796c = context;
                    C2040cm c2040cm = new C2040cm();
                    c2040cm.f22763s0 = 0;
                    c2040cm.f22764t0 = true;
                    c2040cm.f22765u0 = 0;
                    c2040cm.f22766v0 = false;
                    c1973bm2.f22031j = c2040cm;
                    c1973bm2.f16797d = c2040cm;
                    c1973bm2.m7878i();
                    c1973bm2.setVisibility(8);
                    c1973bm2.setId(num.intValue());
                    int[] iArr2 = c6482eE2.f43938i0;
                    if (iArr2 != null) {
                        c1973bm2.setReferencedIds(iArr2);
                    } else {
                        String str4 = c6482eE2.f43940j0;
                        if (str4 != null) {
                            int[] m30258c2 = m30258c(c1973bm2, str4);
                            c6482eE2.f43938i0 = m30258c2;
                            c1973bm2.setReferencedIds(m30258c2);
                        }
                    }
                    c1973bm2.setType(c6482eE2.f43932f0);
                    c1973bm2.setMargin(c6482eE2.f43934g0);
                    C1603YD m9550a = ConstraintLayout.m9550a();
                    c1973bm2.m7878i();
                    c6419dE2.m28800a(m9550a);
                    constraintLayout.addView(c1973bm2, m9550a);
                }
                if (c6482eE2.f43921a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    C1603YD m9550a2 = ConstraintLayout.m9550a();
                    c6419dE2.m28800a(m9550a2);
                    constraintLayout.addView(guideline, m9550a2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = constraintLayout.getChildAt(i4);
            if (childAt2 instanceof AbstractC1474WD) {
                ((AbstractC1474WD) childAt2).mo7874e(constraintLayout);
            }
        }
    }

    /* renamed from: b */
    public final void m30264b(ConstraintLayout constraintLayout) {
        int i;
        HashMap hashMap;
        int i2;
        C6746iE c6746iE = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap2 = c6746iE.f47003c;
        hashMap2.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            C1603YD c1603yd = (C1603YD) childAt.getLayoutParams();
            int id = childAt.getId();
            if (c6746iE.f47002b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!hashMap2.containsKey(Integer.valueOf(id))) {
                hashMap2.put(Integer.valueOf(id), new C6419dE());
            }
            C6419dE c6419dE = (C6419dE) hashMap2.get(Integer.valueOf(id));
            if (c6419dE == null) {
                i = childCount;
                hashMap = hashMap2;
                i2 = i3;
            } else {
                C6615gE c6615gE = c6419dE.f43244b;
                C6482eE c6482eE = c6419dE.f43246d;
                C6680hE c6680hE = c6419dE.f43247e;
                i = childCount;
                HashMap hashMap3 = new HashMap();
                hashMap = hashMap2;
                Class<?> cls = childAt.getClass();
                i2 = i3;
                HashMap hashMap4 = c6746iE.f47001a;
                for (String str : hashMap4.keySet()) {
                    C1215SD c1215sd = (C1215SD) hashMap4.get(str);
                    HashMap hashMap5 = hashMap4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            hashMap3.put(str, new C1215SD(c1215sd, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            hashMap3.put(str, new C1215SD(c1215sd, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e) {
                        StringBuilder m4597n = AbstractC0804Lz.m4597n(" Custom Attribute \"", str, "\" not found on ");
                        m4597n.append(cls.getName());
                        AbstractC6925S.m30752i("TransitionLayout", m4597n.toString(), e);
                    } catch (NoSuchMethodException e2) {
                        AbstractC6925S.m30752i("TransitionLayout", cls.getName() + " must have a method " + str, e2);
                    } catch (InvocationTargetException e3) {
                        StringBuilder m4597n2 = AbstractC0804Lz.m4597n(" Custom Attribute \"", str, "\" not found on ");
                        m4597n2.append(cls.getName());
                        AbstractC6925S.m30752i("TransitionLayout", m4597n2.toString(), e3);
                    }
                    hashMap4 = hashMap5;
                }
                c6419dE.f43248f = hashMap3;
                c6419dE.f43243a = id;
                c6482eE.f43935h = c1603yd.f18384e;
                c6482eE.f43937i = c1603yd.f18386f;
                c6482eE.f43939j = c1603yd.f18388g;
                c6482eE.f43941k = c1603yd.f18390h;
                c6482eE.f43943l = c1603yd.f18392i;
                c6482eE.f43945m = c1603yd.f18394j;
                c6482eE.f43947n = c1603yd.f18396k;
                c6482eE.f43949o = c1603yd.f18398l;
                c6482eE.f43951p = c1603yd.f18400m;
                c6482eE.f43952q = c1603yd.f18402n;
                c6482eE.f43953r = c1603yd.f18404o;
                c6482eE.f43954s = c1603yd.f18410s;
                c6482eE.f43955t = c1603yd.f18411t;
                c6482eE.f43956u = c1603yd.f18412u;
                c6482eE.f43957v = c1603yd.f18413v;
                c6482eE.f43958w = c1603yd.f18354E;
                c6482eE.f43959x = c1603yd.f18355F;
                c6482eE.f43960y = c1603yd.f18356G;
                c6482eE.f43961z = c1603yd.f18406p;
                c6482eE.f43895A = c1603yd.f18408q;
                c6482eE.f43896B = c1603yd.f18409r;
                c6482eE.f43897C = c1603yd.f18369T;
                c6482eE.f43898D = c1603yd.f18370U;
                c6482eE.f43899E = c1603yd.f18371V;
                c6482eE.f43931f = c1603yd.f18380c;
                c6482eE.f43927d = c1603yd.f18376a;
                c6482eE.f43929e = c1603yd.f18378b;
                c6482eE.f43923b = ((ViewGroup.MarginLayoutParams) c1603yd).width;
                c6482eE.f43925c = ((ViewGroup.MarginLayoutParams) c1603yd).height;
                c6482eE.f43900F = ((ViewGroup.MarginLayoutParams) c1603yd).leftMargin;
                c6482eE.f43901G = ((ViewGroup.MarginLayoutParams) c1603yd).rightMargin;
                c6482eE.f43902H = ((ViewGroup.MarginLayoutParams) c1603yd).topMargin;
                c6482eE.f43903I = ((ViewGroup.MarginLayoutParams) c1603yd).bottomMargin;
                c6482eE.f43906L = c1603yd.f18353D;
                c6482eE.f43914T = c1603yd.f18358I;
                c6482eE.f43915U = c1603yd.f18357H;
                c6482eE.f43917W = c1603yd.f18360K;
                c6482eE.f43916V = c1603yd.f18359J;
                c6482eE.f43944l0 = c1603yd.f18372W;
                c6482eE.f43946m0 = c1603yd.f18373X;
                c6482eE.f43918X = c1603yd.f18361L;
                c6482eE.f43919Y = c1603yd.f18362M;
                c6482eE.f43920Z = c1603yd.f18365P;
                c6482eE.f43922a0 = c1603yd.f18366Q;
                c6482eE.f43924b0 = c1603yd.f18363N;
                c6482eE.f43926c0 = c1603yd.f18364O;
                c6482eE.f43928d0 = c1603yd.f18367R;
                c6482eE.f43930e0 = c1603yd.f18368S;
                c6482eE.f43942k0 = c1603yd.f18374Y;
                c6482eE.f43908N = c1603yd.f18415x;
                c6482eE.f43910P = c1603yd.f18417z;
                c6482eE.f43907M = c1603yd.f18414w;
                c6482eE.f43909O = c1603yd.f18416y;
                c6482eE.f43912R = c1603yd.f18350A;
                c6482eE.f43911Q = c1603yd.f18351B;
                c6482eE.f43913S = c1603yd.f18352C;
                c6482eE.f43950o0 = c1603yd.f18375Z;
                c6482eE.f43904J = c1603yd.getMarginEnd();
                c6482eE.f43905K = c1603yd.getMarginStart();
                c6615gE.f45447a = childAt.getVisibility();
                c6615gE.f45449c = childAt.getAlpha();
                c6680hE.f46172a = childAt.getRotation();
                c6680hE.f46173b = childAt.getRotationX();
                c6680hE.f46174c = childAt.getRotationY();
                c6680hE.f46175d = childAt.getScaleX();
                c6680hE.f46176e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || pivotY != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    c6680hE.f46177f = pivotX;
                    c6680hE.f46178g = pivotY;
                }
                c6680hE.f46180i = childAt.getTranslationX();
                c6680hE.f46181j = childAt.getTranslationY();
                c6680hE.f46182k = childAt.getTranslationZ();
                if (c6680hE.f46183l) {
                    c6680hE.f46184m = childAt.getElevation();
                }
                if (childAt instanceof C1973bm) {
                    C1973bm c1973bm = (C1973bm) childAt;
                    c6482eE.f43948n0 = c1973bm.getAllowsGoneWidget();
                    c6482eE.f43938i0 = c1973bm.getReferencedIds();
                    c6482eE.f43932f0 = c1973bm.getType();
                    c6482eE.f43934g0 = c1973bm.getMargin();
                }
            }
            i3 = i2 + 1;
            c6746iE = this;
            childCount = i;
            hashMap2 = hashMap;
        }
    }

    /* renamed from: e */
    public final void m30265e(int i, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    C6419dE m30259d = m30259d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        m30259d.f43246d.f43921a = true;
                    }
                    this.f47003c.put(Integer.valueOf(m30259d.f43243a), m30259d);
                }
            }
        } catch (IOException e) {
            AbstractC6925S.m30752i("ConstraintSet", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            AbstractC6925S.m30752i("ConstraintSet", "Error parsing resource: " + i, e2);
        }
    }
}

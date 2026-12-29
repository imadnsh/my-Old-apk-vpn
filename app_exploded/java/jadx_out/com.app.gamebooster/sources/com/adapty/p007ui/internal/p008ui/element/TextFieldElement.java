package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.TextAlign;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C10428cG1;
import p000.C6616gF;
import p000.C8352wB;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.InterfaceC6747iF;

@Metadata(m32049d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\b\u0007\u0018\u00002\u00020\u0001:\u0007KLMNOPQB\u008d\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u0019\u001a\u00020\r\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010%\u001a\b\u0012\u0004\u0012\u00020 0$2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b0\u0010/R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u00103R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u000e\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010@\u001a\u0004\bA\u0010BR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u00101\u001a\u0004\bC\u00103R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\u0019\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u00107\u001a\u0004\bG\u00109R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010H\u001a\u0004\bI\u0010J¨\u0006R"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextFieldElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "value", "Lcom/adapty/ui/internal/ui/attributes/TextAlign;", "textAlign", "", "maxLines", "minLines", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "attributes", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;", "placeholder", "", "secureEntry", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;", "keyboardOptions", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;", "inputConstraints", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "validation", "invalidAttributes", "", "Lcom/adapty/ui/internal/ui/element/Action;", "submitActions", "isEditor", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;ZLcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;Lcom/adapty/ui/internal/utils/OneWayBinding;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/List;ZLcom/adapty/ui/internal/ui/element/BaseProps;)V", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "getValue$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/TwoWayBinding;", "Lcom/adapty/ui/internal/ui/attributes/TextAlign;", "getTextAlign$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/TextAlign;", "Ljava/lang/Integer;", "getMaxLines$adapty_ui_release", "()Ljava/lang/Integer;", "getMinLines$adapty_ui_release", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "getAttributes$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;", "getPlaceholder$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;", "Z", "getSecureEntry$adapty_ui_release", "()Z", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;", "getKeyboardOptions$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;", "getInputConstraints$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "getValidation$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/OneWayBinding;", "getInvalidAttributes$adapty_ui_release", "Ljava/util/List;", "getSubmitActions$adapty_ui_release", "()Ljava/util/List;", "isEditor$adapty_ui_release", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "AutoCapitalization", "ContentType", "InputConstraints", "KeyboardType", "Placeholder", "SubmitButton", "TextFieldKeyboardOptions", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextFieldElement implements UIElement {
    public static final int $stable = 0;
    private final BaseTextElement.Attributes attributes;
    private final BaseProps baseProps;
    private final InputConstraints inputConstraints;
    private final BaseTextElement.Attributes invalidAttributes;
    private final boolean isEditor;
    private final TextFieldKeyboardOptions keyboardOptions;
    private final Integer maxLines;
    private final Integer minLines;
    private final Placeholder placeholder;
    private final boolean secureEntry;
    private final List<Action> submitActions;
    private final TextAlign textAlign;
    private final OneWayBinding validation;
    private final TwoWayBinding value;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;", "", "<init>", "(Ljava/lang/String;I)V", "LnG0;", "toCompose-IUNYP9k", "()I", "toCompose", "NEVER", "SENTENCES", "WORDS", "CHARACTERS", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    @InternalAdaptyApi
    public enum AutoCapitalization {
        NEVER,
        SENTENCES,
        WORDS,
        CHARACTERS;

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AutoCapitalization.values().length];
                try {
                    iArr[AutoCapitalization.NEVER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AutoCapitalization.SENTENCES.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AutoCapitalization.WORDS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AutoCapitalization.CHARACTERS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* renamed from: toCompose-IUNYP9k, reason: not valid java name */
        public final int m36593toComposeIUNYP9k() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 3;
            }
            if (i == 3) {
                return 2;
            }
            if (i == 4) {
                return 1;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;", "", "<init>", "(Ljava/lang/String;I)V", "LiF;", "toCompose$adapty_ui_release", "()LiF;", "toCompose", "EMAIL", "PHONE", "USERNAME", "PASSWORD", "NEW_PASSWORD", "NAME", "GIVEN_NAME", "FAMILY_NAME", "MIDDLE_NAME", "NAME_PREFIX", "NAME_SUFFIX", "ONE_TIME_CODE", "POSTAL_CODE", "STREET_ADDRESS", "CITY", "STATE", "COUNTRY", "CREDIT_CARD_NUMBER", "CREDIT_CARD_SECURITY_CODE", "CREDIT_CARD_EXPIRATION", "CREDIT_CARD_EXPIRATION_MONTH", "CREDIT_CARD_EXPIRATION_YEAR", "BIRTHDATE", "BIRTHDATE_DAY", "BIRTHDATE_MONTH", "BIRTHDATE_YEAR", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    @InternalAdaptyApi
    public enum ContentType {
        EMAIL,
        PHONE,
        USERNAME,
        PASSWORD,
        NEW_PASSWORD,
        NAME,
        GIVEN_NAME,
        FAMILY_NAME,
        MIDDLE_NAME,
        NAME_PREFIX,
        NAME_SUFFIX,
        ONE_TIME_CODE,
        POSTAL_CODE,
        STREET_ADDRESS,
        CITY,
        STATE,
        COUNTRY,
        CREDIT_CARD_NUMBER,
        CREDIT_CARD_SECURITY_CODE,
        CREDIT_CARD_EXPIRATION,
        CREDIT_CARD_EXPIRATION_MONTH,
        CREDIT_CARD_EXPIRATION_YEAR,
        BIRTHDATE,
        BIRTHDATE_DAY,
        BIRTHDATE_MONTH,
        BIRTHDATE_YEAR;

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ContentType.values().length];
                try {
                    iArr[ContentType.EMAIL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ContentType.PHONE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ContentType.USERNAME.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ContentType.PASSWORD.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ContentType.NEW_PASSWORD.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ContentType.NAME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ContentType.GIVEN_NAME.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[ContentType.FAMILY_NAME.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[ContentType.MIDDLE_NAME.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[ContentType.NAME_PREFIX.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[ContentType.NAME_SUFFIX.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[ContentType.ONE_TIME_CODE.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[ContentType.POSTAL_CODE.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[ContentType.STREET_ADDRESS.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[ContentType.CITY.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[ContentType.STATE.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[ContentType.COUNTRY.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[ContentType.CREDIT_CARD_NUMBER.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[ContentType.CREDIT_CARD_SECURITY_CODE.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[ContentType.CREDIT_CARD_EXPIRATION.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[ContentType.CREDIT_CARD_EXPIRATION_MONTH.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[ContentType.CREDIT_CARD_EXPIRATION_YEAR.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[ContentType.BIRTHDATE.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[ContentType.BIRTHDATE_DAY.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[ContentType.BIRTHDATE_MONTH.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[ContentType.BIRTHDATE_YEAR.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final InterfaceC6747iF toCompose$adapty_ui_release() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45458d;
                case 2:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45476v;
                case 3:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45456b;
                case 4:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45457c;
                case 5:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45459e;
                case 6:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45470p;
                case 7:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45471q;
                case 8:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45472r;
                case 9:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45473s;
                case 10:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45474t;
                case 11:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45475u;
                case 12:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45454A;
                case 13:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45460f;
                case 14:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45469o;
                case 15:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45468n;
                case 16:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45467m;
                case 17:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45466l;
                case 18:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45461g;
                case 19:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45462h;
                case 20:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45463i;
                case 21:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45464j;
                case 22:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45465k;
                case 23:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45477w;
                case 24:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45478x;
                case 25:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45479y;
                case 26:
                    InterfaceC6747iF.f47009a.getClass();
                    return C6616gF.f45480z;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;", "", "LcG1;", "regex", "", "maxLength", "<init>", "(LcG1;Ljava/lang/Integer;)V", "LcG1;", "getRegex$adapty_ui_release", "()LcG1;", "Ljava/lang/Integer;", "getMaxLength$adapty_ui_release", "()Ljava/lang/Integer;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    @InternalAdaptyApi
    public static final class InputConstraints {
        public static final int $stable = 8;
        private final Integer maxLength;
        private final C10428cG1 regex;

        public InputConstraints(C10428cG1 c10428cG1, Integer num) {
            this.regex = c10428cG1;
            this.maxLength = num;
        }

        /* renamed from: getMaxLength$adapty_ui_release, reason: from getter */
        public final Integer getMaxLength() {
            return this.maxLength;
        }

        /* renamed from: getRegex$adapty_ui_release, reason: from getter */
        public final C10428cG1 getRegex() {
            return this.regex;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;", "", "<init>", "(Ljava/lang/String;I)V", "LJG0;", "toCompose-PjHm6EE", "()I", "toCompose", "DEFAULT", "EMAIL", "NUMBER", "DECIMAL", "PHONE", "URL", "ASCII", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    @InternalAdaptyApi
    public enum KeyboardType {
        DEFAULT,
        EMAIL,
        NUMBER,
        DECIMAL,
        PHONE,
        URL,
        ASCII;

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[KeyboardType.values().length];
                try {
                    iArr[KeyboardType.DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[KeyboardType.EMAIL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[KeyboardType.NUMBER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[KeyboardType.DECIMAL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[KeyboardType.PHONE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[KeyboardType.URL.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[KeyboardType.ASCII.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* renamed from: toCompose-PjHm6EE, reason: not valid java name */
        public final int m36594toComposePjHm6EE() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return 1;
                case 2:
                    return 6;
                case 3:
                    return 3;
                case 4:
                    return 9;
                case 5:
                    return 4;
                case 6:
                    return 5;
                case 7:
                    return 2;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;", "", "stringId", "Lcom/adapty/ui/internal/text/StringId;", "attributes", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "onOverflow", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;", "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;)V", "getAttributes$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "getOnOverflow$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;", "getStringId$adapty_ui_release", "()Lcom/adapty/ui/internal/text/StringId;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    @InternalAdaptyApi
    public static final class Placeholder {
        public static final int $stable = 8;
        private final BaseTextElement.Attributes attributes;
        private final BaseTextElement.OnOverflowMode onOverflow;
        private final StringId stringId;

        public Placeholder(StringId stringId, BaseTextElement.Attributes attributes, BaseTextElement.OnOverflowMode onOverflowMode) {
            AbstractC10379bz0.m10865q(stringId, "stringId");
            AbstractC10379bz0.m10865q(attributes, "attributes");
            this.stringId = stringId;
            this.attributes = attributes;
            this.onOverflow = onOverflowMode;
        }

        /* renamed from: getAttributes$adapty_ui_release, reason: from getter */
        public final BaseTextElement.Attributes getAttributes() {
            return this.attributes;
        }

        /* renamed from: getOnOverflow$adapty_ui_release, reason: from getter */
        public final BaseTextElement.OnOverflowMode getOnOverflow() {
            return this.onOverflow;
        }

        /* renamed from: getStringId$adapty_ui_release, reason: from getter */
        public final StringId getStringId() {
            return this.stringId;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;", "", "<init>", "(Ljava/lang/String;I)V", "LYr0;", "toCompose-eUduSuo", "()I", "toCompose", "DONE", "GO", "SEARCH", "SEND", "NEXT", "RETURN", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    @InternalAdaptyApi
    public enum SubmitButton {
        DONE,
        GO,
        SEARCH,
        SEND,
        NEXT,
        RETURN;

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SubmitButton.values().length];
                try {
                    iArr[SubmitButton.DONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SubmitButton.GO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SubmitButton.SEARCH.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SubmitButton.SEND.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SubmitButton.NEXT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[SubmitButton.RETURN.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* renamed from: toCompose-eUduSuo, reason: not valid java name */
        public final int m36595toComposeeUduSuo() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return 7;
                case 2:
                    return 2;
                case 3:
                    return 3;
                case 4:
                    return 4;
                case 5:
                    return 6;
                case 6:
                    return 1;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B/\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;", "", "keyboardType", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;", "contentType", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;", "autoCapitalization", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;", "submitButton", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;", "(Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;)V", "getAutoCapitalization$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;", "getContentType$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;", "getKeyboardType$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;", "getSubmitButton$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    @InternalAdaptyApi
    public static final class TextFieldKeyboardOptions {
        public static final int $stable = 0;
        private final AutoCapitalization autoCapitalization;
        private final ContentType contentType;
        private final KeyboardType keyboardType;
        private final SubmitButton submitButton;

        public TextFieldKeyboardOptions(KeyboardType keyboardType, ContentType contentType, AutoCapitalization autoCapitalization, SubmitButton submitButton) {
            this.keyboardType = keyboardType;
            this.contentType = contentType;
            this.autoCapitalization = autoCapitalization;
            this.submitButton = submitButton;
        }

        /* renamed from: getAutoCapitalization$adapty_ui_release, reason: from getter */
        public final AutoCapitalization getAutoCapitalization() {
            return this.autoCapitalization;
        }

        /* renamed from: getContentType$adapty_ui_release, reason: from getter */
        public final ContentType getContentType() {
            return this.contentType;
        }

        /* renamed from: getKeyboardType$adapty_ui_release, reason: from getter */
        public final KeyboardType getKeyboardType() {
            return this.keyboardType;
        }

        /* renamed from: getSubmitButton$adapty_ui_release, reason: from getter */
        public final SubmitButton getSubmitButton() {
            return this.submitButton;
        }
    }

    public TextFieldElement(TwoWayBinding twoWayBinding, TextAlign textAlign, Integer num, Integer num2, BaseTextElement.Attributes attributes, Placeholder placeholder, boolean z, TextFieldKeyboardOptions textFieldKeyboardOptions, InputConstraints inputConstraints, OneWayBinding oneWayBinding, BaseTextElement.Attributes attributes2, List<Action> list, boolean z2, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(twoWayBinding, "value");
        AbstractC10379bz0.m10865q(textAlign, "textAlign");
        AbstractC10379bz0.m10865q(attributes, "attributes");
        AbstractC10379bz0.m10865q(list, "submitActions");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.value = twoWayBinding;
        this.textAlign = textAlign;
        this.maxLines = num;
        this.minLines = num2;
        this.attributes = attributes;
        this.placeholder = placeholder;
        this.secureEntry = z;
        this.keyboardOptions = textFieldKeyboardOptions;
        this.inputConstraints = inputConstraints;
        this.validation = oneWayBinding;
        this.invalidAttributes = attributes2;
        this.submitActions = list;
        this.isEditor = z2;
        this.baseProps = baseProps;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 function1) {
        return UIElement.DefaultImpls.anyLayoutVariant(this, function1);
    }

    /* renamed from: getAttributes$adapty_ui_release, reason: from getter */
    public final BaseTextElement.Attributes getAttributes() {
        return this.attributes;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getBaseProps() {
        return this.baseProps;
    }

    /* renamed from: getInputConstraints$adapty_ui_release, reason: from getter */
    public final InputConstraints getInputConstraints() {
        return this.inputConstraints;
    }

    /* renamed from: getInvalidAttributes$adapty_ui_release, reason: from getter */
    public final BaseTextElement.Attributes getInvalidAttributes() {
        return this.invalidAttributes;
    }

    /* renamed from: getKeyboardOptions$adapty_ui_release, reason: from getter */
    public final TextFieldKeyboardOptions getKeyboardOptions() {
        return this.keyboardOptions;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        return UIElement.DefaultImpls.getLayoutRelevantProps(this);
    }

    /* renamed from: getMaxLines$adapty_ui_release, reason: from getter */
    public final Integer getMaxLines() {
        return this.maxLines;
    }

    /* renamed from: getMinLines$adapty_ui_release, reason: from getter */
    public final Integer getMinLines() {
        return this.minLines;
    }

    /* renamed from: getPlaceholder$adapty_ui_release, reason: from getter */
    public final Placeholder getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: getSecureEntry$adapty_ui_release, reason: from getter */
    public final boolean getSecureEntry() {
        return this.secureEntry;
    }

    public final List<Action> getSubmitActions$adapty_ui_release() {
        return this.submitActions;
    }

    /* renamed from: getTextAlign$adapty_ui_release, reason: from getter */
    public final TextAlign getTextAlign() {
        return this.textAlign;
    }

    /* renamed from: getValidation$adapty_ui_release, reason: from getter */
    public final OneWayBinding getValidation() {
        return this.validation;
    }

    /* renamed from: getValue$adapty_ui_release, reason: from getter */
    public final TwoWayBinding getValue() {
        return this.value;
    }

    /* renamed from: isEditor$adapty_ui_release, reason: from getter */
    public final boolean getIsEditor() {
        return this.isEditor;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        return UIElement.DefaultImpls.layoutRelevantPropsResolved(this, interfaceC1537XB, i);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new TextFieldElement$toComposable$1(this, dispatch, modifier), true, -692852690);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInColumn(InterfaceC1934bA interfaceC1934bA, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInColumn(this, interfaceC1934bA, function1, interfaceC11202h11);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInRow(InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInRow(this, interfaceC11741kK1, function1, interfaceC11202h11);
    }
}

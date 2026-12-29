package com.adapty.p007ui.internal.text;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12994s00;
import p000.C14284zw0;
import p000.C8248ud;
import p000.JO0;
import p000.LO0;
import p000.MO0;
import p000.U51;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00032\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringWrapper;", "", "()V", "Companion", "ComplexStr", "Single", "Str", "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;", "Lcom/adapty/ui/internal/text/StringWrapper$Single;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class StringWrapper {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Str EMPTY = new Str("", null, null, 6, null);
    private static final Str PRODUCT_NOT_FOUND = new Str("", 0 == true ? 1 : 0, null, 6, null);
    private static final Str CUSTOM_TAG_NOT_FOUND = new Str("", 0 == true ? 1 : 0, null, 6, null);

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringWrapper$Companion;", "", "()V", "CUSTOM_TAG_NOT_FOUND", "Lcom/adapty/ui/internal/text/StringWrapper$Str;", "getCUSTOM_TAG_NOT_FOUND", "()Lcom/adapty/ui/internal/text/StringWrapper$Str;", "EMPTY", "getEMPTY", "PRODUCT_NOT_FOUND", "getPRODUCT_NOT_FOUND", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Str getCUSTOM_TAG_NOT_FOUND() {
            return StringWrapper.CUSTOM_TAG_NOT_FOUND;
        }

        public final Str getEMPTY() {
            return StringWrapper.EMPTY;
        }

        public final Str getPRODUCT_NOT_FOUND() {
            return StringWrapper.PRODUCT_NOT_FOUND;
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;", "Lcom/adapty/ui/internal/text/StringWrapper;", "", "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;", "parts", "<init>", "(Ljava/util/List;)V", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "screen", "Lcom/adapty/ui/internal/text/AnnotatedStr;", "resolve", "(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)Lcom/adapty/ui/internal/text/AnnotatedStr;", "Ljava/util/List;", "getParts", "()Ljava/util/List;", "ComplexStrPart", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ComplexStr extends StringWrapper {
        private final List<ComplexStrPart> parts;

        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;", "", "()V", "Image", "Text", "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;", "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Text;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static abstract class ComplexStrPart {
            public static final int $stable = 0;

            @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;", "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;", "", "id", "Lzw0;", "inlineContent", "", "Lcom/adapty/ui/internal/ui/element/Action;", "actions", "", "contentSignature", "<init>", "(Ljava/lang/String;Lzw0;Ljava/util/List;I)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lzw0;", "getInlineContent", "()Lzw0;", "Ljava/util/List;", "getActions", "()Ljava/util/List;", "I", "getContentSignature", "()I", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Image extends ComplexStrPart {
                public static final int $stable = 8;
                private final List<Action> actions;
                private final int contentSignature;
                private final String id;
                private final C14284zw0 inlineContent;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Image(String str, C14284zw0 c14284zw0, List<Action> list, int i) {
                    super(null);
                    AbstractC10379bz0.m10865q(str, "id");
                    AbstractC10379bz0.m10865q(c14284zw0, "inlineContent");
                    AbstractC10379bz0.m10865q(list, "actions");
                    this.id = str;
                    this.inlineContent = c14284zw0;
                    this.actions = list;
                    this.contentSignature = i;
                }

                public final List<Action> getActions() {
                    return this.actions;
                }

                public final int getContentSignature() {
                    return this.contentSignature;
                }

                public final String getId() {
                    return this.id;
                }

                public final C14284zw0 getInlineContent() {
                    return this.inlineContent;
                }

                public /* synthetic */ Image(String str, C14284zw0 c14284zw0, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, c14284zw0, (i2 & 4) != 0 ? C12994s00.f56619a : list, (i2 & 8) != 0 ? 0 : i);
                }
            }

            @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Text;", "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;", "str", "Lcom/adapty/ui/internal/text/StringWrapper$Single;", "(Lcom/adapty/ui/internal/text/StringWrapper$Single;)V", "getStr", "()Lcom/adapty/ui/internal/text/StringWrapper$Single;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Text extends ComplexStrPart {
                public static final int $stable = 8;
                private final Single str;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Text(Single single) {
                    super(null);
                    AbstractC10379bz0.m10865q(single, "str");
                    this.str = single;
                }

                public final Single getStr() {
                    return this.str;
                }
            }

            public /* synthetic */ ComplexStrPart(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private ComplexStrPart() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ComplexStr(List<? extends ComplexStrPart> list) {
            super(null);
            AbstractC10379bz0.m10865q(list, "parts");
            this.parts = list;
        }

        public static /* synthetic */ AnnotatedStr resolve$default(ComplexStr complexStr, Function1 function1, NavigationEntry navigationEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                function1 = null;
            }
            if ((i & 2) != 0) {
                navigationEntry = null;
            }
            return complexStr.resolve(function1, navigationEntry);
        }

        public final List<ComplexStrPart> getParts() {
            return this.parts;
        }

        public final AnnotatedStr resolve(final Function1 dispatch, final NavigationEntry screen) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C8248ud c8248ud = new C8248ud();
            for (ComplexStrPart complexStrPart : this.parts) {
                if (complexStrPart instanceof ComplexStrPart.Text) {
                    StringWrapperKt.append(c8248ud, ((ComplexStrPart.Text) complexStrPart).getStr(), dispatch, screen);
                } else if (complexStrPart instanceof ComplexStrPart.Image) {
                    ComplexStrPart.Image image = (ComplexStrPart.Image) complexStrPart;
                    if (image.getActions().isEmpty() || dispatch == null || screen == null) {
                        U51.m7253l(c8248ud, image.getId());
                    } else {
                        final List<Action> actions = image.getActions();
                        int m34933d = c8248ud.m34933d(new JO0("action", null, new MO0() { // from class: com.adapty.ui.internal.text.StringWrapper$ComplexStr$resolve$annotatedString$1$1$1
                            @Override // p000.MO0
                            public final void onClick(LO0 lo0) {
                                AbstractC10379bz0.m10865q(lo0, "it");
                                Function1.this.invoke(new Message.ActionsRequested(actions, screen));
                            }
                        }));
                        try {
                            U51.m7253l(c8248ud, ((ComplexStrPart.Image) complexStrPart).getId());
                        } finally {
                            c8248ud.m34932c(m34933d);
                        }
                    }
                    linkedHashMap.put(image.getId(), image.getInlineContent());
                } else {
                    continue;
                }
            }
            return new AnnotatedStr(c8248ud.m34934e(), linkedHashMap);
        }
    }

    @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0001\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringWrapper$Single;", "Lcom/adapty/ui/internal/text/StringWrapper;", "value", "", "attrs", "Lcom/adapty/ui/internal/text/ComposeTextAttrs;", "actions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "(Ljava/lang/String;Lcom/adapty/ui/internal/text/ComposeTextAttrs;Ljava/util/List;)V", "getActions", "()Ljava/util/List;", "getAttrs", "()Lcom/adapty/ui/internal/text/ComposeTextAttrs;", "getValue", "()Ljava/lang/String;", "Lcom/adapty/ui/internal/text/StringWrapper$Str;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class Single extends StringWrapper {
        private final List<Action> actions;
        private final ComposeTextAttrs attrs;
        private final String value;

        public /* synthetic */ Single(String str, ComposeTextAttrs composeTextAttrs, List list, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, composeTextAttrs, list);
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        public final ComposeTextAttrs getAttrs() {
            return this.attrs;
        }

        public final String getValue() {
            return this.value;
        }

        private Single(String str, ComposeTextAttrs composeTextAttrs, List<Action> list) {
            super(null);
            this.value = str;
            this.attrs = composeTextAttrs;
            this.actions = list;
        }

        public /* synthetic */ Single(String str, ComposeTextAttrs composeTextAttrs, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, composeTextAttrs, (i & 4) != 0 ? C12994s00.f56619a : list, null);
        }
    }

    @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B+\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringWrapper$Str;", "Lcom/adapty/ui/internal/text/StringWrapper$Single;", "value", "", "attrs", "Lcom/adapty/ui/internal/text/ComposeTextAttrs;", "actions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "(Ljava/lang/String;Lcom/adapty/ui/internal/text/ComposeTextAttrs;Ljava/util/List;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Str extends Single {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Str(String str, ComposeTextAttrs composeTextAttrs, List<Action> list) {
            super(str, composeTextAttrs, list, null);
            AbstractC10379bz0.m10865q(str, "value");
            AbstractC10379bz0.m10865q(list, "actions");
        }

        public /* synthetic */ Str(String str, ComposeTextAttrs composeTextAttrs, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : composeTextAttrs, (i & 4) != 0 ? C12994s00.f56619a : list);
        }
    }

    public /* synthetic */ StringWrapper(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private StringWrapper() {
    }
}

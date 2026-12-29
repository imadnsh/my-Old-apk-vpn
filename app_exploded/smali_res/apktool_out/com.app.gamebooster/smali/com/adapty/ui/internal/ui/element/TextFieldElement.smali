.class public final Lcom/adapty/ui/internal/ui/element/TextFieldElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;,
        Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;,
        Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;,
        Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;,
        Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;,
        Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;,
        Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008.\u0008\u0007\u0018\u00002\u00020\u0001:\u0007KLMNOPQB\u008d\u0001\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u0019\u001a\u00020\r\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ1\u0010%\u001a\u0008\u0012\u0004\u0012\u00020 0$2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0006\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\'\u001a\u0004\u0008(\u0010)R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010*\u001a\u0004\u0008+\u0010,R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010-\u001a\u0004\u0008.\u0010/R\u001c\u0010\u0008\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010-\u001a\u0004\u00080\u0010/R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u00101\u001a\u0004\u00082\u00103R\u001c\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u00104\u001a\u0004\u00085\u00106R\u001a\u0010\u000e\u001a\u00020\r8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u00107\u001a\u0004\u00088\u00109R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010:\u001a\u0004\u0008;\u0010<R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010=\u001a\u0004\u0008>\u0010?R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010@\u001a\u0004\u0008A\u0010BR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u00101\u001a\u0004\u0008C\u00103R \u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00168\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010D\u001a\u0004\u0008E\u0010FR\u001a\u0010\u0019\u001a\u00020\r8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u00107\u001a\u0004\u0008G\u00109R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010H\u001a\u0004\u0008I\u0010J\u00a8\u0006R"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "value",
        "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
        "textAlign",
        "",
        "maxLines",
        "minLines",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "attributes",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;",
        "placeholder",
        "",
        "secureEntry",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;",
        "keyboardOptions",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;",
        "inputConstraints",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "validation",
        "invalidAttributes",
        "",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "submitActions",
        "isEditor",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;ZLcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;Lcom/adapty/ui/internal/utils/OneWayBinding;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/List;ZLcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lh11;",
        "modifier",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "getValue$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
        "getTextAlign$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
        "Ljava/lang/Integer;",
        "getMaxLines$adapty_ui_release",
        "()Ljava/lang/Integer;",
        "getMinLines$adapty_ui_release",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "getAttributes$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;",
        "getPlaceholder$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;",
        "Z",
        "getSecureEntry$adapty_ui_release",
        "()Z",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;",
        "getKeyboardOptions$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;",
        "getInputConstraints$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "getValidation$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "getInvalidAttributes$adapty_ui_release",
        "Ljava/util/List;",
        "getSubmitActions$adapty_ui_release",
        "()Ljava/util/List;",
        "isEditor$adapty_ui_release",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getBaseProps",
        "()Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "AutoCapitalization",
        "ContentType",
        "InputConstraints",
        "KeyboardType",
        "Placeholder",
        "SubmitButton",
        "TextFieldKeyboardOptions",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final attributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

.field private final baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

.field private final inputConstraints:Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;

.field private final invalidAttributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

.field private final isEditor:Z

.field private final keyboardOptions:Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;

.field private final maxLines:Ljava/lang/Integer;

.field private final minLines:Ljava/lang/Integer;

.field private final placeholder:Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

.field private final secureEntry:Z

.field private final submitActions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final textAlign:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

.field private final validation:Lcom/adapty/ui/internal/utils/OneWayBinding;

.field private final value:Lcom/adapty/ui/internal/utils/TwoWayBinding;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;ZLcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;Lcom/adapty/ui/internal/utils/OneWayBinding;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/List;ZLcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
            "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;",
            "Z",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;",
            "Lcom/adapty/ui/internal/utils/OneWayBinding;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;Z",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            ")V"
        }
    .end annotation

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "textAlign"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "submitActions"

    invoke-static {p12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p14, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->value:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->textAlign:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->maxLines:Ljava/lang/Integer;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->minLines:Ljava/lang/Integer;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->attributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->placeholder:Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    iput-boolean p7, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->secureEntry:Z

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->keyboardOptions:Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->inputConstraints:Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;

    iput-object p10, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->validation:Lcom/adapty/ui/internal/utils/OneWayBinding;

    iput-object p11, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->invalidAttributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    iput-object p12, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->submitActions:Ljava/util/List;

    iput-boolean p13, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->isEditor:Z

    iput-object p14, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method


# virtual methods
.method public anyLayoutVariant(Lkotlin/jvm/functions/Function1;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")Z"
        }
    .end annotation

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->anyLayoutVariant(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

.method public final getAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->attributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    return-object v0
.end method

.method public getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public final getInputConstraints$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->inputConstraints:Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;

    return-object v0
.end method

.method public final getInvalidAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->invalidAttributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    return-object v0
.end method

.method public final getKeyboardOptions$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->keyboardOptions:Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;

    return-object v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->getLayoutRelevantProps(Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public final getMaxLines$adapty_ui_release()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->maxLines:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getMinLines$adapty_ui_release()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->minLines:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getPlaceholder$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->placeholder:Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    return-object v0
.end method

.method public final getSecureEntry$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->secureEntry:Z

    return v0
.end method

.method public final getSubmitActions$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->submitActions:Ljava/util/List;

    return-object v0
.end method

.method public final getTextAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/TextAlign;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->textAlign:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    return-object v0
.end method

.method public final getValidation$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->validation:Lcom/adapty/ui/internal/utils/OneWayBinding;

    return-object v0
.end method

.method public final getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->value:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    return-object v0
.end method

.method public final isEditor$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->isEditor:Z

    return v0
.end method

.method public layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->layoutRelevantPropsResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p1

    return-object p1
.end method

.method public toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    const-string v0, "dispatch"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;Lkotlin/jvm/functions/Function1;Lh11;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, -0x294c17d2

    invoke-direct {p1, v0, p2, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method

.method public toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LbA;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInColumn(Lcom/adapty/ui/internal/ui/element/UIElement;LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method

.method public toComposableInRow(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LkK1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInRow(Lcom/adapty/ui/internal/ui/element/UIElement;LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method

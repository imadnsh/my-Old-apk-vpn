.class public final Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/BaseTextElement;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Attributes"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0015\u0008\u0007\u0018\u00002\u00020\u0001Ba\u0008\u0000\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000eR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\u0008\u0012\u0010\u0013R\u0018\u0010\u000c\u001a\u0004\u0018\u00010\u0005X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\u0008\u0016\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0018R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u0010R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u0010R\u0014\u0010\u0008\u001a\u00020\u0007X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u0018\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "",
        "fontId",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "fontSize",
        "",
        "strikethrough",
        "",
        "underline",
        "textColor",
        "background",
        "tint",
        "letterSpacing",
        "lineHeight",
        "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;Ljava/lang/Float;)V",
        "getBackground$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/VisualValue;",
        "getFontId$adapty_ui_release",
        "getFontSize$adapty_ui_release",
        "()Ljava/lang/Float;",
        "Ljava/lang/Float;",
        "getLetterSpacing$adapty_ui_release",
        "getLineHeight$adapty_ui_release",
        "getStrikethrough$adapty_ui_release",
        "()Z",
        "getTextColor$adapty_ui_release",
        "getTint$adapty_ui_release",
        "getUnderline$adapty_ui_release",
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
.field public static final $stable:I = 0x8


# instance fields
.field private final background:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final fontId:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final fontSize:Ljava/lang/Float;

.field private final letterSpacing:Ljava/lang/Float;

.field private final lineHeight:Ljava/lang/Float;

.field private final strikethrough:Z

.field private final textColor:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final tint:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final underline:Z


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;Ljava/lang/Float;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->fontId:Lcom/adapty/ui/internal/utils/VisualValue;

    .line 3
    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->fontSize:Ljava/lang/Float;

    .line 4
    iput-boolean p3, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->strikethrough:Z

    .line 5
    iput-boolean p4, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->underline:Z

    .line 6
    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->textColor:Lcom/adapty/ui/internal/utils/VisualValue;

    .line 7
    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->background:Lcom/adapty/ui/internal/utils/VisualValue;

    .line 8
    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->tint:Lcom/adapty/ui/internal/utils/VisualValue;

    .line 9
    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->letterSpacing:Ljava/lang/Float;

    .line 10
    iput-object p9, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->lineHeight:Ljava/lang/Float;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;Ljava/lang/Float;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit16 p11, p10, 0x80

    const/4 v0, 0x0

    if-eqz p11, :cond_0

    move-object p8, v0

    :cond_0
    and-int/lit16 p10, p10, 0x100

    if-eqz p10, :cond_1

    move-object p10, v0

    :goto_0
    move-object p9, p8

    move-object p8, p7

    move-object p7, p6

    move-object p6, p5

    move p5, p4

    move p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_1
    move-object p10, p9

    goto :goto_0

    .line 11
    :goto_1
    invoke-direct/range {p1 .. p10}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;-><init>(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;Ljava/lang/Float;)V

    return-void
.end method


# virtual methods
.method public final getBackground$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->background:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getFontId$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->fontId:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getFontSize$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->fontSize:Ljava/lang/Float;

    return-object v0
.end method

.method public final getLetterSpacing$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->letterSpacing:Ljava/lang/Float;

    return-object v0
.end method

.method public final getLineHeight$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->lineHeight:Ljava/lang/Float;

    return-object v0
.end method

.method public final getStrikethrough$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->strikethrough:Z

    return v0
.end method

.method public final getTextColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->textColor:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getTint$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->tint:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getUnderline$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->underline:Z

    return v0
.end method

.class public final Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Attributes"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0013\u0008\u0000\u0018\u00002\u00020\u0001BS\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u000fR\u0015\u0010\u000c\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\u0008\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u000fR\u0011\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u0017\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;",
        "",
        "fontAssetId",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "size",
        "",
        "strikethrough",
        "",
        "underline",
        "textColor",
        "background",
        "imageTint",
        "letterSpacing",
        "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;)V",
        "getBackground",
        "()Lcom/adapty/ui/internal/utils/VisualValue;",
        "getFontAssetId",
        "getImageTint",
        "getLetterSpacing",
        "()Ljava/lang/Float;",
        "Ljava/lang/Float;",
        "getSize",
        "getStrikethrough",
        "()Z",
        "getTextColor",
        "getUnderline",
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


# instance fields
.field private final background:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final fontAssetId:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final imageTint:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final letterSpacing:Ljava/lang/Float;

.field private final size:Ljava/lang/Float;

.field private final strikethrough:Z

.field private final textColor:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final underline:Z


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->fontAssetId:Lcom/adapty/ui/internal/utils/VisualValue;

    .line 3
    iput-object p2, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->size:Ljava/lang/Float;

    .line 4
    iput-boolean p3, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->strikethrough:Z

    .line 5
    iput-boolean p4, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->underline:Z

    .line 6
    iput-object p5, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->textColor:Lcom/adapty/ui/internal/utils/VisualValue;

    .line 7
    iput-object p6, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->background:Lcom/adapty/ui/internal/utils/VisualValue;

    .line 8
    iput-object p7, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->imageTint:Lcom/adapty/ui/internal/utils/VisualValue;

    .line 9
    iput-object p8, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->letterSpacing:Ljava/lang/Float;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 10

    move/from16 v0, p9

    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v9, v0

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    goto :goto_1

    :cond_0
    move-object/from16 v9, p8

    goto :goto_0

    .line 10
    :goto_1
    invoke-direct/range {v1 .. v9}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;-><init>(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;)V

    return-void
.end method


# virtual methods
.method public final getBackground()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->background:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getFontAssetId()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->fontAssetId:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getImageTint()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->imageTint:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getLetterSpacing()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->letterSpacing:Ljava/lang/Float;

    return-object v0
.end method

.method public final getSize()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->size:Ljava/lang/Float;

    return-object v0
.end method

.method public final getStrikethrough()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->strikethrough:Z

    return v0
.end method

.method public final getTextColor()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->textColor:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getUnderline()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->underline:Z

    return v0
.end method

.class public final Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;
.super Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Font"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0017\u0008\u0007\u0018\u00002\u00020\u0001Ba\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\u0008\u0001\u0010\u000c\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0010R\u0018\u0010\u000c\u001a\u0004\u0018\u00010\u0007X\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0008\u001a\u00020\tX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\u0008\u0018\u0010\u0019R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u0019R\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010!\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "familyName",
        "",
        "resources",
        "",
        "weight",
        "",
        "isItalic",
        "",
        "size",
        "",
        "color",
        "letterSpacing",
        "lineHeight",
        "customId",
        "(Ljava/lang/String;Ljava/util/List;IZFLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V",
        "getColor$adapty_ui_release",
        "()Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "getFamilyName$adapty_ui_release",
        "()Ljava/lang/String;",
        "isItalic$adapty_ui_release",
        "()Z",
        "getLetterSpacing$adapty_ui_release",
        "()Ljava/lang/Float;",
        "Ljava/lang/Float;",
        "getLineHeight$adapty_ui_release",
        "getResources$adapty_ui_release",
        "()Ljava/util/List;",
        "getSize$adapty_ui_release",
        "()F",
        "getWeight$adapty_ui_release",
        "()I",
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
.field private final color:Ljava/lang/Integer;

.field private final familyName:Ljava/lang/String;

.field private final isItalic:Z

.field private final letterSpacing:Ljava/lang/Float;

.field private final lineHeight:Ljava/lang/Float;

.field private final resources:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final size:F

.field private final weight:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/List;IZFLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;IZF",
            "Ljava/lang/Integer;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "familyName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "resources"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p9, v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->familyName:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->resources:Ljava/util/List;

    .line 5
    iput p3, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->weight:I

    .line 6
    iput-boolean p4, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->isItalic:Z

    .line 7
    iput p5, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->size:F

    .line 8
    iput-object p6, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->color:Ljava/lang/Integer;

    .line 9
    iput-object p7, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->letterSpacing:Ljava/lang/Float;

    .line 10
    iput-object p8, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->lineHeight:Ljava/lang/Float;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/List;IZFLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 11

    move/from16 v0, p10

    and-int/lit16 v0, v0, 0x100

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v10, v0

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    goto :goto_1

    :cond_0
    move-object/from16 v10, p9

    goto :goto_0

    .line 1
    :goto_1
    invoke-direct/range {v1 .. v10}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;-><init>(Ljava/lang/String;Ljava/util/List;IZFLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final getColor$adapty_ui_release()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->color:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getFamilyName$adapty_ui_release()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->familyName:Ljava/lang/String;

    return-object v0
.end method

.method public final getLetterSpacing$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->letterSpacing:Ljava/lang/Float;

    return-object v0
.end method

.method public final getLineHeight$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->lineHeight:Ljava/lang/Float;

    return-object v0
.end method

.method public final getResources$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->resources:Ljava/util/List;

    return-object v0
.end method

.method public final getSize$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->size:F

    return v0
.end method

.method public final getWeight$adapty_ui_release()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->weight:I

    return v0
.end method

.method public final isItalic$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->isItalic:Z

    return v0
.end method

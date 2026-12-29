.class public final Lcom/adapty/ui/internal/ui/attributes/Shape;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/attributes/Shape$Type;,
        Lcom/adapty/ui/internal/ui/attributes/Shape$Border;,
        Lcom/adapty/ui/internal/ui/attributes/Shape$Companion;,
        Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0012\u0008\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0004\u001a\u001b\u001c\u001dBC\u0008\u0000\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\t\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0002\u0010\rR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u000cX\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\u0008\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\tX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/Shape;",
        "",
        "fill",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "type",
        "Lcom/adapty/ui/internal/ui/attributes/Shape$Type;",
        "border",
        "Lcom/adapty/ui/internal/ui/attributes/Shape$Border;",
        "shadow",
        "Lcom/adapty/ui/internal/ui/attributes/Shadow;",
        "innerShadow",
        "blurRadius",
        "",
        "(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$Type;Lcom/adapty/ui/internal/ui/attributes/Shape$Border;Lcom/adapty/ui/internal/ui/attributes/Shadow;Lcom/adapty/ui/internal/ui/attributes/Shadow;Ljava/lang/Float;)V",
        "getBlurRadius$adapty_ui_release",
        "()Ljava/lang/Float;",
        "Ljava/lang/Float;",
        "getBorder$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Shape$Border;",
        "getFill$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/VisualValue;",
        "getInnerShadow$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Shadow;",
        "getShadow$adapty_ui_release",
        "getType$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Shape$Type;",
        "Border",
        "Companion",
        "CornerRadius",
        "Type",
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

.field public static final Companion:Lcom/adapty/ui/internal/ui/attributes/Shape$Companion;


# instance fields
.field private final blurRadius:Ljava/lang/Float;

.field private final border:Lcom/adapty/ui/internal/ui/attributes/Shape$Border;

.field private final fill:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final innerShadow:Lcom/adapty/ui/internal/ui/attributes/Shadow;

.field private final shadow:Lcom/adapty/ui/internal/ui/attributes/Shadow;

.field private final type:Lcom/adapty/ui/internal/ui/attributes/Shape$Type;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/Shape$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/attributes/Shape$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/attributes/Shape;->Companion:Lcom/adapty/ui/internal/ui/attributes/Shape$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/adapty/ui/internal/ui/attributes/Shape;->$stable:I

    return-void
.end method

.method public constructor <init>(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$Type;Lcom/adapty/ui/internal/ui/attributes/Shape$Border;Lcom/adapty/ui/internal/ui/attributes/Shadow;Lcom/adapty/ui/internal/ui/attributes/Shadow;Ljava/lang/Float;)V
    .locals 1

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->fill:Lcom/adapty/ui/internal/utils/VisualValue;

    .line 3
    iput-object p2, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->type:Lcom/adapty/ui/internal/ui/attributes/Shape$Type;

    .line 4
    iput-object p3, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->border:Lcom/adapty/ui/internal/ui/attributes/Shape$Border;

    .line 5
    iput-object p4, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->shadow:Lcom/adapty/ui/internal/ui/attributes/Shadow;

    .line 6
    iput-object p5, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->innerShadow:Lcom/adapty/ui/internal/ui/attributes/Shadow;

    .line 7
    iput-object p6, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->blurRadius:Ljava/lang/Float;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$Type;Lcom/adapty/ui/internal/ui/attributes/Shape$Border;Lcom/adapty/ui/internal/ui/attributes/Shadow;Lcom/adapty/ui/internal/ui/attributes/Shadow;Ljava/lang/Float;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_0

    const/4 p6, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 8
    invoke-direct/range {v0 .. v6}, Lcom/adapty/ui/internal/ui/attributes/Shape;-><init>(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$Type;Lcom/adapty/ui/internal/ui/attributes/Shape$Border;Lcom/adapty/ui/internal/ui/attributes/Shadow;Lcom/adapty/ui/internal/ui/attributes/Shadow;Ljava/lang/Float;)V

    return-void
.end method


# virtual methods
.method public final getBlurRadius$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->blurRadius:Ljava/lang/Float;

    return-object v0
.end method

.method public final getBorder$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$Border;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->border:Lcom/adapty/ui/internal/ui/attributes/Shape$Border;

    return-object v0
.end method

.method public final getFill$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->fill:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getInnerShadow$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shadow;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->innerShadow:Lcom/adapty/ui/internal/ui/attributes/Shadow;

    return-object v0
.end method

.method public final getShadow$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shadow;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->shadow:Lcom/adapty/ui/internal/ui/attributes/Shadow;

    return-object v0
.end method

.method public final getType$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$Type;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/Shape;->type:Lcom/adapty/ui/internal/ui/attributes/Shape$Type;

    return-object v0
.end method

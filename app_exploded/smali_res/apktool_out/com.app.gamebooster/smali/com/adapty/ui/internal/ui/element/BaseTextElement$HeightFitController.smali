.class final Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/BaseTextElement;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "HeightFitController"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0014\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u001d\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0006R#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u001d\u0010\u001a\u001a\u00020\u00198\u0006\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\u001b\u0012\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008\u001c\u0010\u001d\u00a8\u0006 "
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;",
        "",
        "",
        "cap",
        "<init>",
        "(I)V",
        "I",
        "getCap",
        "()I",
        "LV31;",
        "maxLines",
        "LV31;",
        "getMaxLines",
        "()LV31;",
        "",
        "idealBottoms",
        "[F",
        "capturedWidth",
        "Lkotlin/Function1;",
        "Le92;",
        "LTi2;",
        "onTextLayout",
        "Lkotlin/jvm/functions/Function1;",
        "getOnTextLayout",
        "()Lkotlin/jvm/functions/Function1;",
        "Lh11;",
        "modifier",
        "Lh11;",
        "getModifier",
        "()Lh11;",
        "getModifier$annotations",
        "()V",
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
.field private final cap:I

.field private capturedWidth:I

.field private idealBottoms:[F

.field private final maxLines:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field private final modifier:Lh11;

.field private final onTextLayout:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->cap:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->maxLines:LV31;

    const/4 p1, -0x1

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->capturedWidth:I

    new-instance p1, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;

    invoke-direct {p1, p0}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;-><init>(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->onTextLayout:Lkotlin/jvm/functions/Function1;

    new-instance p1, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$modifier$1;

    invoke-direct {p1, p0}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$modifier$1;-><init>(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->modifier:Lh11;

    return-void
.end method

.method public static final synthetic access$getCapturedWidth$p(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;)I
    .locals 0

    iget p0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->capturedWidth:I

    return p0
.end method

.method public static final synthetic access$getIdealBottoms$p(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;)[F
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->idealBottoms:[F

    return-object p0
.end method

.method public static final synthetic access$setCapturedWidth$p(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;I)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->capturedWidth:I

    return-void
.end method

.method public static final synthetic access$setIdealBottoms$p(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;[F)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->idealBottoms:[F

    return-void
.end method

.method public static synthetic getModifier$annotations()V
    .locals 0

    return-void
.end method


# virtual methods
.method public final getCap()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->cap:I

    return v0
.end method

.method public final getMaxLines()LV31;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LV31;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->maxLines:LV31;

    return-object v0
.end method

.method public final getModifier()Lh11;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->modifier:Lh11;

    return-object v0
.end method

.method public final getOnTextLayout()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->onTextLayout:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

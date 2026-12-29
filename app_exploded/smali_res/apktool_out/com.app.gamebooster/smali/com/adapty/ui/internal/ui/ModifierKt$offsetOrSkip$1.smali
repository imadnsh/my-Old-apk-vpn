.class final Lcom/adapty/ui/internal/ui/ModifierKt$offsetOrSkip$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ModifierKt;->offsetOrSkip(Lh11;Lcom/adapty/ui/internal/ui/element/OffsetProvider;)Lh11;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LcR;",
        "Lyx0;",
        "invoke-Bjo55l4",
        "(LcR;)J",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $offsetProvider:Lcom/adapty/ui/internal/ui/element/OffsetProvider;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/OffsetProvider;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$offsetOrSkip$1;->$offsetProvider:Lcom/adapty/ui/internal/ui/element/OffsetProvider;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LcR;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/ModifierKt$offsetOrSkip$1;->invoke-Bjo55l4(LcR;)J

    move-result-wide v0

    new-instance p1, Lyx0;

    invoke-direct {p1, v0, v1}, Lyx0;-><init>(J)V

    return-object p1
.end method

.method public final invoke-Bjo55l4(LcR;)J
    .locals 6

    const-string v0, "$this$offset"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ModifierKt$offsetOrSkip$1;->$offsetProvider:Lcom/adapty/ui/internal/ui/element/OffsetProvider;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/OffsetProvider;->getOffset()Ld02;

    move-result-object v0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/DpOffset;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/DpOffset;->getX()F

    move-result v0

    invoke-interface {p1, v0}, LcR;->G(F)I

    move-result v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$offsetOrSkip$1;->$offsetProvider:Lcom/adapty/ui/internal/ui/element/OffsetProvider;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/OffsetProvider;->getOffset()Ld02;

    move-result-object v1

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/attributes/DpOffset;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/DpOffset;->getY()F

    move-result v1

    invoke-interface {p1, v1}, LcR;->G(F)I

    move-result p1

    int-to-long v0, v0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    int-to-long v2, p1

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    return-wide v0
.end method

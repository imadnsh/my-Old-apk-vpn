.class final Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $$changed:I

.field final synthetic $content:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $this_withActiveAnimations:Lcom/adapty/ui/internal/ui/element/UIElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lkotlin/jvm/functions/Function2;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;->$this_withActiveAnimations:Lcom/adapty/ui/internal/ui/element/UIElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;->$content:Lkotlin/jvm/functions/Function2;

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;->$$changed:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 3

    .line 2
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;->$this_withActiveAnimations:Lcom/adapty/ui/internal/ui/element/UIElement;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;->$content:Lkotlin/jvm/functions/Function2;

    iget v2, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$1;->$$changed:I

    or-int/lit8 v2, v2, 0x1

    invoke-static {v2}, LCg2;->r0(I)I

    move-result v2

    invoke-static {p2, v0, v1, p1, v2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method

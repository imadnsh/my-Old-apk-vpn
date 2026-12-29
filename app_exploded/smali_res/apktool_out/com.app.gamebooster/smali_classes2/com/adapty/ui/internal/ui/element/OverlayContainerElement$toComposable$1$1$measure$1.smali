.class final Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $backgroundPlacements:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Leo1;",
            "Lyx0;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $mainPlaceable:Leo1;

.field final synthetic $overlayPlacements:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Leo1;",
            "Lyx0;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Leo1;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lkotlin/Pair<",
            "+",
            "Leo1;",
            "Lyx0;",
            ">;>;",
            "Leo1;",
            "Ljava/util/List<",
            "+",
            "Lkotlin/Pair<",
            "+",
            "Leo1;",
            "Lyx0;",
            ">;>;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;->$backgroundPlacements:Ljava/util/List;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;->$mainPlaceable:Leo1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;->$overlayPlacements:Ljava/util/List;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ldo1;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;->invoke(Ldo1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ldo1;)V
    .locals 5

    const-string v0, "$this$layout"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;->$backgroundPlacements:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/Pair;

    .line 4
    iget-object v2, v1, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 5
    check-cast v2, Leo1;

    .line 6
    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 7
    check-cast v1, Lyx0;

    .line 8
    iget-wide v3, v1, Lyx0;->a:J

    .line 9
    invoke-static {p1, v2, v3, v4}, Ldo1;->o(Ldo1;Leo1;J)V

    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;->$mainPlaceable:Leo1;

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 11
    invoke-virtual {p1, v0, v2, v2, v1}, Ldo1;->k(Leo1;IIF)V

    .line 12
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;->$overlayPlacements:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    .line 13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/Pair;

    .line 14
    iget-object v2, v1, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 15
    check-cast v2, Leo1;

    .line 16
    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 17
    check-cast v1, Lyx0;

    .line 18
    iget-wide v3, v1, Lyx0;->a:J

    .line 19
    invoke-static {p1, v2, v3, v4}, Ldo1;->o(Ldo1;Leo1;J)V

    goto :goto_1

    :cond_1
    return-void
.end method

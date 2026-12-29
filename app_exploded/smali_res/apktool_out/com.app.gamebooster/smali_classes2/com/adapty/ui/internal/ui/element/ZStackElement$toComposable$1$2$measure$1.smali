.class final Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2;->measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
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
.field final synthetic $alignment:Lp7;

.field final synthetic $height:I

.field final synthetic $placeables:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Leo1;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $this_Layout:LpX0;

.field final synthetic $width:I


# direct methods
.method public constructor <init>(Ljava/util/List;Lp7;IILpX0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Leo1;",
            ">;",
            "Lp7;",
            "II",
            "LpX0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$placeables:Ljava/util/List;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$alignment:Lp7;

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$width:I

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$height:I

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$this_Layout:LpX0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ldo1;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->invoke(Ldo1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ldo1;)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "$this$layout"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$placeables:Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$alignment:Lp7;

    iget v9, v0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$width:I

    iget v10, v0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$height:I

    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;->$this_Layout:LpX0;

    .line 3
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v12, v4

    check-cast v12, Leo1;

    .line 4
    iget v4, v12, Leo1;->a:I

    .line 5
    iget v5, v12, Leo1;->b:I

    int-to-long v6, v4

    const/16 v4, 0x20

    shl-long/2addr v6, v4

    int-to-long v13, v5

    const-wide v15, 0xffffffffL

    and-long/2addr v13, v15

    or-long v5, v6, v13

    int-to-long v7, v9

    shl-long/2addr v7, v4

    int-to-long v13, v10

    and-long/2addr v13, v15

    or-long/2addr v7, v13

    move-wide v4, v5

    move-wide v6, v7

    .line 6
    invoke-interface {v11}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v8

    .line 7
    invoke-interface/range {v3 .. v8}, Lp7;->a(JJLbJ0;)J

    move-result-wide v4

    .line 8
    invoke-static {v1, v12, v4, v5}, Ldo1;->o(Ldo1;Leo1;J)V

    goto :goto_0

    :cond_0
    return-void
.end method

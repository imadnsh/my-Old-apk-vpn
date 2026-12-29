.class final Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->invoke(Ljq;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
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
.field final synthetic $imageBitmap:LXq0;

.field final synthetic $naturalSize$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LXq0;LV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LXq0;",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;->$imageBitmap:LXq0;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;->$naturalSize$delegate:LV31;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;->$naturalSize$delegate:LV31;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->access$invoke$lambda$2(LV31;)Lkotlin/Pair;

    move-result-object v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;->$naturalSize$delegate:LV31;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;->$imageBitmap:LXq0;

    check-cast v1, LG9;

    .line 4
    iget-object v1, v1, LG9;->a:Landroid/graphics/Bitmap;

    .line 5
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;->$imageBitmap:LXq0;

    check-cast v2, LG9;

    .line 7
    iget-object v2, v2, LG9;->a:Landroid/graphics/Bitmap;

    .line 8
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    .line 9
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 10
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    invoke-static {v0, v3}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->access$invoke$lambda$3(LV31;Lkotlin/Pair;)V

    :cond_0
    return-void
.end method

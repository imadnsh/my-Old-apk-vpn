.class final Lcom/adapty/ui/internal/utils/BitmapKt$getBitmap$4;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/utils/BitmapKt;->getBitmap(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;ILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;)Landroid/graphics/Bitmap;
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
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "Ljava/io/InputStream;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $source:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/BitmapKt$getBitmap$4;->$context:Landroid/content/Context;

    iput-object p2, p0, Lcom/adapty/ui/internal/utils/BitmapKt$getBitmap$4;->$source:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/io/InputStream;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adapty/ui/internal/utils/BitmapKt$getBitmap$4;->$context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/adapty/ui/internal/utils/BitmapKt$getBitmap$4;->$source:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;->getPath$adapty_ui_release()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/BitmapKt$getBitmap$4;->invoke()Ljava/io/InputStream;

    move-result-object v0

    return-object v0
.end method

.class public final Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpf2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "com/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "Lcom/adapty/ui/AdaptyCustomAsset;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/ui/AdaptyCustomAsset;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Lcom/adapty/ui/AdaptyCustomAsset;",
        "crossplatform_release"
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
.field final synthetic $elementAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $gson:LTi0;

.field final synthetic this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;Lpf2;LTi0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;",
            "Lpf2;",
            "LTi0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->$gson:LTi0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Lcom/adapty/ui/AdaptyCustomAsset;
    .locals 12

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    :try_start_0
    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 3
    :goto_0
    instance-of v0, p1, LiI1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object p1, v1

    .line 4
    :cond_0
    check-cast p1, LgC0;

    if-nez p1, :cond_1

    goto/16 :goto_7

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    const-string v2, "type"

    invoke-static {v0, p1, v2}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getStringOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v2

    const-class v3, Lcom/adapty/internal/crossplatform/FileLocationArgs;

    const-string v4, "value"

    const-string v5, "color"

    sparse-switch v2, :sswitch_data_0

    goto/16 :goto_7

    :sswitch_0
    const-string v2, "linear-gradient"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_7

    .line 6
    :cond_2
    :try_start_1
    const-string v0, "values"

    invoke-virtual {p1, v0}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    .line 7
    :goto_1
    instance-of v2, v0, LiI1;

    if-eqz v2, :cond_3

    move-object v0, v1

    .line 8
    :cond_3
    check-cast v0, LzB0;

    if-eqz v0, :cond_12

    .line 9
    iget-object v2, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    .line 10
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 11
    iget-object v0, v0, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    .line 12
    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 13
    check-cast v3, LPB0;

    .line 14
    instance-of v4, v3, LgC0;

    if-nez v4, :cond_5

    move-object v6, v1

    goto :goto_3

    .line 15
    :cond_5
    invoke-static {v2, p1, v5}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getStringOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_12

    .line 16
    invoke-static {v2, v4}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$asColorOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_12

    .line 17
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    .line 18
    check-cast v3, LgC0;

    const-string v6, "p"

    invoke-static {v2, v3, v6}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getFloatOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v3

    if-eqz v3, :cond_12

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    .line 19
    new-instance v6, Lcom/adapty/ui/AdaptyCustomGradientAsset$ColorStop;

    invoke-direct {v6, v3, v4}, Lcom/adapty/ui/AdaptyCustomGradientAsset$ColorStop;-><init>(FI)V

    :goto_3
    if-eqz v6, :cond_4

    .line 20
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 21
    :cond_6
    :try_start_2
    const-string v0, "points"

    invoke-virtual {p1, v0}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 22
    :goto_4
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_7

    move-object p1, v1

    .line 23
    :cond_7
    check-cast p1, LgC0;

    if-nez p1, :cond_8

    goto/16 :goto_7

    .line 24
    :cond_8
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    const-string v2, "x0"

    invoke-static {v0, p1, v2}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getFloatOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v0

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v8

    .line 25
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    const-string v2, "x1"

    invoke-static {v0, p1, v2}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getFloatOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v0

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v10

    .line 26
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    const-string v2, "y0"

    invoke-static {v0, p1, v2}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getFloatOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v0

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v9

    .line 27
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    const-string v2, "y1"

    invoke-static {v0, p1, v2}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getFloatOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/Float;

    move-result-object p1

    if-eqz p1, :cond_12

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result v11

    .line 28
    sget-object v6, Lcom/adapty/ui/AdaptyCustomGradientAsset;->Companion:Lcom/adapty/ui/AdaptyCustomGradientAsset$Companion;

    invoke-virtual/range {v6 .. v11}, Lcom/adapty/ui/AdaptyCustomGradientAsset$Companion;->linear(Ljava/util/List;FFFF)Lcom/adapty/ui/AdaptyCustomGradientAsset;

    move-result-object v1

    goto/16 :goto_7

    .line 29
    :sswitch_1
    const-string v2, "video"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    goto/16 :goto_7

    .line 30
    :cond_9
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->$gson:LTi0;

    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {v3}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v2

    .line 32
    new-instance v4, LCC0;

    invoke-direct {v4, p1}, LCC0;-><init>(LPB0;)V

    invoke-virtual {v0, v4, v2}, LTi0;->b(LpC0;LRg2;)Ljava/lang/Object;

    move-result-object p1

    .line 33
    invoke-static {v3}, LyB2;->d0(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 34
    check-cast p1, Lcom/adapty/internal/crossplatform/FileLocationArgs;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_5

    :catchall_3
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 35
    :goto_5
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_a

    move-object p1, v1

    .line 36
    :cond_a
    check-cast p1, Lcom/adapty/internal/crossplatform/FileLocationArgs;

    if-nez p1, :cond_b

    goto/16 :goto_7

    .line 37
    :cond_b
    sget-object v2, Lcom/adapty/ui/AdaptyCustomVideoAsset;->Companion:Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getTransformFileLocation$p(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;)Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/FileLocationArgs;->getValue()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/adapty/internal/crossplatform/FileLocationTransformer;->invoke(Ljava/lang/String;)Lcom/adapty/utils/FileLocation;

    move-result-object v3

    const/4 v6, 0x4

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;->file$default(Lcom/adapty/ui/AdaptyCustomVideoAsset$Companion;Lcom/adapty/utils/FileLocation;Lcom/adapty/ui/AdaptyCustomImageAsset$Local;Lcom/adapty/ui/AdaptyCustomVideoAsset$Resolution;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyCustomVideoAsset;

    move-result-object v1

    goto/16 :goto_7

    .line 38
    :sswitch_2
    const-string v2, "image"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    goto/16 :goto_7

    .line 39
    :cond_c
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    invoke-static {v0, p1, v4}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getStringOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 40
    iget-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    invoke-static {p1, v0}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$asBitmapOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p1

    if-nez p1, :cond_d

    goto/16 :goto_7

    .line 41
    :cond_d
    sget-object v0, Lcom/adapty/ui/AdaptyCustomImageAsset;->Companion:Lcom/adapty/ui/AdaptyCustomImageAsset$Companion;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/AdaptyCustomImageAsset$Companion;->bitmap(Landroid/graphics/Bitmap;)Lcom/adapty/ui/AdaptyCustomImageAsset$Local;

    move-result-object p1

    return-object p1

    .line 42
    :cond_e
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->$gson:LTi0;

    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {v3}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v2

    .line 44
    new-instance v4, LCC0;

    invoke-direct {v4, p1}, LCC0;-><init>(LPB0;)V

    invoke-virtual {v0, v4, v2}, LTi0;->b(LpC0;LRg2;)Ljava/lang/Object;

    move-result-object p1

    .line 45
    invoke-static {v3}, LyB2;->d0(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 46
    check-cast p1, Lcom/adapty/internal/crossplatform/FileLocationArgs;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_6

    :catchall_4
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 47
    :goto_6
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_f

    move-object p1, v1

    .line 48
    :cond_f
    check-cast p1, Lcom/adapty/internal/crossplatform/FileLocationArgs;

    if-nez p1, :cond_10

    goto :goto_7

    .line 49
    :cond_10
    sget-object v0, Lcom/adapty/ui/AdaptyCustomImageAsset;->Companion:Lcom/adapty/ui/AdaptyCustomImageAsset$Companion;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    invoke-static {v1}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getTransformFileLocation$p(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;)Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/FileLocationArgs;->getValue()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v1, p1}, Lcom/adapty/internal/crossplatform/FileLocationTransformer;->invoke(Ljava/lang/String;)Lcom/adapty/utils/FileLocation;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adapty/ui/AdaptyCustomImageAsset$Companion;->file(Lcom/adapty/utils/FileLocation;)Lcom/adapty/ui/AdaptyCustomImageAsset$Local;

    move-result-object v1

    goto :goto_7

    .line 50
    :sswitch_3
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    goto :goto_7

    .line 51
    :cond_11
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    invoke-static {v0, p1, v4}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$getStringOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_12

    .line 52
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    invoke-static {v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->access$asColorOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_12

    .line 53
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    .line 54
    sget-object v0, Lcom/adapty/ui/AdaptyCustomColorAsset;->Companion:Lcom/adapty/ui/AdaptyCustomColorAsset$Companion;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/AdaptyCustomColorAsset$Companion;->of(I)Lcom/adapty/ui/AdaptyCustomColorAsset;

    move-result-object v1

    nop

    :cond_12
    :goto_7
    return-object v1

    :sswitch_data_0
    .sparse-switch
        0x5a72f63 -> :sswitch_3
        0x5faa95b -> :sswitch_2
        0x6b0147b -> :sswitch_1
        0x5aa724d8 -> :sswitch_0
    .end sparse-switch
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->read(LpC0;)Lcom/adapty/ui/AdaptyCustomAsset;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/ui/AdaptyCustomAsset;)V
    .locals 1

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LHC0;->i()LHC0;

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/ui/AdaptyCustomAsset;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;->write(LHC0;Lcom/adapty/ui/AdaptyCustomAsset;)V

    return-void
.end method

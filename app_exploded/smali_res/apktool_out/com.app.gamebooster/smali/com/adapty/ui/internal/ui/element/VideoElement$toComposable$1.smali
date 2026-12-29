.class final Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VideoElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "invoke",
        "(LXB;I)V",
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $modifier:Lh11;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/VideoElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/VideoElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$2(LV31;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->invoke$lambda$2(LV31;Z)V

    return-void
.end method

.method private static final invoke$lambda$1(LV31;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")Z"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method private static final invoke$lambda$2(LV31;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Z)V"
        }
    .end annotation

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    and-int/lit8 v2, p2, 0xb

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    .line 2
    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/VideoElement;->getAssetId$adapty_ui_video_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/utils/VisualValue;->getSource()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object v2

    sget v4, Lcom/adapty/ui/internal/utils/StringSource;->$stable:I

    invoke-static {v2, v1, v4}, Lcom/adapty/ui/internal/utils/AssetKt;->resolve(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_2

    goto/16 :goto_b

    :cond_2
    const/4 v4, 0x0

    .line 5
    invoke-static {v1, v4}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveAssets(LXB;I)Ljava/util/Map;

    move-result-object v5

    move-object v9, v1

    check-cast v9, LfC;

    const v1, -0x4792b755

    invoke-virtual {v9, v1}, LfC;->Z(I)V

    const/4 v1, 0x1

    const/16 v6, 0x188

    .line 6
    invoke-static {v5, v2, v1, v9, v6}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v7

    const/4 v8, 0x0

    if-eqz v7, :cond_4

    instance-of v10, v7, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    if-nez v10, :cond_3

    move-object v7, v8

    :cond_3
    check-cast v7, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    goto :goto_1

    :cond_4
    move-object v7, v8

    .line 7
    :goto_1
    invoke-static {v5, v2, v4, v9, v6}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v5

    if-eqz v5, :cond_6

    instance-of v6, v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    if-nez v6, :cond_5

    move-object v5, v8

    :cond_5
    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    goto :goto_2

    :cond_6
    move-object v5, v8

    :goto_2
    if-eqz v7, :cond_7

    if-eqz v5, :cond_7

    .line 8
    new-instance v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v6, v7, v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_3

    :cond_7
    if-eqz v5, :cond_8

    .line 9
    new-instance v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v6, v5, v8, v3, v8}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_3

    :cond_8
    move-object v6, v8

    .line 10
    :goto_3
    invoke-virtual {v9, v4}, LfC;->p(Z)V

    if-eqz v6, :cond_1e

    .line 11
    invoke-virtual {v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    if-nez v5, :cond_9

    goto/16 :goto_b

    .line 12
    :cond_9
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    .line 13
    sget-object v12, LWB;->a:LZ81;

    if-ne v6, v12, :cond_a

    .line 14
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v6}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v6

    .line 15
    invoke-virtual {v9, v6}, LfC;->j0(Ljava/lang/Object;)V

    .line 16
    :cond_a
    move-object v13, v6

    check-cast v13, LV31;

    .line 17
    sget-object v6, LP8;->b:LD02;

    .line 18
    invoke-virtual {v9, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    .line 19
    check-cast v6, Landroid/content/Context;

    .line 20
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/VideoElement;->getLoop$adapty_ui_video_release()Z

    move-result v7

    if-eqz v7, :cond_b

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/VideoElement;->getActions$adapty_ui_video_release()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_b

    move/from16 v19, v1

    goto :goto_4

    :cond_b
    move/from16 v19, v4

    .line 21
    :goto_4
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    .line 22
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v12, :cond_e

    .line 23
    invoke-static {v6}, Lcom/adapty/ui/internal/utils/VideoUtils;->createPlayer(Landroid/content/Context;)Landroidx/media3/exoplayer/ExoPlayer;

    move-result-object v6

    if-eqz v6, :cond_d

    const/4 v10, 0x0

    .line 24
    invoke-interface {v6, v10}, Landroidx/media3/common/Player;->setVolume(F)V

    .line 25
    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/VideoElement;->getLoop$adapty_ui_video_release()Z

    move-result v7

    if-eqz v7, :cond_c

    if-nez v19, :cond_c

    goto :goto_5

    :cond_c
    move v3, v4

    :goto_5
    invoke-interface {v6, v3}, Landroidx/media3/common/Player;->setRepeatMode(I)V

    .line 26
    new-instance v3, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$player$1$1$1;

    invoke-direct {v3, v13}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$player$1$1$1;-><init>(LV31;)V

    invoke-interface {v6, v3}, Landroidx/media3/common/Player;->addListener(Landroidx/media3/common/Player$Listener;)V

    move-object v10, v6

    goto :goto_6

    :cond_d
    move-object v10, v8

    .line 27
    :goto_6
    invoke-virtual {v9, v10}, LfC;->j0(Ljava/lang/Object;)V

    .line 28
    :cond_e
    move-object v15, v10

    check-cast v15, Landroidx/media3/exoplayer/ExoPlayer;

    .line 29
    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->getSource()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;

    move-result-object v3

    .line 30
    invoke-virtual {v9, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    .line 31
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_f

    if-ne v6, v12, :cond_13

    .line 32
    :cond_f
    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->getSource()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;

    move-result-object v3

    .line 33
    instance-of v6, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$Uri;

    if-eqz v6, :cond_10

    check-cast v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$Uri;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$Uri;->getUri()Landroid/net/Uri;

    move-result-object v3

    goto :goto_7

    .line 34
    :cond_10
    instance-of v6, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$AndroidAsset;

    if-eqz v6, :cond_1d

    check-cast v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$AndroidAsset;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$AndroidAsset;->getPath()Ljava/lang/String;

    move-result-object v3

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "asset:///"

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    :goto_7
    if-eqz v15, :cond_11

    .line 35
    const-string v6, "uri"

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Lcom/adapty/ui/internal/utils/VideoUtils;->asMediaItem(Landroid/net/Uri;)Landroidx/media3/common/MediaItem;

    move-result-object v6

    invoke-interface {v15, v6}, Landroidx/media3/common/Player;->setMediaItem(Landroidx/media3/common/MediaItem;)V

    :cond_11
    if-eqz v15, :cond_12

    .line 36
    invoke-interface {v15}, Landroidx/media3/common/Player;->prepare()V

    .line 37
    :cond_12
    invoke-virtual {v9, v3}, LfC;->j0(Ljava/lang/Object;)V

    .line 38
    :cond_13
    new-instance v3, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$2;

    invoke-direct {v3, v15}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$2;-><init>(Landroidx/media3/exoplayer/ExoPlayer;)V

    const/4 v6, 0x6

    invoke-static {v8, v3, v9, v6}, LHP;->e(LXN0;Lkotlin/jvm/functions/Function1;LXB;I)V

    .line 39
    new-instance v3, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$3;

    invoke-direct {v3, v15}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$3;-><init>(Landroidx/media3/exoplayer/ExoPlayer;)V

    sget-object v7, LTi2;->a:LTi2;

    invoke-static {v7, v3, v9}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    const v3, 0x62b93827

    invoke-virtual {v9, v3}, LfC;->Z(I)V

    .line 40
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/VideoElement;->getActions$adapty_ui_video_release()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_14

    if-eqz v15, :cond_14

    .line 41
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v3

    .line 42
    invoke-virtual {v9, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    .line 43
    move-object/from16 v18, v3

    check-cast v18, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 44
    new-instance v14, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    move-object/from16 v16, v3

    move-object/from16 v17, v7

    invoke-direct/range {v14 .. v19}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$4;-><init>(Landroidx/media3/exoplayer/ExoPlayer;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/VideoElement;Lcom/adapty/ui/internal/ui/NavigationEntry;Z)V

    invoke-static {v15, v14, v9}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    .line 45
    :cond_14
    invoke-virtual {v9, v4}, LfC;->p(Z)V

    .line 46
    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->getRatio$adapty_ui_release()Ljava/lang/Float;

    move-result-object v3

    const v5, 0x62b93ba1

    invoke-virtual {v9, v5}, LfC;->Z(I)V

    const/high16 v5, 0x3f800000    # 1.0f

    if-eqz v3, :cond_16

    .line 47
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->$modifier:Lh11;

    .line 48
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    .line 49
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/VideoElement;->getAspectRatio$adapty_ui_video_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v8

    sget-object v10, Lcom/adapty/ui/internal/ui/attributes/AspectRatio;->FIT:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    if-eq v8, v10, :cond_15

    move v8, v1

    goto :goto_8

    :cond_15
    move v8, v4

    .line 50
    :goto_8
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalContentAlignment()Ldv1;

    move-result-object v10

    .line 51
    invoke-virtual {v9, v10}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp7;

    .line 52
    sget-object v11, LTC;->n:LD02;

    .line 53
    invoke-virtual {v9, v11}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LbJ0;

    .line 54
    invoke-static {v7, v3, v8, v10, v11}, Lcom/adapty/ui/internal/ui/element/VideoElementKt;->access$videoAspectLayout(Lh11;FZLp7;LbJ0;)Lh11;

    move-result-object v3

    goto :goto_9

    .line 55
    :cond_16
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->$modifier:Lh11;

    .line 56
    invoke-static {v3, v5}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v3

    .line 57
    invoke-static {v3, v5}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v3

    .line 58
    :goto_9
    invoke-virtual {v9, v4}, LfC;->p(Z)V

    .line 59
    sget-object v7, LyV0;->f:LDn;

    iget-object v14, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VideoElement;

    .line 60
    invoke-static {v4, v7}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v7

    .line 61
    iget-wide v10, v9, LfC;->T:J

    .line 62
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    .line 63
    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v11

    .line 64
    invoke-static {v9, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    .line 65
    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 p2, v4

    .line 66
    sget-object v4, LTB;->b:LQC;

    .line 67
    invoke-virtual {v9}, LfC;->c0()V

    .line 68
    iget-boolean v6, v9, LfC;->S:Z

    if-eqz v6, :cond_17

    .line 69
    invoke-virtual {v9, v4}, LfC;->k(Lte0;)V

    goto :goto_a

    .line 70
    :cond_17
    invoke-virtual {v9}, LfC;->m0()V

    .line 71
    :goto_a
    sget-object v4, LTB;->f:LAb;

    .line 72
    invoke-static {v9, v7, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 73
    sget-object v4, LTB;->e:LAb;

    .line 74
    invoke-static {v9, v11, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 75
    sget-object v4, LTB;->g:LAb;

    .line 76
    iget-boolean v6, v9, LfC;->S:Z

    if-nez v6, :cond_18

    .line 77
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_19

    .line 78
    :cond_18
    invoke-static {v10, v9, v10, v4}, LLz;->s(ILfC;ILAb;)V

    .line 79
    :cond_19
    sget-object v4, LTB;->d:LAb;

    .line 80
    invoke-static {v9, v3, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 81
    sget-object v3, Le11;->a:Le11;

    invoke-static {v3, v5}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v4

    .line 82
    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v7

    .line 83
    new-instance v6, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$5$1;

    invoke-direct {v6, v8, v15}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1$5$1;-><init>(Lcom/adapty/ui/internal/ui/element/VideoElement;Landroidx/media3/exoplayer/ExoPlayer;)V

    const/16 v10, 0x30

    const/4 v11, 0x4

    move-object v4, v8

    const/4 v8, 0x0

    const/4 v5, 0x6

    invoke-static/range {v6 .. v11}, Lpe0;->b(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;II)V

    .line 84
    invoke-static {v13}, Lcom/adapty/ui/internal/ui/element/VideoElement$toComposable$1;->invoke$lambda$1(LV31;)Z

    move-result v6

    if-nez v6, :cond_1c

    .line 85
    invoke-virtual {v9, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    .line 86
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_1a

    if-ne v7, v12, :cond_1b

    .line 87
    :cond_1a
    new-instance v7, Lcom/adapty/ui/internal/ui/element/ImageElement;

    .line 88
    const-string v6, "$$preview"

    invoke-virtual {v2, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 89
    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/VideoElement;->getAspectRatio$adapty_ui_video_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v6

    .line 90
    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/VideoElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v4

    .line 91
    invoke-direct {v7, v2, v6, v4}, Lcom/adapty/ui/internal/ui/element/ImageElement;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/ui/attributes/AspectRatio;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    .line 92
    invoke-virtual {v9, v7}, LfC;->j0(Ljava/lang/Object;)V

    .line 93
    :cond_1b
    check-cast v7, Lcom/adapty/ui/internal/ui/element/ImageElement;

    .line 94
    invoke-static {v3, v7, v9, v5}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v2

    .line 95
    invoke-virtual {v7, v14, v2}, Lcom/adapty/ui/internal/ui/element/ImageElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object v2

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 96
    invoke-interface {v2, v9, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    :cond_1c
    invoke-virtual {v9, v1}, LfC;->p(Z)V

    return-void

    .line 98
    :cond_1d
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_1e
    :goto_b
    return-void
.end method

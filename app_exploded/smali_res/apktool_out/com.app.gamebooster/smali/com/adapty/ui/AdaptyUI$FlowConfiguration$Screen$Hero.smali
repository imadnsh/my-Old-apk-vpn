.class public final Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;
.super Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Hero"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u00002\u00020\u0001B\u00d7\u0001\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\u0008\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\u0008\u0002\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\u0008\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\u0008\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\u0008\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\u0008\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0008\u0002\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00150\t\u0012\u000e\u0008\u0002\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\t\u00a2\u0006\u0002\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;",
        "cover",
        "Lcom/adapty/ui/internal/ui/element/BoxElement;",
        "contentWrapper",
        "Lcom/adapty/ui/internal/utils/ContentWrapper;",
        "footer",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "onSystemBack",
        "",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "onOutsideTap",
        "onFocusChange",
        "onWillAppear",
        "onDidAppear",
        "onWillDisappear",
        "onDidDisappear",
        "contentScrollValue",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "footerScrollValue",
        "overlays",
        "Lcom/adapty/ui/internal/ui/element/OverlayItem;",
        "backgrounds",
        "(Lcom/adapty/ui/internal/ui/element/BoxElement;Lcom/adapty/ui/internal/utils/ContentWrapper;Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V",
        "getContentWrapper$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/ContentWrapper;",
        "getCover$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/BoxElement;",
        "getFooter$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/UIElement;",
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
.field public static final $stable:I = 0x8


# instance fields
.field private final contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

.field private final cover:Lcom/adapty/ui/internal/ui/element/BoxElement;

.field private final footer:Lcom/adapty/ui/internal/ui/element/UIElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/BoxElement;Lcom/adapty/ui/internal/utils/ContentWrapper;Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/BoxElement;",
            "Lcom/adapty/ui/internal/utils/ContentWrapper;",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
            "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/OverlayItem;",
            ">;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/OverlayItem;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v13, p1

    move-object/from16 v14, p2

    const-string v0, "cover"

    invoke-static {v13, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "contentWrapper"

    invoke-static {v14, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "overlays"

    move-object/from16 v10, p13

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "backgrounds"

    move-object/from16 v11, p14

    invoke-static {v11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v12, 0x0

    move-object v0, p0

    move-object/from16 v1, p4

    move-object/from16 v2, p5

    move-object/from16 v3, p6

    move-object/from16 v4, p7

    move-object/from16 v5, p8

    move-object/from16 v6, p9

    move-object/from16 v7, p10

    move-object/from16 v8, p11

    move-object/from16 v9, p12

    .line 2
    invoke-direct/range {v0 .. v12}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object v13, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;->cover:Lcom/adapty/ui/internal/ui/element/BoxElement;

    .line 4
    iput-object v14, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;->contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    move-object/from16 v1, p3

    .line 5
    iput-object v1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;->footer:Lcom/adapty/ui/internal/ui/element/UIElement;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/internal/ui/element/BoxElement;Lcom/adapty/ui/internal/utils/ContentWrapper;Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 18

    move/from16 v0, p15

    and-int/lit8 v1, v0, 0x8

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v7, v2

    goto :goto_0

    :cond_0
    move-object/from16 v7, p4

    :goto_0
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_1

    move-object v8, v2

    goto :goto_1

    :cond_1
    move-object/from16 v8, p5

    :goto_1
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_2

    move-object v9, v2

    goto :goto_2

    :cond_2
    move-object/from16 v9, p6

    :goto_2
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_3

    move-object v10, v2

    goto :goto_3

    :cond_3
    move-object/from16 v10, p7

    :goto_3
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_4

    move-object v11, v2

    goto :goto_4

    :cond_4
    move-object/from16 v11, p8

    :goto_4
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_5

    move-object v12, v2

    goto :goto_5

    :cond_5
    move-object/from16 v12, p9

    :goto_5
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_6

    move-object v13, v2

    goto :goto_6

    :cond_6
    move-object/from16 v13, p10

    :goto_6
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_7

    move-object v14, v2

    goto :goto_7

    :cond_7
    move-object/from16 v14, p11

    :goto_7
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_8

    move-object v15, v2

    goto :goto_8

    :cond_8
    move-object/from16 v15, p12

    :goto_8
    and-int/lit16 v1, v0, 0x1000

    .line 1
    sget-object v2, Ls00;->a:Ls00;

    if-eqz v1, :cond_9

    move-object/from16 v16, v2

    goto :goto_9

    :cond_9
    move-object/from16 v16, p13

    :goto_9
    and-int/lit16 v0, v0, 0x2000

    if-eqz v0, :cond_a

    move-object/from16 v17, v2

    :goto_a
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    goto :goto_b

    :cond_a
    move-object/from16 v17, p14

    goto :goto_a

    :goto_b
    invoke-direct/range {v3 .. v17}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;-><init>(Lcom/adapty/ui/internal/ui/element/BoxElement;Lcom/adapty/ui/internal/utils/ContentWrapper;Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public final getContentWrapper$adapty_ui_release()Lcom/adapty/ui/internal/utils/ContentWrapper;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;->contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    return-object v0
.end method

.method public final getCover$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BoxElement;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;->cover:Lcom/adapty/ui/internal/ui/element/BoxElement;

    return-object v0
.end method

.method public final getFooter$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;->footer:Lcom/adapty/ui/internal/ui/element/UIElement;

    return-object v0
.end method

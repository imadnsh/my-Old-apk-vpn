.class public final Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;
.super Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Plain"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B\u00c5\u0001\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0008\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\u0008\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\u0008\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\u0008\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\u0008\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\u0008\u0002\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0008\u0002\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0005\u0012\u000e\u0008\u0002\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0005\u00a2\u0006\u0002\u0010\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;",
        "content",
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
        "(Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V",
        "getContent$adapty_ui_release",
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
.field public static final $stable:I


# instance fields
.field private final content:Lcom/adapty/ui/internal/ui/element/UIElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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

    move-object/from16 v0, p1

    const-string v1, "content"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "overlays"

    move-object/from16 v12, p11

    invoke-static {v12, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "backgrounds"

    move-object/from16 v13, p12

    invoke-static {v13, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v14, 0x0

    move-object v2, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    .line 2
    invoke-direct/range {v2 .. v14}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p14, p13, 0x2

    const/4 v0, 0x0

    if-eqz p14, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p14, p13, 0x4

    if-eqz p14, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p14, p13, 0x8

    if-eqz p14, :cond_2

    move-object p4, v0

    :cond_2
    and-int/lit8 p14, p13, 0x10

    if-eqz p14, :cond_3

    move-object p5, v0

    :cond_3
    and-int/lit8 p14, p13, 0x20

    if-eqz p14, :cond_4

    move-object p6, v0

    :cond_4
    and-int/lit8 p14, p13, 0x40

    if-eqz p14, :cond_5

    move-object p7, v0

    :cond_5
    and-int/lit16 p14, p13, 0x80

    if-eqz p14, :cond_6

    move-object p8, v0

    :cond_6
    and-int/lit16 p14, p13, 0x100

    if-eqz p14, :cond_7

    move-object p9, v0

    :cond_7
    and-int/lit16 p14, p13, 0x200

    if-eqz p14, :cond_8

    move-object p10, v0

    :cond_8
    and-int/lit16 p14, p13, 0x400

    .line 1
    sget-object v0, Ls00;->a:Ls00;

    if-eqz p14, :cond_9

    move-object p11, v0

    :cond_9
    and-int/lit16 p13, p13, 0x800

    if-eqz p13, :cond_a

    move-object p13, v0

    :goto_0
    move-object p12, p11

    move-object p11, p10

    move-object p10, p9

    move-object p9, p8

    move-object p8, p7

    move-object p7, p6

    move-object p6, p5

    move-object p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_a
    move-object p13, p12

    goto :goto_0

    :goto_1
    invoke-direct/range {p1 .. p13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;-><init>(Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public final getContent$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    return-object v0
.end method

.class public abstract Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "Screen"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Transparent;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u00002\u00020\u0001:\u0004\u001f !\"B\u00bd\u0001\u0008\u0004\u0012\u0010\u0008\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\u0008\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\u0008\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\u0008\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\u0008\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000c\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u000e\u0008\u0002\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\u000e\u0008\u0002\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0003\u00a2\u0006\u0002\u0010\u0011R\u001a\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0013R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u000cX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000cX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0015R\u001c\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0013R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0013R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u0013R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u0013R\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u0013R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u0013R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u0013R\u001a\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u0013\u0082\u0001\u0004#$%&\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;",
        "",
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
        "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V",
        "getBackgrounds$adapty_ui_release",
        "()Ljava/util/List;",
        "getContentScrollValue$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "getFooterScrollValue$adapty_ui_release",
        "getOnDidAppear$adapty_ui_release",
        "getOnDidDisappear$adapty_ui_release",
        "getOnFocusChange$adapty_ui_release",
        "getOnOutsideTap$adapty_ui_release",
        "getOnSystemBack$adapty_ui_release",
        "getOnWillAppear$adapty_ui_release",
        "getOnWillDisappear$adapty_ui_release",
        "getOverlays$adapty_ui_release",
        "Flat",
        "Hero",
        "Plain",
        "Transparent",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Transparent;",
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
.field private final backgrounds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/OverlayItem;",
            ">;"
        }
    .end annotation
.end field

.field private final contentScrollValue:Lcom/adapty/ui/internal/utils/TwoWayBinding;

.field private final footerScrollValue:Lcom/adapty/ui/internal/utils/TwoWayBinding;

.field private final onDidAppear:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final onDidDisappear:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final onFocusChange:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final onOutsideTap:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final onSystemBack:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final onWillAppear:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final onWillDisappear:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final overlays:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/OverlayItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onSystemBack:Ljava/util/List;

    .line 4
    iput-object p2, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onOutsideTap:Ljava/util/List;

    .line 5
    iput-object p3, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onFocusChange:Ljava/util/List;

    .line 6
    iput-object p4, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onWillAppear:Ljava/util/List;

    .line 7
    iput-object p5, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onDidAppear:Ljava/util/List;

    .line 8
    iput-object p6, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onWillDisappear:Ljava/util/List;

    .line 9
    iput-object p7, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onDidDisappear:Ljava/util/List;

    .line 10
    iput-object p8, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->contentScrollValue:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    .line 11
    iput-object p9, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->footerScrollValue:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    .line 12
    iput-object p10, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->overlays:Ljava/util/List;

    .line 13
    iput-object p11, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->backgrounds:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 9

    move/from16 v0, p12

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object p1, v2

    :cond_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    move-object p2, v2

    :cond_1
    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_2

    move-object p3, v2

    :cond_2
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_3

    move-object v1, v2

    goto :goto_0

    :cond_3
    move-object v1, p4

    :goto_0
    and-int/lit8 v3, v0, 0x10

    if-eqz v3, :cond_4

    move-object v3, v2

    goto :goto_1

    :cond_4
    move-object v3, p5

    :goto_1
    and-int/lit8 v4, v0, 0x20

    if-eqz v4, :cond_5

    move-object v4, v2

    goto :goto_2

    :cond_5
    move-object v4, p6

    :goto_2
    and-int/lit8 v5, v0, 0x40

    if-eqz v5, :cond_6

    move-object v5, v2

    goto :goto_3

    :cond_6
    move-object/from16 v5, p7

    :goto_3
    and-int/lit16 v6, v0, 0x80

    if-eqz v6, :cond_7

    move-object v6, v2

    goto :goto_4

    :cond_7
    move-object/from16 v6, p8

    :goto_4
    and-int/lit16 v7, v0, 0x100

    if-eqz v7, :cond_8

    goto :goto_5

    :cond_8
    move-object/from16 v2, p9

    :goto_5
    and-int/lit16 v7, v0, 0x200

    .line 14
    sget-object v8, Ls00;->a:Ls00;

    if-eqz v7, :cond_9

    move-object v7, v8

    goto :goto_6

    :cond_9
    move-object/from16 v7, p10

    :goto_6
    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_a

    goto :goto_7

    :cond_a
    move-object/from16 v8, p11

    :goto_7
    const/4 v0, 0x0

    move-object p4, p3

    move-object/from16 p13, v0

    move-object p5, v1

    move-object/from16 p10, v2

    move-object p6, v3

    move-object/from16 p7, v4

    move-object/from16 p8, v5

    move-object/from16 p9, v6

    move-object/from16 p11, v7

    move-object/from16 p12, v8

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    invoke-direct/range {p1 .. p13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p11}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public final getBackgrounds$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/OverlayItem;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->backgrounds:Ljava/util/List;

    return-object v0
.end method

.method public final getContentScrollValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->contentScrollValue:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    return-object v0
.end method

.method public final getFooterScrollValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->footerScrollValue:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    return-object v0
.end method

.method public final getOnDidAppear$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onDidAppear:Ljava/util/List;

    return-object v0
.end method

.method public final getOnDidDisappear$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onDidDisappear:Ljava/util/List;

    return-object v0
.end method

.method public final getOnFocusChange$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onFocusChange:Ljava/util/List;

    return-object v0
.end method

.method public final getOnOutsideTap$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onOutsideTap:Ljava/util/List;

    return-object v0
.end method

.method public final getOnSystemBack$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onSystemBack:Ljava/util/List;

    return-object v0
.end method

.method public final getOnWillAppear$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onWillAppear:Ljava/util/List;

    return-object v0
.end method

.method public final getOnWillDisappear$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->onWillDisappear:Ljava/util/List;

    return-object v0
.end method

.method public final getOverlays$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/OverlayItem;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->overlays:Ljava/util/List;

    return-object v0
.end method

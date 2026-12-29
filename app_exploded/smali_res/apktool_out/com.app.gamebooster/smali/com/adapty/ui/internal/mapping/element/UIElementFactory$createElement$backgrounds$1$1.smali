.class final Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/mapping/element/UIElementFactory;->createElement(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILjava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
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
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0008\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\u0008\u0006"
    }
    d2 = {
        "<anonymous>",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "childConfig",
        "",
        "nextShrink",
        "",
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
.field final synthetic $assets:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $childSlots:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $stateMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $templates:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/ui/internal/mapping/element/UIElementFactory;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/mapping/element/UIElementFactory;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/mapping/element/UIElementFactory;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->this$0:Lcom/adapty/ui/internal/mapping/element/UIElementFactory;

    iput-object p2, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->$assets:Ljava/util/Map;

    iput-object p3, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->$stateMap:Ljava/util/Map;

    iput-object p4, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->$templates:Ljava/util/Map;

    iput-object p5, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->$childSlots:Ljava/util/Map;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/util/Map;I)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;I)",
            "Lcom/adapty/ui/internal/ui/element/UIElement;"
        }
    .end annotation

    const-string v0, "childConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v1, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->this$0:Lcom/adapty/ui/internal/mapping/element/UIElementFactory;

    iget-object v3, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->$assets:Ljava/util/Map;

    iget-object v4, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->$stateMap:Ljava/util/Map;

    iget-object v5, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->$templates:Ljava/util/Map;

    iget-object v7, p0, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->$childSlots:Ljava/util/Map;

    move-object v2, p1

    move v6, p2

    invoke-static/range {v1 .. v7}, Lcom/adapty/ui/internal/mapping/element/UIElementFactory;->access$createElement(Lcom/adapty/ui/internal/mapping/element/UIElementFactory;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILjava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/Map;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/mapping/element/UIElementFactory$createElement$backgrounds$1$1;->invoke(Ljava/util/Map;I)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p1

    return-object p1
.end method

.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->NavigatorLayer(Lcom/adapty/ui/internal/ui/VisibleNavigator;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LXB;I)V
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $$changed:I

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

.field final synthetic $visible:Lcom/adapty/ui/internal/ui/VisibleNavigator;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/VisibleNavigator;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/VisibleNavigator;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;->$visible:Lcom/adapty/ui/internal/ui/VisibleNavigator;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iput p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;->$$changed:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 3

    .line 2
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;->$visible:Lcom/adapty/ui/internal/ui/VisibleNavigator;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;->$screenBundle:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    iget v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$6;->$$changed:I

    or-int/lit8 v2, v2, 0x1

    invoke-static {v2}, LCg2;->r0(I)I

    move-result v2

    invoke-static {p2, v0, v1, p1, v2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->access$NavigatorLayer(Lcom/adapty/ui/internal/ui/VisibleNavigator;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LXB;I)V

    return-void
.end method

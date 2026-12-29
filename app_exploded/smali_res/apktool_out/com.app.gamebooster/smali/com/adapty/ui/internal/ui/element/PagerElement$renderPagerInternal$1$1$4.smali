.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LA90;"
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/PagerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/PagerElement;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(ILyF;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$ValueChanged;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getPageIndex$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v1

    .line 3
    new-instance v2, Ljava/lang/Integer;

    invoke-direct {v2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 4
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v0, v1, v2, p1}, Lcom/adapty/ui/internal/store/Message$ValueChanged;-><init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;->emit(ILyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

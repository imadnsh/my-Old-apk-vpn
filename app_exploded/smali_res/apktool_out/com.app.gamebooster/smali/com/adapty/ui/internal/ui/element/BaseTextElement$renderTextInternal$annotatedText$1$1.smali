.class final Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$annotatedText$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/BaseTextElement;->renderTextInternal(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field final synthetic $actions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$annotatedText$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$annotatedText$1$1;->$actions:Ljava/util/List;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$annotatedText$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(LLO0;)V
    .locals 3

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$annotatedText$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$annotatedText$1$1;->$actions:Ljava/util/List;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$annotatedText$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

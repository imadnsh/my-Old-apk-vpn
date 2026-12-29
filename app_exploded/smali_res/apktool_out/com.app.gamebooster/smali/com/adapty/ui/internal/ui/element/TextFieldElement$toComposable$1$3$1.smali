.class final Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke(LXB;I)V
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $currentFocusId:Ljava/lang/String;

.field final synthetic $focusId:Ljava/lang/String;

.field final synthetic $focusRequester:LZa0;

.field final synthetic $reclaimed:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;


# direct methods
.method public constructor <init>(LV31;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/ui/internal/ui/element/TextFieldElement;LZa0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement;",
            "LZa0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$reclaimed:LV31;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$currentFocusId:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$focusId:Ljava/lang/String;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$focusRequester:LZa0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$reclaimed:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$currentFocusId:Ljava/lang/String;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$focusId:Ljava/lang/String;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$reclaimed:LV31;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, v1}, LV31;->setValue(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$focusRequester:LZa0;

    :try_start_0
    invoke-static {v0}, LZa0;->a(LZa0;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    .line 5
    :goto_0
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;->$focusId:Ljava/lang/String;

    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1$2$1;

    invoke-direct {v3, v1, v0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1$2$1;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_0
    return-void
.end method

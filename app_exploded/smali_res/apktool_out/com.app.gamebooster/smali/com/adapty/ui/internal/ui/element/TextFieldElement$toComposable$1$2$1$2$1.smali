.class final Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$2$1$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field final synthetic $focusId:Ljava/lang/String;

.field final synthetic $it:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$2$1$2$1;->$focusId:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$2$1$2$1;->$it:Ljava/lang/Throwable;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$2$1$2$1;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$2$1$2$1;->$focusId:Ljava/lang/String;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$2$1$2$1;->$it:Ljava/lang/Throwable;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "\' dropped ("

    const-string v3, ")"

    .line 3
    const-string v4, "UI v4.0.2: TextField: focus request for \'"

    invoke-static {v4, v0, v2, v1, v3}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

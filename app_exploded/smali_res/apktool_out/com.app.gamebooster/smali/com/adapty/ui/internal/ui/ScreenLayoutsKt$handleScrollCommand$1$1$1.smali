.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field final synthetic $scrollState:LHN1;


# direct methods
.method public constructor <init>(LHN1;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1$1;->$scrollState:LHN1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1$1;->$scrollState:LHN1;

    .line 2
    iget-object v0, v0, LHN1;->e:LLl1;

    .line 3
    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    .line 4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 5
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1$1;->invoke()Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

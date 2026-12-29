.class final Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.ModifierKt$fillWithBaseParams$1$1"
    f = "Modifier.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/BaseProps;ZZLXB;II)Lh11;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $focusRequester:LZa0;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;LZa0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "LZa0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->$focusRequester:LZa0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->$focusRequester:LZa0;

    invoke-direct {v0, v1, v2, p2}, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;-><init>(Lkotlin/jvm/functions/Function1;LZa0;LyF;)V

    iput-object p1, v0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->label:I

    if-nez v0, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->L$0:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->$focusRequester:LZa0;

    :try_start_0
    invoke-static {p1}, LZa0;->a(LZa0;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :goto_0
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$fillWithBaseParams$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    sget-object v0, Lcom/adapty/ui/internal/store/Message$FocusCommandConsumed;->INSTANCE:Lcom/adapty/ui/internal/store/Message$FocusCommandConsumed;

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

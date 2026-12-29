.class final Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.ProfileInteractor$updateProfile$2$3"
    f = "ProfileInteractor.kt"
    l = {
        0x60
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LA90;",
        "LTi2;",
        "",
        "e",
        "<anonymous>",
        "(LA90;Ljava/lang/Throwable;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field private synthetic L$0:Ljava/lang/Object;

.field synthetic L$1:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(LyF;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x3

    invoke-direct {p0, v0, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(LA90;Ljava/lang/Throwable;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA90;",
            "Ljava/lang/Throwable;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;

    invoke-direct {v0, p3}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;-><init>(LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;->L$1:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA90;

    check-cast p2, Ljava/lang/Throwable;

    check-cast p3, LyF;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;->invoke(LA90;Ljava/lang/Throwable;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;->label:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;->L$0:Ljava/lang/Object;

    check-cast p1, LA90;

    iget-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;->L$1:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Throwable;

    instance-of v4, v1, Lcom/adapty/internal/domain/ProfileInteractor$NothingToUpdateException;

    if-eqz v4, :cond_3

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;->L$0:Ljava/lang/Object;

    iput v3, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;->label:I

    invoke-interface {p1, v2, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    return-object v2

    :cond_3
    throw v1
.end method

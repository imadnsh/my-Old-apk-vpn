.class public final Lcb1$a;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb1;-><init>(LWl0;LUo0;LWl0;LCo0;LpD;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public f:I

.field public final synthetic g:Lcb1;


# direct methods
.method public constructor <init>(Lcb1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcb1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcb1$a;->g:Lcb1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lcb1$a;

    iget-object v1, p0, Lcb1$a;->g:Lcb1;

    invoke-direct {v0, v1, p1}, Lcb1$a;-><init>(Lcb1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcb1$a;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcb1$a;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcb1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcb1$a;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v2, p0, Lcb1$a;->f:I

    iget-object p1, p0, Lcb1$a;->g:Lcb1;

    invoke-static {p1, p0}, Lcb1;->c(Lcb1;LAF;)V

    return-object v0
.end method

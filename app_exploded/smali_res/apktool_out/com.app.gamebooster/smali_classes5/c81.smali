.class public final Lc81;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LQ51;

.field public final synthetic g:Ljava/lang/Exception;


# direct methods
.method public constructor <init>(LQ51;Ljava/lang/Exception;LyF;)V
    .locals 0

    iput-object p1, p0, Lc81;->f:LQ51;

    iput-object p2, p0, Lc81;->g:Ljava/lang/Exception;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lc81;

    iget-object v0, p0, Lc81;->f:LQ51;

    iget-object v1, p0, Lc81;->g:Ljava/lang/Exception;

    invoke-direct {p1, v0, v1, p2}, Lc81;-><init>(LQ51;Ljava/lang/Exception;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lc81;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lc81;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lc81;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lc81;->g:Ljava/lang/Exception;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    const-string p1, "Unknown error"

    :cond_0
    iget-object v0, p0, Lc81;->f:LQ51;

    invoke-virtual {v0, p1}, LQ51;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

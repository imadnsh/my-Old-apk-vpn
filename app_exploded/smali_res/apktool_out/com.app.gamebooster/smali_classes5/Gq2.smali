.class public final LGq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LNq2;

.field public final synthetic g:I


# direct methods
.method public constructor <init>(LNq2;ILyF;)V
    .locals 0

    iput-object p1, p0, LGq2;->f:LNq2;

    iput p2, p0, LGq2;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LGq2;

    iget-object v0, p0, LGq2;->f:LNq2;

    iget v1, p0, LGq2;->g:I

    invoke-direct {p1, v0, v1, p2}, LGq2;-><init>(LNq2;ILyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LGq2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LGq2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LGq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "Ping "

    const-string v0, "ms"

    iget v1, p0, LGq2;->g:I

    invoke-static {v1, p1, v0}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LGq2;->f:LNq2;

    iput-object p1, v0, LNq2;->p:Ljava/lang/String;

    invoke-virtual {v0}, LNq2;->f()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

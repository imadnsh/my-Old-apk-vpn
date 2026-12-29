.class public final LDl;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lzl;


# direct methods
.method public constructor <init>(Lzl;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzl;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LDl;->g:Lzl;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LDl;

    iget-object v1, p0, LDl;->g:Lzl;

    invoke-direct {v0, v1, p2}, LDl;-><init>(Lzl;LyF;)V

    iput-object p1, v0, LDl;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LDl;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LDl;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LDl;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LDl;->f:Ljava/lang/Object;

    check-cast p1, LSG;

    const-string v0, "OSBackground sync, calling initWithContext"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, LJU;->b:LIi2;

    new-instance v2, LCl;

    iget-object v3, p0, LDl;->g:Lzl;

    invoke-direct {v2, v3, v1}, LCl;-><init>(Lzl;LyF;)V

    const/4 v4, 0x2

    invoke-static {p1, v0, v1, v2, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    iput-object p1, v3, Lzl;->f:LzZ1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

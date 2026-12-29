.class public final LDK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LZq1;

.field public final synthetic h:LZq1;

.field public final synthetic i:LZq1;


# direct methods
.method public constructor <init>(LZq1;LZq1;LZq1;LyF;)V
    .locals 0

    iput-object p1, p0, LDK;->g:LZq1;

    iput-object p2, p0, LDK;->h:LZq1;

    iput-object p3, p0, LDK;->i:LZq1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LDK;

    iget-object v1, p0, LDK;->h:LZq1;

    iget-object v2, p0, LDK;->i:LZq1;

    iget-object v3, p0, LDK;->g:LZq1;

    invoke-direct {v0, v3, v1, v2, p2}, LDK;-><init>(LZq1;LZq1;LZq1;LyF;)V

    iput-object p1, v0, LDK;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LI31;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LDK;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LDK;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LDK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LDK;->f:Ljava/lang/Object;

    check-cast v0, LI31;

    sget-object v1, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LDK;->g:LZq1;

    invoke-virtual {v0, p1}, LI31;->f(LZq1;)V

    iget-object p1, p0, LDK;->h:LZq1;

    invoke-virtual {v0, p1}, LI31;->f(LZq1;)V

    iget-object p1, p0, LDK;->i:LZq1;

    invoke-virtual {v0, p1}, LI31;->f(LZq1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

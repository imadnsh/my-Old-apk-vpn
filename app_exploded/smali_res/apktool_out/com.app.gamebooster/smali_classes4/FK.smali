.class public final LFK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LZq1;

.field public final synthetic h:LEw;

.field public final synthetic i:LZq1;

.field public final synthetic j:LZq1;


# direct methods
.method public constructor <init>(LZq1;LEw;LZq1;LZq1;LyF;)V
    .locals 0

    iput-object p1, p0, LFK;->g:LZq1;

    iput-object p2, p0, LFK;->h:LEw;

    iput-object p3, p0, LFK;->i:LZq1;

    iput-object p4, p0, LFK;->j:LZq1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LFK;

    iget-object v3, p0, LFK;->i:LZq1;

    iget-object v4, p0, LFK;->j:LZq1;

    iget-object v1, p0, LFK;->g:LZq1;

    iget-object v2, p0, LFK;->h:LEw;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LFK;-><init>(LZq1;LEw;LZq1;LZq1;LyF;)V

    iput-object p1, v0, LFK;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LI31;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LFK;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LFK;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LFK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LFK;->f:Ljava/lang/Object;

    check-cast v0, LI31;

    sget-object v1, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LFK;->h:LEw;

    iget-object v1, p1, LJ2;->a:Ljava/lang/Object;

    check-cast v1, [B

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, LFK;->g:LZq1;

    invoke-virtual {v0, v3, v1}, LI31;->g(LZq1;Ljava/lang/Object;)V

    iget-object v1, p1, LJ2;->b:Ljava/lang/Object;

    check-cast v1, [B

    invoke-static {v1, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LFK;->i:LZq1;

    invoke-virtual {v0, v2, v1}, LI31;->g(LZq1;Ljava/lang/Object;)V

    iget-object v1, p0, LFK;->j:LZq1;

    iget-object p1, p1, LEw;->c:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, LI31;->g(LZq1;Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

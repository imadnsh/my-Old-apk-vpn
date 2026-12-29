.class public final LKb;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:LMb;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LMb;Ljava/lang/Object;LyF;)V
    .locals 0

    iput-object p1, p0, LKb;->f:LMb;

    iput-object p2, p0, LKb;->g:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LKb;

    iget-object v1, p0, LKb;->f:LMb;

    iget-object v2, p0, LKb;->g:Ljava/lang/Object;

    invoke-direct {v0, v1, v2, p1}, LKb;-><init>(LMb;Ljava/lang/Object;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LKb;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LKb;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LKb;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LKb;->f:LMb;

    invoke-static {p1}, LMb;->b(LMb;)V

    iget-object v0, p0, LKb;->g:Ljava/lang/Object;

    invoke-static {p1, v0}, LMb;->a(LMb;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p1, LMb;->c:Ljd;

    iget-object v1, v1, Ljd;->b:LOl1;

    invoke-virtual {v1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object p1, p1, LMb;->e:LOl1;

    invoke-virtual {p1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

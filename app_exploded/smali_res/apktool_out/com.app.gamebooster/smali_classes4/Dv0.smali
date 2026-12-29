.class public final LDv0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LIv0;


# direct methods
.method public constructor <init>(LIv0;LyF;)V
    .locals 0

    iput-object p1, p0, LDv0;->f:LIv0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LDv0;

    iget-object v0, p0, LDv0;->f:LIv0;

    invoke-direct {p1, v0, p2}, LDv0;-><init>(LIv0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LDv0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LDv0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LDv0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LDv0;->f:LIv0;

    sget-object v0, Luv0;->a:Luv0;

    invoke-static {p1, v0}, LIv0;->a(LIv0;Lwv0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

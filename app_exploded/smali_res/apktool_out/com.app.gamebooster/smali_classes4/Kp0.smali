.class public final LKp0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;LyF;)V
    .locals 0

    iput-object p1, p0, LKp0;->f:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LKp0;

    iget-object v0, p0, LKp0;->f:Ljava/lang/String;

    invoke-direct {p1, v0, p2}, LKp0;-><init>(Ljava/lang/String;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LKp0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LKp0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LKp0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LIp0;

    iget-object v0, p0, LKp0;->f:Ljava/lang/String;

    invoke-static {v0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p1, v0}, LIp0;-><init>(Ljava/net/InetAddress;)V

    return-object p1
.end method

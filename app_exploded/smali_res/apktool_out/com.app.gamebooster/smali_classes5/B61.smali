.class public final LB61;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lokio/BufferedSource;


# direct methods
.method public constructor <init>(Lokio/BufferedSource;LyF;)V
    .locals 0

    iput-object p1, p0, LB61;->f:Lokio/BufferedSource;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LB61;

    iget-object v0, p0, LB61;->f:Lokio/BufferedSource;

    invoke-direct {p1, v0, p2}, LB61;-><init>(Lokio/BufferedSource;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LB61;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LB61;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LB61;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LB61;->f:Lokio/BufferedSource;

    invoke-interface {p1}, Lokio/BufferedSource;->exhausted()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-interface {p1}, Lokio/BufferedSource;->getBuffer()Lokio/Buffer;

    move-result-object p1

    invoke-virtual {p1}, Lokio/Buffer;->readByteArray()[B

    move-result-object p1

    return-object p1
.end method

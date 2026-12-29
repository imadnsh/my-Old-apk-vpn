.class public final Lh82;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:Lq82;


# direct methods
.method public constructor <init>(Lq82;LyF;)V
    .locals 0

    iput-object p1, p0, Lh82;->f:Lq82;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lh82;

    iget-object v1, p0, Lh82;->f:Lq82;

    invoke-direct {v0, v1, p1}, Lh82;-><init>(Lq82;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lh82;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lh82;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lh82;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lh82;->f:Lq82;

    const/4 v0, 0x0

    iput-boolean v0, p1, Lq82;->B:Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

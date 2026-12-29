.class public final LXN1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:J


# direct methods
.method public constructor <init>(JLyF;)V
    .locals 0

    iput-wide p1, p0, LXN1;->g:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LXN1;

    iget-wide v1, p0, LXN1;->g:J

    invoke-direct {v0, v1, v2, p2}, LXN1;-><init>(JLyF;)V

    iput-object p1, v0, LXN1;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LiO1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LXN1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LXN1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LXN1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LXN1;->f:Ljava/lang/Object;

    check-cast p1, LiO1;

    iget-object p1, p1, LiO1;->a:LlO1;

    iget-object v0, p1, LlO1;->k:LFN1;

    iget-wide v1, p0, LXN1;->g:J

    const/4 v3, 0x1

    invoke-virtual {p1, v0, v1, v2, v3}, LlO1;->c(LFN1;JI)J

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

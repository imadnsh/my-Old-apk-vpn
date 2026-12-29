.class public final LKR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:LOb2;

.field public final synthetic g:Landroidx/glance/session/SessionWorker;


# direct methods
.method public constructor <init>(LyF;LOb2;Landroidx/glance/session/SessionWorker;)V
    .locals 0

    iput-object p2, p0, LKR1;->f:LOb2;

    iput-object p3, p0, LKR1;->g:Landroidx/glance/session/SessionWorker;

    const/4 p2, 0x1

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LKR1;

    iget-object v1, p0, LKR1;->f:LOb2;

    iget-object v2, p0, LKR1;->g:Landroidx/glance/session/SessionWorker;

    invoke-direct {v0, p1, v1, v2}, LKR1;-><init>(LyF;LOb2;Landroidx/glance/session/SessionWorker;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LKR1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LKR1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LKR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LKR1;->g:Landroidx/glance/session/SessionWorker;

    iget-object p1, p1, Landroidx/glance/session/SessionWorker;->c:LLb2;

    iget-wide v0, p1, LLb2;->c:J

    iget-object p1, p0, LKR1;->f:LOb2;

    invoke-virtual {p1, v0, v1}, LOb2;->b(J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

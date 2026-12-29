.class public final LNR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Landroidx/glance/session/SessionWorker;


# direct methods
.method public constructor <init>(Landroidx/glance/session/SessionWorker;LyF;)V
    .locals 0

    iput-object p1, p0, LNR1;->g:Landroidx/glance/session/SessionWorker;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LNR1;

    iget-object v1, p0, LNR1;->g:Landroidx/glance/session/SessionWorker;

    invoke-direct {v0, v1, p2}, LNR1;-><init>(Landroidx/glance/session/SessionWorker;LyF;)V

    iput-object p1, v0, LNR1;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LvR1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LNR1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LNR1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LNR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LNR1;->f:Ljava/lang/Object;

    check-cast p1, LvR1;

    iget-object v0, p0, LNR1;->g:Landroidx/glance/session/SessionWorker;

    iget-object v0, v0, Landroidx/glance/session/SessionWorker;->e:Ljava/lang/String;

    iget-object p1, p1, LvR1;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {p1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVg;

    return-object p1
.end method

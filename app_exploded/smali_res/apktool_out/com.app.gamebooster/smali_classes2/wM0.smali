.class public final LwM0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LxM0;

.field public final synthetic g:I


# direct methods
.method public constructor <init>(LxM0;ILyF;)V
    .locals 0

    iput-object p1, p0, LwM0;->f:LxM0;

    iput p2, p0, LwM0;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LwM0;

    iget-object v0, p0, LwM0;->f:LxM0;

    iget v1, p0, LwM0;->g:I

    invoke-direct {p1, v0, v1, p2}, LwM0;-><init>(LxM0;ILyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LFN1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LwM0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LwM0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LwM0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LwM0;->f:LxM0;

    iget v0, p0, LwM0;->g:I

    invoke-virtual {p1, v0}, LxM0;->k(I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

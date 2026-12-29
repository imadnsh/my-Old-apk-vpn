.class public final LAv0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LIv0;

.field public final synthetic h:LQ51;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LIv0;LQ51;ILyF;)V
    .locals 0

    iput-object p1, p0, LAv0;->g:LIv0;

    iput-object p2, p0, LAv0;->h:LQ51;

    iput p3, p0, LAv0;->i:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LAv0;

    iget-object v1, p0, LAv0;->h:LQ51;

    iget v2, p0, LAv0;->i:I

    iget-object v3, p0, LAv0;->g:LIv0;

    invoke-direct {v0, v3, v1, v2, p2}, LAv0;-><init>(LIv0;LQ51;ILyF;)V

    iput-object p1, v0, LAv0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LAv0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LAv0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LAv0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, LAv0;->f:Ljava/lang/Object;

    check-cast v0, LSG;

    sget-object v1, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LAv0;->g:LIv0;

    iget-object v1, p1, LIv0;->d:Ltv0;

    sget-object v2, Ltv0;->a:Ltv0;

    sget-object v3, LTi2;->a:LTi2;

    iget-object v4, p0, LAv0;->h:LQ51;

    if-eq v1, v2, :cond_0

    sget-object p1, LJv0;->a:LJv0;

    invoke-virtual {v4, p1}, LQ51;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :cond_0
    sget-object v1, Ltv0;->b:Ltv0;

    iput-object v1, p1, LIv0;->d:Ltv0;

    iput-object v4, p1, LIv0;->e:LQ51;

    const/4 v1, 0x0

    iput-boolean v1, p1, LIv0;->g:Z

    const/4 v1, 0x0

    iput-object v1, p1, LIv0;->j:Ljava/lang/Integer;

    invoke-virtual {p1}, LIv0;->c()V

    iget-object v2, p1, LIv0;->l:LzZ1;

    if-eqz v2, :cond_1

    invoke-virtual {v2, v1}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v4, Lzv0;

    iget v5, p0, LAv0;->i:I

    invoke-direct {v4, p1, v5, v1}, Lzv0;-><init>(LIv0;ILyF;)V

    const/4 v5, 0x2

    invoke-static {v0, v2, v1, v4, v5}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v0

    iput-object v0, p1, LIv0;->l:LzZ1;

    return-object v3
.end method

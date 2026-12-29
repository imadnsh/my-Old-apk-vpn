.class public final Lei1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LV31;

.field public final synthetic g:LV31;


# direct methods
.method public constructor <init>(LV31;LV31;LyF;)V
    .locals 0

    iput-object p1, p0, Lei1;->f:LV31;

    iput-object p2, p0, Lei1;->g:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lei1;

    iget-object v0, p0, Lei1;->f:LV31;

    iget-object v1, p0, Lei1;->g:LV31;

    invoke-direct {p1, v0, v1, p2}, Lei1;-><init>(LV31;LV31;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lei1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lei1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lei1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lei1;->f:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf40;

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lf40;

    iget-object v0, p0, Lei1;->g:LV31;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.class public final Lfi1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Z

.field public final synthetic g:LV31;


# direct methods
.method public constructor <init>(ZLV31;LyF;)V
    .locals 0

    iput-boolean p1, p0, Lfi1;->f:Z

    iput-object p2, p0, Lfi1;->g:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lfi1;

    iget-boolean v0, p0, Lfi1;->f:Z

    iget-object v1, p0, Lfi1;->g:LV31;

    invoke-direct {p1, v0, v1, p2}, Lfi1;-><init>(ZLV31;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lfi1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lfi1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lfi1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p1, p0, Lfi1;->f:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Lfi1;->g:LV31;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

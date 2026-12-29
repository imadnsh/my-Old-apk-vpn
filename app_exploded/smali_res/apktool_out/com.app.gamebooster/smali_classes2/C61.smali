.class public final LC61;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lexpo/modules/fetch/NativeResponse;

.field public final synthetic g:LfI1;


# direct methods
.method public constructor <init>(Lexpo/modules/fetch/NativeResponse;LfI1;LyF;)V
    .locals 0

    iput-object p1, p0, LC61;->f:Lexpo/modules/fetch/NativeResponse;

    iput-object p2, p0, LC61;->g:LfI1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LC61;

    iget-object v0, p0, LC61;->f:Lexpo/modules/fetch/NativeResponse;

    iget-object v1, p0, LC61;->g:LfI1;

    invoke-direct {p1, v0, v1, p2}, LC61;-><init>(Lexpo/modules/fetch/NativeResponse;LfI1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LC61;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LC61;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LC61;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LC61;->f:Lexpo/modules/fetch/NativeResponse;

    iget-object p1, p1, Lexpo/modules/fetch/NativeResponse;->f:Ljava/util/ArrayList;

    new-instance v0, LjV0;

    const/4 v1, 0x7

    iget-object v2, p0, LC61;->g:LfI1;

    invoke-direct {v0, v2, v1}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, v0}, Lyz;->A0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

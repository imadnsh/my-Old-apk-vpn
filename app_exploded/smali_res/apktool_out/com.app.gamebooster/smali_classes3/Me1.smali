.class public final LMe1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:LJe1;

.field public final synthetic g:Landroid/content/Context;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public constructor <init>(LJe1;Landroid/content/Context;Ljava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJe1;",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LMe1;->f:LJe1;

    iput-object p2, p0, LMe1;->g:Landroid/content/Context;

    iput-object p3, p0, LMe1;->h:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, LMe1;

    iget-object v1, p0, LMe1;->g:Landroid/content/Context;

    iget-object v2, p0, LMe1;->h:Ljava/lang/String;

    iget-object v3, p0, LMe1;->f:LJe1;

    invoke-direct {v0, v3, v1, v2, p1}, LMe1;-><init>(LJe1;Landroid/content/Context;Ljava/lang/String;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LMe1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LMe1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LMe1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LMe1;->g:Landroid/content/Context;

    iget-object v0, p0, LMe1;->h:Ljava/lang/String;

    iget-object v1, p0, LMe1;->f:LJe1;

    invoke-static {v1, p1, v0}, LJe1;->b(LJe1;Landroid/content/Context;Ljava/lang/String;)Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

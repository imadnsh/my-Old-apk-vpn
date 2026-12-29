.class public final Lcom/ironsource/x4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/v5;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ironsource/v5<",
        "Lcom/ironsource/P8;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/n6;

.field private final b:Ljava/lang/String;

.field private final c:Lcom/ironsource/O7;

.field private final d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private e:Lcom/ironsource/P8;


# direct methods
.method public constructor <init>(Lcom/ironsource/n6;Ljava/lang/String;Lcom/ironsource/O7;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/n6;",
            "Ljava/lang/String;",
            "Lcom/ironsource/O7;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "fileUrl"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "destinationPath"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "downloadManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onFinish"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/x4;->a:Lcom/ironsource/n6;

    iput-object p2, p0, Lcom/ironsource/x4;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/ironsource/x4;->c:Lcom/ironsource/O7;

    iput-object p4, p0, Lcom/ironsource/x4;->d:Lkotlin/jvm/functions/Function1;

    new-instance p1, Lcom/ironsource/P8;

    invoke-virtual {p0}, Lcom/ironsource/x4;->c()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/ironsource/P8;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/x4;->e:Lcom/ironsource/P8;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/P8;)V
    .locals 2

    const-string v0, "file"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/ironsource/x4;->i()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    .line 2
    new-instance v1, LjI1;

    invoke-direct {v1, p1}, LjI1;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public a(Lcom/ironsource/P8;Lcom/ironsource/G8;)V
    .locals 2

    const-string p1, "error"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Lcom/ironsource/x4;->i()Lkotlin/jvm/functions/Function1;

    move-result-object p1

    .line 5
    new-instance v0, Ljava/lang/Exception;

    invoke-virtual {p2}, Lcom/ironsource/G8;->b()Ljava/lang/String;

    move-result-object p2

    const-string v1, "Unable to download mobileController.html: "

    .line 6
    invoke-static {v1, p2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 7
    invoke-direct {v0, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    .line 8
    new-instance v0, LjI1;

    invoke-direct {v0, p2}, LjI1;-><init>(Ljava/lang/Object;)V

    .line 9
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public b(Lcom/ironsource/P8;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/x4;->e:Lcom/ironsource/P8;

    return-void
.end method

.method public c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/x4;->b:Ljava/lang/String;

    return-object v0
.end method

.method public d()Lcom/ironsource/n6;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/x4;->a:Lcom/ironsource/n6;

    return-object v0
.end method

.method public i()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/x4;->d:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public k()Lcom/ironsource/P8;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/x4;->e:Lcom/ironsource/P8;

    return-object v0
.end method

.method public l()Lcom/ironsource/O7;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/x4;->c:Lcom/ironsource/O7;

    return-object v0
.end method

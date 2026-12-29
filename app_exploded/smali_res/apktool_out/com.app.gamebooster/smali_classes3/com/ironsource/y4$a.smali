.class final synthetic Lcom/ironsource/y4$a;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/y4;->a(Ljava/lang/String;)Lcom/ironsource/x4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbf0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-string v6, "onHtmlDownloadFinished(Ljava/lang/Object;)V"

    const/4 v2, 0x0

    const/4 v1, 0x1

    const-class v3, Lcom/ironsource/y4;

    const-string v5, "onHtmlDownloadFinished"

    move-object v0, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v6}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/y4;

    invoke-static {v0, p1}, Lcom/ironsource/y4;->b(Lcom/ironsource/y4;Ljava/lang/Object;)V

    return-void
.end method

.method public synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LjI1;

    iget-object p1, p1, LjI1;->a:Ljava/lang/Object;

    invoke-virtual {p0, p1}, Lcom/ironsource/y4$a;->a(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

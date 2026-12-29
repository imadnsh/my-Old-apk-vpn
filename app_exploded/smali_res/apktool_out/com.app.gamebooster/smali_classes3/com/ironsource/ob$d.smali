.class public final Lcom/ironsource/ob$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/G6;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/ob;->b()Lcom/ironsource/t6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/ob;

.field final synthetic b:Lcom/ironsource/g0;


# direct methods
.method public constructor <init>(Lcom/ironsource/ob;Lcom/ironsource/g0;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/ob$d;->a:Lcom/ironsource/ob;

    iput-object p2, p0, Lcom/ironsource/ob$d;->b:Lcom/ironsource/g0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ZLcom/ironsource/I6;)Lcom/ironsource/F6;
    .locals 13

    const-string v0, "listener"

    move-object v5, p2

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/ob$d;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->g()Lcom/ironsource/G0;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/ob$d;->b:Lcom/ironsource/g0;

    invoke-interface {v0, p1, v1}, Lcom/ironsource/G0;->a(ZLcom/ironsource/g0;)Lcom/ironsource/F0;

    move-result-object v4

    new-instance v3, Lcom/ironsource/b1;

    iget-object v0, p0, Lcom/ironsource/ob$d;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v0

    sget-object v1, Lcom/ironsource/M0$b;->a:Lcom/ironsource/M0$b;

    invoke-direct {v3, v0, v4, v1}, Lcom/ironsource/b1;-><init>(Lcom/ironsource/x0;Lcom/ironsource/F0;Lcom/ironsource/M0$b;)V

    new-instance v1, Lcom/ironsource/F6;

    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->c()Lcom/ironsource/dc;

    move-result-object v2

    iget-object v0, p0, Lcom/ironsource/ob$d;->a:Lcom/ironsource/ob;

    invoke-static {v0}, Lcom/ironsource/ob;->b(Lcom/ironsource/ob;)Lcom/ironsource/p9;

    move-result-object v6

    const/16 v11, 0x1e0

    const/4 v12, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v1 .. v12}, Lcom/ironsource/F6;-><init>(Lcom/ironsource/dc;Lcom/ironsource/b1;Lcom/ironsource/F0;Lcom/ironsource/I6;Lcom/ironsource/p9;Lcom/ironsource/ah;Lkotlin/jvm/functions/Function2;Lcom/ironsource/Wf;Lcom/ironsource/E4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1
.end method

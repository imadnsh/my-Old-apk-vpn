.class final Lcom/ironsource/zg$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/zg;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/zg;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field private final a:Lcom/ironsource/Bg;


# direct methods
.method public constructor <init>(Lcom/ironsource/Bg;)V
    .locals 1

    const-string v0, "timer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/zg$e;->a:Lcom/ironsource/Bg;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/zg$a;)V
    .locals 2

    const-string v0, "callback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/zg$e;->a:Lcom/ironsource/Bg;

    new-instance v1, Lcom/ironsource/zg$e$a;

    invoke-direct {v1, p1}, Lcom/ironsource/zg$e$a;-><init>(Lcom/ironsource/zg$a;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Bg;->a(Lcom/ironsource/Bg$a;)V

    return-void
.end method

.method public cancel()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/zg$e;->a:Lcom/ironsource/Bg;

    invoke-virtual {v0}, Lcom/ironsource/Bg;->e()V

    return-void
.end method

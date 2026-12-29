.class Lcom/ironsource/Mb$b;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/Mb;->b(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/Mb;


# direct methods
.method public constructor <init>(Lcom/ironsource/Mb;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/Mb$b;->a:Lcom/ironsource/Mb;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Mb$b;->a:Lcom/ironsource/Mb;

    invoke-static {v0}, Lcom/ironsource/Mb;->a(Lcom/ironsource/Mb;)Lcom/ironsource/lifecycle/b;

    move-result-object v1

    invoke-static {v0}, Lcom/ironsource/Mb;->d(Lcom/ironsource/Mb;)Lcom/ironsource/Ca;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/ironsource/lifecycle/b;->b(Lcom/ironsource/Ca;)V

    iget-object v0, p0, Lcom/ironsource/Mb$b;->a:Lcom/ironsource/Mb;

    invoke-static {v0}, Lcom/ironsource/Mb;->c(Lcom/ironsource/Mb;)Lcom/ironsource/Ag;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Ag;->b()V

    iget-object v0, p0, Lcom/ironsource/Mb$b;->a:Lcom/ironsource/Mb;

    invoke-static {v0}, Lcom/ironsource/Mb;->b(Lcom/ironsource/Mb;)Ljava/lang/Runnable;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void
.end method

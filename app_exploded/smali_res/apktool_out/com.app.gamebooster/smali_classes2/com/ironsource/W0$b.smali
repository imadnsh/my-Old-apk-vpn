.class Lcom/ironsource/W0$b;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/W0;->b(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/W0;


# direct methods
.method public constructor <init>(Lcom/ironsource/W0;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/W0$b;->a:Lcom/ironsource/W0;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/W0$b;->a:Lcom/ironsource/W0;

    invoke-static {v0}, Lcom/ironsource/W0;->a(Lcom/ironsource/W0;)Lcom/ironsource/Yb;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Yb;->b()V

    return-void
.end method

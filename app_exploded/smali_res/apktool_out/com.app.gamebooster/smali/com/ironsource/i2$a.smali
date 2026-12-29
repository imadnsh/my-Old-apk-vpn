.class public final Lcom/ironsource/i2$a;
.super Lcom/ironsource/environment/thread/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/i2;->a(Lcom/ironsource/i2$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Lcom/ironsource/J3;

.field final synthetic c:Lcom/ironsource/i2;

.field final synthetic d:Lcom/ironsource/J3$b;


# direct methods
.method public constructor <init>(Lcom/ironsource/J3;Lcom/ironsource/i2;Lcom/ironsource/J3$b;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/i2$a;->b:Lcom/ironsource/J3;

    iput-object p2, p0, Lcom/ironsource/i2$a;->c:Lcom/ironsource/i2;

    iput-object p3, p0, Lcom/ironsource/i2$a;->d:Lcom/ironsource/J3$b;

    invoke-direct {p0}, Lcom/ironsource/environment/thread/a;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 6

    iget-object v0, p0, Lcom/ironsource/i2$a;->b:Lcom/ironsource/J3;

    iget-object v1, p0, Lcom/ironsource/i2$a;->c:Lcom/ironsource/i2;

    invoke-virtual {v1}, Lcom/ironsource/i2;->e()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/i2$a;->d:Lcom/ironsource/J3$b;

    iget-object v3, p0, Lcom/ironsource/i2$a;->c:Lcom/ironsource/i2;

    invoke-static {v3}, Lcom/ironsource/i2;->b(Lcom/ironsource/i2;)Lcom/ironsource/F0;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/F0;->f()J

    move-result-wide v3

    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual/range {v0 .. v5}, Lcom/ironsource/J3;->a(Ljava/util/List;Lcom/ironsource/J3$b;JLjava/util/concurrent/TimeUnit;)V

    return-void
.end method

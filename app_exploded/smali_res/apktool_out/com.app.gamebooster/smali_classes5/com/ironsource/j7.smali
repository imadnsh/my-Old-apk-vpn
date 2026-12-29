.class public final Lcom/ironsource/j7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/k7;


# instance fields
.field private final a:J

.field private final b:Lcom/ironsource/n7;


# direct methods
.method public constructor <init>(JLcom/ironsource/n7;)V
    .locals 1

    const-string v0, "recoveryStrategy"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Lcom/ironsource/j7;->a:J

    .line 3
    iput-object p3, p0, Lcom/ironsource/j7;->b:Lcom/ironsource/n7;

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/m7;)V
    .locals 2

    const-string v0, "feature"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Lcom/ironsource/m7;->a()J

    move-result-wide v0

    invoke-virtual {p1}, Lcom/ironsource/m7;->c()Lcom/ironsource/n7;

    move-result-object p1

    invoke-direct {p0, v0, v1, p1}, Lcom/ironsource/j7;-><init>(JLcom/ironsource/n7;)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/j7;->a:J

    return-wide v0
.end method

.method public b()Lcom/ironsource/n7;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/j7;->b:Lcom/ironsource/n7;

    return-object v0
.end method

.class public final Lcom/ironsource/Tb$b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Tb$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/Tb$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Lcom/ironsource/A;

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ironsource/A;",
            ">;"
        }
    .end annotation
.end field

.field private final c:J

.field private final d:Lcom/ironsource/Wf$a;


# direct methods
.method public constructor <init>(Lcom/ironsource/A;Ljava/util/List;JLcom/ironsource/Wf$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/A;",
            "Ljava/util/List<",
            "+",
            "Lcom/ironsource/A;",
            ">;J",
            "Lcom/ironsource/Wf$a;",
            ")V"
        }
    .end annotation

    const-string v0, "firstLoaded"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "awaited"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timer"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Tb$b$b;->a:Lcom/ironsource/A;

    iput-object p2, p0, Lcom/ironsource/Tb$b$b;->b:Ljava/util/List;

    iput-wide p3, p0, Lcom/ironsource/Tb$b$b;->c:J

    iput-object p5, p0, Lcom/ironsource/Tb$b$b;->d:Lcom/ironsource/Wf$a;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ironsource/A;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/Tb$b$b;->b:Ljava/util/List;

    return-object v0
.end method

.method public final b()Lcom/ironsource/A;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Tb$b$b;->a:Lcom/ironsource/A;

    return-object v0
.end method

.method public final c()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/Tb$b$b;->c:J

    return-wide v0
.end method

.method public final d()Lcom/ironsource/Wf$a;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Tb$b$b;->d:Lcom/ironsource/Wf$a;

    return-object v0
.end method

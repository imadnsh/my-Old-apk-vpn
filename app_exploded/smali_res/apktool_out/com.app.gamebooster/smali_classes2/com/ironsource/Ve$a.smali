.class public final Lcom/ironsource/Ve$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Ve;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/Ve;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Lcom/ironsource/Je;


# direct methods
.method public constructor <init>(Lcom/ironsource/Je;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Ve$a;->a:Lcom/ironsource/Je;

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/Ve$a;Lcom/ironsource/Je;ILjava/lang/Object;)Lcom/ironsource/Ve$a;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 3
    iget-object p1, p0, Lcom/ironsource/Ve$a;->a:Lcom/ironsource/Je;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/ironsource/Ve$a;->a(Lcom/ironsource/Je;)Lcom/ironsource/Ve$a;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a()Lcom/ironsource/Je;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Ve$a;->a:Lcom/ironsource/Je;

    return-object v0
.end method

.method public final a(Lcom/ironsource/Je;)Lcom/ironsource/Ve$a;
    .locals 1

    .line 2
    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/ironsource/Ve$a;

    invoke-direct {v0, p1}, Lcom/ironsource/Ve$a;-><init>(Lcom/ironsource/Je;)V

    return-object v0
.end method

.method public final b()Lcom/ironsource/Je;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Ve$a;->a:Lcom/ironsource/Je;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ironsource/Ve$a;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ironsource/Ve$a;

    iget-object v1, p0, Lcom/ironsource/Ve$a;->a:Lcom/ironsource/Je;

    iget-object p1, p1, Lcom/ironsource/Ve$a;->a:Lcom/ironsource/Je;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Ve$a;->a:Lcom/ironsource/Je;

    invoke-virtual {v0}, Lcom/ironsource/Je;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/ironsource/Ve$a;->a:Lcom/ironsource/Je;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Failure(error="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

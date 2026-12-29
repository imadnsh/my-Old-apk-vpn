.class public final LAu0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm32;


# instance fields
.field public final a:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    const-string v1, "List of suppliers is empty!"

    invoke-static {v0, v1}, LGa2;->l(ZLjava/lang/String;)V

    iput-object p1, p0, LAu0;->a:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p1, p0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, LAu0;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, LAu0;

    iget-object v0, p0, LAu0;->a:Ljava/util/ArrayList;

    iget-object p1, p1, LAu0;->a:Ljava/util/ArrayList;

    invoke-static {v0, p1}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final get()Ljava/lang/Object;
    .locals 1

    new-instance v0, Lzu0;

    invoke-direct {v0, p0}, Lzu0;-><init>(LAu0;)V

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LAu0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    invoke-static {p0}, LC90;->j0(Ljava/lang/Object;)LjU;

    move-result-object v0

    const-string v1, "list"

    iget-object v2, p0, LAu0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, v2, v1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LjU;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

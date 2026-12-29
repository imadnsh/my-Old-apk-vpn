.class public final Lz31;
.super LJV0;
.source "SourceFile"

# interfaces
.implements LAE0;


# instance fields
.field public final d:Lxn1;

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lxn1;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0, p2, p3}, LJV0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput-object p1, p0, Lz31;->d:Lxn1;

    iput-object p3, p0, Lz31;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lz31;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, Lz31;->e:Ljava/lang/Object;

    iput-object p1, p0, Lz31;->e:Ljava/lang/Object;

    iget-object v1, p0, Lz31;->d:Lxn1;

    iget-object v1, v1, Lxn1;->b:Ljava/lang/Object;

    check-cast v1, Lvn1;

    iget-object v2, v1, Lvn1;->d:Lqn1;

    iget-object v3, p0, LJV0;->b:Ljava/lang/Object;

    invoke-virtual {v2, v3}, Lqn1;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    return-object v0

    :cond_0
    iget-boolean v4, v1, Lun1;->c:Z

    if-eqz v4, :cond_3

    if-eqz v4, :cond_2

    iget-object v4, v1, Lun1;->a:[LIe2;

    iget v5, v1, Lun1;->b:I

    aget-object v4, v4, v5

    iget-object v5, v4, LIe2;->a:[Ljava/lang/Object;

    iget v4, v4, LIe2;->c:I

    aget-object v4, v5, v4

    invoke-virtual {v2, v3, p1}, Lqn1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x0

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_1
    move v3, p1

    :goto_0
    iget-object v5, v2, Lqn1;->b:LHe2;

    invoke-virtual {v1, v3, v5, v4, p1}, Lvn1;->c(ILHe2;Ljava/lang/Object;I)V

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/util/NoSuchElementException;

    invoke-direct {p1}, Ljava/util/NoSuchElementException;-><init>()V

    throw p1

    :cond_3
    invoke-virtual {v2, v3, p1}, Lqn1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    iget p1, v2, Lqn1;->d:I

    iput p1, v1, Lvn1;->g:I

    return-object v0
.end method

.class public final LaS1;
.super LI1;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final b:LaS1;


# instance fields
.field public final a:LGV0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LaS1;

    sget-object v1, LGV0;->n:LGV0;

    sget-object v1, LGV0;->n:LGV0;

    invoke-direct {v0, v1}, LaS1;-><init>(LGV0;)V

    sput-object v0, LaS1;->b:LaS1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    new-instance v0, LGV0;

    invoke-direct {v0}, LGV0;-><init>()V

    invoke-direct {p0, v0}, LaS1;-><init>(LGV0;)V

    return-void
.end method

.method public constructor <init>(LGV0;)V
    .locals 1

    const-string v0, "backing"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    .line 2
    iput-object p1, p0, LaS1;->a:LGV0;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, LaS1;->a:LGV0;

    iget v0, v0, LGV0;->i:I

    return v0
.end method

.method public final add(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0, p1}, LGV0;->a(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final addAll(Ljava/util/Collection;)Z
    .locals 1

    const-string v0, "elements"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0}, LGV0;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    move-result p1

    return p1
.end method

.method public final clear()V
    .locals 1

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0}, LGV0;->clear()V

    return-void
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0, p1}, LGV0;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final isEmpty()Z
    .locals 1

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0}, LGV0;->isEmpty()Z

    move-result v0

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LDV0;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LDV0;-><init>(LGV0;I)V

    return-object v1
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0}, LGV0;->c()V

    invoke-virtual {v0, p1}, LGV0;->i(Ljava/lang/Object;)I

    move-result p1

    if-gez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {v0, p1}, LGV0;->n(I)V

    const/4 p1, 0x1

    return p1
.end method

.method public final removeAll(Ljava/util/Collection;)Z
    .locals 1

    const-string v0, "elements"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0}, LGV0;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    move-result p1

    return p1
.end method

.method public final retainAll(Ljava/util/Collection;)Z
    .locals 1

    const-string v0, "elements"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0}, LGV0;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->retainAll(Ljava/util/Collection;)Z

    move-result p1

    return p1
.end method

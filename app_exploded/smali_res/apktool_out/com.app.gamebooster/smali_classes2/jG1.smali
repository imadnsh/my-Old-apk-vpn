.class public final LjG1;
.super Lvs0;
.source "SourceFile"


# instance fields
.field public final transient d:Lrs0;

.field public final transient e:LkG1;


# direct methods
.method public constructor <init>(Lrs0;LkG1;)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    iput-object p1, p0, LjG1;->d:Lrs0;

    iput-object p2, p0, LjG1;->e:LkG1;

    return-void
.end method


# virtual methods
.method public final a()Lns0;
    .locals 1

    iget-object v0, p0, LjG1;->e:LkG1;

    return-object v0
.end method

.method public final b(I[Ljava/lang/Object;)I
    .locals 1

    iget-object v0, p0, LjG1;->e:LkG1;

    invoke-virtual {v0, p1, p2}, Lns0;->b(I[Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LjG1;->d:Lrs0;

    invoke-virtual {v0, p1}, Lrs0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final k()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final l()Luj2;
    .locals 2

    iget-object v0, p0, LjG1;->e:LkG1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lns0;->s(I)Ljs0;

    move-result-object v0

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, LjG1;->d:Lrs0;

    check-cast v0, LlG1;

    iget v0, v0, LlG1;->f:I

    return v0
.end method
